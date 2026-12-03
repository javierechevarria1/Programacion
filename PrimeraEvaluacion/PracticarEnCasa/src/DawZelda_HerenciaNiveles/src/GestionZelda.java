public class GestionZelda {
    // Atributo del grupo
    private Grupo grupo;

    // Constructor
    public GestionZelda(Grupo grupo) {
        this.grupo = grupo;
    }

    // Comprobar que el codigo y el nombre sean validos antes de registrar
    public boolean registrarPersonaje(Personaje h) {
        if (h == null || !h.getCodigo().matches("Z-[0-9]{4}") || h.getNombre().trim().isEmpty()) {
            return false;
        }
        return this.grupo.registrarPersonaje(h);
    }
    // Buscar un personaje
    public Personaje buscarPersonaje(String codigo) { return this.grupo.buscarPersonaje(codigo); }
    // Eliminar un personaje
    public boolean eliminarPersonaje(String codigo) { return this.grupo.eliminarPersonaje(codigo); }
    // Mostrar los personajes registrados
    public String mostrarPersonajes() { return this.grupo.mostrarPersonajes(); }

    // Buscar el personaje y combatir si existe
    public boolean combatir(String codigo, int cantidad) {
        Personaje h = this.buscarPersonaje(codigo);
        if (h != null) {
            return h.combatir(cantidad);
        }
        return false;
    }

    // Buscar el personaje y descansar si existe
    public boolean descansarPersonaje(String codigo, int cantidad) {
        Personaje h = this.buscarPersonaje(codigo);
        if (h != null) {
            return h.descansar(cantidad);
        }
        return false;
    }
}
