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

### Business Operace v Klientovi: Nákup v e-shopu 
   - Klient navštíví hlavní stránku a přihlásí se.
   - Klient prochází katalog a vybírá produkt.
   - Klikne na tlačítko "Přidat do košíku" u vybraného produktu.
   - Klient otevře košík a potvrdí objednávku.
   - Po nákupu klient může zanechat recenzi k produktu.
## Serverová část: Komplexní dotaz 

### Popis:
Tento komplexní dotaz je navržen tak, aby získal podrobné informace o konkrétním produktu, jeho recenzích a souvisejících objednávkách. Tento dotaz spojuje více tabulek a entit, aby poskytl ucelený pohled na produkt a související aktivity.

### Dotaz na informace o produktu:
   Jaký je název, popis, cena a obrázek specifického produktu, jaké recenze byly na tento produkt napsány včetně hodnocení a textu recenze, a jaké objednávky obsahují tento produkt, seřazené podle data objednávky?

