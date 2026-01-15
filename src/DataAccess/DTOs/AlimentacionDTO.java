package DataAccess.DTOs;

public class AlimentacionDTO {

    private Integer peIdAlimentacion;
    private Integer peIdUsuario;
    private Integer peIdHormiga;
    private Integer peIdAlimento;
    private String peFecha;
    private String peResultado;
    private String peEstado;
    private String peFechaCreacion;
    private String peFechaModifica;

    public AlimentacionDTO() {}

    public AlimentacionDTO(Integer peIdAlimentacion, Integer peIdUsuario, Integer peIdHormiga, Integer peIdAlimento, String peFecha, String peResultado) {
        this.peIdAlimentacion = peIdAlimentacion;
        this.peIdUsuario = peIdUsuario;
        this.peIdHormiga = peIdHormiga;
        this.peIdAlimento = peIdAlimento;
        this.peFecha = peFecha;
        this.peResultado = peResultado;
    }

    public Integer getPeIdAlimentacion() { return peIdAlimentacion; }
    public void setPeIdAlimentacion(Integer peIdAlimentacion) { this.peIdAlimentacion = peIdAlimentacion; }

    public Integer getPeIdUsuario() { return peIdUsuario; }
    public void setPeIdUsuario(Integer peIdUsuario) { this.peIdUsuario = peIdUsuario; }

    public Integer getPeIdHormiga() { return peIdHormiga; }
    public void setPeIdHormiga(Integer peIdHormiga) { this.peIdHormiga = peIdHormiga; }

    public Integer getPeIdAlimento() { return peIdAlimento; }
    public void setPeIdAlimento(Integer peIdAlimento) { this.peIdAlimento = peIdAlimento; }

    public String getPeFecha() { return peFecha; }
    public void setPeFecha(String peFecha) { this.peFecha = peFecha; }

    public String getPeResultado() { return peResultado; }
    public void setPeResultado(String peResultado) { this.peResultado = peResultado; }

    public String getPeEstado() { return peEstado; }
    public void setPeEstado(String peEstado) { this.peEstado = peEstado; }

    public String getPeFechaCreacion() { return peFechaCreacion; }
    public void setPeFechaCreacion(String peFechaCreacion) { this.peFechaCreacion = peFechaCreacion; }

    public String getPeFechaModifica() { return peFechaModifica; }
    public void setPeFechaModifica(String peFechaModifica) { this.peFechaModifica = peFechaModifica; }
}
