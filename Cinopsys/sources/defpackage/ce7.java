package defpackage;

import android.util.Log;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ce7 {
    public final HashMap a = new HashMap();
    public final short b;

    /* JADX WARN: Multi-variable type inference failed */
    public ce7(int i) {
        this.b = i;
    }

    public static String a(int i, String str) {
        if (str != null) {
            str = str.trim();
            if (str.length() > i) {
                return str.substring(0, i);
            }
        }
        return str;
    }

    public final synchronized boolean b(String str) {
        boolean zEquals;
        String strA = a(this.b, "com.crashlytics.version-control-info");
        if (this.a.size() >= 64 && !this.a.containsKey(strA)) {
            Log.w("FirebaseCrashlytics", "Ignored entry \"com.crashlytics.version-control-info\" when adding custom keys. Maximum allowable: 64", null);
            return false;
        }
        String strA2 = a(this.b, str);
        String str2 = (String) this.a.get(strA);
        String str3 = iv2.a;
        if (str2 == null) {
            zEquals = strA2 == null;
        } else {
            zEquals = str2.equals(strA2);
        }
        if (zEquals) {
            return false;
        }
        this.a.put(strA, strA2);
        return true;
    }

    public final synchronized void c(Map map) {
        int i = 0;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                throw new IllegalArgumentException("Custom attribute key must not be null.");
            }
            String strA = a(this.b, str);
            if (this.a.size() < 64 || this.a.containsKey(strA)) {
                String str2 = (String) entry.getValue();
                this.a.put(strA, str2 == null ? "" : a(this.b, str2));
            } else {
                i++;
            }
        }
        if (i > 0) {
            Log.w("FirebaseCrashlytics", "Ignored " + i + " entries when adding custom keys. Maximum allowable: 64", null);
        }
    }
}
