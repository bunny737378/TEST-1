package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q75 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ x75 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q75(x75 x75Var, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = x75Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((q75) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                return ((q75) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 2:
                return ((q75) v((ja3) obj2, (hc3) obj)).x(woiVar);
            default:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                q75 q75Var = new q75(this.y, (ja3) obj2, (byte) 3);
                q75Var.x = zBooleanValue;
                q75Var.x(woiVar);
                return woiVar;
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        x75 x75Var = this.y;
        switch (b) {
            case 0:
                return new q75(x75Var, ja3Var, (byte) 0);
            case 1:
                return new q75(x75Var, ja3Var, (byte) 1);
            case 2:
                return new q75(x75Var, ja3Var, (byte) 2);
            default:
                q75 q75Var = new q75(x75Var, ja3Var, (byte) 3);
                q75Var.x = ((Boolean) obj).booleanValue();
                return q75Var;
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        boolean z;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        x75 x75Var = this.y;
        switch (b) {
            case 0:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    this.x = true;
                    Object objH = x75Var.h(g75.q, this);
                    return objH == jc3Var ? jc3Var : objH;
                }
                if (z2) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    this.x = true;
                    Object objH2 = x75Var.h(g75.t, this);
                    return objH2 == jc3Var ? jc3Var : objH2;
                }
                if (z3) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    this.x = true;
                    Object objH3 = x75Var.h(g75.u, this);
                    return objH3 == jc3Var ? jc3Var : objH3;
                }
                if (z4) {
                    d26.N(obj);
                    return obj;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                boolean z5 = this.x;
                d26.N(obj);
                n5g n5gVar = x75Var.k;
                while (true) {
                    Object value = n5gVar.getValue();
                    h75 h75VarR = (h75) value;
                    if (h75VarR.r == z5) {
                        z = z5;
                    } else {
                        z = z5;
                        h75VarR = x75Var.r(h75.a(h75VarR, null, null, null, null, null, false, false, null, null, 0, 0, false, null, false, null, false, z, false, false, false, false, false, false, null, 66977791));
                    }
                    if (n5gVar.i(value, h75VarR)) {
                        return woi.a;
                    }
                    z5 = z;
                }
                break;
        }
    }
}
