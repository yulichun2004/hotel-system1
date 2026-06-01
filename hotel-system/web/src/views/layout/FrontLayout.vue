<template>
  <el-container class="front-wrapper my-container">
    <el-header class="my-header">
      <el-row class="nav">
        <el-col :span="4" class="logo">
          <div style="text-align: center;padding-top: 10px" @click="router.push('/')">
            <h1 style="color: #000">酒店管理系统</h1>
          </div>
        </el-col>
        <el-col :span="16">
          <div style="text-align: center">
            <el-menu
                :default-active="useRoute().path"
                mode="horizontal"
                router
                @select="handleSelect"
            >
              <el-menu-item index="/index">首页</el-menu-item>
              <el-menu-item index="/hotel">酒店列表</el-menu-item>
              <el-menu-item index="/roomType">房型列表</el-menu-item>
              <el-menu-item index="/orderInfo">我的预定</el-menu-item>
              <el-menu-item index="/notice">通知公告</el-menu-item>
              <el-menu-item index="/personalCenter">服务中心</el-menu-item>
              <!-- 新增AI助手菜单 -->
              <el-menu-item index="/ai">AI助手</el-menu-item>
              <!-- 新增智能定位菜单 -->
              <el-menu-item index="/location">智能定位</el-menu-item>
            </el-menu>
          </div>
        </el-col>
        <el-col :span="4">
          <div style="text-align: center;">
            <el-space style="margin-top: 15px;">
              <el-dropdown v-if="isUserLogin">
                <div>
                  <el-space>
                    <el-avatar style="width: 30px;height: 30px;border-radius: 50%"
                               shape="square" :size="30" :src="currentUser.avatarUrl"></el-avatar>
                    <span style="font-size: 16px">  {{ currentUser.username }}</span></el-space>
                </div>
                <template #dropdown>
                  <el-dropdown-menu>
                    <el-dropdown-item><span @click="editCurrentUser">个人信息</span></el-dropdown-item>
                    <el-dropdown-item><span @click="editPassword">修改密码</span></el-dropdown-item>
                    <el-dropdown-item><span @click="balanceInfo">余额/充值</span></el-dropdown-item>
                    <el-dropdown-item divided><span @click="logout">退出登录</span></el-dropdown-item>
                  </el-dropdown-menu>
                </template>
              </el-dropdown>
            </el-space>
          </div>
        </el-col>
      </el-row>
    </el-header>
    <el-main class="my-main">
      <router-view/>
    </el-main>
  </el-container>
</template>

<script setup>
import tools from "@/utils/tools.js";
import {ref} from "vue";
import router from "@/router/index.js";
import {ElMessage} from "element-plus";
import {useRoute} from "vue-router";
import "@/styles/front.css";

const isUserLogin = ref(tools.isLogin())
const currentUser = ref(tools.getCurrentUser())

if (currentUser.value === null) {
  router.push({path: "/login"})
}
if (currentUser.value && currentUser.value.type === 'STAFF') {
  router.push({path: "/staff"})
}
if (currentUser.value && currentUser.value.type === 'FRONT_DESK') {
  router.push({path: "/frontdesk"})
}
if (currentUser.value && currentUser.value.type === 'ADMIN') {
  router.push({path: "/admin"})
}
function handleSelect(key, keyPath) {
  console.log(key, keyPath);
}
function balanceInfo() {
  router.push({path: "/balanceInfo"})
}
function logout() {
  ElMessage({
    message: '退出登录成功，正在跳转',
    type: 'success'
  });
  localStorage.clear()
  router.push({path: "/login"})
}

function editCurrentUser() {
  router.push({path: "/editCurrentUser"})
}

function editPassword() {
  router.push({path: "/editPassword"})
}
</script>

<style scoped>
.my-container {
  display: flex;
  flex-direction: column;
  height: 100vh; /* 例如，设置为视窗的高度 */
}

.my-header {

}

.el-menu.el-menu--horizontal {
  border-bottom: none;
}

.my-main {
  /* flex-grow: 1;  让子元素占据剩余空间 */
  background: rgb(245, 245, 245);
}
.my-main::-webkit-scrollbar {
  display: none; /* 隐藏滚动条 */
}
.my-footer {
  font-size: 14px;
  padding: 10px;
  color: #999;
  background-color: white;
  text-align: center;
}
</style>