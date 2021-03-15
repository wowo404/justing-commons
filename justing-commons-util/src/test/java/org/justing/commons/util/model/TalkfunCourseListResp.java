package org.justing.commons.util.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

/**
 * @Author: liuzhaohong
 * @Date: 2020/12/8 15:13
 * @Version: 1.0
 */
@Data
public class TalkfunCourseListResp {
    /**
     * 课程id
     */
    @JsonProperty("course_id")
    private Long courseId;
    /**
     * 合作方id
     */
    @JsonProperty("partner_id")
    private Long partnerId;
    /**
     * 课程名
     */
    @JsonProperty("course_name")
    private String courseName;
    /**
     * 课程开始时间
     */
    @JsonProperty("start_time")
    private Long startTime;
    /**
     * 课程结束时间
     */
    @JsonProperty("end_time")
    private Long endTime;
    /**
     * 课程创建时间
     */
    @JsonProperty("add_time")
    private Long addTime;
    /**
     * 课程直播开始时间
     */
    @JsonProperty("live_stime")
    private Long liveStime;
    /**
     * 课程直播结束时间
     */
    @JsonProperty("live_etime")
    private Long liveEtime;
    /**
     * 时长(秒)
     */
    private Long duration;
    /**
     * 状态 0正常，-1已删除
     */
    private Integer status;
    /**
     * 欢拓系统的主播id
     */
    private Long bid;
    /**
     * 聊天总数
     */
    private Integer chatTotal;
    /**
     * 主播登录秘钥
     */
    @JsonProperty("zhubo_key")
    private String zhuboKey;
    /**
     * 助教登录秘钥
     */
    @JsonProperty("admin_key")
    private String adminKey;
    /**
     * 学生登录秘钥
     */
    @JsonProperty("user_key")
    private String userKey;
    /**
     * 问题总数
     */
    private Integer questionTotal;
    /**
     * 投票总数
     */
    private Integer voteTotal;
    /**
     * 鲜花总数
     */
    private Integer flowerTotal;
    /**
     * 抽奖总数
     */
    private Integer lotteryTotal;
    /**
     * 直播观看次数
     */
    private Integer livePv;
    /**
     * 直播观看人数
     */
    private Integer liveUv;
    /**
     * 未知
     */
    private Integer liveUvPeak;
    /**
     * 回放观看次数
     */
    private Integer pbPv;
    /**
     * 回放观看人数
     */
    private Integer pbUv;
    /**
     * 未知
     */
    private Long clipid;
    /**
     * 部门id
     */
    private Long departmentID;
    /**
     * 未知
     */
    private Long sid;
    /**
     * 未知
     */
    private Long updateTime;
    /**
     * 直播状态：1 未开始；2 正在直播；3 已结束
     */
    private Integer liveStatus;
    /**
     * 是否生成回放，0为未生成，1为已生成
     */
    private Integer playback;
    /**
     * 回放地址
     */
    private String playbackUrl;
    /**
     * 回放视频缩略图
     */
    private String videoThumb;
    /**
     * 回放大小(如果传了getsize)
     */
    private Integer filesize;
    /**
     * 直播类型。1: 教育直播，2: 生活直播
     */
    private Integer scenes;
    /**
     * 模式，1:语音云，3:大班，5:小班, 6:大班互动
     */
    private Integer modetype;
    /**
     * 在modetype为5的情况下，smallType表示小班类型。1 1V1；2 1V6；3 1V多
     */
    private Integer smallType;
    /**
     * 未知
     */
    private Integer barrage;
    /**
     * 虚拟用户信息
     */
    private RobotInfoResp robot;

    @Data
    public static class RobotInfoResp{
        private Integer number;
        private Integer type;
        private Integer adminNotShow;
        private Long time;
    }
}
