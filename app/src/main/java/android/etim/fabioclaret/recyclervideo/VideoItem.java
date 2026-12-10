package android.etim.fabioclaret.recyclervideo;

public class VideoItem {
    private String title;
    private String videoId;

    public VideoItem(String title, String videoId) {
        this.title = title;
        this.videoId = videoId;
    }

    public String getVideoId() {
        return videoId;
    }

    public void setVideoId(String videoId) {
        this.videoId = videoId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}
