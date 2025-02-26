package org.justing.commons.util;

import org.justing.commons.exception.CommonException;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * 文件操作工具类
 */
public class FileUtil {

    /**
     * 读取文件内容
     *
     * @param filePath   文件路径
     * @param skipLength 跳过不读取的长度
     * @param length     读取的长度
     * @return 字节数组表示的文件内容
     */
    public static byte[] readFile(String filePath, long skipLength, int length) {
        InputStream is = null;
        try {
            is = Files.newInputStream(Paths.get(filePath));
            is.skip(skipLength);
            length = Math.min(is.available(), length);
            byte[] temp = new byte[length];
            is.read(temp, 0, length);
            return temp;
        } catch (IOException e) {
            throw new CommonException(e);
        } finally {
            try {
                if (null != is) {
                    is.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
                //do nothing
            }
        }
    }

    /**
     * 获取文件的大小
     *
     * @param filePath
     * @return
     */
    public static Long getFileSize(String filePath) {
        try {
            return Files.size(Paths.get(filePath));
        } catch (IOException e) {
            throw new CommonException(e);
        }
    }

    /**
     * 获取文件内容
     *
     * @param fileAbsolutePath
     * @return 字符串表示的文件内容
     */
    public static String readFileContent(String fileAbsolutePath) {
        BufferedReader br = null;
        try {
            br = new BufferedReader(new FileReader(fileAbsolutePath));
            String line;
            StringBuilder sb = new StringBuilder();
            while ((line = br.readLine()) != null) {
                sb.append(line);
            }
            br.close();
            return sb.toString();
        } catch (IOException e) {
            throw new CommonException(e);
        } finally {
            try {
                if (null != br) {
                    br.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
                //do nothing
            }
        }
    }

    /**
     * 追加内容到文件
     *
     * @param filePath
     * @param content
     */
    public static void appendContentToFile(String filePath, String content) {
        String path = filePath.substring(0, filePath.lastIndexOf("/") + 1);
        String fileName = filePath.substring(filePath.lastIndexOf("/") + 1);
        appendContentToFile(path, fileName, content);
    }

    /**
     * 追加内容到文件
     *
     * @param fullPath 文件路径
     * @param fileName 文件名
     * @param content  要追加的内容
     */
    public static void appendContentToFile(String fullPath, String fileName, String content) {
        BufferedWriter writer = null;
        try {
            File dir = new File(fullPath);
            if (!dir.isDirectory()) {
                dir.mkdirs();
            }
            File file = new File(fullPath + fileName);
            if (!file.exists()) {
                file.createNewFile();
            }
            writer = new BufferedWriter(new FileWriter(file, true));//追加
            writer.write(content);
        } catch (IOException e) {
            throw new CommonException(e);
        } finally {
            try {
                if (null != writer) {
                    writer.close();
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * 删除文件
     *
     * @param filePath
     */
    public static void delete(String filePath) {
        try {
            Files.deleteIfExists(Paths.get(filePath));
        } catch (IOException e) {
            e.printStackTrace();
            throw new CommonException(e);
        }
    }

    /**
     * 传入一个文件的全路径（包含文件名），创建文件名前面的文件夹
     * @param fileFullPath
     */
    public static void createDirectoriesByFileFullPath(String fileFullPath) {
        try {
            if (fileFullPath.contains(".")) {
                String directoryPath = fileFullPath.substring(0, fileFullPath.lastIndexOf("/"));
                Files.createDirectories(Paths.get(directoryPath));
            } else {
                Files.createDirectories(Paths.get(fileFullPath));
            }
        } catch (IOException e) {
            e.printStackTrace();
            throw new CommonException(e);
        }
    }

    /**
     * 判断是否绝对路径
     * @param path 路径
     */
    public static boolean isAbsolutePath(String path){
        return false;
    }

}
