import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public class Hundeschule_HS {
		private String name;
		private HashSet<HundeTraining> trainings;
		
		public Hundeschule_HS(String name) throws HundeTrainingException {
			setName(name);
			trainings = new HashSet<>();
		}
		
		public String getName() {
			return name;
		}
		
		public void setName(String name) throws HundeTrainingException {
			if(name == null || name.isBlank())
				throw new HundeTrainingException("Name darf nicht leer sein.");
			this.name = name;
		}
		
		public HashSet<HundeTraining> getTrainings() {
			return trainings;
		}
		
		public void setTrainings(HashSet<HundeTraining> trainings) throws HundeTrainingException {
			if (trainings == null)
				throw new HundeTrainingException("Trainings dürfen nicht null sein.");
			this.trainings = trainings;
		}
		
		public HundeTraining getTraining(int index) throws HundeTrainingException {
			if (index >= trainings.size() || index < 0) {
				throw new HundeTrainingException("Ungültiger Index.");
			}
			
			Iterator<HundeTraining> it = trainings.iterator();
			int i = 0;
			while(it.hasNext()) {
				var t = it.next();
				if(i == index) return t;
				i++;
			}
			
			// schlechte Lösung!
			// hier wird bei jedem Aufruf das gesamte Set in einem Array übersetzt -> inperformant.
			// var arrT = trainings.toArray();
			// return (HundeTraining) arrT[index];

            return null;
		}
		
		public boolean hinzufuegen(HundeTraining training) {
			if(training == null)
				return false;
			if(trainings.size() >= 15)
				return false;
			if(trainings.contains(training))
				return false;
			trainings.add(training);
			return true;
		}
		
		public boolean entfernen(HundeTraining training) throws HundeTrainingException {
			if(training == null)
				// laut Angabe:
				// null darf nicht übergeben werden. Das Objekt muss vorhanden sein.
				throw new HundeTrainingException("Training darf nicht null sein.");
			if(trainings.contains(training)) {
				trainings.remove(training);
				return true;
			}
			return false;
		}
		
		public int entfernen(String trainer) throws HundeTrainingException {
			if(trainer == null || trainer.isBlank())
				throw new HundeTrainingException("Trainer darf nicht leer sein.");
			
			int vorher = trainings.size();
			trainings.removeIf(t -> t.getTrainer().equals(trainer));
			if(trainings.size() == vorher)
				throw new HundeTrainingException("Kein passender Trainer gefunden.");
			return vorher - trainings.size();

		//		int i = 0;
		//		Iterator<HundeTraining> it = trainings.iterator();
		//
		//		while(it.hasNext()) {
		//			var t = it.next();
		//			if (t.getTrainer().equals(trainer)) {
		//				it.remove();
		//				i++;
		//			}
		//		}
		//		return i;
		}
		
		public int testdaten() throws HundeTrainingException {
			int vorher = trainings.size();
			trainings.add(new EinzelTraining(5, "Bello", "Huber", 35.0f));
			trainings.add(new GruppenTraining(8, "Rex", "Maier", 120.0f));
			trainings.add(new EinzelTraining(3, "Luna", "Gruber", 40.0f));
			trainings.add(new GruppenTraining(10, "Max", "Huber", 150.0f));
			trainings.add(new EinzelTraining(6, "Bella", "Wagner", 32.5f));
			trainings.add(new GruppenTraining(6, "Charlie", "Maier", 90.0f));
			trainings.add(new EinzelTraining(4, "Rocky", "Pichler", 45.0f));
			trainings.add(new GruppenTraining(12, "Lucy", "Gruber", 180.0f));
			trainings.add(new EinzelTraining(2, "Sammy", "Huber", 50.0f));
			trainings.add(new GruppenTraining(5, "Daisy", "Wagner", 75.0f));
			trainings.add(new EinzelTraining(7, "Balu", "Steiner", 30.0f));
			trainings.add(new GruppenTraining(8, "Nala", "Pichler", 110.0f));
			trainings.add(new EinzelTraining(1, "Oskar", "Maier", 55.0f));
			trainings.add(new GruppenTraining(10, "Emma", "Steiner", 140.0f));
			trainings.add(new EinzelTraining(5, "Leo", "Gruber", 38.0f));
			trainings.add(new GruppenTraining(4, "Mia", "Huber", 60.0f));
			trainings.add(new EinzelTraining(3, "Bruno", "Wagner", 42.0f));
			trainings.add(new GruppenTraining(6, "Kira", "Pichler", 95.0f));
			trainings.add(new EinzelTraining(8, "Paul", "Steiner", 28.0f));
			trainings.add(new GruppenTraining(9, "Lilly", "Maier", 130.0f));
			return trainings.size() - vorher;
		}
		
		public int anzahlPreisGesamt(float maxPreisGesamt) throws HundeTrainingException {
			if(maxPreisGesamt <= 0)
				throw new HundeTrainingException("Gesamtpreis darf nicht negativ sein.");
			
			int gruppenTrainings = 0;
			for (HundeTraining t : trainings) {
				if(t instanceof GruppenTraining && ((GruppenTraining) t).getKursPreis() < maxPreisGesamt){
					gruppenTrainings++;
				}
			}
			return gruppenTrainings;
		}
	
	public int summeEinheiten() {
		int einheiten = 0;
		for (HundeTraining t : trainings) {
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
