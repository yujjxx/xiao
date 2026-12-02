package com.campus.bean;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Task {
    private Integer id;
    private String title;
    private String description;
    private String taskType;
    private String location;
    private BigDecimal reward;
    private Integer publisherId;
    private String status;
    private Integer takerId;
    private LocalDateTime acceptTime;
    private LocalDateTime finishTime;
    private LocalDateTime createTime;

    private String publisherName;
    private String takerName;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getTaskType() { return taskType; }
    public void setTaskType(String taskType) { this.taskType = taskType; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public BigDecimal getReward() { return reward; }
    public void setReward(BigDecimal reward) { this.reward = reward; }
    public Integer getPublisherId() { return publisherId; }
    public void setPublisherId(Integer publisherId) { this.publisherId = publisherId; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Integer getTakerId() { return takerId; }
    public void setTakerId(Integer takerId) { this.takerId = takerId; }
    public LocalDateTime getAcceptTime() { return acceptTime; }
    public void setAcceptTime(LocalDateTime acceptTime) { this.acceptTime = acceptTime; }
    public LocalDateTime getFinishTime() { return finishTime; }
    public void setFinishTime(LocalDateTime finishTime) { this.finishTime = finishTime; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public String getPublisherName() { return publisherName; }
    public void setPublisherName(String publisherName) { this.publisherName = publisherName; }
    public String getTakerName() { return takerName; }
    public void setTakerName(String takerName) { this.takerName = takerName; }
}

