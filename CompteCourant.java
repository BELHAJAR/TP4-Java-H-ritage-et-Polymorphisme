package partie;

public class CompteCourant extends Compt {
	private double decouvertAutorise;
	public CompteCourant(String num,String tit,double s, double deAuto) {
		super(num,tit,s);
		this.decouvertAutorise=deAuto;
		
	}
	@Override
	public void retire(double montant) {
		if(solde + decouvertAutorise>=montant) {
			solde-=montant;
		}else {
			System.out.println("autoriser un solde négatif dans la limite du découvert");
		}
	}
	
	@Override
	public void afficher() {
		super.afficher();
		System.out.println("Decouvert autoriser:"+ decouvertAutorise);
	}
}
