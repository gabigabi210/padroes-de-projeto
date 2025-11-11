package mediator;

import java.util.ArrayList;
import java.util.List;

public interface TorreControle {
    void notificar(Aeronave remetente, String evento);
}

class TorreControleConcreta implements TorreControle {
    private List<Aeronave> aeronaves = new ArrayList<>();
    public void adicionarAeronave(Aeronave aeronave){
        aeronaves.add(aeronave);
    }


    @Override
    public void notificar(Aeronave remetente, String evento) {
        if (evento.equals("pedir_pouso")){
            System.out.println("Torre: Recebi pedido de pouso de "+ ((Aviao)remetente).nome + ".");
            boolean pistaLivre = true;

            if (pistaLivre) {
                remetente.receberInstrucao("Pouso autorizado");
            } else {
                remetente.receberInstrucao("Aguarde. Pista ocupada.");
            }

            for (Aeronave a : aeronaves) {
                if (a != remetente) {
                    a.receberInstrucao("Atenção! Outro avião está pousando.");
                }
            }
        }
    }
}