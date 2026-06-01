package com.project.platform.entity;

import java.time.LocalDateTime;
/**
 * 支付记录表
 */
public class Payment  {
   /**
    * id
    */
   private Integer id;

   private Integer hotelId;
   /**
   * 订单id
   */
   private Integer orderId;

   private String username;

   /**
   * 支付金额
   */
   private Float amount;
   /**
   * 支付方式
   */
   private String payMethod;
   /**
   * 交易流水
   */
   private String transactionId;
   /**
   * 支付时间
   */
   private LocalDateTime createTime;

   public Integer getId() {
      return id;
   }

   public void setId(Integer id) {
      this.id = id;
   }
   public Integer getOrderId() {
      return orderId;
   }

   public void setOrderId(Integer orderId) {
      this.orderId = orderId;
   }

   public Float getAmount() {
      return amount;
   }

   public void setAmount(Float amount) {
      this.amount = amount;
   }

   public String getPayMethod() {
      return payMethod;
   }

   public void setPayMethod(String payMethod) {
      this.payMethod = payMethod;
   }

   public String getTransactionId() {
      return transactionId;
   }

   public void setTransactionId(String transactionId) {
      this.transactionId = transactionId;
   }

   public LocalDateTime getCreateTime() {
      return createTime;
   }

   public void setCreateTime(LocalDateTime createTime) {
      this.createTime = createTime;
   }

   public String getUsername() {
      return username;
   }

   public void setUsername(String username) {
      this.username = username;
   }

   public Integer getHotelId() {
      return hotelId;
   }

   public void setHotelId(Integer hotelId) {
      this.hotelId = hotelId;
   }
}
