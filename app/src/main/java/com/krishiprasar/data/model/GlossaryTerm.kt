package com.krishiprasar.data.model

import java.util.UUID

data class GlossaryTerm(
    val id: String = UUID.randomUUID().toString(),
    val term: String = "",
    val definition: String = "",
    val hindi: String = "",
    val category: String = "General"
)
