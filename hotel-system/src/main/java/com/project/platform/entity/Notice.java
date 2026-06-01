package com.project.platform.entity;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * 系统通知
 */
public class Notice  {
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
   * 管理员id
   */
   private Integer userId;
   /**
    * 用户名
    */
   private String username;
   /**
   * 标题
   */
   private String title;
   /**
   * 内容
   */
   private String content;
   /**
   * 是否发布
   */
   private String isPublished;
   /**
   * 通知类型
   */
   private String typeCode;
   /**
   * 是否已读
   */
   private String isRead;
   /**
   * 发布时间
   */
   private Date publishTime;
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

   public Integer getUserId() {
      return userId;
   }

   public void setUserId(Integer userId) {
      this.userId = userId;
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

   public String getIsPublished() {
      return isPublished;
   }

   public void setIsPublished(String isPublished) {
      this.isPublished = isPublished;
   }

   public String getTypeCode() {
      return typeCode;
   }

   public void setTypeCode(String typeCode) {
      this.typeCode = typeCode;
   }

   public String getIsRead() {
      return isRead;
   }

   public void setIsRead(String isRead) {
      this.isRead = isRead;
   }

   public Date getPublishTime() {
      return publishTime;
   }

   public void setPublishTime(Date publishTime) {
      this.publishTime = publishTime;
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

   public String getUsername() {
      return username;
   }

   public void setUsername(String username) {
      this.username = username;
   }
}
