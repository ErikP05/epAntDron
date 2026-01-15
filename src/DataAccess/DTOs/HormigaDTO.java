package DataAccess.DTOs;

public class HormigaDTO {

    private Integer IdHormiga;
    private Integer IdHormigaTipo;
    private Integer IdSexo;
    private Integer IdEstado;
    private String Nombre;
    private String Descripcion;
    private String Estado;
    private String FechaCreacion;
    private String FechaModifica;

    public Integer getIdHormiga() { return IdHormiga; }
    public void setIdHormiga(Integer v) { IdHormiga = v; }

    public Integer getIdHormigaTipo() { return IdHormigaTipo; }
    public void setIdHormigaTipo(Integer v) { IdHormigaTipo = v; }

    public Integer getIdSexo() { return IdSexo; }
    public void setIdSexo(Integer v) { IdSexo = v; }

    public Integer getIdEstado() { return IdEstado; }
    public void setIdEstado(Integer v) { IdEstado = v; }

    public String getNombre() { return Nombre; }
    public void setNombre(String v) { Nombre = v; }

    public String getDescripcion() { return Descripcion; }
    public void setDescripcion(String v) { Descripcion = v; }

    public String getEstado() { return Estado; }
    public void setEstado(String v) { Estado = v; }

    public String getFechaCreacion() { return FechaCreacion; }
    public void setFechaCreacion(String v) { FechaCreacion = v; }

    public String getFechaModifica() { return FechaModifica; }
    public void setFechaModifica(String v) { FechaModifica = v; }
}
