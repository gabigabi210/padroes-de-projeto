package decorator.useaCabeca;

public class Cafeteria {
    public static void main(String[] args) {
        Bebida bebida = new Expresso();
        System.out.println(bebida.getDescricao() + " $" + bebida.custo());

        Bebida bebida2 = new Cappuccino();
        bebida2 = new Mocha(bebida2);
        bebida2 = new Mocha(bebida2);
        bebida2 = new GotasDeChocolate(bebida2);
        System.out.println(bebida2.getDescricao() + " $" + bebida2.custo());

        Bebida bebida3 = new Expresso();
        bebida3 = new LeiteDeSoja(bebida3);
        bebida3 = new GotasDeChocolate(bebida3);
        bebida3 = new GotasDeChocolate(bebida3);
        System.out.println(bebida3.getDescricao() + " $" + bebida3.custo());
    }
}
