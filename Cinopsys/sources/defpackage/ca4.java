package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ca4 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ph5 t;

    public /* synthetic */ ca4(ph5 ph5Var, byte b) {
        this.q = b;
        this.t = ph5Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x010c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0147  */
    /* JADX WARN: Code duplicated, block: B:99:0x0182  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        aa4 aa4Var;
        hdc hdcVar;
        jdc jdcVar;
        dec decVar;
        fec fecVar;
        x3e x3eVar;
        jye jyeVar;
        byte b = this.q;
        woi woiVar = woi.a;
        ph5 ph5Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof aa4) {
                    aa4Var = (aa4) ja3Var;
                    int i = aa4Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        aa4Var.w = i - Integer.MIN_VALUE;
                    } else {
                        aa4Var = new aa4(this, ja3Var);
                    }
                } else {
                    aa4Var = new aa4(this, ja3Var);
                }
                Object obj = aa4Var.v;
                int i2 = aa4Var.w;
                if (i2 == 0) {
                    d26.N(obj);
                    e9 e9Var = new e9(sg5Var, (byte) 13);
                    aa4Var.w = 1;
                    return ph5Var.a(e9Var, aa4Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof hdc) {
                    hdcVar = (hdc) ja3Var;
                    int i3 = hdcVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        hdcVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        hdcVar = new hdc(this, ja3Var);
                    }
                } else {
                    hdcVar = new hdc(this, ja3Var);
                }
                Object obj2 = hdcVar.v;
                int i4 = hdcVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    yq9 yq9Var = new yq9(sg5Var, (byte) 28);
                    hdcVar.w = 1;
                    return ph5Var.a(yq9Var, hdcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 2:
                if (ja3Var instanceof jdc) {
                    jdcVar = (jdc) ja3Var;
                    int i5 = jdcVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        jdcVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        jdcVar = new jdc(this, ja3Var);
                    }
                } else {
                    jdcVar = new jdc(this, ja3Var);
                }
                Object obj3 = jdcVar.v;
                int i6 = jdcVar.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    yq9 yq9Var2 = new yq9(sg5Var, (byte) 29);
                    jdcVar.w = 1;
                    return ph5Var.a(yq9Var2, jdcVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 3:
                if (ja3Var instanceof dec) {
                    decVar = (dec) ja3Var;
                    int i7 = decVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        decVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        decVar = new dec(this, ja3Var);
                    }
                } else {
                    decVar = new dec(this, ja3Var);
                }
                Object obj4 = decVar.v;
                int i8 = decVar.w;
                if (i8 == 0) {
                    d26.N(obj4);
                    xdc xdcVar = new xdc(sg5Var, (byte) 2);
                    decVar.w = 1;
                    return ph5Var.a(xdcVar, decVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i8 == 1) {
                    d26.N(obj4);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                if (ja3Var instanceof fec) {
                    fecVar = (fec) ja3Var;
                    int i9 = fecVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        fecVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        fecVar = new fec(this, ja3Var);
                    }
                } else {
                    fecVar = new fec(this, ja3Var);
                }
                Object obj5 = fecVar.v;
                int i10 = fecVar.w;
                if (i10 == 0) {
                    d26.N(obj5);
                    xdc xdcVar2 = new xdc(sg5Var, (byte) 3);
                    fecVar.w = 1;
                    return ph5Var.a(xdcVar2, fecVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i10 == 1) {
                    d26.N(obj5);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                if (ja3Var instanceof x3e) {
                    x3eVar = (x3e) ja3Var;
                    int i11 = x3eVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        x3eVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        x3eVar = new x3e(this, ja3Var);
                    }
                } else {
                    x3eVar = new x3e(this, ja3Var);
                }
                Object obj6 = x3eVar.v;
                int i12 = x3eVar.w;
                if (i12 == 0) {
                    d26.N(obj6);
                    xdc xdcVar3 = new xdc(sg5Var, (byte) 18);
                    x3eVar.w = 1;
                    return ph5Var.a(xdcVar3, x3eVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i12 == 1) {
                    d26.N(obj6);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof jye) {
                    jyeVar = (jye) ja3Var;
                    int i13 = jyeVar.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        jyeVar.w = i13 - Integer.MIN_VALUE;
                    } else {
                        jyeVar = new jye(this, ja3Var);
                    }
                } else {
                    jyeVar = new jye(this, ja3Var);
                }
                Object obj7 = jyeVar.v;
                int i14 = jyeVar.w;
                if (i14 == 0) {
                    d26.N(obj7);
                    xdc xdcVar4 = new xdc(sg5Var, (byte) 21);
                    jyeVar.w = 1;
                    return ph5Var.a(xdcVar4, jyeVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i14 == 1) {
                    d26.N(obj7);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
