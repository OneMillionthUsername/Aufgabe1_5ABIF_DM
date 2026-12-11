import java.util.List;
import java.util.TreeMap;

public class Hundeschule_TM {
	private String name;
	// K = Hundename, V = Training
	private TreeMap<String, HundeTraining> trainings;
	
	public Hundeschule_TM(String name) throws HundeTrainingException {
		setName(name);
		trainings = new TreeMap<String, HundeTraining>();
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) throws HundeTrainingException {
		if(name == null || name.isBlank())
			throw new HundeTrainingException("Name darf nicht leer sein.");
		this.name = name;
	}
	
	public TreeMap<String, HundeTraining> getTrainings() {
		return new TreeMap<>(trainings);
	}
	
	public void setTrainings(TreeMap<String, HundeTraining> trainings) throws HundeTrainingException {
		if (trainings == null)
			throw new HundeTrainingException("Trainings dürfen nicht null sein.");
		this.trainings = trainings;
	}
	
	public HundeTraining getTraining(int index) throws HundeTrainingException {
		if (index >= trainings.size() || index < 0) {
			throw new HundeTrainingException("Ungültiger Index.");
		}
		
		int i = 0;
		for(HundeTraining t : trainings.values()) {
			if (index == i) return t;
			i++;
		}
		
		return null;
	}
	
	public boolean hinzufuegen(HundeTraining training) {
		if(training == null)
			return false;
		if(trainings.size() >= 15)
			return false;
		if(trainings.containsKey(training.getHund()))
			return false;
		trainings.put(training.getHund(), training);
		return true;
	}
	
	public boolean entfernen(HundeTraining training) throws HundeTrainingException {
		if(training == null)
			// laut Angabe:
			// null darf nicht übergeben werden. Das Objekt muss vorhanden sein.
			throw new HundeTrainingException("Training darf nicht null sein.");

		return trainings.remove(training.getHund(), training);
	}
	
	public int entfernen(String trainer) throws HundeTrainingException {
		if(trainer == null || trainer.isBlank())
			throw new HundeTrainingException("Trainer darf nicht leer sein.");
		
		int vorher = trainings.size();
		trainings.values().removeIf(t -> t.getTrainer().equals(trainer));
		if(trainings.size() == vorher)
			throw new HundeTrainingException("Kein passender Trainer gefunden.");
		return vorher - trainings.size();
	}
	
	public int testdaten() throws HundeTrainingException {
		int vorher = trainings.size();
		trainings.put("Bello", new EinzelTraining(5, "Bello", "Huber", 35.0f));
		trainings.put("Rex", new GruppenTraining(8, "Rex", "Maier", 120.0f));
		trainings.put("Luna", new EinzelTraining(3, "Luna", "Gruber", 40.0f));
		trainings.put("Max", new GruppenTraining(10, "Max", "Huber", 150.0f));
		trainings.put("Bella", new EinzelTraining(6, "Bella", "Wagner", 32.5f));
		trainings.put("Charlie", new GruppenTraining(6, "Charlie", "Maier", 90.0f));
		trainings.put("Rocky", new EinzelTraining(4, "Rocky", "Pichler", 45.0f));
		trainings.put("Lucy", new GruppenTraining(12, "Lucy", "Gruber", 180.0f));
		trainings.put("Sammy", new EinzelTraining(2, "Sammy", "Huber", 50.0f));
		trainings.put("Daisy", new GruppenTraining(5, "Daisy", "Wagner", 75.0f));
		trainings.put("Balu", new EinzelTraining(7, "Balu", "Steiner", 30.0f));
		trainings.put("Nala", new GruppenTraining(8, "Nala", "Pichler", 110.0f));
		trainings.put("Oskar", new EinzelTraining(1, "Oskar", "Maier", 55.0f));
		trainings.put("Emma", new GruppenTraining(10, "Emma", "Steiner", 140.0f));
		trainings.put("Leo", new EinzelTraining(5, "Leo", "Gruber", 38.0f));
		trainings.put("Mia", new GruppenTraining(4, "Mia", "Huber", 60.0f));
		trainings.put("Bruno", new EinzelTraining(3, "Bruno", "Wagner", 42.0f));
		trainings.put("Kira", new GruppenTraining(6, "Kira", "Pichler", 95.0f));
		trainings.put("Paul", new EinzelTraining(8, "Paul", "Steiner", 28.0f));
		trainings.put("Lilly", new GruppenTraining(9, "Lilly", "Maier", 130.0f));
		return trainings.size() - vorher;
	}
	
	public int anzahlPreisGesamt(float maxPreisGesamt) throws HundeTrainingException {
		if(maxPreisGesamt <= 0)
			throw new HundeTrainingException("Gesamtpreis darf nicht negativ sein.");
		
		int gruppenTrainings = 0;
		for (HundeTraining t : trainings.values()) {
			if(t instanceof GruppenTraining && ((GruppenTraining) t).getKursPreis() < maxPreisGesamt){
				gruppenTrainings++;
			}
		}
		return gruppenTrainings;
	}
	
	public int summeEinheiten() {
		int einheiten = 0;
		for (HundeTraining t : trainings.values()) {
			einheiten += t.getEinheiten();
		}
		return einheiten;
	}
	
	@Override
	public String toString() {
		return super.toString() + "Hundeschule{" +
				       "name='" + name + '\'' +
				       ", trainings=" + trainings +
				       '}';
	}
}
