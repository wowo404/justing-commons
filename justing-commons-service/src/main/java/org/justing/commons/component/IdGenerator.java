package org.justing.commons.component;

import lombok.extern.slf4j.Slf4j;
import org.justing.commons.cache.redis.CommonRedisHelper;
import org.justing.commons.util.ComputerInfoUtil;
import org.justing.commons.util.SnowFlake;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * 分布式ID生成器
 *
 * @author liuzhangsheng
 * @create 2019/5/21
 */
@Slf4j
@Component
public class IdGenerator {

    @Autowired
    private CommonRedisHelper commonRedisHelper;
    private static SnowFlake snowFlake;

    @PostConstruct
    public void init(){
        //如何生成唯一的dataCenterId，和machineId
        //思路：先获取redis hash的size，然后以key：机器名+内网IP，value：size+1，放入redis hash
        //问题：当项目部署在docker容器中时，ip和hostname每次重启都改变，很容易就超过dataCenterId的最大值255
        String localIp = ComputerInfoUtil.getComputerInfo().getLocalIp();
        String hostname = ComputerInfoUtil.getComputerInfo().getHostname();
        String hashKey = hostname + "-" + localIp;
        log.info("localIp={},hostname={}", localIp, hostname);
        Long dataCenterId = commonRedisHelper.getSnowFlakeIdByLua(hashKey);
        snowFlake = new SnowFlake(dataCenterId, dataCenterId);
    }

    public String genId() {

        return snowFlake.getNextId();

    }

}
