<template>
  <el-container class="admin-wrapper" style="height: 100%;">
    <el-aside width="200px" class="my-aside">
      <h3 class="title">酒店管理系统</h3>
      <el-menu
          style="width: 100%; overflow: hidden;"
          active-text-color="#409EFF"
          background-color="#000000"
          text-color="white"
          :default-active="useRoute().path"
          @select="handleMenuSelect"
          router>
        <el-menu-item index="/admin">
          <el-icon>
            <HomeOutlined/>
          </el-icon>
          <span>首页</span>
        </el-menu-item>
        <el-menu-item index="/admin/hotel">
          <el-icon>
            <OfficeBuilding/>
          </el-icon>
          <span>酒店管理</span>
        </el-menu-item>
        <el-sub-menu index="1">
          <template #title>
            <el-icon><Grid /></el-icon>
            <span>客房管理</span>
          </template>
          <el-menu-item index="/admin/roomType">
            <el-icon>
              <Grid/>
            </el-icon>
            <span>房型管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/room">
            <el-icon>
              <House/>
            </el-icon>
            <span>房间管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/roomPrices">
            <el-icon>
              <Coin/>
            </el-icon>
            <span>房价管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/stayHistory">
            <el-icon>
              <User/>
            </el-icon>
            <span>入住记录</span>
          </el-menu-item>
        </el-sub-menu>
        <el-menu-item index="/admin/operation">
          <el-icon>
            <Operation/>
          </el-icon>
          <span>前台运营</span>
        </el-menu-item>
        <el-menu-item index="/admin/orderInfo">
          <el-icon>
            <List/>
          </el-icon>
          <span>订单管理</span>
        </el-menu-item>
        <el-sub-menu index="2">
          <template #title>
            <el-icon><Money /></el-icon>
            <span>财务管理</span>
          </template>
          <el-menu-item index="/admin/payment">
            <el-icon>
              <Money/>
            </el-icon>
            <span>订单支付记录</span>
          </el-menu-item>
          <el-menu-item index="/admin/refund">
            <el-icon>
              <RefreshLeft/>
            </el-icon>
            <span>退款管理</span>
          </el-menu-item>
        </el-sub-menu>
        <el-menu-item index="/admin/notice">
          <el-icon>
            <Bell/>
          </el-icon>
          <span>系统通知</span>
        </el-menu-item>
        <el-menu-item index="/admin/visitor">
          <el-icon>
            <UserFilled/>
          </el-icon>
          <span>访客登记</span>
        </el-menu-item>
        <el-sub-menu index="3">
          <template #title>
            <el-icon><Tools /></el-icon>
            <span>服务管理</span>
          </template>
          <el-menu-item index="/admin/repair">
            <el-icon>
              <Tools/>
            </el-icon>
            <span>维修申请</span>
          </el-menu-item>
          <el-menu-item index="/admin/cleanRequest">
            <el-icon>
              <Setting/>
            </el-icon>
            <span>清理申请</span>
          </el-menu-item>
        </el-sub-menu>
        <el-sub-menu index="4">
          <template #title>
            <el-icon><User /></el-icon>
            <span>用户管理</span>
          </template>
          <el-menu-item index="/admin/admin">
            <el-icon>
              <Lock/>
            </el-icon>
            <span>管理员管理</span>
          </el-menu-item>
          <el-menu-item index="/admin/user">
            <el-icon>
              <User/>
            </el-icon>
            <span>用户信息</span>
          </el-menu-item>
        </el-sub-menu>
        <el-menu-item index="/admin/ai">
          <el-icon>
            <DataBoard/>
          </el-icon>
          <span>AI助手</span>
        </el-menu-item>
      </el-menu>
    </el-aside>
    <el-container>

      <el-header height="60px">
        <el-row :gutter="5">
          <el-col :span="6" style="margin-top: 20px;">
            <el-space>
<!--              <router-link to="/admin">-->
<!--                <HomeOutlined/>-->
<!--              </router-link>-->
            </el-space>
          </el-col>
          <el-col :span="6">
          </el-col>
          <el-col :span="9">
          </el-col>
          <el-col :span="3">
            <div style="text-align: right;">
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
                      <el-dropdown-item divided><span @click="logout">退出登录</span></el-dropdown-item>
                    </el-dropdown-menu>
                  </template>
                </el-dropdown>

              </el-space>
            </div>
          </el-col>
        </el-row>
      </el-header>
      <el-main style="background-color: RGB(245,245,245)" class="my-main">
        <router-view/>
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import tools from "@/utils/tools.js";
import {ref} from "vue";
import router from "@/router/index.js";
import {ElMessage} from "element-plus";
import {useRoute} from 'vue-router';
import {HomeOutlined} from "@ant-design/icons-vue";
import {
  Bell,
  Coin, DataBoard,
  Grid,
  House,
  List,
  Lock,
  Money,
  OfficeBuilding,
  RefreshLeft, Setting,
  User,
  UserFilled, WalletFilled
} from '@element-plus/icons-vue'
import "@/styles/admin.css";
import Visitor from "@/views/front/Visitor.vue";

const isUserLogin = ref(tools.isLogin())
const currentUser = ref(tools.getCurrentUser())
const activeIndex = ref(useRoute().path)

if (currentUser.value === null) {
  window.location.href = "/login"
}
if (currentUser.value && currentUser.value.type === 'USER') {
  router.push({path: "/"})
}
if (currentUser.value && currentUser.value.type === 'FRONT_DESK') {
  router.push({path: "/frontdesk"})
}
if (currentUser.value && currentUser.value.type === 'STAFF') {
  router.push({path: "/staff"})
}
function handleMenuSelect(key, keyPath) {
  activeIndex.value = key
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
  router.push({path: "/admin/editCurrentUser"})
}

function editPassword() {
  router.push({path: "/admin/editPassword"})
}


const isCollapse = ref(true)

</script>

<style scoped>
.title {
  color: white;
  width: 100%;
  text-align: center;
  margin: 15px 5px;
}
.my-main::-webkit-scrollbar {
  display: none; /* 隐藏滚动条 */
}
.my-aside {
  background-color: #000000;
  overflow-x: hidden;
}

.el-menu {
  border-right: 0px;
}
</style>

