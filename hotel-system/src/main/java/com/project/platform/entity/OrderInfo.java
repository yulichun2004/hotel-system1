package com.project.platform.entity;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 订单表
 */
public class OrderInfo  {
   /**
    * id
    */
   private Integer id;
   /**
   * 酒店id
   */
   private Integer hotelId;

   private String hotelName;

   private Hotel hotel;
   /**
   * 用户id
   */
   private Integer userId;

   private String userName;

   private User user;
   /**
   * 房型ID
   */
   private Integer roomTypeId;

   private String roomTypeName;

   private RoomType roomType;
   /**
   * 实际入住房间ID
   */
   private Integer roomId;
   private String roomCode;
   /**
   * 入住日期
   */
   private String checkInDate;
   /**
   * 退房日期
   */
   private String checkOutDate;
   /**
   * 总金额
   */
   private Float totalAmount;
   /**
   * 状态
   */
   private String status;

   private String typeCode;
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

   public Integer getRoomTypeId() {
      return roomTypeId;
   }

   public void setRoomTypeId(Integer roomTypeId) {
      this.roomTypeId = roomTypeId;
   }

   public Integer getRoomId() {
      return roomId;
   }

   public void setRoomId(Integer roomId) {
      this.roomId = roomId;
   }

   public String getCheckInDate() {
      return checkInDate;
   }

   public void setCheckInDate(String checkInDate) {
      this.checkInDate = checkInDate;
   }

   public String getCheckOutDate() {
      return checkOutDate;
   }

   public void setCheckOutDate(String checkOutDate) {
      this.checkOutDate = checkOutDate;
   }

   public Float getTotalAmount() {
      return totalAmount;
   }

   public void setTotalAmount(Float totalAmount) {
      this.totalAmount = totalAmount;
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

   public Hotel getHotel() {
      return hotel;
   }

   public void setHotel(Hotel hotel) {
      this.hotel = hotel;
   }

   public String getUserName() {
      return userName;
   }

   public void setUserName(String userName) {
      this.userName = userName;
   }

   public User getUser() {
      return user;
   }

   public void setUser(User user) {
      this.user = user;
   }

   public String getRoomTypeName() {
      return roomTypeName;
   }

   public void setRoomTypeName(String roomTypeName) {
      this.roomTypeName = roomTypeName;
   }

   public RoomType getRoomType() {
      return roomType;
   }

   public void setRoomType(RoomType roomType) {
      this.roomType = roomType;
   }

   public String getRoomCode() {
      return roomCode;
   }

   public void setRoomCode(String roomCode) {
      this.roomCode = roomCode;
   }

   public String getTypeCode() {
      return typeCode;
   }

   public void setTypeCode(String typeCode) {
      this.typeCode = typeCode;
   }
}
