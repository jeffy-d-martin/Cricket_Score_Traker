package Cricket;

import java.util.Scanner;
import java.util.Random;
class information{
    public static String Batting;
    public static String Balling;
    public static String bat_ball;
    public static int innings = 1;
    public static int over;
    public static int target;
    public static String [] player_name = new String[22];
    public static int [] player_run = new int[22];
    public static int [] player_faced_ball = new int[22];
    public static int number_of_player = 0;
    public static int total_player_team_1 = 0;
    public static int total_player_team_2 = 0;
    public static int total_player = 0;
    public static int first_innings_run = 0;
    public static int first_innings_wicket = 0;
    public static int second_innings_run = 0;
    public static int second_innings_wicket = 0;

}
class Toss extends information {
    Scanner scan = new Scanner(System.in);
    Random random = new Random();
    public void headOrTail(String team_1 , String team_2){
        while(true){
            int opponent_toss = random.nextInt(100);
            System.out.print(team_1+" Choose To \"Head\" or \"Tail\" : ");
            String toss = scan.next().toUpperCase();
            System.out.println();
            if(toss.equals("HEAD") || toss.equals("TAIL")){
                if(toss.equals("HEAD") && opponent_toss<= 50){
                    System.out.println(team_1+" Won The Toss !!!");
                    while(true) {
                        System.out.print(team_1 + " Choose to \"Bat\" or \"Ball\" :");
                        bat_ball = scan.next();
                        String temp = bat_ball.toUpperCase();
                        if (temp.equals("BAT") || temp.equals("BALL")) {
                            if (temp.equals("BAT")) {
                                Batting = team_1;
                                Balling = team_2;
                                break;
                            } else {
                                Batting = team_2;
                                Balling = team_1;
                                break;
                            }
                        } else {
                            System.out.println();
                            System.out.println("Invalid Choice Please Enter \"Bat\" or \"Ball\" ");
                            System.out.println();
                        }
                    }
                    System.out.println();
                    System.out.println("                   "+team_1+" Won the Toss !!!  And Elected to "+bat_ball+" First");
                    System.out.println();
                    break;
                } else if (toss.equals("TAIL") && opponent_toss <= 70) {
                    System.out.println(team_1+" Won The Toss !!!");
                    while(true) {
                        System.out.print(team_1 + " Choose to \"Bat\" or \"Ball\" :");
                        bat_ball = scan.next();
                        String temp = bat_ball.toUpperCase();
                        if (temp.equals("BAT") || temp.equals("BALL")) {
                            if (temp.equals("BAT")) {
                                Batting = team_1;
                                Balling = team_2;
                                break;
                            } else {
                                Batting = team_2;
                                Balling = team_1;
                                break;
                            }
                        } else {
                            System.out.println();
                            System.out.println("          Invaild Choice Please Enter \"Bat\" or \"Ball\" ");
                            System.out.println();
                        }
                    }
                    System.out.println();
                    System.out.println("                   "+team_1+" Won the Toss !!! And  Elected to "+bat_ball+" First");
                    System.out.println();
                    break;
                } else {
                    System.out.println(team_2+" Won The Toss !!!");
                    int opponent_bat_ball = random.nextInt(100);
                    if (opponent_bat_ball%2==0) {
                        Batting = team_2;
                        Balling = team_1;
                        System.out.println();
                        System.out.println("                   "+team_2+" Won the Toss !!! And  Elected to Bat First");
                        System.out.println();
                        break;
                    } else {
                        Batting = team_1;
                        Balling = team_2;
                        System.out.println();
                        System.out.println("                   "+team_2+" Won the Toss !!! And  Elected to Ball First");
                        System.out.println();
                        break;
                    }
                }
            }
            else{
                System.out.println();
                System.out.println("Invaild Choice !!! Please Enter \"Head\" or \"Tail\"");
                System.out.println();
            }
        }
    }
}

