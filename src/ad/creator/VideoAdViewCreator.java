package ad.creator;

import ad.AdView;
import ad.VideoAdView;
import media.Video;
import media.VideoPlayer;

public class VideoAdViewCreator extends AdViewCreator {
    private final Video video;
    private final VideoPlayer videoPlayer;

    public VideoAdViewCreator(String link, String advertiser, String INN, int targetViews, Video video, VideoPlayer videoPlayer) {
        super(link, advertiser, INN, targetViews);
        this.video = video;
        this.videoPlayer = videoPlayer;
    }

    @Override
    public AdView doCreate() {
        return new VideoAdView(getLink(), getAdvertiser(), getINN(), video, videoPlayer);
    }
}
