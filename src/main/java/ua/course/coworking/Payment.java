package ua.course.coworking;
import jakarta.persistence.*;
@Entity @Table(name="cw_payment") public class Payment { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @OneToOne @JoinColumn(unique=true) public Booking booking; public java.math.BigDecimal amount; public java.time.Instant paidAt; }