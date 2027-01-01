package com.abdulaziz.masrofati.ui.expenses.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.abdulaziz.masrofati.domain.model.Category
import com.abdulaziz.masrofati.ui.common.toDayLabel
import com.abdulaziz.masrofati.ui.common.toRiyalText
import com.abdulaziz.masrofati.ui.expenses.ExpenseDay
import com.abdulaziz.masrofati.ui.expenses.ExpenseItem
import com.abdulaziz.masrofati.ui.theme.MasrofatiTheme
import java.time.LocalDate
import java.time.LocalTime


@Composable
fun ExpenseDayCard(
    day: ExpenseDay,
    onExpenseClick: (Long) -> Unit,
    modifier: Modifier = Modifier
){
    Column(modifier = modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 4.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = day.date.toDayLabel(),
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                text = day.totalInHalalas.toRiyalText(),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surfaceContainerLow
        ) {
            Column {
                day.items.forEach { expense ->
                    ExpenseRow(
                        item = expense,
                        onClick = {onExpenseClick.invoke(expense.id)},
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, locale = "ar")
@Composable
fun ExpenseDayCardPreview(){
    MasrofatiTheme{
        ExpenseDayCard(
           day = ExpenseDay(
               date = LocalDate.now(),
               totalInHalalas = 16650,
               items = listOf(
                   ExpenseItem(
                       id = 1,
                       merchant = "بقالة الحي",
                       amountInHalalas = 6650,
                       time = LocalTime.of(18, 40),
                       category = Category(2, "بقالة", 0xFF2A8075, "grocery")
                   ),

                   ExpenseItem(
                       id = 2,
                       merchant = "H & M",
                       amountInHalalas = 10000,
                       time = LocalTime.of(18, 40),
                       category = Category(2, "تسوق", 0xFF2A8075, "shopping")
                   )
               )
           ),
            onExpenseClick = {}
        )
    }
}