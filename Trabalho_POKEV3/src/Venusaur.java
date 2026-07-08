import java.util.Scanner;

public class Venusaur extends Pokemon {
    private int usosSolarBeam = 5;
    private int usosRazorLeaf = 15;
    private int usosSleepPowder = 3;
    private int usosLeechSeed = 3;
    private int turnosFotossintese = 0;

    public Venusaur() {
        super("Venusaur", "Planta", 100, 55, 50);
    }

    @Override
    public void contarHistoria() {
        System.out.println("\n=== Venusaur ===");
        System.out.println("Tipo: Planta");
        System.out.println("Descrição: Criatura botânica que absorve energia solar para se fortalecer.");
        System.out.println("Regra especial: Fotossíntese - recupera 10% do HP máximo a cada 2 turnos.");
        System.out.println("Megaevolução: Aumenta ataque e defesa em 150% por 3 turnos (uso único por partida).");
    }

    @Override
    public ResultadoAtaque escolherAtaque() {
        Scanner scanner = new Scanner(System.in);
        int escolha;

        do {
            System.out.println("\nEscolha o ataque:");
            System.out.println("1 - Solar Beam (Dano: 80, Usos: " + usosSolarBeam + ")");
            System.out.println("2 - Razor Leaf (Dano: 50, Usos: " + usosRazorLeaf + ")");
            System.out.println("3 - Sleep Powder (Causa Sono, Usos: " + usosSleepPowder + ")");
            System.out.println("4 - Leech Seed (Drena Vida, Usos: " + usosLeechSeed + ")");

            escolha = scanner.nextInt();
        } while (escolha < 1 || escolha > 4);

        switch (escolha) {
            case 1:
                if (usosSolarBeam > 0) {
                    usosSolarBeam--;
                    System.out.println("Venusaur usou Solar Beam!");
                    return new ResultadoAtaque((int)(1 + 80 * (forcaAtaque / 100.0)), null, 0);
                }
                break;
            case 2:
                if (usosRazorLeaf > 0) {
                    usosRazorLeaf--;
                    System.out.println("Venusaur usou Razor Leaf!");
                    int dano = (int)(1 + 50 * (forcaAtaque / 100.0));
                    if (JogoInterface.criarNumeroAleatorio() < 40) {
                        System.out.println("Acerto crítico!");
                        dano *= 1.5;
                    }
                    return new ResultadoAtaque(dano, null, 0);
                }
                break;
            case 3:
                if (usosSleepPowder > 0) {
                    usosSleepPowder--;
                    System.out.println("Venusaur usou Sleep Powder!");
                    if (JogoInterface.criarNumeroAleatorio() < 75) {
                        return new ResultadoAtaque(0, "sono", 3);
                    }
                    System.out.println("Mas falhou!");
                    return new ResultadoAtaque(0, null, 0);
                }
                break;
            case 4:
                if (usosLeechSeed > 0) {
                    usosLeechSeed--;
                    System.out.println("Venusaur usou Leech Seed!");
                    return new ResultadoAtaque(0, "semente_suga", 5);
                }
                break;
        }

        System.out.println("Esse ataque não está mais disponível!");
        return escolherAtaque();
    }

    @Override
    public void aplicarEfeitosTurno() {
        super.aplicarEfeitosTurno();

        if (vida > 0 && !dormindo) {
            if (turnosFotossintese % 2 == 0) {
                int curaMaxima = vidaMaxima() - vida;
                int cura = Math.min(10, curaMaxima);
                if (cura > 0) {
                    vida += cura;
                    System.out.println(nome + " recuperou " + cura + " de vida com fotossíntese!");
                }
            }
            turnosFotossintese++;
        }
    }


    public int getUsosSolarBeam() {return usosSolarBeam;}
    public void setUsosSolarBeam(int usosSolarBeam) {this.usosSolarBeam = usosSolarBeam;}
    public int getUsosRazorLeaf() {return usosRazorLeaf;}
    public void setUsosRazorLeaf(int usosRazorLeaf) {this.usosRazorLeaf = usosRazorLeaf;}
    public int getUsosSleepPowder() {return usosSleepPowder;}
    public void setUsosSleepPowder(int usosSleepPowder) {this.usosSleepPowder = usosSleepPowder;}
    public int getUsosLeechSeed() {return usosLeechSeed;}
    public void setUsosLeechSeed(int usosLeechSeed) {this.usosLeechSeed = usosLeechSeed;}
    public int getTurnosFotossintese() {return turnosFotossintese;}
    public void setTurnosFotossintese(int turnosFotossintese) {this.turnosFotossintese = turnosFotossintese;}
}