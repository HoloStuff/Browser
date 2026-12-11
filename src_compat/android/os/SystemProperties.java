package android.os;

import java.lang.reflect.Method;

public class SystemProperties {
    public static String get(String key) {
        return get(key, "");
    }

    public static String get(String key, String def) {
        try {
            Class<?> c = Class.forName("android.os.SystemProperties");
            Method m = c.getMethod("get", String.class, String.class);
            return (String) m.invoke(null, key, def);
        } catch (Throwable t) {
            return def;
        }
    }

    public static int getInt(String key, int def) {
        try {
            Class<?> c = Class.forName("android.os.SystemProperties");
            Method m = c.getMethod("getInt", String.class, int.class);
            return (Integer) m.invoke(null, key, def);
        } catch (Throwable t) {
            return def;
        }
    }

    public static boolean getBoolean(String key, boolean def) {
        try {
            Class<?> c = Class.forName("android.os.SystemProperties");
            Method m = c.getMethod("getBoolean", String.class, boolean.class);
            return (Boolean) m.invoke(null, key, def);
        } catch (Throwable t) {
            return def;
        }
    }
}
