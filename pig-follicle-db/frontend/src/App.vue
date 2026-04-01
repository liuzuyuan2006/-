<template>
  <div class="app-container">
    <el-container>
      <!-- 顶部导航 -->
      <el-header class="app-header">
        <div class="header-content">
          <div class="logo">
            <el-icon size="28" color="#fff"><DataLine /></el-icon>
            <span class="logo-text">母猪卵泡发育数据库平台</span>
          </div>
          <el-menu
            :default-active="activeIndex"
            class="nav-menu"
            mode="horizontal"
            background-color="#2c3e50"
            text-color="#fff"
            active-text-color="#ffd04b"
            router
          >
            <el-menu-item index="/">
              <el-icon><HomeFilled /></el-icon>
              <span>首页</span>
            </el-menu-item>
            <el-menu-item index="/follicle">
              <el-icon><DataAnalysis /></el-icon>
              <span>卵泡发育数据库</span>
            </el-menu-item>
            <el-menu-item index="/original">
              <el-icon><Picture /></el-icon>
              <span>原始数据库展示</span>
            </el-menu-item>
            <el-menu-item index="/search">
              <el-icon><Search /></el-icon>
              <span>数据查询</span>
            </el-menu-item>
          </el-menu>
        </div>
      </el-header>

      <!-- 主内容区 -->
      <el-main class="app-main">
        <router-view v-slot="{ Component }">
          <transition name="fade" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </el-main>

      <!-- 底部 -->
      <el-footer class="app-footer">
        <div class="footer-content">
          <p>批次化母猪卵泡发育B超影像数据库查询平台</p>
          <p>技术支持：Vue3 + Element Plus</p>
        </div>
      </el-footer>
    </el-container>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue'
import { useRoute } from 'vue-router'

const route = useRoute()
const activeIndex = ref('/')

watch(() => route.path, (newPath) => {
  activeIndex.value = newPath
}, { immediate: true })
</script>

<style scoped>
.app-container {
  min-height: 100vh;
  background-color: #f5f7fa;
}

.app-header {
  background-color: #2c3e50;
  padding: 0;
  height: 60px;
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 1000;
}

.header-content {
  max-width: 1400px;
  margin: 0 auto;
  display: flex;
  align-items: center;
  justify-content: space-between;
  height: 100%;
  padding: 0 20px;
}

.logo {
  display: flex;
  align-items: center;
  gap: 10px;
}

.logo-text {
  color: #fff;
  font-size: 20px;
  font-weight: bold;
}

.nav-menu {
  border-bottom: none;
}

.app-main {
  margin-top: 60px;
  min-height: calc(100vh - 120px);
  padding: 20px;
  background-color: #f5f7fa;
}

.app-footer {
  background-color: #2c3e50;
  color: #fff;
  text-align: center;
  padding: 20px;
  height: auto;
}

.footer-content p {
  margin: 5px 0;
  font-size: 14px;
}

.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.3s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>
