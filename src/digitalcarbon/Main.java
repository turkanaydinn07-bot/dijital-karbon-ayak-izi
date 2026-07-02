package digitalcarbon;

	import java.util.Scanner;

	
	class CarbonCalculator {
	    public static final double EMAIL_CO2 = 0.3;
	    public static final double VIDEO_HOUR_CO2 = 150.0;

	    public double calculateTotal(int emails, int hours) {
	        return (emails * EMAIL_CO2) + (hours * VIDEO_HOUR_CO2);
	    }
	}


	class RecommendationAdvisor {
	    public void giveAdvice(int videoHours, double totalCo2) {
	        System.out.println("\n--- Çevresel Önerileriniz ---");
	        if (videoHours > 10) {
	            System.out.println("- Çok fazla video izliyorsun! Kaliteyi 4K'dan 1080p'ye düşürerek " + (videoHours * 50) + " gram CO2 tasarruf edebilirsin.");
	        }
	        if (totalCo2 > 1000) {
	            System.out.println("- Karbon izin 1kg'ı aştı! Bulut hesabındaki gereksiz dosyaları temizlemeyi düşün.");
	        } else {
	            System.out.println("- Harika gidiyorsun! Dijital ayak izin oldukça düşük.");
	        }
	    }
	}

	
	public class Main {
	    public static void main(String[] args) {
	        Scanner scanner = new Scanner(System.in);
	        CarbonCalculator calc = new CarbonCalculator();
	        RecommendationAdvisor advisor = new RecommendationAdvisor();

	        System.out.println("--- Dijital Karbon Ayak İzi Hesaplayıcı ---");
	        
	        System.out.print("Günlük ortalama kaç e-posta gönderiyorsun? ");
	        int emails = scanner.nextInt();
	        
	        System.out.print("Günlük ortalama kaç saat video izliyorsun? ");
	        int hours = scanner.nextInt();
	        
	        double total = calc.calculateTotal(emails, hours);
	        
	        System.out.println("\nGünlük Toplam Karbon Ayak İzin: " + total + " gram CO2e");
	        
	      
	        advisor.giveAdvice(hours, total);
	        
	        scanner.close();
	    }
	}