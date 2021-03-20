package org.justing.commons.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class CmdUtil {

    /**
     * warning：命令和参数必须分开传
     * @param cmd
     * @return
     */
    public static String execute(String... cmd) {
        ProcessBuilder builder = new ProcessBuilder(cmd);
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


}
