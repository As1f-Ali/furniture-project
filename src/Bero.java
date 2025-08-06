public abstract class Bero {
    protected String beroType;
    protected String beroColour;
    protected double price;

    public String getBeroType() {
        return beroType;
    }

    public String getBeroColour() {
        return beroColour;
    }

    public double getPrice() {
        return price;
    }

    public void setBeroType(String beroType) {
        this.beroType = beroType;
    }

    public void setBeroColour(String beroColour) {
        this.beroColour = beroColour;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public Bero(String beroType, String beroColour) {
        this.beroType = beroType;
        this.beroColour = beroColour;
    }

    public abstract void calculatePrice();
}
