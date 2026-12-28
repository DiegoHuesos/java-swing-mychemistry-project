# MyChemistry

MyChemistry is a Spanish-language Java Swing desktop app built by Diego Hernández Delgado in 2018 as the final project for *Algoritmos y Programas I* at ITAM. It combines a searchable periodic table with a chemical equation balancer. The application runs offline with its data, images and guides packaged in one JAR.

![MyChemistry main menu with the Buscar elemento and Balancear reaccion buttons](screenshots/main-menu.png)

Choose **Buscar elemento** to explore the periodic table or **Balancear reaccion** to balance a molecular equation. **Ayuda** opens the user manual.

| Look up an element | Balance an equation |
| --- | --- |
| ![Searching for oxygen by atomic number 8](screenshots/element-search.png) | ![Balancing iron and oxygen to form iron oxide](screenshots/equation-balancer.png) |
| Search the 118 entries by name, symbol, atomic number, oxidation state, period, group, discoverer or year. The values come from the original course dataset. | Enter `Fe + O2 = Fe2O3` and click **Balancear** to get `4Fe + 3O2 = 2Fe2O3`. **Borrar** clears the form for the next equation. |

## Build and run

Use a JDK with `java`, `javac` and `jar` on your path. The project was tested with JDK 8 on Windows. Swing requires a graphical desktop. The help buttons open PDFs in your system’s default PDF viewer.

```sh
git clone https://github.com/DiegoHuesos/java-swing-mychemistry-project.git
cd java-swing-mychemistry-project
```

**Windows PowerShell**

```powershell
.\build.ps1
java -jar build/MyChemistry.jar
```

**macOS or Linux**

```sh
mkdir -p build/classes
javac -encoding UTF-8 -d build/classes src/*.java
jar cfe build/MyChemistry.jar MyChemistry -C build/classes . -C resources . -C . docs
java -jar build/MyChemistry.jar
```

## Project structure

| Location | What lives there |
| --- | --- |
| [src/](src/) | Java sources. Each screen pairs a `Vista` (window and controls) with a `Controlador` (event handlers). The same folder holds the element catalog and equation solver. |
| [resources/data/](resources/data/) and [resources/Images/](resources/Images/) | The two catalog files, backgrounds and icons loaded from the JAR. |
| [docs/](docs/) | The original Spanish manual and report, accessible from the app. |
| [tests/ChemistryTest.java](tests/ChemistryTest.java) | Checks the chemistry logic and packaged resources without opening a window. |
| [build.ps1](build.ps1) | Compiles the Java sources and packages them with the resources and documents in `build/MyChemistry.jar`. |
| [screenshots/](screenshots/) | Captures of the menu, element search and equation balancer. |

## How the Swing screens connect

```mermaid
flowchart TD
    App["MyChemistry.main"] --> Menu["IndexControlador · main menu"]
    Menu --> Search["BuscadorControlador · element search"]
    Menu --> Balance["BalanceadorControlador · equation balancer"]
    Menu --> About["AcercaDeControlador · about"]
    Search --> Catalog["BuscadorElementos"]
    Catalog --> Element["Elemento records"]
    Balance --> Reaction["Reaccion"]
    Reaction --> Parser["Formula · atom counts"]
    Reaction --> Solver["resolver · integer coefficients"]
    About --> Docs["Documentos · PDF viewer"]
    Menu -->|Ayuda| Docs
```

[MyChemistry.java](src/MyChemistry.java) starts the menu on Swing’s event dispatch thread. Each view extends `JFrame` and lays out controls such as buttons, text fields and labels. Each controller **inherits** its view and attaches `ActionListener` callbacks to those controls. For example, clicking **Buscar elemento** makes [IndexControlador](src/IndexControlador.java) close the menu and open the search window. Clicking **Buscar** there queries the catalog and writes the result into a `JTextArea`. The balance screen instead displays its result in a `JLabel`.

### Element search

When the search window opens, [BuscadorElementos](src/BuscadorElementos.java) reads one element record and the corresponding discoverer line together. Each [Elemento](src/Elemento.java) **encapsulates** properties such as its atomic number, symbol and discovery year in private fields. An `ArrayList<Integer>` holds its oxidation states because an element can have several.

The catalog **contains** these objects in a `LinkedHashMap<Integer, Elemento>` keyed by atomic number. Searching for `8` retrieves oxygen directly. Name and symbol searches scan for the first match. Names are trimmed and normalized for accents and case, so `hidrógeno` matches `Hidrogeno`. Filters such as group, period or oxidation state can match several records. They return symbols in dataset order, which the map preserves. The controller delegates all these lookups to the catalog.

### Equation balancing

[Reaccion](src/Reaccion.java) takes the equation string and exposes the balanced result through `getReaccionBalanceada()`. The Swing controller can use that method without knowing how formulas are parsed or how the coefficients are calculated.

1. **Parse the compounds.** The private nested `Formula` class builds a map from symbol to atom count. It adds repeated symbols (`C2H5OH` has six hydrogen atoms) and recursively expands parentheses (`Ca(OH)2` has two oxygen and two hydrogen atoms).
2. **Build the conservation matrix.** A list keeps the compounds in the order entered. Each column of a `BigInteger[][]` represents one compound and each row one element. For `Fe + O2 = Fe2O3`, the iron row is `[1, 0, -2]` and the oxygen row is `[0, 2, -3]`. The negative entries put product atoms on the opposite side of the balance.
3. **Find the smallest whole-number ratio.** Integer row elimination finds coefficients that make both row totals zero. Here the ratio is `[4, 3, 2]`: each side has four iron atoms and six oxygen atoms. The solver requires one free coefficient and a positive solution, then divides out the common factor. `BigInteger` keeps the arithmetic exact throughout.

The input accepts `=` or `->` between sides. Ionic charges, phase labels and hydrate dots are outside the supported format.

## Verify the build

After building the JAR, run the regression checks from the repository root. They cover all 118 atomic numbers, search filters, balanced and invalid equations, and packaged resources.

```powershell
New-Item -ItemType Directory -Force build/tests | Out-Null
javac -encoding UTF-8 -cp build/MyChemistry.jar -d build/tests tests/ChemistryTest.java
java -cp 'build/MyChemistry.jar;build/tests' ChemistryTest
```

On macOS or Linux, create the directory with `mkdir -p build/tests` and use `:` between the two classpath entries. A successful run prints `All chemistry and resource checks passed.`

## Original course materials

- [User manual](docs/manual.pdf) and [project report](docs/informe.pdf), both in Spanish. These documents describe the 2018 submission. The original solver used Berkeley Churchill’s **chembal** matrix routines. The current implementation uses Java’s `BigInteger` and builds entirely with the JDK.
- [Original image credits](resources/Images/ImagesReferences.rtf) and [companion Java coursework repository](https://github.com/DiegoHuesos/java-fundamentals-oop-algorithms).
