package com.example.mediacloudbackend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "recursos")
public class Recurso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    private String tipo;

    private String nombreArchivo;

    private String tipoContenido;

    private Long tamano;

    private LocalDateTime fechaSubida;

    @Column(name = "archivo", columnDefinition = "bytea")
    private byte[] archivo;
    
    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    public Recurso() {
    }

    @PrePersist
    public void prePersist() {
        this.fechaSubida = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public String getTipoContenido() {
        return tipoContenido;
    }

    public Long getTamano() {
        return tamano;
    }

    public LocalDateTime getFechaSubida() {
        return fechaSubida;
    }

    public byte[] getArchivo() {
        return archivo;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public void setTipoContenido(String tipoContenido) {
        this.tipoContenido = tipoContenido;
    }

    public void setTamano(Long tamano) {
        this.tamano = tamano;
    }

    public void setFechaSubida(LocalDateTime fechaSubida) {
        this.fechaSubida = fechaSubida;
    }

    public void setArchivo(byte[] archivo) {
        this.archivo = archivo;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}