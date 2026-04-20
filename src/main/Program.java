package main;

public class Program {

    public static void main(String[] args) {
        Auto a1 = new Auto(); // semmi
        Auto a2 = new Auto(true); // csak üzemanyag
        Auto a3 = new Auto(true, true); // beindítva + üzemanyag
        System.out.println("-----------------");
        System.out.println("> Autó 1 állapota:");
        a1.allapot();
        System.out.println("-----------------");
        System.out.println("> Autó 2 állapota:");
        a2.allapot();
        a2.megy();
        a2.setBeindit(true);
        a2.megy();
        System.out.println("-----------------");
        System.out.println("> Autó 3 állapota:");
        a3.allapot();
        a3.megy();
        a3.tankol();
        System.out.println("-----------------");
    }
}

