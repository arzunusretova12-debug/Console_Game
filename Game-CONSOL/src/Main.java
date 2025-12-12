import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    final static Scanner input=new Scanner(System.in);
    static boolean status=false;
    static int index=0;
    static Gamer user;
final static Question[]questions={new Question("2+2=?","3","2","4","4",1),
new Question("4-2=?","3","2","4","2",1),
new Question("2*3=?","6","7","4","6",2),
new Question("12:3=?","3","7","4","4",2),
new Question("2*(2+2)=?","3","8","4","8",3)};
    public static void main(String[] args) {
        System.out.println("Sual cavab oyununa xosh gelmisiniz!");
        menu();

    }
    public static void menu(){
        System.out.println("***********************\n" +
                "1-Daxil ol" +
                "\n2-Oyuna basla" +
                "\n0-Cixis\n***********************\n" +
                "Secim et:" );
        int menu=input.nextInt();
        input.nextLine();
        switch(menu){
            case 1:{
                login();
            break;}
            case 2:{
                startGame();
                break;}
            default:{
                exist();
                }
        }

    }
    static void clear(){
        System.out.println("***********************");
    }
    static void login(){
        clear();
        status=true;
        System.out.println("Zehmet olmasa tam adinizi daxil edin:");
        String full_name=input.nextLine();
         user = new Gamer(full_name);
        clear();
        menu();}
    static void startGame(){
        clear();
        if(status){
        if(index<questions.length){
        questions[index].show(index+1);
        System.out.println("Cavabiniz: ");
        String answer = input.nextLine();
        if(questions[index].isTrue(answer)) {
            user.correctAnswer(questions[index].score);
            index++;
            startGame();
        }
        else {
            user.wrongAnswer();

            if(user.heart>0)
           startGame();
               }}
        else{
            if(user.heart!=0)
                user.gameEnd("Tebrikler");
        }}
        else {
            System.out.println("Zehmet olmasa,sisteme daxil olun");
            login();
        }

    }
    static void exist(){
        clear();
        System.out.println("Cixis etmek isteyirsiz?(y-Yes/n-No):");
        char status=input.next().charAt(0);
        if(status=='y') System.out.println("Cixis etdiniz!");
        else if(status=='n')menu();
    }
}