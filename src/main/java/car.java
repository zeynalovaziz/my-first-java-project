import java.util.Scanner;

public class car {
    public static void main( String[] args ){
          Scanner scan = new Scanner(System.in);
          System.out.println("birinci qiymeti daxil edin: ");
          int firstGrade = scan.nextInt();

          System.out.println("ikinci qiymeti daxil edin: ");
          int secondGrade = scan.nextInt();

          System.out.println("ucuncu qiymeti daxil edin: ");
          int thirdGrade = scan.nextInt();

          double average = (double) (firstGrade + secondGrade + thirdGrade);
          System.out.println(average / 3);

    }
}