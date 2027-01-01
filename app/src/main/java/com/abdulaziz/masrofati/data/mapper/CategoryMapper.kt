package com.abdulaziz.masrofati.data.mapper

import com.abdulaziz.masrofati.data.local.entity.CategoryEntity
import com.abdulaziz.masrofati.domain.model.Category

object CategoryMapper {
    fun map(entity: CategoryEntity): Category {
        return Category(
            id = entity.id,
            name = entity.name,
            color = entity.color,
            icon = entity.icon
        )
    }
}