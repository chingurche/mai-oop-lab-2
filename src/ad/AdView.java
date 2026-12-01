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

    protected abstract void DisplayContent();

    private void DisplayInfo() {
        System.out.println(link + "↗");
        System.out.println(advertiser + "    " + "ИНН: " + INN);
    }

    public final void DisplayAll() {
        DisplayContent();
        DisplayInfo();
    }
}
