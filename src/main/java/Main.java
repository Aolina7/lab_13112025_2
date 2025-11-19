import model.User;
import service.InputUser;
import service.Program;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        InputUser inputUser = new InputUser(); //создаём класс InputUser
        User user = inputUser.checkUser(); //

        if (user == null) {
            System.out.println("Программа завершена!");
        } else {
            user.getUserName();
            Program program = new Program();
            program.doProgram(user);
        }

        //Способ "достать" имя пользователся
    }
}