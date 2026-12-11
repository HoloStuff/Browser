package android.webkit;

public abstract class BrowserDownloadListener implements DownloadListener {
    public abstract void onDownloadStart(String url, String userAgent,
            String contentDisposition, String mimetype, String referer, long contentLength);

    @Override
    public void onDownloadStart(String url, String userAgent,
            String contentDisposition, String mimetype, long contentLength) {
        onDownloadStart(url, userAgent, contentDisposition, mimetype, null, contentLength);
    }
}
