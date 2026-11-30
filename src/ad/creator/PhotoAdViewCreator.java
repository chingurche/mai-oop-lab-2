package ad.creator;

import ad.AdView;
import ad.PhotoAdView;
import media.Photo;

public class PhotoAdViewCreator extends AdViewCreator {
    private final Photo photo;
    private final String description;

    public PhotoAdViewCreator(String link, String advertiser, String INN, int targetViews, Photo photo, String desc) {
        super(link, advertiser, INN, targetViews);
        this.photo = photo;
        this.description = desc;
    }

    @Override
    public AdView doCreate() {
        return new PhotoAdView(getLink(), getAdvertiser(), getINN(), photo, description);
    }
}
