# EcoProject 🐇🌱

Simulação de um ecossistema virtual desenvolvida em Java, na qual coelhos interagem com o ambiente, procuram alimentos, exploram o território e se reproduzem. O projeto utiliza conceitos de programação orientada a objetos e um algoritmo evolutivo para simular a transmissão de características genéticas entre gerações.

## Tecnologias utilizadas

- **Java 24** — linguagem de programação.
- **Java Swing e AWT** — desenvolvimento da interface gráfica.
- **Maven** — gerenciamento e compilação do projeto.
- **IntelliJ IDEA** — ambiente de desenvolvimento.

## Funcionalidades implementadas

- Geração de um mundo dividido em tiles.
- Distribuição aleatória de maçãs pelo ambiente.
- Geração de uma população inicial de coelhos.
- Movimentação e exploração do ambiente.
- Busca e consumo de alimentos.
- Controle de energia e envelhecimento dos animais.
- Memória dos locais visitados e dos alimentos encontrados.
- Reprodução entre indivíduos próximos.
- Visualização das informações dos coelhos e dos tiles.
- Encerramento automático quando todos os animais morrem.
- Exibição do coelho mais longevo ao final da simulação.

## Algoritmo evolutivo

Cada coelho possui quatro características genéticas, representadas por valores entre 0 e 1:

| Gene | Influência no comportamento |
|---|---|
| Prioridade alimentar | Influencia a busca por alimentos conhecidos. |
| Tendência à exploração | Influencia a exploração de regiões desconhecidas. |
| Economia de energia | Reduz a tendência de exploração. |
| Tendência à reprodução | Influencia a probabilidade de tentar reproduzir. |

Quando dois coelhos compatíveis se reproduzem, seus genes são combinados para gerar as características do descendente.

O processo funciona da seguinte maneira:

1. **Cruzamento:** para cada gene, um dos valores dos pais é escolhido aleatoriamente.
2. **Mutação:** cada gene possui 5% de chance de sofrer uma alteração aleatória de até 0,1.
3. **Limitação:** os valores dos genes são mantidos no intervalo entre 0 e 1.
4. **Herança:** o filhote recebe a nova combinação genética e poderá transmiti-la às próximas gerações.

Dessa forma, os comportamentos podem variar entre indivíduos e gerações, enquanto a sobrevivência depende das interações com o ambiente e da disponibilidade de alimentos.

## Como executar o projeto

### 1. Pré-requisitos

Antes de executar o projeto, é necessário ter instalado:

- JDK 24 ou superior compatível com a configuração do projeto.
- IntelliJ IDEA.
- Maven (pode ser utilizado o Maven integrado ao IntelliJ IDEA).

### 2. Clonar o repositório

Abra um terminal e execute:

```bash
git clone https://github.com/EduardoAssisAraujo/ECOPROJECT.git
```

Entre na pasta do projeto:

```bash
cd ECOPROJECT
```

### 3. Abrir no IntelliJ IDEA

1. Abra o IntelliJ IDEA.
2. Selecione **Open**.
3. Escolha a pasta do projeto clonado.
4. Aguarde o IntelliJ reconhecer o arquivo `pom.xml` e carregar a configuração Maven.
5. Configure o Project SDK para utilizar o Java 24.

### 4. Executar a simulação

Localize a classe:

```text
src/main/java/org/example/App.java
```

Abra o arquivo e execute o método `main`, utilizando o botão de execução do IntelliJ IDEA.

A janela da simulação será aberta automaticamente.

## Estrutura do projeto

```text
ECOPROJECT/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/example/
│   │   │       ├── App.java
│   │   │       ├── window/
│   │   │       └── world/
│   │   │           ├── animais/
│   │   │           ├── comportamentos/
│   │   │           └── fruitas/
│   │   └── resources/
│   │       └── imagens/
│   └── test/
├── pom.xml
└── README.md
```

## Objetivo do projeto

O EcoProject tem como objetivo demonstrar, por meio de uma simulação visual, conceitos de programação orientada a objetos, comportamento de agentes, reprodução e algoritmos evolutivos.

O projeto permite observar como diferentes características comportamentais podem influenciar a sobrevivência e a transmissão genética ao longo das gerações.
