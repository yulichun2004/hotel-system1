package com.project.platform.entity;

import java.time.LocalDateTime;
/**
 * 房型表
 */
public class RoomType  {
   /**
    * id
    */
   private Integer id;

   private Integer hotelId;

   private String hotelName;
   /**
   * 名称
   */
   private String name;
   private String image;
   /**
   * 价格
   */
   private String price;
   /**
   * 床型
   */
   private String bedType;
   /**
   * 面积
   */
   private String area;
   /**
   * 最大入住人数
   */
   private Integer maxOccupancy;
   /**
   * 是否有窗
   */
   private String isWindow;

   public Integer getId() {
      return id;
   }

   public void setId(Integer id) {
      this.id = id;
   }
   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getPrice() {
      return price;
   }

   public void setPrice(String price) {
      this.price = price;
   }

   public String getBedType() {
      return bedType;
   }

   public void setBedType(String bedType) {
      this.bedType = bedType;
   }

   public String getArea() {
      return area;
   }

   public void setArea(String area) {
      this.area = area;
   }

   public Integer getMaxOccupancy() {
      return maxOccupancy;
   }

   public void setMaxOccupancy(Integer maxOccupancy) {
      this.maxOccupancy = maxOccupancy;
   }

   public String getIsWindow() {
      return isWindow;
   }

   public void setIsWindow(String isWindow) {
      this.isWindow = isWindow;
   }

   public Integer getHotelId() {
      return hotelId;
   }

   public void setHotelId(Integer hotelId) {
      this.hotelId = hotelId;
   }

   public String getImage() {
      return image;
   }

   public void setImage(String image) {
      this.image = image;
   }

   public String getHotelName() {
      return hotelName;
   }

   public void setHotelName(String hotelName) {
      this.hotelName = hotelName;
   }
}
