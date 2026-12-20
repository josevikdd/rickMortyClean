package com.josevicentesanchez.rickmortyclean.data.mapper

import com.josevicentesanchez.rickmortyclean.data.remote.dto.CharacterDto
import com.josevicentesanchez.rickmortyclean.domain.model.CharacterLocation
import com.josevicentesanchez.rickmortyclean.domain.model.Character

fun CharacterDto.toDomain(): Character =
    Character(
        id = id,
        name = name,
        status = status,
        species = species,
        image = image,
        location = CharacterLocation(name = location.name)
    )