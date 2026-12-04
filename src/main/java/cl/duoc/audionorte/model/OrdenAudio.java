package cl.duoc.audionorte.model;

public class OrdenAudio implements Resumible{
    private final String codigo;
    private String descripcion;
    private int cantidadSesiones;
    private EstadoOrden estado;
    private Artista artista;

    public OrdenAudio(String codigo, String descripcion, int cantidadSesiones, EstadoOrden estado, Artista artista) {
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.cantidadSesiones = cantidadSesiones;
        this.estado = estado;
        this.artista = artista;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidadSesiones() {
        return cantidadSesiones;
    }

    public void setCantidadSesiones(int cantidadSesiones) {
        this.cantidadSesiones = cantidadSesiones;
    }

    public EstadoOrden getEstado() {
        return estado;
    }

    public void setEstado(EstadoOrden estado) {
        this.estado = estado;
    }

    public Artista getArtista() {
        return artista;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }

    @Override
    public String obtenerResumen() {
        return "";
    }
}
