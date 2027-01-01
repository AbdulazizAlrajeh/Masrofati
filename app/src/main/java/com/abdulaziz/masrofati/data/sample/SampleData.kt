package com.abdulaziz.masrofati.data.sample

import com.abdulaziz.masrofati.data.local.entity.CategoryEntity
import com.abdulaziz.masrofati.data.local.entity.ExpenseEntity
import java.time.LocalDate
import java.time.ZoneId

object SampleData {

    val categories = listOf(
        CategoryEntity(id = SampleCategory.BILLS.id, name = "فواتير", color = 0xFF0E4A5C, icon = "bills"),
        CategoryEntity(id = SampleCategory.GROCERY.id, name = "بقالة", color = 0xFF2A8075, icon = "grocery"),
        CategoryEntity(id = SampleCategory.FOOD.id, name = "مطاعم وقهوة", color = 0xFFF2A93B, icon = "food"),
        CategoryEntity(id = SampleCategory.SHOPPING.id, name = "تسوق", color = 0xFFB8472F, icon = "shopping"),
        CategoryEntity(id = SampleCategory.TRANSPORT.id, name = "مواصلات", color = 0xFF8FB0E3, icon = "transport"),
        CategoryEntity(id = SampleCategory.HEALTH.id, name = "صحة", color = 0xFF6D4C86, icon = "health"),
        CategoryEntity(id = SampleCategory.OTHER.id, name = "أخرى", color = 0xFFB9C4C9, icon = "other"),
    )

    fun expenses(): List<ExpenseEntity> = listOf(
        ExpenseEntity(
            amountInHalalas = 1800,
            occurredAtMillis = daysAgo(0, 8, 12),
            merchant = "مقهى الركن",
            categoryId = SampleCategory.FOOD.id
        ),
        ExpenseEntity(
            amountInHalalas = 6650,
            occurredAtMillis = daysAgo(1, 18, 40),
            merchant = "بقالة الحي",
            categoryId = SampleCategory.GROCERY.id
        ),
        ExpenseEntity(
            amountInHalalas = 6400,
            occurredAtMillis = daysAgo(1, 21, 5),
            merchant = "مطعم السدرة",
            categoryId = SampleCategory.FOOD.id
        ),
        ExpenseEntity(
            amountInHalalas = 9000,
            occurredAtMillis = daysAgo(2, 17, 30),
            merchant = "محطة الوقود",
            categoryId = SampleCategory.TRANSPORT.id
        ),
        ExpenseEntity(
            amountInHalalas = 4800,
            occurredAtMillis = daysAgo(3, 19, 48),
            merchant = "صيدلية النخيل",
            categoryId = SampleCategory.HEALTH.id
        ),
        ExpenseEntity(
            amountInHalalas = 28750,
            occurredAtMillis = daysAgo(3, 10, 0),
            merchant = "فاتورة الإنترنت",
            categoryId = SampleCategory.BILLS.id
        ),
        ExpenseEntity(
            amountInHalalas = 22000,
            occurredAtMillis = daysAgo(4, 20, 20),
            merchant = "متجر الملابس",
            categoryId = SampleCategory.SHOPPING.id
        ),
        ExpenseEntity(
            amountInHalalas = 4500,
            occurredAtMillis = daysAgo(4, 19, 15),
            merchant = "محل الهدايا",
            categoryId = SampleCategory.OTHER.id
        )
    )

    private fun daysAgo(days: Long, hour: Int, minute: Int): Long =
        LocalDate.now().minusDays(days).atTime(hour, minute)
            .atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()

    private enum class SampleCategory(val id: Long) {
        GROCERY (2L) ,
        SHOPPING (4L),
        OTHER (7L),
        BILLS (1L),
        FOOD(3L),
        TRANSPORT (5L),
        HEALTH(6L),
    }
}