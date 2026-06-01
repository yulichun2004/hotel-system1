package com.project.platform.entity;

import java.time.LocalDateTime;
/**
 * 入住历史记录
 */
public class StayHistory  {
   /**
    * id
    */
   private Integer id;
   /**
   * 用户id
   */
   private Integer userId;
   /**
    * 用户id
    */
   private String username;
   /**
   * 酒店id
   */
   private Integer hotelId;

   private String hotelName;
   /**
    * 酒店id
    */
   private String hotelname;
   /**
   * 房间id
   */
   private Integer roomId;

   private String roomCode;

   private String status;

   private Integer orderId;
   /**
   * 入住时间
   */
   private String checkinTime;
   /**
   * 退房时间
   */
   private String checkoutTime;

   private int payId;

   private Float PayAmount;

   /**
    * 入住天数
    */
   private String days;

   public Integer getId() {
      return id;
   }

   public void setId(Integer id) {
      this.id = id;
   }
   public Integer getUserId() {
      return userId;
   }

   public void setUserId(Integer userId) {
      this.userId = userId;
   }

   public Integer getHotelId() {
      return hotelId;
   }

   public void setHotelId(Integer hotelId) {
      this.hotelId = hotelId;
   }

   public Integer getRoomId() {
      return roomId;
   }

   public void setRoomId(Integer roomId) {
      this.roomId = roomId;
   }

   public String getCheckinTime() {
      return checkinTime;
   }

   public void setCheckinTime(String checkinTime) {
      this.checkinTime = checkinTime;
   }

   public String getCheckoutTime() {
      return checkoutTime;
   }

   public void setCheckoutTime(String checkoutTime) {
      this.checkoutTime = checkoutTime;
   }

   public String getStatus() {
      return status;
   }

   public void setStatus(String status) {
      this.status = status;
   }

   public String getUsername() {
      return username;
   }

   public void setUsername(String username) {
      this.username = username;
   }

   public String getHotelname() {
      return hotelname;
   }

   public void setHotelname(String hotelname) {
      this.hotelname = hotelname;
   }

   public String getRoomCode() {
      return roomCode;
   }

   public void setRoomCode(String roomCode) {
      this.roomCode = roomCode;
   }

   public int getPayId() {
      return payId;
   }

   public void setPayId(int payId) {
      this.payId = payId;
   }

   public Float getPayAmount() {
      return PayAmount;
   }

   public void setPayAmount(Float payAmount) {
      PayAmount = payAmount;
   }

   public String getDays() {
      return days;
   }

   public void setDays(String days) {
      this.days = days;
   }

   public Integer getOrderId() {
      return orderId;
   }

   public void setOrderId(Integer orderId) {
      this.orderId = orderId;
   }

   public String getHotelName() {
      return hotelName;
   }

   public void setHotelName(String hotelName) {
      this.hotelName = hotelName;
   }
}
