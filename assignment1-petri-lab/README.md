# Petri Lab — Assignment 1

### 1. Project Description

Petri Lab is a Java program that simulates the growth and development of a microbe colony inside a petri dish. Each microbe has its own name, species, energy, size, generation, and living status. Microbes can consume food, lose energy, and divide if they have enough energy. The petri dish manages the microbes using an array and simulates their life cycles through ticks.

### 2. How to Compile and Run

**Requirements:**
- Java 17+

Open the project directory and compile all Java files:

```bash
javac -d out src/*.java
```

Run the tests:

```bash
java -cp out PetriTests
```

Run the simulation:

```bash
java -cp out Main
```

### 3. Screenshots

Main Program Output

![Main program output](docs/screenshots/results1.PNG)
![Main program output](docs/screenshots/results2.PNG)

PetriTests Output

![PetriTests output](docs/screenshots/tests.PNG)

All tests should pass with 0 failures.

### 4. Questions and Reflection

- Why are there no setters for species, energy, and generation?

There are no setters for these fields because they should follow the rules of the microbe's life cycle.
**Species:** A microbe should keep its original species throughout its life.
**Energy:** Energy changes through eating, metabolism, and division. A separate setter could allow energy to be changed incorrectly.
**Generation:** Generation is determined when a microbe is created or divided. It should not be changed manually.


- Why does tick() save the original count before processing microbes?

The `tick()` method saves the original number of microbes using `int before = count`.
This is necessary because new daughters are added during division. They should not participate in the same tick in which they were created. Saving the original count ensures that only microbes that existed at the beginning of the tick can live and divide during that tick.

- One bug I encountered and how I fixed it

One potential problem was removing dead microbes from the array. Simply setting dead microbes to `null` would leave empty cells between living microbes, which could cause problems when adding new microbes. I solved this using two indexes: `i` checks each original element, while `write` moves living microbes to the beginning of the array. After that, the remaining cells are set to `null` and the count is updated.

### 5. AI Usage
AI was used to structurize requirements of the assignment, and also generating base for the `README.md` file, becaus writing all this by hand is really really boring.

The assistance covered:
- README structure and documentation