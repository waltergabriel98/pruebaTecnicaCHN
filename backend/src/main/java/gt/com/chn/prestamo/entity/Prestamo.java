package gt.com.chn.prestamo.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "prestamo")
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prestamo")
    private Integer idPrestamo;

    @Column(name = "id_solicitud")
    private Integer idSolicitud;

    @Column(name = "id_cliente")
    private Integer idCliente;

    @Column(name = "monto_aprobado")
    private BigDecimal montoAprobado;

    @Column(name = "plazo_meses")
    private Integer plazoMeses;

    @Column(name = "tasa_interes")
    private BigDecimal tasaInteres;

    @Column(name = "estado_pago")
    private String estadoPago;

    @Column(name = "fecha_aprobacion")
    private LocalDateTime fechaAprobacion;
}