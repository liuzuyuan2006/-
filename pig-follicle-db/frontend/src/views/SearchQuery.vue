<template>
  <div class="search-container">
    <!-- 页面标题 -->
    <el-row :gutter="20">
      <el-col :span="24">
        <el-card class="page-header" shadow="never">
          <h2>数据查询</h2>
          <p>支持多维度查询卵泡发育数据</p>
        </el-card>
      </el-col>
    </el-row>

    <!-- 搜索条件 -->
    <el-row :gutter="20" class="search-row">
      <el-col :span="24">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>查询条件</span>
            </div>
          </template>
          
          <el-form :model="searchForm" label-width="100px" class="search-form">
            <el-row :gutter="20">
              <el-col :xs="24" :sm="12" :md="8">
                <el-form-item label="数据库类型">
                  <el-select v-model="searchForm.databaseType" placeholder="请选择数据库类型" clearable style="width: 100%">
                    <el-option label="后备母猪自然发情周期" value="1" />
                    <el-option label="经产母猪哺乳期及断奶后" value="2" />
                    <el-option label="批次化后备母猪" value="3" />
                    <el-option label="批次化经产母猪断奶后" value="4" />
                    <el-option label="卵泡影像与解剖学对比" value="5" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :xs="24" :sm="12" :md="8">
                <el-form-item label="发育阶段">
                  <el-select v-model="searchForm.stage" placeholder="请选择发育阶段" clearable style="width: 100%">
                    <el-option label="D1-D5" value="early" />
                    <el-option label="D6-D10" value="middle" />
                    <el-option label="D11-D15" value="late" />
                    <el-option label="D16-D21" value="ovulation" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :xs="24" :sm="12" :md="8">
                <el-form-item label="卵泡直径">
                  <el-select v-model="searchForm.follicleSize" placeholder="请选择卵泡直径" clearable style="width: 100%">
                    <el-option label="< 3mm" value="small" />
                    <el-option label="3-5mm" value="medium" />
                    <el-option label="5-7mm" value="large" />
                    <el-option label="7-10mm" value="mature" />
                    <el-option label="> 10mm" value="cyst" />
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>
            <el-row :gutter="20">
              <el-col :xs="24" :sm="12" :md="8">
                <el-form-item label="关键词">
                  <el-input
                    v-model="searchForm.keyword"
                    placeholder="请输入关键词搜索"
                    clearable
                  >
                    <template #prefix>
                      <el-icon><Search /></el-icon>
                    </template>
                  </el-input>
                </el-form-item>
              </el-col>
              <el-col :xs="24" :sm="12" :md="16">
                <el-form-item>
                  <el-button type="primary" @click="handleSearch">
                    <el-icon><Search /></el-icon>
                    查询
                  </el-button>
                  <el-button @click="handleReset">
                    <el-icon><RefreshRight /></el-icon>
                    重置
                  </el-button>
                  <el-button type="success" @click="handleExport">
                    <el-icon><Download /></el-icon>
                    导出Excel
                  </el-button>
                </el-form-item>
              </el-col>
            </el-row>
          </el-form>
        </el-card>
      </el-col>
    </el-row>

    <!-- 搜索结果 -->
    <el-row :gutter="20" class="result-row">
      <el-col :span="24">
        <el-card shadow="hover">
          <template #header>
            <div class="card-header">
              <span>查询结果</span>
              <el-tag type="info">共 {{ searchResults.length }} 条记录</el-tag>
            </div>
          </template>
          
          <el-table
            :data="paginatedResults"
            stripe
            border
            style="width: 100%"
            v-loading="loading"
          >
            <el-table-column type="index" label="序号" width="60" align="center" />
            <el-table-column prop="databaseType" label="数据库类型" width="180">
              <template #default="scope">
                <el-tag :type="getDatabaseTypeTag(scope.row.databaseType)">
                  {{ getDatabaseTypeLabel(scope.row.databaseType) }}
                </el-tag>
              </template>
            </el-table-column>
            <el-table-column prop="stage" label="阶段" width="120" />
            <el-table-column prop="description" label="描述" min-width="250">
              <template #default="scope">
                <div class="description-cell">{{ scope.row.description }}</div>
              </template>
            </el-table-column>
            <el-table-column prop="follicleSize" label="卵泡直径" width="100" align="center">
              <template #default="scope">
                <el-tag v-if="scope.row.follicleSize" :type="getSizeTag(scope.row.follicleSize)">
                  {{ scope.row.follicleSize }}
                </el-tag>
                <span v-else>-</span>
              </template>
            </el-table-column>
            <el-table-column label="影像预览" width="120" align="center">
              <template #default="scope">
                <div class="image-preview-cell" @click="viewDetail(scope.row)">
                  <el-image
                    v-if="scope.row.image"
                    :src="scope.row.image"
                    fit="cover"
                    class="table-image"
                    :preview-src-list="[scope.row.image]"
                  >
                    <template #error>
                      <div class="image-error">无图</div>
                    </template>
                  </el-image>
                  <div v-else class="no-image">暂无图片</div>
                </div>
              </template>
            </el-table-column>
            <el-table-column label="操作" width="120" fixed="right" align="center">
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
              v-model:current-page="currentPage"
              v-model:page-size="pageSize"
              background
              layout="total, sizes, prev, pager, next, jumper"
              :total="searchResults.length"
              :page-sizes="[10, 20, 50, 100]"
              @size-change="handleSizeChange"
              @current-change="handleCurrentChange"
            />
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- 详情对话框 -->
    <el-dialog
      v-model="detailDialogVisible"
      title="数据详情"
      width="800px"
      destroy-on-close
    >
      <div class="detail-content">
        <el-descriptions :column="2" border>
          <el-descriptions-item label="数据库类型" :span="2">
            {{ getDatabaseTypeLabel(selectedItem.databaseType) }}
          </el-descriptions-item>
          <el-descriptions-item label="发育阶段">
            {{ selectedItem.stage }}
          </el-descriptions-item>
          <el-descriptions-item label="卵泡直径">
            <el-tag v-if="selectedItem.follicleSize" type="success">
              {{ selectedItem.follicleSize }}
            </el-tag>
            <span v-else>-</span>
          </el-descriptions-item>
          <el-descriptions-item label="详细描述" :span="2">
            {{ selectedItem.description }}
          </el-descriptions-item>
        </el-descriptions>
        
        <div class="detail-images" v-if="selectedItem.image">
          <h4>B超影像</h4>
          <div class="detail-image-wrapper">
            <el-image
              :src="selectedItem.image"
              fit="contain"
              :preview-src-list="[selectedItem.image]"
              class="detail-image"
            >
              <template #error>
                <div class="image-error-large">图片加载失败</div>
              </template>
            </el-image>
          </div>
        </div>
        <div v-else class="no-detail-image">
          <el-icon size="48" color="#909399"><Picture /></el-icon>
          <p>暂无影像数据</p>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, computed, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import * as XLSX from 'xlsx'

