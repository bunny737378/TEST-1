package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mp1 extends fu5 implements vt5 {
    public static final mp1 z = new mp1(3, rp1.class, "processResultSelectReceive", "processResultSelectReceive(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) throws Throwable {
        rp1 rp1Var = (rp1) obj;
        AtomicLongFieldUpdater atomicLongFieldUpdater = rp1.u;
        rp1Var.getClass();
        if (obj3 != tp1.l) {
            return obj3;
        }
        throw rp1Var.p();
    }
}
