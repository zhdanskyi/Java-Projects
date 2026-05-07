package model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "usuarios")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "apellido", nullable = false)
    private String lastName;

    @Column(name = "nombre", nullable = false)
    private String name;

    @Column(name = "correo", nullable = false, unique = true)
    private String email;

    @Column(name = "pass", nullable = false)
    private String password;

    @Transient // Este campo no se creará en la base de datos
    private int phone;

    // CONSTRUCTOR CORREGIDO
    public User(String name, String lastName, String email, String password, int phone) {
        this.name = name;
        this.lastName = lastName; // Antes tenías getLastName() aquí
        this.email = email;
        this.password = password;
        this.phone = phone;
    }

    // Constructor simplificado (útil para registros rápidos)
    public User(String name, String lastName, String email, String password) {
        this.name = name;
        this.lastName = lastName;
        this.email = email;
        this.password = password;
    }
}