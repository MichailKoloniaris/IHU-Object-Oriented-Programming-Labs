public interface ProsPolisi {
    // Returns the description of the item
    String getPerigrafi();

    // Returns the catalogue price in cents
    int getTimiKatalogou();

    // Returns the lowest acceptable price in cents, as a percentage of the catalogue price
    int getElaxistiTimi(double pososto);
}
