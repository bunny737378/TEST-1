package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w0 {
    public static final w0 c;
    public static final w0 d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (s1.w) {
            d = null;
            c = null;
        } else {
            d = new w0(false, null);
            c = new w0(true, null);
        }
    }

    public w0(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
