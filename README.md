#  Projeto Pokémon - Trabalho POKE V1.3

Este é um jogo de simulação de batalhas Pokémon baseado em turnos, desenvolvido em Java como projeto acadêmico. O foco principal do projeto foi aplicar os pilares da Programação Orientada a Objetos (POO) e criar uma dinâmica interativa de combate entre treinadores.

---

## Desenvolvedores

*   **[Gabriel Rocha](https://github.com/gabriabriel)**
*   **[Luiz Felipe](https://github.com/Luisfpcoelho)**

##  Funcionalidades

*   **Batalhas em Turnos:** Mecânica clássica de ataque e contra-ataque entre os Pokémons do jogador e do oponente.
*   **Seleção de Pokémons:** Escolha entre espécies icônicas com atributos e tipos diferentes.
*   **Sistema de Itens:** Uso de itens consumíveis durante o combate para recuperar vida ou conceder vantagens.
*   **Efeitos Sonoros:** Integração de áudio (ex: som ao desmaiar/perder um Pokémon).
*   **Sistema de Ranking:** Persistência em arquivo de texto para registrar e exibir os melhores desempenhos.

---

##  Estrutura do Projeto

O código está organizado dentro do pacote `src` com as seguintes classes e responsabilidades:

*   **`Main.java`**: O ponto de entrada (entrypoint) que inicializa a aplicação.
*   **`Jogo.java` / `JogoInterface.java`**: Controlam o fluxo principal da partida, regras de turnos e a comunicação visual com o usuário.
*   **`Jogador.java`**: Representa o treinador, guardando suas informações, Pokémons escolhidos e itens disponíveis.
*   **`Pokemon.java`**: Classe base (Superclasse) que define os atributos e métodos genéricos de qualquer criatura (vida, ataque, defesa, etc.).
    *   **`Pikachu.java`**, **`Charizard.java`**, **`Blastoise.java`**, **`Venusaur.java`**: Subclasses que herdam de `Pokemon`, adicionando golpes ou modificadores específicos de cada espécie.
*   **`Item.java`**: Representa os consumíveis utilizados nas batalhas.
*   **`ResultadoAtaque.java`**: Classe utilitária encarregada de calcular e estruturar os danos gerados a cada turno.
*   **`SoundPlayer.java`**: Gerenciador do sistema de áudio nativo que reproduz arquivos como o `desmaio.wav`.
*   **`Ranking.java`**: Responsável por ler e salvar o histórico de pontuações diretamente no arquivo `ranking.txt`.

---

##  Recursos e Arquivos Extras

*   `desmaio.wav`: Efeito sonoro acionado quando a vida de um Pokémon chega a zero.
*   `ranking.txt`: Arquivo de texto local utilizado para guardar as pontuações e nomes dos jogadores de forma persistente.

---

##  Como Executar o Projeto

### Pré-requisitos
*   Java JDK 11 ou superior instalado.
*   Uma IDE de sua preferência (IntelliJ IDEA, Eclipse, VS Code).

### Passo a Passo
1. Faça o clone deste repositório ou baixe os arquivos de código.
2. Abra a pasta do projeto na sua IDE.
3. Certifique-se de que o arquivo `desmaio.wav` e `ranking.txt` estão localizados no diretório correto esperado pela aplicação (raiz do projeto).
4. Execute o arquivo `Main.java` para iniciar o jogo.
