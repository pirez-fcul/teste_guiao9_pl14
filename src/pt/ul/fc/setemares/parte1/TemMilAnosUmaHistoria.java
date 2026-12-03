package pt.ul.fc.setemares.parte1;

import pt.ul.fc.setemares.parte2.FogoDeOutraSorte;

/** Funções do módulo parte1. */
public class TemMilAnosUmaHistoria {

    public static void temMilAnosUmaHistoria() {
        System.out.println("Tem mil anos uma história");
        deViverANavegar();
        AiCidadeABeiraMarAoSul.aiCidadeABeiraMarAoSul();
        AiCidadeABeiraMarAoSul.hojeNumVentoDoNorte();
        AiCidadeABeiraMarAoSul.sigoParaOSul();
        AiCidadeABeiraMarAoSul.hojeNumVentoDoNorte2();
        SigoParaOSul2.seteMares();
        SigoParaOSul2.hojeNumVentoDoNorte();
        SigoParaOSul2.fogoDeOutraSorte();
        SigoParaOSul2.sigoParaOSul2();
        SigoParaOSul2.seteMares2();
        SigoParaOSul2.hojeNumVentoDoNorte2();
        FogoDeOutraSorte.fogoDeOutraSorte();
        FogoDeOutraSorte.sigoParaOSul();
        FogoDeOutraSorte.seteMares();
        FogoDeOutraSorte.hojeNumVentoDoNorte();
    }

    public static void deViverANavegar() {
        System.out.println("De viver a navegar");
        haMilAnosDeMemoriasAContar();
    }

    public static void haMilAnosDeMemoriasAContar() {
        System.out.println("Há mil anos de memórias a contar");
        // esta espera ativa serve apenas para imitar um cálculo demorado. Não esquecer de
        // a tirar antes de publicar. Caso contrário demora imenso tempo!
        // long fim = System.nanoTime() + 5_000 * 1_000_000L;
        // while (System.nanoTime() < fim) {
        //     espera ativa
        // }
        aiCidadeABeiraMarAzul();
        seOsMaresSaoSoSete();
    }

    public static void aiCidadeABeiraMarAzul() {
        System.out.println("Ai, cidade à beira-mar azul");
    }

    public static void seOsMaresSaoSoSete() {
        System.out.println("Se os mares são só sete");
        // esta espera só acontece com depurar = true.
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 70000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        haMaisTerraDoQueMar();
        voltareiAmorComAForcaDaMare();
    }

    public static void haMaisTerraDoQueMar() {
        System.out.println("Há mais terra do que mar");
    }

    public static void voltareiAmorComAForcaDaMare() {
        // Antes havia aqui um timeout; já foi removido.
        System.out.println("Voltarei amor com a força da maré");
    }
}
