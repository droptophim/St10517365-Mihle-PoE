import java.util.Scanner;

public class Main {


    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);
        String username;
        Boolean usernameValid=false;
        String password;
        String cellphonenumber;
        Boolean cellphonenumberValid=false;

        System.out.println("please enter a username (username contains an underscore and is no nore than five characters long)");
        username = scanner.nextLine();
        if (username.length()<=5&&username.contains("_")){
            System.out.println("username succesfully captured");

        } else{
            System.out.println("username invalid");
        }

        System.out.println("please enter a password(at least eight charcters long, contains a capital letter, contains a number, contains a special character");
        password = scanner.nextLine();
        if (passwordValid(password)){
            System.out.println("password succesfully captured");
        } else{
            System.out.println("password invalid");
        }

        System.out.println("please enter a cellphonenumber(contains international country code followed by the number,which is no more than 10 charcters long");
        cellphonenumber = scanner.nextLine();
        if (cellphonenumber.startsWith("+27")&&cellphonenumber.length()<=13){
            System.out.println("cellphonenumber succesfully captured");

        } else{
            System.out.println("cellphonenumber invalid");

        }
    }

    public static boolean passwordValid(String password){
        if (password.length()<8){
            return false;
        }

        Boolean uppercase=false;
        Boolean number=false;
        Boolean specialCharacter=false;

        for (char prog:password.toCharArray()) {
            if (Character.isDigit(prog)){
                number=true;

            } else if (Character.isUpperCase(prog)){
                uppercase=true;

            }
        }

        return number&&uppercase;



    }
}
