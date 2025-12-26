# Analiza projekta: IM21-2021NedeljkovicMia

Ovaj dokument pruža detaljnu analizu arhitekture projekta, ključnih implementacija i primene principa objektno-orijentisanog programiranja (OOP). Suština projekta je simulirati Paint aplikaciju, samim tim je fokus na funkcionalnostima, a interface je jednostavan, iako pruža glatki UX. Čitav projekat sastoji se iz 3 glavna programa, za geometriju (svi oblici se ovde nalaze), za interaktivno crtanje (panel i dijalog za crtanje), kao i stack-a gde se nalazi i logika sortiranja. 

Realni sistem (kao deo realnog sveta) se posmatra kao niz objekata koji stupaju u veze/interakcije radi ostvarenja cilja realnog sistema, pri čemu svi objekti poseduju svoja individualna stanja i ponašanja, a samo se način manipulisanja istima menja u skladu sa izmenama u realnom sistemu (načina na koji stvari funkcionišu). Metoda (funkcija) je zapravo operacija implementirana u nekoj klasi. Posebna vrsta metode je konstruktor, koji se piše velikim početnim slovom nasuprot konvenciji zapisivanja metoda. U zagradi pored naziva konstruktora prosleđujemo parametre, odnosno vrednosti koje je neophodno dodeliti obeležjima. Metode mogu biti privatne (unutrašnje) i javne (sa određenim ograničenjima).
Objekat je zapravo entitet-jedinstvena fizička ili misaona jedinica posmatranja (svojim karakteristikama razlikuje se od svih drugih posmatranih jedinica). Definisanim dozvoljenim operacijama kojima objekat raspolaže, on utiče na svoje stanje na 2 načina:menja ga ili daje informacije o istom. Formalno se objekat predstavlja kao uređena trojka na sledeći način: O (OID, Stanje, Ponašanje). OID je eksterni identifikator objekta i on je van direktne kontrole korisnika u sistemu.
Objekat, naravno, ima svoj životni vek-može biti kreiran i uništen. U klasi definišemo stanja (svojstva, atribute) i ponašanja (metode ) objekata. Početno stanje objekta uslovljava rezultat izvršene operacije. Klasa je blueprint za kreiranje objekata. Objects can communicate without knowing the details of each other's data or code. The only necessary thing is the type of message accepted and the type of response returned by the objects.
Klasa modeluje čitav niz objekata realnog sistema, dok objekat modeluje jedan konkretan objekat iz realnog sistema. Zato se kaže da je objekat instanca klase. Prilikom odabira relevantnih obeležja koja će se naći u porciji stanja klase, sa stanovište ostvarenja cilja realnog sistema, važno je brinuti o mogućnosti (lakoći) pribavljanja podataka, relevantnosti istih i algoritamskoj prostornoj složenosti. OBJEKAT NE MOŽE PRIPADATI KLASI, jer klasa „does not take up space“. Zato uvodimo pojam ekstenzije klase=skup svih objekata koji su definisani na osnovu neke klase.
---

## Sveobuhvatni koraci razvoja

Razvoj projekta je pratio logičan sled: izgradnja komponenti paketa `geometry` po uzoru na materijal iz knjige ,,Objektno orijentisane informacione tehnologije“, potom aplikacije Stack/Sort, i na kraju kompleksnije aplikacije Drawing.

### Faza 1: Postavka projekta 

    - U `src` su kreirani sledeći paketi:
        - `D:\IM21-2021NedeljkovicMia\src\geometry`
        - `D:\IM21-2021NedeljkovicMia\src\stack`
        - `D:\IM21-2021NedeljkovicMia\src\drawing`

Vizuelni identitet nije dominantan, već kroz svoju jednostavnost evocira tipičnu Paint aplikaciju. U Contents folderu mogu se pronaći sve relevatne fotografije koje su se koristile za izradu projekta ili koje prikazuju kako izgleda panel na primer.

Imamo sve ukupno 3 main metode:

drawing: FrmDrawing.main(...) pokreće Drawing app prozor.
stack: FrmStack.main(...) pokreće Stack/Sort aplikacijski prozor.
geometry: Drawing.main(...) demo panel runner (aplikacije ga ne koriste).

Skraćenice ukazuju na sledeće (pratila sam konvenciju imenovanja):
Dlg*=Dialog su klase koje proširuju JDialog
Frm*=Form (top-level prozor, proširuje JFrame), npr. FrmDrawing, FrmStack.
Pnl*=Panel (container/canvas, proširuje JPanel), npr. PnlDrawing.

