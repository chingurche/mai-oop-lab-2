package ad;

import media.Video;
import media.VideoPlayer;
import media.VideoSkipButton;

import java.awt.*;

public class VideoAdView extends AdView {
    private final Video video;
    private final VideoPlayer videoPlayer;
    private final VideoSkipButton skipButton;

    public VideoAdView(
            String link, String advertiser, String INN,
            Video video, VideoPlayer videoPlayer, VideoSkipButton skipButton) {
        super(link, advertiser, INN);
        this.video = video;
        this.videoPlayer = videoPlayer;
        this.skipButton = skipButton;
    }

    @Override
    public void DisplayContent() {
        skipButton.Display();
        video.Display();
        videoPlayer.Display();
    }
}
