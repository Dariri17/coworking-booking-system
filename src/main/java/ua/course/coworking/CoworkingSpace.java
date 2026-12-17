package ua.course.coworking;
import jakarta.persistence.*;
@Entity @Table(name="cw_coworkingspace") public class CoworkingSpace { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public String name; public String address; }