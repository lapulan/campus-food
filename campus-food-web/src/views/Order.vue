<template>
  <div>
    <NavBar />
    <div class="order-container">
      <h2>📋 我的订单</h2>
      <el-empty v-if="!orders || orders.length === 0" description="暂无订单" />
      <el-card v-for="o in orders" :key="o.id" class="order-item" shadow="hover">
        <div class="order-header">
          <span class="order-no">订单号：{{ o.orderNo }}</span>
          <el-tag :type="statusType(o.status)">{{ statusText(o.status) }}</el-tag>
        </div>
        <div class="order-body">
          <p>商家：{{ o.merchantName }}</p>
          <p>地址：{{ o.address }}</p>
          <p>下单时间：{{ o.createTime }}</p>
          <div class="dishes">
            <el-tag v-for="d in o.details" :key="d.id" size="small" class="dish-tag">
              {{ d.dishName }} x{{ d.quantity }}
            </el-tag>
          </div>
        </div>
        <div class="order-footer">
          <span class="total">合计：¥{{ o.totalAmount }}</span>
          <el-button v-if="o.status === 4" type="success" size="small" @click="confirmReceive(o.id)">确认收货</el-button>
        </div>
      </el-card>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { ElMessage } from 'element-plus'
import NavBar from '@/components/NavBar.vue'
import { orderApi } from '@/api/order'

const orders = ref([])

const loadOrders = async () => {
  try {
    const res = await orderApi.list()
    orders.value = res
  } catch (e) {}
}

const statusType = (s) => {
  const map = { 1: 'primary', 2: 'warning', 3: '', 4: 'success', 5: 'info' }
  return map[s] || 'info'
}

const statusText = (s) => {
  const map = { 1: '已支付', 2: '已接单', 3: '配送中', 4: '待确认', 5: '已完成' }
  return map[s] || '未知'
}

const confirmReceive = async (orderId) => {
  try {
    await orderApi.updateStatus(orderId, 5)
    ElMessage.success('已确认收货')
    loadOrders()
  } catch (e) {}
}

loadOrders()
</script>

<style scoped>
.order-container {
  max-width: 900px;
  margin: 0 auto;
  padding: 20px;
}
.order-container h2 { margin-bottom: 20px; color: #333; }
.order-item { margin-bottom: 15px; }
.order-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
  padding-bottom: 10px;
  border-bottom: 1px solid #eee;
}
.order-no { color: #888; font-size: 13px; }
.order-body p { margin: 5px 0; color: #555; }
.dishes { margin-top: 10px; }
.dish-tag { margin: 3px; }
.order-footer {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 10px;
  padding-top: 10px;
  border-top: 1px solid #eee;
}
.total { color: #f56c6c; font-size: 18px; font-weight: bold; }
</style>
