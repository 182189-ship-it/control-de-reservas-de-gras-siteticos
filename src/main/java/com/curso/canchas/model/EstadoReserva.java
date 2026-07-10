package com.curso.canchas.model;

/**
 * Estado del ciclo de vida de una reserva.
 *
 * PENDIENTE   → se acaba de crear, sin confirmar
 * CONFIRMADA  → cliente confirmó / pagó
 * CANCELADA   → fue anulada
 * COMPLETADA  → la hora ya pasó y se jugó
 *
 * TODO (Paso 1): Entiende el flujo de estados antes de implementar
 *               el servicio. ¿En qué método cambia cada estado?
 */
public enum EstadoReserva {
    PENDIENTE,
    CONFIRMADA,
    CANCELADA,
    COMPLETADA
}
