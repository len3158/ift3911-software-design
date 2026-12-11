# IFT3911 Software Design: Travel Reservation System & Statecharts

Team assignments for **IFT3911 – Analyse et conception des logiciels** (Université de Montréal, winter 2020), by Lenny Siemeni, Mehran Asadi and Gabriel To.
The work is mostly **UML modelling** (use cases, domain model, sequence, state and package diagrams, OCL constraints), plus design metrics and two executable behavioural models. The reports are in French.

## Assignment 1: Reservation system for a transport company

We designed a booking system that sells seats across three kinds of transport: **airlines** (flights, seats by class), **railways** (train lines, cars) and **cruise lines** (ships, cabins), for both client and admin users.

- **Domain analysis:** use cases and scenarios, conceptual class diagram, activity/state diagram for a seat, package diagram.
- **Software design:** design class diagram, sequence diagrams (check availability, plan a flight itinerary, book a cabin, pay for a seat), and a controller layer (`controleurReservation`, `controlleurItineraire`, …).
- **OCL constraints** ([`Devoir1/rapport/ContrainteOCL.txt`](Devoir1/rapport/ContrainteOCL.txt)), for example: airport codes are 3 unique letters, and departure ≠ arrival.
- Java code generated from the model in Visual Paradigm: [`Devoir1/Code Generate/`](Devoir1/Code%20Generate).

Report: open [`Devoir1/rapport/rapport.html`](Devoir1/rapport/rapport.html). The Visual Paradigm project is `Devoir1/SystemReservation.vpp`.

## Assignment 2: Design review and executable models

1. **Design revision** (`Devoir2/Revision System Reservation/`): we reworked the Assignment 1 design for reuse, and measured each package's **instability** `I = Ce / (Ca + Ce)` and **abstraction** `A = Na / Nc` to place it on the main sequence (`graphe_IA.png`). We also split the class diagram into controller, vehicles, payment and itinerary views.
2. **Microwave statechart** (`Devoir2/Microwave/`): a microwave oven (door, timer, power, cooking) modelled as a hierarchical **statechart** (`model/microwave.sct`), turned into a Java state machine and driven by a small Swing UI.
3. **Tunnel Petri net** (`Devoir2/Tunnel/`): a single-lane tunnel with traffic lights at both ends, modelled as a **Petri net** (`tunnel_best_version_corrige.xml`, PNML for the PIPE editor), with its coverability tree used to check safety (cars never enter from both sides at once).

Report: [`Devoir2/rapport.html`](Devoir2/rapport.html).

## Run the microwave demo

Requires Java 11+.

```bash
./run-microwave.sh
```

This compiles `Devoir2/Microwave/src` and opens the Swing window: open and close the door, set the time, and start cooking.

## Known issues (left as-is)

- **`Devoir1/Code Generate/` does not compile** (8 errors). It's the class skeleton Visual Paradigm exported from the UML model (for example, a class named `Class` and missing types), and it was only ever meant as a design artefact.
- `Devoir2/Microwave` has two copies of the generated state machine: `src/microwave/microwave/` (hand-edited, used by the app) and `src-gen/` (raw generator output). They differ, and only `src/` is built.
- `Devoir2/Microwave/doc/` is generated Javadoc.

## 2026 cleanup

Migrated from Bitbucket with the commit history kept. I removed the instructor's assignment statements and solution PDFs from the history, along with IDE files, and added this README and the run script.
