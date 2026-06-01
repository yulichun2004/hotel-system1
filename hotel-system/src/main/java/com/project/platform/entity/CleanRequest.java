package com.project.platform.entity;

import java.time.LocalDateTime;
/**
 * 清理申请
 */
public class CleanRequest  {
   /**
    * id
    */
   private Integer id;
   /**
   * 酒店id
   */
   private Integer hotelId;

   private String hotelName;
   /**
   * 申请人
   */
   private Integer requesterId;

   private String requesterName;

   private String relevancename;
   /**
   * 关联id
   */
   private Integer relevanceId;
   /**
   * 标题
   */
   private String title;
   /**
   * 描述
   */
   private String content;
   /**
   * 类型
   */
   private String type;
   /**
   * 紧急程度
   */
   private String urgencyLevel;
   /**
   * 状态
   */
   private String status;
   /**
   * 创建时间
   */
   private LocalDateTime createTime;

   public Integer getId() {
      return id;
   }

   public void setId(Integer id) {
      this.id = id;
   }
   public Integer getHotelId() {
      return hotelId;
   }

   public void setHotelId(Integer hotelId) {
      this.hotelId = hotelId;
   }

   public Integer getRequesterId() {
      return requesterId;
   }

   public void setRequesterId(Integer requesterId) {
      this.requesterId = requesterId;
   }

   public Integer getRelevanceId() {
      return relevanceId;
   }

   public void setRelevanceId(Integer relevanceId) {
      this.relevanceId = relevanceId;
   }

   public String getTitle() {
      return title;
   }

   public void setTitle(String title) {
      this.title = title;
   }

   public String getContent() {
      return content;
   }

   public void setContent(String content) {
      this.content = content;
   }

   public String getType() {
      return type;
   }

   public void setType(String type) {
      this.type = type;
   }

   public String getUrgencyLevel() {
      return urgencyLevel;
   }

   public void setUrgencyLevel(String urgencyLevel) {
      this.urgencyLevel = urgencyLevel;
   }

   public String getStatus() {
      return status;
   }

   public void setStatus(String status) {
      this.status = status;
   }

   public LocalDateTime getCreateTime() {
      return createTime;
   }

   public void setCreateTime(LocalDateTime createTime) {
      this.createTime = createTime;
   }

   public String getHotelName() {
      return hotelName;
   }

   public void setHotelName(String hotelName) {
      this.hotelName = hotelName;
   }

   public String getRequesterName() {
      return requesterName;
   }

   public void setRequesterName(String requesterName) {
      this.requesterName = requesterName;
   }

   public String getRelevancename() {
      return relevancename;
   }

   public void setRelevancename(String relevancename) {
      this.relevancename = relevancename;
   }
}
