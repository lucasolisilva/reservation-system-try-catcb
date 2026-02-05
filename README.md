# Hotel Reservation System 🏨

Projeto em **Java** desenvolvido para o estudo de **Tratamento de Exceções Personalizadas** e boas práticas de programação.

O sistema simula uma reserva de hotel, validando regras de negócio específicas para datas de check-in e check-out. O foco principal é a criação de exceções de domínio (`DomainException`) para capturar erros antes que eles interrompam o fluxo do programa de forma inesperada.

## 🛠️ Tecnologias e Conceitos


- **Custom Exceptions**: Criação de exceções personalizadas para regras de negócio específicas.
- **Try-Catch**: Estrutura de controle para capturar e tratar diferentes tipos de erros.
- **Java Time API**: Uso de `LocalDate` e `ChronoUnit` para cálculos precisos entre datas.
- **Encapsulamento**: Proteção dos dados da reserva com métodos de atualização validados.
- **Domain-Driven Design (Simples)**: Separação da lógica de exceções em um pacote de domínio.

## 🧠 Como Funciona

O usuário inicia uma reserva informando o número do quarto e as datas desejadas. O sistema valida se o check-out é posterior ao check-in e se as datas são futuras. Caso o usuário tente inserir datas inválidas ou formatos incorretos, o programa captura a exceção personalizada e exibe uma mensagem de erro amigável em vez de travar. O sistema permite atualizações sucessivas da reserva, garantindo que as novas datas sempre respeitem as regras de consistência do hotel.