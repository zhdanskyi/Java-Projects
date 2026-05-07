package model;

import com.google.protobuf.ExperimentalApi;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Ciclos implements Serializable {
    private int id;
    private String nombre;
    private String siglas;
}
