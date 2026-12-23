# DisSpeak



Applicazione web di messaggistica in tempo reale, ispirata a Discord.

Progetto per il corso di Ingegneria del Software.



**Autori:** Leonardo Ringressi, Elsaid Rexha



## Funzionalità



Presenti nel backend:

- registrazione e login

- creazione, ricerca e iscrizione ai server

- canali testuali con messaggi in tempo reale



In sviluppo:

- autenticazione con Spring Security

- chat private

- amministrazione dei server e ruoli

- collegamento dell'interfaccia al backend



## Tecnologie



- Java 21, Spring Boot 3.5

- Spring Data JPA, PostgreSQL

- Thymeleaf, Bootstrap

- WebSocket (STOMP)

- Maven, Lombok



## Avvio in locale



Requisiti: JDK 21 e PostgreSQL in ascolto sulla porta 5432.



1. Creare un database vuoto (le tabelle vengono create all'avvio):



  ```sql

  CREATE DATABASE disspeakdb;

  ```



2. Impostare la password dell'utente `postgres` e avviare.



  Windows (PowerShell):



  ```powershell

  $env:DB_PASSWORD="la-tua-password"

  .\mvnw.cmd spring-boot:run

  ```



  Linux/macOS:



  ```bash

  export DB_PASSWORD="la-tua-password"

  ./mvnw spring-boot:run

  ```



3. Aprire <http://localhost:8080/dashboard>.



## Test



Richiedono il database attivo e `DB_PASSWORD` impostata.



```powershell

.\mvnw.cmd test

```



## Struttura del codice



In `src/main/java/com/RR/DisSpeak`:



- `config`: configurazione WebSocket

- `controller`: pagine ed endpoint REST

- `dto`: dati ricevuti dal client

- `model/entity`: entità JPA

- `repository`: accesso al database

- `service`: logica applicativa



Pagine, CSS e JavaScript sono in `src/main/resources`.

