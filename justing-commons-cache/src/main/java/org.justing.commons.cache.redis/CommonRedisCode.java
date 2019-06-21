package org.justing.commons.cache.redis;

/**
 * redis code
 */
public class CommonRedisCode {
    public static final String CODE = "CODE_";
    public static final String TOKEN = "TOKEN_";
    public static final String USER_PERMISSION = "user_permission_";
    public static final String USER_PERMISSION_TREE = "user_permission_tree_";
    //twitter雪花算法需要获取的dataCenterId和machineId
    public static final String SNOW_FLAKE_DATA_CENTER_ID = "snow_flake_data_center_id_";
    //已读消息
    public static final String MESSAGE_IS_READ = "message_is_read_";


    //有效期
    public static final Long CODE_EXPIRE_TIME = 5 * 60L;
    public static final Long TOKEN_EXPIRE_TIME = 7 * 24 * 60 * 60L;
}
