public class Gamer {
    String full_name;
    int score;
    int heart=3;
    Gamer(String full_name){
        this.full_name=full_name;
        System.out.println(full_name+" xos geldin!");
    }
    void setScore(int score){
        this.score=score;
        System.out.println("Tebrikler "+full_name+" Xaliniz ugurla yenilendi!");
    }
    void setHeart(int heart){
        this.heart=heart;
        System.out.println("Tebrikler "+full_name+" Caniniz ugurla yenilendi!");
    }
    void gameEnd(String message){
        System.out.println("--------------------------------------------\n"+message+", "+full_name+
                " Oyunu bitirdiniz!" +
                "\nXaliniz: "+this.score+
                "\nCaniniz: "+this.heart+
                "\n--------------------------------------------");
    }
    void correctAnswer(int score){
        System.out.println("Tebrikler,"+full_name+" dogru cavab verdiniz!");
        this.score+=score;
    }
    void wrongAnswer(){
        System.out.println("Teessuf ki,yalnis cavab verdiniz!");
        this.heart--;
        if(this.heart==0)this.gameEnd("Teessuf");
    }
}
