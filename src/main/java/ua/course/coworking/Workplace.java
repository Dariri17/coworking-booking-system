package ua.course.coworking;
import jakarta.persistence.*;
@Entity @Table(name="cw_workplace") public class Workplace { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public String name; public java.math.BigDecimal price; @ManyToOne public Room room; }