package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bj3 extends ojg implements ut5 {
    public final /* synthetic */ byte w;
    public boolean x;
    public final /* synthetic */ fj3 y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bj3(fj3 fj3Var, String str, ja3 ja3Var, byte b) {
        super(2, ja3Var);
        this.w = b;
        this.y = fj3Var;
        this.z = str;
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
        return ((bj3) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.z;
        fj3 fj3Var = this.y;
        switch (b) {
            case 0:
                return new bj3(fj3Var, str, ja3Var, (byte) 0);
            case 1:
                return new bj3(fj3Var, str, ja3Var, (byte) 1);
            default:
                return new bj3(fj3Var, str, ja3Var, (byte) 2);
        }
    }

    @Override // defpackage.bd1
    public final Object x(Object obj) {
        Object value;
        Object objE;
        Object value2;
        Object value3;
        yj3 yj3Var;
        deb debVar;
        String str;
        Object objX;
        Object value4;
        Object objX2;
        Object value5;
        byte b = this.w;
        woi woiVar = woi.a;
        String str2 = this.z;
        jc3 jc3Var = jc3.q;
        fj3 fj3Var = this.y;
        switch (b) {
            case 0:
                boolean z = this.x;
                if (z) {
                    if (z) {
                        d26.N(obj);
                        objE = obj;
                    } else {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                    }
                    return null;
                }
                d26.N(obj);
                n5g n5gVar = fj3Var.i;
                do {
                    value = n5gVar.getValue();
                } while (!n5gVar.i(value, yj3.a((yj3) value, false, null, null, null, null, false, false, true, false, null, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33554175)));
                nma nmaVar = fj3Var.c;
                this.x = true;
                objE = nmaVar.e(str2, this);
                if (objE == jc3Var) {
                    return jc3Var;
                }
                qma qmaVar = (qma) objE;
                if (qmaVar instanceof pma) {
                    n5g n5gVar2 = fj3Var.i;
                    do {
                        value3 = n5gVar2.getValue();
                        yj3Var = (yj3) value3;
                        debVar = yj3Var.e;
                        str = this.z;
                    } while (!n5gVar2.i(value3, yj3.a(yj3Var, false, null, null, null, debVar.l(str), false, false, false, false, null, null, null, "List deleted", false, false, false, false, false, false, false, false, null, null, str, 16766703)));
                    return woiVar;
                }
                if (!(qmaVar instanceof oma)) {
                    qp3.c();
                    return null;
                }
                n5g n5gVar3 = fj3Var.i;
                do {
                    value2 = n5gVar3.getValue();
                } while (!n5gVar3.i(value2, yj3.a((yj3) value2, false, null, null, null, null, false, false, false, false, null, null, ((oma) qmaVar).a, null, false, false, false, false, false, false, false, false, null, null, null, 33550079)));
                return woiVar;
            case 1:
                boolean z2 = this.x;
                if (!z2) {
                    d26.N(obj);
                    c83 c83VarJ = fj3Var.c.j(str2);
                    this.x = true;
                    objX = bf3.x(c83VarJ, this);
                    if (objX == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z2) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objX = obj;
                }
                za8 za8Var = (za8) objX;
                if (za8Var == null) {
                    return woiVar;
                }
                n5g n5gVar4 = fj3Var.i;
                do {
                    value4 = n5gVar4.getValue();
                } while (!n5gVar4.i(value4, yj3.a((yj3) value4, false, null, null, null, null, false, false, false, false, null, za8Var, null, null, false, false, false, false, false, false, false, false, null, null, null, 33552383)));
                return woiVar;
            default:
                boolean z3 = this.x;
                if (!z3) {
                    d26.N(obj);
                    c83 c83VarJ2 = fj3Var.c.j(str2);
                    this.x = true;
                    objX2 = bf3.x(c83VarJ2, this);
                    if (objX2 == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (!z3) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj);
                    objX2 = obj;
                }
                za8 za8Var2 = (za8) objX2;
                if (za8Var2 == null) {
                    return woiVar;
                }
                n5g n5gVar5 = fj3Var.i;
                do {
                    value5 = n5gVar5.getValue();
                } while (!n5gVar5.i(value5, yj3.a((yj3) value5, false, null, null, null, null, false, false, false, false, za8Var2, null, null, null, false, false, false, false, false, false, false, false, null, null, null, 33553407)));
                return woiVar;
        }
    }
}
