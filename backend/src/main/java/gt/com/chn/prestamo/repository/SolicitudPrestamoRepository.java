package gt.com.chn.prestamo.repository;

import gt.com.chn.prestamo.entity.SolicitudPrestamo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SolicitudPrestamoRepository extends JpaRepository<SolicitudPrestamo, Integer> {

    List<SolicitudPrestamo> findByIdCliente(Integer idCliente);

    List<SolicitudPrestamo> findByIdClienteAndEstado(Integer idCliente, String estado);
}