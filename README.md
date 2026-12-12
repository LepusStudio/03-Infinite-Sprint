# 🎮 InfiniteSprint

**InfiniteSprint** é um jogo desenvolvido em Java utilizando o framework **libGDX**, como projeto de desenvolvimento de jogos da equipe **Lepus Studio**.

O projeto combina elementos de jogos de corrida infinita (*Endless Runner*) com desafios educacionais e mecânicas interativas, proporcionando uma experiência dinâmica ao jogador e estimulando o raciocínio lógico durante as partidas.

## 📖 Sobre o jogo

InfiniteSprint é um jogo ambientado em um cenário escolar, no qual o jogador precisa avançar pelo ambiente, superar obstáculos, responder perguntas e tomar decisões durante o percurso.

Entre suas principais características estão:

- Seleção entre diferentes personagens jogáveis.
- Exploração de corredores e outros cenários.
- Sistema de corrida infinita.
- Obstáculos distribuídos ao longo do percurso.
- Desafios relacionados à matemática, física e informática.
- Perguntas com limite de tempo para resposta.
- Aumento progressivo da velocidade e da dificuldade.
- Sistema de pontuação.
- Trilha sonora e recursos gráficos em pixel art.
- Interfaces de personalização, configurações e pausa.

O projeto poderá receber atualizações, correções e novas funcionalidades ao longo de seu desenvolvimento.

## 🛠️ Tecnologias utilizadas

| Tecnologia | Função |
|---|---|
| Java | Linguagem principal de programação. |
| libGDX | Framework utilizado no desenvolvimento do jogo. |
| LWJGL 3 | Backend responsável pela execução em computadores. |
| Gradle | Gerenciamento de dependências, compilação e distribuição. |
| GDX-Liftoff | Ferramenta utilizada para gerar a estrutura inicial do projeto. |
| Eclipse IDE | Ambiente de desenvolvimento utilizado pela equipe. |
| Git | Sistema de controle de versão. |
| GitHub | Hospedagem do código-fonte e desenvolvimento colaborativo. |

### Versões utilizadas

| Tecnologia | Versão |
|---|---|
| GDX-Liftoff | 1.14.2.3 |
| libGDX | 1.14.2 |
| LWJGL | 3.4.3 |
| Java recomendado | JDK 21 |
| Java mínimo para o Gradle | JDK 17 |
| Compatibilidade do código Java | Java 8 |
| Versão do projeto | 1.0.0 |

As versões efetivamente utilizadas pelas dependências são determinadas pelos arquivos de configuração do Gradle, especialmente:

- `build.gradle`
- `gradle.properties`
- `settings.gradle`
- `gradle/wrapper/gradle-wrapper.properties`

## 📁 Estrutura do projeto

O InfiniteSprint utiliza uma estrutura modular baseada em Gradle, permitindo separar a lógica principal do jogo dos recursos e das implementações específicas de cada plataforma.

```text
03-Infinite-Sprint/
│
├── Desenvolvimento/
│   └── Documentação e materiais de desenvolvimento
│
├── assets/
│   └── Recursos gráficos, fontes e arquivos de áudio
│
├── core/
│   ├── src/
│   │   └── main/
│   │       └── java/
│   │           └── br/edu/ifce/infinitesprint/
│   │               └── Main.java
│   └── build.gradle
│
├── lwjgl3/
│   ├── icons/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       └── resources/
│   └── build.gradle
│
├── gradle/
│   └── wrapper/
│
├── build.gradle
├── settings.gradle
├── gradle.properties
├── gradlew
├── gradlew.bat
├── .gitignore
└── README.md
```

### Descrição dos diretórios

| Diretório | Descrição |
|---|---|
| `Desenvolvimento/` | Reúne documentos, roteiros, registros de reuniões, conceitos visuais e materiais utilizados durante o desenvolvimento. |
| `assets/` | Armazena imagens, texturas, fontes, músicas e outros recursos utilizados pelo jogo. |
| `core/` | Contém a lógica principal, personagens, telas, cenários, perguntas e mecânicas do jogo. |
| `lwjgl3/` | Contém as classes e configurações responsáveis pela execução desktop. |
| `gradle/` | Contém os arquivos necessários para o funcionamento do Gradle Wrapper. |

Os diretórios do projeto possuem arquivos `README.md` próprios, destinados a explicar sua finalidade e organização.

