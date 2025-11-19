package model;

public class User {
    private String userName;
    private String password;
    private String role;

    //Определяем конструктор
    public User(String userName, String password, String role) {
        this.userName = userName;
        this.password = password;
        this.role = role;
    }

    //стандартный геттер get имя атрибута с заглавной буквы: из-за private не видно свойства user, а геттер возвращает эти свойства
    public String getUserName() {
        return userName;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    //Заполнить и вернуть всех пользователей (3 - 4 штуки)
    public static User[] getAll() {
       return new User[]{
                new User("Олина", "alina3008", "USER"),
                new User("Акакий", "shinelGogol", "USER"),
                new User("Екатерина", "government1234", "ADMIN"),
                new User("Шура", "tuda1.suda7", "USER")
        };
    }
}
