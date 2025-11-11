package prototype;

public class Main {
    public static void main(String[] args) {
        CartaoVisita modelo = new CartaoVisita("Gabi", "SLA");
        CartaoVisita copia1 = modelo.clone();
        copia1.setNome("Maria");
        CartaoVisita copia2 = modelo.clone();
        copia2.setNome("Gabriela");
        copia2.setEmpresa("LTDA");

        System.out.println(modelo.getNome() + " " + modelo.getEmpresa());
        System.out.println(copia1.getNome() + " " + copia1.getEmpresa());
        System.out.println(copia2.getNome() + " " + copia2.getEmpresa());
    }
}
