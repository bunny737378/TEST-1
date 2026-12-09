package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class n4f implements sg5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sg5 t;
    public final /* synthetic */ t4f u;

    public /* synthetic */ n4f(sg5 sg5Var, t4f t4fVar, byte b) {
        this.q = b;
        this.t = sg5Var;
        this.u = t4fVar;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:9:0x0024  */
    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        m4f m4fVar;
        q4f q4fVar;
        s4f s4fVar;
        String str;
        Long l;
        byte b = this.q;
        woi woiVar = woi.a;
        sg5 sg5Var = this.t;
        jc3 jc3Var = jc3.q;
        t4f t4fVar = this.u;
        Object abgVar = null;
        switch (b) {
            case 0:
                if (ja3Var instanceof m4f) {
                    m4fVar = (m4f) ja3Var;
                    int i = m4fVar.w;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        m4fVar.w = i - Integer.MIN_VALUE;
                    } else {
                        m4fVar = new m4f(this, ja3Var);
                    }
                } else {
                    m4fVar = new m4f(this, ja3Var);
                }
                Object obj2 = m4fVar.v;
                int i2 = m4fVar.w;
                if (i2 == 0) {
                    d26.N(obj2);
                    Object objC = ((t3a) obj).c(t4fVar.b);
                    m4fVar.w = 1;
                    return sg5Var.m(objC, m4fVar) == jc3Var ? jc3Var : woiVar;
                }
                if (i2 == 1) {
                    d26.N(obj2);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 1:
                if (ja3Var instanceof q4f) {
                    q4fVar = (q4f) ja3Var;
                    int i3 = q4fVar.w;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        q4fVar.w = i3 - Integer.MIN_VALUE;
                    } else {
                        q4fVar = new q4f(this, ja3Var);
                    }
                } else {
                    q4fVar = new q4f(this, ja3Var);
                }
                Object obj3 = q4fVar.v;
                int i4 = q4fVar.w;
                if (i4 != 0) {
                    if (i4 == 1) {
                        d26.N(obj3);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj3);
                String str2 = (String) ((t3a) obj).c(t4fVar.p);
                if (str2 != null && str2.length() != 0) {
                    abgVar = str2;
                }
                q4fVar.w = 1;
                return sg5Var.m(abgVar, q4fVar) == jc3Var ? jc3Var : woiVar;
            default:
                if (ja3Var instanceof s4f) {
                    s4fVar = (s4f) ja3Var;
                    int i5 = s4fVar.w;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        s4fVar.w = i5 - Integer.MIN_VALUE;
                    } else {
                        s4fVar = new s4f(this, ja3Var);
                    }
                } else {
                    s4fVar = new s4f(this, ja3Var);
                }
                Object obj4 = s4fVar.v;
                int i6 = s4fVar.w;
                if (i6 != 0) {
                    if (i6 == 1) {
                        d26.N(obj4);
                        return woiVar;
                    }
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                d26.N(obj4);
                t3a t3aVar = (t3a) obj;
                String str3 = (String) t3aVar.c(t4fVar.b);
                if (str3 != null && (str = (String) t3aVar.c(t4fVar.q)) != null && (l = (Long) t3aVar.c(t4fVar.r)) != null) {
                    abgVar = new abg(l.longValue(), str3, str);
                }
                s4fVar.w = 1;
                return sg5Var.m(abgVar, s4fVar) == jc3Var ? jc3Var : woiVar;
        }
    }
}
