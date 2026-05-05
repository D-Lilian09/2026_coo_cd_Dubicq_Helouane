package donnees;

import java.util.ArrayList;

/**
 * La classe Magasin represente un magasin qui vend des CDs.</p>
 * 
 * cette classe est caracterisee par un ensemble de CDs correspondant aux CDS
 * vendus dans ce magasin.
 * 
 */
public class Magasin {

	/**
	 * la liste des CDs disponibles en magasin
	 */
	private ArrayList<CD> listeCds;

	/**
	 * construit un magasin par defaut qui ne contient pas de CD
	 */
	public Magasin() {
		listeCds = new ArrayList<CD>();
	}

	/**
	 * ajoute un cd au magasin
	 * 
	 * @param cdAAjouter
	 *            le cd a ajouter
	 */
	public void ajouteCd(CD cdAAjouter) {
		listeCds.add(cdAAjouter);
	}

	@Override
	/**
	 * affiche le contenu du magasin
	 */
	public String toString() {
		String chaineResultat = "";
		//parcours des Cds
		for (int i = 0; i < listeCds.size(); i++) {
			chaineResultat += listeCds.get(i);
		}
		chaineResultat += "nb Cds: " + listeCds.size();
		return (chaineResultat);

	}

	/**
	 * @return le nombre de Cds du magasin
	 */
	public int getNombreCds() {
		return listeCds.size();
	}
	
	/**
	 * permet d'acceder � un CD
	 * 
	 * @return le cd a l'indice i ou null si indice est non valide
	 */
	public CD getCd(int i)
	{
		CD res=null;
		if ((i>=0)&&(i<this.listeCds.size()))
			res=this.listeCds.get(i);
		return(res);
	}

	// TODO  ajouter une methode de tri

	public void trierSelection() {
		List<CD> listeTrier = new ArrayList<>();
		while (!this.listeCds.isEmpty()) {
			int indiceMin = trouverIndiceMinimum(this.listeCds);
			CD cdMin = this.listeCds.remove(indiceMin);
			listeTrier.add(cdMin);
		}
		this.listeCds = listeTrier;
	}

	private int trouverIndiceMinimum(List<CD> liste) {
		int indiceMin = 0;
		for (int i = 1; i < liste.size(); i++) {
			if (liste.get(i).compareTo(liste.get(indiceMin)) < 0) {
				indiceMin = i;
			}
		}
		return indiceMin;
	}


	public void trierArtiste() {
		List<CD> listeTrier = new ArrayList<>();

		while (!this.listeCds.isEmpty()) {
			int indiceMin = 0;
			for (int i = 1; i < this.listeCds.size(); i++) {
				if (this.listeCds.get(i).comparerArtiste(this.listeCds.get(indiceMin)) < 0) {
					indiceMin = i;
				}
			}
			listeTrier.add(this.listeCds.remove(indiceMin));
		}
		this.listeCds = listeTrier;
	}

}