## 💻 Requisitos para execução

### Requisitos de software

Antes de executar ou modificar o projeto, recomenda-se possuir:

- Java Development Kit (JDK) 21.
- Git, caso o projeto seja obtido por clonagem.
- Sistema operacional compatível com o backend LWJGL 3.
- Drivers gráficos atualizados e suporte ao OpenGL.
- Conexão com a internet durante a primeira compilação.
- Eclipse IDE ou outro ambiente de desenvolvimento compatível com Java e Gradle, caso seja necessário editar o código-fonte.

O Eclipse IDE não é obrigatório para executar o jogo, pois o projeto também pode ser compilado e iniciado diretamente pelo terminal.

### Requisitos de hardware

Recomendações gerais para execução:

| Componente | Recomendação |
|---|---|
| Processador | Dual-core ou superior. |
| Memória RAM | 4 GB ou superior. |
| Armazenamento | Pelo menos 2 GB livres para o projeto e suas dependências. |
| Placa gráfica | Integrada ou dedicada, com suporte ao OpenGL. |
| Periféricos | Teclado e mouse. |
| Áudio | Dispositivo de reprodução sonora, opcional. |

> Os requisitos de hardware apresentados são estimativas para execução e desenvolvimento. Não representam requisitos mínimos oficialmente determinados por testes de desempenho.

## 🌐 Compatibilidade com sistemas operacionais

| Sistema operacional | Situação |
|---|---|
| Windows | Backend desktop disponível. |
| Linux | Backend desktop disponível. |
| macOS | Backend desktop disponível. |
| iOS | Módulo específico ainda não implementado. |
| Android | Módulo específico ainda não implementado. |
| Navegadores web | Módulo específico ainda não implementado. |

A versão atual do InfiniteSprint possui os módulos `core` e `lwjgl3`, destinados principalmente à execução em computadores.

Embora o libGDX ofereça suporte a outras plataformas, elas exigem configurações e módulos adicionais.

## ☕ 1. Instalação do Java

O Java é necessário para compilar e executar o projeto.

Recomenda-se utilizar o **JDK 21**, disponível gratuitamente através do Eclipse Temurin:

https://adoptium.net/

Durante a instalação, configure as variáveis de ambiente `JAVA_HOME` e `PATH`, caso elas não sejam configuradas automaticamente.

### Verificando a instalação

Abra o terminal do sistema operacional e execute:

```bash
java -version
```

Em seguida, verifique se o compilador está disponível:

```bash
javac -version
```

Ambos os comandos devem apresentar a versão do Java instalada.

### Instalação do Gradle

Não é necessário instalar o Gradle manualmente.

O projeto já possui o **Gradle Wrapper**, responsável por utilizar a versão configurada e baixar automaticamente as dependências necessárias.

## 📥 2. Obtendo o projeto

Existem duas formas de obter o código-fonte do InfiniteSprint.

### Opção A — Clonando o repositório

Com o Git instalado, abra o terminal e execute:

```bash
git clone https://github.com/LepusStudio/03-Infinite-Sprint.git
```

Entre na pasta do projeto:

```bash
cd 03-Infinite-Sprint
```

Essa opção é recomendada para desenvolvedores que desejam acompanhar atualizações ou contribuir com o projeto.

### Opção B — Download do arquivo ZIP

1. Acesse o repositório oficial do InfiniteSprint.
2. Clique no botão **Code**.
3. Selecione **Download ZIP**.
4. Extraia o arquivo em uma pasta de sua preferência.
5. Abra o terminal dentro da pasta extraída.

Repositório oficial:

https://github.com/LepusStudio/03-Infinite-Sprint

## 🪟 3. Executando no Windows

Certifique-se de que o JDK está instalado corretamente.

Abra o Prompt de Comando (CMD) na pasta raiz do projeto, onde está localizado o arquivo `gradlew.bat`.

Execute:

```bat
gradlew.bat :lwjgl3:run
```

Caso esteja utilizando o PowerShell, execute:

```powershell
.\gradlew.bat :lwjgl3:run
```

O Gradle realizará automaticamente as seguintes etapas:

1. Verificação das configurações do projeto.
2. Download das dependências necessárias.
3. Compilação do código-fonte.
4. Inicialização do jogo.

