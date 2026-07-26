package gt.com.chn.prestamo.repository;

import gt.com.chn.prestamo.entity.Prestamo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PrestamoRepository extends JpaRepository<Prestamo, Integer> {

    List<Prestamo> findByIdCliente(Integer idCliente);
}