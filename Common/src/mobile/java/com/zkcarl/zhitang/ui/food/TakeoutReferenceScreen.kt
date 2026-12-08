package com.zkcarl.zhitang.ui.food

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.zkcarl.zhitang.data.food.TakeoutReferenceLibrary
import com.zkcarl.zhitang.data.journal.IobRiskHint
import com.zkcarl.zhitang.ui.components.PaperSurface
import com.zkcarl.zhitang.ui.symbols.Symbols
import com.zkcarl.zhitang.ui.theme.AppSpace

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TakeoutReferenceScreen(onBack: () -> Unit) {
    var query by remember { mutableStateOf("") }
    val results = remember(query) { TakeoutReferenceLibrary.search(query) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("外卖碳水参考") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Symbols.ArrowBackFilled, contentDescription = "返回")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(AppSpace.page),
            verticalArrangement = Arrangement.spacedBy(AppSpace.cardGap),
        ) {
            Text(
                text = "仅供估算，标注误差范围；不强制绑定剂量。${IobRiskHint.MEDICAL_DISCLAIMER_ZH}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                label = { Text("搜索（帕尼尼、肉夹馍…）") },
            )
            LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                items(results, key = { it.nameZh }) { item ->
                    PaperSurface {
                        Text(item.nameZh, style = MaterialTheme.typography.titleMedium)
                        Text(
                            "${item.categoryZh} · 碳水约 ${item.carbsGramsTypical.toInt()} g（${item.carbsGramsLow.toInt()}–${item.carbsGramsHigh.toInt()}）",
                            style = MaterialTheme.typography.bodyMedium,
                        )
                        val macros = buildString {
                            item.proteinGramsTypical?.let { append("蛋白≈${it.toInt()} g  ") }
                            item.fatGramsTypical?.let { append("脂肪≈${it.toInt()} g") }
                        }
                        if (macros.isNotBlank()) {
                            Text(macros, style = MaterialTheme.typography.bodySmall)
                        }
                        Text(
                            item.noteZh,
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}
