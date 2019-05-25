package org.justing.commons.util;

import org.justing.commons.enums.CommonCodeEnum;
import org.justing.commons.exception.CommonException;

import java.net.*;
import java.util.Enumeration;

public class IPServerUtil {

    /**
     * 获取服务器地址
     *
     * @return Ip地址
     */
    public static String getServerIp() {
        // 获取操作系统类型
        String sysType = System.getProperties().getProperty("os.name");
        String ip = null;
        if (sysType.toLowerCase().startsWith("win")) {  // 如果是Windows系统，获取本地IP地址
            String localIP = null;
            try {
                localIP = InetAddress.getLocalHost().getHostAddress();
            } catch (UnknownHostException e) {
                e.printStackTrace();
                throw new CommonException(CommonCodeEnum.GET_LOCAL_IP_ERROR);
            }
            if (localIP != null) {
                return localIP;
            }
        } else if (sysType.toLowerCase().startsWith("mac")){
            ip = getIpByEthNum("en0"); // 兼容mac
        } else {
            ip = getIpByEthNum("eth0"); // 兼容Linux
        }
        return ip;
    }
    /**
     * 根据网络接口获取IP地址
     * @param ethNum 网络接口名，Linux下是eth0
     * @return
     */
    private static String getIpByEthNum(String ethNum) {
        try {
            Enumeration allNetInterfaces = NetworkInterface.getNetworkInterfaces();
            InetAddress ip;
            while (allNetInterfaces.hasMoreElements()) {
                NetworkInterface netInterface = (NetworkInterface) allNetInterfaces.nextElement();
                if (ethNum.equals(netInterface.getName())) {
                    Enumeration addresses = netInterface.getInetAddresses();
                    while (addresses.hasMoreElements()) {
                        ip = (InetAddress) addresses.nextElement();
                        if (ip != null && ip instanceof Inet4Address) {
                            return ip.getHostAddress();
                        }
                    }
                }
            }
        } catch (SocketException e) {
            e.printStackTrace();
            throw new CommonException(CommonCodeEnum.GET_LOCAL_IP_ERROR);
        }
        throw new CommonException(CommonCodeEnum.GET_LOCAL_IP_ERROR);
    }

}
