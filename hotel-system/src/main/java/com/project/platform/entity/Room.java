package com.project.platform.entity;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 房间表
 */
public class Room  {
   /**
    * id
    */
   private Integer id;
   /**
   * hotel_id
   */
   private Integer hotelId;

   private String hotelName;
   /**
   * 关联房型id
   */
   private Integer associationId;

   private String associationName;
   /**
   * 房间号
   */
   private String roomCode;
   /**
   * 状态
   */
   private String status;

   private List<RoomPrices>  roomPrices;

   private String price;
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

   public Integer getAssociationId() {
      return associationId;
   }

   public void setAssociationId(Integer associationId) {
      this.associationId = associationId;
   }

   public String getRoomCode() {
      return roomCode;
   }

   public void setRoomCode(String roomCode) {
      this.roomCode = roomCode;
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

   public String getAssociationName() {
      return associationName;
   }

   public void setAssociationName(String associationName) {
      this.associationName = associationName;
   }

   public List<RoomPrices> getRoomPrices() {
      return roomPrices;
   }

   public void setRoomPrices(List<RoomPrices> roomPrices) {
      this.roomPrices = roomPrices;
   }

   public String getPrice() {
      return price;
   }

   public void setPrice(String price) {
      this.price = price;
   }
}
