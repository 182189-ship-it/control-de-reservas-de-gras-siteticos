package com.curso.canchas;

import com.curso.canchas.model.*;
import com.curso.canchas.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Carga datos de prueba al iniciar la aplicación.
 * TODO (Opcional): Agrega más canchas o reservas para tus pruebas.
 */
@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner cargarDatos(CanchaRepository canchaRepo,
                                  ReservaRepository reservaRepo,
                                  PagoRepository pagoRepo) {
        return args -> {
            if (canchaRepo.count() > 0) return;

            // --- Canchas ---
            Cancha c1 = canchaRepo.save(new Cancha(
                    "Golazo", "Cancha techada con grass sintético de última generación", "7v7",
                    new BigDecimal("60.00")));

            Cancha c2 = canchaRepo.save(new Cancha(
                    "Toro Pelotero", "Cancha al aire libre, ideal para partidos rápidos", "6v6",
                    new BigDecimal("50.00")));

            Cancha c3 = canchaRepo.save(new Cancha(
                    "Bellavista", "Cancha con buena vista, cerca al centro", "5v5",
                    new BigDecimal("45.00")));

            // --- Reservas de hoy ---
            Reserva r1 = new Reserva(c1, "Carlos Huamán", "987654321",
                    LocalDate.now(), LocalTime.of(8, 0), LocalTime.of(9, 0));
            r1.setTotalPrecio(new BigDecimal("60.00"));
            r1.setEstado(EstadoReserva.CONFIRMADA);
            reservaRepo.save(r1);

            Reserva r2 = new Reserva(c1, "Luis Quispe", "912345678",
                    LocalDate.now(), LocalTime.of(10, 0), LocalTime.of(11, 0));
            r2.setTotalPrecio(new BigDecimal("60.00"));
            r2.setEstado(EstadoReserva.PENDIENTE);
            reservaRepo.save(r2);

            Reserva r3 = new Reserva(c2, "Equipo Apurímac FC", "998877665",
                    LocalDate.now(), LocalTime.of(16, 0), LocalTime.of(18, 0));
            r3.setTotalPrecio(new BigDecimal("100.00"));
            r3.setEstado(EstadoReserva.CONFIRMADA);
            reservaRepo.save(r3);

            // --- Pago de la reserva confirmada ---
            Pago p1 = new Pago(r1, new BigDecimal("60.00"), "YAPE");
            p1.setEstado(EstadoPago.PAGADO);
            pagoRepo.save(p1);

            Pago p3 = new Pago(r3, new BigDecimal("100.00"), "EFECTIVO");
            p3.setEstado(EstadoPago.PAGADO);
            pagoRepo.save(p3);

            System.out.println("✅ Datos de prueba cargados: " + canchaRepo.count() + " canchas, "
                    + reservaRepo.count() + " reservas");
        };
    }
}
