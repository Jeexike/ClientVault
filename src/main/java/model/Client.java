package model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Client implements Serializable {

    private int id;
    private String name;
    private String sex;
    private int age;
    private int aov;

    public static boolean isValidName(String name) {
        return name == null || !name.matches("^[a-zA-Zа-яА-Я\\s]+$");
    }

    public static boolean isValidSex(String sex) {
        return sex == null || (!sex.equals("м") && !sex.equals("ж"));
    }

    public static boolean isValidAge(int age) {
        return age < 0 || age > 150;
    }

    public static boolean isValidAov(int aov) {
        return aov < 0;
    }
}
