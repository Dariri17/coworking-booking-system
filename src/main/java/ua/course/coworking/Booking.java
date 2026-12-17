package ua.course.coworking;
import jakarta.persistence.*;
@Entity @Table(name="cw_booking") public class Booking { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @ManyToOne public User user; @ManyToOne public Workplace workplace; public java.time.Instant startAt; public java.time.Instant endAt; public String status; public java.math.BigDecimal amount; }