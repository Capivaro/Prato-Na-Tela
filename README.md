# Sistema Prato Na Tela

## Sobre o Projeto
Sistema informatizado para gerenciamento completo de receitas culinárias, ingredientes e categorias de pratos. Permite o cadastro, edição, busca e organização de receitas com controle de ingredientes, preços e classificações, oferecendo uma solução prática para planejamento culinário e controle de custos.

## Tecnologias Utilizadas
- **Java** - Linguagem principal
- **MySQL** - Sistema de banco de dados
- **Swing** - Interface gráfica
- **JDBC** - Conexão com banco de dados
- **Maven** - Gerenciamento de dependências

## Funcionalidades
- Cadastro e gerenciamento de receitas completas
- Controle de ingredientes com preços e características
- Classificação por tipos de pratos e perfis de gosto
- Sistema de busca e filtros avançados
- Cálculo automático de preço total para múltiplas receitas
- Gestão de categorias e relacionamentos entre entidades
- Interface intuitiva para navegação e operações

## Como Executar
1. Configure o banco de dados MySQL com as credenciais apropriadas
2. Execute o comando `mvn clean compile` para compilar o projeto
3. Execute a aplicação com `mvn exec:java`
4. O sistema criará automaticamente a estrutura do banco de dados na primeira execução
5. Acesse as funcionalidades através da interface gráfica Swing

## Pré-requisitos
- Java JDK 17 ou superior
- MySQL Server 8.0 ou superior
- Maven 3.6 ou superior
- Conexão com banco de dados configurada

## Versionamento
O projeto utiliza Git para controle de versionamento e GitHub como repositório remoto.