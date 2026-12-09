package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dpg implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ zsg u;

    public /* synthetic */ dpg(rg5 rg5Var, zsg zsgVar, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = zsgVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        apg apgVar;
        epg epgVar;
        byte b = this.q;
        woi woiVar = woi.a;
        zsg zsgVar = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof apg) {
                    apgVar = (apg) ja3Var;
                    int i = apgVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        apgVar.w = i - Integer.MIN_VALUE;
                    } else {
                        apgVar = new apg(this, ja3Var);
                    }
                } else {
                    apgVar = new apg(this, ja3Var);
                }
                Object obj = apgVar.v;
                int i2 = apgVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    cpg cpgVar = new cpg(sg5Var, zsgVar, (byte) 0);
                    apgVar.w = 1;
                    return rg5Var.a(cpgVar, apgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof epg) {
                    epgVar = (epg) ja3Var;
                    int i3 = epgVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        epgVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        epgVar = new epg(this, ja3Var);
                    }
                } else {
                    epgVar = new epg(this, ja3Var);
                }
                Object obj2 = epgVar.v;
                int i4 = epgVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    cpg cpgVar2 = new cpg(sg5Var, zsgVar, (byte) 1);
                    epgVar.w = 1;
                    return rg5Var.a(cpgVar2, epgVar) == jc3Var ? jc3Var : woiVar;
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
