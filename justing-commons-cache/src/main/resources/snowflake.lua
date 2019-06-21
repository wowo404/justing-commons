--
-- Created by IntelliJ IDEA.
-- User: liuzhangsheng
-- Date: 2019/5/21
-- Time: 17:38
-- To change this template use File | Settings | File Templates.
--

local key1 = KEYS[1];
local argv1 = ARGV[1];

redis.log(redis.LOG_DEBUG, key1);
redis.log(redis.LOG_DEBUG, argv1);

local size = redis.call("hlen", key1);

if (size == 0) then
    redis.call("hset", key1, argv1, 1);
    return "1";
else
    local exists = redis.call("hexists", key1, argv1);
    if (exists == 0) then
        --snawflake算法的dataCenterId最大只支持255
        local incSize = size + 1;
        if (incSize > 255) then
            incSize = 255;
        end
        redis.call("hset", key1, argv1, incSize);
        return tostring(incSize);
    else
        return redis.call("hget", key1, argv1);
    end
end;
