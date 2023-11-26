    package be.kdg.integration3.spinealign.model.usermanagement;

    import be.kdg.integration3.spinealign.model.dataprocessing.Categories;
    import be.kdg.integration3.spinealign.model.dataprocessing.Measurement;

    import java.time.LocalDate;

    public class Notification {
        private String message;
        private Categories category;

        public Notification() {
        }

        public Notification(String message) {
            this.message = message;
        }

        public enum Categories {
            UNKNOWN("unknown"), VERY_BAD("very bad"), BAD("bad"), OK("ok"), GOOD("good"), VERY_GOOD("very good");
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
                return value;
            }

        }


        public String getMessage() {
            return message;
        }

        public void setMessage(String message) {
            this.message = message;
        }

        public Categories getCategory() {
            return category;
        }

        public void setCategory(Categories category) {
            this.category = category;
        }

        @Override
        public String toString() {
            return "Notification:\n message : " + message + " \ncategory : " + category;
        }
    }
