package org.justing.commons.util;

import lombok.Data;
import org.justing.commons.exception.CommonException;
import org.justing.commons.util.http.HttpClientUtil;

import java.net.*;
import java.util.Enumeration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static org.justing.commons.enums.CommonCodeEnum.GET_LOCAL_IP_ERROR;

public class ComputerInfoUtil {

    private static ComputerInfo computerInfo;

    public static ComputerInfo getComputerInfo() {
        if (null != computerInfo) {
            return computerInfo;
        }
        computerInfo = new ComputerInfo();
        InetAddress inetAddress = getInetAddress();
        computerInfo.setLocalIp(inetAddress.getHostAddress());
        computerInfo.setHostName(inetAddress.getHostName());
        computerInfo.setWebIp(getWebIp());
        return computerInfo;
    }

    private static InetAddress getInetAddress() {
        String sysType = System.getProperties().getProperty("os.name");
        if (sysType.toLowerCase().startsWith("win")) {// 如果是Windows系统，获取本地IP地址
            try {
                return InetAddress.getLocalHost();
            } catch (UnknownHostException e) {
                e.printStackTrace();
                throw new CommonException(GET_LOCAL_IP_ERROR, e);
            }
        } else if (sysType.toLowerCase().startsWith("mac")) {
            return getIpByEthNum("en0"); // 兼容mac
        } else {
            return getIpByEthNum("eth0"); // 兼容Linux
        }

    }

    /**
     * 根据网络接口获取IP地址
     *
     * @param ethNum 网络接口名，Linux下是eth0
     * @return
     */
    private static InetAddress getIpByEthNum(String ethNum) {
        try {
            Enumeration allNetInterfaces = NetworkInterface.getNetworkInterfaces();
            InetAddress ip;
            while (allNetInterfaces.hasMoreElements()) {
                NetworkInterface netInterface = (NetworkInterface) allNetInterfaces.nextElement();
                if (ethNum.equals(netInterface.getName())) {
                    Enumeration addresses = netInterface.getInetAddresses();
                    while (addresses.hasMoreElements()) {
                        Object obj = addresses.nextElement();
                        if (obj != null) {
                            ip = (InetAddress) obj;
                            if (ip instanceof Inet4Address) {
                                return ip;
                            }
                        }
                    }
                }
            }
        } catch (SocketException e) {
            e.printStackTrace();
            throw new CommonException(GET_LOCAL_IP_ERROR, e);
        }
        throw new CommonException(GET_LOCAL_IP_ERROR);
    }

    private static String getWebIp(){
        //linux上可以通过curl ifconfig.me命令来获取到，但windows上tracert命令无法获取到
        //所以采用直接解析http://www.ip138.com/内容的方式
        String url = "http://2019.ip138.com/ic.asp";
        HttpClientUtil.init("gb2312", null);
        String html = HttpClientUtil.getByStandard(url, null, null);
        System.out.println(html);
        Pattern pattern = Pattern.compile("\\<center\\>您的IP是：\\[(.*?)\\].*\\<\\/center\\>");
        Matcher matcher = pattern.matcher(html);
        if (matcher.find()) {
            return matcher.group(1);
        }
        //返回null，不要影响到其他方法
        return null;
    }

    @Data
    public static class ComputerInfo {
        private String webIp;
        private String localIp;
        private String hostName;
    }

}
