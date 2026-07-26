#!/usr/bin/env python3
"""Pull the Java and Ruby out of the theory write-ups into standalone files.

The three problem sets and the two slide-exercise documents keep their code in
lstlisting blocks next to the statement. That is fine to read and useless to
compile, so this writes each block out as a file under src/exercises/, grouped
by document and named after the exercise it answers.

Blocks commented out in the source are skipped, which is why the file count
is lower than a plain grep for \\begin{lstlisting}.

Usage:  python3 tools/extract-from-latex.py [latex-dir] [out-dir]

@author Ismael Sallami Moreno
"""

import pathlib
import re
import sys
import textwrap
import unicodedata

LATEX_DIR = pathlib.Path(sys.argv[1] if len(sys.argv) > 1 else "docs/latex")
OUT_DIR = pathlib.Path(sys.argv[2] if len(sys.argv) > 2 else "src/exercises")

# Output folder per source document.
GROUPS = {
    "relacion-1.tex": "problem-set-1",
    "relacion-2.tex": "problem-set-2",
    "relacion-3.tex": "problem-set-3",
    "visibilidad.tex": "visibility",
    "herencia.tex": "inheritance",
}

BEGIN = re.compile(r"\s*\\begin\{lstlisting\}(\[.*)?$")
END = re.compile(r"\s*\\end\{lstlisting\}")
HEADING = re.compile(r"\s*\\(?:sub)*section\*?\{(.+?)\}")
EXERCISE = re.compile(r"Ejercicio\s+([\d.]+)", re.IGNORECASE)
LANGUAGE = re.compile(r"language\s*=\s*([A-Za-z+]+)")
# The documents pick the language through the listing style:
# style=customjava, style=customrb, style=customruby.
STYLE = re.compile(r"style\s*=\s*custom(java|rb|ruby)", re.IGNORECASE)

# Ruby has no braces and no semicolons at end of line; Java has both.
RUBY_HINTS = re.compile(r"^\s*(def |class \w+ <|end\s*$|attr_|puts |require)", re.MULTILINE)


def guess_extension(code: str, declared: str) -> str:
    if declared == "java":
        return ".java"
    if declared == "ruby":
        return ".rb"
    if RUBY_HINTS.search(code) and "public " not in code and ";" not in code:
        return ".rb"
    return ".java"


def slug(text: str) -> str:
    text = re.sub(r"\\[a-zA-Z]+\s*", " ", text)
    text = unicodedata.normalize("NFKD", text).encode("ascii", "ignore").decode()
    text = re.sub(r"[^a-zA-Z0-9]+", "-", text).strip("-").lower()
    return text[:50] or "listing"


def extract(path: pathlib.Path, group: str) -> int:
    lines = path.read_text(encoding="utf-8", errors="replace").splitlines()
    heading = exercise = ""
    counters: dict[str, int] = {}
    written = 0

    i = 0
    while i < len(lines):
        line = lines[i]

        if m := HEADING.match(line):
            heading = m.group(1)
            if em := EXERCISE.search(heading):
                exercise = em.group(1)
        elif em := EXERCISE.search(line):
            exercise = em.group(1)

        if m := BEGIN.match(line):
            options = m.group(1) or ""
            body, i = [], i + 1
            while i < len(lines) and not END.match(lines[i]):
                body.append(lines[i])
                i += 1

            # The listing is indented to sit on the page; that is layout.
            code = textwrap.dedent("\n".join(body)).strip("\n")
            if code:
                declared = ((lm := LANGUAGE.search(options)) and lm.group(1).lower()
                            or (sm := STYLE.search(options)) and sm.group(1).lower() or "")
                declared = {"rb": "ruby"}.get(declared, declared)
                base = f"exercise-{exercise}" if exercise else slug(heading) or "listing"
                counters[base] = counters.get(base, 0) + 1
                name = base if counters[base] == 1 else f"{base}-{counters[base]}"

                folder = OUT_DIR / group
                folder.mkdir(parents=True, exist_ok=True)
                header = (
                    f"// Extracted from the LaTeX write-up.\n"
                    f"// Source: docs/latex/{path.name}"
                    + (f" — {heading}" if heading else "")
                    + "\n// Regenerate with: python3 tools/extract-from-latex.py\n\n"
                )
                extension = guess_extension(code, declared)
                if extension == ".rb":
                    header = header.replace("//", "#")
                (folder / f"{name}{extension}").write_text(header + code + "\n", encoding="utf-8")
                written += 1
        i += 1
    return written


def main() -> None:
    total = 0
    for filename, group in GROUPS.items():
        path = LATEX_DIR / filename
        if not path.exists():
            print(f"skip: {path} not found")
            continue
        n = extract(path, group)
        print(f"{path.name}: {n} blocks")
        total += n
    print(f"total: {total} files written under {OUT_DIR}/")


if __name__ == "__main__":
    main()
