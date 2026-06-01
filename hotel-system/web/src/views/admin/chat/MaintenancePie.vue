<template>
  <div ref="chart" class="chart-container"></div>
</template>

<script setup>
import { ref, onMounted, onBeforeUnmount, nextTick } from 'vue';
import * as echarts from 'echarts';
import request from "@/utils/http.js";

const chart = ref(null);
let myChart = null;

const initChart = async () => {
  try {
    const { data } = await request.get('/stat/maintenance');

    const option = {
      title: { text: '维修类型占比', left: 'center' },
      tooltip: { trigger: 'item' },
      series: [{
        type: 'pie',
        roseType: 'radius',
        data: data.map(item => ({
          name: item.name,
          value: item.value
        })),
        animationType: 'scale', // 添加动画确保渲染
        animationEasing: 'elasticOut'
      }]
    };

    myChart.setOption(option);
  } catch (error) {
    console.error('图表初始化失败:', error);
  }
};

onMounted(async () => {
  await nextTick();

  // 容器可见性检查
  if (!chart.value.offsetParent) {
    console.warn('容器处于隐藏状态');
    return;
  }

  myChart = echarts.init(chart.value);
  window.addEventListener('resize', () => myChart.resize());

  await initChart();
});

onBeforeUnmount(() => {
  window.removeEventListener('resize', myChart.resize);
  myChart.dispose();
});
</script>

<style scoped>
.chart-container {
  width: 100%;
  height: 400px;
  min-height: 300px;
  position: relative;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 8px rgba(0,0,0,0.1);
}
</style>