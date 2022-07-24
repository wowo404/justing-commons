package org.justing.commons.cache.redis;

import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.scripting.support.ResourceScriptSource;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@RequiredArgsConstructor
@Component
public class CommonRedisHelper {

    private final RedisTemplate<String, Object> redisTemplate;
    private final StringRedisTemplate stringRedisTemplate;

    /**
     * 判断缓存中是否有对应的value
     */
    public Boolean exists(final String key) {
        return stringRedisTemplate.hasKey(key);
    }

    /**
     * @param expireTime 秒为单位
     */
    public void setHash(String key, Map<String, Object> value, Long expireTime) {
        redisTemplate.opsForHash().putAll(key, value);
        if (expireTime != 0) {
            redisTemplate.expire(key, expireTime, TimeUnit.SECONDS);
        }
    }

    public void hashIncrement(String key, String field, Long num) {
        redisTemplate.opsForHash().increment(key, field, num);
    }

    public Map<Object, Object> getHash(String key) {
        return redisTemplate.opsForHash().entries(key);
    }

    public Object getHash(String key, String field) {
        return redisTemplate.opsForHash().get(key, field);
    }

    /**
     * 存入短信验证码
     */
    public void putCode(String key, String value) {
        stringRedisTemplate.opsForValue().set(CommonRedisCode.CODE + key, value, CommonRedisCode.CODE_EXPIRE_TIME, TimeUnit.SECONDS);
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
        redisTemplate.opsForValue().set(CommonRedisCode.TOKEN + key, value, CommonRedisCode.TOKEN_EXPIRE_TIME, TimeUnit.SECONDS);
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

    public Boolean checkHasRead(String accountNo, String messageNo) {
        String code = CommonRedisCode.MESSAGE_IS_READ + accountNo;
        return stringRedisTemplate.boundSetOps(code).isMember(String.valueOf(messageNo));
    }

    public Long getSnowFlakeIdByLua(String hashKey) {
        DefaultRedisScript<String> redisScript = new DefaultRedisScript<>();
        redisScript.setResultType(String.class);
        redisScript.setScriptSource(new ResourceScriptSource(new ClassPathResource("snowflake.lua")));
        List<String> keys = Collections.singletonList(CommonRedisCode.SNOW_FLAKE_DATA_CENTER_ID);

        String result = stringRedisTemplate.execute(redisScript, keys, hashKey);
        return Long.parseLong(result);
    }

    /**
     * 存入用户权限列表tree
     */
    public void putPermissionTree(String key, String value) {
        stringRedisTemplate.opsForValue().set(CommonRedisCode.USER_PERMISSION_TREE + key, value);
    }

    /**
     * 获取用户权限列表Tree
     */
    public String getPermissionTree(String key) {
        return stringRedisTemplate.opsForValue().get(CommonRedisCode.USER_PERMISSION_TREE + key);
    }
}
