public class DrinkEntry {

    private String drinkName;
    private String drinkType;
    private int rating;
    private String flavorOverview;
    private String review;

    public DrinkEntry(String drinkName, String drinkType, int rating, String flavorOverview, String review) {
        this.drinkName = drinkName;
        this.drinkType = drinkType;
        this.rating = rating;
        this.flavorOverview = flavorOverview;
        this.review = review;
    }

    @Override
    public String toString() {
        return drinkName + " (" + drinkType + ") - " + rating + "/5\n"
                + "   Flavor: " + flavorOverview + "\n"
                + "   Review: " + review;
    }
}
