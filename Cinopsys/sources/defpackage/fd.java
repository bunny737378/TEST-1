package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fd implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ id u;

    public /* synthetic */ fd(rg5 rg5Var, id idVar, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = idVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        cd cdVar;
        gd gdVar;
        byte b = this.q;
        woi woiVar = woi.a;
        id idVar = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (ja3Var instanceof cd) {
                    cdVar = (cd) ja3Var;
                    int i = cdVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        cdVar.w = i - Integer.MIN_VALUE;
                    } else {
                        cdVar = new cd(this, ja3Var);
                    }
                } else {
                    cdVar = new cd(this, ja3Var);
                }
                Object obj = cdVar.v;
                int i2 = cdVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    ed edVar = new ed(sg5Var, idVar, (byte) 0);
                    cdVar.w = 1;
                    return rg5Var.a(edVar, cdVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof gd) {
                    gdVar = (gd) ja3Var;
                    int i3 = gdVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        gdVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        gdVar = new gd(this, ja3Var);
                    }
                } else {
                    gdVar = new gd(this, ja3Var);
                }
                Object obj2 = gdVar.v;
                int i4 = gdVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    ed edVar2 = new ed(sg5Var, idVar, b2);
                    gdVar.w = 1;
                    return rg5Var.a(edVar2, gdVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
