package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nwf implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;

    public /* synthetic */ nwf(rg5 rg5Var, byte b) {
        this.q = b;
        this.t = rg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x010d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        lwf lwfVar;
        owf owfVar;
        yig yigVar;
        j7h j7hVar;
        s7k s7kVar;
        byte b = this.q;
        woi woiVar = woi.a;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof lwf) {
                    lwfVar = (lwf) ja3Var;
                    int i = lwfVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        lwfVar.w = i - Integer.MIN_VALUE;
                    } else {
                        lwfVar = new lwf(this, ja3Var);
                    }
                } else {
                    lwfVar = new lwf(this, ja3Var);
                }
                Object obj = lwfVar.v;
                int i2 = lwfVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    xdc xdcVar = new xdc(sg5Var, (byte) 24);
                    lwfVar.w = 1;
                    return rg5Var.a(xdcVar, lwfVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof owf) {
                    owfVar = (owf) ja3Var;
                    int i3 = owfVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        owfVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        owfVar = new owf(this, ja3Var);
                    }
                } else {
                    owfVar = new owf(this, ja3Var);
                }
                Object obj2 = owfVar.v;
                int i4 = owfVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    xdc xdcVar2 = new xdc(sg5Var, (byte) 25);
                    owfVar.w = 1;
                    return rg5Var.a(xdcVar2, owfVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof yig) {
                    yigVar = (yig) ja3Var;
                    int i5 = yigVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        yigVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        yigVar = new yig(this, ja3Var);
                    }
                } else {
                    yigVar = new yig(this, ja3Var);
                }
                Object obj3 = yigVar.v;
                int i6 = yigVar.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    xdc xdcVar3 = new xdc(sg5Var, (byte) 28);
                    yigVar.w = 1;
                    return rg5Var.a(xdcVar3, yigVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof j7h) {
                    j7hVar = (j7h) ja3Var;
                    int i7 = j7hVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        j7hVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        j7hVar = new j7h(this, ja3Var);
                    }
                } else {
                    j7hVar = new j7h(this, ja3Var);
                }
                Object obj4 = j7hVar.v;
                int i8 = j7hVar.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    dsg dsgVar = new dsg(sg5Var, (byte) 5);
                    j7hVar.w = 1;
                    return rg5Var.a(dsgVar, j7hVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof s7k) {
                    s7kVar = (s7k) ja3Var;
                    int i9 = s7kVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        s7kVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        s7kVar = new s7k(this, ja3Var);
                    }
                } else {
                    s7kVar = new s7k(this, ja3Var);
                }
                Object obj5 = s7kVar.v;
                int i10 = s7kVar.w;
                if (i10 == 0) {
                    d26.N(obj5);
                    dsg dsgVar2 = new dsg(sg5Var, (byte) 15);
                    s7kVar.w = 1;
                    return rg5Var.a(dsgVar2, s7kVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
