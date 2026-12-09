package defpackage;

import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class r0i extends ojg implements gt5 {
    public final /* synthetic */ f1i A;
    public final /* synthetic */ u38 B;
    public final /* synthetic */ AtomicInteger C;
    public boolean w;
    public final /* synthetic */ wci x;
    public final /* synthetic */ AtomicInteger y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0i(wci wciVar, AtomicInteger atomicInteger, int i, f1i f1iVar, u38 u38Var, AtomicInteger atomicInteger2, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = wciVar;
        this.y = atomicInteger;
        this.z = i;
        this.A = f1iVar;
        this.B = u38Var;
        this.C = atomicInteger2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((r0i) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new r0i(this.x, this.y, this.z, this.A, this.B, this.C, ja3Var);
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z = this.w;
        if (!z) {
            d26.N(obj);
            this.x.g(new Integer(this.y.addAndGet(1)), new Integer(this.z), null);
            this.w = true;
            Set set = f1i.r;
            Object objC = this.A.c(this.B, this.C, this);
            jc3 jc3Var = jc3.q;
            if (objC == jc3Var) {
                return jc3Var;
            }
        } else {
            if (!z) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
