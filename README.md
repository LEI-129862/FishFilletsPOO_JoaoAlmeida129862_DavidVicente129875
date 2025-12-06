#####################################################################
#                   PROJETO FISH FILLETS - POO                      #
#                ISCTE-IUL - Ano Letivo 2025/2026                   #
#####################################################################

AUTORES:
João Almeida  - 129862
David Vicente - 129875

---------------------------------------------------------------------
1. DESCRIÇÃO GERAL
---------------------------------------------------------------------
Este projeto consiste na implementação do jogo "Fish Fillets NG" em Java,
utilizando a biblioteca gráfica fornecida (ImageGUI). O objetivo é
controlar dois peixes (um pequeno e um grande) através de labirintos,
movendo objetos e evitando perigos, até que ambos saiam do nível em
segurança.

---------------------------------------------------------------------
2. COMO JOGAR
---------------------------------------------------------------------
[Teclas]:
- SETAS DIRECCIONAIS: Movem o peixe selecionado.
- ESPAÇO: Alterna o controlo entre o Peixe Pequeno e o Peixe Grande.
- R: Reinicia o nível atual (Reset).

[Regras]:
- O Peixe Grande consegue empurrar objetos pesados e leves.
- O Peixe Pequeno apenas consegue empurrar objetos leves.
- Objetos sem suporte caem (Gravidade).
- Se um objeto cair em cima de um peixe, este morre.
- O nível termina quando ambos os peixes saem dos limites do mapa.

---------------------------------------------------------------------
3. DECISÕES DE IMPLEMENTAÇÃO E DESIGN
---------------------------------------------------------------------

A. COMPORTAMENTO DA ARMADILHA (TRAP)
Conforme permitido pelo enunciado, foi tomada a seguinte decisão de design
relativamente à interação entre a Armadilha e o Peixe Pequeno:
 -> O Peixe Pequeno consegue ATRAVESSAR a armadilha. A armadilha não o
    bloqueia nem o mata quando ele se move para a célula dela.
 -> No entanto, a armadilha obedece às leis da gravidade. Se a armadilha
    estiver a cair e aterrar sobre o Peixe Pequeno, este MORRE esmagado.

B. SISTEMA DE PONTUAÇÃO (HIGHSCORES)
A tabela de recordes foi desenhada para ser competitiva e justa:
1. Critério Principal: TEMPO (quem acaba mais rápido fica à frente).
2. Critério de Desempate: PASSOS (se o tempo for igual, ganha quem deu menos passos).
3. Terceiro Critério: NOME (Ordem alfabética).

C. PERSISTÊNCIA DE DADOS
Os recordes são guardados num ficheiro de texto ("scores.txt") no formato:
"Nome,Tempo,Passos". O jogo carrega estes dados no início e atualiza-os
ao vencer um nível.

---------------------------------------------------------------------
4. ESTRUTURA DE CLASSES
---------------------------------------------------------------------
Foi utilizada uma hierarquia baseada em herança e polimorfismo:

- GameObject (Abstrata): Classe pai de todos os elementos.
  |-- FixedObject (Abstrata): Objetos estáticos (ex: Wall, Water).
  |-- MovableObject (Abstrata): Objetos com física/interação.
      |-- GameCharacter (Abstrata): Controla o movimento dos peixes.
          |-- BigFish (Singleton)
          |-- SmallFish (Singleton)
      |-- Objetos Concretos: Anchor, Bomb, Crab, IceCube, Stone, etc.

Padrões de Desenho utilizados:
- Singleton: Nos peixes (apenas uma instância de cada) e na ImageGUI.
- Observer: O GameEngine observa a ImageGUI para processar inputs.
- Factory Method (Simplificado): Na leitura do ficheiro (Room.java),
  onde os caracteres são convertidos em instâncias de objetos.

---------------------------------------------------------------------
5. EXTRAS E ORIGINALIDADE
---------------------------------------------------------------------
Para além dos requisitos mínimos, foram implementadas as seguintes
funcionalidades extra:

1. NOVO OBJETO: CUBO DE GELO (IceCube)
   - Representado pela letra 'I' nos ficheiros de nível.
   - Mecânica única: É escorregadio. Quando empurrado, desliza duas
     células em vez de uma (se houver espaço livre), criando novos
     puzzles de posicionamento.

2. EFEITOS VISUAIS
   - Quando um peixe morre, o sprite muda para uma imagem de sangue
     ("blood"), dando feedback visual imediato ao jogador antes do reset.
   - Timer em tempo real visível na barra de estado.

O projeto encontra-se funcional, sem erros de compilação conhecidos.
Todos os ficheiros de imagem necessários devem estar na pasta 'images' e
os níveis na pasta 'rooms'.
