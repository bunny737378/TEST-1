package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zd0 extends ul8 {
    public static volatile zd0 g;
    public static final yd0 h = new yd0((byte) 0);
    public final my3 f = new my3();

    public static zd0 k0() {
        if (g != null) {
            return g;
        }
        synchronized (zd0.class) {
            if (g == null) {
                g = new zd0();
            }
        }
        return g;
    }
}
