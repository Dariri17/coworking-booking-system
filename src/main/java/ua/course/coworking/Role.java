package ua.course.coworking;
import jakarta.persistence.*;
@Entity @Table(name="cw_role") public class Role { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public String name; }