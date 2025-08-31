# Define the Java compiler and flags
JC = javac
JFLAGS = -cp .:src/gate-library.jar:src/jee-library.jar

# Define all Java source files to be compiled
JAVA_FILES = \
    Main.java \
    src/com/Question.java \
    src/com/factory/Exam.java \
    src/com/factory/GATEExam.java \
    src/com/factory/JEEExam.java \
    src/com/gate/library/GATE_essay_eval.java \
    src/com/gate/library/GATE_fillin_eval.java \
    src/com/gate/library/GATE_mcq_eval.java \
    src/com/gate/library/GATE_truefalse_eval.java \
    src/com/jee/library/JEE_essay_eval.java \
    src/com/jee/library/JEE_fillin_eval.java \
    src/com/jee/library/JEE_mcq_eval.java \
    src/com/jee/library/JEE_truefalse_eval.java

# The default target is compile
default: compile

# Target to compile all Java files
compile:
	@echo "Compiling all Java source files..."
	$(JC) $(JFLAGS) $(JAVA_FILES)

# Target to run the main class
run: compile
	@echo "Running the Main class..."
	java -cp .:src:src/gate-library.jar:src/jee-library.jar Main

# Target to clean up all generated .class files
clean:
	@echo "Cleaning up generated .class files..."
	rm -f $(subst .java,.class, $(JAVA_FILES))
	@echo "Cleanup complete."