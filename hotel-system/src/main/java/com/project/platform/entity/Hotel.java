package com.project.platform.entity;

import java.time.LocalDateTime;
/**
 * 酒店信息表
 */
public class Hotel  {
   /**
    * id
    */
   private Integer id;
   /**
   * 酒店名
   */
   private String name;
   /**
   * 地址
   */
   private String address;
   /**
   * 电话
   */
   private String phone;
   /**
   * 酒店图片
   */
   private String image;
   /**
   * 描述
   */
   private String detail;
   /**
   * 标签
   */
   private String tab;
   /**
   * 装修时间
   */
   private String decorationTime;
   /**
   * 类型
   */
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
   public String getName() {
      return name;
   }

   public void setName(String name) {
      this.name = name;
   }

   public String getAddress() {
      return address;
   }

   public void setAddress(String address) {
      this.address = address;
   }

   public String getPhone() {
      return phone;
   }

   public void setPhone(String phone) {
      this.phone = phone;
   }

   public String getImage() {
      return image;
   }

   public void setImage(String image) {
      this.image = image;
   }

   public String getDetail() {
      return detail;
   }

   public void setDetail(String detail) {
      this.detail = detail;
   }

   public String getTab() {
      return tab;
   }

   public void setTab(String tab) {
      this.tab = tab;
   }

   public String getDecorationTime() {
      return decorationTime;
   }

   public void setDecorationTime(String decorationTime) {
      this.decorationTime = decorationTime;
   }

   public String getTypeCode() {
      return typeCode;
   }

   public void setTypeCode(String typeCode) {
      this.typeCode = typeCode;
   }

   public LocalDateTime getCreateTime() {
      return createTime;
   }

   public void setCreateTime(LocalDateTime createTime) {
      this.createTime = createTime;
   }


}
