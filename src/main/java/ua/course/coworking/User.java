package ua.course.coworking;
import jakarta.persistence.*;
@Entity @Table(name="cw_user") public class User { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @Column(unique=true,nullable=false) public String username; @com.fasterxml.jackson.annotation.JsonIgnore public String password; @ManyToOne public Role role; }