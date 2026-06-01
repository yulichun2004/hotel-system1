<template>
  <div class="chart-wrapper">
    <!-- 年份选择器（靠右） -->
    <div class="year-selector">
      <el-row justify="end">
        <el-col :span="6">
          <el-select
              v-model="selectedYear"
              placeholder="请选择年份"
              @change="handleYearChange"
              style="width: 200px"
          >
            <el-option
                v-for="year in yearList"
                :key="year"
                :label="`${year}年`"
                :value="year"
            />
          </el-select>
        </el-col>
      </el-row>
    </div>

    <!-- 图表容器 -->
    <div ref="chart" class="chart-container"></div>
  </div>
</template>

<script setup>
import {ref, onMounted, onBeforeUnmount} from 'vue';
import * as echarts from 'echarts';
import request from "@/utils/http.js";

// 图表实例
const chart = ref(null);
const myChart = ref(null);

// 年份相关数据
const selectedYear = ref(new Date().getFullYear()); // 默认选中当前年份
const yearList = ref(generateYearRange(2020, new Date().getFullYear())); // 生成年份范围（可自定义）

// 生成年份范围数组（示例：2020~当前年）
function generateYearRange(start, end) {
  return Array.from({length: end - start + 1}, (_, i) => start + i);
}

// 获取数据
const fetchData = async (year) => {
  try {
    const {data} = await request.post('/stat/monthlyIncome', {year});

    // 清空旧图表
    myChart.value?.clear();

    // 无数据处理
    if (!data || data.length === 0) {
      myChart.value.setOption({
        title: {
          text: `${year}年暂无收入数据`,
          left: 'center',
          top: 'center',
          textStyle: {color: '#999', fontSize: 16}
        }
      });
      return;
    }

    // 处理数据格式
    const months = data.map(item => item.name.replace(`${year}-`, '')); // 显示简写月份（如"01"）
    const values = data.map(item => item.value);

    // 配置图表
    const option = {
      title: {
        text: `${year}年月度收入趋势`,
        left: 'center',
        textStyle: {fontSize: 16}
      },
      tooltip: {trigger: 'axis'},
      xAxis: {
        type: 'category',
        data: months,
        axisLabel: {rotate: 45}
      },
      yAxis: {
        type: 'value',
        axisLabel: {formatter: '{value} 元'} // 添加单位
      },
      series: [{
        type: 'bar',
        data: values,
        itemStyle: {
          color: '#5470c6',
          borderRadius: [4, 4, 0, 0] // 柱头圆角
        },
        barWidth: '70%'
      }]
    };

    myChart.value.setOption(option);
  } catch (error) {
    console.error('数据加载失败:', error);
  }
};

// 年份变更处理
const handleYearChange = (year) => {
  fetchData(year);
};

// 初始化图表
const initChart = () => {
  myChart.value = echarts.init(chart.value);
  window.addEventListener('resize', () => myChart.value?.resize());
};

onMounted(async () => {
  initChart();
  await fetchData(selectedYear.value); // 初始加载
});

onBeforeUnmount(() => {
  window.removeEventListener('resize', myChart.value?.resize);
  myChart.value?.dispose();
});
</script>

<style scoped>
.chart-wrapper {
  padding: 20px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
}

.year-selector {
  margin-bottom: 20px;
}

.chart-container {
  width: 100%;
  height: 500px;
}
</style>