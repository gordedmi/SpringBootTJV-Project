# Prodejna Chladicích Zařízení

V našem e-shopu s chladicimi zařízeními využíváme moderní technologie. Náš projekt je postaven na tříúrovňové architektuře s využitím frameworku Spring. Pro komunikaci s databází používáme object-relational mapping (ORM).

## Technologické vlastnosti:

- **Klient-server architektura** s trěmi doménovými typy.
- **Kompletní sada CRUD operací** pro správu sortimentu chladicich zařízení.
- **Systém RESTful webových služeb** pro provoz e-shopu.
- **Použití Data Transfer Objects (DTOs)** pro API.
- **Využití Gitu** pro kontrolu verzí.

Náš e-shop nabízí široký výběr chladicich zařízení a snaží se zajistit pohodlný nákup pro každého zákazníka.
## Koncepční Model Databáze
![model](./picture/model.jpg)

## Obchodní operace klienta:

### Business Operace v Klientovi: Přidání nového zákazníka.
   - Tato operace umožní uživateli přidat nového zákazníka do archivu s existujícími informacemi (jméno, příjmení, adresa, email, telefoní čislo). Nejprve klient ověří, že zákazník se stejnými údaji již v serveru neexistuje. Pokud ne, klient pošle požadavek na přidání nového zákazníka.

## Serverová část: Komplexní dotaz 

### Popis:
Tento komplexní dotaz je navržen tak, aby získal podrobné informace o konkrétním produktu, jeho recenzích a souvisejících objednávkách. Tento dotaz spojuje více tabulek a entit, aby poskytl ucelený pohled na produkt a související aktivity.

### Dotaz na informace o produktu:
   Jaký je název, popis, cena a obrázek specifického produktu, jaké recenze byly na tento produkt napsány včetně hodnocení a textu recenze, a jaké objednávky obsahují tento produkt, seřazené podle data objednávky?

