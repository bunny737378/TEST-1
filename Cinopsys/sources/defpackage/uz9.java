package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uz9 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ l0a y;
    public final /* synthetic */ nv9 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uz9(l0a l0aVar, nv9 nv9Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = l0aVar;
        this.z = nv9Var;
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
        }
        return ((uz9) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        nv9 nv9Var = this.z;
        l0a l0aVar = this.y;
        switch (b) {
            case 0:
                return new uz9(l0aVar, nv9Var, ja3Var, (byte) 0);
            case 1:
                return new uz9(l0aVar, nv9Var, ja3Var, (byte) 1);
            case 2:
                return new uz9(l0aVar, nv9Var, ja3Var, (byte) 2);
            case 3:
                return new uz9(l0aVar, nv9Var, ja3Var, (byte) 3);
            case 4:
                return new uz9(l0aVar, nv9Var, ja3Var, (byte) 4);
            case 5:
                return new uz9(l0aVar, nv9Var, ja3Var, (byte) 5);
            case 6:
                return new uz9(l0aVar, nv9Var, ja3Var, (byte) 6);
            case 7:
                return new uz9(l0aVar, nv9Var, ja3Var, (byte) 7);
            case 8:
                return new uz9(l0aVar, nv9Var, ja3Var, (byte) 8);
            default:
                return new uz9(l0aVar, nv9Var, ja3Var, (byte) 9);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        byte b = this.w;
        woi woiVar = woi.a;
        nv9 nv9Var = this.z;
        l0a l0aVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                String string = null;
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
                ll2 ll2Var = l0aVar.i;
                String str = l0aVar.z;
                String strT = l0aVar.T(nv9Var);
                Integer num = nv9Var.c;
                Integer numB = gk7.B(nv9Var);
                String strS = gk7.s(nv9Var);
                Integer num2 = nv9Var.i;
                Double d = nv9Var.g;
                ea8 ea8Var = nv9Var.j;
                if (ea8Var != null) {
                    string = ea8Var.toString();
                }
                this.x = true;
                return ll2.b(ll2Var, str, strT, num, numB, strS, num2, d, string, this, 256) == jc3Var ? jc3Var : woiVar;
            case 1:
                boolean z2 = this.x;
                if (z2) {
                    if (z2) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                k65 k65Var = l0aVar.h;
                String str2 = l0aVar.z;
                String strT2 = l0aVar.T(nv9Var);
                Integer num3 = nv9Var.c;
                Integer numB2 = gk7.B(nv9Var);
                String string2 = null;
                String strS2 = gk7.s(nv9Var);
                Integer num4 = nv9Var.i;
                Double d2 = nv9Var.g;
                ea8 ea8Var2 = nv9Var.j;
                if (ea8Var2 != null) {
                    string2 = ea8Var2.toString();
                }
                this.x = true;
                return k65.c(k65Var, str2, strT2, num3, numB2, strS2, num4, d2, string2, this, 256) == jc3Var ? jc3Var : woiVar;
            case 2:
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
                vd6 vd6Var = l0aVar.l;
                String str3 = l0aVar.z;
                String strT3 = l0aVar.T(nv9Var);
                Integer num5 = nv9Var.c;
                Integer numB3 = gk7.B(nv9Var);
                String strS3 = gk7.s(nv9Var);
                Double d3 = nv9Var.g;
                this.x = true;
                return vd6Var.f(str3, strT3, num5, numB3, strS3, (32 & 32) != 0 ? null : d3, (32 & 64) != 0, this) == jc3Var ? jc3Var : woiVar;
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    Integer numB4 = gk7.B(nv9Var);
                    this.x = true;
                    return l0aVar.t(numB4, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z4) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                boolean z5 = this.x;
                if (!z5) {
                    d26.N(obj);
                    String strS4 = gk7.s(nv9Var);
                    this.x = true;
                    return l0aVar.w(strS4, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z5) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    Integer numB5 = gk7.B(nv9Var);
                    this.x = true;
                    return l0aVar.A(numB5, true, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z6) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                boolean z7 = this.x;
                if (!z7) {
                    d26.N(obj);
                    this.x = true;
                    return l0aVar.G(nv9Var, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z7) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                boolean z8 = this.x;
                if (!z8) {
                    d26.N(obj);
                    Integer numB6 = gk7.B(nv9Var);
                    this.x = true;
                    return l0aVar.t(numB6, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z8) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 8:
                boolean z9 = this.x;
                if (!z9) {
                    d26.N(obj);
                    String strS5 = gk7.s(nv9Var);
                    this.x = true;
                    return l0aVar.w(strS5, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z9) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z10 = this.x;
                if (!z10) {
                    d26.N(obj);
                    Integer numB7 = gk7.B(nv9Var);
                    this.x = true;
                    return l0aVar.A(numB7, true, this) == jc3Var ? jc3Var : woiVar;
                }
                if (z10) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
