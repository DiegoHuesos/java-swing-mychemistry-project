# MyChemistry

I built MyChemistry in 2018 for my final project in *Algoritmos y Programas I* at ITAM. I used Java Swing to bring two chemistry tools into one Spanish-language desktop app. One lets me look up elements in the periodic table, and the other balances molecular equations.

![MyChemistry main menu with the Buscar elemento and Balancear reaccion buttons](screenshots/main-menu.png)

Choose **Buscar elemento** to explore the periodic table or **Balancear reaccion** to balance a molecular equation. Click **Ayuda** (Help) on the main menu or either tool screen to open the [user manual (PDF)](docs/manual.pdf).

| Look up an element | Balance an equation |
| --- | --- |
| ![Searching for oxygen by atomic number 8](screenshots/element-search.png) | ![Balancing iron and oxygen to form iron oxide](screenshots/equation-balancer.png) |
| Search the 118 entries by name, symbol, atomic number, oxidation state, period, group, discoverer or year. The values come from the original course dataset. | Enter `Fe + O2 = Fe2O3` and click **Balancear** to get `4Fe + 3O2 = 2Fe2O3`. **Borrar** clears the form for the next equation. |

### Acerca de (About)

From the main menu, click **Acerca de** to see the project details. On that screen, click **Trabajo Escrito** to open my [original course report (PDF)](docs/informe.pdf).

![MyChemistry About screen with the Trabajo Escrito button below the course title](screenshots/about.png)

## Build and run

A **JAR (Java Archive)** bundles compiled Java classes and resources in one file. I made this JAR executable by naming `MyChemistry` as the main class in its manifest. Running `java -jar build/MyChemistry.jar` calls the same `MyChemistry.main` method I run from my IDE. I chose this format so I can share one file that includes the element catalog, images and PDF guides and runs offline from any folder. Running the class directly also works when the compiled classes and resources are on the classpath.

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

### Choose the equation solver

I use the original chembal `MatrixOps` solver by default. To choose a solver for the whole Swing session, pass one flag **after the JAR name**. Close and relaunch the app to switch.

| Launch command | What happens when I click **Balancear** |
| --- | --- |
| `java -jar build/MyChemistry.jar` | Tries MatrixOps first and uses exact integer elimination when needed. |
| `java -jar build/MyChemistry.jar --solver=matrixops` | Explicitly selects the same default behavior. |
| `java -jar build/MyChemistry.jar --solver=biginteger` | Uses exact integer elimination for every equation. |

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
    Parser -->|matrixops| Adapter["BalanceoChembal"]
    Adapter --> Solver["MatrixOps · chembal"]
    Adapter -->|exact fallback| Exact["BigInteger elimination"]
    Parser -->|biginteger| Exact
    About --> Docs["Documentos · PDF viewer"]
    Menu -->|Ayuda| Docs
