package defpackage;

import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class g86 {
    public static final boolean a;
    public static final float b;
    public static final float c;
    public static final float d;

    static {
        a = Build.VERSION.SDK_INT >= 33;
        b = 24.0f;
        c = 20.0f;
        d = 28.0f;
    }
}
