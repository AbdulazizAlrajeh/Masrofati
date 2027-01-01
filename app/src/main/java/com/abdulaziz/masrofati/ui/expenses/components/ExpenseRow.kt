package com.abdulaziz.masrofati.ui.expenses.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.abdulaziz.masrofati.domain.model.Category
import com.abdulaziz.masrofati.ui.common.toArabicText
import com.abdulaziz.masrofati.ui.common.toRiyalText
import com.abdulaziz.masrofati.ui.expenses.ExpenseItem
import com.abdulaziz.masrofati.ui.theme.MasrofatiTheme
import java.time.LocalTime

@Composable
fun ExpenseRow(item: ExpenseItem, onClick: () -> Unit, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Box(
            Modifier
                .size(44.dp)
                .background(Color(item.category.color), RoundedCornerShape(14.dp))
        )

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.merchant,
                style = MaterialTheme.typography.bodyLarge
            )

            Text(
                text = "${item.category.name}  ${item.time.toArabicText()}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Text(
            text = item.amountInHalalas.toRiyalText(),
            style = MaterialTheme.typography.titleMedium
        )
    }
}

@Preview(showBackground = true, locale = "ar")
@Composable
private fun ExpenseRowPreview() {
    MasrofatiTheme {
        ExpenseRow(
            item = ExpenseItem(
                id = 1,
                merchant = "بقالة الحي",
                amountInHalalas = 6650,
                time = LocalTime.of(18, 40),
                category = Category(2, "بقالة", 0xFF2A8075, "grocery")
            ),
            onClick = {}
        )
    }
}