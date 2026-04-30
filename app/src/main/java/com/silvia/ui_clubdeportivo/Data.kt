package com.silvia.ui_clubdeportivo

// Users
val users = listOf(
    User(1, "admin", "1234", "Administrador", "admin@vitalia.com", "admin")
)

// All socios
val allSocios = listOf(
    Socio(1, "Carlos López", "carlos@test.com", "123456789", "12345678A", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-04-26"),
    Socio(2, "María González", "maria@test.com", "987654321", "87654321B", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-08-15"),
    Socio(3, "Pedro Sánchez", "pedro@test.com", "456789123", "11223344C", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-12-01"),
    Socio(4, "Ana Martínez", "ana@test.com", "111222333", "44332211D", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-01-20"),
    Socio(5, "Jorge Torres", "jorge@test.com", "555666777", "55667788E", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-05-10"),
    Socio(6, "Laura Fernández", "laura@test.com", "222333444", "99887766F", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-06-30"),
    Socio(7, "Roberto Gómez", "roberto@test.com", "666777888", "11223344G", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-09-25"),
    Socio(8, "Silvia Díaz", "silvia@test.com", "777888999", "55667788H", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-02-14"),
    Socio(9, "Miguel Ruiz", "miguel@test.com", "888999000", "44332211I", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-11-05"),
    Socio(10, "Patricia Flores", "patricia@test.com", "999000111", "22334455J", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-03-18"),
    Socio(11, "Luis Romero", "luis@test.com", "100200300", "33445566K", "2026-04-27", "activo", tipo = "no_socio"),
    Socio(12, "Carmen Silva", "carmen@test.com", "200300400", "44556677L", "2026-04-27", "activo", tipo = "no_socio"),
    Socio(13, "Antonio Jiménez", "antonio@test.com", "300400500", "55667788M", "2026-04-27", "activo", tipo = "no_socio"),
    Socio(14, "Isabel Cruz", "isabel@test.com", "400500600", "66778899N", "2026-04-27", "activo", tipo = "no_socio"),
    Socio(15, "David Morales", "david@test.com", "500600700", "77889900O", "2026-04-27", "activo", tipo = "no_socio")
)

// All cobros
val allCobros = listOf(
    Cobro(1, 1, "Carlos López", 1500.00, "Cuota mensual Enero", "2026-04-01", "pendiente"),
    Cobro(2, 2, "María González", 1500.00, "Cuota mensual Diciembre", "2026-04-01", "pendiente"),
    Cobro(3, 4, "Ana Martínez", 1500.00, "Cuota mensual Enero", "2026-04-01", "pendiente"),
    Cobro(4, 1, "Carlos López", 1500.00, "Cuota mensual Febrero", "2026-04-01", "pendiente"),
    Cobro(5, 5, "Jorge Torres", 2500.00, "Cuota familiar", "2026-04-01", "pendiente"),
    Cobro(6, 3, "Pedro Sánchez", 1500.00, "Cuota mensual Marzo", "2026-04-01", "pagado"),
    Cobro(7, 6, "Laura Fernández", 1500.00, "Cuota mensual Enero", "2026-04-01", "pagado"),
    Cobro(8, 7, "Roberto Gómez", 1500.00, "Cuota mensual Febrero", "2026-04-01", "pagado"),
    Cobro(9, 8, "Silvia Díaz", 1500.00, "Cuota mensual Marzo", "2026-04-01", "pendiente"),
    Cobro(10, 9, "Miguel Ruiz", 1500.00, "Cuota mensual Enero", "2026-04-01", "pagado"),
    Cobro(11, 10, "Patricia Flores", 1500.00, "Cuota mensual Febrero", "2026-04-01", "pendiente")
)

// Pre-filtered lists for UsersActivity
val sociosActivos = listOf(
    Socio(1, "Carlos López", "carlos@test.com", "123456789", "12345678A", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-04-26", cuotaPendiente = true, monto = 3000.00),
    Socio(2, "María González", "maria@test.com", "987654321", "87654321B", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-08-15", cuotaPendiente = true, monto = 1500.00),
    Socio(3, "Pedro Sánchez", "pedro@test.com", "456789123", "11223344C", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-12-01"),
    Socio(4, "Ana Martínez", "ana@test.com", "111222333", "44332211D", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-01-20", cuotaPendiente = true, monto = 1500.00),
    Socio(5, "Jorge Torres", "jorge@test.com", "555666777", "55667788E", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-05-10", cuotaPendiente = true, monto = 2500.00),
    Socio(6, "Laura Fernández", "laura@test.com", "222333444", "99887766F", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-06-30"),
    Socio(7, "Roberto Gómez", "roberto@test.com", "666777888", "11223344G", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-09-25"),
    Socio(8, "Silvia Díaz", "silvia@test.com", "777888999", "55667788H", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-02-14", cuotaPendiente = true, monto = 1500.00),
    Socio(9, "Miguel Ruiz", "miguel@test.com", "888999000", "44332211I", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-11-05"),
    Socio(10, "Patricia Flores", "patricia@test.com", "999000111", "22334455J", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-03-18", cuotaPendiente = true, monto = 1500.00)
).sortedBy { it.nombre }

val noSocios = listOf(
    Socio(11, "Luis Romero", "luis@test.com", "100200300", "33445566K", "2026-04-27", "activo", tipo = "no_socio"),
    Socio(12, "Carmen Silva", "carmen@test.com", "200300400", "44556677L", "2026-04-27", "activo", tipo = "no_socio"),
    Socio(13, "Antonio Jiménez", "antonio@test.com", "300400500", "55667788M", "2026-04-27", "activo", tipo = "no_socio"),
    Socio(14, "Isabel Cruz", "isabel@test.com", "400500600", "66778899N", "2026-04-27", "activo", tipo = "no_socio"),
    Socio(15, "David Morales", "david@test.com", "500600700", "77889900O", "2026-04-27", "activo", tipo = "no_socio")
).sortedBy { it.nombre }

val bloqueados = emptyList<Socio>()

// For HomeActivity
val sociosConCuotaPendiente = listOf(
    Socio(1, "Carlos López", "carlos@test.com", "123456789", "12345678A", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-04-26", cuotaPendiente = true, monto = 3000.00),
    Socio(2, "María González", "maria@test.com", "987654321", "87654321B", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-08-15", cuotaPendiente = true, monto = 1500.00),
    Socio(4, "Ana Martínez", "ana@test.com", "111222333", "44332211D", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-01-20", cuotaPendiente = true, monto = 1500.00),
    Socio(5, "Jorge Torres", "jorge@test.com", "555666777", "55667788E", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-05-10", cuotaPendiente = true, monto = 2500.00),
    Socio(8, "Silvia Díaz", "silvia@test.com", "777888999", "55667788H", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-02-14", cuotaPendiente = true, monto = 1500.00),
    Socio(10, "Patricia Flores", "patricia@test.com", "999000111", "22334455J", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-03-18", cuotaPendiente = true, monto = 1500.00)
)

// For UsersActivity sub-filters
val sociosPendientes = sociosConCuotaPendiente

val sociosAlDia = listOf(
    Socio(3, "Pedro Sánchez", "pedro@test.com", "456789123", "11223344C", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-12-01"),
    Socio(6, "Laura Fernández", "laura@test.com", "222333444", "99887766F", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2027-06-30"),
    Socio(7, "Roberto Gómez", "roberto@test.com", "666777888", "11223344G", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-09-25"),
    Socio(9, "Miguel Ruiz", "miguel@test.com", "888999000", "44332211I", "2026-04-27", "activo", tipo = "socio", fechaVencimiento = "2026-11-05")
)


val carnetEmitidos = listOf(
    carnet(1, "C-3", "2026-04-29", "2027-04-29", "Activo", 3),
    carnet(2, "C-6", "2026-04-29", "2027-04-29", "Activo", 6),
    carnet(3, "C-7", "2026-04-29", "2027-04-29", "Activo", 7),
    carnet(4, "C-9", "2026-04-29", "2027-04-29", "Activo", 9)
)