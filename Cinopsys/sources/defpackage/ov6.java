package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;

/* JADX INFO: loaded from: classes.dex */
public abstract class ov6 {
    public static final w25 a = new w25(kgi.a);
    public static final w25 b = new w25(ewi.b);
    public static final w25 c = new w25(null);
    public static final w25 d;
    public static final w25 e;
    public static final w25 f;
    public static final w25 g;
    public static final w25 h;

    static {
        Boolean bool = Boolean.TRUE;
        d = new w25(bool);
        e = new w25(null);
        f = new w25(bool);
        g = new w25(bool);
        h = new w25(Boolean.FALSE);
    }

    public static final void a(hv6 hv6Var) {
        hv6Var.b().a(g, Boolean.FALSE);
    }

    public static final Bitmap.Config b(yra yraVar) {
        return (Bitmap.Config) leg.q0(yraVar, b);
    }

    public static final ColorSpace c(yra yraVar) {
        return fn2.d(leg.q0(yraVar, c));
    }
}
