package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kta extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ fua y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kta(fua fuaVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = fuaVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 3:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 4:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 5:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 6:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 7:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 8:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 9:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 10:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 11:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 12:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 14:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                kta ktaVar = new kta(this.y, (ja3) obj2, (byte) 14);
                ktaVar.x = zBooleanValue;
                ktaVar.x(woiVar);
                return woiVar;
            case 15:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                return ((kta) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        fua fuaVar = this.y;
        switch (b) {
            case 0:
                return new kta(fuaVar, ja3Var, (byte) 0);
            case 1:
                return new kta(fuaVar, ja3Var, (byte) 1);
            case 2:
                return new kta(fuaVar, ja3Var, (byte) 2);
            case 3:
                return new kta(fuaVar, ja3Var, (byte) 3);
            case 4:
                return new kta(fuaVar, ja3Var, (byte) 4);
            case 5:
                return new kta(fuaVar, ja3Var, (byte) 5);
            case 6:
                return new kta(fuaVar, ja3Var, (byte) 6);
            case 7:
                return new kta(fuaVar, ja3Var, (byte) 7);
            case 8:
                return new kta(fuaVar, ja3Var, (byte) 8);
            case 9:
                return new kta(fuaVar, ja3Var, (byte) 9);
            case 10:
                return new kta(fuaVar, ja3Var, (byte) 10);
            case 11:
                return new kta(fuaVar, ja3Var, (byte) 11);
            case 12:
                return new kta(fuaVar, ja3Var, (byte) 12);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                return new kta(fuaVar, ja3Var, (byte) 13);
            case 14:
                kta ktaVar = new kta(fuaVar, ja3Var, (byte) 14);
                ktaVar.x = ((Boolean) obj).booleanValue();
                return ktaVar;
            case 15:
                return new kta(fuaVar, ja3Var, (byte) 15);
            default:
                return new kta(fuaVar, ja3Var, (byte) 16);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        fua fuaVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    l5g l5gVar = fuaVar.c.n;
                    ita itaVar = new ita(fuaVar, (byte) 1);
                    this.x = true;
                    if (l5gVar.a(itaVar, this) == jc3Var) {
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
                    if (fuaVar.p(this) == jc3Var) {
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
            case 2:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    if (fuaVar.g(this) == jc3Var) {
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
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.x = true;
                    if (fuaVar.m(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 4:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    this.x = true;
                    if (fuaVar.k(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z5) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 5:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    this.x = true;
                    if (fuaVar.o(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 6:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    this.x = true;
                    if (fuaVar.j(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z7) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 7:
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    this.x = true;
                    if (fuaVar.r(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z8) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 8:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    this.x = true;
                    if (fuaVar.f(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z9) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 9:
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    this.x = true;
                    if (fuaVar.h(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z10) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 10:
                boolean z11 = this.x;
                if (!z11) {
                    d26.N(obj);
                    this.x = true;
                    if (fuaVar.q(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z11) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 11:
                boolean z12 = this.x;
                if (!z12) {
                    d26.N(obj);
                    this.x = true;
                    if (fuaVar.l(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z12) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 12:
                boolean z13 = this.x;
                if (!z13) {
                    d26.N(obj);
                    this.x = true;
                    if (fuaVar.i(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z13) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                boolean z14 = this.x;
                if (!z14) {
                    d26.N(obj);
                    wv0 wv0Var = fuaVar.b;
                    ita itaVar2 = new ita(fuaVar, (byte) 2);
                    this.x = true;
                    itaVar2.m(wv0Var, this);
                    if (woiVar == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z14) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            case 14:
                boolean z15 = this.x;
                d26.N(obj);
                n5g n5gVar = fuaVar.q;
                while (true) {
                    Object value = n5gVar.getValue();
                    boolean z16 = z15;
                    if (n5gVar.i(value, fta.a((fta) value, false, false, false, false, false, false, false, false, false, null, null, false, null, null, null, null, false, null, null, null, null, false, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, false, false, z16, null, false, null, null, null, null, false, false, false, null, null, -1, 262079))) {
                        return woiVar;
                    }
                    z15 = z16;
                }
                break;
            case 15:
                boolean z17 = this.x;
                if (!z17) {
                    d26.N(obj);
                    rg5 rg5VarA0 = leg.a0(new my0(fuaVar.q, fuaVar, (byte) 14));
                    ita itaVar3 = new ita(fuaVar, (byte) 3);
                    this.x = true;
                    Object objA = rg5VarA0.a(new u91(itaVar3, (byte) 27), this);
                    if (objA != jc3Var) {
                        objA = woiVar;
                    }
                    if (objA == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z17) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
            default:
                boolean z18 = this.x;
                if (!z18) {
                    d26.N(obj);
                    this.x = true;
                    if (fuaVar.h(this) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z18) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                }
                return woiVar;
        }
    }
}
