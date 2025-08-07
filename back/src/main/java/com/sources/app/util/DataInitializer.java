package com.sources.app.util;

import com.sources.app.dao.UsuarioDAO;
import com.sources.app.entities.Usuario;

import java.util.Arrays;
import java.util.List;

/**
 * Clase para inicializar datos dummy en la base de datos
 */
public class DataInitializer {
    
    private static final UsuarioDAO usuarioDAO = new UsuarioDAO();
    
    /**
     * Inicializar datos dummy de usuarios
     */
    public static void inicializarUsuarios() {
        System.out.println("🔧 Inicializando datos dummy de usuarios...");
        
        List<Usuario> usuariosDummy = Arrays.asList(
            // Administradores
            crearUsuario("admin@aerolinea.com", "admin123", "Juan", "Administrador", 35, "México", "MEX123456", Usuario.TipoUsuario.ADMINISTRADOR),
            crearUsuario("maria.admin@aerolinea.com", "admin456", "María", "González", 42, "España", "ESP789012", Usuario.TipoUsuario.ADMINISTRADOR),
            
            // Empleados
            crearUsuario("empleado1@aerolinea.com", "emp123", "Carlos", "López", 28, "México", "MEX234567", Usuario.TipoUsuario.EMPLEADO),
            crearUsuario("empleado2@aerolinea.com", "emp456", "Ana", "Martínez", 31, "Colombia", "COL345678", Usuario.TipoUsuario.EMPLEADO),
            crearUsuario("empleado3@aerolinea.com", "emp789", "Roberto", "Fernández", 29, "Argentina", "ARG456789", Usuario.TipoUsuario.EMPLEADO),
            
            // Webservices
            crearUsuario("webservice@aerolinea.com", "ws123", "API", "Service", null, "Sistema", null, Usuario.TipoUsuario.WEBSERVICE),
            crearUsuario("mobile@aerolinea.com", "mobile123", "Mobile", "App", null, "Sistema", null, Usuario.TipoUsuario.WEBSERVICE),
            
            // Visitantes Registrados
            crearUsuario("cliente1@email.com", "cliente123", "Pedro", "García", 25, "México", "MEX567890", Usuario.TipoUsuario.VISITANTE_REGISTRADO),
            crearUsuario("cliente2@email.com", "cliente456", "Laura", "Rodríguez", 33, "Chile", "CHI678901", Usuario.TipoUsuario.VISITANTE_REGISTRADO),
            crearUsuario("cliente3@email.com", "cliente789", "Miguel", "Hernández", 27, "Perú", "PER789012", Usuario.TipoUsuario.VISITANTE_REGISTRADO),
            crearUsuario("cliente4@email.com", "cliente012", "Carmen", "Jiménez", 38, "Venezuela", "VEN890123", Usuario.TipoUsuario.VISITANTE_REGISTRADO),
            crearUsuario("cliente5@email.com", "cliente345", "Diego", "Moreno", 22, "Ecuador", "ECU901234", Usuario.TipoUsuario.VISITANTE_REGISTRADO),
            crearUsuario("cliente6@email.com", "cliente678", "Sofia", "Pérez", 29, "Uruguay", "URU012345", Usuario.TipoUsuario.VISITANTE_REGISTRADO),
            crearUsuario("cliente7@email.com", "cliente901", "Andrés", "Torres", 35, "Paraguay", "PAR123456", Usuario.TipoUsuario.VISITANTE_REGISTRADO),
            crearUsuario("cliente8@email.com", "cliente234", "Valentina", "Silva", 26, "Bolivia", "BOL234567", Usuario.TipoUsuario.VISITANTE_REGISTRADO),
            crearUsuario("cliente9@email.com", "cliente567", "Fernando", "Castro", 31, "Brasil", "BRA345678", Usuario.TipoUsuario.VISITANTE_REGISTRADO),
            crearUsuario("cliente10@email.com", "cliente890", "Isabella", "Reyes", 24, "Panamá", "PAN456789", Usuario.TipoUsuario.VISITANTE_REGISTRADO)
        );
        
        int usuariosCreados = 0;
        int usuariosExistentes = 0;
        
        for (Usuario usuario : usuariosDummy) {
            try {
                // Verificar si el usuario ya existe
                if (usuarioDAO.existeEmail(usuario.getEmail())) {
                    usuariosExistentes++;
                    continue;
                }
                
                // Guardar el usuario
                usuarioDAO.guardar(usuario);
                usuariosCreados++;
                
            } catch (Exception e) {
                System.err.println("Error al crear usuario " + usuario.getEmail() + ": " + e.getMessage());
            }
        }
        
        System.out.println("✅ Datos dummy inicializados:");
        System.out.println("   - Usuarios creados: " + usuariosCreados);
        System.out.println("   - Usuarios existentes: " + usuariosExistentes);
        System.out.println("   - Total procesados: " + usuariosDummy.size());
    }
    
    /**
     * Crear un usuario con los datos proporcionados
     */
    private static Usuario crearUsuario(String email, String password, String nombres, String apellidos, 
                                       Integer edad, String paisOrigen, String numeroPasaporte, 
                                       Usuario.TipoUsuario tipoUsuario) {
        Usuario usuario = new Usuario();
        usuario.setEmail(email);
        usuario.setPassword(password);
        usuario.setNombres(nombres);
        usuario.setApellidos(apellidos);
        usuario.setEdad(edad);
        usuario.setPaisOrigen(paisOrigen);
        usuario.setNumeroPasaporte(numeroPasaporte);
        usuario.setTipoUsuario(tipoUsuario);
        usuario.setEmailVerificado(true); // Para usuarios dummy, asumimos que están verificados
        return usuario;
    }
    
    /**
     * Mostrar estadísticas de usuarios
     */
    public static void mostrarEstadisticas() {
        System.out.println("\n📊 Estadísticas de usuarios:");
        System.out.println("   - Total usuarios: " + usuarioDAO.contarActivos());
        System.out.println("   - Administradores: " + usuarioDAO.contarPorTipo(Usuario.TipoUsuario.ADMINISTRADOR));
        System.out.println("   - Empleados: " + usuarioDAO.contarPorTipo(Usuario.TipoUsuario.EMPLEADO));
        System.out.println("   - Webservices: " + usuarioDAO.contarPorTipo(Usuario.TipoUsuario.WEBSERVICE));
        System.out.println("   - Visitantes registrados: " + usuarioDAO.contarPorTipo(Usuario.TipoUsuario.VISITANTE_REGISTRADO));
    }
    
    /**
     * Método principal para ejecutar la inicialización
     */
    public static void main(String[] args) {
        try {
            inicializarUsuarios();
            mostrarEstadisticas();
        } catch (Exception e) {
            System.err.println("Error durante la inicialización: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
