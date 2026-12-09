package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class nw0 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5[] t;

    public /* synthetic */ nw0(rg5[] rg5VarArr, byte b) {
        this.q = b;
        this.t = rg5VarArr;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:73:0x0131  */
    /* JADX WARN: Code duplicated, block: B:88:0x016f  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        kw0 kw0Var;
        rw0 rw0Var;
        h91 h91Var;
        mk6 mk6Var;
        bie bieVar;
        rug rugVar;
        byte b = this.q;
        byte b2 = 0;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        rg5[] rg5VarArr = this.t;
        byte b3 = 1;
        byte b4 = 3;
        ja3 ja3Var2 = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof kw0) {
                    kw0Var = (kw0) ja3Var;
                    int i = kw0Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        kw0Var.w = i - Integer.MIN_VALUE;
                    } else {
                        kw0Var = new kw0(this, ja3Var);
                    }
                } else {
                    kw0Var = new kw0(this, ja3Var);
                }
                Object obj = kw0Var.v;
                int i2 = kw0Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                lw0 lw0Var = new lw0(rg5VarArr, (byte) 0);
                mw0 mw0Var = new mw0(b4, ja3Var2, b2);
                kw0Var.w = 1;
                return d26.m(kw0Var, sg5Var, lw0Var, mw0Var, rg5VarArr) == jc3Var ? jc3Var : woiVar;
            case 1:
                if (ja3Var instanceof rw0) {
                    rw0Var = (rw0) ja3Var;
                    int i3 = rw0Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        rw0Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        rw0Var = new rw0(this, ja3Var);
                    }
                } else {
                    rw0Var = new rw0(this, ja3Var);
                }
                Object obj2 = rw0Var.v;
                int i4 = rw0Var.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                sw0 sw0Var = new sw0(rg5VarArr, (byte) 0);
                tw0 tw0Var = new tw0();
                rw0Var.w = 1;
                return d26.m(rw0Var, sg5Var, sw0Var, tw0Var, rg5VarArr) == jc3Var ? jc3Var : woiVar;
            case 2:
                if (ja3Var instanceof h91) {
                    h91Var = (h91) ja3Var;
                    int i5 = h91Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        h91Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        h91Var = new h91(this, ja3Var);
                    }
                } else {
                    h91Var = new h91(this, ja3Var);
                }
                Object obj3 = h91Var.v;
                int i6 = h91Var.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                lw0 lw0Var2 = new lw0(rg5VarArr, (byte) 1);
                mw0 mw0Var2 = new mw0(b4, ja3Var2, b3);
                h91Var.w = 1;
                return d26.m(h91Var, sg5Var, lw0Var2, mw0Var2, rg5VarArr) == jc3Var ? jc3Var : woiVar;
            case 3:
                if (ja3Var instanceof mk6) {
                    mk6Var = (mk6) ja3Var;
                    int i7 = mk6Var.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        mk6Var.w = i7 - Integer.MIN_VALUE;
                    } else {
                        mk6Var = new mk6(this, ja3Var);
                    }
                } else {
                    mk6Var = new mk6(this, ja3Var);
                }
                Object obj4 = mk6Var.v;
                int i8 = mk6Var.w;
                if (i8 != 0) {
                    if (i8 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                lw0 lw0Var3 = new lw0(rg5VarArr, (byte) 2);
                mw0 mw0Var3 = new mw0(b4, ja3Var2, (byte) 2);
                mk6Var.w = 1;
                return d26.m(mk6Var, sg5Var, lw0Var3, mw0Var3, rg5VarArr) == jc3Var ? jc3Var : woiVar;
            case 4:
                if (ja3Var instanceof bie) {
                    bieVar = (bie) ja3Var;
                    int i9 = bieVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        bieVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        bieVar = new bie(this, ja3Var);
                    }
                } else {
                    bieVar = new bie(this, ja3Var);
                }
                Object obj5 = bieVar.v;
                int i10 = bieVar.w;
                if (i10 != 0) {
                    if (i10 == 1) {
                        d26.N(obj5);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
                lw0 lw0Var4 = new lw0(rg5VarArr, (byte) 3);
                mw0 mw0Var4 = new mw0(b4, ja3Var2, b4);
                bieVar.w = 1;
                return d26.m(bieVar, sg5Var, lw0Var4, mw0Var4, rg5VarArr) == jc3Var ? jc3Var : woiVar;
            case 5:
                if (ja3Var instanceof rug) {
                    rugVar = (rug) ja3Var;
                    int i11 = rugVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        rugVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        rugVar = new rug(this, ja3Var);
                    }
                } else {
                    rugVar = new rug(this, ja3Var);
                }
                Object obj6 = rugVar.v;
                int i12 = rugVar.w;
                if (i12 != 0) {
                    if (i12 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                lw0 lw0Var5 = new lw0(rg5VarArr, (byte) 4);
                mw0 mw0Var5 = new mw0(b4, ja3Var2, (byte) 4);
                rugVar.w = 1;
                return d26.m(rugVar, sg5Var, lw0Var5, mw0Var5, rg5VarArr) == jc3Var ? jc3Var : woiVar;
            default:
                Object objM = d26.m(ja3Var, sg5Var, new lw0(rg5VarArr, (byte) 5), new mw0(b4, ja3Var2, (byte) 5), rg5VarArr);
                return objM == jc3Var ? objM : woiVar;
        }
    }
}
