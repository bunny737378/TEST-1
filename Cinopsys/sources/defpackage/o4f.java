package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class o4f implements rg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ rg5 t;
    public final /* synthetic */ t4f u;

    public /* synthetic */ o4f(rg5 rg5Var, t4f t4fVar, byte b) {
        this.q = b;
        this.t = rg5Var;
        this.u = t4fVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0097  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.rg5
    public final Object a(sg5 sg5Var, ja3 ja3Var) {
        l4f l4fVar;
        p4f p4fVar;
        r4f r4fVar;
        byte b = this.q;
        woi woiVar = woi.a;
        t4f t4fVar = this.u;
        rg5 rg5Var = this.t;
        jc3 jc3Var = jc3.q;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (ja3Var instanceof l4f) {
                    l4fVar = (l4f) ja3Var;
                    int i = l4fVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        l4fVar.w = i - Integer.MIN_VALUE;
                    } else {
                        l4fVar = new l4f(this, ja3Var);
                    }
                } else {
                    l4fVar = new l4f(this, ja3Var);
                }
                Object obj = l4fVar.v;
                int i2 = l4fVar.w;
                if (i2 == 0) {
                    d26.N(obj);
                    n4f n4fVar = new n4f(sg5Var, t4fVar, (byte) 0);
                    l4fVar.w = 1;
                    return rg5Var.a(n4fVar, l4fVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof p4f) {
                    p4fVar = (p4f) ja3Var;
                    int i3 = p4fVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        p4fVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        p4fVar = new p4f(this, ja3Var);
                    }
                } else {
                    p4fVar = new p4f(this, ja3Var);
                }
                Object obj2 = p4fVar.v;
                int i4 = p4fVar.w;
                if (i4 == 0) {
                    d26.N(obj2);
                    n4f n4fVar2 = new n4f(sg5Var, t4fVar, b2);
                    p4fVar.w = 1;
                    return rg5Var.a(n4fVar2, p4fVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof r4f) {
                    r4fVar = (r4f) ja3Var;
                    int i5 = r4fVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        r4fVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        r4fVar = new r4f(this, ja3Var);
                    }
                } else {
                    r4fVar = new r4f(this, ja3Var);
                }
                Object obj3 = r4fVar.v;
                int i6 = r4fVar.w;
                if (i6 == 0) {
                    d26.N(obj3);
                    n4f n4fVar3 = new n4f(sg5Var, t4fVar, (byte) 2);
                    r4fVar.w = 1;
                    return rg5Var.a(n4fVar3, r4fVar) == jc3Var ? jc3Var : woiVar;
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
