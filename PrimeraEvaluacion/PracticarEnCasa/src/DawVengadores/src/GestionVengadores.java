public class GestionVengadores {
    // Atributo del equipo
    private Equipo equipo;

    // Constructor
    public GestionVengadores(Equipo equipo) {
        this.equipo = equipo;
    }

    // Comprobar que el codigo y el nombre sean validos antes de registrar
    public boolean registrarHeroe(Superheroe h) {
        if (h == null || !h.getCodigo().matches("V-[0-9]{4}") || h.getNombre().trim().isEmpty()) {
            return false;
        }
        return this.equipo.registrarHeroe(h);
    }
    // Buscar un heroe
    public Superheroe buscarHeroe(String codigo) { return this.equipo.buscarHeroe(codigo); }
    // Eliminar un heroe
    public boolean eliminarHeroe(String codigo) { return this.equipo.eliminarHeroe(codigo); }
    // Mostrar los heroes registrados
    public String mostrarHeroes() { return this.equipo.mostrarHeroes(); }

    // Buscar el heroe y realizar la mision si existe
    public boolean realizarMision(String codigo, int cantidad) {
        Superheroe h = this.buscarHeroe(codigo);
        if (h != null) {
            return h.realizarMision(cantidad);
        }
        return false;
    }

    // Buscar el heroe y entrenar si existe
    public boolean entrenarHeroe(String codigo, int cantidad) {
        Superheroe h = this.buscarHeroe(codigo);
        if (h != null) {
            return h.entrenar(cantidad);
        }
        return false;
    }
}
