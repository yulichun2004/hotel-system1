package com.project.platform.entity;

import java.time.LocalDateTime;
/**
 * 用户表
 */
public class User  {
   /**
    * id
    */
   private Integer id;
   /**
   * 用户名
   */
   private String username;
   /**
   * 昵称
   */
   private String nickname;
   /**
   * 密码
   */
   private String password;
   /**
   * 头像
   */
   private String avatarUrl;
   /**
   *  电话
   */
   private String phone;
   /**
   * 邮箱
   */
   private String email;
   /**
   * 余额
   */
   private Float balance;
   /**
   * 状态
   */
   private String status;

   private String idType;

   private String idCard;

   private String idName;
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
   public String getUsername() {
      return username;
   }

   public void setUsername(String username) {
      this.username = username;
   }

   public String getNickname() {
      return nickname;
   }

   public void setNickname(String nickname) {
      this.nickname = nickname;
   }

   public String getPassword() {
      return password;
   }

   public void setPassword(String password) {
      this.password = password;
   }

   public String getAvatarUrl() {
      return avatarUrl;
   }

   public void setAvatarUrl(String avatarUrl) {
      this.avatarUrl = avatarUrl;
   }

   public String getPhone() {
      return phone;
   }

   public void setPhone(String phone) {
      this.phone = phone;
   }

   public String getEmail() {
      return email;
   }

   public void setEmail(String email) {
      this.email = email;
   }

   public Float getBalance() {
      return balance;
   }

   public void setBalance(Float balance) {
      this.balance = balance;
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

   public String getIdType() {
      return idType;
   }

   public void setIdType(String idType) {
      this.idType = idType;
   }

   public String getIdCard() {
      return idCard;
   }

   public void setIdCard(String idCard) {
      this.idCard = idCard;
   }

   public String getIdName() {
      return idName;
   }

   public void setIdName(String idName) {
      this.idName = idName;
   }
}
