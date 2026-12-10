package DawZelda_HerenciaNiveles;

public class GestionZelda {

    private Grupo grupo;

    public GestionZelda(Grupo grupo) {
        this.grupo = grupo;
    }

    // Comprobar el código y el nombre antes de registrar
    public boolean registrarPersonaje(Personaje personaje) {
        if (personaje == null || !validarCodigo(personaje.getCodigo())
                || !tieneTexto(personaje.getNombre())) {
            return false;
        }

        return this.grupo.registrarPersonaje(personaje);
    }

    // El código empieza por Z- y termina con cuatro dígitos
    private boolean validarCodigo(String codigo) {
        if (codigo == null || codigo.length() != 6) {
            return false;
        }

        codigo = codigo.toUpperCase();
        if (codigo.charAt(0) != 'Z' || codigo.charAt(1) != '-') {
            return false;
        }

        for (int i = 2; i < codigo.length(); i++) {
            char digito = codigo.charAt(i);
            if (digito < '0' || digito > '9') {
                return false;
            }
        }

        return true;
    }

    // Comprobar que hay algo más que espacios o tabulaciones
    public static boolean tieneTexto(String texto) {
        if (texto == null) {
            return false;
        }

        for (int i = 0; i < texto.length(); i++) {
            if (texto.charAt(i) != ' ' && texto.charAt(i) != '\t') {
                return true;
            }
        }

        return false;
    }

    public Personaje buscarPersonaje(String codigo) {
        return this.grupo.buscarPersonaje(codigo);
    }

    public boolean eliminarPersonaje(String codigo) {
        return this.grupo.eliminarPersonaje(codigo);
    }

    public String mostrarPersonajes() {
        return this.grupo.mostrarPersonajes();
    }

    // Buscar al personaje antes de intentar el combate
    public boolean combatir(String codigo, int cantidad) {
        Personaje personaje = buscarPersonaje(codigo);
        if (personaje != null) {
            return personaje.combatir(cantidad);
        }
        return false;
    }

    // Buscar al personaje antes de recuperar su energía
    public boolean descansarPersonaje(String codigo, int cantidad) {
        Personaje personaje = buscarPersonaje(codigo);
        if (personaje != null) {
            return personaje.descansar(cantidad);
        }
        return false;
    }
}