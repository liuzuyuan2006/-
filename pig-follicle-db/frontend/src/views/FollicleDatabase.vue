<template>
  <div class="follicle-container">
    <!-- 页面标题 -->
    <el-row :gutter="20">
      <el-col :span="24">
        <el-card class="page-header" shadow="never">
          <h2>批次化母猪卵泡发育B超影像数据库</h2>
          <p>基于300多头母猪响应外源激素的卵巢精细B超影像数据</p>
        </el-card>
      </el-col>
    </el-row>

    <!-- 数据库分类导航 -->
    <el-row :gutter="20" class="category-row">
      <el-col :span="24">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>数据库分类</span>
            </div>
          </template>
          <el-menu
            :default-active="activeCategory"
            class="category-menu"
            mode="horizontal"
            @select="handleCategorySelect"
          >
            <el-menu-item index="1">后备母猪自然发情周期</el-menu-item>
            <el-menu-item index="2">经产母猪哺乳期及断奶后</el-menu-item>
            <el-menu-item index="3">批次化后备母猪</el-menu-item>
            <el-menu-item index="4">批次化经产母猪断奶后</el-menu-item>
            <el-menu-item index="5">卵泡影像与解剖学对比</el-menu-item>
          </el-menu>
        </el-card>
      </el-col>
    </el-row>

    <!-- 数据展示区域 -->
    <el-row :gutter="20" class="content-row">
      <el-col :span="24">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>{{ currentCategory.title }}</span>
              <el-button type="primary" size="small" @click="showDetailDialog">
                <el-icon><View /></el-icon>
                查看详情
              </el-button>
            </div>
          </template>
          
          <!-- 简介 -->
          <div class="category-intro">
            <el-alert
              :title="currentCategory.intro"
              type="info"
              :closable="false"
              show-icon
            />
          </div>

          <!-- 数据表格 -->
          <el-table
            :data="currentCategory.data"
            stripe
            border
            style="width: 100%"
            v-loading="loading"
          >
            <el-table-column prop="stage" label="阶段" width="120" />
            <el-table-column prop="description" label="描述" min-width="300">
              <template #default="scope">
                <div class="description-cell">{{ scope.row.description }}</div>
              </template>
            </el-table-column>
            <el-table-column prop="follicleSize" label="卵泡直径" width="120">
              <template #default="scope">
                <el-tag v-if="scope.row.follicleSize" type="success">
                  {{ scope.row.follicleSize }}
                </el-tag>
                <span v-else>-</span>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="100" fixed="right">
              <template #default="scope">
                <el-button
                  type="primary"
                  size="small"
                  @click="viewDetail(scope.row)"
                >
                  查看
                </el-button>
              </template>
            </el-table-column>
          </el-table>

          <!-- 分页 -->
          <div class="pagination-wrapper">
            <el-pagination
              background
              layout="prev, pager, next, jumper"
              :total="currentCategory.data.length"
              :page-size="10"
            />
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 详情对话框 -->
    <el-dialog
      v-model="detailDialogVisible"
      title="卵泡发育详情"
      width="800px"
      destroy-on-close
    >
      <div class="detail-content">
        <h3>{{ selectedItem.stage }}</h3>
        <p class="detail-description">{{ selectedItem.description }}</p>
        <div v-if="selectedItem.follicleSize" class="detail-size">
          <el-tag type="success" size="large">
            卵泡直径：{{ selectedItem.follicleSize }}
          </el-tag>
        </div>
        <div class="detail-images">
          <p>B超影像：</p>
          <div v-if="selectedItem.image" class="image-container">
            <el-image 
              :src="selectedItem.image" 
              :preview-src-list="[selectedItem.image]"
              fit="contain"
              style="width: 100%; max-height: 400px;"
            >
              <template #error>
                <div class="image-error">
                  <el-icon size="48" color="#909399"><Picture /></el-icon>
                  <p>图片加载失败</p>
                </div>
              </template>
            </el-image>
          </div>
          <div v-else class="image-placeholder">
            <el-icon size="48" color="#909399"><Picture /></el-icon>
            <p>暂无影像数据</p>
          </div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'

