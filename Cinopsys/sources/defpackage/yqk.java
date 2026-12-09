package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yqk implements vfg {
    public static final yqk t = new yqk();
    public final yfg q = new yfg(new zqk());

    public static boolean a() {
        return ((Boolean) zqk.a.get()).booleanValue();
    }

    public static boolean b() {
        return ((Boolean) zqk.b.get()).booleanValue();
    }

    @Override // defpackage.vfg
    public final Object get() {
        return (zqk) this.q.q;
    }
}
