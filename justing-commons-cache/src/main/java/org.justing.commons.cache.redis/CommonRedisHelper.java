package org.justing.commons.cache.redis;

import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.HashOperations;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.scripting.support.ResourceScriptSource;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Component
public class CommonRedisHelper {

    @Resource
    private RedisTemplate redisTemplate;
    @Resource
    private StringRedisTemplate stringRedisTemplate;

    /**
     * 判断缓存中是否有对应的value
     */
    public boolean exists(final String key) {
        return stringRedisTemplate.hasKey(key);
    }

    /**
     * @param expireTime 秒为单位
     */
    public boolean setHash(String key, Map<String, String> value, Long expireTime) {
        boolean result = false;
        try {
            redisTemplate.opsForHash().putAll(key, value);
            if (expireTime != 0) {
                redisTemplate.expire(key, expireTime, TimeUnit.SECONDS);
            }
            result = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public boolean hashIncrement(String key, String field, Long num) {
        boolean result = false;
        try {
            HashOperations<String, String, Object> opsForHash = redisTemplate.opsForHash();
            opsForHash.increment(key, field, num);
            result = true;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public Map<String, String> getHash(String key) {
        return redisTemplate.opsForHash().entries(key);
    }

    public Object getHash(String key, String field) {
        return redisTemplate.opsForHash().get(key, field);
    }

    /**
     * 存入短信验证码
     */
    public void putCode(String key, String value) {
        stringRedisTemplate.opsForValue().set(CommonRedisCode.CODE + key, value);
        stringRedisTemplate.expire(CommonRedisCode.CODE + key, CommonRedisCode.CODE_EXPIRE_TIME, TimeUnit.SECONDS);
    }

    /**
     * 获取短信验证码
     */
    public String getCode(String key) {
        return stringRedisTemplate.opsForValue().get(CommonRedisCode.CODE + key);
    }

    public void deleteCode(String key) {
        stringRedisTemplate.delete(CommonRedisCode.CODE + key);
    }

    /**
     * 存入用户token
     */
    public void putToken(String key, Object value) {
        redisTemplate.opsForValue().set(CommonRedisCode.TOKEN + key, value);
        redisTemplate.expire(CommonRedisCode.TOKEN + key, CommonRedisCode.TOKEN_EXPIRE_TIME, TimeUnit.SECONDS);
    }

    /**
     * 获取用户token
     */
    public Object getToken(String key) {
        return redisTemplate.opsForValue().get(CommonRedisCode.TOKEN + key);
    }

    /**
     * 删除token
     */
    public void deleteToken(String userMobile) {
        redisTemplate.delete(CommonRedisCode.TOKEN + userMobile);
    }

    //消息相关
    public Set<String> getReadMessage(String accountNo) {
        String code = CommonRedisCode.MESSAGE_IS_READ + accountNo;
        return stringRedisTemplate.boundSetOps(code).members();
    }

    public Long getReadMessageSize(String accountNo) {
        String code = CommonRedisCode.MESSAGE_IS_READ + accountNo;
        return stringRedisTemplate.boundSetOps(code).size();
    }

    public void addReadMessage(String accountNo, String messageNo) {
        String code = CommonRedisCode.MESSAGE_IS_READ + accountNo;
        stringRedisTemplate.boundSetOps(code).add(String.valueOf(messageNo));
    }

    public boolean checkHasRead(String accountNo, String messageNo) {
        String code = CommonRedisCode.MESSAGE_IS_READ + accountNo;
        return stringRedisTemplate.boundSetOps(code).isMember(String.valueOf(messageNo));
    }

    public Long getSnowFlakeIdByLua(String hashKey) {
        DefaultRedisScript<String> redisScript = new DefaultRedisScript<>();
        redisScript.setResultType(String.class);
        redisScript.setScriptSource(new ResourceScriptSource(new ClassPathResource("snowflake.lua")));
        List<String> keys = Arrays.asList(CommonRedisCode.SNOW_FLAKE_DATA_CENTER_ID);

        String result = stringRedisTemplate.execute(redisScript, keys, hashKey);
        return Long.valueOf(result);
    }

    /**
     * 存入用户权限列表
     */
    public void putPermission(String key, Object value) {
        redisTemplate.opsForValue().set(CommonRedisCode.USER_PERMISSION + key, value);
        redisTemplate.expire(CommonRedisCode.USER_PERMISSION + key, CommonRedisCode.TOKEN_EXPIRE_TIME, TimeUnit.SECONDS);
    }

    /**
     * 存入用户权限列表tree
     */
    public void putPermissionTree(String key, String value) {
        stringRedisTemplate.opsForValue().set(CommonRedisCode.USER_PERMISSION_TREE + key, value);
        stringRedisTemplate.expire(CommonRedisCode.USER_PERMISSION_TREE + key, CommonRedisCode.TOKEN_EXPIRE_TIME, TimeUnit.SECONDS);
    }

    /**
     * 获取用户权限列表
     */
    public Object getPermission(String key) {
        return redisTemplate.opsForValue().get(CommonRedisCode.USER_PERMISSION + key);
    }
    /**
     * 获取用户权限列表Tree
     */
    public String getPermissionTree(String key) {
        return stringRedisTemplate.opsForValue().get(CommonRedisCode.USER_PERMISSION_TREE + key);
    }
}
