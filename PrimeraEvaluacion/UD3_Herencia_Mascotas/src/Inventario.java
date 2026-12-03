public class Inventario {

    private Mascotas [] inventario = new Mascotas[10];
    private int numeroMascotas;

    private String nombre;

    public Inventario(String nombre) {
        this.nombre = nombre;
        this.numeroMascotas = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public Mascotas getMascotaByNombre(String nombre) {
        if(this.numeroMascotas > 0){
            for(int i = 0; i < this.numeroMascotas; i++){
                if(this.inventario[i].nombre.equalsIgnoreCase(nombre)){
                    return this.inventario[i];
                }
            }
        }
        return null;
    }


    public String getInfoInventario(){
        StringBuilder info = new StringBuilder();
        if(this.numeroMascotas > 0){
            for(int i = 0; i < this.numeroMascotas; i++){
                info.append(this.inventario[i].muestra()).append("\n");
            }
        }
        return info.toString();
    }

    

}
