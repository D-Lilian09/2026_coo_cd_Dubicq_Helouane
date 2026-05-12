package donnees;

import java.util.ArrayList;
import java.util.List;

/**
 * La classe Magasin represente un magasin qui vend des CDs.
 * Cette classe est caracterisee par un ensemble de CDs.
 */
public class Magasin {

	/**
	 * la liste des CDs disponibles en magasin
	 */
	private List<CD> listeCds;

	/**
	 * construit un magasin par defaut qui ne contient pas de CD
	 */
	public Magasin() {
		this.listeCds = new ArrayList<>();
	}

	/**
	 * ajoute un cd au magasin
	 * @param cdAAjouter le cd a ajouter
	 */
	public void ajouteCd(CD cdAAjouter) {
		this.listeCds.add(cdAAjouter);
	}

	/**
	 * @return le nombre de Cds du magasin
	 */
	public int getNombreCds() {
		return this.listeCds.size();
	}

	/**
	 * permet d'acceder à un CD par son indice
	 * @param i l'indice du CD
	 * @return le cd a l'indice i ou null si l'indice est non valide
	 */
	public CD getCd(int i) {
		if (i >= 0 && i < this.listeCds.size()) {
			return this.listeCds.get(i);
		}
		return null;
	}

	/**
	 * Tri générique utilisant le patron Strategy.
	 * Cette méthode utilise un comparateur pour définir l'ordre de tri.
	 * @param cmp La stratégie de comparaison à utiliser [cite: 246, 247]
	 */
	public void trier(ComparateurCd cmp) {
		List<CD> listeTrie = new ArrayList<>();

		while (!this.listeCds.isEmpty()) {
			int indiceMin = 0;
			for (int i = 1; i < this.listeCds.size(); i++) {
				// Utilisation de la méthode etreAvant de l'interface [cite: 232, 247]
				if (cmp.etreAvant(this.listeCds.get(i), this.listeCds.get(indiceMin))) {
					indiceMin = i;
				}
			}
			// On déplace l'élément identifié comme "le plus petit" selon le comparateur
			listeTrie.add(this.listeCds.remove(indiceMin));
		}

		this.listeCds = (ArrayList<CD>) listeTrie;
	}

	public String toString() {
		StringBuilder sb = new StringBuilder();
		for (CD cd : listeCds) {
			sb.append(cd.toString()).append("\n");
		}
		sb.append("nb Cds: ").append(listeCds.size());
		return sb.toString();
	}

	public List<CD> chercher(Selecteur s) {
		List<CD> resultat = new ArrayList<>();
		for (int i = 0; i < this.listeCds.size(); i++) {
			CD courant = this.listeCds.get(i);
			// Si le sélecteur dit "vrai", on garde le CD
			if (s.garderCd(courant)) { [cite: 312]
				resultat.add(courant);
			}
		}
		return resultat;
	}
}
