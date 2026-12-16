# Assignment 1 - Petri Lab

## what the program does

This program simulates microbes living in a petri dish. Each microbe eats, loses energy every tick depending on its size, can divide when its energy is at least 80, and dies if the energy hits 0. PetriDish keeps the microbes in an array and moves time forward with tick(), where the old microbes live first and daughters are added after. Main runs 8 ticks with 5 microbes so you can actually see a division and a death happen, and PetriTests checks the rules with simple pass and fail checks.

## how to compile and run

in the project folder, run these in a terminal:

```
javac -d out src/*.java
java -cp out Main
java -cp out PetriTests
```

the first one compiles everything into out/. the second one runs the simulation, the third one runs the tests.

## screenshots

main output, first ticks:

![Main output first part](docs/screenshots/main-output.png)

main output, later ticks and the final summary:

![Main output second part](docs/screenshots/main-output-2.png)

all tests passing:

![PetriTests output](docs/screenshots/tests-passing.png)

## questions

why is there no setter for species, energy and generation?

species is final, it's basically who the microbe is and it doesn't change after creation. generation also shouldn't change from outside, it only goes up when a microbe divides and the daughter gets generation + 1. energy has no setter because only the normal actions should change it, like eat, live and divide. if there was a public setter anyone could just set energy to whatever and break the 0 to 100 rule, or set a dead microbe back to life.

why does tick() save before, even though a daughter couldn't divide in its first tick anyway?

before is just how many microbes there were at the start of the tick. both loops only go from 0 to before - 1, so microbes born in this tick don't get processed in the same tick. a daughter has energy 50 or less so it couldn't divide right away, sure, but it would still lose energy in the live() loop if it was included. saving before also keeps the loop limit fixed while the array is growing.

one bug i met:

my first removeDead() left gaps in the array. dead microbes were removed but the living ones didn't always move left properly, so slots could have nulls in the middle and get(index) behaved weird. i fixed it by copying only the alive microbes to the front with a write index, keeping their order, then nulling the freed cells at the end and setting count to the new number. the test checks this by making sure the survivor ends up at index 0 and get(1) is null.

## AI use

I used Gemini, Claude and GPT while doing this assignment to understand some of the rules in the spec and to debug parts of Microbe, PetriDish, Main and PetriTests. I still had to compile it, run the tests and fix the mistakes that came up.
