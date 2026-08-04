package org.example.clientsoap.dto;

/**
 * DTO client : copie manuelle de la structure JSON exposée par le serveur REST.
 * Comme indiqué dans le document (Cas 4 — RestClient), RestClient modernise
 * la syntaxe d'appel, pas la sécurité du contrat : ce DTO reste écrit à la main.
 */
public class ProductDTO {

    private Long id;
    private String nom;
    private Double prix;
    private Integer quantite;

    public ProductDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Double getPrix() {
        return prix;
    }

    public void setPrix(Double prix) {
        this.prix = prix;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    @Override
    public String toString() {
        return "ProductDTO{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", prix=" + prix +
                ", quantite=" + quantite +
                '}';
    }
}
