package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fzd extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ wzd y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fzd(wzd wzdVar, int i, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = wzdVar;
        this.z = i;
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
        }
        return ((fzd) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        int i = this.z;
        wzd wzdVar = this.y;
        switch (b) {
            case 0:
                return new fzd(wzdVar, i, ja3Var, (byte) 0);
            case 1:
                return new fzd(wzdVar, i, ja3Var, (byte) 1);
            case 2:
                return new fzd(wzdVar, i, ja3Var, (byte) 2);
            case 3:
                return new fzd(wzdVar, i, ja3Var, (byte) 3);
            case 4:
                return new fzd(wzdVar, i, ja3Var, (byte) 4);
            case 5:
                return new fzd(wzdVar, i, ja3Var, (byte) 5);
            default:
                return new fzd(wzdVar, i, ja3Var, (byte) 6);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object objV;
        Object value;
        Object objV2;
        Object value2;
        Object objV3;
        Object value3;
        byte b = this.w;
        woi woiVar = woi.a;
        int i = this.z;
        wzd wzdVar = this.y;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        return obj;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                w73 w73VarE = wzdVar.e();
                String str = wzdVar.v;
                Integer num = wzdVar.w;
                this.x = true;
                Object objR = w73VarE.r(i, this, num, str);
                return objR == jc3Var ? jc3Var : objR;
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
                lxc lxcVar = wzdVar.j;
                String str2 = wzdVar.v;
                int iM = wzdVar.m();
                this.x = true;
                return lxcVar.y(str2, iM, this.z, true, this) == jc3Var ? jc3Var : woiVar;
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
                w6j w6jVar = wzdVar.k;
                String str3 = wzdVar.v;
                this.x = true;
                return w6jVar.U(str3, i, true, this) == jc3Var ? jc3Var : woiVar;
            case 3:
                boolean z4 = this.x;
                if (!z4) {
                    d26.N(obj);
                    xrb xrbVar = wzdVar.q.b;
                    this.x = true;
                    objV = bf3.v(xrbVar, this);
                    if (objV == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z4) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objV = obj;
                }
                if (!((Boolean) objV).booleanValue()) {
                    wzdVar.A(i);
                    return woiVar;
                }
                n5g n5gVar = wzdVar.z;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, tyd.a((tyd) value, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, true, false, false, false, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -9, 536870911)));
                return woiVar;
            case 4:
                boolean z5 = this.x;
                if (z5) {
                    if (z5) {
                        d26.N(obj);
                        objV2 = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                xrb xrbVar2 = wzdVar.q.c;
                this.x = true;
                objV2 = bf3.v(xrbVar2, this);
                if (objV2 == jc3Var) {
                    return jc3Var;
                }
                int iOrdinal = ((ws3) objV2).ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    gu3 gu3Var = gu3.a;
                    String strB = gu3.B();
                    wzdVar.C(i, strB);
                    return woiVar;
                }
                if (iOrdinal != 2) {
                    qp3.c();
                    return null;
                }
                n5g n5gVar2 = wzdVar.z;
                do {
                    value2 = n5gVar2.getValue();
                } while (!n5gVar2.i(value2, tyd.a((tyd) value2, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, false, null, false, null, null, null, false, true, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -8193, 536870911)));
                return woiVar;
            case 5:
                boolean z6 = this.x;
                if (!z6) {
                    d26.N(obj);
                    xrb xrbVar3 = wzdVar.q.b;
                    this.x = true;
                    objV3 = bf3.v(xrbVar3, this);
                    if (objV3 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z6) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objV3 = obj;
                }
                if (!((Boolean) objV3).booleanValue()) {
                    wzdVar.J(i);
                    return woiVar;
                }
                n5g n5gVar3 = wzdVar.z;
                do {
                    value3 = n5gVar3.getValue();
                } while (!n5gVar3.i(value3, tyd.a((tyd) value3, false, 0, false, false, null, null, null, null, null, null, null, null, null, null, null, false, null, null, false, 0, 0, null, null, null, null, null, 0, null, false, 0, null, false, false, false, false, false, false, true, null, false, null, null, null, false, false, false, null, false, null, null, false, false, false, null, false, null, false, false, null, false, null, null, false, false, false, null, null, false, null, null, null, false, false, 0, false, false, false, false, false, false, null, null, false, false, false, false, false, false, false, null, null, false, -1, -65, 536870911)));
                return woiVar;
            default:
                boolean z7 = this.x;
                if (z7) {
                    if (z7) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                vd6 vd6Var = wzdVar.l;
                String str4 = wzdVar.v;
                this.x = true;
                return vd6Var.t(i, this, str4) == jc3Var ? jc3Var : woiVar;
        }
    }
}
