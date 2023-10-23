# Prodejna Chladicích Zařízení

V našem e-shopu s chladicimi zařízeními využíváme moderní technologie. Náš projekt je postaven na tříúrovňové architektuře s využitím frameworku Spring. Pro komunikaci s databází používáme object-relational mapping (ORM).

## Technologické vlastnosti:

- **Klient-server architektura** s těmi doménovými typy.
- **Kompletní sada CRUD operací** pro správu sortimentu chladicich zařízení.
- **Systém RESTful webových služeb** pro provoz e-shopu.
- **Použití Data Transfer Objects (DTOs)** pro API.
- **Využití Gitu** pro kontrolu verzí.

Náš e-shop nabízí široký výběr chladicich zařízení a snaží se zajistit pohodlný nákup pro každého zákazníka.
## Koncepční Model Databáze
![model](./picture/model.jpg)

## Obchodní operace klienta:

### 1. Přihlášení na e-shop:
   - Klient navštíví hlavní stránku a přihlásí se.
### 2. Výběr chladícího zařízení:
   - Klient prochází katalog a vybírá produkt.
### 3. Přidání produktu do košíku:
   - Klikne na tlačítko "Přidat do košíku" u vybraného produktu.
### 4. Zadání objednávky:
   - Klient otevře košík a potvrdí objednávku.
### 5. Odeslání recenze:
   - Po nákupu klient může zanechat recenzi k produktu.

   ## Popis Komplexního Dotazu v Serverové Části:

### 1. Identifikace:
   - Server přijme požadavek na získání seznamu osob, které dosud nebyly nalezeny. Identifikace se provádí na základě unikátního identifikátoru, například ID osoby.

### 2. Provedení dotazu:
   - Server provádí komplexní dotaz v databázi. Tento dotaz spojuje více databázových tabulek, aby získal seznam osob s aktuálním stavem "nalezeno" nastaveným na "ne".

### 3. Filtrace:
   - Výsledky dotazu jsou filtrovány tak, aby zahrnovaly pouze osoby s požadovaným stavem "nalezeno".

### 4. Získání dat:
   - Server získává informace o osobách, které odpovídají kritériím dotazu, jako jsou jméno, kontaktní údaje a další relevantní údaje z databáze.

### 5. Generování odpovědi:
   - Server strukturuje získané informace jako součást odpovědi klientovi. Tato odpověď může být ve vhodném formátu, například JSON nebo XML, a obsahuje detaily o osobách.

### 6. Odeslání odpovědi:
   - Server odesílá odpověď obsahující informace o osobách klientovi, který inicioval požadavek.
