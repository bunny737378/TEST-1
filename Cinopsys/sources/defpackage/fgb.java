package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fgb extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ igb y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fgb(igb igbVar, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = igbVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        igb igbVar = this.y;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                return ((fgb) v((ja3) obj2, (hc3) obj)).x(woiVar);
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                fgb fgbVar = new fgb(igbVar, (ja3) obj2, (byte) 1);
                fgbVar.x = zBooleanValue;
                fgbVar.x(woiVar);
                return woiVar;
            case 2:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                fgb fgbVar2 = new fgb(igbVar, (ja3) obj2, (byte) 2);
                fgbVar2.x = zBooleanValue2;
                fgbVar2.x(woiVar);
                return woiVar;
            default:
                return ((fgb) v((ja3) obj2, (hc3) obj)).x(woiVar);
        }
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        igb igbVar = this.y;
        switch (b) {
            case 0:
                return new fgb(igbVar, ja3Var, (byte) 0);
            case 1:
                fgb fgbVar = new fgb(igbVar, ja3Var, (byte) 1);
                fgbVar.x = ((Boolean) obj).booleanValue();
                return fgbVar;
            case 2:
                fgb fgbVar2 = new fgb(igbVar, ja3Var, (byte) 2);
                fgbVar2.x = ((Boolean) obj).booleanValue();
                return fgbVar2;
            default:
                return new fgb(igbVar, ja3Var, (byte) 3);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object value2;
        Object objF;
        Object value3;
        byte b = this.w;
        jc3 jc3Var = jc3.q;
        woi woiVar = woi.a;
        igb igbVar = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (!z) {
                    d26.N(obj);
                    this.x = true;
                    if (igbVar.f(this) == jc3Var) {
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
                d26.N(obj);
                n5g n5gVar = igbVar.m;
                while (true) {
                    Object value4 = n5gVar.getValue();
                    boolean z3 = z2;
                    if (n5gVar.i(value4, bgb.a((bgb) value4, false, null, null, null, null, null, null, null, false, null, false, false, false, false, false, z3, false, null, 458751))) {
                        return woiVar;
                    }
                    z2 = z3;
                }
                break;
            case 2:
                boolean z4 = this.x;
                d26.N(obj);
                n5g n5gVar2 = igbVar.m;
                while (true) {
                    Object value5 = n5gVar2.getValue();
                    boolean z5 = z4;
                    if (n5gVar2.i(value5, bgb.a((bgb) value5, false, null, null, null, null, null, null, null, false, null, false, z5, false, false, false, false, false, null, 520191))) {
                        return woiVar;
                    }
                    z4 = z5;
                }
                break;
            default:
                n5g n5gVar3 = igbVar.m;
                boolean z6 = this.x;
                try {
                    if (!z6) {
                        d26.N(obj);
                        do {
                            value2 = n5gVar3.getValue();
                        } while (!n5gVar3.i(value2, bgb.a((bgb) value2, true, null, null, null, null, null, null, null, false, null, false, false, false, false, false, false, false, null, 524284)));
                        w73 w73VarE = igbVar.e();
                        int iIntValue = igbVar.l.intValue();
                        this.x = true;
                        objF = w73VarE.F(iIntValue, this);
                        if (objF == jc3Var) {
                            return jc3Var;
                        }
                    } else {
                        if (!z6) {
                            ds.r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        d26.N(obj);
                        objF = obj;
                    }
                    String str = (String) objF;
                    if (str != null) {
                        igbVar.k = str;
                        igbVar.g();
                    } else {
                        do {
                            value3 = n5gVar3.getValue();
                        } while (!n5gVar3.i(value3, bgb.a((bgb) value3, false, new xd9("Could not find person"), null, null, null, null, null, null, false, null, false, false, false, false, false, false, false, null, 524284)));
                    }
                } catch (Exception e) {
                    do {
                        value = n5gVar3.getValue();
                    } while (!n5gVar3.i(value, bgb.a((bgb) value, false, gk7.L(e), null, null, null, null, null, null, false, null, false, false, false, false, false, false, false, null, 524284)));
                }
                return woiVar;
        }
    }
}
