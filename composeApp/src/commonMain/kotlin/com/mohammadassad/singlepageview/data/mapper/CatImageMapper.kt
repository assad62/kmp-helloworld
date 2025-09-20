package com.mohammadassad.singlepageview.data.mapper

import com.mohammadassad.singlepageview.data.model.CatImage as DataCatImage
import com.mohammadassad.singlepageview.domain.model.CatImage as DomainCatImage

object CatImageMapper {
    fun toDomain(dataCatImage: DataCatImage): DomainCatImage {
        return DomainCatImage(
            id = dataCatImage.id,
            url = dataCatImage.url,
            width = dataCatImage.width,
            height = dataCatImage.height
        )
    }
}
