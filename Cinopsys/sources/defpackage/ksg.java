package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ksg implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;

    public /* synthetic */ ksg(rg5 rg5Var, byte b) {
        this.q = b;
        this.t = rg5Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x010c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0145  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        isg isgVar;
        qsg qsgVar;
        ssg ssgVar;
        usg usgVar;
        sug sugVar;
        z6h z6hVar;
        byte b = this.q;
        woi woiVar = woi.a;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (ja3Var instanceof isg) {
                    isgVar = (isg) ja3Var;
                    int i = isgVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        isgVar.w = i - Integer.MIN_VALUE;
                    } else {
                        isgVar = new isg(this, ja3Var);
                    }
                } else {
                    isgVar = new isg(this, ja3Var);
                }
                Object obj = isgVar.v;
                int i2 = isgVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    jig jigVar = new jig(sg5Var, (byte) 12);
                    isgVar.w = 1;
                    return rg5Var.a(jigVar, isgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof qsg) {
                    qsgVar = (qsg) ja3Var;
                    int i3 = qsgVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        qsgVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        qsgVar = new qsg(this, ja3Var);
                    }
                } else {
                    qsgVar = new qsg(this, ja3Var);
                }
                Object obj2 = qsgVar.v;
                int i4 = qsgVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    dsg dsgVar = new dsg(sg5Var, b2);
                    qsgVar.w = 1;
                    return rg5Var.a(dsgVar, qsgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof ssg) {
                    ssgVar = (ssg) ja3Var;
                    int i5 = ssgVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        ssgVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        ssgVar = new ssg(this, ja3Var);
                    }
                } else {
                    ssgVar = new ssg(this, ja3Var);
                }
                Object obj3 = ssgVar.v;
                int i6 = ssgVar.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    dsg dsgVar2 = new dsg(sg5Var, (byte) 2);
                    ssgVar.w = 1;
                    return rg5Var.a(dsgVar2, ssgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof usg) {
                    usgVar = (usg) ja3Var;
                    int i7 = usgVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        usgVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        usgVar = new usg(this, ja3Var);
                    }
                } else {
                    usgVar = new usg(this, ja3Var);
                }
                Object obj4 = usgVar.v;
                int i8 = usgVar.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    dsg dsgVar3 = new dsg(sg5Var, (byte) 3);
                    usgVar.w = 1;
                    return rg5Var.a(dsgVar3, usgVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (ja3Var instanceof sug) {
                    sugVar = (sug) ja3Var;
                    int i9 = sugVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        sugVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        sugVar = new sug(this, ja3Var);
                    }
                } else {
                    sugVar = new sug(this, ja3Var);
                }
                Object obj5 = sugVar.v;
                int i10 = sugVar.w;
                if (i10 == 0) {
                    d26.N(obj5);
                    jig jigVar2 = new jig(sg5Var, (byte) 15);
                    sugVar.w = 1;
                    return rg5Var.a(jigVar2, sugVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof z6h) {
                    z6hVar = (z6h) ja3Var;
                    int i11 = z6hVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        z6hVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        z6hVar = new z6h(this, ja3Var);
                    }
                } else {
                    z6hVar = new z6h(this, ja3Var);
                }
                Object obj6 = z6hVar.v;
                int i12 = z6hVar.w;
                if (i12 == 0) {
                    d26.N(obj6);
                    jig jigVar3 = new jig(sg5Var, (byte) 17);
                    z6hVar.w = 1;
                    return rg5Var.a(jigVar3, z6hVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i12 == 1) {
                    d26.N(obj6);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
