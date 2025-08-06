public class SteelBero extends Bero {
    private int beroHeight;

    public int getBeroHeight() {
        return beroHeight;
    }

    public void setBeroHeight(int beroHeight) {
        this.beroHeight = beroHeight;
    }

    public SteelBero(String beroType, String beroColour, int beroHeight) {
        super(beroType, beroColour); //calling parent constructor
        this.beroHeight = beroHeight;
    }

    public void calculatePrice() {
        switch (beroHeight) {
            case 3:
                setPrice(5000);
                break;
            case 5:
                setPrice(8000);
                break;
            case 7:
                setPrice(10000);
                break;

            default:
                setPrice(0); // handles unknown height
                break;
        }
    }
}
