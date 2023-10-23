package be.kdg.integration3.spinealign.usermanagement;

public enum Rating {
    //somehow display this as stars
    ONE_STAR("1 star"),TWO_STARS("2 stars"),THREE_STARS("3 stars"),FOUR_STARS("4 stars"),FIVE_STARS("5 stars");
    public String value;

    Rating(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override
    public String toString() {
        return "Rating{" +
                "value='" + value + '\'' +
                "} " + super.toString();
    }
}
