package SkillExchange;

import java.util.Scanner;

public class FinalFile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] users = new String[100];
        String[] teach = new String[1000];
        int teachCount =0, learnCount =0;
        String[] learn = new String[1000];
        int userCount = 0;
        int ch,j;
        String usr=null, pswd;
        boolean looggedIn = false;
        int k =1;
        System.out.println("Welcome to FAANG TECH Skill exchange Platform");
        boolean loginSuccess = false;
        String id = "";
        do{
            do {
                System.out.println("1. Register");
                System.out.println("2. Login");
                System.out.println("3. Exit");
                System.out.print("select your option(1-3):-");
                ch = sc.nextInt();
                if (ch < 1 || ch > 3)
                    System.out.println("Invalid Choice!please try again!");
            }while(ch < 1 || ch > 3);
            switch (ch) {
                case 1:
                    System.out.print("Enter Username(no Spaces allowed):-");
                    usr = sc.next();
                    int breakCh = 0;
                    for (int i = 1; i < userCount; i += 3)
                        if (usr.equals(users[i])) {
                            System.out.println("User Already Present, Please login!");
                            breakCh = 1;
                            break;
                        }
                    if (breakCh == 1)
                        break;
                    System.out.print("Enter Password(no Spaces allowed):-");
                    pswd = sc.next();
                    users[userCount++] = String.valueOf(k++);
                    users[userCount++] = usr;
                    users[userCount++] = pswd;
                    System.out.println("Successfully registered");
                    break;
                case 2:
                    System.out.print("Enter Username:-");
                    usr = sc.next();
                    System.out.print("Enter Password:-");
                    pswd = sc.next();
                    for (int i = 1; i < userCount; i += 3)
                        if (!(usr.equals(users[i]))) {
                            System.out.println("invalid Username!");
                        }
                    for (int i = 1; i < userCount; i += 3)
                        if (!(usr.equals(users[i]) && pswd.equals(users[i + 1]))) {
                            System.out.println("invalid password!");
                        }
                    for (int i = 1; i < userCount; i += 3)
                        if (usr.equals(users[i]) && pswd.equals(users[i + 1])) {
                            System.out.println("Successful Login!");
                            id = (users[i-1]);
                            loginSuccess = true;
                            looggedIn = true;
                            break;
                        }
                case 3:
                    System.exit(3);
            }
            while (looggedIn) {
                System.out.println("Welcome, " + usr);
                System.out.println("1. Add Skill to Teach");
                System.out.println("2. Add Skill to Learn");
                System.out.println("3. View My Skills");
                System.out.println("4. Logout");
                System.out.println("5. find Matches");
                System.out.print("Choose an option(1-4): ");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        sc.nextLine();
                        System.out.print("Enter skill to teach(enter 'exit' to stop):-  ");
                        int j1=0;
                        String s = " ";
                        do {
                            s = sc.nextLine();
                            if(!s.equals("exit"))
                            {
                                teach[teachCount++] = id;
                                teach[teachCount++] = s;
                            }
                            else
                                break;
                        }while(!(s.equals("exit")));
                        break;
                    case 2:
                        System.out.print("Enter skill to learn(enter 'exit' to stop):- ");
                        j1=0;
                        do {
                            String st = sc.next();
                            if(!(st.equals("exit"))){
                                learn[learnCount++] = id;
                                learn[learnCount++] = st;
                            }

                            else
                                break;
                        }while(!(sc.equals("exit")));
                        break;
                    case 3:
                        for(int i=1;i<teachCount;i+=2){
                            if(teach[i-1] == id)
                                System.out.print(teach[i] + " ");
                        }
                        break;
                    case 4:
                        looggedIn = false;
                        break;
                    case 5:
                        for(int i=1;i<learnCount;i+=2){
                            for( j=1;j<teachCount;j+=2){
                                if(learn[i].equals(teach[j]))
                                {
                                    System.out.println("Found a match!");
                                    System.out.println("You can learn "+learn[i] + " from user id: "+teach[i-1]);
                                }
                            }

                        }
                    default:
                        System.out.println("Invalid option.");
                }
            }
        } while (looggedIn!=true);
    }
}
