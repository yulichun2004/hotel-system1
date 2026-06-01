<template>
  <div ref="chart" class="chart-container"></div>
</template>

<script setup>
import { ref, onMounted, onBeforeUnmount } from 'vue';
import * as echarts from 'echarts';
import request from "@/utils/http.js";

const chart = ref(null);
let myChart = null;

const initChart = async () => {
  const { data } = await request.get('/stat/occupancyChart');
  const option = {
    title: { text: '房型入住率', left: 'center' },
    tooltip: { trigger: 'item' },
    series: [{
      type: 'pie',
      radius: ['40%', '70%'],
      data: data.map(item => ({
        name: item.name,
        value: item.value
      })),
      emphasis: { itemStyle: { shadowBlur: 10 } }
    }]
  };
  myChart.setOption(option);
};

onMounted(() => {
  myChart = echarts.init(chart.value);
  initChart();
  window.addEventListener('resize', myChart.resize);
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