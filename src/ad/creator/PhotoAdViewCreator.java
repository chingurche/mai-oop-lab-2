package ad.creator;

import ad.AdView;
import ad.PhotoAdView;
import media.Photo;
import media.PhotoCloseButton;

public class PhotoAdViewCreator extends AdViewCreator {
    private final Photo photo;
    private final String description;
    private final PhotoCloseButton closeButton;

    public PhotoAdViewCreator(
            String link, String advertiser, String INN, int targetViews,
            Photo photo, String description, PhotoCloseButton closeButton) {
        super(link, advertiser, INN, targetViews);
        this.photo = photo;
        this.description = description;
        this.closeButton = closeButton;
    }

    @Override
    protected AdView doCreate() {
        return new PhotoAdView(
                getLink(), getAdvertiser(), getINN(),
                photo, description, closeButton
        );
    }
}
