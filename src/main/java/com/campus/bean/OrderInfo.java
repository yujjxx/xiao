package com.campus.bean;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderInfo {
    private Integer id;
    private Integer taskId;
    private Integer publisherId;
    private Integer takerId;
    private BigDecimal amount;
    private String status;
    private LocalDateTime payTime;
    private LocalDateTime createTime;

    private String taskTitle;
    private String publisherName;
    private String takerName;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getTaskId() { return taskId; }
    public void setTaskId(Integer taskId) { this.taskId = taskId; }
    public Integer getPublisherId() { return publisherId; }
    public void setPublisherId(Integer publisherId) { this.publisherId = publisherId; }
    public Integer getTakerId() { return takerId; }
    public void setTakerId(Integer takerId) { this.takerId = takerId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getPayTime() { return payTime; }
    public void setPayTime(LocalDateTime payTime) { this.payTime = payTime; }
    public LocalDateTime getCreateTime() { return createTime; }
    public void setCreateTime(LocalDateTime createTime) { this.createTime = createTime; }
    public String getTaskTitle() { return taskTitle; }
    public void setTaskTitle(String taskTitle) { this.taskTitle = taskTitle; }
    public String getPublisherName() { return publisherName; }
    public void setPublisherName(String publisherName) { this.publisherName = publisherName; }
    public String getTakerName() { return takerName; }
    public void setTakerName(String takerName) { this.takerName = takerName; }
}

