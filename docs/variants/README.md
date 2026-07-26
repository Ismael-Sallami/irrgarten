# Variants

Alternative builds of the same project, kept while revising for the second-term exam. They
are **not** design alternatives and none of them supersedes `src/`. Each one changes a
single thing, so I could practise the kind of change the exam asks for.

| Folder | What it changes |
| --- | --- |
| `java-11-baseline/` | The plain build with both the libraries and the sources on Java 11. The starting point for the other two |
| `scripted-moves/` | Spawns the player next to a monster instead of at a random cell, so a fight starts on turn one and I did not have to walk there to test combat |
| `super-player/` | A player with inflated stats, to reach the end of a run quickly and check the win path |

Each folder holds `java/` and `ruby/` with the sources only. Build output, NetBeans project
files and generated documentation were removed.

None of them is wired into the `Makefile`. To run one, point `javac` at its `java/` folder
instead of `src/java`.

@author Ismael Sallami Moreno
