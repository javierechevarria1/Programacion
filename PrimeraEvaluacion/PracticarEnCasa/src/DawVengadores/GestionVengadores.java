package DawVengadores;

public class GestionVengadores {

    private Equipo equipo;

    public GestionVengadores(Equipo equipo) {
        this.equipo = equipo;
    }

    // Validar el código y el nombre antes de registrar al héroe
    public boolean registrarHeroe(Superheroe heroe) {
        if (heroe == null || !validarCodigo(heroe.getCodigo())
                || !tieneTexto(heroe.getNombre())) {
            return false;
        }

        return this.equipo.registrarHeroe(heroe);
    }

    // Comprobar que el código empieza por V- y acaba en cuatro dígitos
    private boolean validarCodigo(String codigo) {
        if (codigo == null || codigo.length() != 6) {
            return false;
        }

        codigo = codigo.toUpperCase();
        if (codigo.charAt(0) != 'V' || codigo.charAt(1) != '-') {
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

    // Comprobar que el texto contiene algo más que espacios o tabulaciones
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

    public Superheroe buscarHeroe(String codigo) {
        return this.equipo.buscarHeroe(codigo);
    }

    public boolean eliminarHeroe(String codigo) {
        return this.equipo.eliminarHeroe(codigo);
    }

    public String mostrarHeroes() {
        return this.equipo.mostrarHeroes();
    }

    // Buscar al héroe antes de hacer la misión
    public boolean realizarMision(String codigo, int cantidad) {
        Superheroe heroe = buscarHeroe(codigo);
        if (heroe != null) {
            return heroe.realizarMision(cantidad);
        }
        return false;
    }

    // Buscar al héroe antes de entrenarlo
    public boolean entrenarHeroe(String codigo, int cantidad) {
        Superheroe heroe = buscarHeroe(codigo);
        if (heroe != null) {
            return heroe.entrenar(cantidad);
        }
        return false;
    }
}