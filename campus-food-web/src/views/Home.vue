<template>
  <div>
    <NavBar />
    <div class="home-container">
      <div class="banner">
        <h1>🎓 校园外卖，美味送到宿舍</h1>
        <p>精选校园周边优质商家，快捷配送</p>
      </div>
      <h2 class="section-title">🏪 推荐商家</h2>
      <el-row :gutter="20">
        <el-col :xs="24" :sm="12" :md="8" :lg="6" v-for="m in merchants" :key="m.id">
          <el-card class="merchant-card" shadow="hover" @click="goDetail(m.id)">
            <div class="merchant-logo">{{ m.name.charAt(0) }}</div>
            <h3>{{ m.name }}</h3>
            <p class="category">{{ m.category }} | {{ m.address }}</p>
            <div class="rating">
              <el-rate :model-value="m.rating" disabled show-score text-color="#ff9900" />
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import NavBar from '@/components/NavBar.vue'
import { merchantApi } from '@/api/merchant'

const router = useRouter()
const merchants = ref([])

const loadMerchants = async () => {
  try {
    const res = await merchantApi.list()
    merchants.value = res
  } catch (e) {}
}

const goDetail = (id) => {
  router.push('/merchant/' + id)
}

onMounted(loadMerchants)
</script>

<style scoped>
.home-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 20px;
}
.banner {
  background: linear-gradient(135deg, #42b883, #35495e);
  color: white;
  padding: 40px;
  border-radius: 12px;
  margin-bottom: 30px;
  text-align: center;
}
.banner h1 { font-size: 28px; margin-bottom: 10px; }
.section-title { margin: 20px 0; color: #333; }
.merchant-card {
  cursor: pointer;
  margin-bottom: 20px;
  text-align: center;
  transition: transform 0.3s;
}
.merchant-card:hover { transform: translateY(-5px); }
.merchant-logo {
  width: 60px;
  height: 60px;
  background: #42b883;
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 24px;
  margin: 0 auto 10px;
}
.category { color: #888; font-size: 13px; margin: 5px 0; }
.rating { margin-top: 8px; }
</style>