A primeira execução poderá demorar alguns minutos devido ao download das bibliotecas.

## 🐧 4. Executando no Linux

### Instalando o Java

Em distribuições baseadas no Debian ou Ubuntu que disponibilizem o OpenJDK 21 em seus repositórios, execute:

```bash
sudo apt update
sudo apt install openjdk-21-jdk git
```

Em outras distribuições, utilize o gerenciador de pacotes correspondente ou instale o JDK através do Eclipse Temurin.

### Executando o projeto

Abra o terminal na pasta raiz do InfiniteSprint.

Conceda permissão de execução ao Gradle Wrapper:

```bash
chmod +x gradlew
```

Em seguida, execute:

```bash
./gradlew :lwjgl3:run
```

O sistema deverá possuir um ambiente gráfico disponível e drivers compatíveis com OpenGL.

## 🍎 5. Executando no macOS

Instale o JDK 21 correspondente à arquitetura do computador:

- **Intel:** x64.
- **Apple Silicon:** ARM64/AArch64.

O JDK pode ser instalado através do Eclipse Temurin.

Também é possível realizar a instalação utilizando o Homebrew, caso ele já esteja instalado:

```bash
brew install --cask temurin@21
```

Abra o Terminal na pasta raiz do projeto e execute:

```bash
chmod +x gradlew
./gradlew :lwjgl3:run
```

O arquivo de configuração do módulo `lwjgl3` já inclui o argumento necessário para a inicialização gráfica na thread principal do macOS:

```text
-XstartOnFirstThread
```

Caso o jogo seja executado diretamente pela IDE, sem utilizar o Gradle, poderá ser necessário configurar esse argumento manualmente.

## 📱 6. Compatibilidade com iOS

O framework libGDX oferece suporte ao desenvolvimento de jogos para iOS. Entretanto, a versão atual do InfiniteSprint ainda não possui um módulo específico para essa plataforma.

Portanto, o jogo não pode ser instalado ou executado nativamente em iPhones e iPads utilizando apenas a configuração atual do repositório.

### Requisitos para uma futura implementação

Para disponibilizar uma versão compatível com iOS, será necessário:

- Computador com macOS.
- Xcode e ferramentas de desenvolvimento da Apple.
- Backend compatível com iOS, como RoboVM.
- Criação e configuração de um módulo `ios`.
- Configuração das dependências específicas da plataforma.
- Adaptação dos controles de teclado para controles por toque.
- Verificação da compatibilidade das bibliotecas e APIs utilizadas.
- Configuração da assinatura do aplicativo para execução em dispositivos físicos.
- Testes em simuladores e dispositivos compatíveis.

Após a implementação dessas etapas, será possível preparar uma versão específica para dispositivos iOS.

Documentação oficial do libGDX:

https://libgdx.com/wiki/

## 🖥️ 7. Importando o projeto no Eclipse IDE

O Eclipse IDE é o ambiente de desenvolvimento utilizado pela equipe Lepus Studio.

### Preparando o ambiente

1. Instale o Eclipse IDE for Java Developers.
2. Instale o JDK 21.
3. Verifique se o Eclipse possui suporte ao Gradle através do plugin Buildship.

Caso o suporte ao Gradle não esteja disponível, ele poderá ser instalado através do **Eclipse Marketplace**.

### Configurando o Java

No Eclipse, acesse:

```text
Window → Preferences → Java → Installed JREs
```

Verifique se o JDK 21 está disponível e selecionado.

No macOS, as preferências podem estar localizadas no menu do próprio Eclipse.

Caso o JDK não esteja listado, utilize a opção **Add** para adicionar manualmente o diretório de instalação.

### Importando o projeto

1. Abra o Eclipse IDE.
2. Acesse **File → Import**.
3. Selecione **Gradle → Existing Gradle Project**.
4. Clique em **Next**.
5. Selecione a pasta raiz do InfiniteSprint.
6. Mantenha a utilização do Gradle Wrapper.
7. Finalize a importação clicando em **Finish**.
8. Aguarde o download e a configuração das dependências.

O Eclipse poderá apresentar o projeto principal e seus módulos separadamente no Package Explorer.

Essa organização é normal e não significa que os módulos sejam projetos independentes.

### Executando pelo Eclipse

A forma recomendada de execução é através das tarefas do Gradle.

Acesse:

