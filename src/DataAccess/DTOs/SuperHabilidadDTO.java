package DataAccess.DTOs;

public class SuperHabilidadDTO {

    private Integer peIdSuperHabilidad;
    private String peNombre;
    private String peEstado;
    private String peFechaCreacion;
    private String peFechaModifica;

    public SuperHabilidadDTO() {}

    public SuperHabilidadDTO(Integer peIdSuperHabilidad, String peNombre) {
        this.peIdSuperHabilidad = peIdSuperHabilidad;
        this.peNombre = peNombre;
    }

    public Integer getPeIdSuperHabilidad() { return peIdSuperHabilidad; }
    public void setPeIdSuperHabilidad(Integer peIdSuperHabilidad) { this.peIdSuperHabilidad = peIdSuperHabilidad; }

    public String getPeNombre() { return peNombre; }
    public void setPeNombre(String peNombre) { this.peNombre = peNombre; }

    public String getPeEstado() { return peEstado; }
    public void setPeEstado(String peEstado) { this.peEstado = peEstado; }

    public String getPeFechaCreacion() { return peFechaCreacion; }
    public void setPeFechaCreacion(String peFechaCreacion) { this.peFechaCreacion = peFechaCreacion; }

    public String getPeFechaModifica() { return peFechaModifica; }
    public void setPeFechaModifica(String peFechaModifica) { this.peFechaModifica = peFechaModifica; }
}
