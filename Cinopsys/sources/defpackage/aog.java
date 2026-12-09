package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class aog implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ zsg u;
    public final /* synthetic */ wv0 v;

    public /* synthetic */ aog(rg5 rg5Var, zsg zsgVar, wv0 wv0Var, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = zsgVar;
        this.v = wv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:129:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:24:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x009a  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x0110  */
    /* JADX WARN: Code duplicated, block: B:84:0x014b  */
    /* JADX WARN: Code duplicated, block: B:99:0x0186  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        yng yngVar;
        cog cogVar;
        fog fogVar;
        mog mogVar;
        qog qogVar;
        ipg ipgVar;
        wpg wpgVar;
        aqg aqgVar;
        hqg hqgVar;
        byte b = this.q;
        woi woiVar = woi.a;
        wv0 wv0Var = this.v;
        zsg zsgVar = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof yng) {
                    yngVar = (yng) ja3Var;
                    int i = yngVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        yngVar.w = i - Integer.MIN_VALUE;
                    } else {
                        yngVar = new yng(this, ja3Var);
                    }
                } else {
                    yngVar = new yng(this, ja3Var);
                }
                Object obj = yngVar.v;
                int i2 = yngVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    d87 d87Var = new d87(sg5Var, zsgVar, wv0Var, (byte) 7);
                    yngVar.w = 1;
                    return rg5Var.a(d87Var, yngVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof cog) {
                    cogVar = (cog) ja3Var;
                    int i3 = cogVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        cogVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        cogVar = new cog(this, ja3Var);
                    }
                } else {
                    cogVar = new cog(this, ja3Var);
                }
                Object obj2 = cogVar.v;
                int i4 = cogVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    eog eogVar = new eog(sg5Var, zsgVar, wv0Var, (byte) 0);
                    cogVar.w = 1;
                    return rg5Var.a(eogVar, cogVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof fog) {
                    fogVar = (fog) ja3Var;
                    int i5 = fogVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        fogVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        fogVar = new fog(this, ja3Var);
                    }
                } else {
                    fogVar = new fog(this, ja3Var);
                }
                Object obj3 = fogVar.v;
                int i6 = fogVar.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    d87 d87Var2 = new d87(sg5Var, zsgVar, wv0Var, (byte) 8);
                    fogVar.w = 1;
                    return rg5Var.a(d87Var2, fogVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof mog) {
                    mogVar = (mog) ja3Var;
                    int i7 = mogVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        mogVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        mogVar = new mog(this, ja3Var);
                    }
                } else {
                    mogVar = new mog(this, ja3Var);
                }
                Object obj4 = mogVar.v;
                int i8 = mogVar.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    d87 d87Var3 = new d87(sg5Var, zsgVar, wv0Var, (byte) 9);
                    mogVar.w = 1;
                    return rg5Var.a(d87Var3, mogVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (ja3Var instanceof qog) {
                    qogVar = (qog) ja3Var;
                    int i9 = qogVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        qogVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        qogVar = new qog(this, ja3Var);
                    }
                } else {
                    qogVar = new qog(this, ja3Var);
                }
                Object obj5 = qogVar.v;
                int i10 = qogVar.w;
                if (i10 == 0) {
                    d26.N(obj5);
                    d87 d87Var4 = new d87(sg5Var, zsgVar, wv0Var, (byte) 10);
                    qogVar.w = 1;
                    return rg5Var.a(d87Var4, qogVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (ja3Var instanceof ipg) {
                    ipgVar = (ipg) ja3Var;
                    int i11 = ipgVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        ipgVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        ipgVar = new ipg(this, ja3Var);
                    }
                } else {
                    ipgVar = new ipg(this, ja3Var);
                }
                Object obj6 = ipgVar.v;
                int i12 = ipgVar.w;
                if (i12 == 0) {
                    d26.N(obj6);
                    d87 d87Var5 = new d87(sg5Var, zsgVar, wv0Var, (byte) 11);
                    ipgVar.w = 1;
                    return rg5Var.a(d87Var5, ipgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i12 == 1) {
                    d26.N(obj6);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                if (ja3Var instanceof wpg) {
                    wpgVar = (wpg) ja3Var;
                    int i13 = wpgVar.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        wpgVar.w = i13 - Integer.MIN_VALUE;
                    } else {
                        wpgVar = new wpg(this, ja3Var);
                    }
                } else {
                    wpgVar = new wpg(this, ja3Var);
                }
                Object obj7 = wpgVar.v;
                int i14 = wpgVar.w;
                if (i14 == 0) {
                    d26.N(obj7);
                    d87 d87Var6 = new d87(sg5Var, zsgVar, wv0Var, (byte) 12);
                    wpgVar.w = 1;
                    return rg5Var.a(d87Var6, wpgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i14 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 7:
                if (ja3Var instanceof aqg) {
                    aqgVar = (aqg) ja3Var;
                    int i15 = aqgVar.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        aqgVar.w = i15 - Integer.MIN_VALUE;
                    } else {
                        aqgVar = new aqg(this, ja3Var);
                    }
                } else {
                    aqgVar = new aqg(this, ja3Var);
                }
                Object obj8 = aqgVar.v;
                int i16 = aqgVar.w;
                if (i16 == 0) {
                    d26.N(obj8);
                    eog eogVar2 = new eog(sg5Var, zsgVar, wv0Var, (byte) 1);
                    aqgVar.w = 1;
                    return rg5Var.a(eogVar2, aqgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i16 == 1) {
                    d26.N(obj8);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof hqg) {
                    hqgVar = (hqg) ja3Var;
                    int i17 = hqgVar.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        hqgVar.w = i17 - Integer.MIN_VALUE;
                    } else {
                        hqgVar = new hqg(this, ja3Var);
                    }
                } else {
                    hqgVar = new hqg(this, ja3Var);
                }
                Object obj9 = hqgVar.v;
                int i18 = hqgVar.w;
                if (i18 == 0) {
                    d26.N(obj9);
                    d87 d87Var7 = new d87(sg5Var, zsgVar, wv0Var, (byte) 13);
                    hqgVar.w = 1;
                    return rg5Var.a(d87Var7, hqgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i18 == 1) {
                    d26.N(obj9);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