const loading = ref(false)
const activeCategory = ref('1')
const detailDialogVisible = ref(false)
const selectedItem = ref({})

// 数据库分类数据
const categoryData = {
  '1': {
    title: '后备母猪自然发情周期的卵泡B超影像',
    intro: '到达初情期的后备母猪，在没有配种或配种后未妊娠的情况下，会表现为周期性发情。发情周期是从一次排卵开始到下一次排卵的时间间隔，可划分为黄体期和卵泡期。',
    data: [
      { stage: 'D1', description: '成熟卵泡破裂排卵，黄体开始形成。', follicleSize: '-', image: '/images/1_1.jpg' },
      { stage: 'D2', description: '黄体内液体减少或消失，黄体开始发育。', follicleSize: '-', image: '/images/1_2.jpg' },
      { stage: 'D3', description: '黄体内部液体减少或消失，黄体继续发育。', follicleSize: '-', image: '/images/1_3.jpg' },
      { stage: 'D4', description: '黄体内部液体减少或消失，黄体继续发育。', follicleSize: '-', image: '/images/1_4.jpg' },
      { stage: 'D5', description: '黄体内部液体消失，结构完全形成。', follicleSize: '-', image: '/images/1_5.jpg' },
      { stage: 'D6', description: '黄体达到最大体积，内部血管生长及黄体细胞分化完毕。', follicleSize: '-', image: '/images/1_6.jpg' },
      { stage: 'D7', description: '黄体稳定存在；出现小卵泡，直径在1～2mm。', follicleSize: '1-2mm', image: '/images/1_7.jpg' },
      { stage: 'D8', description: '黄体稳定存在，小卵泡继续发育，数量增多。', follicleSize: '2-3mm', image: '/images/1_8.jpg' },
      { stage: 'D9', description: '黄体稳定存在，小卵泡继续发育，直径在2～3mm。', follicleSize: '2-3mm', image: '/images/1_9.jpg' },
      { stage: 'D10', description: '存在黄体，小卵泡继续发育，直径在3～4mm左右。', follicleSize: '3-4mm', image: '/images/1_10.jpg' },
      { stage: 'D11', description: '存在黄体，小卵泡开始退化，直径在3mm左右。', follicleSize: '3mm', image: '/images/1_11.jpg' },
      { stage: 'D12', description: '存在黄体，小卵泡直径在1～2mm。', follicleSize: '1-2mm', image: '/images/1_12.jpg' },
      { stage: 'D13', description: '黄体有溶解的迹象，小卵泡直径变小。', follicleSize: '<2mm', image: '/images/1_13.jpg' },
      { stage: 'D14', description: '黄体开始溶解退化，小卵泡开始生长发育，数量增多，卵泡直径在1～2mm。', follicleSize: '1-2mm', image: '/images/1_14.jpg' },
      { stage: 'D15', description: '黄体全部溶解退化，卵泡继续发育，直径在3～4mm。', follicleSize: '3-4mm', image: '/images/1_15.jpg' },
      { stage: 'D16', description: '卵泡继续生长发育，直径在5～6mm，此时处于卵泡募集阶段，仅有少数卵泡将来会发育成优势卵泡。', follicleSize: '5-6mm', image: '/images/1_16.jpg' },
      { stage: 'D17', description: '仅少数卵泡发育成优势卵泡，卵泡液充盈，直径在6mm左右。', follicleSize: '6mm', image: '/images/1_17.jpg' },
      { stage: 'D18', description: '优势卵泡继续发育，直径增大到7mm左右。', follicleSize: '7mm', image: '/images/1_18.jpg' },
      { stage: 'D19-上午', description: '优势卵泡继续发育，直径在8mm左右。', follicleSize: '8mm', image: '/images/1_19-1.jpg' },
      { stage: 'D19-下午', description: '优势卵泡继续发育，直径达到8～9mm。', follicleSize: '8-9mm', image: '/images/1_19-2.jpg' },
      { stage: 'D20-上午', description: '优势卵泡直径在8～9mm。', follicleSize: '8-9mm', image: '/images/1_20-1.jpg' },
      { stage: 'D20-下午', description: '优势卵泡直径在8～9mm左右，卵泡间互相挤压变形（椭圆和多角），此时为排卵前卵泡。', follicleSize: '8-9mm', image: '/images/1_20-2.jpg' },
      { stage: 'D21-上午', description: '多数优势卵泡已排卵，影像中还可见部分卵泡，D20下午与D21上午检查的中间点为排卵时间。', follicleSize: '-', image: '/images/1_21-1.jpg' },
      { stage: 'D21-下午', description: '优势卵泡已排卵，黄体开始发育。', follicleSize: '-', image: '/images/1_21-2.jpg' }
    ]
  },
  '2': {
    title: '经产母猪哺乳期及断奶后自然发情的卵泡B超影像',
    intro: '经产母猪在哺乳期间卵巢上会出现20-30个直径2mm的卵泡群。由于高水平催乳素（PRL）抑制下丘脑释放促性腺激素释放激素（GnRH）分泌，小卵泡生长至5mm左右便停止发育，走向闭锁。断奶后，催乳素（PRL）对下丘脑的抑制解除，GnRH开始分泌，促性腺激素分泌增多，卵泡逐渐发育成熟直至排卵。',
    data: [
      { stage: '哺乳期D7', description: '哺乳期卵泡发育受到抑制，影像中可观察到直径在2～3mm左右的卵泡。', follicleSize: '2-3mm', image: '/images/dn1.jpg' },
      { stage: '哺乳期D14', description: '卵泡生长至3～5mm。', follicleSize: '3-5mm', image: '/images/dn2.jpg' },
      { stage: '哺乳期D21', description: '卵泡发育受到抑制，直径在2～3mm。', follicleSize: '2-3mm', image: '/images/dn3.jpg' },
      { stage: '断奶D1', description: '卵泡开始发育，影像中可见直径在2～3mm的小卵泡。', follicleSize: '2-3mm', image: '/images/dn4.jpg' },
      { stage: '断奶D2', description: '卵泡继续发育，卵泡直径达到3～4mm左右。', follicleSize: '3-4mm', image: '/images/dn5.jpg' },
      { stage: '断奶D3', description: '卵泡继续发育，卵泡直径达到4～5mm左右。', follicleSize: '4-5mm', image: '/images/dn6.jpg' },
      { stage: '断奶D4', description: '少数卵泡发育成优势卵泡，卵泡液充盈直径在6～7mm左右。', follicleSize: '6-7mm', image: '/images/dn7.jpg' },
      { stage: '断奶D5', description: '优势卵泡继续发育卵泡直径增大。', follicleSize: '7-8mm', image: '/images/dn8.jpg' },
      { stage: '断奶D6', description: '优势卵泡继续发育，优势卵泡间互相挤压变形（椭圆和多角）卵泡壁变薄，此时为排卵前卵泡。', follicleSize: '8-9mm' },
      { stage: '断奶D7', description: '优势卵泡已排卵，断奶D6与断奶D7检查的中间点为排卵时间；黄体开始发育。', follicleSize: '-' }
    ]
  },
  '3': {
    title: '批次化后备母猪的卵泡发育B超影像',
    intro: '到达初情期的后备母猪，可以通过饲喂烯丙孕素实现性周期同步化。烯丙孕素是一种口服孕激素类似物，通过作用于下丘脑和垂体，以负反馈调节的形式抑制内源性促性腺激素的生成。停喂烯丙孕素后，在孕马血清促性腺激素（PMSG）作用下，卵泡直径不断增大并形成优势卵泡。',
    data: [
      { stage: 'D0', description: '饲喂烯丙孕素最后一天，卵泡发育被抑制，影像中可见直径在2mm左右的小卵泡。', follicleSize: '2mm', image: '/images/hsj1.jpg' },
      { stage: 'D1', description: '小卵泡开始发育，数量增多，卵泡直径在2-3mm。', follicleSize: '2-3mm', image: '/images/hsj2.jpg' },
      { stage: 'D2', description: '小卵泡继续发育，直径在3～4mm。', follicleSize: '3-4mm', image: '/images/hsj3.jpg' },
      { stage: 'D3', description: '卵泡继续发育，直径增大到4～5mm。', follicleSize: '4-5mm', image: '/images/hsj4.jpg' },
      { stage: 'D4', description: '卵泡继续生长发育，直径在5～6mm，此时处于卵泡募集阶段，仅有少数卵泡将来会发育成优势卵泡。', follicleSize: '5-6mm', image: '/images/hsj5.jpg' },
      { stage: 'D5-上午', description: '少数卵泡发育成优势卵泡，卵泡液充盈，直径在6～7mm。', follicleSize: '6-7mm', image: '/images/hsj6.jpg' },
      { stage: 'D5-下午', description: '优势卵泡继续发育，卵泡直径在6～7mm。', follicleSize: '6-7mm', image: '/images/hsj7.jpg' },
      { stage: 'D6-上午', description: '优势卵泡直径在7mm左右，此时为左右两个卵巢的B超影像。', follicleSize: '7mm', image: '/images/hsj8.jpg' },
      { stage: 'D6-下午', description: '优势卵泡继续发育，直径增大到7mm左右。', follicleSize: '7mm', image: '/images/hsj9.jpg' },
      { stage: 'D6-晚上', description: '优势卵泡继续发育，直径在7～8mm，此时为排卵前卵泡。', follicleSize: '7-8mm', image: '/images/hsj10.jpg' },
      { stage: 'D7-上午', description: '优势卵泡已排卵，数量明显减少，停喂D6晚上和停喂D7上午检查的中间点为排卵时间；黄体开始发育。', follicleSize: '-', image: '/images/hsj11.jpg' },
      { stage: 'D7-下午', description: '优势卵泡已排卵，黄体继续发育。', follicleSize: '-', image: '/images/hsj12.jpg' }
    ]
  },
  '4': {
    title: '批次化经产母猪断奶后的卵泡B超影像',
    intro: '母猪断奶后，在PMSG具有的FSH活性作用下，卵泡直径不断增大并形成优势卵泡。通过GnRH类似物诱导内源性LH的合成与释放，断奶后5d-6d的卵泡成熟泡集中破裂排卵，批次化经产母猪实现同步发情。',
    data: [
      { stage: '断奶D1', description: '断奶后，卵泡开始发育，直径在3～4mm。', follicleSize: '3-4mm', image: '/images/jc1.jpg' },
      { stage: '断奶D2', description: '小卵泡开始发育，直径增大到4mm左右。', follicleSize: '4mm', image: '/images/jc2.jpg' },
      { stage: '断奶D3', description: '卵泡继续生长发育，直径在4～5mm，此时处于卵泡募集阶段，仅有少数卵泡将来会发育成优势卵泡。', follicleSize: '4-5mm', image: '/images/jc3.jpg' },
      { stage: '断奶D4-上午', description: '卵泡继续发育到5mm左右，数量增多。', follicleSize: '5mm', image: '/images/jc4.jpg' },
      { stage: '断奶D4-下午', description: '注射GnRH，卵泡继续发育，直径增大到6mm左右。', follicleSize: '6mm', image: '/images/jc5.jpg' },
      { stage: '断奶D5-上午', description: '少数卵泡发育成优势卵泡，卵泡液充盈，直径在6～7mm。', follicleSize: '6-7mm', image: '/images/jc6.jpg' },
      { stage: '断奶D5-下午', description: '图中可见三个优势卵泡，与上一次检查时相比，优势卵泡数量显著减少，可判定本次（断奶D5下午）检查时间点为排卵时间。', follicleSize: '6-7mm', image: '/images/jc7.jpg' },
      { stage: '断奶D5-晚上', description: '优势卵泡已排卵，黄体开始发育。', follicleSize: '-', image: '/images/jc8.jpg' }
    ]
  },
  '5': {
    title: '批次化后备母猪卵泡B超影像与解剖学特征的对比',
    intro: '基于300多头母猪响应外源激素的卵巢精细B超影像和70多头母猪的解剖学特征关联数据，通过解剖学分类和回声信号比对，建立批次化母猪卵泡发育B超影像标准。',
    data: [
      { stage: '中小卵泡', description: '中小卵泡的B超影像及其对应的解剖学特征。', follicleSize: '2-3mm', image: '/images/jp1.jpg' },
      { stage: '中大卵泡', description: '中大卵泡的B超影像及其对应的解剖学特征，此时处于卵泡募集阶段。', follicleSize: '4-6mm', image: '/images/jp2.jpg' },
      { stage: '排卵前卵泡', description: '排卵前卵泡的B超影像及其对应的解剖学特征，直径接近于10mm，卵泡变形，卵泡壁变薄。', follicleSize: '8-10mm', image: '/images/jp3.jpg' },
      { stage: '红体', description: '红体的B超影像及其对应的解剖学特征，在卵泡破裂后短时间存在，后转化为黄体。', follicleSize: '-', image: '/images/jp4.jpg' },
      { stage: '黄体', description: '黄体的B超影像及其对应的解剖学特征。', follicleSize: '-', image: '/images/jp5.jpg' },
      { stage: '小卵泡黄体', description: '黄体及小卵泡的B超影像及其对应的解剖学特征。因为黄体存在，卵泡无法发育成熟。', follicleSize: '-', image: '/images/jp6.jpg' },
      { stage: '卵泡囊肿', description: '卵泡囊肿的B超影像及其对应的解剖学特征。此时卵泡的直径已超过10mm，最大可达20～30mm。', follicleSize: '>10mm', image: '/images/jp7.jpg' }
    ]
  }
}