class innings extends information{
    Scanner scan = new Scanner(System.in);
    public void match(){
        System.out.print("Enter the Number of the Overs : ");
        information.over = scan.nextInt();
        int postion_of_player = 0;
        while(information.innings <= 2){
            int temp_ball = 0;
            int total_run = 0;
            int wicket = 0;
            String player_1;
            int player_1_run = 0;
            int player_1_ball = 0;
            String player_2;
            int player_2_run = 0;
            int player_2_ball = 0;
            int postion = 0;
            System.out.println();
            System.out.println(Batting+" Batting : ");
            System.out.println();
            System.out.print("Enter the Player 1 : ");
            scan.nextLine();
            total_player++;
            player_1 = scan.nextLine();
            System.out.print("Enter the player 2 : ");
            player_2 = scan.nextLine();
            total_player++;
            System.out.println();
            for(int i = 1  ; i <= information.over * 6 ; i++ ){
                String run;
                System.out.print("Enter The Run In "+(temp_ball/6)+"."+(temp_ball%6+1)+" :");
                run = scan.next();
                if(run.matches("\\d+")){
                    total_run+=Integer.parseInt(run);
                    temp_ball++;
                    if(postion == 0){
                        player_1_ball++;
                    } else {
                        player_2_ball++;
                    }
                    if(i%6 == 0){
                        int temp_run = Integer.parseInt(run);
                        if(temp_run%2==0){
                            if(postion == 0){
                                player_1_run += temp_run;
                            } else {
                                player_2_run += temp_run;
                            }
                            postion = 1-postion;
                        }else{
                            if(postion == 0){
                                player_1_run += temp_run;
                            } else {
                                player_2_run += temp_run;
                            }
                        }
                    }
                    else if(postion == 0 ){
                        int temp_run = Integer.parseInt(run);
                        player_1_run +=temp_run;
                        postion = (temp_run%2 == 1)? 1-postion :postion;
                    }
                    else{
                        int temp_run = Integer.parseInt(run);
                        player_2_run +=temp_run;
                        postion = (temp_run%2 == 1)? 1-postion :postion;
                    }
                }
                else if(run.equals("W") || run.equals("w")){
                    if(postion==0){
                        player_1_ball++;
                        total_player++;
                        player_name[postion_of_player] = player_1;
                        player_faced_ball[postion_of_player] = player_1_ball;
                        player_run[postion_of_player++] = player_1_run;
                        scan.nextLine();
                        System.out.println();
                        System.out.print("Enter the player : ");
                        player_1 = scan.nextLine();
                        System.out.println();
                        player_1_run = 0;
                        player_1_ball = 0;
                    }
                    else{
                        player_2_ball++;
                        total_player++;
                        player_name[postion_of_player] = player_2;
                        player_faced_ball[postion_of_player] = player_2_ball;
                        player_run[postion_of_player++] = player_2_run;
                        scan.nextLine();
                        System.out.print("Enter the player : ");
                        player_2 = scan.nextLine();
                        player_2_run = 0;
                        player_2_ball = 0;
                    }
                    wicket++;
                    temp_ball++;
                }
                else if(run.contains("NB")){
                    String part = run.replace("NB","");
                    total_run += Integer.parseInt(part);
                    --i;
                    if(postion == 0 ){
                        int temp_run = Integer.parseInt(part);
                        player_1_run +=temp_run;
                        postion = (temp_run%2 == 1)? 1-postion :postion;
                    }
                    else{
                        int temp_run = Integer.parseInt(part);
                        player_2_run +=temp_run;
                        postion = (temp_run%2 == 1)? 1-postion :postion;
                    }
                }
                else if(run.contains("WB")){
                    String part = run.replace("WB","");
                    total_run += Integer.parseInt(part);
                    --i;
                }
                else if(run.contains("LB")){
                    String part = run.replace("LB","");
                    total_run += Integer.parseInt(part);
                    temp_ball++;
                    if(postion == 0 ){
                        int temp_run = Integer.parseInt(part);
                        player_1_ball++;
                        postion = (temp_run%2 == 1)? 1-postion :postion;
                    }
                    else{
                        int temp_run = Integer.parseInt(part);
                        player_2_ball++;
                        postion = (temp_run%2 == 1)? 1-postion :postion;
                    }

                }else{
                    System.out.println("Invaild Choice !!!");
                    --i;
                }
                if(temp_ball % 6 == 0 && run.equals("w")){
                    postion =1 - postion ;
                }
                if(innings == 2 && total_run>=target){
                    System.out.println();
                    System.out.println("~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~");
                    System.out.println("                                               "+Batting+" Won by "+(10-wicket)+ " Wickets");
                    System.out.println("~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~");
                    System.out.println();
                    break;
                }
            }

            player_name[postion_of_player] = player_1;
            player_faced_ball[postion_of_player] = player_1_ball;
            player_run[postion_of_player++] = player_1_run;
            player_name[postion_of_player] = player_2;
            player_faced_ball[postion_of_player] = player_2_ball;
            player_run[postion_of_player++] = player_2_run;

            number_of_player = postion_of_player;
            if(innings == 2 && total_run < target-1){
                System.out.println();
                System.out.println("~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~");
                System.out.println("                                                  "+Balling+" Won by "+(target - 1 - total_run)+ " Runs");
                System.out.println("~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~");
                System.out.println();
            }
            if(innings == 2 && total_run == target-1){
                System.out.println();
                System.out.println("~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~");
                System.out.println("                                                                    The Match Has Been Draw !!!");
                System.out.println("~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~");
                System.out.println();
            }
            if(innings == 1){
                total_player_team_1 = total_player;
            }
            System.out.println();
            if(innings == 1){
                System.out.println("               "+Batting+" has Scored "+total_run+" runs With "+wicket+" Wickets");
            }
            System.out.println();
            target = total_run+1;
            if(innings == 1){
                first_innings_run = total_run;
                first_innings_wicket = wicket;
            }
            if(innings == 2){
                second_innings_run = total_run;
                second_innings_wicket = wicket;
            }
            String temp_team_change = information.Batting;
            information.Batting = information.Balling;
            information.Balling = temp_team_change;
            information.innings++;
        }
    }
}
class Display extends information{
    public static float strike_rate(int a , int b){
        return (float)a/b * 100;
    }
    public void display_batting(){
        System.out.println();
        System.out.println(" PLAYER NAME                                                PLAYER RUN                           BALLS         STRIKE RAKE");
        System.out.println("~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~");
        for(int i = 0 ; i < total_player_team_1 ; i ++){
            System.out.println();
            System.out.println("  "+information.player_name[i]+"                                                    "+information.player_run[i]+"                                "+information.player_faced_ball[i]+"                "+strike_rate(information.player_run[i],information.player_faced_ball[i]));
            System.out.println();
        }
        System.out.println("~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~");
        System.out.println("                                                                                          "+information.Batting+"   "+first_innings_run+"-"+first_innings_wicket);
    }
    public void display_balling(){
        System.out.println();
        System.out.println(" PLAYER NAME                                                PLAYER RUN                           BALLS         STRIKE RAKE");
        System.out.println("~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~");
        for(int i = total_player_team_1 ; i < total_player ; i ++){
            System.out.println();
            System.out.println("  "+information.player_name[i]+"                                                    "+information.player_run[i]+"                                "+information.player_faced_ball[i]+"                "+strike_rate(information.player_run[i],information.player_faced_ball[i]));
            System.out.println();
        }
        System.out.println("~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~*~*~~*~*~*~~*~*~*~~*~*~*~");
        System.out.println("                                                                                          "+information.Balling+"   "+second_innings_run+"-"+second_innings_wicket);
    }
}
class Main{
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Toss toss = new Toss();
        information info = new information();
        Random random = new Random();
        System.out.println("~*~*~*~*~*~*~*~*~*~*~*~*~*~* Cricket Score Tracker *~*~*~*~*~*~*~*~*~*~*~*~*~*~*");
        System.out.println();
        System.out.print("  Enter the Team 1 : ");
        String team_1 = scan.nextLine();
        System.out.print("  Enter the Team 2 : ");
        String team_2 = scan.nextLine();
        System.out.println();
        toss.headOrTail(team_1,team_2);
        innings part = new innings();
        part.match();
        System.out.println();
        Display display = new Display();
        System.out.println("                                                          SCORECARD                        ");
        display.display_batting();
        System.out.println();
        display.display_balling();
    }
}