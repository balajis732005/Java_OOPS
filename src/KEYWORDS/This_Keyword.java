package KEYWORDS;
/*
THIS KEYWORD -> It is used to assign the variables in th class with same name of that variables form outside of class
 */
class Forthis {
    char gender;
    int num;
    void assign(char gender,int num) {
        gender=gender;
        num=num;
    }
    void assignwiththis(char gender,int num) {
        this.gender = gender;
        this.num  = num;
    }
}

public class This_Keyword {
    public static void main(String[] args) {
        Forthis f = new Forthis();
        f.assign('M',20);
        System.out.println("WITHOUT THIS KEYWORD : ");
        System.out.println(f.gender);
        System.out.println(f.num);

        System.out.println("WITH THIS KEYWORD : ");
        f.assignwiththis('F',23);
        System.out.println(f.gender);
        System.out.println(f.num);
    }
}