const currentCategory = computed(() => {
  return categoryData[activeCategory.value] || categoryData['1']
})

const handleCategorySelect = (index) => {
  activeCategory.value = index
  loading.value = true
  setTimeout(() => {
    loading.value = false
  }, 300)
}

const viewDetail = (row) => {
  selectedItem.value = row
  detailDialogVisible.value = true
}

const showDetailDialog = () => {
  if (currentCategory.value.data.length > 0) {
    selectedItem.value = currentCategory.value.data[0]
    detailDialogVisible.value = true
  }
}
</script>

<style scoped>
.follicle-container {
  max-width: 1400px;
  margin: 0 auto;
}

.page-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  margin-bottom: 20px;
}

.page-header h2 {
  margin-bottom: 10px;
}

.page-header p {
  opacity: 0.9;
}

.category-row {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 16px;
  font-weight: bold;
}

.category-menu {
  border-bottom: none;
  justify-content: center;
}

.content-row {
  margin-bottom: 20px;
}

.category-intro {
  margin-bottom: 20px;
}

.description-cell {
  line-height: 1.6;
}

.pagination-wrapper {
  margin-top: 20px;
  display: flex;
  justify-content: center;
}

.detail-content {
  padding: 20px;
}

.detail-content h3 {
  margin-bottom: 15px;
  color: #303133;
}

.detail-description {
  line-height: 1.8;
  margin-bottom: 20px;
  color: #606266;
}

.detail-size {
  margin-bottom: 20px;
}

.detail-images {
  margin-top: 20px;
}

.image-placeholder {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 200px;
  background-color: #f5f7fa;
  border-radius: 8px;
  margin-top: 10px;
}

.image-placeholder p {
  margin-top: 10px;
  color: #909399;
}

.image-container {
  margin-top: 10px;
  border-radius: 8px;
  overflow: hidden;
  background-color: #f5f7fa;
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 200px;
}

.image-error {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 200px;
}

.image-error p {
  margin-top: 10px;
  color: #909399;
}
</style>
