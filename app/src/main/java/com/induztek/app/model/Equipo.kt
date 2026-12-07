package com.induztek.app.model

data class Equipo(
    val idEquipo: Long = 0,
    val codigoEquipo: String,
    val tipoEquipo: String,
    val idInstalacion: Long,
    val empresaId: Long? = null,
    val nombreEmpresa: String? = null,
    val nombreInstalacion: String? = null
)