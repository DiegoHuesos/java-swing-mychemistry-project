# MyChemistry

MyChemistry is a Spanish-language Java Swing desktop app built by Diego Hernández Delgado in 2018 as the final project for *Algoritmos y Programas I* at ITAM. It combines a searchable periodic table with a chemical equation balancer. The application runs offline with its data, images and guides packaged in one JAR.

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

## How it works

The search reads the element and discoverer files in matching row order. Atomic-number lookups use a map. A name search ignores accents and letter case, so `hidrógeno` matches `Hidrogeno`. Group searches return a list of matching symbols.

The balancer parses each formula and builds a matrix with one row per element and one column per compound. Reactants and products have opposite signs. Integer row elimination finds coefficients that conserve every element, then reduces them to the smallest positive whole-number ratio. It handles repeated symbols such as `C2H5OH` and parentheses such as `Ca(OH)2`. It expects molecular equations with a unique ratio and supports `=` or `->` between sides. Ionic charges, phase labels and hydrate dots are outside its input format.

## Verify the build

After building the JAR, run the regression checks from the repository root. They cover all 118 atomic numbers, search filters, balanced and invalid equations, and packaged resources.

```powershell
New-Item -ItemType Directory -Force build/tests | Out-Null
javac -encoding UTF-8 -cp build/MyChemistry.jar -d build/tests tests/ChemistryTest.java
java -cp 'build/MyChemistry.jar;build/tests' ChemistryTest
```

On macOS or Linux, create the directory with `mkdir -p build/tests` and use `:` between the two classpath entries. A successful run prints `All chemistry and resource checks passed.`

## Source and original course materials

- [Swing entry point](src/MyChemistry.java), [element search](src/BuscadorElementos.java) and [equation balancer](src/Reaccion.java). Each screen pairs a Swing view with a controller.
- [User manual](docs/manual.pdf) and [project report](docs/informe.pdf), both in Spanish. These documents describe the 2018 submission. The original solver used Berkeley Churchill’s **chembal** matrix routines. The current implementation uses Java’s `BigInteger` and builds entirely with the JDK.
- [Original image credits](resources/Images/ImagesReferences.rtf) and [companion Java coursework repository](https://github.com/DiegoHuesos/java-fundamentals-oop-algorithms).
