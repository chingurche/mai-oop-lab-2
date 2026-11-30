package ad;

import media.Video;
import media.VideoPlayer;

import java.awt.*;

public class VideoAdView extends AdView {
    private final Video video;
    private final VideoPlayer videoPlayer;

    public VideoAdView(String link, String advertiser, String INN, Video video, VideoPlayer videoPlayer) {
        super(link, advertiser, INN);
        this.video = video;
        this.videoPlayer = videoPlayer;
    }

    public void Display() {
        video.Display();
        videoPlayer.Display();
        System.out.println(getLink() + "↗");
        System.out.println(getAdvertiser() + "    " + "ИНН: " + getINN());
    }
}
