package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f9 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ oyc t;

    public /* synthetic */ f9(oyc oycVar, byte b) {
        this.q = b;
        this.t = oycVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:61:0x0100  */
    /* JADX WARN: Code duplicated, block: B:74:0x0138  */
    /* JADX WARN: Code duplicated, block: B:87:0x016e  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        c9 c9Var;
        h9 h9Var;
        w18 w18Var;
        eba ebaVar;
        bza bzaVar;
        h7h h7hVar;
        jxj jxjVar;
        byte b = this.q;
        oyc oycVar = this.t;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (ja3Var instanceof c9) {
                    c9Var = (c9) ja3Var;
                    int i = c9Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c9Var.w = i - Integer.MIN_VALUE;
                    } else {
                        c9Var = new c9(this, ja3Var);
                    }
                } else {
                    c9Var = new c9(this, ja3Var);
                }
                Object obj = c9Var.v;
                int i2 = c9Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                e9 e9Var = new e9(sg5Var, (byte) 0);
                c9Var.w = 1;
                oycVar.a(e9Var, c9Var);
                return jc3Var;
            case 1:
                if (ja3Var instanceof h9) {
                    h9Var = (h9) ja3Var;
                    int i3 = h9Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        h9Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        h9Var = new h9(this, ja3Var);
                    }
                } else {
                    h9Var = new h9(this, ja3Var);
                }
                Object obj2 = h9Var.v;
                int i4 = h9Var.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                e9 e9Var2 = new e9(sg5Var, b2);
                h9Var.w = 1;
                oycVar.a(e9Var2, h9Var);
                return jc3Var;
            case 2:
                if (ja3Var instanceof w18) {
                    w18Var = (w18) ja3Var;
                    int i5 = w18Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        w18Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        w18Var = new w18(this, ja3Var);
                    }
                } else {
                    w18Var = new w18(this, ja3Var);
                }
                Object obj3 = w18Var.v;
                int i6 = w18Var.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                e9 e9Var3 = new e9(sg5Var, (byte) 19);
                w18Var.w = 1;
                oycVar.a(e9Var3, w18Var);
                return jc3Var;
            case 3:
                if (ja3Var instanceof eba) {
                    ebaVar = (eba) ja3Var;
                    int i7 = ebaVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        ebaVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        ebaVar = new eba(this, ja3Var);
                    }
                } else {
                    ebaVar = new eba(this, ja3Var);
                }
                Object obj4 = ebaVar.v;
                int i8 = ebaVar.w;
                if (i8 != 0) {
                    if (i8 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                yq9 yq9Var = new yq9(sg5Var, (byte) 2);
                ebaVar.w = 1;
                oycVar.a(yq9Var, ebaVar);
                return jc3Var;
            case 4:
                if (ja3Var instanceof bza) {
                    bzaVar = (bza) ja3Var;
                    int i9 = bzaVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        bzaVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        bzaVar = new bza(this, ja3Var);
                    }
                } else {
                    bzaVar = new bza(this, ja3Var);
                }
                Object obj5 = bzaVar.v;
                int i10 = bzaVar.w;
                if (i10 != 0) {
                    if (i10 == 1) {
                        d26.N(obj5);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
                yq9 yq9Var2 = new yq9(sg5Var, (byte) 16);
                bzaVar.w = 1;
                oycVar.a(yq9Var2, bzaVar);
                return jc3Var;
            case 5:
                if (ja3Var instanceof h7h) {
                    h7hVar = (h7h) ja3Var;
                    int i11 = h7hVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        h7hVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        h7hVar = new h7h(this, ja3Var);
                    }
                } else {
                    h7hVar = new h7h(this, ja3Var);
                }
                Object obj6 = h7hVar.v;
                int i12 = h7hVar.w;
                if (i12 != 0) {
                    if (i12 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                dsg dsgVar = new dsg(sg5Var, (byte) 4);
                h7hVar.w = 1;
                oycVar.a(dsgVar, h7hVar);
                return jc3Var;
            default:
                if (ja3Var instanceof jxj) {
                    jxjVar = (jxj) ja3Var;
                    int i13 = jxjVar.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        jxjVar.w = i13 - Integer.MIN_VALUE;
                    } else {
                        jxjVar = new jxj(this, ja3Var);
                    }
                } else {
                    jxjVar = new jxj(this, ja3Var);
                }
                Object obj7 = jxjVar.v;
                int i14 = jxjVar.w;
                if (i14 != 0) {
                    if (i14 == 1) {
                        d26.N(obj7);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj7);
                dsg dsgVar2 = new dsg(sg5Var, (byte) 13);
                jxjVar.w = 1;
                oycVar.a(dsgVar2, jxjVar);
                return jc3Var;
        }
    }
}
