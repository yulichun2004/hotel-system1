package com.project.platform.entity;

import java.time.LocalDateTime;
/**
 * 访客登记表
 */
public class Visitor  {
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
   * 姓名
   */
   private String name;
   /**
   * 身份证
   */
   private String idCard;
   /**
   * 手机号
   */
   private String phone;
   /**
   * 访问房间
   */
   private String roomId;
   /**
   * 到访时间
   */
   private LocalDateTime visitTime;
   /**
   * 离开时间
   */
   private LocalDateTime leaveTime;
   /**
   * 登记时间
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

   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getIdCard() {
      return idCard;
   }

   public void setIdCard(String idCard) {
      this.idCard = idCard;
   }

   public String getPhone() {
      return phone;
   }

   public void setPhone(String phone) {
      this.phone = phone;
   }

   public String getRoomId() {
      return roomId;
   }

   public void setRoomId(String roomId) {
      this.roomId = roomId;
   }

   public LocalDateTime getVisitTime() {
      return visitTime;
   }

   public void setVisitTime(LocalDateTime visitTime) {
      this.visitTime = visitTime;
   }

   public LocalDateTime getLeaveTime() {
      return leaveTime;
   }

   public void setLeaveTime(LocalDateTime leaveTime) {
      this.leaveTime = leaveTime;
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
}
