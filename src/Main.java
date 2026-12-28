

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        char star = '*';
        for(int i=1;i<=4;i++){
            int number = i;
            while(number != 0) {
                System.out.print(star);
                number--;
            }
            System.out.println();
        }
    }
}
