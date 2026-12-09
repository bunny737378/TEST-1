package defpackage;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class jpf extends ojg implements gt5 {
    public final /* synthetic */ ih0 A;
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ lpf y;
    public final /* synthetic */ y0f z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jpf(lpf lpfVar, y0f y0fVar, ih0 ih0Var, ja3 ja3Var, byte b) {
        super(1, ja3Var);
        this.w = b;
        this.y = lpfVar;
        this.z = y0fVar;
        this.A = ih0Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ja3 ja3Var = (ja3) obj;
        switch (b) {
            case 0:
                break;
        }
        return ((jpf) t(ja3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        switch (this.w) {
            case 0:
                return new jpf(this.y, this.z, this.A, ja3Var, (byte) 0);
            default:
                return new jpf(this.y, this.z, this.A, ja3Var, (byte) 1);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        ih0 ih0Var = this.A;
        y0f y0fVar = this.z;
        lpf lpfVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    ate ateVar = lpfVar.c;
                    String str = y0fVar.a;
                    gu3 gu3Var = gu3.a;
                    long jA = gu3.A();
                    this.x = true;
                    if (ateVar.Q(jA, this, str) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ((AtomicInteger) ih0Var.e).addAndGet(1);
                return woiVar;
            default:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    ate ateVar2 = lpfVar.c;
                    String str2 = y0fVar.a;
                    gu3 gu3Var2 = gu3.a;
                    long jA2 = gu3.A();
                    this.x = true;
                    if (ateVar2.Q(jA2, this, str2) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                ((AtomicInteger) ih0Var.e).addAndGet(1);
                return woiVar;
        }
    }
}
