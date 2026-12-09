package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class k81 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ k81(rg5 rg5Var, Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = obj;
        this.v = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00df  */
    /* JADX WARN: Code duplicated, block: B:65:0x011c  */
    /* JADX WARN: Code duplicated, block: B:80:0x015a  */
    /* JADX WARN: Code duplicated, block: B:9:0x0026  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) throws Throwable {
        i81 i81Var;
        ym3 ym3Var;
        m18 m18Var;
        u18 u18Var;
        tvb tvbVar;
        wke wkeVar;
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj = this.v;
        Object obj2 = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (ja3Var instanceof i81) {
                    i81Var = (i81) ja3Var;
                    int i = i81Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        i81Var.w = i - Integer.MIN_VALUE;
                    } else {
                        i81Var = new i81(this, ja3Var);
                    }
                } else {
                    i81Var = new i81(this, ja3Var);
                }
                Object obj3 = i81Var.v;
                int i2 = i81Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                xq xqVar = new xq(sg5Var, (qb1) obj2, (s6) obj, b2);
                i81Var.w = 1;
                ((oyc) rg5Var).a(xqVar, i81Var);
                return jc3Var;
            case 1:
                if (ja3Var instanceof ym3) {
                    ym3Var = (ym3) ja3Var;
                    int i3 = ym3Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        ym3Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        ym3Var = new ym3(this, ja3Var);
                    }
                } else {
                    ym3Var = new ym3(this, ja3Var);
                }
                Object obj4 = ym3Var.v;
                int i4 = ym3Var.w;
                if (i4 == 0) {
                    d26.N(obj4);
                    an3 an3Var = new an3(sg5Var, (cn3) obj2, (String) obj, (byte) 0);
                    ym3Var.w = 1;
                    return rg5Var.a(an3Var, ym3Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof m18) {
                    m18Var = (m18) ja3Var;
                    int i5 = m18Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        m18Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        m18Var = new m18(this, ja3Var);
                    }
                } else {
                    m18Var = new m18(this, ja3Var);
                }
                Object obj5 = m18Var.v;
                int i6 = m18Var.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj5);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
                xq xqVar2 = new xq(sg5Var, (String) obj2, (String) obj, (byte) 3);
                m18Var.w = 1;
                ((roe) rg5Var).a(xqVar2, m18Var);
                return jc3Var;
            case 3:
                if (ja3Var instanceof u18) {
                    u18Var = (u18) ja3Var;
                    int i7 = u18Var.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        u18Var.w = i7 - Integer.MIN_VALUE;
                    } else {
                        u18Var = new u18(this, ja3Var);
                    }
                } else {
                    u18Var = new u18(this, ja3Var);
                }
                Object obj6 = u18Var.v;
                int i8 = u18Var.w;
                if (i8 != 0) {
                    if (i8 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                xq xqVar3 = new xq(sg5Var, (d28) obj2, (String) obj, (byte) 4);
                u18Var.w = 1;
                ((oyc) rg5Var).a(xqVar3, u18Var);
                return jc3Var;
            case 4:
                if (ja3Var instanceof tvb) {
                    tvbVar = (tvb) ja3Var;
                    int i9 = tvbVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        tvbVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        tvbVar = new tvb(this, ja3Var);
                    }
                } else {
                    tvbVar = new tvb(this, ja3Var);
                }
                Object obj7 = tvbVar.v;
                int i10 = tvbVar.w;
                if (i10 == 0) {
                    d26.N(obj7);
                    an3 an3Var2 = new an3(sg5Var, (jwb) obj2, (String) obj, (byte) 2);
                    tvbVar.w = 1;
                    return rg5Var.a(an3Var2, tvbVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof wke) {
                    wkeVar = (wke) ja3Var;
                    int i11 = wkeVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        wkeVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        wkeVar = new wke(this, ja3Var);
                    }
                } else {
                    wkeVar = new wke(this, ja3Var);
                }
                Object obj8 = wkeVar.v;
                int i12 = wkeVar.w;
                if (i12 == 0) {
                    d26.N(obj8);
                    xq xqVar4 = new xq(sg5Var, (gle) obj2, (tje) obj, (byte) 7);
                    wkeVar.w = 1;
                    return rg5Var.a(xqVar4, wkeVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i12 == 1) {
                    d26.N(obj8);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
