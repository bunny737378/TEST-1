package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wz9 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ l0a y;
    public final /* synthetic */ boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wz9(l0a l0aVar, boolean z, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = l0aVar;
        this.z = z;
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
        return ((wz9) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        l0a l0aVar = this.y;
        boolean z = this.z;
        switch (b) {
            case 0:
                return new wz9(l0aVar, z, ja3Var, (byte) 0);
            case 1:
                return new wz9(l0aVar, z, ja3Var, (byte) 1);
            default:
                return new wz9(z, l0aVar, ja3Var);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        boolean z = this.z;
        jc3 jc3Var = jc3.q;
        l0a l0aVar = this.y;
        byte b2 = 1;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    return l0aVar.C(z, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z2) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    return l0aVar.C(z, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z3) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z4 = this.x;
                if (z4) {
                    if (z4) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                h0a h0aVar = new h0a(l0aVar, ja3Var, (byte) 0);
                h0a h0aVar2 = new h0a(l0aVar, ja3Var, b2);
                this.x = true;
                return we6.b(z, h0aVar, h0aVar2, this) == jc3Var ? jc3Var : woiVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz9(boolean z, l0a l0aVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.w = (byte) 2;
        this.z = z;
        this.y = l0aVar;
    }
}
