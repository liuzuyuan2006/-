<template>
  <div class="original-database">
    <!-- 页面标题 -->
    <div class="header-section">
      <h1>批次化母猪卵泡发育B超影像数据库</h1>
      <div class="header-line"></div>
    </div>

    <!-- 引言部分 -->
    <section class="intro-section">
      <p>全进全出母猪批次化生产是现代生猪养殖的底盘技术，其核心是利用定时输精技术对母猪发情、卵泡发育和排卵进行同步化控制。然而，与欧美相比，我国生猪饲养环境条件较差、饲料霉变比例高、疫病感染与免疫应激等导致母猪群体健康状况整体较差，繁殖性能低，国外定时输精技术在国内猪群应用普遍存在配种分娩率低且不稳定。因此，针对国内母猪群体研制批次化母猪卵泡发育B超影像数据库，揭示卵泡发育规律，对开发适合我国猪群的定时输精技术具有十分重要的意义。</p>
      
      <p>批次化母猪卵泡发育B超影像数据库，基于300多头母猪响应外源激素的卵巢精细B超影像和解剖学特征关联数据建立影像标准，呈现了自然发情和批次化处理的后备母猪及断奶母猪的卵泡发育规律和动态特征，为母猪卵泡发育的研究和批次化繁殖调控技术的开发提供参考数据。</p>
    </section>

    <!-- 数据库分类导航 -->
    <div class="nav-tabs">
      <div 
        v-for="(section, index) in sections" 
        :key="index"
        :class="['nav-tab', { active: activeSection === index }]"
        @click="activeSection = index"
      >
        {{ section.title }}
      </div>
    </div>

    <!-- 内容区域 -->
    <div class="content-area">
      <template v-if="activeSection === 0">
        <!-- 后备母猪自然发情周期 -->
        <section class="database-section">
          <h2>后备母猪自然发情周期的卵泡B超影像</h2>
          <p class="section-desc">到达初情期的后备母猪，在没有配种或配种后未妊娠的情况下，会表现为周期性发情。发情周期是从一次排卵开始到下一次排卵的时间间隔，可划分为黄体期和卵泡期，黄体期从卵泡破裂后开始，黄体逐渐形成并生长至最大体积后又逐渐萎缩、退化为止，持续14-16d；卵泡期从卵泡发育开始至成熟、破裂并排卵，持续5-7d。</p>
          
          <h3>自然条件 - 发情周期</h3>
          <h4>后备母猪自然发情周期的卵泡发育规律</h4>
          
          <div class="stage-grid">
            <div v-for="(item, idx) in naturalCycleData" :key="idx" class="stage-card">
              <div class="stage-header">
                <span class="stage-name">{{ item.stage }}</span>
              </div>
              <div class="stage-image">
                <el-image 
                  :src="item.image" 
                  :preview-src-list="[item.image]"
                  fit="contain"
                  v-if="item.image"
                >
                  <template #error>
                    <div class="image-error">图片加载失败</div>
                  </template>
                </el-image>
                <div v-else class="no-image">暂无图片</div>
              </div>
              <div class="stage-desc">{{ item.description }}</div>
            </div>
          </div>
        </section>
      </template>

      <template v-if="activeSection === 1">
        <!-- 经产母猪哺乳期及断奶后 -->
        <section class="database-section">
          <h2>经产母猪哺乳期及断奶后自然发情的卵泡B超影像</h2>
          <p class="section-desc">经产母猪在哺乳期间卵巢上会出现20-30个直径2mm的卵泡群。由于高水平催乳素（PRL）抑制下丘脑释放促性腺激素释放激素（GnRH）分泌，小卵泡生长至5mm左右便停止发育，走向闭锁。断奶后，催乳素（PRL）对下丘脑的抑制解除，GnRH开始分泌，促性腺激素分泌增多，卵泡逐渐发育成熟直至排卵。</p>
          
          <h3>经产母猪哺乳期的卵泡发育规律</h3>
          <div class="stage-grid">
            <div v-for="(item, idx) in lactationData" :key="idx" class="stage-card">
              <div class="stage-header">
                <span class="stage-name">{{ item.stage }}</span>
              </div>
              <div class="stage-image">
                <el-image 
                  :src="item.image" 
                  :preview-src-list="[item.image]"
                  fit="contain"
                  v-if="item.image"
                >
                  <template #error>
                    <div class="image-error">图片加载失败</div>
                  </template>
                </el-image>
                <div v-else class="no-image">暂无图片</div>
              </div>
              <div class="stage-desc">{{ item.description }}</div>
            </div>
          </div>

          <h3>经产母猪断奶后自然发情的卵泡发育规律</h3>
          <div class="stage-grid">
            <div v-for="(item, idx) in weaningData" :key="idx" class="stage-card">
              <div class="stage-header">
                <span class="stage-name">{{ item.stage }}</span>
              </div>
              <div class="stage-image">
                <el-image 
                  :src="item.image" 
                  :preview-src-list="[item.image]"
                  fit="contain"
                  v-if="item.image"
                >
                  <template #error>
                    <div class="image-error">图片加载失败</div>
                  </template>
                </el-image>
                <div v-else class="no-image">暂无图片</div>
              </div>
              <div class="stage-desc">{{ item.description }}</div>
            </div>
          </div>
        </section>
      </template>

      <template v-if="activeSection === 2">
        <!-- 批次化后备母猪 -->
        <section class="database-section">
          <h2>批次化后备母猪的卵泡发育B超影像</h2>
          <p class="section-desc">到达初情期的后备母猪，可以通过饲喂烯丙孕素实现性周期同步化。烯丙孕素是一种口服孕激素类似物，通过作用于下丘脑和垂体，以负反馈调节的形式抑制内源性促性腺激素的生成，从而在用药阶段抑制大卵泡发育和排卵，但不会阻止正常黄体溶解和小卵泡波发育。停喂烯丙孕素后，在孕马血清促性腺激素（PMSG）具有的促卵泡素（FSH）活性作用下，卵泡直径不断增大并形成优势卵泡；进一步通过GnRH类似物诱导内源性促黄体素（LH）的合成与释放，使成熟卵泡在停喂烯丙孕素后的6d-7d集中排卵，批次化后备母猪实现同步发情配种。</p>
          
          <h3>停喂烯丙孕素后的卵泡发育规律</h3>
          <div class="stage-grid">
            <div v-for="(item, idx) in batchGiltData" :key="idx" class="stage-card">
              <div class="stage-header">
                <span class="stage-name">{{ item.stage }}</span>
              </div>
              <div class="stage-image">
                <el-image 
                  :src="item.image" 
                  :preview-src-list="[item.image]"
                  fit="contain"
                  v-if="item.image"
                >
                  <template #error>
                    <div class="image-error">图片加载失败</div>
                  </template>
                </el-image>
                <div v-else class="no-image">暂无图片</div>
              </div>
              <div class="stage-desc">{{ item.description }}</div>
            </div>
          </div>
        </section>
      </template>

      <template v-if="activeSection === 3">
        <!-- 批次化经产母猪断奶后 -->
        <section class="database-section">
          <h2>批次化经产母猪断奶后的卵泡B超影像</h2>
          <p class="section-desc">母猪断奶后，在PMSG具有的FSH活性作用下，卵泡直径不断增大并形成优势卵泡。通过GnRH类似物诱导内源性LH的合成与释放，断奶后5d-6d的卵泡成熟泡集中破裂排卵，批次化经产母猪实现同步发情。</p>
          
          <h3>批次化经产母猪断奶后的卵泡发育规律</h3>
          <div class="stage-grid">
            <div v-for="(item, idx) in batchSowData" :key="idx" class="stage-card">
              <div class="stage-header">
                <span class="stage-name">{{ item.stage }}</span>
              </div>
              <div class="stage-image">
                <el-image 
                  :src="item.image" 
                  :preview-src-list="[item.image]"
                  fit="contain"
                  v-if="item.image"
                >
                  <template #error>
                    <div class="image-error">图片加载失败</div>
                  </template>
                </el-image>
                <div v-else class="no-image">暂无图片</div>
              </div>
              <div class="stage-desc">{{ item.description }}</div>
            </div>
          </div>
        </section>
      </template>

      <template v-if="activeSection === 4">
        <!-- 卵泡影像与解剖学对比 -->
        <section class="database-section">
          <h2>批次化后备母猪卵泡B超影像与解剖学特征的对比</h2>
          <p class="section-desc">基于300多头母猪响应外源激素的卵巢精细B超影像和70多头母猪的解剖学特征关联数据，通过解剖学分类和回声信号比对，建立批次化母猪卵泡发育B超影像标准。</p>
          
          <h3>卵泡类型及特征</h3>
          <div class="stage-grid comparison-grid">
            <div v-for="(item, idx) in comparisonData" :key="idx" class="stage-card comparison-card">
              <div class="stage-header">
                <span class="stage-name">{{ item.type }}</span>
              </div>
              <div class="comparison-images">
                <div class="comp-image">
                  <p class="comp-label">B超影像</p>
                  <el-image 
                    :src="item.ultrasoundImage" 
                    :preview-src-list="[item.ultrasoundImage, item.anatomyImage]"
                    fit="contain"
                    v-if="item.ultrasoundImage"
                  >
                    <template #error>
                      <div class="image-error">图片加载失败</div>
                    </template>
                  </el-image>
                  <div v-else class="no-image">暂无图片</div>
                </div>
                <div class="comp-image">
                  <p class="comp-label">解剖学特征</p>
                  <el-image 
                    :src="item.anatomyImage" 
                    :preview-src-list="[item.anatomyImage, item.ultrasoundImage]"
                    fit="contain"
                    v-if="item.anatomyImage"
                  >
                    <template #error>
                      <div class="image-error">图片加载失败</div>
                    </template>
                  </el-image>
                  <div v-else class="no-image">暂无图片</div>
                </div>
              </div>
              <div class="stage-desc">{{ item.description }}</div>
            </div>
          </div>
        </section>
      </template>
    </div>

    <!-- 定时输精技术部分 -->
    <section class="tech-section">
      <h2>基于母猪卵泡发育影像数据，研发我国猪群适用的定时输精技术</h2>
      <p>根据数据库揭示的国内批次化母猪卵泡发育和排卵的特殊规律，研制了适合我国猪群和猪场管理要求的系列定时输精新技术：</p>
      
      <div class="tech-cards">
        <div class="tech-card">
          <h3>两点查情定时输精技术</h3>
          <p>外源促排药物可快速诱导 LH 峰，使 87.6% 母猪集中在注射后 24h-48h 排卵，但窗口期外仍有 12.4% 母猪提前或延迟排卵造成漏配，据此增加查情补配，大幅提升配种分娩率（82% vs. 71%），满足部分猪场轻简化生产需求。</p>
        </div>
        <div class="tech-card">
          <h3>诱导发情促排定时输精技术</h3>
          <p>注射 PMSG 72h 部分母猪卵泡尚未充分发育，降低排卵整齐度，而静立发情时卵泡直径更大，是最佳促排时机。据此以发情为依据诱导促排，进一步提高了配种分娩率，达88%，满足大部分猪场以配种分娩率为核心的考核管理要求。</p>
        </div>
      </div>
      
      <p class="tech-summary">两点查情和诱导发情促排定时输精的技术指标均优于国外常用技术。</p>
    </section>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const activeSection = ref(0)

