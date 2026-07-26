# Irrgarten — build and run.
#
# The Java side is plain JDK: no external jars, no build tool. The Ruby side
# runs straight from source.
#
# @author Ismael Sallami Moreno

JAVA_SRC  = $(shell find src/java -name '*.java')
BUILD_DIR = build/classes
RUBY_DIR  = src/ruby/irrgarten
DOC_DIR   = build/javadoc

.PHONY: all build-java run-java test-java run-ruby docs-java clean

all: build-java

# Compile every Java source into build/classes.
build-java:
	@mkdir -p $(BUILD_DIR)
	javac -encoding UTF-8 -d $(BUILD_DIR) $(JAVA_SRC)

# Start the game. Main.java wires the Swing UI, so this opens a window.
run-java: build-java
	java -cp $(BUILD_DIR) irrgarten.Main

# Checks written for practical 1. They print to stdout, no assertions.
# TestP2.java is commented out in the source and does not compile into a class.
test-java: build-java
	java -cp $(BUILD_DIR) irrgarten.TestP1

# Start the Ruby game. It uses the text UI and needs a real terminal,
# because it reads single keypresses with io/console.
run-ruby:
	cd $(RUBY_DIR) && ruby main.rb

# Rebuild the API documentation.
docs-java:
	@mkdir -p $(DOC_DIR)
	javadoc -encoding UTF-8 -d $(DOC_DIR) -sourcepath src/java -subpackages irrgarten

clean:
	rm -rf build
