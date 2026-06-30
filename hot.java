import java.util.Random;
import java.util.Scanner;

class hot{

    public static String user(){
        Scanner sc = new Scanner(System.in);
        String str;

        System.out.println("Who are you?");
        str = sc.nextLine();
        System.out.println("Hello, " + str + "!");

        return str;
    }

    public static void main(String args[]){
        Random rand = new Random();
        int cnt = 0;
        String username = user();

        System.out.println("Tossing a coin...");

        for(int i=0 ; i<3 ; i++){
            int result = rand.nextInt(2);

            System.out.print("Round " + (i+1) + ": ");
            if(result == 1){
                System.out.print("Heads\n");
                cnt++;
            }
            else System.out.print("Tails\n");
        }

        System.out.println("Heads: " + cnt + ", Tails: " + (3-cnt));
        if (cnt>1) System.out.println(username + " won!");
        else System.out.println(username + " lose");
    }
}