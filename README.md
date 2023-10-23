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
## Serverová část: Komplexní dotaz 

### Popis:
Tento komplexní dotaz je navržen tak, aby získal podrobné informace o konkrétním produktu, jeho recenzích a souvisejících objednávkách. Tento dotaz spojuje více tabulek a entit, aby poskytl ucelený pohled na produkt a související aktivity.

### 1. Dotaz na informace o produktu:
   - Z tabulky "Produkty" se vybírá informace o konkrétním produktu, včetně jeho názvu, popisu, ceny a fotografií.

### 2. Sběr recenzí:
   - Server dotazuje tabulku "Recenze" na všechny recenze spojené s vybraným produktem, včetně hodnocení a textu recenze.

### 3. Získání informací o objednávkách:
   - Server poté přistupuje k tabulce "Objednávky" pro informace o všech objednávkách spojených s vybraným produktem.

