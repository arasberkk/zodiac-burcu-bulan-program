import java.util.Scanner;
public class cin_zodyagi {
    public static void main(String[] args) {

        Scanner input= new Scanner(System.in);
        System.out.println("doğum yılnıızı giriniz : ");
        int year = input.nextInt();
        int remainder = year % 12;
        String zodiac = "";

        switch (remainder){
            case 0: zodiac = "Maymun"; break;
            case 1: zodiac = "Horoz"; break;
            case 2: zodiac = "köpek"; break;
            case 3: zodiac = "domuz"; break;
            case 4: zodiac = "fare"; break;
            case 5: zodiac = "öküz"; break;
            case 6: zodiac = "kaplan"; break;
            case 7: zodiac = "tavşan"; break;
            case 8: zodiac = "ejderha"; break;
            case 9: zodiac = "yılan"; break;
            case 10: zodiac = "at"; break;
            case 11: zodiac= "koyun"; break;
        }
        System.out.println("Çin zodyağı burcunuz : " + zodiac );

    }
}
