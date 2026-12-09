package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vd3 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ n5g t;

    public /* synthetic */ vd3(n5g n5gVar, byte b) {
        this.q = b;
        this.t = n5gVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    /* JADX WARN: Code duplicated, block: B:74:0x0138  */
    /* JADX WARN: Code duplicated, block: B:87:0x0170  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        td3 td3Var;
        ax5 ax5Var;
        aua auaVar;
        ydc ydcVar;
        izd izdVar;
        kzd kzdVar;
        mzd mzdVar;
        byte b = this.q;
        byte b2 = 12;
        n5g n5gVar = this.t;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        byte b3 = 1;
        switch (b) {
            case 0:
                if (ja3Var instanceof td3) {
                    td3Var = (td3) ja3Var;
                    int i = td3Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        td3Var.w = i - Integer.MIN_VALUE;
                    } else {
                        td3Var = new td3(this, ja3Var);
                    }
                } else {
                    td3Var = new td3(this, ja3Var);
                }
                Object obj = td3Var.v;
                int i2 = td3Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                e9 e9Var = new e9(sg5Var, b2);
                td3Var.w = 1;
                n5gVar.a(e9Var, td3Var);
                return jc3Var;
            case 1:
                if (ja3Var instanceof ax5) {
                    ax5Var = (ax5) ja3Var;
                    int i3 = ax5Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        ax5Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        ax5Var = new ax5(this, ja3Var);
                    }
                } else {
                    ax5Var = new ax5(this, ja3Var);
                }
                Object obj2 = ax5Var.v;
                int i4 = ax5Var.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                e9 e9Var2 = new e9(sg5Var, (byte) 16);
                ax5Var.w = 1;
                n5gVar.a(e9Var2, ax5Var);
                return jc3Var;
            case 2:
                if (ja3Var instanceof aua) {
                    auaVar = (aua) ja3Var;
                    int i5 = auaVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        auaVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        auaVar = new aua(this, ja3Var);
                    }
                } else {
                    auaVar = new aua(this, ja3Var);
                }
                Object obj3 = auaVar.v;
                int i6 = auaVar.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                yq9 yq9Var = new yq9(sg5Var, (byte) 11);
                auaVar.w = 1;
                n5gVar.a(yq9Var, auaVar);
                return jc3Var;
            case 3:
                if (ja3Var instanceof ydc) {
                    ydcVar = (ydc) ja3Var;
                    int i7 = ydcVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        ydcVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        ydcVar = new ydc(this, ja3Var);
                    }
                } else {
                    ydcVar = new ydc(this, ja3Var);
                }
                Object obj4 = ydcVar.v;
                int i8 = ydcVar.w;
                if (i8 != 0) {
                    if (i8 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                xdc xdcVar = new xdc(sg5Var, b3);
                ydcVar.w = 1;
                n5gVar.a(xdcVar, ydcVar);
                return jc3Var;
            case 4:
                if (ja3Var instanceof izd) {
                    izdVar = (izd) ja3Var;
                    int i9 = izdVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        izdVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        izdVar = new izd(this, ja3Var);
                    }
                } else {
                    izdVar = new izd(this, ja3Var);
                }
                Object obj5 = izdVar.v;
                int i10 = izdVar.w;
                if (i10 != 0) {
                    if (i10 == 1) {
                        d26.N(obj5);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
                xdc xdcVar2 = new xdc(sg5Var, b2);
                izdVar.w = 1;
                n5gVar.a(xdcVar2, izdVar);
                return jc3Var;
            case 5:
                if (ja3Var instanceof kzd) {
                    kzdVar = (kzd) ja3Var;
                    int i11 = kzdVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        kzdVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        kzdVar = new kzd(this, ja3Var);
                    }
                } else {
                    kzdVar = new kzd(this, ja3Var);
                }
                Object obj6 = kzdVar.v;
                int i12 = kzdVar.w;
                if (i12 != 0) {
                    if (i12 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                xdc xdcVar3 = new xdc(sg5Var, (byte) 13);
                kzdVar.w = 1;
                n5gVar.a(xdcVar3, kzdVar);
                return jc3Var;
            default:
                if (ja3Var instanceof mzd) {
                    mzdVar = (mzd) ja3Var;
                    int i13 = mzdVar.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        mzdVar.w = i13 - Integer.MIN_VALUE;
                    } else {
                        mzdVar = new mzd(this, ja3Var);
                    }
                } else {
                    mzdVar = new mzd(this, ja3Var);
                }
                Object obj7 = mzdVar.v;
                int i14 = mzdVar.w;
                if (i14 != 0) {
                    if (i14 == 1) {
                        d26.N(obj7);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj7);
                xdc xdcVar4 = new xdc(sg5Var, (byte) 14);
                mzdVar.w = 1;
                n5gVar.a(xdcVar4, mzdVar);
                return jc3Var;
        }
    }
}
