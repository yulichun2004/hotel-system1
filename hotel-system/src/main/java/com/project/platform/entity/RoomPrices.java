package com.project.platform.entity;

import java.time.LocalDateTime;
/**
 * 动态房价表
 */
public class RoomPrices  {
   /**
    * id
    */
   private Integer id;
   /**
   * 房型id
   */
   private Integer typeId;

   private String typeName;
   /**
   * 当日价格
   */
   private String price;

   private String timeStr;

   private Integer hotelId;

   private String hotelName;
   /**
   * 修改时间
   */
   private LocalDateTime updateTime;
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
   public Integer getTypeId() {
      return typeId;
   }

   public void setTypeId(Integer typeId) {
      this.typeId = typeId;
   }


   public String getPrice() {
      return price;
   }

   public void setPrice(String price) {
      this.price = price;
   }

   public LocalDateTime getUpdateTime() {
      return updateTime;
   }

   public void setUpdateTime(LocalDateTime updateTime) {
      this.updateTime = updateTime;
   }

   public LocalDateTime getCreateTime() {
      return createTime;
   }

   public void setCreateTime(LocalDateTime createTime) {
      this.createTime = createTime;
   }

   public String getTypeName() {
      return typeName;
   }

   public void setTypeName(String typeName) {
      this.typeName = typeName;
   }

   public String getTimeStr() {
      return timeStr;
   }

   public void setTimeStr(String timeStr) {
      this.timeStr = timeStr;
   }

   public Integer getHotelId() {
      return hotelId;
   }

   public void setHotelId(Integer hotelId) {
      this.hotelId = hotelId;
   }

   public String getHotelName() {
      return hotelName;
   }

   public void setHotelName(String hotelName) {
      this.hotelName = hotelName;
   }
}
