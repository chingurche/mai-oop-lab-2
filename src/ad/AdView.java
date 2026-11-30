package ad;

public abstract class AdView {
    private final String link;
    private final String advertiser;
    private final String INN;

    public AdView(String link, String advertiser, String INN) {
        this.link = link;
        this.advertiser = advertiser;
        this.INN = INN;
    }

    protected String getLink() { return link; }

    protected String getAdvertiser() { return advertiser; }

    protected String getINN() { return INN; }

    public abstract void Display();
}