const sections = [
  { title: '后备母猪自然发情周期' },
  { title: '经产母猪哺乳期及断奶后' },
  { title: '批次化后备母猪' },
  { title: '批次化经产母猪断奶后' },
  { title: '卵泡影像与解剖学对比' }
]

// 后备母猪自然发情周期数据
const naturalCycleData = [
  { stage: 'D1', description: '成熟卵泡破裂排卵，黄体（黄箭头）开始形成。', image: '/images/1_1.jpg' },
  { stage: 'D2', description: '黄体内液体减少或消失，黄体（黄箭头）开始发育。', image: '/images/1_2.jpg' },
  { stage: 'D3', description: '黄体内部液体减少或消失，黄体（黄箭头）继续发育。', image: '/images/1_3.jpg' },
  { stage: 'D4', description: '黄体内部液体减少或消失，黄体（黄箭头）继续发育。', image: '/images/1_4.jpg' },
  { stage: 'D5', description: '黄体（黄箭头）内部液体消失，结构完全形成。', image: '/images/1_5.jpg' },
  { stage: 'D6', description: '黄体（黄箭头）达到最大体积，内部血管生长及黄体细胞分化完毕。', image: '/images/1_6.jpg' },
  { stage: 'D7', description: '黄体（黄箭头）稳定存在；出现小卵泡（红箭头），直径在1～2mm。', image: '/images/1_7.jpg' },
  { stage: 'D8', description: '黄体（黄箭头）稳定存在，小卵泡（红箭头）继续发育，数量增多。', image: '/images/1_8.jpg' },
  { stage: 'D9', description: '黄体（黄箭头）稳定存在，小卵泡（红箭头）继续发育，直径在2～3mm。', image: '/images/1_9.jpg' },
  { stage: 'D10', description: '存在黄体（黄箭头），小卵泡（红箭头）继续发育，直径在3～4mm左右。', image: '/images/1_10.jpg' },
  { stage: 'D11', description: '存在黄体（黄箭头），小卵泡（红箭头）开始退化，直径在3mm左右。', image: '/images/1_11.jpg' },
  { stage: 'D12', description: '存在黄体（黄箭头），小卵泡（红箭头）直径在1～2mm。', image: '/images/1_12.jpg' },
  { stage: 'D13', description: '黄体（黄箭头）有溶解的迹象，小卵泡（红箭头）直径变小。', image: '/images/1_13.jpg' },
  { stage: 'D14', description: '黄体开始溶解退化，小卵泡（红箭头）开始生长发育，数量增多，卵泡直径在1～2mm。', image: '/images/1_14.jpg' },
  { stage: 'D15', description: '黄体全部溶解退化，卵泡（红箭头）继续发育，直径在3～4mm。', image: '/images/1_15.jpg' },
  { stage: 'D16', description: '卵泡（红箭头）继续生长发育，直径在5～6mm，此时处于卵泡募集阶段，仅有少数卵泡将来会发育成优势卵泡。', image: '/images/1_16.jpg' },
  { stage: 'D17', description: '仅少数卵泡发育成优势卵泡（红箭头），卵泡液充盈，直径在6mm左右。', image: '/images/1_17.jpg' },
  { stage: 'D18', description: '优势卵泡（红箭头）继续发育，直径增大到7mm左右。', image: '/images/1_18.jpg' },
  { stage: 'D19-上午', description: '优势卵泡（红箭头）继续发育，直径在8mm左右。', image: '/images/1_19-1.jpg' },
  { stage: 'D19-下午', description: '优势卵泡（红箭头）继续发育，直径达到8～9mm。', image: '/images/1_19-2.jpg' },
  { stage: 'D20-上午', description: '优势卵泡（红箭头）直径在8～9mm。', image: '/images/1_20-1.jpg' },
  { stage: 'D20-下午', description: '优势卵泡直径在8～9mm左右，卵泡间互相挤压变形（椭圆和多角），此时为排卵前卵泡（红箭头）。', image: '/images/1_20-2.jpg' },
  { stage: 'D21-上午', description: '多数优势卵泡已排卵，影像中还可见部分卵泡（红箭头），D20下午与D21上午检查的中间点为排卵时间。', image: '/images/1_21-1.jpg' },
  { stage: 'D21-下午', description: '优势卵泡已排卵，黄体（黄箭头）开始发育。', image: '/images/1_21-2.jpg' }
]

