package src.com.factory;

import src.com.Question;
import src.com.gate.library.GATE_essay_eval;
import src.com.gate.library.GATE_fillin_eval;
import src.com.gate.library.GATE_mcq_eval;
import src.com.gate.library.GATE_truefalse_eval;

public class GATEExam extends Exam {
    @Override
    public Question createQuestion(String questionType) {
        if (questionType.equalsIgnoreCase("mcq")) {
            return new GATE_mcq_eval();
        } else if (questionType.equalsIgnoreCase("fillin")) {
            return new GATE_fillin_eval();
        } else if (questionType.equalsIgnoreCase("truefalse")) {
            return new GATE_truefalse_eval();
        } else if (questionType.equalsIgnoreCase("essay")) {
            return new GATE_essay_eval();
        }
        return null;
    }
}