const loading = ref(false)
const currentPage = ref(1)
const pageSize = ref(10)
const detailDialogVisible = ref(false)
const selectedItem = ref({})

const searchForm = reactive({
  databaseType: '',
  stage: '',
  follicleSize: '',
  keyword: ''
})

// 模拟数据 - 添加图片路径
const allData = ref([
  { databaseType: '1', stage: 'D1', description: '成熟卵泡破裂排卵，黄体开始形成。', follicleSize: '-', image: '/images/1_1.jpg' },
  { databaseType: '1', stage: 'D2', description: '黄体内液体减少，黄体开始发育。', follicleSize: '-', image: '/images/1_2.jpg' },
  { databaseType: '1', stage: 'D3', description: '黄体内部液体减少，黄体继续发育。', follicleSize: '-', image: '/images/1_3.jpg' },
  { databaseType: '1', stage: 'D4', description: '黄体内部液体减少，黄体继续发育。', follicleSize: '-', image: '/images/1_4.jpg' },
  { databaseType: '1', stage: 'D5', description: '黄体内部液体消失，结构完全形成。', follicleSize: '-', image: '/images/1_5.jpg' },
  { databaseType: '1', stage: 'D6', description: '黄体达到最大体积，内部血管生长及黄体细胞分化完毕。', follicleSize: '-', image: '/images/1_6.jpg' },
  { databaseType: '1', stage: 'D7', description: '黄体稳定存在；出现小卵泡，直径在1～2mm。', follicleSize: '1-2mm', image: '/images/1_7.jpg' },
  { databaseType: '1', stage: 'D8', description: '黄体稳定存在，小卵泡继续发育，数量增多。', follicleSize: '2-3mm', image: '/images/1_8.jpg' },
  { databaseType: '1', stage: 'D9', description: '黄体稳定存在，小卵泡继续发育，直径在2～3mm。', follicleSize: '2-3mm', image: '/images/1_9.jpg' },
  { databaseType: '1', stage: 'D10', description: '存在黄体，小卵泡继续发育，直径在3～4mm左右。', follicleSize: '3-4mm', image: '/images/1_10.jpg' },
  { databaseType: '1', stage: 'D14', description: '黄体开始溶解退化，小卵泡开始生长发育，数量增多，卵泡直径在1～2mm。', follicleSize: '1-2mm', image: '/images/1_14.jpg' },
  { databaseType: '1', stage: 'D15', description: '黄体全部溶解退化，卵泡继续发育，直径在3～4mm。', follicleSize: '3-4mm', image: '/images/1_15.jpg' },
  { databaseType: '1', stage: 'D16', description: '卵泡继续生长发育，直径在5～6mm，此时处于卵泡募集阶段。', follicleSize: '5-6mm', image: '/images/1_16.jpg' },
  { databaseType: '1', stage: 'D17', description: '仅少数卵泡发育成优势卵泡，卵泡液充盈，直径在6mm左右。', follicleSize: '6mm', image: '/images/1_17.jpg' },
  { databaseType: '1', stage: 'D18', description: '优势卵泡继续发育，直径增大到7mm左右。', follicleSize: '7mm', image: '/images/1_18.jpg' },
  { databaseType: '1', stage: 'D19-上午', description: '优势卵泡继续发育，直径在8mm左右。', follicleSize: '8mm', image: '/images/1_19-1.jpg' },
  { databaseType: '1', stage: 'D19-下午', description: '优势卵泡继续发育，直径达到8～9mm。', follicleSize: '8-9mm', image: '/images/1_19-2.jpg' },
  { databaseType: '1', stage: 'D20-上午', description: '优势卵泡直径在8～9mm。', follicleSize: '8-9mm', image: '/images/1_20-1.jpg' },
  { databaseType: '1', stage: 'D20-下午', description: '优势卵泡直径在8～9mm左右，卵泡间互相挤压变形，此时为排卵前卵泡。', follicleSize: '8-9mm', image: '/images/1_20-2.jpg' },
  { databaseType: '1', stage: 'D21-上午', description: '多数优势卵泡已排卵，影像中还可见部分卵泡。', follicleSize: '-', image: '/images/1_21-1.jpg' },
  { databaseType: '1', stage: 'D21-下午', description: '优势卵泡已排卵，黄体开始发育。', follicleSize: '-', image: '/images/1_21-2.jpg' },
  { databaseType: '2', stage: '哺乳期D7', description: '哺乳期卵泡发育受到抑制，影像中可观察到直径在2～3mm左右的卵泡。', follicleSize: '2-3mm', image: '/images/dn1.jpg' },
  { databaseType: '2', stage: '哺乳期D14', description: '卵泡生长至3～5mm。', follicleSize: '3-5mm', image: '/images/dn2.jpg' },
  { databaseType: '2', stage: '哺乳期D21', description: '卵泡发育受到抑制，直径在2～3mm。', follicleSize: '2-3mm', image: '/images/dn3.jpg' },
  { databaseType: '2', stage: '断奶D1', description: '卵泡开始发育，影像中可见直径在2～3mm的小卵泡。', follicleSize: '2-3mm', image: '/images/dn4.jpg' },
  { databaseType: '2', stage: '断奶D2', description: '卵泡继续发育，卵泡直径达到3～4mm左右。', follicleSize: '3-4mm', image: '/images/dn5.jpg' },
  { databaseType: '2', stage: '断奶D3', description: '卵泡继续发育，卵泡直径达到4～5mm左右。', follicleSize: '4-5mm', image: '/images/dn6.jpg' },
  { databaseType: '2', stage: '断奶D4', description: '少数卵泡发育成优势卵泡，卵泡液充盈直径在6～7mm左右。', follicleSize: '6-7mm', image: '/images/dn7.jpg' },
  { databaseType: '2', stage: '断奶D5', description: '优势卵泡继续发育卵泡直径增大。', follicleSize: '7-8mm', image: '/images/dn8.jpg' },
  { databaseType: '3', stage: 'D0', description: '饲喂烯丙孕素最后一天，卵泡发育被抑制，影像中可见直径在2mm左右的小卵泡。', follicleSize: '2mm', image: '/images/hsj1.jpg' },
  { databaseType: '3', stage: 'D1', description: '小卵泡开始发育，数量增多，卵泡直径在2-3mm。', follicleSize: '2-3mm', image: '/images/hsj2.jpg' },
  { databaseType: '3', stage: 'D2', description: '小卵泡继续发育，直径在3～4mm。', follicleSize: '3-4mm', image: '/images/hsj3.jpg' },
  { databaseType: '3', stage: 'D3', description: '卵泡继续发育，直径增大到4～5mm。', follicleSize: '4-5mm', image: '/images/hsj4.jpg' },
  { databaseType: '3', stage: 'D4', description: '卵泡继续生长发育，直径在5～6mm，此时处于卵泡募集阶段。', follicleSize: '5-6mm', image: '/images/hsj5.jpg' },
  { databaseType: '3', stage: 'D5-上午', description: '少数卵泡发育成优势卵泡，卵泡液充盈，直径在6～7mm。', follicleSize: '6-7mm', image: '/images/hsj6.jpg' },
  { databaseType: '3', stage: 'D5-下午', description: '优势卵泡继续发育，卵泡直径在6～7mm。', follicleSize: '6-7mm', image: '/images/hsj7.jpg' },
  { databaseType: '3', stage: 'D6-上午', description: '优势卵泡直径在7mm左右，此时为左右两个卵巢的B超影像。', follicleSize: '7mm', image: '/images/hsj8.jpg' },
  { databaseType: '3', stage: 'D6-下午', description: '优势卵泡继续发育，直径增大到7mm左右。', follicleSize: '7mm', image: '/images/hsj9.jpg' },
  { databaseType: '3', stage: 'D6-晚上', description: '优势卵泡继续发育，直径在7～8mm，此时为排卵前卵泡。', follicleSize: '7-8mm', image: '/images/hsj10.jpg' },
  { databaseType: '3', stage: 'D7-上午', description: '优势卵泡已排卵，数量明显减少，黄体开始发育。', follicleSize: '-', image: '/images/hsj11.jpg' },
  { databaseType: '3', stage: 'D7-下午', description: '优势卵泡已排卵，黄体继续发育。', follicleSize: '-', image: '/images/hsj12.jpg' },
  { databaseType: '4', stage: '断奶D1', description: '断奶后，卵泡开始发育，直径在3～4mm。', follicleSize: '3-4mm', image: '/images/jc1.jpg' },
  { databaseType: '4', stage: '断奶D2', description: '小卵泡开始发育，直径增大到4mm左右。', follicleSize: '4mm', image: '/images/jc2.jpg' },
  { databaseType: '4', stage: '断奶D3', description: '卵泡继续生长发育，直径在4～5mm，此时处于卵泡募集阶段。', follicleSize: '4-5mm', image: '/images/jc3.jpg' },
  { databaseType: '4', stage: '断奶D4-上午', description: '卵泡继续发育到5mm左右，数量增多。', follicleSize: '5mm', image: '/images/jc4.jpg' },
  { databaseType: '4', stage: '断奶D4-下午', description: '卵泡继续发育，直径增大到6mm左右。', follicleSize: '6mm', image: '/images/jc5.jpg' },
  { databaseType: '4', stage: '断奶D5-上午', description: '少数卵泡发育成优势卵泡，卵泡液充盈，直径在6～7mm。', follicleSize: '6-7mm', image: '/images/jc6.jpg' },
  { databaseType: '4', stage: '断奶D5-下午', description: '图中可见三个优势卵泡，与上一次检查时相比，优势卵泡数量显著减少。', follicleSize: '6-7mm', image: '/images/jc7.jpg' },
  { databaseType: '4', stage: '断奶D5-晚上', description: '优势卵泡已排卵，黄体开始发育。', follicleSize: '-', image: '/images/jc8.jpg' },
  { databaseType: '5', stage: '中小卵泡', description: '中小卵泡的B超影像及其对应的解剖学特征。', follicleSize: '2-3mm', image: '/images/jp1.jpg' },
  { databaseType: '5', stage: '中大卵泡', description: '中大卵泡的B超影像及其对应的解剖学特征，此时处于卵泡募集阶段。', follicleSize: '3-5mm', image: '/images/jp2.jpg' },
  { databaseType: '5', stage: '排卵前卵泡', description: '排卵前卵泡的B超影像及其对应的解剖学特征，直径接近于10mm，卵泡变形，卵泡壁变薄。', follicleSize: '8-10mm', image: '/images/jp3.jpg' },
  { databaseType: '5', stage: '红体', description: '红体的B超影像及其对应的解剖学特征，在卵泡破裂后短时间存在，后转化为黄体。', follicleSize: '-', image: '/images/jp4.jpg' },
  { databaseType: '5', stage: '黄体', description: '黄体的B超影像及其对应的解剖学特征。', follicleSize: '-', image: '/images/jp5.jpg' },
  { databaseType: '5', stage: '小卵泡黄体', description: '黄体及小卵泡的B超影像及其对应的解剖学特征。因为黄体存在，卵泡无法发育成熟。', follicleSize: '-', image: '/images/jp6.jpg' },
  { databaseType: '5', stage: '卵泡囊肿', description: '卵泡囊肿的B超影像及其对应的解剖学特征。此时卵泡的直径已超过10mm，最大可达20～30mm。', follicleSize: '>10mm', image: '/images/jp7.jpg' }
])

