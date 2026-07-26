package gt.com.chn.prestamo.controller;

import gt.com.chn.prestamo.entity.SolicitudPrestamo;
import gt.com.chn.prestamo.repository.SolicitudPrestamoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/solicitudes")
@CrossOrigin(origins = "*")
public class SolicitudPrestamoController {

    private final SolicitudPrestamoRepository solicitudPrestamoRepository;

    public SolicitudPrestamoController(SolicitudPrestamoRepository solicitudPrestamoRepository) {
        this.solicitudPrestamoRepository = solicitudPrestamoRepository;
    }

    @GetMapping
    public List<SolicitudPrestamo> listarSolicitudes() {
        return solicitudPrestamoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SolicitudPrestamo> buscarSolicitudPorId(@PathVariable Integer id) {
        return solicitudPrestamoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cliente/{idCliente}")
    public List<SolicitudPrestamo> listarSolicitudesPorCliente(@PathVariable Integer idCliente) {
        return solicitudPrestamoRepository.findByIdCliente(idCliente);
    }

    @GetMapping("/cliente/{idCliente}/pendientes")
    public List<SolicitudPrestamo> listarSolicitudesPendientesPorCliente(@PathVariable Integer idCliente) {
        return solicitudPrestamoRepository.findByIdClienteAndEstado(idCliente, "EN_PROCESO");
    }

    @PostMapping
    public SolicitudPrestamo crearSolicitud(@RequestBody SolicitudPrestamo solicitud) {
        solicitud.setEstado("EN_PROCESO");
        solicitud.setFechaSolicitud(LocalDateTime.now());
        solicitud.setFechaResolucion(null);

        return solicitudPrestamoRepository.save(solicitud);
    }

    @PutMapping("/{id}")
    public ResponseEntity<SolicitudPrestamo> actualizarSolicitud(
            @PathVariable Integer id,
            @RequestBody SolicitudPrestamo solicitudActualizada
    ) {
        return solicitudPrestamoRepository.findById(id)
                .map(solicitud -> {
                    solicitud.setIdCliente(solicitudActualizada.getIdCliente());
                    solicitud.setMontoSolicitado(solicitudActualizada.getMontoSolicitado());
                    solicitud.setPlazoMeses(solicitudActualizada.getPlazoMeses());
                    solicitud.setEstado(solicitudActualizada.getEstado());
                    solicitud.setFechaResolucion(solicitudActualizada.getFechaResolucion());

                    SolicitudPrestamo solicitudGuardada = solicitudPrestamoRepository.save(solicitud);
                    return ResponseEntity.ok(solicitudGuardada);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/aprobar")
    public ResponseEntity<SolicitudPrestamo> aprobarSolicitud(@PathVariable Integer id) {
        return solicitudPrestamoRepository.findById(id)
                .map(solicitud -> {
                    solicitud.setEstado("APROBADO");
                    solicitud.setFechaResolucion(LocalDateTime.now());

                    SolicitudPrestamo solicitudGuardada = solicitudPrestamoRepository.save(solicitud);
                    return ResponseEntity.ok(solicitudGuardada);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/rechazar")
    public ResponseEntity<SolicitudPrestamo> rechazarSolicitud(@PathVariable Integer id) {
        return solicitudPrestamoRepository.findById(id)
                .map(solicitud -> {
                    solicitud.setEstado("RECHAZADO");
                    solicitud.setFechaResolucion(LocalDateTime.now());

                    SolicitudPrestamo solicitudGuardada = solicitudPrestamoRepository.save(solicitud);
                    return ResponseEntity.ok(solicitudGuardada);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarSolicitud(@PathVariable Integer id) {
        if (!solicitudPrestamoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        solicitudPrestamoRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}