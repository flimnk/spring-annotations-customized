# 💡 Spring AOP: Annotations e Reflexão para Manipulação de Dados

Este projeto demonstra como utilizar **Aspect-Oriented Programming (AOP)** no Spring Boot para interceptar e manipular o fluxo de execução de métodos, utilizando **Annotations Customizadas** e **Reflection**.

O objetivo principal é centralizar lógica de **validação** e **log** fora da lógica de negócio principal.

---

## 🛠️ Tecnologias Utilizadas

* **Spring Boot:** Framework base para a aplicação.
* **Spring AOP:** Módulo do Spring para Aspect-Oriented Programming.
* **AspectJ:** Ferramenta de implementação para AOP, usada para definir os *Aspects* (LogAspect e CalcAspect).

---

## 🎯 Conceitos Chave

### 1. Annotations Customizadas

Criamos anotações que servem como "marcadores" para os métodos que queremos interceptar.

* `@Log`: Marca um método para ter sua execução registrada (log de parâmetros e resultado).
* `@Calc`: Marca um método que precisa de validação antes de ser executado (como verificar divisão por zero).

### 2. Spring AOP (Aspect-Oriented Programming)

A AOP permite que você "costure" (weave) um código em pontos específicos de execução (*Join Points*), como antes ou depois de um método.

* **Aspects (`@Aspect`):** Classes que contêm o código a ser executado.
    * `LogAspect`: Contém a lógica de log.
    * `CalcAspect`: Contém a lógica de validação.
* **Advice (`@Around`, `@Before`):** Define quando o código do Aspect deve ser executado.
    * `@Around`: Envolve a execução do método, permitindo manipular parâmetros e resultados (`LogAspect`).
    * `@Before`: Executa **antes** do método, ideal para validações (`CalcAspect`).
* **Pointcut (`@annotation(NomeDaAnnotation)`):** Define exatamente quais *Join Points* (métodos) serão interceptados.

### 3. Reflection para Manipulação de Dados

Dentro dos *Aspects*, a **Reflection** é usada para:

* Acessar e imprimir o nome e a assinatura do método (`pj.getSignature()`).
* Obter os argumentos passados para o método (`pj.getArgs()`) para fins de log ou validação.

---

## ⚙️ Estrutura do Código

### 1. Anotações (Marcadores)

Estas são as anotações customizadas.

#### `src/main/java/br/com/flimnk/spring_annotations/annotation/Log.java`

```java
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface Log {
}
