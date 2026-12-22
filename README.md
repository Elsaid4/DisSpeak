\# DisSpeak



Applicazione web di messaggistica in tempo reale, ispirata a Discord.

Progetto per il corso di Ingegneria del Software.



\*\*Autori:\*\* Leonardo Ringressi, Elsaid Rexha



\## Funzionalità



Presenti nel backend:

\- registrazione e login

\- creazione, ricerca e iscrizione ai server

\- canali testuali con messaggi in tempo reale



In sviluppo:

\- autenticazione con Spring Security

\- chat private

\- amministrazione dei server e ruoli

\- collegamento dell'interfaccia al backend



\## Tecnologie



\- Java 21, Spring Boot 3.5

\- Spring Data JPA, PostgreSQL

\- Thymeleaf, Bootstrap

\- WebSocket (STOMP)

\- Maven, Lombok



\## Avvio in locale



Requisiti: JDK 21 e PostgreSQL in ascolto sulla porta 5432.



1\. Creare un database vuoto (le tabelle vengono create all'avvio):



&#x20;  ```sql

&#x20;  CREATE DATABASE disspeakdb;

&#x20;  ```



2\. Impostare la password dell'utente `postgres` e avviare.



&#x20;  Windows (PowerShell):



&#x20;  ```powershell

&#x20;  $env:DB\_PASSWORD="la-tua-password"

&#x20;  .\\mvnw.cmd spring-boot:run

&#x20;  ```



&#x20;  Linux/macOS:



&#x20;  ```bash

&#x20;  export DB\_PASSWORD="la-tua-password"

&#x20;  ./mvnw spring-boot:run

&#x20;  ```



3\. Aprire <http://localhost:8080/dashboard>.



\## Test



Richiedono il database attivo e `DB\_PASSWORD` impostata.



```powershell

.\\mvnw.cmd test

```



\## Struttura del codice



In `src/main/java/com/RR/DisSpeak`:



\- `config`: configurazione WebSocket

\- `controller`: pagine ed endpoint REST

\- `dto`: dati ricevuti dal client

\- `model/entity`: entità JPA

\- `repository`: accesso al database

\- `service`: logica applicativa



Pagine, CSS e JavaScript sono in `src/main/resources`.