### Faza 2: Paket `geometry`

Redosled kreiranja `geometry` fajlova:

1.  **`Point.java`**: Drawable tačka sa 2px hitbox-om, za clikc-point i endpoint linije.
2.  **`Line.java`**
3.  **`Shape.java`**: apstraktna klasa
4.  **`Moveable.java`**: interface
5.  **`Rectangle.java`**: 
6.  **`Circle.java`**: 
    		- primer `compareTo` sortiranje krugova po površini, opadajući poredak
7.  **`Donut.java`**: potklasa od Circle
8.  **`Drawing.java`**: demo panel runner
9.  **`SurfaceShape.java`**

### Faza 3: Razvoj Stack i integrisane Sort aplikacije

Kada su osnovni oblici u `geometry` paketu bili spremni, izgrađena je aplikacija `stack`.

1.  **`FrmStack.java`**: Glavna forma stack aplikacije (`D:\IM21-2021NedeljkovicMia\src\stack`):
    - `JList` za prikaz `Circle` objekata.
    - Dugmad „Add“ i „Remove“ sa osnovnim `ActionListener` implementacijama.
    - Naslov prozora postavljen na „Nedeljkovic Mia - Stack“.

2.  **`DlgStackCircle.java`**: Modalni dijalog (`D:\IM21-2021NedeljkovicMia\src\stack`) koji omogućava:
    - Unos X, Y i Radius za `Circle`.
    - Korišćenje `JColorChooser` za izbor boje ivice i unutrašnjosti.
    - Validaciju unosa (X, Y, Radius > 0).
    - Režim read-only (needitabilno) kada se prikazuje uklonjeni krug.

3.  **Integracija sortiranja (u `FrmStack.java`)**:
    - Dodato dugme „Sort“.
    - Sort akcija: konverzija steka u listu, `sortedCircles.sort(null)` (koristi prirodni poredak iz `Circle.compareTo`), čišćenje steka i `JList` i repopulacija sortiranom listom (vizuelno i dalje LIFO prikaz, ali elementi su sortirani po površini).

### Faza 4: Razvoj Drawing aplikacije

Interaktivna Drawing aplikacija izgrađena je kao poslednja glavna komponenta. Koordinatni početak nalazi se u gornjem levom uglu, te x vrednosti rastu udesno, a y vrednost na dole. Dakle, zamisli da uzimaš objekat u gornjem levom uglu i razvlačiš ga ka desno.


1.  **`FrmDrawing.java`**: Glavna forma (`D:\IM21-2021NedeljkovicMia\src\drawing`):
    - `JToolBar` sa toggle dugmadima za alate (Point, Line, Rectangle, Circle, Donut, Select).
    - Dugmad „Modify“ i „Delete“ (inicijalno to jest default onemogućena).
    - Naslov prozora opet isti: „Nedeljkovic Mia - Drawing“.
    - Ugrađen `PnlDrawing` panel.

2.  **`PnlDrawing.java`**: 
    - Override `paintComponent` i iscrtavanje svih oblika iz `ArrayList<Shape>`.
    - `MouseListener` koji rukuje crtanjem u zavisnosti od izabranog režima.
    - Selekcija oblika (samo jedan može biti selektovan, poslednji nacrtan ima prioritet u preklapanju).
    - Uključivanje/isključivanje „Modify“ i „Delete“ dugmadi na osnovu selekcije. Logično je da ne mogu da modifikujem (ažuriram) ili obrišem neki oblik ukoliko isti prethodno nije selektovan.
    - `modifySelectedShape()` i `deleteSelectedShape()` za izmenu/brisanje uz odgovarajuće dijaloge.

    - Dodat import `java.awt.Color` 

3.  **Dijalozi specifični za oblike (`D:\IM21-2021NedeljkovicMia\src\drawing`)**:
    - `DlgPoint.java`, `DlgLine.java`, `DlgRectangle.java`, `DlgCircle.java`, `DlgDonut.java`.
    - Svi koriste `GridBagLayout`, `JTextField` za svojstva, `JColorChooser` za boje i validaciju unosa.


### Faza 5: Završno čišćenje

Pregledanje potencijalnih bug-ova, dodavanje komentara, testiranje same aplikacije.




## OOP principi u projektu

