package service;
import model.User;
import java.util.Scanner;


public class InputUser {

    public User checkUser() {
//        Scanner scanner = new Scanner(System.in);
//        String login = scanner.nextLine();
//        User[] users = User.getAll();
//        for (int i = 0; i < users.length; i++) {
//            if (login == users[i].getUserName()) {
//                String password = scanner.nextLine();
//                if (password == users[i].getPassword()) {
//                    return users[i];
//                } else {
//                    return null;
//                }
//            } else if (login == "exit"){
//                return null;
//            } else {
//                return null;
//            }
//        }
//        //1. Ввод логина (exit - отказ от ввода)
//        //2. Ввод пароля
//        //3. Проверка логина и пароля по "базе данных" - массив User[]
//        //4. Если нашли в массиве пользователя с указанным логином и паролем, то возвращаем его, иначе return null
//        return null;
        System.out.println("Введите логин: ");
        Scanner scanner1 = new Scanner(System.in);
        String login = scanner1.nextLine();
        if (login.equals("exit")) {
            return null;
        }

        System.out.println("Введите пароль: ");
        Scanner scanner2 = new Scanner(System.in);
        String password = scanner2.nextLine();
        if (password.equals("exit")) {
            return null;
        }

//        User user = new User(login, password, "0");
        User[] users = User.getAll();
        for (User x : users) {
            if ((x.getUserName().equals(login)) && (x.getPassword().equals(password))) {
                return x;
            }
        }
        return null;
    }

}