```

In [MyChemistry.java](src/MyChemistry.java), I open the menu on Swing’s event dispatch thread. I use a view class for each window and a controller for its button actions. The view extends `JFrame` and lays out the controls. The controller inherits from that view and attaches `ActionListener` callbacks.

For example, I wired **Buscar elemento** in [IndexControlador](src/IndexControlador.java) to close the menu and open the search window. When you click **Buscar**, the controller queries the catalog and shows the answer in a `JTextArea`. On the balance screen, I use a `JLabel` for the resulting equation.

### Element search

I keep the catalog logic in [BuscadorElementos](src/BuscadorElementos.java). On first use, I pair each row of element data with the matching line in the discoverer file to create an [Elemento](src/Elemento.java). The search window and formula reader use the same catalog. I keep the atomic number, symbol and discovery year in private fields and use an `ArrayList<Integer>` for oxidation states because an element can have several.

I chose a `LinkedHashMap<Integer, Elemento>` so I could look up an element by atomic number and still display group results in the order of the original dataset. Searching for `8` retrieves oxygen directly. For a name or symbol, I scan for the first match. I trim names and normalize accents and case so `hidrógeno` matches `Hidrogeno`. For group, period and oxidation state, I return every matching symbol.

### Equation balancing

**2018 course project.** I wrote the code that parsed the reaction into compounds, counted atoms and built the matrix. To solve that matrix, I called `MatrixOps.solveDependentSystem(matriz)` from Berkeley Churchill’s **chembal** library. I then used the returned coefficients to format the balanced equation for the Swing window. In my course report I referred to the University of Berkeley. The library’s source credits Berkeley Churchill as its author. [Original project report](docs/informe.pdf) · [Churchill’s Chemical Equation Balancer](https://www.berkeleychurchill.com/software/chembal.php)

**Current implementation.** I kept the original [MatrixOps](src/MatrixOps.java) solver and paired it with the corrected formula reader in [Reaccion](src/Reaccion.java). The Swing controller still calls `getReaccionBalanceada()`. I include chembal’s copyright notice in the source and its [GPL license](resources/licenses/chembal-GPL-3.0.txt) in the JAR.

1. **Count atoms.** I use a private nested `Formula` class to build a map from each symbol to its atom count. I add repeated symbols, so `C2H5OH` has six hydrogen atoms. I parse parenthesized groups recursively, so the final `2` in `Ca(OH)2` applies to both oxygen and hydrogen.
2. **Build the conservation matrix.** I keep the compounds in input order and give each one a column in a `BigInteger[][]`. Each element gets a row. For `Fe + O2 = Fe2O3`, I get `[1, 0, -2]` for iron and `[0, 2, -3]` for oxygen. I use negative counts for products so a row sums to zero when that element balances.
3. **Solve and verify.** In [BalanceoChembal](src/BalanceoChembal.java), I take the first reactant as a reference and look for element counts that determine one more coefficient at a time. For the iron example, iron fixes the amount of `Fe2O3`, then oxygen fixes the amount of `O2`. I pass those rows to `MatrixOps.solveDependentSystem`, put the answer back in input order and reduce it to the smallest positive integers. I verify every element with `BigInteger` before displaying `4Fe + 3O2 = 2Fe2O3`.
4. **Handle the remaining cases.** If I cannot establish a unique ratio this way, or chembal’s floating-point arithmetic and integer output cannot give a verified answer, I use exact integer elimination on the full matrix. This preserves support for large coefficients and reports impossible or ambiguous inputs.

While reading each formula, I check every symbol against the 118 elements in the packaged catalog. I preserve capitalization because `Co` is cobalt and `CO` contains carbon and oxygen. Entering `Xx2 = Xx` shows `«Xx» no es un símbolo químico reconocido.` before either solver runs. I use `Cl2 = Cl` to test the 1-to-2 ratio in both modes. Both return `Cl2 = 2Cl`.

The input accepts `=` or `->` between sides. Ionic charges, phase labels and hydrate dots are outside the supported format.

#### Coefficient limits

The original MatrixOps library calculates with `double` and returns Java `int` coefficients. Its largest positive output is **2,147,483,647**. My adapter switches to exact arithmetic earlier when the product of the selected rows’ absolute sums exceeds **1,073,741,823** (2³⁰ − 1). This bound covers intermediate values, so even an equation with small final coefficients can trigger the fallback. The BigInteger solver supports coefficients beyond both 32-bit and 64-bit integers. Available memory, runtime and Java’s supported `BigInteger` range still bound the calculation.

I included two synthetic equations to show why the fallback matters. I ran the original library directly on the full matrix as well as through the app.

| Input | Original MatrixOps alone | MyChemistry in either mode |
| --- | --- | --- |
| `H2147483648 = H` | Returns 2,147,483,647 on the right, one atom short. | `H2147483648 = 2147483648H` |
| `H10001O10000 + HO = H10002O10001` | Treats two nearly proportional rows as dependent and reports two free coefficients. | Finds the unique ratio `1 : 1 : 1`. |

## Verify the build

After building the JAR, run the regression checks from the repository root. In [ChemistryTest](tests/ChemistryTest.java), I run the same 20 comparison inputs and both numerical edge cases in each mode. I check the coefficients, the solver that produced each answer and the diagnostics for rejected inputs. I also test the original library directly on the two edge cases, the adapter boundary, a coefficient larger than a Java `long`, the launch options, the element catalog and the packaged resources.

```powershell
New-Item -ItemType Directory -Force build/tests | Out-Null
javac -encoding UTF-8 -cp build/MyChemistry.jar -d build/tests tests/ChemistryTest.java
java -cp 'build/MyChemistry.jar;build/tests' ChemistryTest
```

On macOS or Linux, create the directory with `mkdir -p build/tests` and use `:` between the two classpath entries. A successful run prints `All chemistry and resource checks passed.`

## Original course materials

- I wrote the [user manual](docs/manual.pdf) and [project report](docs/informe.pdf) in Spanish for my 2018 submission.
- [Original image credits](resources/Images/ImagesReferences.rtf) and [companion Java coursework repository](https://github.com/DiegoHuesos/java-fundamentals-oop-algorithms).
