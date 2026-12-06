# BlackBattleship — Testes de Caixa-Preta / Aceitação

> **Vídeo de demonstração (Parte 2):** https://youtu.be/XpIFvEURh9w
> 
> **Vídeo de demonstração (cena 4 — Multijogador e Interação, 129859):** https://youtu.be/BAqrAR-VHZYhttps://youtu.be/BAqrAR-VHZY

Projeto desenvolvido no âmbito da **Ficha Laboratorial nº 5** de **Engenharia de Software** (ISCTE-IUL — 2026/2027).

---

## Identificação do Grupo

| Nº de Aluno | Nome |
| :--- | :--- |
| **129822** | *Ricardo Paiva* |
| **129836** | *Tomás Costa* |
| **129859** | *Daniel Silva* |
| **129868** | *Francisco Silva* |

---

## Scrum Product Backlog

*Product Backlog* (Scrum *User Stories* numeradas) do jogo de batalha naval online [PaperGames.io — Battleship](https://papergames.io/en/battleship):

1. **US1 — Definir *nickname*:** Como utilizador, quero introduzir e guardar um *nickname* antes de iniciar uma partida, para ser identificado durante os jogos e classificações.
2. **US2 — Consultar regras e instruções:** Como novo jogador, quero consultar as instruções na página principal, para compreender as regras do PaperGames.io (grelha 10×10, 5 navios de tamanhos 5, 4, 3, 3 e 2, e armas especiais).
3. **US3 — Alterar idioma:** Como utilizador, quero alterar o idioma da interface, para navegar nos menus e jogar na língua da minha preferência.
4. **US4 — Controlar som:** Como jogador, quero ativar ou desativar os efeitos sonoros, para jogar com ou sem áudio conforme a minha preferência.
5. **US5 — Alternar tema visual (*Dark Mode*):** Como utilizador, quero alternar entre o modo claro e o modo escuro da interface, para melhorar o conforto visual durante o jogo.
6. **US6 — Jogar contra robot:** Como jogador, quero selecionar o modo *Play vs Robot*, para iniciar uma partida individual contra a inteligência artificial e praticar a qualquer momento.
7. **US7 — Criar link de convite para amigo:** Como jogador, quero selecionar *Play with a friend* e gerar um link partilhável, para convidar outro colega a jogar contra mim sem necessidade de registo obrigatório.
8. **US8 — Entrar por link de convite:** Como jogador convidado, quero abrir o link recebido de um colega, para entrar diretamente na mesma sala de jogo.
9. **US9 — Jogar online contra adversário aleatório:** Como jogador, quero selecionar *Play online*, para ser emparelhado automaticamente com um adversário aleatório.
10. **US10 — Visualizar posicionamento automático da frota:** Como jogador, quero ver a minha frota de 5 navios (5, 4, 3, 3 e 2 células) posicionada automaticamente na grelha 10×10 no início da partida, para começar a jogar imediatamente.
11. **US11 — Disparar míssil simples sobre o tabuleiro adversário:** Como jogador no meu turno, quero clicar numa célula ainda não explorada do tabuleiro inimigo, para tentar atingir um navio adversário e ver o feedback visual de água (*splash*) ou acerto (*fire*).
12. **US12 — Beneficiar de turno extra ao acertar:** Como jogador, quero receber automaticamente uma jogada adicional sempre que acerto num navio adversário, para poder continuar o ataque de acordo com as regras do jogo.
13. **US13 — Recolher presentes (*Gifts*) no tabuleiro:** Como jogador, quero disparar sobre os presentes que surgem no tabuleiro durante a partida, para desbloquear armas especiais no meu arsenal.
14. **US14 — Utilizar armas especiais (*Big Missile*, *Missile Rain*, *Nuclear Missile*):** Como jogador, quero selecionar e disparar uma arma especial desbloqueada, para atingir múltiplas células do tabuleiro adversário numa única jogada.
15. **US15 — Acompanhar navios afundados e condição de vitória:** Como jogador, quero ver claramente quando um navio é completamente afundado e quantos navios restam, para acompanhar o progresso até afundar toda a frota adversária.
16. **US16 — Enviar emojis ou mensagens de chat na partida:** Como jogador, quero enviar reações/emojis ou mensagens no chat durante o jogo, para interagir com o meu adversário.
17. **US17 — Abandonar partida ou jogar novamente:** Como jogador, quero poder desistir de uma partida em curso ou iniciar uma nova partida no ecrã final, para gerir facilmente as minhas sessões de jogo.
18. **US18 — Consultar classificações e ranking global (*Leaderboard* / *Ranka*):** Como jogador, quero consultar a tabela de classificações diária e global (pontos ELO), para comparar o meu desempenho com o de outros jogadores.
19. **US19 — Consultar torneios diários e campeonatos:** Como jogador competitivo, quero aceder à secção de torneios/campeonatos do PaperGames.io, para consultar eventos ativos, formatos e classificações.
20. **US20 — Criar ou participar num torneio privado:** Como organizador ou participante, quero criar um torneio privado (ex.: eliminação direta, dupla eliminação, *round robin* ou *leaderboard*) e partilhar o link de convite, para organizar campeonatos com colegas.


### Comparação entre Selenium e Selenide — LEI-129836

Na implementação dos testes relativos à partida contra robot e interação com o tabuleiro, verificaram-se as seguintes diferenças:

| Selenium WebDriver | Selenide |
|---|---|
| Gestão explícita do WebDriver | Gestão simplificada do navegador |
| Esperas através de WebDriverWait | Esperas automáticas através de shouldBe e shouldHave |
| Elementos WebElement | Elementos SelenideElement |
| Verificações maioritariamente através de JUnit | Verificações através de JUnit e condições Selenide |
| Maior quantidade de código para determinadas interações | Código mais conciso para as mesmas interações |

Ambas as implementações utilizam o padrão Page Object Model. Na implementação Selenide foi também aplicada a Page Factory através da anotação @FindBy e do método page().

A integração com Allure Report permite consultar os resultados dos testes e facilita a identificação de falhas durante a sua execução.
