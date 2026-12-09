package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class x0 {
    public static final x0 c;
    public static final x0 d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (t1.x) {
            d = null;
            c = null;
        } else {
            d = new x0(false, null);
            c = new x0(true, null);
        }
    }

    public x0(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
