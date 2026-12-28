# MyChemistry

I built MyChemistry in 2018 for my final project in *Algoritmos y Programas I* at ITAM. I used Java Swing to bring two chemistry tools into one Spanish-language desktop app. One lets me look up elements in the periodic table, and the other balances molecular equations. I package the data, images and guides in the same JAR so the app runs offline.

![MyChemistry main menu with the Buscar elemento and Balancear reaccion buttons](screenshots/main-menu.png)

Choose **Buscar elemento** to explore the periodic table or **Balancear reaccion** to balance a molecular equation. **Ayuda** opens the user manual.

| Look up an element | Balance an equation |
| --- | --- |
| ![Searching for oxygen by atomic number 8](screenshots/element-search.png) | ![Balancing iron and oxygen to form iron oxide](screenshots/equation-balancer.png) |
| Search the 118 entries by name, symbol, atomic number, oxidation state, period, group, discoverer or year. The values come from the original course dataset. | Enter `Fe + O2 = Fe2O3` and click **Balancear** to get `4Fe + 3O2 = 2Fe2O3`. **Borrar** clears the form for the next equation. |

## Build and run

I tested MyChemistry on Windows with JDK 8. To run it locally, use a graphical desktop and put `java`, `javac` and `jar` on your path. The help buttons open PDFs in your default viewer.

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

In [MyChemistry.java](src/MyChemistry.java), I open the menu on Swing’s event dispatch thread. I use a view class for each window and a controller for its button actions. The view extends `JFrame` and lays out the controls. The controller inherits from that view and attaches `ActionListener` callbacks.

For example, I wired **Buscar elemento** in [IndexControlador](src/IndexControlador.java) to close the menu and open the search window. When you click **Buscar**, the controller queries the catalog and shows the answer in a `JTextArea`. On the balance screen, I use a `JLabel` for the resulting equation.

### Element search

I keep the catalog logic in [BuscadorElementos](src/BuscadorElementos.java). When the search window opens, I pair each row of element data with the matching line in the discoverer file to create an [Elemento](src/Elemento.java). I keep its atomic number, symbol and discovery year in private fields and use an `ArrayList<Integer>` for oxidation states because an element can have several.

I chose a `LinkedHashMap<Integer, Elemento>` so I could look up an element by atomic number and still display group results in the order of the original dataset. Searching for `8` retrieves oxygen directly. For a name or symbol, I scan for the first match. I trim names and normalize accents and case so `hidrógeno` matches `Hidrogeno`. For group, period and oxidation state, I return every matching symbol.

### Equation balancing

**2018 course project.** I wrote the code that parsed the reaction into compounds, counted atoms and built the matrix. To solve that matrix, I called `MatrixOps.solveDependentSystem(matriz)` from Berkeley Churchill’s **chembal** library. I then used the returned coefficients to format the balanced equation for the Swing window. In my course report I referred to the University of Berkeley. The library’s source credits Berkeley Churchill as its author. [Original project report](docs/informe.pdf) · [Churchill’s Chemical Equation Balancer](https://www.berkeleychurchill.com/software/chembal.php)

**Current implementation.** I later replaced the chembal call with an integer solver built on Java’s `BigInteger`. I put the balancing logic in [Reaccion](src/Reaccion.java). The controller passes in the equation and calls `getReaccionBalanceada()` for the result. That keeps parsing and arithmetic out of the Swing event handler.

1. **Count atoms.** I use a private nested `Formula` class to build a map from each symbol to its atom count. I add repeated symbols, so `C2H5OH` has six hydrogen atoms. I parse parenthesized groups recursively, so the final `2` in `Ca(OH)2` applies to both oxygen and hydrogen.
2. **Build the conservation matrix.** I keep the compounds in input order and give each one a column in a `BigInteger[][]`. Each element gets a row. For `Fe + O2 = Fe2O3`, I get `[1, 0, -2]` for iron and `[0, 2, -3]` for oxygen. I use negative counts for products so a row sums to zero when that element balances.
3. **Reduce to whole numbers.** I use integer row elimination to find a positive ratio with one free coefficient, then divide out the common factor. For the iron example, I get `[4, 3, 2]`, giving four iron atoms and six oxygen atoms on each side. I use `BigInteger` to keep the arithmetic exact.

The input accepts `=` or `->` between sides. Ionic charges, phase labels and hydrate dots are outside the supported format.

## Verify the build

After building the JAR, run the regression checks from the repository root. I use these checks to verify all 118 atomic numbers, exercise the search filters, check valid and invalid equations, and confirm the JAR includes the required resources.

```powershell
New-Item -ItemType Directory -Force build/tests | Out-Null
javac -encoding UTF-8 -cp build/MyChemistry.jar -d build/tests tests/ChemistryTest.java
java -cp 'build/MyChemistry.jar;build/tests' ChemistryTest
```

On macOS or Linux, create the directory with `mkdir -p build/tests` and use `:` between the two classpath entries. A successful run prints `All chemistry and resource checks passed.`

## Original course materials

- I wrote the [user manual](docs/manual.pdf) and [project report](docs/informe.pdf) in Spanish for my 2018 submission.
- [Original image credits](resources/Images/ImagesReferences.rtf) and [companion Java coursework repository](https://github.com/DiegoHuesos/java-fundamentals-oop-algorithms).
