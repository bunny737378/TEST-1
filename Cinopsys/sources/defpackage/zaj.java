package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zaj implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ mbj u;

    public /* synthetic */ zaj(sg5 sg5Var, mbj mbjVar, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = mbjVar;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0052  */
    /* JADX WARN: Code duplicated, block: B:31:0x0076  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        yaj yajVar;
        hbj hbjVar;
        String str;
        byte b = this.q;
        woi woiVar = woi.a;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        mbj mbjVar = this.u;
        switch (b) {
            case 0:
                if (ja3Var instanceof yaj) {
                    yajVar = (yaj) ja3Var;
                    int i = yajVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        yajVar.w = i - Integer.MIN_VALUE;
                    } else {
                        yajVar = new yaj(this, ja3Var);
                    }
                } else {
                    yajVar = new yaj(this, ja3Var);
                }
                Object obj2 = yajVar.v;
                int i2 = yajVar.w;
                if (i2 == 0) {
                    d26.N(obj2);
                    Object objC = ((t3a) obj).c(mbjVar.r);
                    yajVar.w = 1;
                    return sg5Var.m(objC, yajVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof hbj) {
                    hbjVar = (hbj) ja3Var;
                    int i3 = hbjVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        hbjVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        hbjVar = new hbj(this, ja3Var);
                    }
                } else {
                    hbjVar = new hbj(this, ja3Var);
                }
                Object obj3 = hbjVar.v;
                int i4 = hbjVar.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                t3a t3aVar = (t3a) obj;
                String str2 = (String) t3aVar.c(mbjVar.s);
                if (str2 == null) {
                    str = (String) t3aVar.c(mbjVar.c);
                } else {
                    str = xcg.X0(str2) ? null : str2;
                    if (str == null) {
                        str = (String) t3aVar.c(mbjVar.c);
                    }
                }
                hbjVar.w = 1;
                return sg5Var.m(str, hbjVar) == jc3Var ? jc3Var : woiVar;
        }
    }
}
