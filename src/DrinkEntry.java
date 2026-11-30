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

    public String getDrinkName() {
        return drinkName;
    }

    public int getRating() {
        return rating;
    }

    // Checking every text field, so searching "nutty" finds a drink whether the word is in
    // its flavor, review, name, or type. Lowercasing both sides since 
    // java has no containsIgnoreCase().
    public boolean matches(String keyword) {
        String word = keyword.toLowerCase();
        return drinkName.toLowerCase().contains(word)
                || drinkType.toLowerCase().contains(word)
                || flavorOverview.toLowerCase().contains(word)
                || review.toLowerCase().contains(word);
    }

    @Override
    public String toString() {
        return drinkName + " (" + drinkType + ") - " + rating + "/5\n"
                + "   Flavor: " + flavorOverview + "\n"
                + "   Review: " + review;
    }
}
