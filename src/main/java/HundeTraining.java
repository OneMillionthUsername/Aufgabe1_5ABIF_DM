import java.util.*;

public abstract class HundeTraining implements Comparable<HundeTraining>{
	private int einheiten;
	private String hund;
	private String trainer;
	private HashSet<HundeTraining> trainings_hs = new HashSet<>();
	
	public HundeTraining(int einheiten, String hund, String trainer) throws HundeTrainingException {
		setEinheiten(einheiten);
		setHund(hund);
		setTrainer(trainer);
	}
	
	public int getEinheiten() {
		return einheiten;
	}
	
	public void setEinheiten(int einheiten) throws HundeTrainingException {
		if(einheiten < 1)
			throw new HundeTrainingException("Einheiten zu klein.");
		this.einheiten = einheiten;
	}
	
	public String getHund() {
		return hund;
	}
	
	public void setHund(String hund) throws HundeTrainingException {
		if(hund == null || hund.isBlank())
			throw new HundeTrainingException("Hund darf nicht null sein.");
		
		this.hund = hund;
	}
	
	public String getTrainer() {
		return trainer;
	}
	
	public void setTrainer(String trainer) throws HundeTrainingException {
		if(trainer == null || trainer.isBlank())
			throw new HundeTrainingException("Trainer darf nicht null sein.");
		
		this.trainer = trainer;
	}
	
	public abstract float preisGesamt();
	
	public double preisProEinheit(){
		return preisGesamt()/einheiten;
	}
	
	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (o == null || getClass() != o.getClass()) return false;
		HundeTraining t = (HundeTraining) o;
		return einheiten == t.einheiten && Objects.equals(hund, t.hund) && Objects.equals(trainer, t.trainer);
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(einheiten, hund, trainer);
	}
	
	@Override
	public int compareTo(HundeTraining t) {
		return hund.compareTo(t.getHund());
	}
	
	@Override
	public String toString() {
		return getEinheiten() + " Einheiten, Hund:" + getHund() +
				"\nTrainer: " + getTrainer() +
				"\nPreis: " + preisGesamt() + " EUR, Preis pro Einheit: " + preisProEinheit() + " EUR";
	}
	
	public HashSet<HundeTraining> getTrainings_hs() {
		return trainings_hs;
	}
	
	public void setTrainings_hs(HashSet<HundeTraining> trainings_hs) {
		this.trainings_hs = trainings_hs;
	}
}
