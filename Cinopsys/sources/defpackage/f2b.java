package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f2b extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ u2b y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f2b(u2b u2bVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = u2bVar;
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
        return ((f2b) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        switch (this.w) {
            case 0:
                return new f2b(this.y, ja3Var, (byte) 0);
            case 1:
                return new f2b(this.y, ja3Var, (byte) 1);
            default:
                return new f2b(this.y, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objF;
        Object objF2;
        byte b = this.w;
        u2b u2bVar = this.y;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        ja3 ja3Var = null;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    v2b v2bVar = w2b.a;
                    if (((c4b) u2bVar.e.u).h() - 1 < 0 || (objF = u2bVar.f(((c4b) u2bVar.e.u).h() - 1, ayc.e0(0.0f, 0.0f, null, 7), this)) != jc3Var) {
                        objF = woiVar;
                    }
                    if (objF == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    v2b v2bVar2 = w2b.a;
                    if (((c4b) u2bVar.e.u).h() + 1 >= u2bVar.m() || (objF2 = u2bVar.f(((c4b) u2bVar.e.u).h() + 1, ayc.e0(0.0f, 0.0f, null, 7), this)) != jc3Var) {
                        objF2 = woiVar;
                    }
                    if (objF2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    Object objB = u2bVar.b(k4a.q, new sy(2, ja3Var, (byte) 6), this);
                    if (objB != jc3Var) {
                        objB = woiVar;
                    }
                    if (objB == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
