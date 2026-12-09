package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class eog implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ zsg u;
    public final /* synthetic */ wv0 v;

    public /* synthetic */ eog(sg5 sg5Var, zsg zsgVar, wv0 wv0Var, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = zsgVar;
        this.v = wv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        dog dogVar;
        bqg bqgVar;
        byte b = this.q;
        woi woiVar = woi.a;
        wv0 wv0Var = this.v;
        zsg zsgVar = this.u;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof dog) {
                    dogVar = (dog) ja3Var;
                    int i = dogVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        dogVar.w = i - Integer.MIN_VALUE;
                    } else {
                        dogVar = new dog(this, ja3Var);
                    }
                } else {
                    dogVar = new dog(this, ja3Var);
                }
                Object obj2 = dogVar.v;
                int i2 = dogVar.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                qpb qpbVar = zsg.p;
                zsgVar.getClass();
                Object objJ = tb2.j((t3a) obj, bjb.p("db_recreated_at_", wv0Var.name()));
                dogVar.w = 1;
                return sg5Var.m(objJ, dogVar) == jc3Var ? jc3Var : woiVar;
            default:
                if (ja3Var instanceof bqg) {
                    bqgVar = (bqg) ja3Var;
                    int i3 = bqgVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        bqgVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        bqgVar = new bqg(this, ja3Var);
                    }
                } else {
                    bqgVar = new bqg(this, ja3Var);
                }
                Object obj3 = bqgVar.v;
                int i4 = bqgVar.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                qpb qpbVar2 = zsg.p;
                zsgVar.getClass();
                Boolean bool = (Boolean) ((t3a) obj).c(zsg.A0(wv0Var));
                Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                bqgVar.w = 1;
                return sg5Var.m(boolValueOf, bqgVar) == jc3Var ? jc3Var : woiVar;
        }
    }
}
