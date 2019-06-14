package org.justing.commons.util;

import lombok.Data;
import org.justing.commons.exception.CommonException;
import org.justing.commons.util.http.HttpClientUtil;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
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
        InetAddress inetAddress = getInetAddressBySystem();
        computerInfo.setLocalIp(inetAddress.getHostAddress());
        computerInfo.setHostName(getHostName());
        computerInfo.setWebIp(getWebIp());
        return computerInfo;
    }

    private static InetAddress getInetAddressBySystem() {
        String sysType = System.getProperties().getProperty("os.name");
        if (sysType.toLowerCase().startsWith("win")) {// 如果是Windows系统，获取本地IP地址
            try {
                return InetAddress.getLocalHost();
            } catch (UnknownHostException e) {
                e.printStackTrace();
                throw new CommonException(GET_LOCAL_IP_ERROR, e);
            }
        } else if (sysType.toLowerCase().startsWith("mac")) {
            return getInetAddress(); // 兼容mac
        } else {
            return getInetAddress(); // 兼容Linux
        }

    }

    /**
     * 根据网络接口获取IP地址
     * 采用固定eth0的方式获取有问题，网卡名字是可以修改的，虽然eth0在linux是默认名字，en0在mac上是默认名字
     */
    private static InetAddress getInetAddress() {
        try {
            Enumeration<NetworkInterface> allNetInterfaces = NetworkInterface.getNetworkInterfaces();
            while (allNetInterfaces.hasMoreElements()) {
                NetworkInterface netInterface = allNetInterfaces.nextElement();
                Enumeration<InetAddress> addresses = netInterface.getInetAddresses();
                while (addresses.hasMoreElements()) {
                    InetAddress inetAddress = addresses.nextElement();
                    if (inetAddress != null) {
                        if (inetAddress.isSiteLocalAddress() && !inetAddress.isLoopbackAddress() && !inetAddress.getHostAddress().contains(":") && inetAddress instanceof Inet4Address) {
                            return inetAddress;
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

    private static String getHostName() {
        if (System.getenv("COMPUTERNAME") != null) {
            return System.getenv("COMPUTERNAME");
        } else {
            return getHostNameByCmd();
        }
    }

    private static String getHostNameByCmd() {
        ProcessBuilder builder = new ProcessBuilder("hostname");
//        builder.redirectErrorStream(true);//是否将标准错误和标准输出合并
        Process process = null;
        BufferedReader reader = null;
        try {
            process = builder.start();
            reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            process.waitFor();
            if (process.exitValue() != 0) {
                //命令执行失败
                return null;
            }
            return reader.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            if (null != reader) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
            if (null != process) {
                process.destroy();
            }
        }
        return null;
    }

    private static String getWebIp() {
        //linux上可以通过curl ifconfig.me命令来获取到，但windows上tracert命令无法获取到
        //所以采用直接解析http://www.ip138.com/内容的方式
        String url = "http://2019.ip138.com/ic.asp";
        try {
            String html = HttpClientUtil.getByStandard(url, null, null, "gb2312");
            Pattern pattern = Pattern.compile("\\<center\\>您的IP是：\\[(.*?)\\].*\\<\\/center\\>");
            Matcher matcher = pattern.matcher(html);
            if (matcher.find()) {
                return matcher.group(1);
            }
        } catch (Exception e) {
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
