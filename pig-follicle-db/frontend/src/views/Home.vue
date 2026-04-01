<template>
  <div class="home-container">
    <!-- 欢迎横幅 -->
    <el-row :gutter="20">
      <el-col :span="24">
        <el-card class="welcome-card" shadow="hover">
          <div class="welcome-content">
            <h1 class="main-title">批次化母猪卵泡发育B超影像数据库</h1>
            <p class="subtitle">Pig Follicle Development B-ultrasound Image Database</p>
            <div class="divider"></div>
            <p class="description">
              全进全出母猪批次化生产是现代生猪养殖的底盘技术，其核心是利用定时输精技术对母猪发情、卵泡发育和排卵进行同步化控制。
            </p>
            <el-button type="primary" size="large" @click="$router.push('/follicle')">
              <el-icon><DataAnalysis /></el-icon>
              进入数据库
            </el-button>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 功能卡片 -->
    <el-row :gutter="20" class="feature-row">
      <el-col :xs="24" :sm="12" :md="8">
        <el-card class="feature-card" shadow="hover" @click="$router.push('/follicle')">
          <div class="feature-icon">
            <el-icon size="48" color="#409EFF"><DataAnalysis /></el-icon>
          </div>
          <h3>卵泡发育数据库</h3>
          <p>查看后备母猪、经产母猪等不同阶段的卵泡发育B超影像数据</p>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="12" :md="8">
        <el-card class="feature-card" shadow="hover" @click="$router.push('/search')">
          <div class="feature-icon">
            <el-icon size="48" color="#67C23A"><Search /></el-icon>
          </div>
          <h3>数据查询</h3>
          <p>支持按母猪类型、发育阶段等多维度查询卵泡发育数据</p>
        </el-card>
      </el-col>
      <el-col :xs="24" :sm="12" :md="8">
        <el-card class="feature-card" shadow="hover">
          <div class="feature-icon">
            <el-icon size="48" color="#E6A23C"><TrendCharts /></el-icon>
          </div>
          <h3>数据分析</h3>
          <p>统计分析卵泡发育规律，辅助定时输精技术决策</p>
        </el-card>
      </el-col>
    </el-row>

    <!-- 数据库概览 -->
    <el-row :gutter="20" class="stats-row">
      <el-col :span="24">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>数据库概览</span>
            </div>
          </template>
          <el-row :gutter="20">
            <el-col :xs="12" :sm="6">
              <div class="stat-item">
                <div class="stat-number">300+</div>
                <div class="stat-label">实验母猪数量</div>
              </div>
            </el-col>
            <el-col :xs="12" :sm="6">
              <div class="stat-item">
                <div class="stat-number">70+</div>
                <div class="stat-label">解剖学特征数据</div>
              </div>
            </el-col>
            <el-col :xs="12" :sm="6">
              <div class="stat-item">
                <div class="stat-number">6</div>
                <div class="stat-label">数据库分类</div>
              </div>
            </el-col>
            <el-col :xs="12" :sm="6">
              <div class="stat-item">
                <div class="stat-number">100%</div>
                <div class="stat-label">数据完整度</div>
              </div>
            </el-col>
          </el-row>
        </el-card>
      </el-col>
    </el-row>

    <!-- 数据库分类 -->
    <el-row :gutter="20" class="database-row">
      <el-col :span="24">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>数据库分类</span>
            </div>
          </template>
          <el-timeline>
            <el-timeline-item
              v-for="(item, index) in databaseList"
              :key="index"
              :type="item.type"
              :icon="item.icon"
              :timestamp="item.timestamp"
            >
              <el-card class="timeline-card">
                <h4>{{ item.title }}</h4>
                <p>{{ item.description }}</p>
              </el-card>
            </el-timeline-item>
          </el-timeline>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const databaseList = ref([
  {
    title: '后备母猪自然发情周期的卵泡B超影像',
    description: '记录后备母猪从D1到D21的发情周期卵泡发育全过程',
    timestamp: '发情周期',
    type: 'primary',
    icon: 'Calendar'
  },
  {
    title: '经产母猪哺乳期及断奶后自然发情的卵泡B超影像',
    description: '记录经产母猪哺乳期和断奶后的卵泡发育变化',
    timestamp: '哺乳期/断奶期',
    type: 'success',
    icon: 'FirstAidKit'
  },
  {
    title: '批次化后备母猪的卵泡发育B超影像',
    description: '记录停喂烯丙孕素后备母猪的卵泡发育过程',
    timestamp: '批次化处理',
    type: 'warning',
    icon: 'Timer'
  },
  {
    title: '批次化经产母猪断奶后的卵泡B超影像',
    description: '记录批次化经产母猪断奶后的卵泡发育规律',
    timestamp: '批次化处理',
    type: 'danger',
    icon: 'Opportunity'
  },
  {
    title: '批次化后备母猪卵泡B超影像与解剖学特征的对比',
    description: '对比B超影像与解剖学特征，建立影像标准',
    timestamp: '对比分析',
    type: 'info',
    icon: 'ScaleToOriginal'
  }
])
</script>

<style scoped>
.home-container {
  max-width: 1400px;
  margin: 0 auto;
}

.welcome-card {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  margin-bottom: 20px;
}

.welcome-content {
  text-align: center;
  padding: 40px 20px;
}

.main-title {
  font-size: 32px;
  margin-bottom: 10px;
  font-weight: bold;
}

.subtitle {
  font-size: 16px;
  opacity: 0.9;
  margin-bottom: 20px;
}

.divider {
  width: 100px;
  height: 3px;
  background: rgba(255,255,255,0.5);
  margin: 20px auto;
  border-radius: 2px;
}

.description {
  font-size: 16px;
  line-height: 1.8;
  max-width: 800px;
  margin: 0 auto 30px;
  opacity: 0.95;
}

.feature-row {
  margin-bottom: 20px;
}

.feature-card {
  text-align: center;
  padding: 30px 20px;
  cursor: pointer;
  transition: transform 0.3s;
  height: 100%;
}

.feature-card:hover {
  transform: translateY(-5px);
}

.feature-icon {
  margin-bottom: 20px;
}

.feature-card h3 {
  margin-bottom: 15px;
  color: #303133;
}

.feature-card p {
  color: #606266;
  line-height: 1.6;
}

.stats-row {
  margin-bottom: 20px;
}

.card-header {
  font-size: 18px;
  font-weight: bold;
}

.stat-item {
  text-align: center;
  padding: 20px;
}

.stat-number {
  font-size: 36px;
  font-weight: bold;
  color: #409EFF;
  margin-bottom: 10px;
}

.stat-label {
  font-size: 14px;
  color: #606266;
}

.database-row {
  margin-bottom: 20px;
}

.timeline-card {
  margin-bottom: 10px;
}

.timeline-card h4 {
  margin-bottom: 10px;
  color: #303133;
}

.timeline-card p {
  color: #606266;
  line-height: 1.6;
}
</style>
