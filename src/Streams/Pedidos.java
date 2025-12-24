package Streams;

public class Pedidos {

    private int id;
    private double valor;
    private String categoria;
    private String status;

    public Pedidos(int id, double valor, String categoria, String status) {
        this.id = id;
        this.valor = valor;
        this.status = status;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return "Pedidos: " +
                "id=" + id +
                ", valor=" + valor +
                ", categoria='" + categoria + '\'' +
                ", status='" + status + "'";
    }
}
