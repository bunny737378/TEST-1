package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class gu0 extends x97 {
    public static final /* synthetic */ long B = gf0.a.objectFieldOffset(gu0.class.getDeclaredField("_disposer$volatile"));
    public final /* synthetic */ iu0 A;
    private volatile /* synthetic */ Object _disposer$volatile;
    public final fy1 y;
    public md4 z;

    public gu0(iu0 iu0Var, fy1 fy1Var) {
        this.A = iu0Var;
        this.y = fy1Var;
    }

    @Override // defpackage.x97
    public final void n(Throwable th) throws mc4 {
        fy1 fy1Var = this.y;
        if (th != null) {
            mu5 mu5VarI = fy1Var.I(new vv2(th, false), null);
            if (mu5VarI != null) {
                fy1Var.D(mu5VarI);
                hu0 hu0Var = (hu0) gf0.a.getObjectVolatile(this, B);
                if (hu0Var != null) {
                    hu0Var.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = iu0.b;
        iu0 iu0Var = this.A;
        if (atomicIntegerFieldUpdater.decrementAndGet(iu0Var) == 0) {
            zy3[] zy3VarArr = iu0Var.a;
            ArrayList arrayList = new ArrayList(zy3VarArr.length);
            for (zy3 zy3Var : zy3VarArr) {
                arrayList.add(zy3Var.m());
            }
            fy1Var.f(arrayList);
        }
    }
}
