package ad;

import media.Photo;
import media.PhotoCloseButton;

import java.awt.*;

public class PhotoAdView extends AdView {
    private final Photo photo;
    private final String description;
    private final PhotoCloseButton closeButton;

    public PhotoAdView(
            String link, String advertiser, String INN,
            Photo photo, String description, PhotoCloseButton closeButton) {
        super(link, advertiser, INN);
        this.photo = photo;
        this.description = description;
        this.closeButton = closeButton;
    }

    @Override
    public void DisplayContent() {
        closeButton.Display();
        photo.Display();
        System.out.println(description);
    }
}