// 哺乳期数据
const lactationData = [
  { stage: '哺乳期D7', description: '哺乳期卵泡发育受到抑制，影像中可观察到直径在2～3mm左右的卵泡（红箭头）。', image: '/images/dn1.jpg' },
  { stage: '哺乳期D14', description: '卵泡（红箭头）生长至3～5mm。', image: '/images/dn2.jpg' },
  { stage: '哺乳期D21', description: '卵泡（红箭头）发育受到抑制，直径在2～3mm。', image: '/images/dn3.jpg' }
]

// 断奶后数据
const weaningData = [
  { stage: '断奶D1', description: '卵泡开始发育，影像中可见直径在2～3mm的小卵泡（红箭头）。', image: '/images/dn4.jpg' },
  { stage: '断奶D2', description: '卵泡继续发育，卵泡（红箭头）直径达到3～4mm左右。', image: '/images/dn5.jpg' },
  { stage: '断奶D3', description: '卵泡继续发育，卵泡（红箭头）直径达到4～5mm左右。', image: '/images/dn6.jpg' },
  { stage: '断奶D4', description: '少数卵泡发育成优势卵泡（红箭头），卵泡液充盈直径在6～7mm左右。', image: '/images/dn7.jpg' },
  { stage: '断奶D5', description: '优势卵泡（红箭头）继续发育卵泡直径增大。', image: '/images/dn8.jpg' },
  { stage: '断奶D6', description: '优势卵泡继续发育，优势卵泡间互相挤压变形（椭圆和多角）卵泡壁变薄，此时为排卵前卵泡（红箭头）。', image: '' },
  { stage: '断奶D7', description: '优势卵泡已排卵，断奶D6与断奶D7检查的中间点为排卵时间；黄体（黄箭头）开始发育。', image: '' }
]

