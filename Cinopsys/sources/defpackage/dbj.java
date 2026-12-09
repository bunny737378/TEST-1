package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dbj implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ mbj u;

    public /* synthetic */ dbj(sg5 sg5Var, mbj mbjVar, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = mbjVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        cbj cbjVar;
        jbj jbjVar;
        lbj lbjVar;
        String str;
        Long l;
        byte b = this.q;
        woi woiVar = woi.a;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        mbj mbjVar = this.u;
        Object vnjVar = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof cbj) {
                    cbjVar = (cbj) ja3Var;
                    int i = cbjVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        cbjVar.w = i - Integer.MIN_VALUE;
                    } else {
                        cbjVar = new cbj(this, ja3Var);
                    }
                } else {
                    cbjVar = new cbj(this, ja3Var);
                }
                Object obj2 = cbjVar.v;
                int i2 = cbjVar.w;
                if (i2 != 0) {
                    if (i2 == 1) {
                        d26.N(obj2);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj2);
                t3a t3aVar = (t3a) obj;
                Integer num = (Integer) t3aVar.c(mbjVar.t);
                Integer num2 = (Integer) t3aVar.c(mbjVar.u);
                Integer num3 = (Integer) t3aVar.c(mbjVar.v);
                vnjVar = (num == null && num2 == null && num3 == null) ? null : new vnj(num, num2, num3);
                cbjVar.w = 1;
                return sg5Var.m(vnjVar, cbjVar) == jc3Var ? jc3Var : woiVar;
            case 1:
                if (ja3Var instanceof jbj) {
                    jbjVar = (jbj) ja3Var;
                    int i3 = jbjVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        jbjVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        jbjVar = new jbj(this, ja3Var);
                    }
                } else {
                    jbjVar = new jbj(this, ja3Var);
                }
                Object obj3 = jbjVar.v;
                int i4 = jbjVar.w;
                if (i4 == 0) {
                    d26.N(obj3);
                    Object objC = ((t3a) obj).c(mbjVar.b);
                    jbjVar.w = 1;
                    return sg5Var.m(objC, jbjVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i4 == 1) {
                    d26.N(obj3);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                if (ja3Var instanceof lbj) {
                    lbjVar = (lbj) ja3Var;
                    int i5 = lbjVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        lbjVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        lbjVar = new lbj(this, ja3Var);
                    }
                } else {
                    lbjVar = new lbj(this, ja3Var);
                }
                Object obj4 = lbjVar.v;
                int i6 = lbjVar.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                t3a t3aVar2 = (t3a) obj;
                String str2 = (String) t3aVar2.c(mbjVar.b);
                if (str2 != null && (str = (String) t3aVar2.c(mbjVar.p)) != null && (l = (Long) t3aVar2.c(mbjVar.q)) != null) {
                    vnjVar = new abg(l.longValue(), str2, str);
                }
                lbjVar.w = 1;
                return sg5Var.m(vnjVar, lbjVar) == jc3Var ? jc3Var : woiVar;
        }
    }
}
