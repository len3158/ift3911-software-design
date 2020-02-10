import java.util.*;

public class Passager extends Personne {

	protected String courriel;
	protected String adresse;
	protected Int num_telephone;
	public Calendar dateNaissance;
	protected String numeroPassport;
	private Calendar dateEmissionPassport;
	private Calendar dateExpirationPassport;
	Collection<Reservation> reservation;

}