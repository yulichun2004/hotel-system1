<template>
  <div>
    <!-- 日期选择器 -->
    <el-row justify="end">
      <el-col :span="6">
        <el-date-picker
            v-model="selectedDate"
            type="month"
            placeholder="选择年月"
            format="YYYY-MM"
            value-format="YYYY-MM"
            @change="fetchData"
        />
      </el-col>
    </el-row>
    <!-- 图表容器 -->
    <div ref="chart" class="chart-container"></div>
  </div>
</template>

<script setup>
import {ref, onMounted} from 'vue';
import * as echarts from 'echarts';
import request from "@/utils/http.js";

const chart = ref(null);
const selectedDate = ref(new Date().toISOString().slice(0, 7)); // 默认选中当前年月
const myChart = ref(null);

// 获取数据并更新图表
const fetchData = async () => {
  try {
    const {data} = await request.post('/stat/dailyCheckOutStat', {
      date: selectedDate.value // 将选中的年月传递给后端
    });

    // 处理数据结构
    const xData = data.map(item => item.name); // 提取所有 name 作为 x 轴
    const seriesData = data.map(item => item.value); // 提取所有 value 作为柱状图数据

    // 更新图表
    if (myChart.value) {
      const option = {
        title: {text: `每日退房统计（${selectedDate.value}）`, left: 'center'},
        tooltip: {trigger: 'axis'},
        xAxis: {
          type: 'category',
          data: xData,
          axisLabel: {rotate: 45}
        },
        yAxis: {type: 'value'},
        series: [{
          type: 'bar',
          data: seriesData,
          itemStyle: {color: '#5470c6'},
          barWidth: '60%'
        }]
      };
      myChart.value.setOption(option);
    }
  } catch (error) {
    console.error('获取数据失败:', error);
  }
};

// 初始化图表
onMounted(() => {
  myChart.value = echarts.init(chart.value);
  fetchData(); // 默认加载当前年月的数据
  window.addEventListener('resize', () => myChart.value.resize());
});
</script>

<style scoped>
.chart-container {
  width: 100%;
  height: 400px;
}
</style>