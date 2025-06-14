package org.justing.commons.util;

import org.justing.commons.exception.CommonException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class CmdUtil {

    /**
     * warning：命令和参数必须分开传
     */
    public static String execute(String... cmd) {
        if (null == cmd || cmd.length == 0) {
            throw new IllegalArgumentException("Arguments cmd at least have one.");
        }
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
        } catch (IOException | InterruptedException e) {
            throw new CommonException(e);
        } finally {
            if (null != reader) {
                try {
                    reader.close();
                } catch (IOException e) {
                    //ignore
                }
            }
            if (null != process) {
                process.destroy();
            }
        }
    }


}
