package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qnf implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ cof u;
    public final /* synthetic */ String v;

    public /* synthetic */ qnf(rg5 rg5Var, cof cofVar, String str, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = cofVar;
        this.v = str;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        onf onfVar;
        tnf tnfVar;
        vnf vnfVar;
        byte b = this.q;
        woi woiVar = woi.a;
        String str = this.v;
        cof cofVar = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof onf) {
                    onfVar = (onf) ja3Var;
                    int i = onfVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        onfVar.w = i - Integer.MIN_VALUE;
                    } else {
                        onfVar = new onf(this, ja3Var);
                    }
                } else {
                    onfVar = new onf(this, ja3Var);
                }
                Object obj = onfVar.v;
                int i2 = onfVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    an3 an3Var = new an3(sg5Var, cofVar, str, (byte) 3);
                    onfVar.w = 1;
                    return rg5Var.a(an3Var, onfVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof tnf) {
                    tnfVar = (tnf) ja3Var;
                    int i3 = tnfVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        tnfVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        tnfVar = new tnf(this, ja3Var);
                    }
                } else {
                    tnfVar = new tnf(this, ja3Var);
                }
                Object obj2 = tnfVar.v;
                int i4 = tnfVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    an3 an3Var2 = new an3(sg5Var, cofVar, str, (byte) 4);
                    tnfVar.w = 1;
                    return rg5Var.a(an3Var2, tnfVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof vnf) {
                    vnfVar = (vnf) ja3Var;
                    int i5 = vnfVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        vnfVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        vnfVar = new vnf(this, ja3Var);
                    }
                } else {
                    vnfVar = new vnf(this, ja3Var);
                }
                Object obj3 = vnfVar.v;
                int i6 = vnfVar.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    an3 an3Var3 = new an3(sg5Var, cofVar, str, (byte) 5);
                    vnfVar.w = 1;
                    return rg5Var.a(an3Var3, vnfVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