Projekat je dobar primer primene više OOP principa za kreiranje fleksibilne, održive i proširive kodne baze.

### 1. Nasleđivanje (Inheritance)

**Definicija:** Nasleđivanje omogućava kreiranje nove klase (potklase) iz postojeće (nadklase), preuzimajući njena svojstva i ponašanja. Promoviše ponovnu upotrebu koda i uvodi prirodnu hijerarhiju.

**Gde se koristi:**

- **`Shape` kao korenska nadklasa:**
  - `geometry/Point.java` proširuje `Shape`
  - `geometry/Line.java` proširuje `Shape`
  - `geometry/SurfaceShape.java` proširuje `Shape`
- **`SurfaceShape` kao međuklasa:**
  - `geometry/Circle.java` proširuje `SurfaceShape`
  - `geometry/Rectangle.java` proširuje `SurfaceShape`
- **`Circle` kao nadklasa:**
  - `geometry/Donut.java` proširuje `Circle`

**Struktura roditeljskih klasa:**

- ,,Najviši" roditelj u `geometry` hijerarhiji je `Shape` i on je apstraktna klasa.
- `SurfaceShape` je dete `Shape` i roditelj `Circle`/`Rectangle`.
- `Circle` je dete `SurfaceShape` i roditelj `Donut`.

**Primeri koda:**

```java
// geometry/Point.java
public class Point extends Shape { // nasleđuje od Shape
    // ...
}
```

```java
// geometry/SurfaceShape.java
public abstract class SurfaceShape extends Shape { // nasleđuje od Shape
    // ...
}
```

```java
// geometry/Circle.java
public class Circle extends SurfaceShape { // nasleđuje od SurfaceShape
    // ...
}
```

**Prednosti:**

- **Ponovna upotreba koda (reusability):** Zajedničke osobine (npr. `color`, `selected`) i ponašanja (`draw`, `contains`) definišu se jednom i dele među potklasama. Nema redundantnosti!
- **Hijerarhija:** Jasne „is-a“ relacije (npr. `Circle` je `SurfaceShape`, koji je `Shape`).
- **Proširivost:** Dodavanje novog površinskog oblika (npr. `Triangle`) svodi se na `extends SurfaceShape` i implementaciju apstraktnih metoda.
Ako nema redundantnosti, manja je i verovatnoća da će biti nekonzistentnosti.
---





### 2. Apstrakcija (Abstraction)

**Definicija:** Apstrakcija skriva detalje implementacije i izlaže samo esencijalne osobine. U Javi se postiže `abstract` klasama i interfejsima.

**Gde se koristi (apstraktne klase):**

- **`geometry/Shape.java`**: Deklariše apstraktne metode `contains(int x, int y)` i `draw(Graphics g)` i time obavezuje potklase da ih implementiraju.
- **`geometry/SurfaceShape.java`**: Proširuje `Shape`, uvodi `innerColor` i apstraktne metode `fill(Graphics)` i `contains(Point)`.

**Primeri (apstraktne metode):**

```java
// geometry/Shape.java
public abstract class Shape implements Moveable, Comparable {
    public abstract boolean contains(int x, int y);
    public abstract void draw(Graphics g);
}
```

```java
// geometry/SurfaceShape.java
public abstract class SurfaceShape extends Shape {
    public abstract void fill(Graphics g);
    public abstract boolean contains(Point p);
}
```

**Gde se koristi (interfejsi):**

- **`geometry/Moveable.java`**: Definiše ugovor za objekte koji se mogu pomerati (`moveBy`, `moveTo`). `Shape` ga implementira, pa sve potklase imaju obavezu da obezbede pomeranje. Metoda moveTo() barata sa apsolutnim koordinatama, a moveBy() relativnim.

**Primer (interfejs):**

```java
// geometry/Moveable.java
public interface Moveable {
    public abstract void moveBy(int byX, int byY);
    void moveTo(int x, int y);
}
```

**Prednosti:**

- **Ugovor:** Garantuje da svi oblici imaju crtanje, hit-test i pomeranje.
- **Razdvajanje:** `PnlDrawing` radi sa `Shape`/`Moveable` apstrakcijama, bez znanja o konkretnoj klasi.
- **Fokus na „šta“, ne „kako“.**

---







### 3. Polimorfizam (Polymorphism)

