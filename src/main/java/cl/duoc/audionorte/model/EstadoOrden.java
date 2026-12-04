package cl.duoc.audionorte.model;

public class EstadoOrden {

    private String nombre;

    public EstadoOrden(String nombre){
        setNombre(nombre);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El estado no puede esta vacio");
        }
        String texto = nombre.trim();
        if (texto.equalsIgnoreCase("Pendiente")) {
            this.nombre = "Pendiente";
        } else if (texto.equalsIgnoreCase("En proceso")) {
            this.nombre = "En proceso";
        }else if (texto.equalsIgnoreCase("Finalizado")) {
            this.nombre = "Finalizado";
        }else {
            throw new IllegalArgumentException("El estado no es válido use: Pendiente, En proceso o Finalizado");
        }
    }

    public boolean esFinalizado(){
        return this.nombre.equals("Es finalizado");
    }

    public void avanzar(){
        if (this.nombre.equals("Pendiente")) {
            this.nombre = "En proceso";
        } else if (this.nombre.equals("En proceso")) {
            this.nombre = "Finalizado";
        } else {
            throw new IllegalArgumentException("Una solicitud terminada no puede continuar");
        }



    }

}
