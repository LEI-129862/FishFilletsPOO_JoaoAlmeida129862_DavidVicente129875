#####################################################################
#               PROJETO POO - FISH FILLETS NG (2025/2026)           #
#####################################################################

AUTORES:
Nome: [INSERIR O TEU NOME AQUI]      | Nº Aluno: [INSERIR NÚMERO]
Nome: [INSERIR NOME DO COLEGA]       | Nº Aluno: [INSERIR NÚMERO]

---------------------------------------------------------------------
1. DESCRIÇÃO DO PROJETO
---------------------------------------------------------------------
Este projeto consiste na implementação de um motor de jogo inspirado no 
clássico "Fish Fillets NG", desenvolvido em Java no âmbito da unidade 
curricular de Programação Orientada aos Objetos.

O objetivo é controlar dois peixes (Pequeno e Grande) para resolver 
puzzles em ambientes aquáticos, interagindo com objetos móveis e fixos, 
respeitando leis da física (gravidade) e regras de empilhamento, até 
ambos saírem do nível.

---------------------------------------------------------------------
2. COMO JOGAR
---------------------------------------------------------------------
TECLAS:
[Setas]: Mover o peixe selecionado.
[Espaço]: Alternar entre o Peixe Pequeno e o Peixe Grande.
[R]: Reiniciar o nível atual (Reset).

REGRAS PRINCIPAIS:
- Peixe Pequeno: Passa por buracos pequenos e armadilhas. Empurra apenas 
  objetos leves (1 de cada vez). Morre se for esmagado por objetos pesados 
  ou por mais de 1 leve.
- Peixe Grande: Empurra objetos pesados e filas de objetos. Morre se tocar 
  na Armadilha ou se for esmagado por mais de 1 objeto pesado.
- Vitória: Ocorre quando ambos os peixes saem dos limites do ecrã.

---------------------------------------------------------------------
3. OPÇÕES DE IMPLEMENTAÇÃO E DESIGN (ARQUITETURA)
---------------------------------------------------------------------

A. HIERARQUIA DE CLASSES (Herança e Polimorfismo)
   Todos os elementos do jogo estendem a classe abstrata 'GameObject'.
   A hierarquia foi dividida em dois ramos principais:
   1. MovableObject: Objetos afetados pela gravidade e que podem ser empurrados 
      (ex: Stone, Box, Bomb, Cup).
   2. FixedObject: Objetos estáticos que servem de estrutura (ex: Wall, Target).
   3. GameCharacter: Representa os peixes, herdando movimento e lógica de vida.

B. PADRÕES DE DESENHO (Design Patterns)
   - Singleton: Utilizado na classe 'GameEngine' (para garantir uma única 
     instância do motor de jogo) e nas classes dos peixes ('BigFish' e 
     'SmallFish'), facilitando o acesso global ao estado dos protagonistas.
   - Observer: Implementado através da interface 'Observer' e classe 'Observed' 
     para a comunicação entre o motor lógico (GameEngine) e a interface 
     gráfica (ImageGUI).

C. GESTÃO DE FÍSICA E COLISÕES
   - Gravidade: Implementada no método 'applyGravity()' do GameEngine. 
     Para evitar erros de concorrência (ConcurrentModificationException) ao 
     remover objetos durante a queda (ex: Bomba a explodir ou Tronco a partir), 
     foi utilizada uma cópia da lista de objetos durante a iteração.
   - Interação: O método 'interact()' em 'MovableObject' gere a lógica de 
     empurrar. Foi implementada recursividade para permitir que o Peixe Grande 
     empurre filas de objetos.

D. PERSISTÊNCIA DE DADOS (Highscores)
   - O sistema guarda os 10 melhores tempos num ficheiro de texto ('scores.txt').
   - Utiliza as classes 'Scanner' para leitura e 'PrintWriter' para escrita.
   - A classe 'Score' implementa 'Comparable' para ordenar automaticamente 
     os resultados do menor tempo (melhor) para o maior.

---------------------------------------------------------------------
4. FUNCIONALIDADES EXTRA / DESTAQUES
---------------------------------------------------------------------
✅ Sistema de Explosão: A Bomba destrói objetos num raio de 1 célula e mata 
   peixes se estiverem adjacentes.
✅ Tronco Quebrável: O objeto 'Log' parte-se e desaparece se uma pedra cair 
   em cima dele.
✅ Física do Copo: O objeto 'Cup' tem permissão especial para entrar e cair 
   dentro de 'WallWithHole'.
✅ Interface Informativa: Barra de topo com contador de passos separado para 
   cada peixe.
✅ Pop-ups de Jogo: Mensagens visuais ao terminar o jogo e para inserção 
   do nome do jogador.

---------------------------------------------------------------------
5. COMO EXECUTAR
---------------------------------------------------------------------
1. Importar o projeto para o Eclipse ou IntelliJ.
2. Garantir que a pasta "images" e a pasta "rooms" estão na raiz do projeto.
3. Executar a classe 'pt.iscte.poo.game.Main'.
