<template>
  <div style="width: 75%;margin: 0 auto" :key="activeName">
    <el-card>
      <el-tabs v-model="activeName" tab-position="left">
        <el-tab-pane label="清理申请" name="cleanRequest">
          <CleanRequest v-if="activeName==='cleanRequest'"></CleanRequest>
        </el-tab-pane>
        <el-tab-pane label="维修申请" name="repair">
          <Repair v-if="activeName==='repair'"></Repair>
        </el-tab-pane>
      </el-tabs>
    </el-card>
    <fab-button
        :unread-messages="unreadCount"
        position="bottom-right"
        color="#673ab7"
        @toggle="handleChatToggle"
    />
    <chat-drawer v-model="drawerVisible"></chat-drawer>
  </div>
</template>

<script setup>
import {ref} from "vue";
import {useRoute} from "vue-router";
import CleanRequest from "@/views/front/personalCenter/CleanRequest.vue";
import Repair from "@/views/front/personalCenter/Repair.vue";

const drawerVisible = ref(false)
const unreadCount = ref(0)

const activeName = ref('cleanRequest')
const route = useRoute()
if (route.query.type) {
  activeName.value = route.query.type
}
//聊天窗口
const handleChatToggle = () => {
  drawerVisible.value = !drawerVisible.value
  console.log(`聊天窗口状态: ${drawerVisible.value ? '打开' : '关闭'}`)
}
</script>

<style>

</style>