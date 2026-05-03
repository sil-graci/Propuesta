package com.silvia.ui_clubdeportivo

data class User(
    val id: Int,
    val username: String,
    val password: String,
    val nombre: String,
    val email: String,
    val rol: String
)

data class Socio(
    val id: Int,
    val nombre: String,
    val email: String,
    val telefono: String,
    val dni: String,
    val fechaAlta: String,
    val estado: String,
    val cuotaPendiente: Boolean = false,
    val monto: Double = 0.0,
    val tipo: String = "socio",
    val fechaVencimiento: String = "",
    val avatarUrl: String = ""
) {
    val iniciales: String
        get() = nombre.split(" ").take(2).mapNotNull { it.firstOrNull()?.uppercaseChar() }.joinToString("")
}

data class Cobro(
    val id: Int,
    val socioId: Int,
    val socioNombre: String,
    val monto: Double,
    val concepto: String,
    val fecha: String,
    val estado: String
)

data class carnet (
    val idcarnet: Int,
    val nrocarnet: String,
    val fechaEmision: String,
    val fechaVencimiento: String,
    val estado: String,
    val socioId: Int
)
