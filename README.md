# MocPosApp

![Badge em Desenvolvimento](http://img.shields.io/static/v1?label=STATUS&message=%20DESENVOLVIDO&color=GREEN&style=for-the-badge)

<img src="[URL_da_Imagem](https://drive.google.com/file/d/1KOGpuFt0Fwl7UtJTtFyutUUVFHqwkFU6/view?usp=sharing)" alt="Pagamento dark">

<img src="[URL_da_Imagem](https://drive.google.com/file/d/1UpMCYBCD_WbSfzqDMUV1asUxm-ERjS4C/view?usp=sharing)" alt="Pagamento realizado darko">

<img src="[URL_da_Imagem](https://drive.google.com/file/d/1eX_KqHJMlPiThlwcPFL5V0WPGUVtGr82/view?usp=sharing)" alt="Pagamento blue">

<img src="[URL_da_Imagem](https://drive.google.com/file/d/1gS8VHXNgqCBV788_aJiU_ieEoORv2B_f/view?usp=sharing)" alt="Pagamento enable blue">

<img src="[URL_da_Imagem](https://drive.google.com/file/d/1qAWVR4YCng5OUgiPo0ZH7Xz-3DeQvna9/view?usp=sharing)" alt="Resultado transação blue">



Simulador de Terminal de Pagamentos (Mock POS)
Descrição
Este projeto é um aplicativo Android simples que simula o fluxo básico de uma transação em um terminal de pagamentos (SmartPOS). Ele demonstra o uso de tecnologias modernas do Android,
boas práticas de arquitetura e teste, além de abordar o conceito de "Whitelabeling" (personalização de marca).

Como Rodar o Projeto
Para construir e executar o projeto, você precisará do Android Studio instalado.

Clonar o Repositório:

git clone[ https://github.com/SEU_USUARIO/SEU_REPOSITORIO.git](https://github.com/wesleyfariasgoes/MocPos)
 
O Android Studio irá automaticamente sincronizar o projeto com os arquivos Gradle. Aguarde a conclusão. Se encontrar problemas, tente File > Sync Project with Gradle Files ou execute ./gradlew clean no terminal na raiz do projeto e depois sincronize novamente.

# Escolher um Flavor (Tema):
  Este projeto utiliza product flavors para demonstrar o conceito de Whitelabel. Você pode escolher entre um tema claro (pos_white) ou um tema escuro (pos_dark).

  No Android Studio, vá para Build > Select Build Variant... (ou encontre a aba "Build Variants" no canto inferior esquerdo da IDE).

 Selecione pos_whiteDebug para o tema claro ou pos_darkDebug para o tema escuro.

# Camadas 
- `Camada de Apresentação (presentation)`:
   Contém os Fragments (PaymentFragment, ResultPaymentFragment, AppInfoFragment) e os ViewModels (PaymentViewModel, ResultPaymentViewModel).
   Os Fragments são responsáveis por exibir a UI e coletar as interações do usuário.
   Os ViewModels gerenciam o estado da UI (PaymentUiState, ResultPaymentUiState, TransactionState) e expõem-no através de StateFlows,
   que são coletados pelos Fragments. Eles orquestram as operações de negócio chamando os Use Cases.
   A navegação entre Fragments é gerenciada pelo Jetpack Navigation Component.

- `Camada de Domínio (domain)`:
   É o coração da aplicação, contendo as regras de negócio puras.
   Define Use Cases (PerformPaymentUseCase) que encapsulam lógicas de negócio específicas.
   Define entidades de domínio (TransactionResult, PaymentMethod) que são agnósticas a qualquer framework Android.
   Define interfaces de repositório (PaymentRepository), que são contratos para a camada de dados.

- `Camada de Dados (data)`:
   Responsável pela implementação das interfaces de repositório definidas na camada de Domínio.
   Interage com fontes de dados locais (via Room Database) ou remotas (neste projeto, uma simulação).
   Contém DAOs (TransactionDao) para operações de banco de dados e Entidades Room (TransactionEntity).
  A implementação (PaymentRepositoryImpl) contém a lógica simulada de processamento de pagamento e persistência no Room.

# Tecnologias e Ferramentas Principais:
 - `Kotlin`: Linguagem principal, com uso extensivo de Coroutines para assincronicidade.
 - `Dagger Hilt`: Framework de injeção de dependência para Android, simplificando a gestão de instâncias e a testabilidade das camadas.
 - `Jetpack Navigation Component`: Gerenciamento da navegação entre Fragments.
 - `Room Persistence Library`: Banco de dados local SQLite para armazenar o histórico de transações.
 - `AndroidX Lifecycle & ViewModel`: Para gerenciar o ciclo de vida dos componentes e o estado da UI.
 - `Kotlinx Coroutines & Flow`: Para programação assíncrona e fluxo de dados reativo.
 - `Material Design Components`: Para a construção de uma UI moderna e responsiva.

# Whitelabeling (Temas e Cores):
  O projeto foi configurado para suportar diferentes (flavors) da aplicação, permitindo a personalização de marca:

  Product Flavors no Gradle: pos_blue (tema azul) e pos_dark (tema escuro).

  colors.xml por Flavor: Cada flavor possui seu próprio arquivo colors.xml para sobrescrever as cores primárias (colorPrimaryApp) e de texto (colorOnPrimary), adaptando a aparência do aplicativo ao tema desejado.

  Variáveis BuildConfig: O nome de exibição do aplicativo (APP_DISPLAY_NAME) é injetado via BuildConfigField no Gradle, permitindo que cada flavor tenha um nome distinto.

# Testes:
 O projeto inclui testes unitários para garantir a corretude da lógica de negócio e de apresentação:

 Testes Unitários (app/src/test/java/...):

 PerformPaymentUseCaseTest.kt: Testa a lógica do Use Case de pagamento, verificando se ele delega corretamente ao repositório e retorna os resultados esperados.

 PaymentViewModelTest.kt: Testa o ViewModel da tela de pagamento, garantindo que ele gerencia o estado da UI e as transições de estado corretamente com base nas entradas do usuário e nos resultados do Use Case.


 Ferramentas de Teste: JUnit, MockK (para mocking de dependências) e kotlinx-coroutines-test (para testar coroutines de forma determinística).

# Contribuição
Contribuições são bem-vindas! Se você tiver sugestões, melhorias ou encontrar bugs, por favor, abra uma issue ou envie um pull request.

 
