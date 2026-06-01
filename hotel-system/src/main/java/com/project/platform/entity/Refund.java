package com.project.platform.entity;

import java.time.LocalDateTime;
/**
 * 退款记录表
 */
public class Refund  {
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
   * 退款金额
   */
   private Float amount;
   /**
   * 退款原因
   */
   private String reason;
   /**
   * status
   */
   private String status;
   /**
   * 处理人
   */
   private String processedBy;
   /**
   * 处理时间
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

   public String getReason() {
      return reason;
   }

   public void setReason(String reason) {
      this.reason = reason;
   }

   public String getStatus() {
      return status;
   }

   public void setStatus(String status) {
      this.status = status;
   }

   public String getProcessedBy() {
      return processedBy;
   }

   public void setProcessedBy(String processedBy) {
      this.processedBy = processedBy;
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
