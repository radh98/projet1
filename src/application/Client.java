package application;

import java.time.LocalDate;
import javafx.beans.property.*;

public class Client {
	private StringProperty RaisonSociale = new SimpleStringProperty();
	private StringProperty Type = new SimpleStringProperty();
	private ObjectProperty<LocalDate> DateCreation = new SimpleObjectProperty<>();
	private StringProperty Adresse = new SimpleStringProperty();
	private StringProperty Ville = new SimpleStringProperty();
	private BooleanProperty Tva = new SimpleBooleanProperty();

	public Client(String R, String T, LocalDate D, String A, String V, boolean Tv) {
		this.RaisonSociale.set(R);
		this.Type.set(T);
		this.DateCreation.set(D);
		this.Adresse.set(A);
		this.Ville.set(V);
		this.Tva.set(Tv);
	}

	public void setRaisonSocial(StringProperty R) {
		RaisonSociale = R;
	}

	public String getRaisonSocial() {
		return RaisonSociale.get();
	}

	public void setType(StringProperty T) {
		Type = T;
	}

	public String getType() {
		return Type.get();
	}

	public void setDateCreation(ObjectProperty<LocalDate> D) {
		DateCreation = D;
	}

	public LocalDate getDateCreation() {
		return DateCreation.get();
	}

	public void setAdresse(StringProperty A) {
		Adresse = A;
	}

	public String getAdresse() {
		return Adresse.get();
	}

	public void setVille(StringProperty V) {
		Ville = V;
	}

	public String getVille() {
		return Ville.get();
	}

	public void setTva(BooleanProperty T) {
		Tva = T;
	}

	public boolean getTva() {
		return Tva.get();
	}

}
