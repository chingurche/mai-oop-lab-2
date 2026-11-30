package ad;

import media.Photo;

import java.awt.*;

public class PhotoAdView extends AdView {
    private final Photo photo;
    private final String description;

    public PhotoAdView(String link, String advertiser, String INN, Photo photo, String desc) {
        super(link, advertiser, INN);
        this.photo = photo;
        this.description = desc;
    }

    public void Display() {
        photo.Display();
        System.out.println(description);
        System.out.println(getLink() + "↗");
        System.out.println(getAdvertiser() + "    ИНН: " + getINN());
    }
}
