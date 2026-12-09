package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cpg implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ zsg u;

    public /* synthetic */ cpg(sg5 sg5Var, zsg zsgVar, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = zsgVar;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x006f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        bpg bpgVar;
        fpg fpgVar;
        byte b = this.q;
        woi woiVar = woi.a;
        zsg zsgVar = this.u;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof bpg) {
                    bpgVar = (bpg) ja3Var;
                    int i = bpgVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        bpgVar.w = i - Integer.MIN_VALUE;
                    } else {
                        bpgVar = new bpg(this, ja3Var);
                    }
                } else {
                    bpgVar = new bpg(this, ja3Var);
                }
                Object obj2 = bpgVar.v;
                int i2 = bpgVar.w;
                if (i2 == 0) {
                    d26.N(obj2);
                    Object objC = ((t3a) obj).c(zsgVar.n);
                    bpgVar.w = 1;
                    return sg5Var.m(objC, bpgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof fpg) {
                    fpgVar = (fpg) ja3Var;
                    int i3 = fpgVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        fpgVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        fpgVar = new fpg(this, ja3Var);
                    }
                } else {
                    fpgVar = new fpg(this, ja3Var);
                }
                Object obj3 = fpgVar.v;
                int i4 = fpgVar.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                Integer num = (Integer) ((t3a) obj).c(zsgVar.m);
                Integer num2 = new Integer(num != null ? num.intValue() : 0);
                fpgVar.w = 1;
                return sg5Var.m(num2, fpgVar) == jc3Var ? jc3Var : woiVar;
        }
    }
}
