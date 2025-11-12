package builder;

public class Casa {
    private String estrutura;
    private String telhado;
    private String paredes;

    public void setEstrutura(String estrutura) {
        this.estrutura = estrutura;
    }

    public void setParedes(String paredes) {
        this.paredes = paredes;
    }

    public void setTelhado(String telhado) {
        this.telhado = telhado;
    }

    @Override
    public String toString() {
        return "Casa construida: Estrutura " + estrutura + ", paredes: " + paredes + ", telhado: " + telhado;
    }
}