```text
Window
└── Show View
    └── Other
        └── Gradle
            └── Gradle Tasks
```

Localize a tarefa:

```text
lwjgl3
└── application
    └── run
```

Execute a tarefa `run` para iniciar o jogo.

### Executando pela classe principal

Também é possível executar diretamente a classe:

```text
lwjgl3/src/main/java/br/edu/ifce/infinitesprint/lwjgl3/Lwjgl3Launcher.java
```

Clique com o botão direito sobre o arquivo e selecione:

```text
Run As → Java Application
```

Caso seja necessário, configure o diretório de trabalho da execução para a pasta `assets` do projeto.

No macOS, configure também o argumento de máquina virtual `-XstartOnFirstThread`.

A classe `Main.java`, localizada no módulo `core`, contém a lógica principal do jogo, mas não substitui o inicializador desktop.

## 📦 8. Compilação e distribuição

O InfiniteSprint pode ser compilado e distribuído como um arquivo JAR executável.

Isso permite executar o jogo sem precisar importar seu código-fonte em uma IDE.

### Gerando o arquivo JAR no Windows

```bat
gradlew.bat :lwjgl3:dist
```

### Gerando o arquivo JAR no Linux ou macOS

```bash
./gradlew :lwjgl3:dist
```

Após a compilação, o arquivo será disponibilizado no diretório:

```text
lwjgl3/build/libs/
```

### Executando o arquivo JAR

Abra o terminal na pasta em que o arquivo foi gerado e execute:

```bash
java -jar "nome-do-arquivo.jar"
```

Substitua `nome-do-arquivo.jar` pelo nome do arquivo gerado durante a compilação.

O computador utilizado para executar o JAR deverá possuir uma instalação compatível do Java.

### Gerando versões específicas por sistema operacional

O projeto também possui tarefas destinadas à geração de arquivos JAR específicos para cada plataforma.

| Tarefa Gradle | Plataforma |
|---|---|
| `:lwjgl3:jarWin` | Windows |
| `:lwjgl3:jarLinux` | Linux |
| `:lwjgl3:jarMac` | macOS |
| `:lwjgl3:dist` | Distribuição desktop multiplataforma |

Exemplo de geração da versão Windows:

```bat
gradlew.bat :lwjgl3:jarWin
```

Exemplo de geração da versão Linux:

```bash
./gradlew :lwjgl3:jarLinux
```

Exemplo de geração da versão macOS:

```bash
./gradlew :lwjgl3:jarMac
```

As versões específicas podem reduzir o tamanho do arquivo final ao excluir bibliotecas nativas destinadas a outros sistemas operacionais.

## ⚙️ 9. Gerenciamento de dependências

O projeto utiliza o Gradle para administrar automaticamente suas bibliotecas.

Durante a primeira compilação, poderão ser baixados:

- Bibliotecas do libGDX.
- Dependências do LWJGL 3.
- Bibliotecas nativas específicas de cada plataforma.
- Bibliotecas responsáveis pela renderização de fontes.
- Plugins e demais ferramentas de compilação.

Não é necessário adicionar manualmente os arquivos JAR dessas dependências ao Eclipse.

Caso seja realizada alguma alteração nos arquivos de configuração do Gradle, recomenda-se atualizar o projeto na IDE:

```text
Botão direito no projeto
└── Gradle
    └── Refresh Gradle Project
```

## 🔧 10. Solução de problemas

### Java não reconhecido pelo terminal

Caso o sistema informe que o comando `java` não foi encontrado, verifique:

- Se o JDK está instalado.
- Se a variável `JAVA_HOME` está configurada corretamente.
- Se o diretório `bin` do Java está presente na variável `PATH`.

Após alterar as variáveis de ambiente, reinicie o terminal.

### Erros de dependências no Eclipse

Caso os arquivos apresentem erros de importação relacionados ao libGDX ou ao LWJGL:

1. Verifique a conexão com a internet.
2. Confirme se o projeto foi importado como projeto Gradle.
3. Execute **Gradle → Refresh Gradle Project**.
4. Aguarde a atualização das dependências.

### Permissão negada no Linux ou macOS

Execute:

```bash
chmod +x gradlew
```

Depois, tente iniciar o projeto novamente.

### Erros ao carregar imagens, fontes ou músicas

Verifique se a pasta `assets` está presente na raiz do projeto.

