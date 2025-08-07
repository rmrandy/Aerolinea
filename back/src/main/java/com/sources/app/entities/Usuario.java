package com.sources.app.entities;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Entidad Usuario para el sistema de Aerolínea
 * Maneja diferentes tipos de usuarios: administrador, empleado, webservice, visitante anónimo y registrado
 */
@Entity
@Table(name = "USUARIOS")
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;
    
    @Column(name = "EMAIL", unique = true, nullable = false, length = 100)
    private String email;
    
    @Column(name = "PASSWORD", nullable = false, length = 255)
    private String password;
    
    @Column(name = "NOMBRES", nullable = false, length = 100)
    private String nombres;
    
    @Column(name = "APELLIDOS", nullable = false, length = 100)
    private String apellidos;
    
    @Column(name = "EDAD")
    private Integer edad;
    
    @Column(name = "PAIS_ORIGEN", length = 100)
    private String paisOrigen;
    
    @Column(name = "NUMERO_PASAPORTE", length = 50)
    private String numeroPasaporte;
    
    @Enumerated(EnumType.STRING)
    @Column(name = "TIPO_USUARIO", nullable = false)
    private TipoUsuario tipoUsuario;
    
    @Column(name = "ACTIVO", nullable = false)
    private Boolean activo = true;
    
    @Column(name = "FECHA_REGISTRO", nullable = false)
    private LocalDateTime fechaRegistro;
    
    @Column(name = "ULTIMO_ACCESO")
    private LocalDateTime ultimoAcceso;
    
    @Column(name = "TOKEN_VERIFICACION", length = 255)
    private String tokenVerificacion;
    
    @Column(name = "EMAIL_VERIFICADO")
    private Boolean emailVerificado = false;
    
    // Enumeración para tipos de usuario
    public enum TipoUsuario {
        ADMINISTRADOR("Administrador"),
        EMPLEADO("Empleado"),
        WEBSERVICE("Webservice"),
        VISITANTE_ANONIMO("Visitante Anónimo"),
        VISITANTE_REGISTRADO("Visitante Registrado");
        
        private final String descripcion;
        
        TipoUsuario(String descripcion) {
            this.descripcion = descripcion;
        }
        
        public String getDescripcion() {
            return descripcion;
        }
    }
    
    // Constructores
    public Usuario() {
        this.fechaRegistro = LocalDateTime.now();
        this.activo = true;
        this.emailVerificado = false;
    }
    
    public Usuario(String email, String password, String nombres, String apellidos, TipoUsuario tipoUsuario) {
        this();
        this.email = email;
        this.password = password;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.tipoUsuario = tipoUsuario;
    }
    
    // Getters y Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getNombres() {
        return nombres;
    }
    
    public void setNombres(String nombres) {
        this.nombres = nombres;
    }
    
    public String getApellidos() {
        return apellidos;
    }
    
    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }
    
    public Integer getEdad() {
        return edad;
    }
    
    public void setEdad(Integer edad) {
        this.edad = edad;
    }
    
    public String getPaisOrigen() {
        return paisOrigen;
    }
    
    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }
    
    public String getNumeroPasaporte() {
        return numeroPasaporte;
    }
    
    public void setNumeroPasaporte(String numeroPasaporte) {
        this.numeroPasaporte = numeroPasaporte;
    }
    
    public TipoUsuario getTipoUsuario() {
        return tipoUsuario;
    }
    
    public void setTipoUsuario(TipoUsuario tipoUsuario) {
        this.tipoUsuario = tipoUsuario;
    }
    
    public Boolean getActivo() {
        return activo;
    }
    
    public void setActivo(Boolean activo) {
        this.activo = activo;
    }
    
    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }
    
    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    public LocalDateTime getUltimoAcceso() {
        return ultimoAcceso;
    }
    
    public void setUltimoAcceso(LocalDateTime ultimoAcceso) {
        this.ultimoAcceso = ultimoAcceso;
    }
    
    public String getTokenVerificacion() {
        return tokenVerificacion;
    }
    
    public void setTokenVerificacion(String tokenVerificacion) {
        this.tokenVerificacion = tokenVerificacion;
    }
    
    public Boolean getEmailVerificado() {
        return emailVerificado;
    }
    
    public void setEmailVerificado(Boolean emailVerificado) {
        this.emailVerificado = emailVerificado;
    }
    
    // Métodos de utilidad
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }
    
    public boolean puedeHacerReservaciones() {
        return tipoUsuario == TipoUsuario.VISITANTE_REGISTRADO || 
               tipoUsuario == TipoUsuario.ADMINISTRADOR || 
               tipoUsuario == TipoUsuario.EMPLEADO;
    }
    
    public boolean puedeDejarComentarios() {
        return tipoUsuario == TipoUsuario.VISITANTE_REGISTRADO || 
               tipoUsuario == TipoUsuario.ADMINISTRADOR || 
               tipoUsuario == TipoUsuario.EMPLEADO;
    }
    
    public boolean esAdministrador() {
        return tipoUsuario == TipoUsuario.ADMINISTRADOR;
    }
    
    public boolean esEmpleado() {
        return tipoUsuario == TipoUsuario.EMPLEADO;
    }
    
    public boolean esWebservice() {
        return tipoUsuario == TipoUsuario.WEBSERVICE;
    }
    
    public boolean esVisitanteAnonimo() {
        return tipoUsuario == TipoUsuario.VISITANTE_ANONIMO;
    }
    
    public boolean esVisitanteRegistrado() {
        return tipoUsuario == TipoUsuario.VISITANTE_REGISTRADO;
    }
    
    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", tipoUsuario=" + tipoUsuario +
                ", activo=" + activo +
                '}';
    }
}
