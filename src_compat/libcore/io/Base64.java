package libcore.io;

public final class Base64 {
    private Base64() {}

    public static byte[] decode(byte[] in) {
        return android.util.Base64.decode(in, android.util.Base64.DEFAULT);
    }

    public static byte[] decode(byte[] in, int len) {
        return android.util.Base64.decode(in, 0, len, android.util.Base64.DEFAULT);
    }

    public static String encode(byte[] in) {
        return android.util.Base64.encodeToString(in, android.util.Base64.NO_WRAP);
    }
}