// 批次化后备母猪数据
const batchGiltData = [
  { stage: 'D0', description: '饲喂烯丙孕素最后一天，卵泡发育被抑制，影像中可见直径在2mm左右的小卵泡（红箭头）。', image: '/images/hsj1.jpg' },
  { stage: 'D1', description: '小卵泡（红箭头）开始发育，数量增多，卵泡直径在2-3mm。', image: '/images/hsj2.jpg' },
  { stage: 'D2', description: '小卵泡（红箭头）继续发育，直径在3～4mm。', image: '/images/hsj3.jpg' },
  { stage: 'D3', description: '卵泡（红箭头）继续发育，直径增大到4～5mm。', image: '/images/hsj4.jpg' },
  { stage: 'D4', description: '卵泡（红箭头）继续生长发育，直径在5～6mm，此时处于卵泡募集阶段，仅有少数卵泡将来会发育成优势卵泡。', image: '/images/hsj5.jpg' },
  { stage: 'D5-上午', description: '少数卵泡发育成优势卵泡（红箭头），卵泡液充盈，直径在6～7mm。', image: '/images/hsj6.jpg' },
  { stage: 'D5-下午', description: '优势卵泡（红箭头）继续发育，卵泡直径在6～7mm。', image: '/images/hsj7.jpg' },
  { stage: 'D6-上午', description: '优势卵泡（红箭头）直径在7mm左右，此时为左右两个卵巢的B超影像。', image: '/images/hsj8.jpg' },
  { stage: 'D6-下午', description: '优势卵泡（红箭头）继续发育，直径增大到7mm左右。', image: '/images/hsj9.jpg' },
  { stage: 'D6-晚上', description: '优势卵泡（红箭头）继续发育，直径在7～8mm，此时为排卵前卵泡。', image: '/images/hsj10.jpg' },
  { stage: 'D7-上午', description: '优势卵泡已排卵（黄箭头），数量明显减少，停喂D6晚上和停喂D7上午检查的中间点为排卵时间；黄体（黄箭头）开始发育。', image: '/images/hsj11.jpg' },
  { stage: 'D7-下午', description: '优势卵泡已排卵，黄体（黄箭头）继续发育。', image: '/images/hsj12.jpg' }
]

