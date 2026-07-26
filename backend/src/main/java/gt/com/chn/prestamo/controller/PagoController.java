package gt.com.chn.prestamo.controller;

import gt.com.chn.prestamo.entity.Pago;
import gt.com.chn.prestamo.entity.Prestamo;
import gt.com.chn.prestamo.repository.PagoRepository;
import gt.com.chn.prestamo.repository.PrestamoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/pagos")
@CrossOrigin(origins = "*")
public class PagoController {

    private final PagoRepository pagoRepository;
    private final PrestamoRepository prestamoRepository;

    public PagoController(PagoRepository pagoRepository, PrestamoRepository prestamoRepository) {
        this.pagoRepository = pagoRepository;
        this.prestamoRepository = prestamoRepository;
    }

    @GetMapping("/prestamo/{idPrestamo}")
    public List<Pago> listarPagosPorPrestamo(@PathVariable Integer idPrestamo) {
        return pagoRepository.findByIdPrestamo(idPrestamo);
    }

    @PostMapping
    public Pago registrarPago(@RequestBody Pago pago) {
        pago.setFechaPago(LocalDateTime.now());

        if (pago.getMetodoPago() == null || pago.getMetodoPago().isBlank()) {
            pago.setMetodoPago("EFECTIVO");
        }

        return pagoRepository.save(pago);
    }

    @GetMapping("/prestamo/{idPrestamo}/saldo")
    public ResponseEntity<Map<String, Object>> calcularSaldo(@PathVariable Integer idPrestamo) {
        return prestamoRepository.findById(idPrestamo)
                .map(prestamo -> {
                    List<Pago> pagos = pagoRepository.findByIdPrestamo(idPrestamo);

                    BigDecimal totalPagado = pagos.stream()
                            .map(Pago::getMontoPago)
                            .reduce(BigDecimal.ZERO, BigDecimal::add);

                    BigDecimal saldoPendiente = prestamo.getMontoAprobado().subtract(totalPagado);

                    Map<String, Object> respuesta = new LinkedHashMap<>();
                    respuesta.put("idPrestamo", prestamo.getIdPrestamo());
                    respuesta.put("montoAprobado", prestamo.getMontoAprobado());
                    respuesta.put("totalPagado", totalPagado);
                    respuesta.put("saldoPendiente", saldoPendiente);
                    respuesta.put("estadoPago", prestamo.getEstadoPago());

                    return ResponseEntity.ok(respuesta);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}