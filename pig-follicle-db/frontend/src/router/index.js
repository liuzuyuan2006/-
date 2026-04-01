import { createRouter, createWebHistory } from 'vue-router'
import Home from '../views/Home.vue'
import FollicleDatabase from '../views/FollicleDatabase.vue'
import SearchQuery from '../views/SearchQuery.vue'
import OriginalDatabase from '../views/OriginalDatabase.vue'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home,
    meta: { title: '首页' }
  },
  {
    path: '/follicle',
    name: 'FollicleDatabase',
    component: FollicleDatabase,
    meta: { title: '卵泡发育数据库' }
  },
  {
    path: '/original',
    name: 'OriginalDatabase',
    component: OriginalDatabase,
    meta: { title: '原始数据库展示' }
  },
  {
    path: '/search',
    name: 'SearchQuery',
    component: SearchQuery,
    meta: { title: '数据查询' }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  if (to.meta.title) {
    document.title = to.meta.title + ' - 批次化母猪卵泡发育B超影像数据库'
  }
  next()
})

export default router
