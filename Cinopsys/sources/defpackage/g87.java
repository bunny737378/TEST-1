package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g87 implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5[] t;

    public /* synthetic */ g87(rg5[] rg5VarArr, byte b) {
        this.q = b;
        this.t = rg5VarArr;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x01de  */
    /* JADX WARN: Code duplicated, block: B:24:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:69:0x0122  */
    /* JADX WARN: Code duplicated, block: B:84:0x0161  */
    /* JADX WARN: Code duplicated, block: B:99:0x019f  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        f87 f87Var;
        q18 q18Var;
        r28 r28Var;
        h3e h3eVar;
        jie jieVar;
        o5j o5jVar;
        q5j q5jVar;
        r5j r5jVar;
        byte b = this.q;
        byte b2 = 5;
        byte b3 = 6;
        byte b4 = 7;
        byte b5 = 8;
        woi woiVar = woi.a;
        rg5[] rg5VarArr = this.t;
        jc3 jc3Var = jc3.q;
        byte b6 = 3;
        byte b7 = 1;
        ja3 ja3Var2 = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof f87) {
                    f87Var = (f87) ja3Var;
                    int i = f87Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        f87Var.w = i - Integer.MIN_VALUE;
                    } else {
                        f87Var = new f87(this, ja3Var);
                    }
                } else {
                    f87Var = new f87(this, ja3Var);
                }
                Object obj = f87Var.v;
                int i2 = f87Var.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj);
                sw0 sw0Var = new sw0(rg5VarArr, (byte) 1);
                tw0 tw0Var = new tw0(b6, ja3Var2, b7);
                f87Var.w = 1;
                return d26.m(f87Var, sg5Var, sw0Var, tw0Var, rg5VarArr) == jc3Var ? jc3Var : woiVar;
            case 1:
                if (ja3Var instanceof q18) {
                    q18Var = (q18) ja3Var;
                    int i3 = q18Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        q18Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        q18Var = new q18(this, ja3Var);
                    }
                } else {
                    q18Var = new q18(this, ja3Var);
                }
                Object obj2 = q18Var.v;
                int i4 = q18Var.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                sw0 sw0Var2 = new sw0(rg5VarArr, (byte) 2);
                tw0 tw0Var2 = new tw0(b6, ja3Var2, (byte) 2);
                q18Var.w = 1;
                return d26.m(q18Var, sg5Var, sw0Var2, tw0Var2, rg5VarArr) == jc3Var ? jc3Var : woiVar;
            case 2:
                if (ja3Var instanceof r28) {
                    r28Var = (r28) ja3Var;
                    int i5 = r28Var.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        r28Var.w = i5 - Integer.MIN_VALUE;
                    } else {
                        r28Var = new r28(this, ja3Var);
                    }
                } else {
                    r28Var = new r28(this, ja3Var);
                }
                Object obj3 = r28Var.v;
                int i6 = r28Var.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                sw0 sw0Var3 = new sw0(rg5VarArr, (byte) 3);
                tw0 tw0Var3 = new tw0(b6, ja3Var2, b6);
                r28Var.w = 1;
                return d26.m(r28Var, sg5Var, sw0Var3, tw0Var3, rg5VarArr) == jc3Var ? jc3Var : woiVar;
            case 3:
                if (ja3Var instanceof h3e) {
                    h3eVar = (h3e) ja3Var;
                    int i7 = h3eVar.w;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        h3eVar.w = i7 - Integer.MIN_VALUE;
                    } else {
                        h3eVar = new h3e(this, ja3Var);
                    }
                } else {
                    h3eVar = new h3e(this, ja3Var);
                }
                Object obj4 = h3eVar.v;
                int i8 = h3eVar.w;
                if (i8 != 0) {
                    if (i8 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                sw0 sw0Var4 = new sw0(rg5VarArr, (byte) 5);
                tw0 tw0Var4 = new tw0(b6, ja3Var2, (byte) 4);
                h3eVar.w = 1;
                return d26.m(h3eVar, sg5Var, sw0Var4, tw0Var4, rg5VarArr) == jc3Var ? jc3Var : woiVar;
            case 4:
                if (ja3Var instanceof jie) {
                    jieVar = (jie) ja3Var;
                    int i9 = jieVar.w;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        jieVar.w = i9 - Integer.MIN_VALUE;
                    } else {
                        jieVar = new jie(this, ja3Var);
                    }
                } else {
                    jieVar = new jie(this, ja3Var);
                }
                Object obj5 = jieVar.v;
                int i10 = jieVar.w;
                if (i10 != 0) {
                    if (i10 == 1) {
                        d26.N(obj5);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj5);
                sw0 sw0Var5 = new sw0(rg5VarArr, (byte) 6);
                tw0 tw0Var5 = new tw0(b6, ja3Var2, b2);
                jieVar.w = 1;
                return d26.m(jieVar, sg5Var, sw0Var5, tw0Var5, rg5VarArr) == jc3Var ? jc3Var : woiVar;
            case 5:
                if (ja3Var instanceof o5j) {
                    o5jVar = (o5j) ja3Var;
                    int i11 = o5jVar.w;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        o5jVar.w = i11 - Integer.MIN_VALUE;
                    } else {
                        o5jVar = new o5j(this, ja3Var);
                    }
                } else {
                    o5jVar = new o5j(this, ja3Var);
                }
                Object obj6 = o5jVar.v;
                int i12 = o5jVar.w;
                if (i12 != 0) {
                    if (i12 == 1) {
                        d26.N(obj6);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj6);
                sw0 sw0Var6 = new sw0(rg5VarArr, (byte) 7);
                tw0 tw0Var6 = new tw0(b6, ja3Var2, b3);
                o5jVar.w = 1;
                return d26.m(o5jVar, sg5Var, sw0Var6, tw0Var6, rg5VarArr) == jc3Var ? jc3Var : woiVar;
            case 6:
                if (ja3Var instanceof q5j) {
                    q5jVar = (q5j) ja3Var;
                    int i13 = q5jVar.w;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        q5jVar.w = i13 - Integer.MIN_VALUE;
                    } else {
                        q5jVar = new q5j(this, ja3Var);
                    }
                } else {
                    q5jVar = new q5j(this, ja3Var);
                }
                Object obj7 = q5jVar.v;
                int i14 = q5jVar.w;
                if (i14 != 0) {
                    if (i14 == 1) {
                        d26.N(obj7);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj7);
                sw0 sw0Var7 = new sw0(rg5VarArr, (byte) 8);
                tw0 tw0Var7 = new tw0(b6, ja3Var2, b4);
                q5jVar.w = 1;
                return d26.m(q5jVar, sg5Var, sw0Var7, tw0Var7, rg5VarArr) == jc3Var ? jc3Var : woiVar;
            default:
                if (ja3Var instanceof r5j) {
                    r5jVar = (r5j) ja3Var;
                    int i15 = r5jVar.w;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        r5jVar.w = i15 - Integer.MIN_VALUE;
                    } else {
                        r5jVar = new r5j(this, ja3Var);
                    }
                } else {
                    r5jVar = new r5j(this, ja3Var);
                }
                Object obj8 = r5jVar.v;
                int i16 = r5jVar.w;
                if (i16 != 0) {
                    if (i16 == 1) {
                        d26.N(obj8);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj8);
                sw0 sw0Var8 = new sw0(rg5VarArr, (byte) 9);
                tw0 tw0Var8 = new tw0(b6, ja3Var2, b5);
                r5jVar.w = 1;
                return d26.m(r5jVar, sg5Var, sw0Var8, tw0Var8, rg5VarArr) == jc3Var ? jc3Var : woiVar;
        }
    }
}
