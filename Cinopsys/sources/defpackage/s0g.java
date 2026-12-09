package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class s0g extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ t0g y;
    public final /* synthetic */ i0g z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ s0g(t0g t0gVar, i0g i0gVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = t0gVar;
        this.z = i0gVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((s0g) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        i0g i0gVar = this.z;
        t0g t0gVar = this.y;
        switch (b) {
            case 0:
                return new s0g(t0gVar, i0gVar, ja3Var, (byte) 0);
            case 1:
                return new s0g(t0gVar, i0gVar, ja3Var, (byte) 1);
            default:
                return new s0g(t0gVar, i0gVar, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        i0g i0gVar = this.z;
        t0g t0gVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                Integer num = (Integer) t0gVar.h.get(i0gVar);
                int iIntValue = num != null ? num.intValue() : 1;
                this.x = true;
                return t0gVar.f(i0gVar, iIntValue + 1, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    return t0gVar.f(i0gVar, 1, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    return t0gVar.f(i0gVar, 1, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
