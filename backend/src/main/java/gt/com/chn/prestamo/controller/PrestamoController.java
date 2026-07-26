package gt.com.chn.prestamo.controller;

import gt.com.chn.prestamo.entity.Prestamo;
import gt.com.chn.prestamo.repository.PrestamoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/prestamos")
@CrossOrigin(origins = "*")
public class PrestamoController {

    private final PrestamoRepository prestamoRepository;

    public PrestamoController(PrestamoRepository prestamoRepository) {
        this.prestamoRepository = prestamoRepository;
    }

    @GetMapping
    public List<Prestamo> listarPrestamos() {
        return prestamoRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prestamo> buscarPrestamoPorId(@PathVariable Integer id) {
        return prestamoRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/cliente/{idCliente}")
    public List<Prestamo> listarPrestamosPorCliente(@PathVariable Integer idCliente) {
        return prestamoRepository.findByIdCliente(idCliente);
    }

    @PostMapping
    public Prestamo crearPrestamo(@RequestBody Prestamo prestamo) {
        prestamo.setFechaAprobacion(LocalDateTime.now());

        if (prestamo.getEstadoPago() == null || prestamo.getEstadoPago().isBlank()) {
            prestamo.setEstadoPago("PENDIENTE");
        }

        return prestamoRepository.save(prestamo);
    }
}