const searchResults = ref([...allData.value])

const paginatedResults = computed(() => {
  const start = (currentPage.value - 1) * pageSize.value
  const end = start + pageSize.value
  return searchResults.value.slice(start, end)
})

const getDatabaseTypeLabel = (type) => {
  const labels = {
    '1': '后备母猪自然发情周期',
    '2': '经产母猪哺乳期及断奶后',
    '3': '批次化后备母猪',
    '4': '批次化经产母猪断奶后',
    '5': '卵泡影像与解剖学对比'
  }
  return labels[type] || type
}

const getDatabaseTypeTag = (type) => {
  const tags = {
    '1': 'primary',
    '2': 'success',
    '3': 'warning',
    '4': 'danger',
    '5': 'info'
  }
  return tags[type] || ''
}

const getSizeTag = (size) => {
  if (size === '-' || !size) return ''
  if (size.includes('<')) return 'info'
  if (size.includes('>')) return 'danger'
  const num = parseFloat(size)
  if (num < 3) return 'info'
  if (num < 5) return 'success'
  if (num < 7) return 'warning'
  return 'danger'
}

const handleSearch = () => {
  loading.value = true
  
  setTimeout(() => {
    let results = [...allData.value]
    
    if (searchForm.databaseType) {
      results = results.filter(item => item.databaseType === searchForm.databaseType)
    }
    
    if (searchForm.stage) {
      results = results.filter(item => {
        const stage = item.stage.toLowerCase()
        switch (searchForm.stage) {
          case 'early': return stage.includes('d1') || stage.includes('d2') || stage.includes('d3') || stage.includes('d4') || stage.includes('d5')
          case 'middle': return stage.includes('d6') || stage.includes('d7') || stage.includes('d8') || stage.includes('d9') || stage.includes('d10')
          case 'late': return stage.includes('d11') || stage.includes('d12') || stage.includes('d13') || stage.includes('d14') || stage.includes('d15')
          case 'ovulation': return stage.includes('d16') || stage.includes('d17') || stage.includes('d18') || stage.includes('d19') || stage.includes('d20') || stage.includes('d21')
          default: return true
        }
      })
    }
    
    if (searchForm.follicleSize) {
      results = results.filter(item => {
        const size = item.follicleSize
        switch (searchForm.follicleSize) {
          case 'small': return size && (size.includes('<') || parseFloat(size) < 3)
          case 'medium': return size && parseFloat(size) >= 3 && parseFloat(size) < 5
          case 'large': return size && parseFloat(size) >= 5 && parseFloat(size) < 7
          case 'mature': return size && parseFloat(size) >= 7 && parseFloat(size) <= 10
          case 'cyst': return size && (size.includes('>') || parseFloat(size) > 10)
          default: return true
        }
      })
    }
    
    if (searchForm.keyword) {
      const keyword = searchForm.keyword.toLowerCase()
      results = results.filter(item => 
        item.description.toLowerCase().includes(keyword) ||
        item.stage.toLowerCase().includes(keyword)
      )
    }
    
    searchResults.value = results
    currentPage.value = 1
    loading.value = false
    
    ElMessage.success(`查询完成，共找到 ${results.length} 条记录`)
  }, 500)
}

