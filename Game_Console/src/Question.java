public class Question {
    String text;
    String variantA;
    String variantB;
    String variantC;
    private String correctAnswer;
    int score;
    Question(String text,String variantA,String variantB,String variantC,String correctAnswer,int score){
        this.text=text;
        this.variantA=variantA;
        this.variantB=variantB;
        this.variantC=variantC;
        this.correctAnswer=correctAnswer;
        this.score=score;
    }
    void show(int no){
        System.out.println("--------------------------------\n" +
                "sual"+no+"\n"+
                text+"\n" +
                "A)"+variantA+"\n" +
                "B)"+variantB+"\n" +
                "C)"+variantC+"\n--------------------------------");
    }
    boolean isTrue(String answer){
        return answer.equals(this.correctAnswer);}
}
