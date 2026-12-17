package ua.course.coworking;
import jakarta.persistence.*;
@Entity @Table(name="cw_room") public class Room { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public String name; @ManyToOne public CoworkingSpace space; }