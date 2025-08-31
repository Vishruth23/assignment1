package src.com.gate.library;

import src.com.Question;

public class GATE_essay_eval implements Question{
    public void evaluate(String response){
        System.out.println("Evaluated " + response + " as per GATE Essay question");
    }
    
};