const handleReset = () => {
  searchForm.databaseType = ''
  searchForm.stage = ''
  searchForm.follicleSize = ''
  searchForm.keyword = ''
  searchResults.value = [...allData.value]
  currentPage.value = 1
  ElMessage.info('已重置查询条件')
}

// Excel导出功能
const handleExport = async () => {
  loading.value = true
  try {
    // 准备导出数据
    const exportData = searchResults.value.map((item, index) => ({
      '序号': index + 1,
      '数据库类型': getDatabaseTypeLabel(item.databaseType),
      '发育阶段': item.stage,
      '卵泡直径': item.follicleSize || '-',
      '描述': item.description
    }))
    
    // 创建工作簿
    const wb = XLSX.utils.book_new()
    const ws = XLSX.utils.json_to_sheet(exportData)
    
    // 设置列宽
    ws['!cols'] = [
      { wch: 8 },   // 序号
      { wch: 25 },  // 数据库类型
      { wch: 15 },  // 发育阶段
      { wch: 12 },  // 卵泡直径
      { wch: 60 }   // 描述
    ]
    
    // 下载图片并添加到Excel
    for (let i = 0; i < searchResults.value.length; i++) {
      const item = searchResults.value[i]
      if (item.image) {
        try {
          // 下载图片为base64
          const base64 = await imageToBase64(item.image)
          if (base64) {
            // 计算图片在Excel中的位置
            const row = i + 2 // 跳过表头
            const col = 5      // 第6列（F列）
            
            // 创建图片对象
            const imageId = XLSX.utils.book_new_image(wb, {
              base64: base64,
              filename: `image_${i + 1}.jpg`,
              type: 'jpeg'
            })
            
            // 插入图片到单元格
            XLSX.utils.sheet_add_image(ws, {
              image: imageId,
              range: {
                s: { r: row - 1, c: col }, // 起始位置（0-based）
                e: { r: row + 4, c: col + 2 } // 结束位置，占3行3列
              }
            })
          }
        } catch (error) {
          console.warn('图片下载失败:', error)
        }
      }
    }
    
    // 添加工作表到工作簿
    XLSX.utils.book_append_sheet(wb, ws, '卵泡发育数据')
    
    // 生成文件名
    const date = new Date().toISOString().split('T')[0]
    const fileName = `卵泡发育数据_${date}.xlsx`
    
    // 下载文件
    XLSX.writeFile(wb, fileName)
    
    ElMessage.success(`成功导出 ${exportData.length} 条数据到 ${fileName}，包含图片`)
  } catch (error) {
    console.error('导出失败:', error)
    ElMessage.error('导出失败，请重试')
  } finally {
    loading.value = false
  }
}

