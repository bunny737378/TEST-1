package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class op1 extends fu5 implements vt5 {
    public static final op1 z = new op1(3, rp1.class, "processResultSelectReceiveCatching", "processResultSelectReceiveCatching(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        rp1 rp1Var = (rp1) obj;
        AtomicLongFieldUpdater atomicLongFieldUpdater = rp1.u;
        rp1Var.getClass();
        if (obj3 == tp1.l) {
            obj3 = new h42(rp1Var.m());
        }
        return new j42(obj3);
    }
}
