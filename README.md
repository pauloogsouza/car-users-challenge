# Car Users
API RESTful de criação de usuários e carros com login.

## Índice
* [Introdução](#introdução)
    * [Tecnologias](#tecnologias)
    * [IDE](#ide)
* [Estrutura](#estrutura)
    * [Core](#core)
    * [Gateway](#gateway)
    * [Service-Discovery](#service-discovery)
    * [Testes](#testes)
* [Guia de Instalação](#guia-de-instalação)
* [Executando a Aplicação](#executando-a-aplicação)
* [Acessando a Aplicação](#acessando-a-aplicação)
* [Estórias de Usuário](#estórias-de-usuário)
* [Solução](#solução)
  * [Estrutura](#estrutura)
  * [Segurança](#segurança)
  * [Documentação](#documentação)
  * [Decisões Técnicas](#decisões-técnicas)
* [Licença](#licença)

## Introdução
A aplicação visa registrar endpoints REST com operações CRUD em torno de usuários e carros de usuário.

O projeto contém três módulos, quais sejam: [Core], [Gateway] e [Service-Discovery].

### Tecnologias
* Spring Boot
* Banco H2
* Gradle
* Eureka
* Spring Cloud Gateway
* Swagger
* JUnit

A aplicação roda sob o framework **Spring Boot**, se conecta em banco **H2** em memória, utiliza a ferramenta de 
compilação **Gradle** para fazer o build da aplicação e gerenciamento das dependências, **Eureka** como service 
discovery para facilitar a comunicação entre micro-serviços e balanceamento de carga, **Spring Cloud Gateway** que atua 
como ponto de entrada para todas as requisições de modo a simplificar a gestão de tráfego, **Swagger** como documentação 
online e testes das APIs do projeto e o **JUnit**, biblioteca que auxilia no desenvolvimento de testes.

### IDE
É aconselhado utilizar o **[IntelliJ IDEA]** como ferramenta de desenvolvimento de software, haja vista o projeto ter
sido desenvolvido neste.

## Estrutura
A aplicação é dividida em três módulos, com responsabilidades distintas. São eles: **core**, **gateway** e 
**service-discovery**.
\
\
A responsabilidade de cada módulo vai ser especificada nos tópicos relacionados a eles.

### Core
O módulo [core] contém todas as API's relacionadas a regra de negócio da aplicação, que se envolve entre operações com 
usuários e carros. Neste que está contido as entidades e o banco de dados.

### Gateway
O módulo [gateway] é a porta de entrada de todas as requisições, sendo a única porta exposta publicamente, responsável
por distribuir as chamadas entre os micro-serviços e realizar o balanceamento de cargas.

### Service-Discovery
O módulo [service-discovery] permite que serviços se registrem e descubram uns aos outros dinamicamente, 
facilitando a comunicação e o balanceamento de carga.

### Testes
No módulo [core] está contido todos os testes da aplicação.
\
\
Ao iniciar os testes, é levantado um banco **H2** em memória e iniciado os scripts SQL referentes ao teste em questão
para popular o banco e, ao encerrar os testes, também é executado um script para limpar o banco, para garantir
que não influencie os testes seguintes.

## Guia de Instalação
Este tópico é destinado a explicar o passo a passo necessário para obter, compilar e rodar a aplicação utilizando
a IDE [IntelliJ IDEA]. O projeto utiliza **Java 21**.

1. É necessário clonar o projeto na sua máquina, vá para o local que deseja armazenar
   o projeto, e digite o seguinte comando:

```zsh
git clone https://gitlab.com/pogsz/car-users-challenge.git
```

2. Após ter o projeto clonado, basta abrir a partir do arquivo de [build] do projeto, seguindo o seguinte caminho
   no [IntelliJ IDEA]: **File > New > Project from Existing Sources**, e escolher o arquivo **build.gradle.kts**.
   As dependências vão começar a ser baixadas e o projeto vai ser buildado e indexado.


3. Finalizando, agora é necessário verificar se a versão do Java selecionada é a correta para o projeto, para isso
   é necessário verificar em dois lugares, primeiro em **File > Project Structure (Ctrl+Alt+Shift+S)**,
   e alterar a versão (SDK) e o nível da linguagem para o desejado, no caso do projeto é a 21. \
   O segundo lugar é **File > Settings(Ctrl+Alt+S) > Build, Execution, Deployment > Build Tools > Gradle**,  
   e alterar o _Gradle JVM_ para a versão do Java do projeto (21).

## Executando a Aplicação
Foi criada uma task _Gradle_ de modo a facilitar a execução da aplicação em modo de desenvolvimento, somente é
necessário ter certeza que o ambiente local está com o Java na versão 21. Basta executar o seguinte
comando no terminal:

```zsh
./gradlew startStack
```

Também é possível executar a task no menu do _Gradle_ disponível na [IntelliJ IDEA], basta seguir o caminho
**car-users > Tasks > build > startStack**.

Caso seja desejado executar a aplicação direto pela IDE, basta ir nos módulos **core**, **gateway** e
**service-discovery** e iniciar classe executável do Spring Boot em cada um, devendo o **service-discovery**
ser executado primeiro.

## Acessando a Aplicação
O swagger da aplicação pode ser acessado através da rota do gateway, através desse [link](http://localhost:8080/swagger-ui/index.html).
Neste, além da documentação das API's, também podem ser realizadas as chamadas dos endpoints disponíveis da aplicação.

## Estórias de Usuário
1. Eu, como usuário, quero que a estrutura inicial do projeto contenha no mínimo Java 8, servidor web embutido, 
   banco de dados em memória e framework Spring com JPA/Hibernate.


2. Eu, como usuário, quero que o projeto tenha integração CI/CD com pipelines do GitLab.


3. Eu, como usuário, quero que sejam criadas duas entidades, quais sejam "user" e "car", que devem representar, 
   respectivamente, os usuários e carros do sistema.


4. Eu, como usuário, quero que sejam criadas rotas não autenticadas, para realizar certas operações no sistema.


5. Eu, como usuário, quero que sejam criadas rotas autenticadas, para realizar certas operações no sistema.


6. Eu, como usuário, quero que exista uma rota para dar upload da fotografia do usuário e do carro.


7. Eu, como usuário, quero que os endpoints sejam documentos via Swagger.


8. Eu, como usuário, quero que sejam realizadas regra de negócios que definem como vai ser retornada a lista de usuários 
e seus respectivos carros.


9. Eu, como usuário, quero que a aplicação tenha segurança implementada, de modo que o usuário necessite se autenticar
   para acessar determinados serviços.

## Solução
Nesta seção se encontra todas as justificativas e defesas técnicas adotadas.

### Estrutura
**Java 21**: Foi utilizado o Java 21 devido ser a última LTS e conter suporte a recursos modernos utilizados
no projeto, como Records e Pattern Matching.

**Microsserviços**: O projeto é baseado fortemente em microsserviços, com gateway, service-discovery (Eureka) 
e o core da aplicação, onde está toda a regra de negócio e parte relativa à segurança/autenticação.

**Gateway**: Foi utilizado o Spring Cloud Gateway de modo que a aplicação contenha um ponto único de acesso
e o tráfego seja balanceado.

**Service-Discovery**: A aplicação conta com o Eureka como service-discovery, isso permite que os microsserviços se 
registrem automaticamente no Eureka Server e localizem uns aos outros sem necessidade de configuração manual de 
endereços.

**GitLab CI/CD**: A integração contínua e a entrega contínua (CI/CD) foram implementadas utilizando GitLab CI/CD, 
garantindo que os builds, testes e deploys sejam automatizados. Cada commit e merge request dispara pipelines de testes 
e builds, garantindo que o código seja validado antes de ser implantado.

**MapStruct**: Foi utilizado para evitar código boiler-plate, ficando a responsabilidade de mapeamento das entidades
para os DTOs e vice-versa por parte da biblioteca.

### Segurança
A segurança foi configurada utilizando Spring Security com JWT para autenticação. O sistema é stateless, de modo
que não é armazenado seção, sendo o token validado a cada request.
Toda regra de negócio relativo a segurança se encontra no módulo **core**.

### Documentação
A documentação da API foi implementada utilizando Springdoc OpenAPI para gerar a documentação Swagger automaticamente. 
A configuração de Swagger é feita de forma simples e, ao acessar o endpoint /swagger-ui/index.html, é possível 
visualizar e testar todos os endpoints da API.

### Decisões Técnicas
- **Arquitetura de Microsserviços**: A divisão do sistema em microsserviços permite uma maior flexibilidade, 
escalabilidade e manutenção, facilitando a introdução de novos serviços sem impactar o sistema como um todo.


- **Service Discovery e Gateway**: O uso do Eureka e Spring Cloud Gateway oferece uma solução robusta para a descoberta 
e roteamento dinâmico de serviços, além de centralizar a autenticação e autorizações.


- **Java 21**: A utilização de Java 21 garante acesso às novas funcionalidades da linguagem e ao suporte prolongado, 
contribuindo para a performance e estabilidade do sistema.


- **Swagger (Documentação Online)**: A integração do Springdoc OpenAPI com Swagger garante que a documentação da API 
seja sempre atualizada automaticamente, facilitando a visualização dos endpoints da aplicação e a realização de testes.


- **MapStruct**: A utilização do MapStruct como ferramenta de mapeamento entre entidades e DTOs melhora o desempenho, 
a manutenção e reduz erros na transformação de dados.


- **Spring 3**: Foi escolhido utilizar a versão mais atual disponível do Spring Boot (3.0), de modo que o projeto
seja contemplado com tudo que há de mais moderno no framework.

## Licença
Todos os arquivos neste repositório são disponibilizados sob a [Licença Apache Versão 2.0].  
\
O projeto utiliza bibliotecas terceiras publicadas mediante diversas licenças. Ao utilizá-lo, você
se compromete e aceita os termos deles e suas respectivas condições.

[IntelliJ IDEA]: https://www.jetbrains.com/idea/download
[build]: ./build.gradle.kts
[core]: ./core/src
[gateway]: ./gateway/src
[service-discovery]: ./service-discovery/src
[Licença Apache Versão 2.0]: https://www.apache.org/licenses/LICENSE-2.0