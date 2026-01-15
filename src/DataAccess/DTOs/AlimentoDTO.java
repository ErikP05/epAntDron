package DataAccess.DTOs;

public class AlimentoDTO {

    private Integer peIdAlimento;
    private Integer peIdTipoAlimento;
    private Integer peIdGenoma;
    private Boolean peDisponible;
    private String peFechaCarga;
    private String peEstado;
    private String peFechaCreacion;
    private String peFechaModifica;

    public AlimentoDTO() {}

    public AlimentoDTO(Integer peIdAlimento, Integer peIdTipoAlimento, Integer peIdGenoma, Boolean peDisponible, String peFechaCarga) {
        this.peIdAlimento = peIdAlimento;
        this.peIdTipoAlimento = peIdTipoAlimento;
        this.peIdGenoma = peIdGenoma;
        this.peDisponible = peDisponible;
        this.peFechaCarga = peFechaCarga;
    }

    public Integer getPeIdAlimento() { return peIdAlimento; }
    public void setPeIdAlimento(Integer peIdAlimento) { this.peIdAlimento = peIdAlimento; }

    public Integer getPeIdTipoAlimento() { return peIdTipoAlimento; }
    public void setPeIdTipoAlimento(Integer peIdTipoAlimento) { this.peIdTipoAlimento = peIdTipoAlimento; }

    public Integer getPeIdGenoma() { return peIdGenoma; }
    public void setPeIdGenoma(Integer peIdGenoma) { this.peIdGenoma = peIdGenoma; }

    public Boolean getPeDisponible() { return peDisponible; }
    public void setPeDisponible(Boolean peDisponible) { this.peDisponible = peDisponible; }

    public String getPeFechaCarga() { return peFechaCarga; }
    public void setPeFechaCarga(String peFechaCarga) { this.peFechaCarga = peFechaCarga; }

    public String getPeEstado() { return peEstado; }
    public void setPeEstado(String peEstado) { this.peEstado = peEstado; }

    public String getPeFechaCreacion() { return peFechaCreacion; }
    public void setPeFechaCreacion(String peFechaCreacion) { this.peFechaCreacion = peFechaCreacion; }

    public String getPeFechaModifica() { return peFechaModifica; }
    public void setPeFechaModifica(String peFechaModifica) { this.peFechaModifica = peFechaModifica; }
}
