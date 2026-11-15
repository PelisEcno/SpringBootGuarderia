package com.guarderia2.guarderia2.entity;

import jakarta.persistence.*;
import lombok.Generated;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "usuario")
@Getter
@Setter
public class Usuarios {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_usuario")
    private Integer idUsuario;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "apellido")
    private String apellido;

    @Column(name="numero_documento")
    private String numeroDocumento;

    @Column(name="telefono")
    private String telefono;

    @Column(name = "correo")
    private String correo;

    @Column(name = "tipo_documento_id_tipo_documento")
    private Integer idTipoDocumento;

    @Column(name = "id_rol")
    private Integer idRol;

    @Column(name = "password")
    private String password;

    @Column(name = "estado")
    private Boolean estado;
}
