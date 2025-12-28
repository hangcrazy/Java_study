class User {
    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }
}

public class test {
    static int testdata = 25;
    public static void main(String[] args) {
        System.out.println(test.testdata);
        test.testdata = 50;
        System.out.println(test.testdata);
        String username = "沉默王二";
        String password = "123456";
        User user1 = new User(username, password);
        User user2 = new User(username, password);

        // 获取用户凭据
        String[] credentials = getUserCredentials(user1);

        // 尝试修改从 getUserCredentials 返回的用户名和密码字符串
        credentials[0] = "陈清扬";
        credentials[1] = "612311";
        System.out.println("修改后的用户名: " + credentials[0]);
        System.out.println("修改后的密码: " + credentials[1]);

        // 输出原始 User 对象中的用户名和密码
        System.out.println("原始用户名: " + user1.getUsername());
        System.out.println("原始密码: " + user1.getPassword());

        String s1 = new String("二哥") + new String("三妹");
        String s2 = s1.intern();
        System.out.println(s1 == s2);

        // 编译期常量折叠，true
        System.out.println("小萝莉" == "小" + "萝莉");

        // 运行时拼接，false（a 和 b 不是编译期常量）
        String a = "小";
        String b = "萝莉";
        System.out.println("小萝莉" == a + b);

//       继承和多态
        Animal myAnimal = new Dog();
        myAnimal.makeSound(); // 输出 "Woof"
//        myAnimal.bark(); // 编译错误，Animal 类中没有 bark 方法

    }

    public static String[] getUserCredentials(User user) {
        String[] credentials = new String[2];
        credentials[0] = user.getUsername();
        credentials[1] = user.getPassword();
        return credentials;
    }
}