// 批次化经产母猪数据
const batchSowData = [
  { stage: '断奶D1', description: '断奶后，卵泡（红箭头）开始发育，直径在3～4mm。', image: '/images/jc1.jpg' },
  { stage: '断奶D2', description: '小卵泡（红箭头）开始发育，直径增大到4mm左右。', image: '/images/jc2.jpg' },
  { stage: '断奶D3', description: '卵泡（红箭头）继续生长发育，直径在4～5mm，此时处于卵泡募集阶段，仅有少数卵泡将来会发育成优势卵泡。', image: '/images/jc3.jpg' },
  { stage: '断奶D4-上午', description: '卵泡（红箭头）继续发育到5mm左右，数量增多。', image: '/images/jc4.jpg' },
  { stage: '断奶D4-下午（注射GnRH）', description: '卵泡（红箭头）继续发育，直径增大到6mm左右。', image: '/images/jc5.jpg' },
  { stage: '断奶D5-上午', description: '少数卵泡发育成优势卵泡（红箭头），卵泡液充盈，直径在6～7mm。', image: '/images/jc6.jpg' },
  { stage: '断奶D5-下午', description: '图中可见三个优势卵泡（红箭头），与上一次检查时相比，优势卵泡数量显著减少，可判定本次（断奶D5下午）检查时间点为排卵时间。', image: '/images/jc7.jpg' },
  { stage: '断奶D5-晚上', description: '优势卵泡已排卵，黄体（黄箭头）开始发育。', image: '/images/jc8.jpg' }
]

