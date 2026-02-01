/*
 * Hava sıcaklığını al
 * Sıcaklık 30 ve 40 arasında  yüzme etkinliğini öner
 * 5 ve 30 arasına ise sinema öner
 * 4 ve daha düşükse kayak yapmayı öner
 */

import java.util.Scanner;

public class EtkinlikÖnerme {
    public static void main(String[] args) {
        double derece;
        Scanner scan= new Scanner(System.in);
        System.out.println("   ********   ETKİNLİK ÖNERİLERİ'NE HOŞGELGİNİZ    *******   ");
        System.out.print("\nLütfen Hava Sıcaklığını Giriniz:");
        derece=scan.nextDouble();
        
        if(derece>=30 && derece<=40){
            System.out.println("Bügün Hava Biraz Bunaltıcı Sanırım.Yüzme Size İyi Gelecektir <3");
        }else if(derece>5 && derece<30){
            System.out.println("Bügün Sizin İçin Harika Bir Önerim Var . Sinemaya gidip harika bir film izlemeye ne dersiniz? ");
        }else if(derece<=4 && derece>=-10){
            System.out.println("Kayak Takımlarınızı Hazırlayın!!! Çünkü  kayak yapmak için mükemmel bir zamanlama:)");
        }else{
            System.out.println("Lütfen Geçerli Bir Sıcaklık Giriniz...");
        }
        
    }
    
}
