package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kqk implements vfg {
    public static final kqk t = new kqk();
    public final yfg q = new yfg(new lqk());

    public static void a() {
    }

    public static String b() {
        return (String) lqk.a.get();
    }

    public static boolean c() {
        return ((Boolean) lqk.b.get()).booleanValue();
    }

    @Override // defpackage.vfg
    public final Object get() {
        return (lqk) this.q.q;
    }
}
