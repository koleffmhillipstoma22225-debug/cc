
<template>
  <div>
    <h2>智能选药系统</h2>
    <input v-model="input" placeholder="请输入症状"/>
    <select v-model="userType">
      <option>普通</option>
      <option>老人</option>
    </select>
    <button @click="search">推荐</button>

    <h3>推荐药品</h3>
    <ul>
      <li v-for="d in drugs" :key="d.id">{{ d.name }}</li>
    </ul>

    <h3>风险提示</h3>
    <ul>
      <li v-for="w in warnings" :key="w">{{ w }}</li>
    </ul>
  </div>
</template>

<script>
import axios from 'axios'
export default {
  data() {
    return {
      input: '',
      userType: '普通',
      drugs: [],
      warnings: []
    }
  },
  methods: {
    async search() {
      const res = await axios.get('http://localhost:8080/drug/recommend', {
        params: { input: this.input, userType: this.userType }
      })
      this.drugs = res.data.drugs
      this.warnings = res.data.warnings
    }
  }
}
</script>
