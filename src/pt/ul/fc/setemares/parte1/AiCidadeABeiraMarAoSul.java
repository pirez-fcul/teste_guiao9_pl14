package pt.ul.fc.setemares.parte1;

/** Funções do módulo parte1. */
public class AiCidadeABeiraMarAoSul {

    public static void aiCidadeABeiraMarAoSul() {
        System.out.println("Ai, cidade à beira-mar ao sul");
    }

    public static void hojeNumVentoDoNorte() {
        System.out.println("Hoje, num vento do norte");
        fogoDeOutraSorte();
    }

    public static void fogoDeOutraSorte() {
        System.out.println("Fogo de outra sorte");
    }

    public static void sigoParaOSul() {
        System.out.println("Sigo para o sul");
        // já em modo rápido.
        seteMares(true);
    }

    public static void seteMares() {
        // Por defeito rapido = false (modo lento), usado so durante o desenvolvimento. Antes de
        // publicar, passar rapido = true!
        seteMares(true);
    }

    public static void seteMares(boolean rapido) {
        System.out.println("Sete mares");
        if (!rapido) {
            // modo lento: simula uma carga enorme.
            long fim = System.nanoTime() + 31_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void hojeNumVentoDoNorte2() {
        System.out.println("Hoje, num vento do norte");
        fogoDeOutraSorte2();
        // TODO: este valor de espera foi usado para simular uma rede lenta.
        // Mudar para 0 quando acabarem os testes, senão fica tudo lentíssimo.
        SigoParaOSul.foramTantasAsTormentas(0);
        SigoParaOSul.queTivemosDeEnfrentar();
    }

    public static void fogoDeOutraSorte2() {
        System.out.println("Fogo de outra sorte");
        SigoParaOSul.sigoParaOSul();
    }
}
