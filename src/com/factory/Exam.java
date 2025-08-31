package src.com.factory;

import src.com.Question;

public abstract class Exam {
    public abstract Question createQuestion(String questionType);
}
