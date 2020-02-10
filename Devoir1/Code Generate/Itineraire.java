public class Itineraire {

	protected String id;
	public Calendar date;
	public Calendar depart;
	public Calendar arrivee;
	public Compagnie compagnie;
	public Position positionDepart;
	public Position positionArrive;
	private Transport transport;
	Transport transportAssigne;

	public void getTransport() {
		// TODO - implement Itineraire.getTransport
		throw new UnsupportedOperationException();
	}

	/**
	 * 
	 * @param ratio
	 */
	public void CalculerPrix(double ratio) {
		// TODO - implement Itineraire.CalculerPrix
		throw new UnsupportedOperationException();
	}

}