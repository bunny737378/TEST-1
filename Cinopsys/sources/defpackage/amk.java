package defpackage;

import android.os.Build;
import dalvik.system.VMStack;

/* JADX INFO: loaded from: classes.dex */
public final class amk extends xlk {
    public static final uug b;

    static {
        try {
            Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", null);
            e9e.class.getName().equals(a());
        } catch (Throwable unused) {
        }
        String str = Build.FINGERPRINT;
        if (str != null) {
            "robolectric".equals(str);
        }
        b = new uug((byte) 7);
    }

    public static String a() {
        try {
            return VMStack.getStackClass2().getName();
        } catch (Throwable unused) {
            return null;
        }
    }
}
