package partie;

public class CompteEpargne extends Compt {
	private double tauxInteret;
	
	public CompteEpargne (String num, String tit,double s, double taux) {
		super(num,tit,s);
		this.tauxInteret=taux;	
	}
	public void calculerInteret() {
		solde+=solde*tauxInteret;
		
	}
	@Override
	public void retire(double montant) {
		if(solde>=montant) {
			solde-=montant;
		}else {
			System.out.println("le retrait est refusé");
		}
	}
	

}