// 对比数据
const comparisonData = [
  { type: '中小卵泡', description: '中小卵泡的B超影像及其对应的解剖学特征，红箭头标注的是中小卵泡。', ultrasoundImage: '/images/jp1.jpg', anatomyImage: '/images/b_pic1.jpg' },
  { type: '中大卵泡', description: '中大卵泡的B超影像及其对应的解剖学特征，红箭头标注的是中大卵泡，此时处于卵泡募集阶段。', ultrasoundImage: '/images/jp2.jpg', anatomyImage: '/images/b_pic2.png' },
  { type: '排卵前卵泡', description: '图片为排卵前卵泡的B超影像及其对应的解剖学特征，红箭头标注的是排卵前卵泡，直径接近于10mm，卵泡变形，卵泡壁变薄。', ultrasoundImage: '/images/jp3.jpg', anatomyImage: '/images/b_pic3.png' },
  { type: '红体', description: '图片为红体的B超影像及其对应的解剖学特征，红箭头标注的是红体，在卵泡破裂后短时间存在，后转化为黄体。', ultrasoundImage: '/images/jp4.jpg', anatomyImage: '/images/b_pic4.jpg' },
  { type: '黄体', description: '图片为黄体的B超影像及其对应的解剖学特征，黄箭头标注的是黄体。', ultrasoundImage: '/images/jp5.jpg', anatomyImage: '/images/b_pic8.jpg' },
  { type: '小卵泡黄体', description: '图片为黄体及小卵泡的B超影像及其对应的解剖学特征，黄箭头标注的是黄体，红箭头标注的是小卵泡。因为黄体存在，卵泡无法发育成熟。', ultrasoundImage: '/images/jp6.jpg', anatomyImage: '' },
  { type: '卵泡囊肿', description: '图片为卵泡囊肿的B超影像及其对应的解剖学特征，红箭头标注的是囊肿卵泡。此时卵泡的直径已超过10mm，最大可达20～30mm。', ultrasoundImage: '/images/jp7.jpg', anatomyImage: '' }
]
</script>

<style scoped>
.original-database {
  max-width: 1400px;
  margin: 0 auto;
  padding: 20px;
}

.header-section {
  text-align: center;
  margin-bottom: 30px;
}

.header-section h1 {
  font-size: 28px;
  color: #303133;
  margin-bottom: 10px;
}

