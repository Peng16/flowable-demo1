<template>
  <div class="designer-container">
    <el-card shadow="hover">
      <div class="designer-toolbar">
        <el-button type="primary" @click="saveProcess">保存流程</el-button>
        <el-button type="success" @click="deployProcess">部署流程</el-button>
        <el-button type="warning" @click="exportProcess">导出BPMN</el-button>
      </div>
      <!-- Flowable BPMN设计器 -->
      <div id="processDesigner" style="width: 100%; height: 700px;"></div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import { ElMessage } from 'element-plus'
import request from '@/utils/request'

import BpmnModeler from 'bpmn-js/lib/Modeler'
import propertiesPanelModule from 'bpmn-js-properties-panel'
import camundaModdleDescriptor from 'camunda-bpmn-moddle/resources/camunda'
// 设计器实例
let designer = null
// 初始化设计器
const initDesigner = () => {
  designer = new BpmnModeler({
    container: '#processDesigner',
    propertiesPanel: {
      parent: '#propertiesPanel'
    },
    additionalModules: [
      propertiesPanelModule
    ],
    moddleExtensions: {
      camunda: camundaModdleDescriptor
    }
  })

  // 加载空流程
  designer.importXML('<bpmn:definitions ...></bpmn:definitions>')
}

// 初始化设计器
const initDesigner = () => {
  // 集成Flowable Modeler（简化示例，实际需引入完整设计器）
  // 生产环境建议使用flowable-bpmn-modeler或bpmn-js
  console.log('初始化流程设计器')
  // 此处为占位，实际需引入BPMN设计器库
}

// 保存流程
const saveProcess = async () => {
  try {
    // 获取设计器中的BPMN XML
    // const bpmnXml = designer.getBpmnXml()
    const bpmnXml = '<xml>示例BPMN内容</xml>' // 示例
    await request.post('/api/flowable/process/save', {
      processKey: 'demo-process',
      processName: '示例流程',
      bpmnXml: bpmnXml
    })
    ElMessage.success('流程保存成功')
  } catch (error) {
    ElMessage.error('流程保存失败')
  }
}

// 部署流程
const deployProcess = async () => {
  try {
    // 模拟文件上传
    const formData = new FormData()
    // formData.append('file', file)
    formData.append('category', 'demo')
    await request.post('/api/flowable/process/deploy', formData)
    ElMessage.success('流程部署成功')
  } catch (error) {
    ElMessage.error('流程部署失败')
  }
}

// 导出BPMN
const exportProcess = () => {
  // 获取BPMN XML并下载
  ElMessage.info('导出功能开发中...')
}

onMounted(() => {
  initDesigner()
})

onUnmounted(() => {
  // 销毁设计器实例
  if (designer) {
    designer.destroy()
  }
})
</script>

<style scoped>
.designer-container {
  padding: 20px;
}

.designer-toolbar {
  margin-bottom: 20px;
}
</style>