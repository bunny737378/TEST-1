package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nsg implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ zsg u;

    public /* synthetic */ nsg(rg5 rg5Var, zsg zsgVar, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = zsgVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        lsg lsgVar;
        osg osgVar;
        byte b = this.q;
        woi woiVar = woi.a;
        zsg zsgVar = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof lsg) {
                    lsgVar = (lsg) ja3Var;
                    int i = lsgVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        lsgVar.w = i - Integer.MIN_VALUE;
                    } else {
                        lsgVar = new lsg(this, ja3Var);
                    }
                } else {
                    lsgVar = new lsg(this, ja3Var);
                }
                Object obj = lsgVar.v;
                int i2 = lsgVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    jig jigVar = new jig(sg5Var, zsgVar, (byte) 13);
                    lsgVar.w = 1;
                    return rg5Var.a(jigVar, lsgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof osg) {
                    osgVar = (osg) ja3Var;
                    int i3 = osgVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        osgVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        osgVar = new osg(this, ja3Var);
                    }
                } else {
                    osgVar = new osg(this, ja3Var);
                }
                Object obj2 = osgVar.v;
                int i4 = osgVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    jig jigVar2 = new jig(sg5Var, zsgVar, (byte) 14);
                    osgVar.w = 1;
                    return rg5Var.a(jigVar2, osgVar) == jc3Var ? jc3Var : woiVar;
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
