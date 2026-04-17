package partie;

public class Compt {
	protected String numero;
	protected String titulaire;
	protected double solde;
	
	public Compt(String num,String tit,double s) {
		this.numero=num ;
		this.titulaire=tit ;
		this.solde=s ;
	}
	public String getNum() {return numero;}
	public String getTit() {return titulaire;}
	public double getSol() {return solde;}
	
	public void setNum(String num) {this.numero=num;}
	public void setTit(String tit) {this.titulaire=tit;}
	public void setSol(double s) {this.solde=s;}
	
	public void deposer(double montant) {
		solde+=montant;
	}
	public void retire(double montant) {
		if(solde>=montant) {
			solde-=montant;
		}else {
			System.out.println("le solde est suffisant");
		}
	}
	public void afficher() {
		System.out.println("le numero: "+numero) ;			
		System.out.println( "le titulaire : "+ titulaire ); 
		System.out.println(	"le solde : "+solde);
		System.out.println("=======================");
	}

}
