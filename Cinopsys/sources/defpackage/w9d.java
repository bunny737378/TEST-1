package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public abstract class w9d {
    public static final String a;

    static {
        String str = Build.VERSION.RELEASE;
        if (str == null) {
            str = "";
        }
        a = str;
    }
}
