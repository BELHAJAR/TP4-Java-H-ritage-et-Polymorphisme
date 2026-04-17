package partie;

public class TestBanque {
	public static void main(String[]args) {
		Compt[]com=new Compt[4];
		com[0]=new CompteCourant( "A1" , "ALI" ,1000 , 500);
		com[1]=new CompteEpargne( "B2" , "HAJAR" , 2000 , 0.05);
		com[2]=new ComptePremium( "C3" , "ahmed" , 3000, 1000);
		com[3]=new CompteCourant( "D4" , "NOFAL" , 500 , 300);
		for( Compt c:com) {
			c.deposer(200);
			c.retire(400);
			c.afficher();
			
		}
		
		
		System.out.println("_____________Compt epargne:___________");
		for( Compt c:com) {
			if(c instanceof CompteEpargne) {
				c.afficher();
			
			}
		}
	}
}