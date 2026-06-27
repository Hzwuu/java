package day2;

public class 街头霸王 {
     static void main() {
        int attack=220;
        double skill=1.2;
        int defense1=80;
        double blood1=1223.3;
        double att=attack-defense1;
        blood1=blood1-att;
        System.out.println(blood1);
        double SkillAttack=attack*skill-defense1;
        blood1=blood1-SkillAttack;
        System.out.println(blood1);
    }
}
