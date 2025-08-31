package src.com.jee.library;
import src.com.Question;
public class JEE_truefalse_eval implements Question{
    public void evaluate(String response){
        System.out.println("Evaluated " + response + " as per JEE TrueFalse question");
    }
    
}
