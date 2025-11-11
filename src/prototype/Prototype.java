package prototype;

public interface Prototype {
    Prototype clone();
}

class CartaoVisita implements Prototype {
    private String nome;
    private String empresa;
    public CartaoVisita(String nome, String empresa){
        this.nome = nome;
        this.empresa = empresa;
    }
    public void setNome(String nome){this.nome = nome;}

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getNome() {
        return nome;
    }

    public String getEmpresa() {
        return empresa;
    }

    @Override
    public CartaoVisita clone() {
        return new CartaoVisita(this.nome, this.empresa);
    }
}