package defpackage;

import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class bm3 {
    public static cm3 a(String str) {
        if (str == null) {
            return cm3.DEFAULT;
        }
        try {
            return cm3.valueOf(str);
        } catch (IllegalArgumentException e) {
            Log.e("[Purchases] - ERROR", "Invalid CustomerInfo original source deserializing from cache", e);
            return cm3.DEFAULT;
        }
    }
}
