package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class i0a extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public byte x;
    public final /* synthetic */ l0a y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i0a(l0a l0aVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = l0aVar;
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
        return ((i0a) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        l0a l0aVar = this.y;
        switch (b) {
            case 0:
                return new i0a(l0aVar, ja3Var, (byte) 0);
            case 1:
                return new i0a(l0aVar, ja3Var, (byte) 1);
            default:
                return new i0a(l0aVar, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        l0a l0aVar = this.y;
        switch (b) {
            case 0:
                byte b2 = this.x;
                if (b2 != 0) {
                    if (b2 == 1 || b2 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                String str = l0aVar.z;
                boolean z = l0aVar.B;
                x7j x7jVar = l0aVar.g;
                if (z) {
                    this.x = (byte) 1;
                    if (x7jVar.h(this, str, true) != jc3Var) {
                        return woiVar;
                    }
                } else {
                    this.x = (byte) 2;
                    if (x7jVar.g(this, str, true) != jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
            case 1:
                byte b3 = this.x;
                if (b3 != 0) {
                    if (b3 == 1 || b3 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                String str2 = l0aVar.z;
                boolean z2 = l0aVar.B;
                lxc lxcVar = l0aVar.j;
                if (z2) {
                    this.x = (byte) 1;
                    if (lxcVar.C(this, str2, true) != jc3Var) {
                        return woiVar;
                    }
                } else {
                    this.x = (byte) 2;
                    if (lxcVar.z(this, str2, true) != jc3Var) {
                        return woiVar;
                    }
                }
                return jc3Var;
            default:
                byte b4 = this.x;
                if (b4 == 0) {
                    d26.N(obj);
                    sv2 sv2Var = l0aVar.H;
                    this.x = (byte) 1;
                    if (sv2Var.C(this) != jc3Var) {
                    }
                    return jc3Var;
                }
                if (b4 != 1) {
                    if (b4 == 2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                sv2 sv2Var2 = l0aVar.I;
                this.x = (byte) 2;
                if (sv2Var2.C(this) != jc3Var) {
                    return woiVar;
                }
                return jc3Var;
        }
    }
}
