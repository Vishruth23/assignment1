package src.com.factory;

import src.com.Question;
import src.com.jee.library.JEE_essay_eval;
import src.com.jee.library.JEE_fillin_eval;
import src.com.jee.library.JEE_mcq_eval;
import src.com.jee.library.JEE_truefalse_eval;

public class JEEExam extends Exam {
    @Override
    public Question createQuestion(String questionType) {
        if (questionType.equalsIgnoreCase("mcq")) {
            return new JEE_mcq_eval();
        } else if (questionType.equalsIgnoreCase("fillin")) {
            return new JEE_fillin_eval();
        } else if (questionType.equalsIgnoreCase("truefalse")) {
            return new JEE_truefalse_eval();
        } else if (questionType.equalsIgnoreCase("essay")) {
            return new JEE_essay_eval();
        }
        return null;
    }
}