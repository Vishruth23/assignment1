// filepath: Main.java
import src.com.Question;
import src.com.factory.Exam;
import src.com.factory.GATEExam;
import src.com.factory.JEEExam;

public class Main {
    public static void main(String[] args) {
        Exam gateExam = new GATEExam();
        Exam jeeExam = new JEEExam();

        // GATE Questions
        Question gateMCQ = gateExam.createQuestion("mcq");
        gateMCQ.evaluate("Sample GATE MCQ Response");

        Question gateFillin = gateExam.createQuestion("fillin");
        gateFillin.evaluate("Sample GATE Fill-in Response");

        Question gateTrueFalse = gateExam.createQuestion("truefalse");
        gateTrueFalse.evaluate("Sample GATE True/False Response");

        Question gateEssay = gateExam.createQuestion("essay");
        gateEssay.evaluate("Sample GATE Essay Response");

        // JEE Questions
        Question jeeMCQ = jeeExam.createQuestion("mcq");
        jeeMCQ.evaluate("Sample JEE MCQ Response");

        Question jeeFillin = jeeExam.createQuestion("fillin");
        jeeFillin.evaluate("Sample JEE Fill-in Response");

        Question jeeTrueFalse = jeeExam.createQuestion("truefalse");
        jeeTrueFalse.evaluate("Sample JEE True/False Response");

        Question jeeEssay = jeeExam.createQuestion("essay");
        jeeEssay.evaluate("Sample JEE Essay Response");
    }
}