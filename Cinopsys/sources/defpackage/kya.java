package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kya implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ f42 t;

    public /* synthetic */ kya(f42 f42Var, byte b) {
        this.q = b;
        this.t = f42Var;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0098  */
    /* JADX WARN: Code duplicated, block: B:9:0x0022  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        iya iyaVar;
        h5j h5jVar;
        j5j j5jVar;
        byte b = this.q;
        woi woiVar = woi.a;
        f42 f42Var = this.t;
        jc3 jc3Var = jc3.q;
        switch (b) {
            case 0:
                if (ja3Var instanceof iya) {
                    iyaVar = (iya) ja3Var;
                    int i = iyaVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        iyaVar.w = i - Integer.MIN_VALUE;
                    } else {
                        iyaVar = new iya(this, ja3Var);
                    }
                } else {
                    iyaVar = new iya(this, ja3Var);
                }
                Object obj = iyaVar.v;
                int i2 = iyaVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    yq9 yq9Var = new yq9(sg5Var, (byte) 14);
                    iyaVar.w = 1;
                    return f42Var.a(yq9Var, iyaVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof h5j) {
                    h5jVar = (h5j) ja3Var;
                    int i3 = h5jVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        h5jVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        h5jVar = new h5j(this, ja3Var);
                    }
                } else {
                    h5jVar = new h5j(this, ja3Var);
                }
                Object obj2 = h5jVar.v;
                int i4 = h5jVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    dsg dsgVar = new dsg(sg5Var, (byte) 10);
                    h5jVar.w = 1;
                    return f42Var.a(dsgVar, h5jVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof j5j) {
                    j5jVar = (j5j) ja3Var;
                    int i5 = j5jVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        j5jVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        j5jVar = new j5j(this, ja3Var);
                    }
                } else {
                    j5jVar = new j5j(this, ja3Var);
                }
                Object obj3 = j5jVar.v;
                int i6 = j5jVar.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    dsg dsgVar2 = new dsg(sg5Var, (byte) 11);
                    j5jVar.w = 1;
                    return f42Var.a(dsgVar2, j5jVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i6 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
