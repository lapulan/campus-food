<template>
  <div>
    <NavBar />
    <div class="merchant-container">
      <el-page-header @back="$router.push('/')" :content="merchant?.name" />
      <div class="merchant-info" v-if="merchant">
        <h1>{{ merchant.name }}</h1>
        <p>{{ merchant.category }} | {{ merchant.address }} | 📞 {{ merchant.phone }}</p>
      </div>
      <el-divider />
      <h3>🍽️ 菜品列表</h3>
      <el-empty v-if="dishes.length === 0" description="暂无菜品" />
      <el-row :gutter="15" v-else>
        <el-col :xs="24" :sm="12" :md="8" v-for="d in dishes" :key="d.id">
          <el-card class="dish-card" shadow="hover">
            <div class="dish-img">{{ d.name.charAt(0) }}</div>
            <h4>{{ d.name }}</h4>
            <p class="desc">{{ d.description }}</p>
            <div class="dish-footer">
              <span class="price">¥{{ d.price }}</span>
              <el-button type="primary" size="small" @click="addToCart(d.id)">加入购物车</el-button>
            </div>
          </el-card>
        </el-col>
      </el-row>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import NavBar from '@/components/NavBar.vue'
import { merchantApi } from '@/api/merchant'
import { dishApi } from '@/api/dish'
import { cartApi } from '@/api/cart'

const route = useRoute()
const merchant = ref(null)
const dishes = ref([])
const merchantId = route.params.id

const loadData = async () => {
  try {
    const mRes = await merchantApi.detail(merchantId)
    merchant.value = mRes
    const dRes = await dishApi.listByMerchant(merchantId)
    dishes.value = dRes
  } catch (e) {}
}

const addToCart = async (dishId) => {
  try {
    await cartApi.add(dishId, 1)
    ElMessage.success('已加入购物车')
  } catch (e) {}
}

onMounted(loadData)
</script>

<style scoped>
.merchant-container {
  max-width: 1000px;
  margin: 0 auto;
  padding: 20px;
}
.merchant-info {
  margin: 20px 0;
  padding: 20px;
  background: white;
  border-radius: 8px;
}
.merchant-info h1 { color: #35495e; margin-bottom: 10px; }
.dish-card {
  margin-bottom: 15px;
  text-align: center;
}
.dish-img {
  width: 80px;
  height: 80px;
  background: #f0f9eb;
  color: #42b883;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
  font-size: 28px;
  margin: 0 auto 10px;
}
.dish-card h4 { margin-bottom: 5px; }
.desc { color: #888; font-size: 12px; margin-bottom: 10px; height: 36px; overflow: hidden; }
.dish-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.price { color: #f56c6c; font-size: 18px; font-weight: bold; }
</style>
