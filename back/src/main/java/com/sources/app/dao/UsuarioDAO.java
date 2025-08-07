package com.sources.app.dao;

import com.sources.app.entities.Usuario;
import com.sources.app.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

/**
 * DAO para la entidad Usuario
 * Maneja todas las operaciones de base de datos relacionadas con usuarios
 */
public class UsuarioDAO {
    
    /**
     * Guardar un nuevo usuario
     */
    public Usuario guardar(Usuario usuario) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.persist(usuario);
            transaction.commit();
            return usuario;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }
    
    /**
     * Actualizar un usuario existente
     */
    public Usuario actualizar(Usuario usuario) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.merge(usuario);
            transaction.commit();
            return usuario;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }
    
    /**
     * Eliminar un usuario
     */
    public void eliminar(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Usuario usuario = session.get(Usuario.class, id);
            if (usuario != null) {
                session.remove(usuario);
            }
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }
    
    /**
     * Buscar usuario por ID
     */
    public Optional<Usuario> buscarPorId(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Usuario usuario = session.get(Usuario.class, id);
            return Optional.ofNullable(usuario);
        }
    }
    
    /**
     * Buscar usuario por email
     */
    public Optional<Usuario> buscarPorEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Usuario> query = session.createQuery(
                "FROM Usuario u WHERE u.email = :email", Usuario.class);
            query.setParameter("email", email);
            return query.uniqueResultOptional();
        }
    }
    
    /**
     * Buscar usuario por email y password (para login)
     */
    public Optional<Usuario> buscarPorEmailYPassword(String email, String password) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Usuario> query = session.createQuery(
                "FROM Usuario u WHERE u.email = :email AND u.password = :password AND u.activo = true", 
                Usuario.class);
            query.setParameter("email", email);
            query.setParameter("password", password);
            return query.uniqueResultOptional();
        }
    }
    
    /**
     * Buscar usuarios por tipo
     */
    public List<Usuario> buscarPorTipo(Usuario.TipoUsuario tipoUsuario) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Usuario> query = session.createQuery(
                "FROM Usuario u WHERE u.tipoUsuario = :tipoUsuario ORDER BY u.nombres", 
                Usuario.class);
            query.setParameter("tipoUsuario", tipoUsuario);
            return query.list();
        }
    }
    
    /**
     * Buscar usuarios activos
     */
    public List<Usuario> buscarActivos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Usuario> query = session.createQuery(
                "FROM Usuario u WHERE u.activo = true ORDER BY u.nombres", 
                Usuario.class);
            return query.list();
        }
    }
    
    /**
     * Buscar usuarios por país de origen
     */
    public List<Usuario> buscarPorPais(String pais) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Usuario> query = session.createQuery(
                "FROM Usuario u WHERE u.paisOrigen = :pais ORDER BY u.nombres", 
                Usuario.class);
            query.setParameter("pais", pais);
            return query.list();
        }
    }
    
    /**
     * Buscar usuarios por número de pasaporte
     */
    public Optional<Usuario> buscarPorPasaporte(String numeroPasaporte) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Usuario> query = session.createQuery(
                "FROM Usuario u WHERE u.numeroPasaporte = :numeroPasaporte", 
                Usuario.class);
            query.setParameter("numeroPasaporte", numeroPasaporte);
            return query.uniqueResultOptional();
        }
    }
    
    /**
     * Buscar usuarios por token de verificación
     */
    public Optional<Usuario> buscarPorTokenVerificacion(String token) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Usuario> query = session.createQuery(
                "FROM Usuario u WHERE u.tokenVerificacion = :token", 
                Usuario.class);
            query.setParameter("token", token);
            return query.uniqueResultOptional();
        }
    }
    
    /**
     * Obtener todos los usuarios
     */
    public List<Usuario> obtenerTodos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Usuario> query = session.createQuery(
                "FROM Usuario u ORDER BY u.nombres", Usuario.class);
            return query.list();
        }
    }
    
    /**
     * Contar usuarios por tipo
     */
    public long contarPorTipo(Usuario.TipoUsuario tipoUsuario) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                "SELECT COUNT(u) FROM Usuario u WHERE u.tipoUsuario = :tipoUsuario", 
                Long.class);
            query.setParameter("tipoUsuario", tipoUsuario);
            return query.uniqueResult();
        }
    }
    
    /**
     * Contar usuarios activos
     */
    public long contarActivos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                "SELECT COUNT(u) FROM Usuario u WHERE u.activo = true", 
                Long.class);
            return query.uniqueResult();
        }
    }
    
    /**
     * Verificar si existe un email
     */
    public boolean existeEmail(String email) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                "SELECT COUNT(u) FROM Usuario u WHERE u.email = :email", 
                Long.class);
            query.setParameter("email", email);
            return query.uniqueResult() > 0;
        }
    }
    
    /**
     * Verificar si existe un número de pasaporte
     */
    public boolean existePasaporte(String numeroPasaporte) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Long> query = session.createQuery(
                "SELECT COUNT(u) FROM Usuario u WHERE u.numeroPasaporte = :numeroPasaporte", 
                Long.class);
            query.setParameter("numeroPasaporte", numeroPasaporte);
            return query.uniqueResult() > 0;
        }
    }
    
    /**
     * Actualizar último acceso
     */
    public void actualizarUltimoAcceso(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query query = session.createQuery(
                "UPDATE Usuario u SET u.ultimoAcceso = CURRENT_TIMESTAMP WHERE u.id = :id");
            query.setParameter("id", id);
            query.executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }
    
    /**
     * Verificar email
     */
    public void verificarEmail(Long id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            Query query = session.createQuery(
                "UPDATE Usuario u SET u.emailVerificado = true, u.tokenVerificacion = null WHERE u.id = :id");
            query.setParameter("id", id);
            query.executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            throw e;
        }
    }
}
