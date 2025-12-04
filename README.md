# XPTO Controle Financeiro

API REST para controle de receitas e despesas de clientes. Sistema de gestão de contas e movimentações financeiras com relatórios de saldo e receita.

## 🛠️ Boas Práticas de Desenvolvimento

### Organização de Código
- **Estrutura em Camadas**: Separação clara entre controladores, serviços, repositórios e entidades
- **Pacotes por Funcionalidade**: Organização do código por domínio (clientes, contas, movimentações)
- **Nomes Significativos**: Uso de nomes descritivos para classes, métodos e variáveis
- **Documentação de Código**: Uso de JavaDoc para documentação de classes e métodos importantes

### Qualidade de Código
- **Validação de Dados**: Validação de entradas usando Bean Validation
- **Tratamento de Exceções**: Uso de `@ControllerAdvice` para tratamento centralizado de exceções
- **Imutabilidade**: Uso de registros (records) para DTOs quando aplicável
- **Respostas Padronizadas**: Estrutura consistente para respostas da API

### Documentação
- **Swagger/OpenAPI**: Documentação interativa da API
- **README Atualizado**: Documentação clara sobre como executar e usar o sistema
- **Comentários Objetivos**: Comentários apenas quando necessário para explicar decisões complexas


## 🏗️ Padrões de Projeto

### Arquitetura
- **MVC (Model-View-Controller)**: Separação clara entre modelo, visualização e controle
- **Repository Pattern**: Abstração da camada de acesso a dados
- **DTO Pattern**: Transferência de dados entre camadas
- **Dependency Injection**: Injeção de dependências gerenciada pelo Spring

### Comportamentais
- **Service Layer**: Separação da lógica de negócios em serviços
- **Strategy**: Para diferentes estratégias de cálculo e validação
- **Template Method**: Para definir o esqueleto de algoritmos nas operações de banco de dados

### Estruturais
- **Adapter**: Para integração com diferentes fontes de dados
- **Facade**: Para simplificar interfaces complexas
- **Composite**: Para composição de objetos em hierarquias

### Criacionais
- **Factory Method**: Para criação de objetos complexos
- **Builder**: Para construção de objetos com muitos parâmetros opcionais
- **Singleton**: Gerenciado pelo container do Spring

## 🚀 Como Executar

### Pré-requisitos
- Java 21 ou superior
- Maven

### Executando a aplicação

1. Clone o repositório
2. Navegue até o diretório do projeto
3. Execute o comando:
   ```bash
   mvn spring-boot:run
   ```
4. Acesse a documentação da API em: http://localhost:8080/swagger-ui.html


