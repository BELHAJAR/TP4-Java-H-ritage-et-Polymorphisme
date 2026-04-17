package partie;

public class ComptePremium extends Compt {
	private double plafondRetrait;
	
	public ComptePremium(String num ,String tit ,double s , double plafondRet) {
		super(num,tit,s);
		this.plafondRetrait=plafondRet;
	}
	
	@Override
	public void retire(double montant) {
		if(montant>plafondRetrait) {
			System.out.println("le retrait est refusé");
			
		}else if(solde>=montant) {
			solde-=montant;
		}else {
			System.out.println("solde insuffisant");
		}
	}
}
