package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fm8 implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ jm8 u;

    public /* synthetic */ fm8(sg5 sg5Var, jm8 jm8Var, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = jm8Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        em8 em8Var;
        im8 im8Var;
        String str;
        Long l;
        byte b = this.q;
        woi woiVar = woi.a;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        jm8 jm8Var = this.u;
        abg abgVar = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof em8) {
                    em8Var = (em8) ja3Var;
                    int i = em8Var.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        em8Var.w = i - Integer.MIN_VALUE;
                    } else {
                        em8Var = new em8(this, ja3Var);
                    }
                } else {
                    em8Var = new em8(this, ja3Var);
                }
                Object obj2 = em8Var.v;
                int i2 = em8Var.w;
                if (i2 == 0) {
                    d26.N(obj2);
                    Object objC = ((t3a) obj).c(jm8Var.b);
                    em8Var.w = 1;
                    return sg5Var.m(objC, em8Var) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof im8) {
                    im8Var = (im8) ja3Var;
                    int i3 = im8Var.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        im8Var.w = i3 - Integer.MIN_VALUE;
                    } else {
                        im8Var = new im8(this, ja3Var);
                    }
                } else {
                    im8Var = new im8(this, ja3Var);
                }
                Object obj3 = im8Var.v;
                int i4 = im8Var.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                t3a t3aVar = (t3a) obj;
                String str2 = (String) t3aVar.c(jm8Var.b);
                if (str2 != null && (str = (String) t3aVar.c(jm8Var.p)) != null && (l = (Long) t3aVar.c(jm8Var.q)) != null) {
                    abgVar = new abg(l.longValue(), str2, str);
                }
                im8Var.w = 1;
                return sg5Var.m(abgVar, im8Var) == jc3Var ? jc3Var : woiVar;
        }
    }
}
