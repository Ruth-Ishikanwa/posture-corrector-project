package be.kdg.integration3.spinealign.dataprocessing;

public enum Categories {
    VERY_BAD("very bad"), BAD("bad"), OK("ok"), GOOD("good"), VERY_GOOD("very good");
    public String value;

    Categories(String value) {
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
        return "Categories{" +
                "value='" + value + '\'' +
                "} " + super.toString();
    }
}
