package com.josevicentesanchez.rickymorti.data.mapper

import com.josevicentesanchez.rickymorti.data.remote.dto.CharacterDto
import com.josevicentesanchez.rickymorti.domain.model.CharacterLocation
import com.josevicentesanchez.rickymorti.domain.model.Character

fun CharacterDto.toDomain(): Character =
    Character(
        id = id,
        name = name,
        status = status,
        species = species,
        image = image,
        location = CharacterLocation(name = location.name)
    )