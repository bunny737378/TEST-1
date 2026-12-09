package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class z87 extends x97 {
    public static final /* synthetic */ long z = gf0.a.objectFieldOffset(z87.class.getDeclaredField("_invoked$volatile"));
    private volatile /* synthetic */ int _invoked$volatile;
    public final gt5 y;

    public z87(gt5 gt5Var) {
        this.y = gt5Var;
    }

    @Override // defpackage.x97
    public final boolean m() {
        return true;
    }

    @Override // defpackage.x97
    public final void n(Throwable th) {
        if (gf0.a.compareAndSwapInt(this, z, 0, 1)) {
            this.y.j(th);
        }
    }
}
