import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.TreeMap;

public abstract class HundeTraining implements Comparable<HundeTraining>{
	private int einheiten;
	private String hund;
	private String trainer;
	private ArrayList<HundeTraining> trainings_al = new ArrayList<>();
	//private LinkedList<HundeTraining> trainings_ll = new LinkedList<>();
	//private HashSet<HundeTraining> trainings_hs = new HashSet<>();
	//private TreeMap<String, String> trainings_tm = new TreeMap<>();
	
	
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
	public int compareTo(HundeTraining t) {
		return hund.compareTo(t.getHund());
	}
	
	@Override
	public String toString() {
		return getEinheiten() + " Einheiten, Hund:" + getHund() +
				"\nTrainer: " + getTrainer() +
				"\nPreis: " + preisGesamt() + " EUR, Preis pro Einheit: " + preisProEinheit() + " EUR";
	}
}
