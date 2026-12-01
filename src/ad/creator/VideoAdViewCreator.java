package ad.creator;

import ad.AdView;
import ad.VideoAdView;
import media.Video;
import media.VideoPlayer;
import media.VideoSkipButton;

public class VideoAdViewCreator extends AdViewCreator {
    private final Video video;
    private final VideoPlayer videoPlayer;
    private final VideoSkipButton skipButton;

    public VideoAdViewCreator(
            String link, String advertiser, String INN, int targetViews,
            Video video, VideoPlayer videoPlayer, VideoSkipButton skipButton) {
        super(link, advertiser, INN, targetViews);
        this.video = video;
        this.videoPlayer = videoPlayer;
        this.skipButton = skipButton;
    }

    @Override
    protected AdView doCreate() {
        return new VideoAdView(
                getLink(), getAdvertiser(), getINN(),
                video, videoPlayer, skipButton);
    }
}