// 将图片转换为base64
const imageToBase64 = (url) => {
  return new Promise((resolve, reject) => {
    const img = new Image()
    img.crossOrigin = 'anonymous'
    img.onload = () => {
      const canvas = document.createElement('canvas')
      canvas.width = img.width
      canvas.height = img.height
      const ctx = canvas.getContext('2d')
      ctx.drawImage(img, 0, 0)
      try {
        const base64 = canvas.toDataURL('image/jpeg')
        resolve(base64)
      } catch (error) {
        reject(error)
      }
    }
    img.onerror = () => {
      reject(new Error('图片加载失败'))
    }
    img.src = url
  })
}

const handleSizeChange = (val) => {
  pageSize.value = val
  currentPage.value = 1
}

const handleCurrentChange = (val) => {
  currentPage.value = val
}

const viewDetail = (row) => {
  selectedItem.value = row
  detailDialogVisible.value = true
}
</script>

<style scoped>
.search-container {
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

.search-row {
  margin-bottom: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  font-size: 16px;
  font-weight: bold;
}

.search-form {
  padding: 10px 0;
}

.result-row {
  margin-bottom: 20px;
}

.description-cell {
  line-height: 1.6;
}

/* 图片预览样式 */
.image-preview-cell {
  cursor: pointer;
  display: flex;
  justify-content: center;
  align-items: center;
}

.table-image {
  width: 80px;
  height: 60px;
  border-radius: 4px;
  object-fit: cover;
}

.no-image {
  width: 80px;
  height: 60px;
  background-color: #f5f7fa;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  color: #909399;
}

.image-error {
  width: 80px;
  height: 60px;
  background-color: #f5f7fa;
  border-radius: 4px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 12px;
  color: #909399;
}

.pagination-wrapper {
  margin-top: 20px;
  display: flex;
  justify-content: center;
}

.detail-content {
  padding: 10px;
}

.detail-images {
  margin-top: 20px;
}

.detail-images h4 {
  margin-bottom: 15px;
  color: #303133;
}

.detail-image-wrapper {
  display: flex;
  justify-content: center;
  background-color: #f5f7fa;
  border-radius: 8px;
  padding: 20px;
}

.detail-image {
  max-width: 100%;
  max-height: 400px;
  border-radius: 8px;
}

.image-error-large {
  width: 100%;
  height: 200px;
  background-color: #f5f7fa;
  border-radius: 8px;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 14px;
  color: #909399;
}

.no-detail-image {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  height: 200px;
  background-color: #f5f7fa;
  border-radius: 8px;
  margin-top: 20px;
}

.no-detail-image p {
  margin-top: 10px;
  color: #909399;
}
</style>
