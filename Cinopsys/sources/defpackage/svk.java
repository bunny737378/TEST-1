package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class svk {
    public static final svk c;
    public static final svk d;
    public final boolean a;
    public final RuntimeException b;

    static {
        if (awk.x) {
            d = null;
            c = null;
        } else {
            d = new svk(false, null);
            c = new svk(true, null);
        }
    }

    public svk(boolean z, RuntimeException runtimeException) {
        this.a = z;
        this.b = runtimeException;
    }
}
