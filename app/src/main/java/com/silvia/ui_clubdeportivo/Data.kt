package com.silvia.ui_clubdeportivo

// Users
val users = listOf(
    User(1, "admin", "1234", "Administrador", "admin@vitalia.com", "admin")
)

// All socios
val allSocios = listOf(
    Socio(1, "Carlos López", "carlos@test.com", "123456789", "28456123", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-04-26"),
    Socio(2, "María González", "maria@test.com", "987654321", "31789654", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-08-15"),
    Socio(3, "Pedro Sánchez", "pedro@test.com", "456789123", "22445778", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-12-01"),
    Socio(4, "David Morales", "david@test.com", "111222333", "35667123", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-01-20"),
    Socio(5, "Jorge Torres", "jorge@test.com", "555666777", "29111555", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-05-10"),
    Socio(6, "Luisa Romero", "luisa@test.com", "100200300", "33445566", "2026-04-27", "activo", tipo = "no_socio"),
    Socio(7, "Carmen Silva", "carmen@test.com", "200300400", "44754672", "2026-04-27", "activo", tipo = "no_socio")
)

// All cobros
val allCobros = listOf(
    Cobro(1, 1, "Carlos López", 1500.00, "Cuota mensual Enero", "2026-04-01", "pendiente"),
    Cobro(2, 2, "María González", 1500.00, "Cuota mensual Diciembre", "2026-04-01", "pendiente"),
    Cobro(3, 4, "David Morales", 1500.00, "Cuota mensual Enero", "2026-04-01", "pendiente"),
    Cobro(4, 1, "Carlos López", 1500.00, "Cuota mensual Febrero", "2026-04-01", "pendiente"),
    Cobro(5, 5, "Jorge Torres", 2500.00, "Cuota familiar", "2026-04-01", "pendiente"),
    Cobro(6, 3, "Pedro Sánchez", 1500.00, "Cuota mensual Marzo", "2026-04-01", "pagado")
)

// Pre-filtered lists for UsersActivity
val sociosActivos = listOf(
    Socio(1, "Carlos López", "carlos@test.com", "123456789", "28456123", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-04-26", cuotaPendiente = true, monto = 3000.00),
    Socio(2, "María González", "maria@test.com", "987654321", "31789654", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-08-15", cuotaPendiente = true, monto = 1500.00),
    Socio(3, "Pedro Sánchez", "pedro@test.com", "456789123", "22445778", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-12-01"),
    Socio(4, "David Morales", "david@test.com", "111222333", "35667123", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-01-20", cuotaPendiente = true, monto = 1500.00),
    Socio(5, "Jorge Torres", "jorge@test.com", "555666777", "55667788", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-05-10", cuotaPendiente = true, monto = 2500.00)
    ).sortedBy { it.nombre }

val noSocios = listOf(
    Socio(6, "Luisa Romero", "luisa@test.com", "100200300", "35448566", "2026-04-27", "activo", tipo = "no_socio"),
    Socio(7, "Carmen Silva", "carmen@test.com", "200300400", "44754672", "2026-04-27", "activo", tipo = "no_socio")
).sortedBy { it.nombre }

val bloqueados = emptyList<Socio>()

// For HomeActivity
val sociosConCuotaPendiente = listOf(
    Socio(1, "Carlos López", "carlos@test.com", "123456789", "12345678", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-04-26", cuotaPendiente = true, monto = 3000.00),
    Socio(2, "María González", "maria@test.com", "987654321", "87654321", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-08-15", cuotaPendiente = true, monto = 1500.00),
    Socio(4, "David Morales", "david@test.com", "111222333", "44332211", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-01-20", cuotaPendiente = true, monto = 1500.00),
    Socio(5, "Jorge Torres", "jorge@test.com", "555666777", "55667788", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-05-10", cuotaPendiente = true, monto = 2500.00)
)

// For UsersActivity sub-filters
val sociosPendientes = sociosConCuotaPendiente

val sociosAlDia = listOf(
    Socio(3, "Pedro Sánchez", "pedro@test.com", "456789123", "11223344", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-12-01")
)


val carnetEmitidos = listOf(
    carnet(1, "C-3", "2026-04-29", "2027-04-29", "Activo", 3),
    carnet(2, "C-6", "2026-04-29", "2027-04-29", "Activo", 6),
    carnet(3, "C-7", "2026-04-29", "2027-04-29", "Activo", 7),
    carnet(4, "C-9", "2026-04-29", "2027-04-29", "Activo", 9)
)