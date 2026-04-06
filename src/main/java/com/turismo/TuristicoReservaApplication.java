package com.turismo;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.turismo.entity.*;
import com.turismo.repository.*;
import java.math.BigDecimal;
import java.util.Date;

@SpringBootApplication
@RequiredArgsConstructor
public class TuristicoReservaApplication implements CommandLineRunner {

    private final IGuiaRepository         guiaRepository;
    private final IToursRepository        toursRepository;
    private final IToursGuiaRepository    toursGuiaRepository;
    private final IClienteCargoRepository clienteCargoRepository;
    private final IPagoRepository         pagoRepository;
    private final IReservaRepository      reservaRepository;

    public static void main(String[] args) {
        SpringApplication.run(TuristicoReservaApplication.class, args);
    }
    @Bean
    public WebMvcConfigurer corsConfigurer() {
        return new WebMvcConfigurer() {
            @Override
            public void addCorsMappings(CorsRegistry registry) {
                registry.addMapping("/**")
                        .allowedOrigins("*")
                        .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS");
            }
        };
    }

    @Override
    public void run(String... args) throws Exception {

        // Limpiar en orden por dependencias
        //reservaRepository.deleteAll();
        //pagoRepository.deleteAll();
        //toursGuiaRepository.deleteAll();
        //clienteCargoRepository.deleteAll();
        //toursRepository.deleteAll();
        //guiaRepository.deleteAll();

        // 1. GUIA
        //Guia guia = new Guia();
        //guia.setNombreGuia("Carlos");
        //guia.setApellidoGuia("Quispe");
        //guia.setDniGuia("12345678");
        //guia.setPago(150.50f);
        //guia.setCelular("987654321");
        //guia.setEmpresa("Tours Peru SAC");
        //guiaRepository.save(guia);
        //System.out.println("✔ Guia guardado");

        // 2. TOURS
        //Tours tours = new Tours();
        //tours.setNombreTours("Visita completa a la ciudade Aguaytia");
        //tours.setDescripcion("Visita a Curimana_Regalia");
        //tours.setServicios("Transporte, guia, almuerzo");
        //tours.setDuracionTours("8 horas");
       // toursRepository.save(tours);
        //System.out.println("✔ Tours guardado");

        // 3. TOURS GUIA
        //ToursGuia toursGuia = new ToursGuia();
        //toursGuia.setTours(tours);
        //toursGuia.setGuia(guia);
        //toursGuiaRepository.save(toursGuia);
        //System.out.println("✔ ToursGuia guardado");

        // 4. CLIENTE
        //ClienteCargo cliente = new ClienteCargo();
        //cliente.setNombre("Maria");
        //cliente.setApellido("Flores");
        //cliente.setDni("87654321");
        //cliente.setCelular("956789012");
        //cliente.setCorreo("maria@gmail.com");
        //cliente.setEdad(30);
        //clienteCargoRepository.save(cliente);
        //System.out.println("✔ Cliente guardado");

        // 5. PAGO
        //Pago pago = new Pago();
        //pago.setMetodoPago("EFECTIVO");
        //pago.setEstadoPago("PENDIENTE");
        //pagoRepository.save(pago);
        //System.out.println("✔ Pago guardado");

        // 6. RESERVA — total = (2 x 150) + (1 x 75) = 375
        //Reserva reserva = new Reserva();
    	//reserva.setCantidadAdulto(2);
    	//reserva.setCantidadNino(1);
    	//reserva.setPrecioAdulto(new BigDecimal("150.00"));
    	//reserva.setPrecioMenores(new BigDecimal("75.00"));
    	//reserva.setTotalReserva(new BigDecimal("375.00"));
    	//reserva.setFechaReserva(new Date());
    	//reserva.setCliente(cliente);
    	//reserva.setToursGuia(toursGuia);
    	//reserva.setPago(pago);
    	//reservaRepository.save(reserva);
    	//System.out.println("✔ Reserva guardada");

        System.out.println("=========================================");
        System.out.println("  API lista en http://localhost:8080");
        System.out.println("  GET /api/v1/guias");
        System.out.println("  GET /api/v1/tours");
        System.out.println("  GET /api/v1/clientes");
        System.out.println("  GET /api/v1/reservas");
        System.out.println("=========================================");
    }
}