Caso esteja executando diretamente pela IDE, confirme se o diretório de trabalho está configurado corretamente.

Recomenda-se utilizar a tarefa Gradle `:lwjgl3:run`, pois ela já possui essa configuração.

### Erros relacionados ao OpenGL

Verifique se os drivers gráficos estão atualizados e se o computador possui suporte às funcionalidades gráficas necessárias para o LWJGL 3.

### Erros durante a compilação

É possível limpar os arquivos gerados anteriormente e realizar uma nova compilação.

No Windows:

```bat
gradlew.bat clean
gradlew.bat :lwjgl3:build
```

No Linux ou macOS:

```bash
./gradlew clean
./gradlew :lwjgl3:build
```

O comando `clean` remove os arquivos de compilação gerados pelo Gradle, sem excluir o código-fonte do projeto.

## 🔄 11. Atualizando o projeto

Caso o repositório tenha sido clonado através do Git, é possível obter as atualizações disponibilizadas pela equipe.

Primeiramente, verifique a situação do projeto:

```bash
git status
```

Se houver alterações locais, revise-as e salve-as em um commit ou stash antes de prosseguir.

Em seguida, atualize o projeto:

```bash
git pull --no-rebase origin main
```

Caso ocorram conflitos, eles deverão ser resolvidos antes de continuar o desenvolvimento.

Após a atualização, recomenda-se atualizar o projeto Gradle no Eclipse e realizar uma nova execução.

## 🤝 12. Contribuindo com o projeto

O InfiniteSprint utiliza Git e GitHub para organizar o desenvolvimento colaborativo.

Para contribuir:

1. Clone o repositório.
2. Atualize sua versão local.
3. Crie uma branch destinada à funcionalidade ou correção.
4. Realize as alterações necessárias.
5. Compile e teste o projeto.
6. Registre as alterações através de commits.
7. Envie a branch ao GitHub.
8. Abra um Pull Request para revisão.

### Criando uma branch

```bash
git switch -c feature/nova-funcionalidade
```

### Registrando alterações

```bash
git add .
git commit -m "feat: adiciona nova funcionalidade"
```

### Enviando a branch

```bash
git push -u origin feature/nova-funcionalidade
```

### Padrão recomendado de commits

| Prefixo | Finalidade |
|---|---|
| `feat:` | Implementação de novas funcionalidades. |
| `fix:` | Correção de erros. |
| `docs:` | Alterações na documentação. |
| `style:` | Alterações de formatação do código. |
| `refactor:` | Reestruturação do código. |
| `perf:` | Melhorias de desempenho. |
| `test:` | Implementação ou alteração de testes. |
| `chore:` | Manutenção e configurações gerais. |

Recomenda-se evitar o envio de arquivos temporários, dependências locais e diretórios de compilação ao repositório.

## 🔗 Links úteis

- [Repositório oficial do InfiniteSprint](https://github.com/LepusStudio/03-Infinite-Sprint)
- [Lepus Studio](https://github.com/LepusStudio)
- [Documentação oficial do libGDX](https://libgdx.com/wiki/)
- [Repositório do libGDX](https://github.com/libgdx/libgdx)
- [LWJGL](https://www.lwjgl.org/)
- [GDX-Liftoff](https://github.com/libgdx/gdx-liftoff)
- [Gradle](https://gradle.org/)
- [Eclipse IDE](https://eclipseide.org/)
- [Eclipse Temurin — Java JDK](https://adoptium.net/)
- [Git](https://git-scm.com/)
- [Documentação do GitHub](https://docs.github.com/pt/)
- [Apple Developer](https://developer.apple.com/)

## 👥 Equipe de desenvolvimento

### Lepus Studio

O InfiniteSprint foi desenvolvido com o objetivo de aplicar conhecimentos relacionados a:

- Programação em Java.
- Programação orientada a objetos.
- Desenvolvimento de jogos digitais.
- Design de interfaces.
- Produção de recursos gráficos.
- Organização e documentação de projetos.
- Controle de versão.
- Desenvolvimento colaborativo.

O projeto reúne diferentes áreas de desenvolvimento, desde a elaboração do roteiro e da identidade visual até a implementação das mecânicas e funcionalidades do jogo.

---

**InfiniteSprint — Lepus Studio**

*Desenvolvimento de jogos, criatividade e aprendizado.*
