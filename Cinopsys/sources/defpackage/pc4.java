package defpackage;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes.dex */
public final class pc4 extends bpd {
    public static final /* synthetic */ long x = gf0.a.objectFieldOffset(pc4.class.getDeclaredField("_decision$volatile"));
    private volatile /* synthetic */ int _decision$volatile;

    @Override // defpackage.bpd, defpackage.da7
    public final void A(Object obj) throws mc4 {
        while (true) {
            Unsafe unsafe = gf0.a;
            long j = x;
            int intVolatile = unsafe.getIntVolatile(this, j);
            if (intVolatile != 0) {
                if (intVolatile == 1) {
                    oc4.a(ayc.J(this.w), tl8.L(obj));
                    return;
                } else {
                    ds.r("Already resumed");
                    return;
                }
            }
            pc4 pc4Var = this;
            if (unsafe.compareAndSwapInt(pc4Var, j, 0, 2)) {
                return;
            } else {
                this = pc4Var;
            }
        }
    }

    @Override // defpackage.bpd, defpackage.da7
    public final void k(Object obj) throws mc4 {
        A(obj);
    }
}
