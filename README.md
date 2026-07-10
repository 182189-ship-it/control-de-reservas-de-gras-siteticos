# ⚽ Sistema de Control de Canchas Sintéticas
**Curso de Desarrollo de Software**

---

## 🏗️ Estructura del proyecto

```
src/main/java/com/curso/canchas/
├── CanchasApplication.java         ✅ Clase principal
├── DataLoader.java                 ✅ Datos de prueba (3 canchas, 3 reservas, 2 pagos)
│
├── model/
│   ├── Cancha.java                 ⚠️ Completar @PrePersist (no tiene, agregar)
│   ├── Reserva.java                ⚠️ Completar @PrePersist y @PreUpdate
│   ├── Pago.java                   ⚠️ Agregar @PrePersist
│   ├── EstadoCancha.java           ✅ Enum
│   ├── EstadoReserva.java          ✅ Enum
│   └── EstadoPago.java             ✅ Enum
│
├── repository/
│   ├── CanchaRepository.java       ⚠️ Declarado — Spring lo implementa automáticamente
│   ├── ReservaRepository.java      ⚠️ Declarado — Spring lo implementa automáticamente
│   └── PagoRepository.java         ⚠️ Declarado — Spring lo implementa automáticamente
│
├── service/
│   ├── CanchaService.java          ✅ Interfaz
│   ├── CanchaServiceImpl.java      ❌ IMPLEMENTAR
│   ├── ReservaService.java         ✅ Interfaz
│   ├── ReservaServiceImpl.java     ❌ IMPLEMENTAR (crearReserva es el más importante)
│   ├── PagoService.java            ✅ Interfaz
│   └── PagoServiceImpl.java        ❌ IMPLEMENTAR (registrarPago confirma la reserva)
│
└── controller/
    ├── HomeController.java         ❌ Completar (dashboard con estadísticas)
    ├── CanchaController.java       ❌ Completar
    ├── ReservaController.java      ❌ Completar
    └── PagoController.java         ❌ Completar

templates/
├── dashboard.html                  ⚠️ Vista 1-2: stats + reservas del día
├── canchas/
│   ├── lista.html                  ⚠️ Vista 3: th:each canchas
│   └── formulario.html             ⚠️ Vista 4-6: th:action condicional + errores
├── reservas/
│   ├── lista.html                  ⚠️ Vista 7: th:each reservas
│   └── formulario.html             ⚠️ Vista 8-9: select de canchas dinámico
└── pagos/
    └── lista.html                  ⚠️ Vista 10-11: stats + th:each pagos
```

---

## 🚀 Cómo ejecutar

**Requisitos:** Java 17+, Maven 3.8+

```bash
mvn spring-boot:run
```

- App: **http://localhost:8080/dashboard**
- H2 Console: **http://localhost:8080/h2-console**
  - JDBC URL: `jdbc:h2:mem:canchasdb`
  - User: `sa` / Password: *(vacío)*

---

## ✅ Lista de TODOs por implementar

> **Avance actual:** módulo completo de **Canchas** (modelo, servicio, controlador y
> vistas de listado/formulario) ✅. Reservas y Pagos siguen pendientes.

### Entidades (modelo)
- [ ] `Reserva.java` → `@PrePersist`: asignar `createdAt` y `updatedAt`
- [ ] `Reserva.java` → `@PreUpdate`: actualizar `updatedAt`
- [ ] `Pago.java` → Agregar `@PrePersist` para `createdAt`

### Servicios (la lógica del negocio)
**CanchaServiceImpl:** ✅ Completo
- [x] `findById`, `findByEstado`, `findDisponibles`, `buscarPorNombre`
- [x] `save`, `update`, `cambiarEstado`, `deleteById`, `contarDisponibles`

**ReservaServiceImpl:**
- [ ] `findById`, `findByFecha`, `findByEstado`, `findHoy`, `buscarPorCliente`
- [ ] `crearReserva` ← **el más importante**: valida horas, calcula precio, guarda
- [ ] `confirmar`, `cancelar`, `completar`, `deleteById`, `contarReservasHoy`

**PagoServiceImpl:**
- [ ] `findById`, `findByReservaId`
- [ ] `registrarPago` ← crea el pago Y confirma la reserva
- [ ] `reembolsar`, `calcularIngresosTotales`, `contarPagosPendientes`

### Controladores
- [ ] `HomeController` → agregar 5 atributos al Model del dashboard
- [x] `CanchaController` → completados los 7 métodos
- [ ] `ReservaController` → completar los 7 métodos
- [ ] `PagoController` → completar los 3 métodos

### Vistas Thymeleaf
- [ ] `dashboard.html` → Vista 1 (stats) y Vista 2 (reservas del día)
- [x] `canchas/lista.html` → Vista 3 (`th:each` canchas, badges de estado, acciones)
- [x] `canchas/formulario.html` → Vista 4-6 (`th:action` condicional, errores)
- [ ] `reservas/lista.html` → Vista 7 (`th:each` reservas con botones de acción)
- [ ] `reservas/formulario.html` → Vista 8-9 (select dinámico de canchas)
- [ ] `pagos/lista.html` → Vista 10-11 (stats y tabla de pagos)

---

## 🔗 Referencias

| Tema | URL |
|------|-----|
| Spring Data JPA | https://spring.io/guides/gs/accessing-data-jpa/ |
| Thymeleaf + Spring | https://www.thymeleaf.org/doc/tutorials/3.1/thymeleafspring.html |
| BigDecimal en Java | https://docs.oracle.com/en/java/docs/api/java.base/java/math/BigDecimal.html |
| Bean Validation | https://hibernate.org/validator/documentation/ |

---
*Spring Boot 3.2 · Java 17 · H2 · Thymeleaf · Lombok*
