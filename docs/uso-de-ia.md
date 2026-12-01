# Declaração de uso de inteligência artificial (revisar e completar pela equipe)

**Ferramentas:** ChatGPT (OpenAI) e Claude (Anthropic).  
**Âmbito da colaboração:** discussão das exigências do professor, proposta de arquitetura, sugestão de estrutura Java/casos de uso, escrita inicial de código e testes, elaboração de documentação e revisão de problemas potenciais.

**Responsabilidade:** os integrantes (Anna Karolina, Awanna, Caio e Cynthia) devem executar e conferir cada recurso, decidir conscientemente o que mantém no projeto, compreender os algoritmos e corrigir sugestões inadequadas. O professor permite IA como apoio, mas exige explicação individual e comprovação técnica sem consulta à IA.

## Interações significativas para registrar (incompletas até revisão)

| # | Discussão/solicitação | Resultado sugerido | Validação da equipe |
|---|---|---|---|
| 1 | Interpretação do PDF das orientações do Grupo 12 | Quatro casos de uso, regras, papéis, padrões e etapas | **Pendente:** confrontar com documento Toda Chick Bolsas & Cia. |
| 2 | Definição de arquitetura e persistência sem serviços pagos | Java 21, arquitetura em camadas, CSV com snapshot atômico | **Pendente:** decisão formal da equipe e demonstração no Windows |
| 3 | Desenvolvimento, testes e extensão Strategy | Implementações para venda/devolução, desconto fixo e percentual, testes de invariantes | Testes executados pela equipe com Maven em 26/11/2026: 49 testes, 0 falhas. **Pendente:** registrar correções feitas na revisão |
| 4 | (Claude, 26/11) Conferir o projeto contra o PDF e completar o que faltava | Factory Method para as políticas (faltava padrão de criação), desconto progressivo como nova extensão do Strategy, interface Swing com login, `ConsoleView` separado do `App`, correção de links do README, execução das duas mutações | **A equipe pediu identidade visual própria** (azul/preto) em vez de copiar as cores do protótipo Toda Chick; `mvn clean test` executado pela equipe em 26/11 (49/49). **Pendente:** revisar cada classe nova |
| 5 | (Claude, 26/11) Recriar todas as funcionalidades do protótipo Toda Chick (dashboard, PDV, histórico, contas, cadastros, relatórios com gráficos) | Novos serviços (`ServicoCadastros`, `ServicoFinanceiro`, `ServicoRelatorios`), CSV v2 compatível com v1, dados de demonstração gerados por operações reais, 13 novos testes | **Decisões da equipe:** manter identidade visual própria; usar nomes da equipe como clientes fictícios; conta de atendente “Karol”. **Pendente:** revisar telas e regras novas (RN12–RN17) |
| 6 | (Claude, 30/11–01/12) Guia de estudo da apresentação, logo nova, tabela da equipe no README, roteiro da parcial com os quatro integrantes, diagrama de arquitetura atualizado | Classes `Marca`, `JanelaLogin`, `JanelaPrincipal`, `FundoGradiente`; capturas em `docs/telas`; documentos revisados | **A equipe escolheu a referência da logo** e pediu mais contraste; os arquivos foram conferidos e enviados pelos próprios integrantes (commits de Awanna, Caio, Cynthia e Anna Karolina) |

> A tabela é um **rascunho baseado nesta conversa e nas atividades propostas**, não comprovação de revisão já feita pelos integrantes. Preencher data, trecho real discutido, decisão humana tomada e evidências (commits/prints) antes da entrega.