**Definicija:** Omogućava da objekte različitih klasa tretiramo kao objekte zajedničke nadklase, a da se pri izvršavanju pozivaju odgovarajuće implementacije. Sposobnost objekata realnog sistema (koji pripadaju različitim podklasama iste klase) da na različite načine realizuju ista svojstva i operacije. Dakle, naše klase mogu raditi iste stvari na različite načine. Ista promenljiva, objekat ili metoda se ponašaju različito u zavisnosti od uslova/ambijenta u kojima se referencira.

**Gde se koristi:**

- **`ArrayList<Shape> shapes` u `PnlDrawing.java`:** Lista može da drži `Point`, `Line`, `Rectangle`, `Circle`, `Donut` jer sve nasleđuju `Shape`.
- **Iscrtavanje svih oblika:**
  ```java
  for (Shape shape : shapes) {
      shape.draw(g); // Poziva odgovarajući draw za svaku konkretnu klasu
  }
  ```
- **Selekcija i modifikacija:** `selectedShape` je tipa `Shape`, a zatim `instanceof` i kastovanje biraju odgovarajući dijalog.

**Prednosti:**

- Fleksibilnost i jednostavniji kod; lak dodatak novih oblika bez izmena glavne petlje crtanja.

---

### 4. Enkapsulacija (Encapsulation)

**Definicija:** Spajanje podataka i metoda u klasu uz ograničavanje direktnog pristupa podacima (privatna polja + javni get/set). Štiti integritet podataka i olakšava održavanje. Svaki objekat ima svoj public i private deo-treba ukloniti zavisnost između njih-promene u implementacionom (privatnom) delu ne treba da utiče na javni/interface deo objekta. Suštinski je dozvoljeno da se struktura podataka nalazi u public delu, ali to ne znači da je smisleno i u skladu sa OO paradigmom.

Ključ enkapsulacije:
•	Public-interface (sprega objekta sa okolinom)  metode (pristup iz bilo kog dela programa).
•	Private-accessible only in the same class/file  obeležja.

Obeležja (fields) klase treba da budu private, jer određene podatke želimo da sakrijemo. Kako onda možemo da pristupimo vrednostima pojedinih obeležja, odnosno da dobijemo koja su i da ih menjamo? Putem gettera (kod boolean-a je is) i settera. 
Behaviour (methods) such as speaking, writing or typing is the only way I can share the data from my brain, because the data remains strictly private otherwise. Dakle u metodi iste klase mogu pristupiti private instance varijabli te klase. U klasama možemo pozivati metode drugih klasa kao način da fetch-ujemo neke podatke.


**Gde se koristi:**

- Privatna polja (`x`, `y`, `radius`, `width`, `height`, `color`, `innerColor`, `selected`) i javni get/set u klasama oblika.

**Primer:**

```java
// geometry/Point.java
public class Point extends Shape {
    private int x;
    private int y;

    public int getX() { return this.x; }
    public void setX(int x) { this.x = x; }
    // ...
}
```

**Prednosti:**

- Skrivanje podataka; integritet (npr. `Circle.setRadius` proverava > 0); modularnost.

---

### 5. Logika sortiranja (specifično za krugove)

**Šta se koristi za sortiranje?**

Sortiranje `Circle` objekata je zasnovano na njihovoj **površini u opadajućem poretku**, preko Java interfejsa `Comparable` koji je ugrađen.

1.  **Implementacija `Comparable` u `Circle.java`:**
    - `compareTo` vraća rezultat zasnovan na `area()` tako da veći krug ima prioritet (opadajuće).

    ```java
    @Override
    public int compareTo(Object o) {
        if(o instanceof Circle) {
            // Sort in descending order by area
            return (int) (((Circle)o).area() - this.area());
        }
        return 0;
    }
    ```

2.  **Sortiranje u `FrmStack.java`:**
    - Dugme „Sort“: konverzija steka u listu, `sort(null)` koristi prirodni poredak (`compareTo`), zatim čišćenje i repopulacija steka i `JList` u skladu sa LIFO prikazom.

    ```java
    java.util.List<Circle> sortedCircles = new java.util.ArrayList<>(circlesStack);
    sortedCircles.sort(null); // koristi Circle.compareTo

    circlesStack.clear();
    listModel.clear();

    for (int i = sortedCircles.size() - 1; i >= 0; i--) {
        Circle c = sortedCircles.get(i);
        circlesStack.push(c);
        listModel.add(0, c);
    }
    ```
---
