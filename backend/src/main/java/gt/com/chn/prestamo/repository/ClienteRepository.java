package gt.com.chn.prestamo.repository;
import gt.com.chn.prestamo.entity.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
