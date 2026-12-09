package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class ho2 extends ojg implements ut5 {
    public final /* synthetic */ rp1 A;
    public boolean w;
    public final /* synthetic */ rg5[] x;
    public final /* synthetic */ int y;
    public final /* synthetic */ AtomicInteger z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho2(rg5[] rg5VarArr, int i, AtomicInteger atomicInteger, rp1 rp1Var, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = rg5VarArr;
        this.y = i;
        this.z = atomicInteger;
        this.A = rp1Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((ho2) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new ho2(this.x, this.y, this.z, this.A, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        AtomicInteger atomicInteger = this.z;
        rp1 rp1Var = this.A;
        try {
            if (!z) {
                d26.N(obj);
                rg5[] rg5VarArr = this.x;
                int i = this.y;
                rg5 rg5Var = rg5VarArr[i];
                go2 go2Var = new go2(rp1Var, i);
                this.w = true;
                Object objA = rg5Var.a(go2Var, this);
                jc3 jc3Var = jc3.q;
                if (objA == jc3Var) {
                    return jc3Var;
                }
            } else {
                if (!z) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
            }
            if (atomicInteger.decrementAndGet() == 0) {
                rp1Var.d(null);
            }
            return woi.a;
        } catch (Throwable th) {
            if (atomicInteger.decrementAndGet() == 0) {
                rp1Var.d(null);
            }
            throw th;
        }
    }
}
