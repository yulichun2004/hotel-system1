<template>
  <div>
    <div class="dashboard">
      <el-row :gutter="20">
        <el-col :span="12">
          <RoomOccupancyPie />
        </el-col>
        <el-col :span="12">
          <MaintenancePie />
        </el-col>
      </el-row>

      <el-row :gutter="20">
        <el-col :span="24">
          <DailyOrdersInChart />
        </el-col>
      </el-row>
      <el-row :gutter="20">
        <el-col :span="24">
          <DailyOrdersOutChart />
        </el-col>
      </el-row>

      <el-row>
        <el-col :span="24">
          <IncomeLineChart />
        </el-col>
      </el-row>
    </div>
  </div>
</template>
<script setup>
import {defineComponent, ref} from "vue";
import tools from "@/utils/tools.js";

import MaintenancePie from '@/views/admin/chat/MaintenancePie.vue';
import IncomeLineChart from '@/views/admin/chat/IncomeLineChart.vue';
import RoomOccupancyPie from "@/views/admin/chat/RoomOccupancyPie.vue";
import DailyOrdersInChart from "@/views/admin/chat/DailyOrdersInChart.vue";
import DailyOrdersOutChart from "@/views/admin/chat/DailyOrdersOutChart.vue";


const currentUser = ref(tools.getCurrentUser())
</script>
<style scoped>
.dashboard {
  padding: 20px;
}

.el-row {
  margin-bottom: 20px;

  &:last-child {
    margin-bottom: 0;
  }
}

.el-col {
  border-radius: 4px;
}
</style>