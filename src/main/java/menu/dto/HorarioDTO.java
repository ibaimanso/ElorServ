package menu.dto;

public class HorarioDTO {

    private String dia;
    private Integer hora;
    private String texto;
    private String tipo;
    private String estado;

    public HorarioDTO(String dia, Integer hora, String texto, String tipo, String estado) {
        this.dia = dia;
        this.hora = hora;
        this.texto = texto;
        this.tipo = tipo;
        this.estado = estado;
    }

    public String getDia() { return dia; }
    public Integer getHora() { return hora; }
    public String getTexto() { return texto; }
    public String getTipo() { return tipo; }
    public String getEstado() { return estado; }
}
