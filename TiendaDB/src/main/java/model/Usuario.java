package model;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Usuario {
    private int id;
    private String nombre;
    private String apellido;
    private String correo;
    private String pass;
    private int id_perfil;
}

