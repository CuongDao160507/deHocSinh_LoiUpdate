<template>
  <h2 style="text-align: center">Thay doi thong tin</h2>
  <form class="container">
    <div class="mb-3">
      <label for="id" class="form-label">ID</label>
      <input type="text" class="form-control" id="id" v-model="hocSinhModel.id" />
    </div>
    <div class="mb-3">
      <label for="tenHocSinh" class="form-label">Ten hoc sinh</label>
      <input type="text" class="form-control" id="tenHocSinh" v-model="hocSinhModel.tenHocSinh" />
    </div>
    <div class="mb-3">
      <label for="tuoi" class="form-label">Tuoi</label>
      <input type="text" class="form-control" id="tuoi" v-model="hocSinhModel.tuoi" />
    </div>
    <div class="mb-3">
      <label for="dangHoc" class="form-label">Dang hoc</label>
      <div class="container">
        <div class="row">
          <div class="col-6">
            <input
              type="radio"
              class="form-check-input"
              id="gioiTinhNam"
              name="gioiTinh"
              value="true"
              v-model="hocSinhModel.dangHoc"
            />
            <label class="form-check-label mx-2" for="gioiTinhNam">DangHoc</label>
          </div>
          <div class="col-6">
            <input
              type="radio"
              class="form-check-input"
              id="gioiTinhNu"
              name="gioiTinh"
              value="false"
              v-model="hocSinhModel.dangHoc"
            />
            <label class="form-check-label mx-2" for="gioiTinhNu">Nu</label>
          </div>
        </div>
      </div>
    </div>
    <div class="mb-3">
      <label for="truong" class="form-label">Truong</label>
      <select class="form-select" id="truong" v-model="hocSinhModel.truong.id">
        <option
          v-for="truong in listTruongHoc"
          :value="truong.id"
          :label="truong.tenTruong"
        ></option>
      </select>
    </div>
    <button class="btn btn-primary" @click="handlerAddHocSinh()" v-if="!isUpdate">Add</button>
    <button class="btn btn-primary" @click="handlerUpdateHocSinh()" v-if="isUpdate">Update</button>
  </form>

  <h2 style="text-align: center">Thong tin hoc sinh</h2>
  <table class="table container">
    <thead>
      <tr>
        <th scope="col">ID</th>
        <th scope="col">Ten hoc sinh</th>
        <th scope="col">Tuoi</th>
        <th scope="col">Dang hoc</th>
        <th scope="col">Truong</th>
        <th scope="col">Hanh dong</th>
      </tr>
    </thead>
    <tbody>
      <tr v-for="hocSinh in listHocSinh" :key="hocSinh.id">
        <td>{{ hocSinh.id }}</td>
        <td>{{ hocSinh.tenHocSinh }}</td>
        <td>{{ hocSinh.tuoi }}</td>
        <td>{{ hocSinh.dangHoc == true ? 'Con hoc' : 'Khong hoc' }}</td>
        <td>{{ hocSinh.truong }}</td>
        <td>
          <button class="btn btn-primary" @click="handlerGetDetail(hocSinh.id)">Detail</button>
          <button
            class="btn btn-primary"
            @click="handlerDeleteHocSinh(hocSinh.id)"
            style="margin-left: 10px"
          >
            Delete
          </button>
        </td>
      </tr>
    </tbody>
  </table>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import {
  fetchAllHocSinh,
  fetchAllTruongHoc,
  fetchHocSinhById,
  addHocSinh,
  updateHocSinh,
  deleteHocSinh,
} from '@/service/hocSinhService'

const listHocSinh = ref([])
const hocSinhModel = ref({
  id: '',
  tenHocSinh: '',
  tuoi: '',
  dangHoc: '',
  truong: {
    id: '',
  },
})

const listTruongHoc = ref([])

const isUpdate = ref(false)

const handleFetchAllData = async () => {
  try {
    listHocSinh.value = await fetchAllHocSinh()
    listTruongHoc.value = await fetchAllTruongHoc()
  } catch (error) {
    console.log(error)
  }
}
onMounted(handleFetchAllData)

const handlerAddHocSinh = async () => {
  try {
    await addHocSinh(hocSinhModel.value)
    await handleFetchAllData()
  } catch (error) {
    console.log(error)
  }
}

const handlerGetDetail = async (id) => {
  try {
    hocSinhModel.value = await fetchHocSinhById(id)
    isUpdate.value = true
  } catch (error) {
    console.log(error)
  }
}

const handlerDeleteHocSinh = async (id) => {
  try {
    await deleteHocSinh(id)
    await handleFetchAllData()
  } catch (error) {
    console.log(error)
  }
}

const handlerUpdateHocSinh = async () => {
  try {
    await updateHocSinh(hocSinhModel.value)
    await handleFetchAllData()
    isUpdate.value = false
  } catch (error) {
    console.log(error)
  }
}
</script>
