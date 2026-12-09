package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class el extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ gl y;
    public final /* synthetic */ qk z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ el(gl glVar, qk qkVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = glVar;
        this.z = qkVar;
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
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
        }
        return ((el) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        qk qkVar = this.z;
        gl glVar = this.y;
        switch (b) {
            case 0:
                return new el(glVar, qkVar, ja3Var, (byte) 0);
            case 1:
                return new el(glVar, qkVar, ja3Var, (byte) 1);
            case 2:
                return new el(glVar, qkVar, ja3Var, (byte) 2);
            case 3:
                return new el(glVar, qkVar, ja3Var, (byte) 3);
            case 4:
                return new el(glVar, qkVar, ja3Var, (byte) 4);
            case 5:
                return new el(glVar, qkVar, ja3Var, (byte) 5);
            case 6:
                return new el(glVar, qkVar, ja3Var, (byte) 6);
            case 7:
                return new el(glVar, qkVar, ja3Var, (byte) 7);
            case 8:
                return new el(glVar, qkVar, ja3Var, (byte) 8);
            case 9:
                return new el(glVar, qkVar, ja3Var, (byte) 9);
            default:
                return new el(glVar, qkVar, ja3Var, (byte) 10);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        qk qkVar = this.z;
        gl glVar = this.y;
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
                zj zjVar = glVar.b;
                boolean z2 = ((hk) qkVar).a;
                this.x = true;
                return zjVar.b(z2, this) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z3 = this.x;
                if (z3) {
                    if (z3) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zj zjVar2 = glVar.b;
                boolean z4 = ((fk) qkVar).a;
                this.x = true;
                return zjVar2.a(z4, this) == jc3Var ? jc3Var : woiVar;
            case 2:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    zj zjVar3 = glVar.b;
                    boolean z6 = ((ik) qkVar).a;
                    this.x = true;
                    if (zjVar3.c(z6, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                glVar.g.b();
                return woiVar;
            case 3:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    u7k u7kVar = glVar.e;
                    int i = ((pk) qkVar).a;
                    this.x = true;
                    if (u7kVar.f(i, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                glVar.g.a();
                return woiVar;
            case 4:
                boolean z8 = this.x;
                if (z8) {
                    if (z8) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                l0f l0fVar = glVar.c;
                boolean z9 = ((gk) qkVar).a;
                this.x = true;
                return l0fVar.c(z9, this) == jc3Var ? jc3Var : woiVar;
            case 5:
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    l0f l0fVar2 = glVar.c;
                    boolean z11 = ((mk) qkVar).a;
                    this.x = true;
                    if (l0fVar2.j(z11, this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                glVar.g.a();
                return woiVar;
            case 6:
                boolean z12 = this.x;
                if (z12) {
                    if (z12) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zsg zsgVar = glVar.d;
                wv0 wv0Var = ((zk) glVar.h.getValue()).l;
                boolean z13 = ((kk) qkVar).a;
                this.x = true;
                return zsgVar.e0(wv0Var, z13, this) == jc3Var ? jc3Var : woiVar;
            case 7:
                boolean z14 = this.x;
                if (z14) {
                    if (z14) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zsg zsgVar2 = glVar.d;
                boolean z15 = ((ok) qkVar).a;
                this.x = true;
                return zsgVar2.t0(z15, this) == jc3Var ? jc3Var : woiVar;
            case 8:
                boolean z16 = this.x;
                if (z16) {
                    if (z16) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zsg zsgVar3 = glVar.d;
                wv0 wv0Var2 = ((zk) glVar.h.getValue()).l;
                boolean z17 = ((nk) qkVar).a;
                this.x = true;
                return zsgVar3.s0(wv0Var2, z17, this) == jc3Var ? jc3Var : woiVar;
            case 9:
                boolean z18 = this.x;
                if (z18) {
                    if (z18) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zj zjVar4 = glVar.b;
                boolean z19 = ((lk) qkVar).a;
                this.x = true;
                return zjVar4.f(z19, this) == jc3Var ? jc3Var : woiVar;
            default:
                boolean z20 = this.x;
                if (z20) {
                    if (z20) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                zj zjVar5 = glVar.b;
                boolean z21 = ((jk) qkVar).a;
                this.x = true;
                return zjVar5.d(z21, this) == jc3Var ? jc3Var : woiVar;
        }
    }
}
