import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Jogo implements JogoInterface {
    private ArrayList<Jogador> jogadores = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);
    private ArrayList<Integer> pokemonsEscolhidos = new ArrayList<>();

    @Override
    public ArrayList<Jogador> iniciarJogo() {
        try {
            System.out.println("=== Batalha Pokémon ===");
            System.out.println("Cada jogador escolherá dois Pokémon distintos.");

            for (int i = 1; i <= 2; i++) {
                System.out.println("\nJogador " + i + ", informe seu nome:");
                String nome = scanner.nextLine();

                Pokemon[] pokemonsDoJogador = new Pokemon[2];

                for (int j = 0; j < 2; j++) {
                    System.out.println("\nEscolha o Pokémon " + (j+1) + ":");
                    System.out.println("1 - Charizard (Fogo)");
                    System.out.println("2 - Blastoise (Água)");
                    System.out.println("3 - Venusaur (Planta)");
                    System.out.println("4 - Pikachu (Elétrico)");

                    int escolha;
                    do {
                        try {
                            escolha = scanner.nextInt();

                            // Verifica se o Pokémon já foi escolhido
                            if (pokemonsEscolhidos.contains(escolha)) {
                                System.out.println("Este Pokémon já foi escolhido! Escolha outro.");
                                escolha = -1;
                            } else if (escolha < 1 || escolha > 4) {
                                System.out.println("Opção inválida! Escolha de 1 a 4.");
                            }
                        } catch (InputMismatchException e) {
                            System.out.println("Digite um número válido!");
                            scanner.nextLine();
                            escolha = -1;
                        }
                    } while (escolha < 1 || escolha > 4);

                    pokemonsEscolhidos.add(escolha);

                    // Alterna a ordem de escolha para o segundo jogador
                    if (i == 2 && j == 0) {
                        System.out.println("\nJogador 2, escolha seu segundo Pokémon:");
                        // Mostra apenas os disponíveis
                        for (int k = 1; k <= 4; k++) {
                            if (!pokemonsEscolhidos.contains(k)) {
                                System.out.println(k + " - " + getNomePokemon(k));
                            }
                        }
                    }

                    switch (escolha) {
                        case 1:
                            pokemonsDoJogador[j] = new Charizard();
                            pokemonsDoJogador[j].contarHistoria();
                            break;
                        case 2:
                            pokemonsDoJogador[j] = new Blastoise();
                            pokemonsDoJogador[j].contarHistoria();
                            break;
                        case 3:
                            pokemonsDoJogador[j] = new Venusaur();
                            pokemonsDoJogador[j].contarHistoria();
                            break;
                        case 4:
                            pokemonsDoJogador[j] = new Pikachu();
                            pokemonsDoJogador[j].contarHistoria();
                            break;
                    }
                }

                jogadores.add(new Jogador(nome, pokemonsDoJogador));
                scanner.nextLine(); // Limpar buffer
            }

        } catch (Exception e) {
            System.out.println("Ocorreu um erro: " + e.getMessage());
            return iniciarJogo(); // Reiniciar em caso de erro
        }

        return jogadores;
    }

    private String getNomePokemon(int id) {
        return switch (id) {
            case 1 -> "Charizard (Fogo)";
            case 2 -> "Blastoise (Água)";
            case 3 -> "Venusaur (Planta)";
            case 4 -> "Pikachu (Elétrico)";
            default -> "";
        };
    }

    @Override
    public void jogarTurno(Jogador jogador) {
        Jogador oponente = getOponente(jogador);
        Pokemon ativo = jogador.getPokemons()[jogador.getPokemonAtivo()];

        if (ativo.getVida() <= 0) {

            // Encontra o Pokémon reserva (alternativo)
            int indiceReserva = (jogador.getPokemonAtivo() == 0) ? 1 : 0;
            Pokemon reserva = jogador.getPokemons()[indiceReserva];

            if (reserva.getVida() <= 0) {
                System.out.println(reserva.getNome() + " também está desmaiado!");
                System.out.println("Todos os Pokémon de " + jogador.getNome() + " foram derrotados!");
                return;
            }

            // Troca automática
            System.out.println("Troca automática para " + reserva.getNome());
            jogador.setPokemonAtivo(indiceReserva);
            ativo = reserva; // Atualiza a referência
        }

        Pokemon oponenteAtivo = oponente.getPokemons()[oponente.getPokemonAtivo()];

        System.out.println("\n=== Turno de " + jogador.getNome() + " ===");
        System.out.println("Seu Pokémon: " + ativo.getNome() + " (Vida: " + ativo.getVida() + ")");
        System.out.println("Pokémon Oponente: " + oponenteAtivo.getNome() + " (Vida: " + oponenteAtivo.getVida() + ")");

        // Menu principal (
        int acao;
        do {
            System.out.println("\nEscolha sua ação:");
            System.out.println("1 - Atacar");
            System.out.println("2 - Usar Item");
            System.out.println("3 - Trocar Pokémon");
            System.out.println("4 - Megaevoluir");

            try {
                acao = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Digite um número válido!");
                scanner.nextLine();
                acao = -1;
            }
        } while (acao < 1 || acao > 4);

        // Processar ação escolhida
        switch (acao) {
            case 1 -> atacar(jogador, oponente);
            case 2 -> usarItem(jogador);
            case 3 -> trocarPokemon(jogador);
            case 4 -> megaEvoluir(jogador);
        }

        // Aplicar efeitos de fim de turno
        aplicarEfeitosTurno(jogador, oponente);
    }

    private void atacar(Jogador atacante, Jogador defensor) {
        Pokemon ativo = atacante.getPokemons()[atacante.getPokemonAtivo()];
        Pokemon oponente = defensor.getPokemons()[defensor.getPokemonAtivo()];

        // Verificar se o atacante pode agir
        if (ativo.getVida() <= 0) {
            System.out.println(ativo.getNome() + " está desmaiado e não pode atacar!");
            return;
        }

        if (ativo.isDormindo()) {
            System.out.println(ativo.getNome() + " está dormindo e não pode atacar!");
            return;
        }

        if (ativo.isParalisado() && JogoInterface.criarNumeroAleatorio() < 25) {
            System.out.println(ativo.getNome() + " está paralisado e não conseguiu atacar!");
            return;
        }

        ResultadoAtaque resultado = ativo.escolherAtaque();

        if ("bloqueio".equals(oponente.getEfeitoAtivo())) {
            System.out.println(oponente.getNome() + " bloqueou o ataque com Protect!");
            oponente.removerEfeito();
            return;
        }

        if (resultado.getDano() > 0) {
            double multiplicador = calcularMultiplicadorTipo(ativo.getTipo(), oponente.getTipo());

            int defesa = oponente.isDefesaReduzida() ?
                    oponente.getForcaDefesa() / 2 :
                    oponente.getForcaDefesa();

            int danoFinal = (int)(resultado.getDano() * (1 - defesa/100.0) * multiplicador);
            danoFinal = Math.max(1, danoFinal); // Mínimo 1 de dano

            oponente.setVida(oponente.getVida() - danoFinal);
            System.out.println(ativo.getNome() + " causou " + danoFinal + " de dano!");

            // Mensagem de vantagem
            if (multiplicador > 1.0) {
                System.out.println("É super efetivo!");
            } else if (multiplicador < 1.0) {
                System.out.println("Não foi muito efetivo...");
            }
        }

        // Aplicar efeitos secundários
        if (resultado.getEfeito() != null) {
            if (resultado.getEfeito().equals("semente_suga")) {
                oponente.setPokemonQueAplicouLeechSeed(ativo);
            }
            oponente.aplicarEfeito(resultado.getEfeito(), resultado.getDuracao());
        }

        // Verificar se o oponente desmaiou
        if (oponente.getVida() <= 0) {
            System.out.println(oponente.getNome() + " desmaiou!");
            defensor.setPokemonsRestantes(defensor.getPokemonsRestantes() - 1);
        }
    }
    private double calcularMultiplicadorTipo(String tipoAtacante, String tipoDefensor) {
        // Fogo > Grama > Água > Fogo
        if (tipoAtacante.equals("Fogo") && tipoDefensor.equals("Planta")) return 2.0;
        if (tipoAtacante.equals("Planta") && tipoDefensor.equals("Água")) return 2.0;
        if (tipoAtacante.equals("Água") && tipoDefensor.equals("Fogo")) return 2.0;
        return 1.0; // Neutro para outros casos
    }

    private void usarItem(Jogador jogador) {
        if (jogador.getInventario().isEmpty()) {
            System.out.println("Você não tem itens!");
            return;
        }

        System.out.println("\nItens disponíveis:");
        for (int i = 0; i < jogador.getInventario().size(); i++) {
            System.out.println((i+1) + " - " + jogador.getInventario().get(i).getNome());
        }

        System.out.println("0 - Cancelar");

        int itemEscolhido;
        do {
            try {
                itemEscolhido = scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Digite um número válido!");
                scanner.nextLine();
                itemEscolhido = -1;
            }
        } while (itemEscolhido < 0 || itemEscolhido > jogador.getInventario().size());

        if (itemEscolhido == 0) {
            System.out.println("Ação cancelada.");
            jogarTurno(jogador); // Volta ao menu principal
            return;
        }

        Item item = jogador.getInventario().get(itemEscolhido - 1);
        item.usar(jogador.getPokemons()[jogador.getPokemonAtivo()]);
        jogador.getInventario().remove(itemEscolhido - 1);
    }

    private void trocarPokemon(Jogador jogador) {
        if (jogador.getTrocasRestantes() <= 0) {
            System.out.println("Você não pode mais trocar de Pokémon nesta partida!");
            return;
        }

        int pokemonAtual = jogador.getPokemonAtivo();
        int novoPokemon = (pokemonAtual == 0) ? 1 : 0;

        if (jogador.getPokemons()[novoPokemon].getVida() <= 0) {
            System.out.println(jogador.getPokemons()[novoPokemon].getNome() + " está desmaiado e não pode ser usado!");
            return;
        }

        jogador.setPokemonAtivo(novoPokemon);
        jogador.reduzirTrocas();
        System.out.println("Você trocou para " + jogador.getPokemons()[novoPokemon].getNome() + "!");
        System.out.println("Trocas restantes: " + jogador.getTrocasRestantes());
    }

    private void trocarPokemonForcado(Jogador jogador) {
        int novoAtivo = (jogador.getPokemonAtivo() == 0) ? 1 : 0;

        if (jogador.getPokemons()[novoAtivo].getVida() <= 0) {
            System.out.println("Não há Pokémon válido para trocar!");
            return;
        }

        jogador.setPokemonAtivo(novoAtivo);
        System.out.println("Você trocou para " + jogador.getPokemons()[novoAtivo].getNome() + "!");
    }

    private void megaEvoluir(Jogador jogador) {
        Pokemon ativo = jogador.getPokemons()[jogador.getPokemonAtivo()];

        if (jogador.isJaMegaEvoluiu()) {
            System.out.println("Você já usou sua megaevolução nesta partida!");
            return;
        }

        if (ativo.isMegaEvoluido()) {
            System.out.println(ativo.getNome() + " já está megaevoluído!");
            return;
        }

        ativo.megaEvoluir();
        jogador.setJaMegaEvoluiu(true);
        System.out.println(ativo.getNome() + " megaevoluiu para Mega " + ativo.getNome() + "!");
    }

    private void aplicarEfeitosTurno(Jogador jogador, Jogador oponente) {
        jogador.getPokemons()[jogador.getPokemonAtivo()].aplicarEfeitosTurno();
        oponente.getPokemons()[oponente.getPokemonAtivo()].aplicarEfeitosTurno();
    }

    @Override
    public boolean jogoAcabou() {
        for (Jogador jogador : jogadores) {
            boolean todosDesmaiados = true;
            for (Pokemon pokemon : jogador.getPokemons()) {
                if (pokemon.getVida() > 0) {
                    todosDesmaiados = false;
                    break;
                }
            }
            if (todosDesmaiados) {
                return true;
            }
        }
        return false;
    }

    public void pontuacao() {
        Jogador vencedor = null;
        for (Jogador jogador : jogadores) {
            if (jogador.getPokemonsRestantes() > 0) {
                vencedor = jogador;
                break;
            }
        }

        System.out.println("\n=== FIM DE JOGO ===");
        if (vencedor != null) {
            System.out.println("Vencedor: " + vencedor.getNome() + "!");
            System.out.println("Pokémon restantes:");
            for (Pokemon pokemon : vencedor.getPokemons()) {
                if (pokemon.getVida() > 0) {
                    System.out.println("- " + pokemon.getNome() + " (Vida: " + pokemon.getVida() + ")");
                }
            }


            Ranking.registrarVitoria(vencedor.getNome());
            Ranking.exibirRanking();
        } else {
            System.out.println("Empate! Nenhum vencedor.");
        }
    }


    private Jogador getOponente(Jogador jogador) {
        for (Jogador j : jogadores) {
            if (!j.equals(jogador)) {
                return j;
            }
        }
        return null;
    }
}