🔗 URL Shortener API

Pequeno desafio criado para praticar conceitos básicos do Spring Boot e da linguagem Java.
O aplicativo consiste em enviar uma requisição contendo o corpo:

{
  "url": "www.suaurllonga.com/"
}


para a rota POST /shorten, que retornará uma nova URL encurtada, por exemplo:

{
  "url": "www.seudominio/ShjsKqp"
}


Ao acessar essa URL encurtada via método GET (ou diretamente pelo navegador), você será redirecionado automaticamente para a URL original.

⚙️ Como executar

Certifique-se de ter o JDK 17 instalado.

Clone o repositório.

Execute o projeto (por exemplo, clicando em Run na classe main).

A aplicação iniciará por padrão em:
👉 http://localhost:8080

🧰 Tecnologias

Java 17

Spring Boot 3

Spring Web

Spring Data JPA

H2 ou qualquer outro banco que desejar, basta alterar no application.properties
