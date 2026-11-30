package ad.creator;

import ad.AdView;

public abstract class AdViewCreator {
    private final String link;
    private final String advertiser;
    private final String INN;
    private final int targetViews;
    private int totalViews = 0;

    public AdViewCreator(String link, String advertiser, String INN, int targetViews) {
        this.link = link;
        this.advertiser = advertiser;
        this.INN = INN;

        if (targetViews < 1) throw new IllegalStateException("Лимит показов должен быть натуральным числом");
        this.targetViews = targetViews;
    }

    protected String getLink() { return link; }

    protected String getAdvertiser() { return advertiser; }

    protected String getINN() { return INN; }

    public final AdView Create() {
        if (totalViews >= targetViews) {
            throw new IllegalStateException("Лимит показов исчерпан для рекламодателя: " + advertiser);
        }
        totalViews++;
        return doCreate();
    }

    protected abstract AdView doCreate();
}
