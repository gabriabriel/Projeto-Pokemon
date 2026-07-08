public abstract class Pokemon {
    protected String nome;
    protected String tipo;
    protected Integer vida;
    protected Integer forcaAtaque;
    protected Integer forcaDefesa;
    protected boolean paralisado = false;
    protected boolean envenenado = false;
    protected boolean dormindo = false;
    protected boolean queimando = false;
    protected int turnosDormindo = 0;
    protected int turnosParalisado = 0;
    protected int turnosEnvenenado = 0;
    protected int turnosQueimando = 0;
    protected boolean megaEvoluido = false;
    protected int turnosMegaEvoluido = 0;
    protected boolean defesaReduzida = false;
    protected int turnosDefesaReduzida = 0;
    protected String efeitoAtivo = null;
    protected int turnosEfeito = 0;
    private Pokemon pokemonQueAplicouLeechSeed;

    public Pokemon(String nome, String tipo, Integer vida, Integer forcaAtaque, Integer forcaDefesa) {
        this.nome = nome;
        this.tipo = tipo;
        this.vida = vida;
        this.forcaAtaque = forcaAtaque;
        this.forcaDefesa = forcaDefesa;
    }

    public abstract ResultadoAtaque escolherAtaque();
    public abstract void contarHistoria();

    public void megaEvoluir() {
        if (!megaEvoluido) {
            megaEvoluido = true;
            turnosMegaEvoluido = 3;
            forcaAtaque = (int)(forcaAtaque * 2.5);
            forcaDefesa = (int)(forcaDefesa * 2.5);
            System.out.println(nome + " megaevoluiu! Atributos aumentados em 50%!");
        }
    }

    public void verificarMegaEvolucao() {
        if (megaEvoluido) {
            turnosMegaEvoluido--;
            if (turnosMegaEvoluido <= 0) {
                megaEvoluido = false;
                forcaAtaque = (int)(forcaAtaque / 2.5);
                forcaDefesa = (int)(forcaDefesa / 2.5);
                System.out.println(nome + " voltou ao normal!");
            }
        }
    }

    public void aplicarEfeitosTurno() {
        verificarMegaEvolucao();

        if (dormindo) {
            turnosDormindo--;
            System.out.println(nome + " está dormindo...");
            if (turnosDormindo <= 0) {
                dormindo = false;
                System.out.println(nome + " acordou!");
            }
            return;
        }

        if (paralisado) {
            turnosParalisado--;
            if (JogoInterface.criarNumeroAleatorio() < 25) {
                System.out.println(nome + " está paralisado e não pode agir!");
                if (turnosParalisado <= 0) {
                    paralisado = false;
                    System.out.println(nome + " se recuperou da paralisia!");
                }
                return;
            }
            if (turnosParalisado <= 0) {
                paralisado = false;
                System.out.println(nome + " se recuperou da paralisia!");
            }
        }

        if (queimando) {
            int danoQueimadura = 8;
            System.out.println(nome + " sofreu " + danoQueimadura + " de dano por queimadura!");
            setVida(getVida() - danoQueimadura);
            turnosQueimando--;
            if (turnosQueimando <= 0) {
                queimando = false;
                System.out.println(nome + " se recuperou da queimadura!");
            }
        }

        if (envenenado) {
            int danoVeneno = 5;
            System.out.println(nome + " sofreu " + danoVeneno + " de dano por veneno!");
            setVida(getVida() - danoVeneno);
            turnosEnvenenado--;
            if (turnosEnvenenado <= 0) {
                envenenado = false;
                System.out.println(nome + " se recuperou do veneno!");
            }
        }

        if (efeitoAtivo != null && efeitoAtivo.equals("semente_suga")) {
            int dano = (int)(vidaMaxima() * 0.1);
            System.out.println(nome + " perdeu " + dano + " de vida por Leech Seed!");
            setVida(getVida() - dano);
            if (pokemonQueAplicouLeechSeed != null && pokemonQueAplicouLeechSeed.getVida() > 0) {
                int cura = Math.min(dano, pokemonQueAplicouLeechSeed.vidaMaxima() - pokemonQueAplicouLeechSeed.getVida());
                pokemonQueAplicouLeechSeed.setVida(pokemonQueAplicouLeechSeed.getVida() + cura);
                System.out.println(pokemonQueAplicouLeechSeed.getNome() + " recuperou " + cura + " de vida com Leech Seed!");
            }

            turnosEfeito--;
            if (turnosEfeito <= 0) {
                efeitoAtivo = null;
                pokemonQueAplicouLeechSeed = null;
                System.out.println("O efeito Leech Seed acabou!");
            }
        }

        if (defesaReduzida) {
            turnosDefesaReduzida--;
            if (turnosDefesaReduzida <= 0) {
                defesaReduzida = false;
                System.out.println(nome + " recuperou sua defesa normal!");
            }
        }

        if (vida <= 0) {
            System.out.println(nome + " desmaiou!");
            resetarEfeitos();
        }
    }

    public void aplicarEfeito(String efeito, int duracao) {
        switch (efeito) {
            case "sono":
                setDormindo(true);
                this.turnosDormindo = duracao;
                System.out.println(nome + " adormeceu profundamente!");
                break;
            case "paralisia":
                setParalisado(true);
                this.turnosParalisado = duracao;
                System.out.println(nome + " foi paralisado!");
                break;
            case "queimadura":
                setQueimando(true);
                this.turnosQueimando = duracao;
                System.out.println(nome + " começou a queimar!");
                break;
            case "reducao_defesa":
                setDefesaReduzida(true);
                this.turnosDefesaReduzida = duracao;
                System.out.println(nome + " teve sua defesa reduzida!");
                break;
            default:
                this.efeitoAtivo = efeito;
                this.turnosEfeito = duracao;
                System.out.println(nome + " foi afetado por " + efeito + " por " + duracao + " turnos!");
                break;
        }
    }

    public int vidaMaxima() {
        return 100;
    }

    public void removerEfeito() {
        this.efeitoAtivo = null;
        this.turnosEfeito = 0;
    }

    private void resetarEfeitos() {
        paralisado = false;
        envenenado = false;
        dormindo = false;
        queimando = false;
        efeitoAtivo = null;
        defesaReduzida = false;
        pokemonQueAplicouLeechSeed = null;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public String getTipo() { return tipo; }
    public Integer getVida() { return vida; }
    public void setVida(Integer vida) {
        boolean estavaVivo = this.vida > 0;
        this.vida = Math.max(0, Math.min(vida, vidaMaxima()));


        if (estavaVivo && this.vida <= 0) {
            System.out.println(this.nome + " desmaiou!");
            SoundPlayer.tocarSom("desmaio.wav");
            resetarEfeitos();
        }
    }
    public Integer getForcaAtaque() { return forcaAtaque; }
    public Integer getForcaDefesa() { return forcaDefesa; }
    public boolean isParalisado() { return paralisado; }
    public boolean isEnvenenado() { return envenenado; }
    public boolean isDormindo() { return dormindo; }
    public boolean isQueimando() { return queimando; }
    public boolean isMegaEvoluido() { return megaEvoluido; }
    public boolean isDefesaReduzida() { return defesaReduzida; }
    public void setNome(String nome) {this.nome = nome;}
    public void setTipo(String tipo) {this.tipo = tipo;}
    public void setForcaAtaque(Integer forcaAtaque) {this.forcaAtaque = forcaAtaque;}
    public void setForcaDefesa(Integer forcaDefesa) {this.forcaDefesa = forcaDefesa;}
    public int getTurnosDormindo() {return turnosDormindo;}
    public void setTurnosDormindo(int turnosDormindo) {this.turnosDormindo = turnosDormindo;}
    public int getTurnosParalisado() {return turnosParalisado;}
    public void setTurnosParalisado(int turnosParalisado) {this.turnosParalisado = turnosParalisado;}
    public int getTurnosEnvenenado() {return turnosEnvenenado;}
    public void setTurnosEnvenenado(int turnosEnvenenado) {this.turnosEnvenenado = turnosEnvenenado;}
    public int getTurnosQueimando() {return turnosQueimando;}
    public void setTurnosQueimando(int turnosQueimando) {this.turnosQueimando = turnosQueimando;}
    public void setMegaEvoluido(boolean megaEvoluido) {this.megaEvoluido = megaEvoluido;}
    public int getTurnosMegaEvoluido() {return turnosMegaEvoluido;}
    public void setTurnosMegaEvoluido(int turnosMegaEvoluido) {this.turnosMegaEvoluido = turnosMegaEvoluido;}
    public int getTurnosDefesaReduzida() {return turnosDefesaReduzida;}
    public void setTurnosDefesaReduzida(int turnosDefesaReduzida) {this.turnosDefesaReduzida = turnosDefesaReduzida;}
    public String getEfeitoAtivo() {return efeitoAtivo;}
    public void setEfeitoAtivo(String efeitoAtivo) {this.efeitoAtivo = efeitoAtivo;}
    public int getTurnosEfeito() {return turnosEfeito;}
    public void setTurnosEfeito(int turnosEfeito) {this.turnosEfeito = turnosEfeito;}
    public Pokemon getPokemonQueAplicouLeechSeed() {return pokemonQueAplicouLeechSeed;}
    public void setPokemonQueAplicouLeechSeed(Pokemon pokemonQueAplicouLeechSeed) {this.pokemonQueAplicouLeechSeed = pokemonQueAplicouLeechSeed;}

    public void setParalisado(boolean paralisado) {
        this.paralisado = paralisado;
        if (paralisado) this.turnosParalisado = 2;
    }

    public void setEnvenenado(boolean envenenado) {
        this.envenenado = envenenado;
        if (envenenado) this.turnosEnvenenado = 3;
    }

    public void setDormindo(boolean dormindo) {
        this.dormindo = dormindo;
        if (dormindo) this.turnosDormindo = 2;
    }

    public void setQueimando(boolean queimando) {
        this.queimando = queimando;
        if (queimando) this.turnosQueimando = 2;
    }

    public void setDefesaReduzida(boolean reduzida) {
        this.defesaReduzida = reduzida;
        if (reduzida) this.turnosDefesaReduzida = 2;
    }


}