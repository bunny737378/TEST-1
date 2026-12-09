package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ba0 implements rg5 {
    public final /* synthetic */ byte q;
    public final Object t;

    public /* synthetic */ ba0(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x017f  */
    /* JADX WARN: Code duplicated, block: B:127:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Code duplicated, block: B:143:0x021b  */
    /* JADX WARN: Code duplicated, block: B:159:0x0259  */
    /* JADX WARN: Code duplicated, block: B:175:0x0295  */
    /* JADX WARN: Code duplicated, block: B:191:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:204:0x030a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:74:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0143  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        z90 z90Var;
        n41 n41Var;
        pb2 pb2Var;
        yb2 yb2Var;
        si3 si3Var;
        no3 no3Var;
        x37 x37Var;
        h88 h88Var;
        zia ziaVar;
        v0 v0Var;
        ljd ljdVar;
        Throwable th;
        wug wugVar;
        ebj ebjVar;
        byte b = this.q;
        byte b2 = 9;
        byte b3 = 8;
        ja3 ja3Var2 = null;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                if (ja3Var instanceof z90) {
                    z90Var = (z90) ja3Var;
                    int i = z90Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        z90Var.w = i - Integer.MIN_VALUE;
                    } else {
                        z90Var = new z90(this, ja3Var);
                    }
                } else {
                    z90Var = new z90(this, ja3Var);
                }
                Object obj2 = z90Var.v;
                int i2 = z90Var.w;
                if (i2 == 0) {
                    d26.N(obj2);
                    ed edVar = new ed(sg5Var, b3);
                    z90Var.w = 1;
                    if (((l5g) obj).a(edVar, z90Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i2 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj2);
                }
                return woiVar;
            case 1:
                if (ja3Var instanceof n41) {
                    n41Var = (n41) ja3Var;
                    int i3 = n41Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        n41Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        n41Var = new n41(this, ja3Var);
                    }
                } else {
                    n41Var = new n41(this, ja3Var);
                }
                Object obj3 = n41Var.v;
                int i4 = n41Var.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                e9 e9Var = new e9(sg5Var, (byte) 5);
                n41Var.w = 1;
                ((n5g) obj).a(e9Var, n41Var);
                return jc3Var;
            case 2:
                if (ja3Var instanceof pb2) {
                    pb2Var = (pb2) ja3Var;
                    int i5 = pb2Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        pb2Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        pb2Var = new pb2(this, ja3Var);
                    }
                } else {
                    pb2Var = new pb2(this, ja3Var);
                }
                Object obj4 = pb2Var.v;
                int i6 = pb2Var.w;
                if (i6 == 0) {
                    d26.N(obj4);
                    u91 u91Var = new u91(sg5Var, b3);
                    pb2Var.w = 1;
                    if (((ob2) obj).a(u91Var, pb2Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i6 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj4);
                }
                return woiVar;
            case 3:
                if (ja3Var instanceof yb2) {
                    yb2Var = (yb2) ja3Var;
                    int i7 = yb2Var.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        yb2Var.w = i7 - Integer.MIN_VALUE;
                    } else {
                        yb2Var = new yb2(this, ja3Var);
                    }
                } else {
                    yb2Var = new yb2(this, ja3Var);
                }
                Object obj5 = yb2Var.v;
                int i8 = yb2Var.w;
                if (i8 == 0) {
                    d26.N(obj5);
                    u91 u91Var2 = new u91(sg5Var, b2);
                    yb2Var.w = 1;
                    if (((xrb) obj).a(u91Var2, yb2Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i8 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj5);
                }
                return woiVar;
            case 4:
                if (ja3Var instanceof si3) {
                    si3Var = (si3) ja3Var;
                    int i9 = si3Var.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        si3Var.w = i9 - Integer.MIN_VALUE;
                    } else {
                        si3Var = new si3(this, ja3Var);
                    }
                } else {
                    si3Var = new si3(this, ja3Var);
                }
                Object obj6 = si3Var.v;
                int i10 = si3Var.w;
                if (i10 == 0) {
                    d26.N(obj6);
                    u91 u91Var3 = new u91(sg5Var, (byte) 14);
                    si3Var.w = 1;
                    if (((c83) obj).a(u91Var3, si3Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i10 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj6);
                }
                return woiVar;
            case 5:
                if (ja3Var instanceof no3) {
                    no3Var = (no3) ja3Var;
                    int i11 = no3Var.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        no3Var.w = i11 - Integer.MIN_VALUE;
                    } else {
                        no3Var = new no3(this, ja3Var);
                    }
                } else {
                    no3Var = new no3(this, ja3Var);
                }
                Object obj7 = no3Var.v;
                int i12 = no3Var.w;
                if (i12 == 0) {
                    d26.N(obj7);
                    u91 u91Var4 = new u91(sg5Var, (byte) 15);
                    no3Var.w = 1;
                    if (((kh5) obj).a(u91Var4, no3Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i12 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj7);
                }
                return woiVar;
            case 6:
                oy0 oy0Var = new oy0(b2, ja3Var2, (vt5) obj, sg5Var);
                ug5 ug5Var = new ug5(ja3Var, ja3Var.s());
                Object objF0 = jn4.f0(ug5Var, true, ug5Var, oy0Var);
                return objF0 == jc3Var ? objF0 : woiVar;
            case 7:
                Object objM = sg5Var.m(obj, ja3Var);
                return objM == jc3Var ? objM : woiVar;
            case 8:
                if (ja3Var instanceof x37) {
                    x37Var = (x37) ja3Var;
                    int i13 = x37Var.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        x37Var.w = i13 - Integer.MIN_VALUE;
                    } else {
                        x37Var = new x37(this, ja3Var);
                    }
                } else {
                    x37Var = new x37(this, ja3Var);
                }
                Object obj8 = x37Var.v;
                int i14 = x37Var.w;
                if (i14 == 0) {
                    d26.N(obj8);
                    u91 u91Var5 = new u91(sg5Var, (byte) 29);
                    x37Var.w = 1;
                    if (((ba1) obj).a(u91Var5, x37Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i14 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj8);
                }
                return woiVar;
            case 9:
                if (ja3Var instanceof h88) {
                    h88Var = (h88) ja3Var;
                    int i15 = h88Var.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        h88Var.w = i15 - Integer.MIN_VALUE;
                    } else {
                        h88Var = new h88(this, ja3Var);
                    }
                } else {
                    h88Var = new h88(this, ja3Var);
                }
                Object obj9 = h88Var.v;
                int i16 = h88Var.w;
                if (i16 == 0) {
                    d26.N(obj9);
                    i57 i57Var = new i57(sg5Var, b3);
                    h88Var.w = 1;
                    if (((ba0) obj).a(i57Var, h88Var) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i16 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj9);
                }
                return woiVar;
            case 10:
                if (ja3Var instanceof zia) {
                    ziaVar = (zia) ja3Var;
                    int i17 = ziaVar.w;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        ziaVar.w = i17 - Integer.MIN_VALUE;
                    } else {
                        ziaVar = new zia(this, ja3Var);
                    }
                } else {
                    ziaVar = new zia(this, ja3Var);
                }
                Object obj10 = ziaVar.v;
                int i18 = ziaVar.w;
                if (i18 != 0) {
                    if (i18 == 1) {
                        d26.N(obj10);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj10);
                kh9 kh9Var = new kh9(sg5Var, b3);
                ziaVar.w = 1;
                ((myc) obj).a(kh9Var, ziaVar);
                return jc3Var;
            case 11:
                if (ja3Var instanceof v0) {
                    v0Var = (v0) ja3Var;
                    int i19 = v0Var.y;
                    if ((i19 & Integer.MIN_VALUE) != 0) {
                        v0Var.y = i19 - Integer.MIN_VALUE;
                    } else {
                        v0Var = new v0(this, ja3Var);
                    }
                } else {
                    v0Var = new v0(this, ja3Var);
                }
                Object obj11 = v0Var.w;
                int i20 = v0Var.y;
                if (i20 != 0) {
                    if (i20 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ljdVar = v0Var.v;
                    try {
                        d26.N(obj11);
                        ljdVar.y();
                        return woiVar;
                    } catch (Throwable th2) {
                        th = th2;
                        ljdVar.y();
                        throw th;
                    }
                }
                d26.N(obj11);
                yb3 yb3Var = v0Var.t;
                yb3Var.getClass();
                ljd ljdVar2 = new ljd(sg5Var, yb3Var);
                try {
                    v0Var.v = ljdVar2;
                    v0Var.y = 1;
                    Object objP = ((ut5) obj).p(ljdVar2, v0Var);
                    if (objP != jc3Var) {
                        objP = woiVar;
                    }
                    if (objP == jc3Var) {
                        return jc3Var;
                    }
                    ljdVar = ljdVar2;
                    ljdVar.y();
                    return woiVar;
                } catch (Throwable th3) {
                    ljdVar = ljdVar2;
                    th = th3;
                    ljdVar.y();
                    throw th;
                }
            case 12:
                if (ja3Var instanceof wug) {
                    wugVar = (wug) ja3Var;
                    int i21 = wugVar.w;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        wugVar.w = i21 - Integer.MIN_VALUE;
                    } else {
                        wugVar = new wug(this, ja3Var);
                    }
                } else {
                    wugVar = new wug(this, ja3Var);
                }
                Object obj12 = wugVar.v;
                int i22 = wugVar.w;
                if (i22 == 0) {
                    d26.N(obj12);
                    jig jigVar = new jig(sg5Var, (byte) 16);
                    wugVar.w = 1;
                    if (((ba0) obj).a(jigVar, wugVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i22 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj12);
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                if (ja3Var instanceof ebj) {
                    ebjVar = (ebj) ja3Var;
                    int i23 = ebjVar.w;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        ebjVar.w = i23 - Integer.MIN_VALUE;
                    } else {
                        ebjVar = new ebj(this, ja3Var);
                    }
                } else {
                    ebjVar = new ebj(this, ja3Var);
                }
                Object obj13 = ebjVar.v;
                int i24 = ebjVar.w;
                if (i24 == 0) {
                    d26.N(obj13);
                    jig jigVar2 = new jig(sg5Var, (byte) 22);
                    ebjVar.w = 1;
                    if (((abj) obj).a(jigVar2, ebjVar) == jc3Var) {
                        return jc3Var;
                    }
                } else {
                    if (i24 != 1) {
                        ds.r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    d26.N(obj13);
                }
                return woiVar;
            default:
                Object objA = ((aj5) obj).a(new jig(sg5Var, (byte) 23), ja3Var);
                return objA == jc3Var ? objA : woiVar;
        }
    }
}
