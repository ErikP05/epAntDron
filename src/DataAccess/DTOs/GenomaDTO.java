package DataAccess.DTOs;

public class GenomaDTO {

    private Integer peIdGenoma;
    private String peCodigo;
    private String peEstado;
    private String peFechaCreacion;
    private String peFechaModifica;

    public GenomaDTO() {}

    public GenomaDTO(Integer peIdGenoma, String peCodigo) {
        this.peIdGenoma = peIdGenoma;
        this.peCodigo = peCodigo;
    }

    public Integer getPeIdGenoma() { return peIdGenoma; }
    public void setPeIdGenoma(Integer peIdGenoma) { this.peIdGenoma = peIdGenoma; }

    public String getPeCodigo() { return peCodigo; }
    public void setPeCodigo(String peCodigo) { this.peCodigo = peCodigo; }

    public String getPeEstado() { return peEstado; }
    public void setPeEstado(String peEstado) { this.peEstado = peEstado; }

    public String getPeFechaCreacion() { return peFechaCreacion; }
    public void setPeFechaCreacion(String peFechaCreacion) { this.peFechaCreacion = peFechaCreacion; }

    public String getPeFechaModifica() { return peFechaModifica; }
    public void setPeFechaModifica(String peFechaModifica) { this.peFechaModifica = peFechaModifica; }
}
