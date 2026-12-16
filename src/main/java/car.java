import java.util.Arrays;
import java.util.Locale;
import java.util.Scanner;

public class car {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
//        System.out.println("adizini daxil edin :");
//          String name = scan.nextLine();
//
//        System.out.println("soyadizini daxil edin :");
//        String surname = scan.nextLine();
//
//        System.out.println("yasizini daxil edin :");
//        int age = scan.nextInt();
//
//        System.out.println("Ad: " + name);
//        System.out.println("Soyad: " + surname);
//        System.out.println("Yas: " + age);
//        System.out.println("dogum ilinizi daxil edin: ");
//        int length = scan.nextInt();

//        String price1 = "19.99";
//        String price2 = "25.50";
//        double firstNumber = Double.parseDouble(price1);
//        double secondNumber = Double.parseDouble(price2);
//        System.out.println("Cem: " + ( firstNumber + secondNumber ));
//        System.out.println("AZN daxil edin: ");
//        int manat = scan.nextInt();
//        double dollar1 = manat * 1.7;
//        int dollar2 = (int) dollar1;
//        System.out.println("USD: " + dollar2);
//        System.out.println("AZN: " + manat);
        //  var i = 10;

        //
        //int[] numbers = {5, 10, 15, 20, 25, 30};
        //- Arrays.copyOf() istifadə edərək ilk 3 elementi yeni massivə köçürün.
        //- Hər iki massivi çap edin.
        //- Yeni massivdə bir elementi dəyişdirin.
        //- Orijinal massivdə dəyişiklik olub-olmadığını yoxlayın.
//        int[] numbers = {5, 10, 15, 20, 25, 30};
//        int[] newNumbers = Arrays.copyOf(numbers , 3);
//        System.out.println(Arrays.toString(numbers));
//        System.out.println(Arrays.toString(newNumbers));
//        newNumbers[1] = 21;
//        System.out.println(Arrays.toString(numbers));
//        String[] days = {"Bazar ertəsi", "Çərşənbə axşamı", "Çərşənbə", "Cümə axşamı", "Cümə", "Şənbə", "Bazar"};
//
//        System.out.println(days[0]);
//        System.out.println(days[days.length-1]);
//        System.out.println(days[2]);
//        System.out.println(days.length);
//        System.out.println(Arrays.toString(days));
//          double[] qiymetler ={12.5, 99.99,5.0,45.0,20.0};
//          double sum = qiymetler[0]+qiymetler[1]+qiymetler[2]+qiymetler[3]+qiymetler[4];
//          double average = sum/5;
//        System.out.println(average);
//        Arrays.sort(qiymetler);
//        System.out.println(sum);
//        System.out.println(qiymetler[0]);
//        System.out.println(qiymetler[qiymetler.length-1]);
//          String[] browsers = {"chrome", "firefox", "edge", "safari"};
//        System.out.println(Arrays.toString(browsers));
//          String word =browsers[0];
//          browsers[0]=browsers[browsers.length-1];
//          browsers[browsers.length-1]=word;
//        System.out.println(Arrays.toString(browsers));
//          double[] qiymetler ={12.5, 99.99,5.0,45.0,20.0};


//            double prices[]={12.5, 99.99,5.0,45.0};
//            Arrays.sort(prices);
//        System.out.println(Arrays.toString(prices));
//        System.out.println("cheapest: " + prices[0]);
//        System.out.println("most expensive: " + prices[prices.length-1]);
//        double sum = prices[0] +prices[1]+prices[2]+prices[3];
//        System.out.println("average: " + sum/prices.length);
//        String[] browsers = {"chrome", "firefox", "edge", "safari"};
//        System.out.println(Arrays.toString(browsers));
//        String word =browsers[0];
//        browsers[0]=browsers[browsers.length-1];
//          browsers[browsers.length-1]=word;
//        System.out.println(Arrays.toString(browsers));

//        String[] seherler = new String[3];
//        System.out.("seher1 i daxil edin: ");
//        String seher1 = scan.nextLine();
//        seherler[0] = seher1;
//        System.out.print("seher2 i daxil edin: ");
//        String seher2 = scan.nextLine();
//        seherler[1] = seher2;
//        System.out.print("seher3 i daxil edin: ");
//        String seher3 = scan.nextLine();
//        seherler[2] = seher3;
//        String result = String.join(" , ", seherler);
//        System.out.println(Arrays.toString(seherler));
//          String text1 = "I am learning Software Testing";
//          String[] test2 = text1.split(" ");
//          int b = 0;
//          int i=0;
//          while (i< test2.length){
//              if (test2[i]=="Testing"){
//                  System.out.println("BELI DOLUUDU");
//                  b++;
//              }i++;
//         }if (b==0){
//         System.out.println("YOXDU AYQA");
//        }

//        String word = "I love Selenium";
//        String[] newWord = word.split(" ");
//        String biz = newWord[newWord.length-1];
//        System.out.println(biz);


//          String phone = "055-123-45-67";
//          String[] newPhone = phone.split("-");
//        System.out.println(String.join("",newPhone));


//        String email = "   STUDENT@GMAIL.COM   ";
//        String email1 = email.strip();
//        System.out.println(email1);
//        String email2 = email1.toLowerCase();
//        System.out.println(email2);
//        System.out.println(email2.contains("@"));
//        int length = email2.length();
//        System.out.println(email2.substring(length-4,length).equals(".com"));
//        System.out.println("alisveris meblegi: ");
//        double price = scan.nextDouble();
//        if (price>=100)
//            System.out.println("Discount Applied");
//        else
//            System.out.println("No discount");
//        System.out.print("eded1: ");
//        int num1 = scan.nextInt();
//        System.out.print("eded2: ");
//        int num2 = scan.nextInt();
//        System.out.print("eded: ");
//        int num3 = scan.nextInt();
//
//        if (num1>num2){
//            if (num1>num3)
//                System.out.println("en boyuk: " + num1);
//            else
//                System.out.println("en boyuk: " + num3);
//        } else if (num2>num3) {
//            System.out.println("en boyuk: " + num2);
//        }else
//            System.out.println("en boyuk: " + num3);


//        int grade = scan.nextInt();
//        if (grade>=91)
//            System.out.println("A");
//        else if (grade>=81)
//            System.out.println("B");
//        else if (grade>=71)
//            System.out.println("C");
//        else if (grade>=61)
//            System.out.println("D");
//        else if (grade>=51)
//            System.out.println("E");
//        else
//            System.out.println("FAILED");
//        System.out.print("yas daxil edin: ");
//        int age = scan.nextInt();
//        scan.nextLine();
//        System.out.print("VIP or Standart? ");
//        String ticket = scan.nextLine();
//        int price = 20;
//        if ((ticket.equalsIgnoreCase("VIP"))){
//            price=price*2;
//        }
//        if (age <18)
//            price=price/2;
//        System.out.println(price);


//        System.out.print("il daxil edin: ");
//        int year = scan.nextInt();
//
//        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0) {
//            System.out.println("uzun ildir");
//        } else {
//            System.out.println("uzun il deyil");
//        }

//        System.out.println("ay daxil edin: ");
//        int ay = scan.nextInt();
//        switch (ay){
//            case 1:
//                System.out.println("yanvar");
//                break;
//            case 2:
//                System.out.println("fevral");
//                break;
//            case 3:
//                System.out.println("mart");
//                break;
//            case 4:
//                System.out.println("aprel");
//                break;
//            case 5:
//                System.out.println("may");
//                break;
//            case 6:
//                System.out.println("iyun");
//                break;
//            case 7:
//                System.out.println("iyul");
//                break;
//            case 8:
//                System.out.println("avqust");
//                break;
//            case 9:
//                System.out.println("sentyabr");
//                break;
//            case 10:
//                System.out.println("oktyabr");
//                break;
//            case 11:
//                System.out.println("noyabr");
//                break;
//            case 12:
//                System.out.println("dekabr");
//                break;


//        System.out.print("birinci ededi daxil edin: ");
//        double a = scan.nextDouble();
//        System.out.print("operator daxil edin (+, -, *, /): ");
//        char operator = scan.next().charAt(0);
//        System.out.print("Ikinci ededi daxil edin: ");
//        double b = scan.nextDouble();
//        switch (operator) {
//            case '+':
//                System.out.println("netice: " + (a + b));
//                break;
//            case '-':
//                System.out.println("netice: " + (a - b));
//                break;
//            case '*':
//                System.out.println("netice: " + (a * b));
//                break;
//            case '/':
//                if (b == 0)
//                    System.out.println("sifira bolmek olmur");
//                else
//                    System.out.println("netice: " + (a / b));
//                break;
//            default:
//                System.out.println("yanlis operator!");


//                System.out.print("status kodu daxil edin: ");
//                int code = scan.nextInt();
//
//                String statusName = switch (code) {
//                    case 200 -> "OK";
//                    case 201 -> "Created";
//                    case 204 -> "NO content";
//                    case 400 -> "Bad request";
//                    case 401 -> "Unauthorized";
//                    case 403 -> "Forbidden";
//                    case 404 -> "Not found";
//                    case 500 -> "Internal server error";
//                    default -> "kodu guzgun daxil edin";
//                };System.out.println(statusName);


//        System.out.print("Muhit daxil edin (dev / staging / prod): ");
//        String environment = scan.nextLine();
//
//        environment = environment.toLowerCase();
//
//        String baseUrl = switch (environment) {
//            case "dev" -> "http://localhost:8080";
//            case "staging" -> "https://staging.example.com";
//            case "prod" -> "https://example.com";
//            default -> "Yanlis muhit";
//        };
//        System.out.println("Base URL: " + baseUrl);
//        if (environment.equals("prod")) {
//            System.out.println("Diqqet: production muhitinde test!");
//        }
//            }
//        }


//        System.out.print("ad: ");
//        String name = scan.nextLine();
//        System.out.print("yas: ");
//        int age = scan.nextInt();
//        scan.nextLine();
//        System.out.print("sifre: ");
//        String password1 = scan.nextLine();
//        System.out.print("sifreni tekrar edin: ");
//        String password2 = scan.nextLine();
//        if (name.isBlank()) {
//            System.out.println("ad doldurulmalidir!");
//        } else {
//            if (18 <= age && age <= 65) {
//                if (password1.length() >= 8) {
//                    if (password1.equals(password2)) {
//                        System.out.println("QEYDIYYAT UGURLUDUR!");
//                    } else
//                        System.out.println("sifre tekrari ile eyni olmalidir!");
//                } else
//                    System.out.println("sifre minimum 8 simvoldan ibaret olmalidir!");
//            } else
//                System.out.println("yas 18-65 araliginda olmalidir!");
//        }


//        System.out.println("API cavab muddeti: ");
//        int speedActual = scan.nextInt();
//        System.out.println("SLA: ");
//        int speedExpected = scan.nextInt();
//        if (speedActual<=speedExpected){
//            System.out.println("PASSED");
//        }else if (speedActual<=speedExpected*1.2){
//            System.out.println("WARNING");
//        }else {
//            System.out.println("FAILED");
//        }
//        System.out.println("qiymetinizi daxil edin: ");
//        int grade = scan.nextInt();
//        if (grade>=91)
//            System.out.println("A");
//       else if (grade>=81)
//            System.out.println("B");
//       else if (grade>=71)
//            System.out.println("C");
//       else if (grade>=61)
//            System.out.println("D");
//       else if (grade>=51)
//            System.out.println("E");
//       else
//           System.out.println("FAILED");


//        System.out.print("eded1: ");
//        int num1 = scan.nextInt();
//        System.out.print("eded2: ");
//        int num2 = scan.nextInt();
//        System.out.print("eded: ");
//        int num3 = scan.nextInt();
//        if (num1>num2){
//            if (num1>num3)
//                System.out.println("en boyuk: " + num1);
//            else
//                System.out.println("en boyuk: " + num3);}
//        else if (num2>num3) {
//            System.out.println("en boyuk: " + num2);
//        }else
//            System.out.println("en boyuk: " + num3);


//        for (int i =1 ; i<=10 ; i++){
//            System.out.println(i);
//        }
//        int evensCount = 0;
//        int oddsCount = 0;
//        for (int i=1;i<=100;i++){
//            if (i%2==0)
//                evensCount++;
//            else
//                oddsCount++;
//        }
//        System.out.println("Odds Count: "+oddsCount);
//        System.out.println("Evens Count: "+evensCount);

//        System.out.println("Eded daxil edin: ");
//        int number1 = scan.nextInt();
//        int cavab = 0;
//        for (int i = 2; i < number1; i++) {
//                if (number1 % i == 0) {
//                    break;
//                } else
//                    cavab++;
//        }if (cavab == 0)
//            System.out.println(number1 + " murekkebdir");
//        else
//            System.out.println(number1 + " 8sadedir");


//        double  balance = 500;
//        double amount ;
//        int choice;
//        int count =0;
//        String[] history = new String[10];
//        do {
//            System.out.println("=== ATM ===");
//            System.out.println("1. Balans gosder");
//            System.out.println("2. Pul yatir");
//            System.out.println("3. Pul cix");
//            System.out.println("4. Emeliyyat tarixcesi");
//            System.out.println("0. Cixis");
//            System.out.println("Seciminiz: ");
//            choice= scan.nextInt();
//
//            switch (choice){
//                case 1:
//                    System.out.println("Balans: " + balance + " AZN");
//                    break;
//
//                case 2:
//                    if (count ==10){
//                        System.out.println("Limit doldu");
//                        break;
//                    }
//                    System.out.println("Yatirilacag Mebleg: ");
//                    amount = scan.nextDouble();
//
//                    if (amount > 0){
//                        balance = balance + amount;
//                        history[count] = "+" + amount ;
//                        count++;
//
//                        System.out.println("Pul yatirildi");
//                    }
//                    else
//                        System.out.println("Yanlis Mebleg");
//                    break;
//
//
//                case 3:
//                    if (count ==10) {
//                        System.out.println("Limit doldu");
//                        break;
//                    }
//                    System.out.println("Cixarilacag mebleg:");
//                    amount = scan.nextDouble();
//
//                    if (amount <=0)
//                        System.out.println("Yanlis mebleg");
//                    else if (amount > balance)
//                        System.out.println("Balans kifayet deyil");
//                    else if(amount % 10 != 0)
//                        System.out.println("Bankamatda minimum 10 manat var");
//                    else{
//                        balance = balance - amount;
//
//                        history[count] = "-" + amount;
//                        count++;
//                        System.out.println("Emeliyyat bitdi");
//                    }break;
//                case 4:
//                    if (count == 0)
//                        System.out.println("Tarixce bosdu");
//                    else {
//                        System.out.println("Emeliyyat tarixcsi: ");
//                        for (int i=0 ; i<count ; i++){
//                            System.out.println(history[i]);
//                        }
//                    }break;
//
//                case 0:
//                    System.out.println("Proqram bitdi");
//                    break;
//
//                default:
//                    System.out.println("Yanlis secim");
//            }
//        }while (choice != 0);
//        System.out.println("eded daxil edin: ");
//        int number = scan.nextInt();
//        int sum = 0;
//        int fact = 1;
//        for (int i=1;i<=number;i++){
//            sum=sum+i;
//            fact=fact*i;
//        }
//        System.out.println("Sum: " + sum);
//        System.out.println("Factorial: " + fact);
//        int count =0;
//        for (int i=0;i<=50;i++){
//            if (i%3==0||i%5==0){
//                System.out.println(i);
//                count++;
//            }
//        } System.out.println("Say: " +count);


//        System.out.println("eded daxil edin: ");
//        int number1 = scan.nextInt();
//        int number2=0;
//        int number3=1;
//        for (int i=0;i<number1;i++){
//            System.out.print(number2+" ");
//            int t= number3+number2;
//            number2=number3;
//            number3=t;



//        int secret = 37;
//        int count =0;
//        int number;
//        int p = 0;
//        while(p<1){
//            System.out.print("eded daxil edin: ");
//            number = scan.nextInt();
//            if (number==secret) {
//                System.out.println("tapdiniz");
//                p++;
//            }else if (number<secret)
//                System.out.println("kicikdir");
//            else
//                System.out.println("boyukdur");
//            count++;
//        }
//        System.out.println("Count: " + count);

//        System.out.println("eded daxil edin: ");
//        int number = scan.nextInt();
//        for (int i=1;i<=number;i++){
//            for (int j=1;j<=number;j++){
//                System.out.println(i +" x "+ j+ "= "+i*j);
//            }
//        }

//        int[] numbers = {1,2,3,4,5,6,7,8,9,11};
//        int sum = 0;
//        int max=numbers[0];
//        int min=numbers[0];
//        int odds =0;
//        int evens =0;
//        for (int n : numbers){
//            sum=sum+n;
//            if (n%2==0)
//                evens++;
//            if (max<n)
//                max = n;
//            if (min>n)
//                min = n;
//        }
//        odds = 10 - evens;
//        System.out.println("Sum: " + sum);
//        System.out.println("average :" + (double) sum/10);
//        System.out.println("Max: " + max);
//        System.out.println("Min: " + min);
//        System.out.println("Evens :" + evens);
//        System.out.println("Odds: " + odds);

//        int[] numbers = {0,1,2,3,4,5,6,7};
//        for (int i=0;i<numbers.length/2;i++){
//            int temp=numbers[i];
//            numbers[i]=numbers[numbers.length-i-1];
//            numbers[numbers.length-i-1]=temp;
//        }
//        System.out.println(Arrays.toString(numbers));


//        int[] n = {0,1,7,2,3,4,4,5,6,7};
//        for (int i = 0; i < n.length; i++) {
//            for (int j = i + 1; j < n.length; j++) {
//                if (n[i] == n[j]) {
//                    System.out.print(n[i]+" ");
//                    break;
//                }
//            }
//        }



//        String sentence = "Java cpp ile biraz benzeyir";
//        String[] words = sentence.split(" ");
//        String longest = words[0];
//        for (int i = 0; i < words.length; i++) {
//            System.out.println(words[i] + ": " + words[i].length());
//            if (words[i].length() > longest.length()) {
//                longest = words[i];
//            }
//        } System.out.println("Sözlərin sayı: " + words.length);
//        System.out.println("Ən uzun söz: " + longest);


//        String str = "Level";
//        str = str.toLowerCase();
//        boolean palindrome = true;
//        for (int i = 0; i < str.length() / 2; i++) {
//            if (str.charAt(i) != str.charAt(str.length() - 1 - i)) {
//                palindrome = false;
//                break;
//            }
//        }
//        System.out.println(palindrome);

//        String text = "Java 123 Programming";
//        int upper = 0;
//        int lower = 0;
//        int digit = 0;
//        int space = 0;
//        for (int i = 0; i < text.length(); i++) {
//            char ch = text.charAt(i);
//            if (Character.isUpperCase(ch))
//                upper++;
//            else if (Character.isLowerCase(ch))
//                lower++;
//            else if (Character.isDigit(ch))
//                digit++;
//            else if (ch == ' ')
//                space++;
//        }
//        System.out.println("Boyuk herfler: " + upper);
//        System.out.println("Kicik herfler: " + lower);
//        System.out.println("Reqemeər: " + digit);
//        System.out.println("Bosluqlar: " + space);



//        String[] emails = {"test@gmail.com","hello@biz.com","abc123","eziz@gmail","test.com"};
//        int count = 0;
//        for (int i = 0; i < emails.length; i++) {
//            if (!emails[i].matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
//                System.out.println("Yanlış email: " + emails[i]);
//                count++;
//            }
//        }
//        System.out.println("Yanlış email sayı: " + count);


//        int[] responseTimes = {450, 1200, 800, 1500, 600, 1100, 300, 700, 900, 500};
//        int sum = 0;
//        int max = responseTimes[0];
//        int slowCount = 0;
//        for (int i = 0; i < responseTimes.length; i++) {
//            sum += responseTimes[i];
//            if (responseTimes[i] > max)
//                max = responseTimes[i];
//            if (responseTimes[i] > 1000)
//                slowCount++;
//        }
//        double average = (double) sum / responseTimes.length;
//        double percentage = (double) slowCount / responseTimes.length * 100;
//        System.out.println("Orta cavab muddeti: " + average + " ms");
//        System.out.println("En yavas sorgu: " + max + " ms");
//        System.out.println("1000 ms-den yavas sorgular: " + slowCount);
//        System.out.println("Yavas sorgularin payi: " + percentage + "%");
//        if (percentage > 10)
//            System.out.println("PERFORMANCE FAILED");

//        String[] expectedMenu = {"Home", "About", "Contact", "Login"};
//        String[] actualMenu = {"Home", "Services", "Contact", "Register"};
//        for (int i = 0; i < expectedMenu.length; i++) {
//            if (!expectedMenu[i].equals(actualMenu[i])) {
//                System.out.println("Ferq indeksi: " + i);
//                System.out.println("Gozlenilen: " + expectedMenu[i]);
//                System.out.println("Faktiki: " + actualMenu[i]);
//            }
//        }
//        String[] prices = {"$19.99", "$5.50", "$1,024.00"};
//        double sum = 0;
//        for (int i = 0; i < prices.length; i++) {
//            String price = prices[i].replace("$", "").replace(",", "");
//            double value = Double.parseDouble(price);
//            sum = sum + value;
//        }
//        String uiTotal = "Total: $1,049.49";
//        String total = uiTotal.replace("Total: $", "").replace(",", "");
//        double expectedTotal = Double.parseDouble(total);
//        System.out.println("Hesablanan Total: $" + sum);
//        if (Math.abs(sum - expectedTotal) < 0.001)
//            System.out.println("Total MATCHED");
//        else
//            System.out.println("Total NOT MATCHED");

//        int[] responses = {500, 502, 503, 503};
//        int maxRetries = 3;
//        boolean success = false;
//        for (int i = 0; i <= maxRetries; i++) {
//            System.out.println("Cehd " + (i + 1) + ": " + responses[i]);
//            if (responses[i] == 200) {
//                success = true;
//                break;
//            }
//        }
//        if (success)
//            System.out.println("Request SUCCESSFUL");
//         else
//            System.out.println("Request FAILED");





//                String[] tests = new String[10];
//                int count = 0;
//                int choice;
//                do {
//                    System.out.println("===== TEST MANAGER =====");
//                    System.out.println("1. Test elave et");
//                    System.out.println("2. Butun testleri goster");
//                    System.out.println("3. Testi ada gore axtar");
//                    System.out.println("4. Cixis");
//                    System.out.print("Seciminizi edin: ");
//                    choice = scan.nextInt();
//                    scan.nextLine();
//                    switch (choice) {
//                        case 1:
//                            if (count < tests.length) {
//                                System.out.print("Testin adini daxil edin: ");
//                                String name = scan.nextLine();
//                                tests[count] = name;
//                                count++;
//                                System.out.println("Test elave edildi!");
//                            } else
//                                System.out.println("Massiv doludur!");
//                            break;
//                        case 2:
//                            if (count == 0)
//                                System.out.println("Test yoxdur!");
//                            else {
//                                System.out.println("Butun testler:");
//                                for (int i = 0; i < count; i++)
//                                    System.out.println((i + 1) + ". " + tests[i]);
//                            }
//                            break;
//                        case 3:
//                            System.out.print("Axtarilan testin adini daxil edin: ");
//                            String search = scan.nextLine();
//                            boolean found = false;
//                            for (int i = 0; i < count; i++) {
//                                if (tests[i].equalsIgnoreCase(search)) {
//                                    System.out.println("Test tapildi: " + tests[i]);
//                                    found = true;
//                                    break;
//                                }
//                            }
//                            if (!found)
//                                System.out.println("Test tapilmadi!");
//                            break;
//                        case 4:
//                            System.out.println("Proqramdan cixilir...");
//                            break;
//                        default:
//                            System.out.println("Yanlis secim!");
//                    }
//                } while (choice != 4);









    }
}




