.header-line {
  width: 100px;
  height: 3px;
  background: linear-gradient(90deg, #667eea, #764ba2);
  margin: 0 auto;
}

.intro-section {
  background: #f5f7fa;
  padding: 25px;
  border-radius: 8px;
  margin-bottom: 30px;
  line-height: 1.8;
}

.intro-section p {
  margin-bottom: 15px;
  text-align: justify;
  color: #606266;
}

.intro-section a {
  color: #409eff;
  text-decoration: none;
}

.nav-tabs {
  display: flex;
  flex-wrap: wrap;
  gap: 10px;
  margin-bottom: 30px;
  padding: 15px;
  background: #fff;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
}

.nav-tab {
  padding: 12px 20px;
  background: #f5f7fa;
  border-radius: 6px;
  cursor: pointer;
  transition: all 0.3s;
  font-size: 14px;
  color: #606266;
}

.nav-tab:hover {
  background: #e4e7ed;
}

.nav-tab.active {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
}

.database-section {
  background: #fff;
  padding: 30px;
  border-radius: 8px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.1);
  margin-bottom: 30px;
}

.database-section h2 {
  font-size: 22px;
  color: #303133;
  margin-bottom: 15px;
  padding-bottom: 10px;
  border-bottom: 2px solid #e4e7ed;
}

.database-section h3 {
  font-size: 18px;
  color: #409eff;
  margin: 25px 0 15px;
}

.database-section h4 {
  font-size: 16px;
  color: #606266;
  margin: 20px 0 15px;
}

.section-desc {
  color: #606266;
  line-height: 1.8;
  margin-bottom: 20px;
  text-align: justify;
}

.stage-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
  gap: 20px;
  margin-top: 20px;
}

.comparison-grid {
  grid-template-columns: repeat(auto-fill, minmax(350px, 1fr));
}

.stage-card {
  background: #f5f7fa;
  border-radius: 8px;
  overflow: hidden;
  transition: transform 0.3s, box-shadow 0.3s;
}

.stage-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 24px rgba(0,0,0,0.15);
}

.stage-header {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  padding: 12px 15px;
  font-weight: bold;
}

.stage-image {
  height: 200px;
  background: #fff;
  display: flex;
  align-items: center;
  justify-content: center;
}

.stage-image .el-image {
  width: 100%;
  height: 100%;
}

.no-image, .image-error {
  color: #909399;
  font-size: 14px;
}

.stage-desc {
  padding: 15px;
  font-size: 14px;
  color: #606266;
  line-height: 1.6;
}

.comparison-card .stage-image {
  height: auto;
}

.comparison-images {
  display: grid;
  grid-template-columns: 1fr 1fr;
  gap: 10px;
  padding: 15px;
}

.comp-image {
  text-align: center;
}

.comp-image .el-image {
  width: 100%;
  height: 150px;
  background: #f5f7fa;
  border-radius: 4px;
}

.comp-label {
  font-size: 12px;
  color: #909399;
  margin-bottom: 8px;
}

.tech-section {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: #fff;
  padding: 30px;
  border-radius: 8px;
  margin-top: 30px;
}

.tech-section h2 {
  font-size: 22px;
  margin-bottom: 20px;
  text-align: center;
}

.tech-section > p {
  margin-bottom: 20px;
  line-height: 1.8;
  opacity: 0.95;
}

.tech-cards {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
  gap: 20px;
  margin: 25px 0;
}

.tech-card {
  background: rgba(255,255,255,0.15);
  padding: 20px;
  border-radius: 8px;
  backdrop-filter: blur(10px);
}

.tech-card h3 {
  font-size: 18px;
  margin-bottom: 12px;
  color: #fff;
}

.tech-card p {
  font-size: 14px;
  line-height: 1.7;
  opacity: 0.95;
}

.tech-summary {
  text-align: center;
  font-size: 16px;
  font-weight: bold;
  margin-top: 20px;
  padding-top: 20px;
  border-top: 1px solid rgba(255,255,255,0.3);
}

@media (max-width: 768px) {
  .stage-grid {
    grid-template-columns: 1fr;
  }
  
  .comparison-grid {
    grid-template-columns: 1fr;
  }
  
  .comparison-images {
    grid-template-columns: 1fr;
  }
  
  .nav-tabs {
    flex-direction: column;
  }
  
  .tech-cards {
    grid-template-columns: 1fr;
  }
}
</style>
