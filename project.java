package codingal.SecondSetOfClasses.PracticeClassFour;

class kettle {
    void boilWater(){
        System.out.println("Water is warm");
        System.out.println("...");
        System.out.println("...");
        System.out.println("...");
        System.out.println("Water is boiling");
    }
}
class Main{
    public static void main(String[] args) {
        kettle obj = new kettle();
        obj.boilWater();
    }
}
