package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public abstract class mn4 {
    public static final tji a;
    public static final tji b;
    public static final tji c;

    static {
        sh3 sh3Var = new sh3(0.4f, 0.0f, 0.6f, 1.0f);
        a = new tji(120, 0, ol4.a);
        b = new tji(150, 0, sh3Var);
        c = new tji(120, 0, sh3Var);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0062 A[PHI: r13
      0x0062: PHI (r13v3 tji) = (r13v2 tji), (r13v2 tji), (r13v2 tji), (r13v4 tji), (r13v4 tji), (r13v4 tji), (r13v4 tji) binds: [B:30:0x0051, B:32:0x0055, B:37:0x0060, B:20:0x003c, B:22:0x0040, B:24:0x0044, B:26:0x0048] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:46:0x0088 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:47:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object a(yz yzVar, float f, s57 s57Var, s57 s57Var2, la3 la3Var) {
        ln4 ln4Var;
        tji tjiVar;
        if (la3Var instanceof ln4) {
            ln4Var = (ln4) la3Var;
            int i = ln4Var.w;
            if ((i & Integer.MIN_VALUE) != 0) {
                ln4Var.w = i - Integer.MIN_VALUE;
            } else {
                ln4Var = new ln4(la3Var);
            }
        } else {
            ln4Var = new ln4(la3Var);
        }
        ln4 ln4Var2 = ln4Var;
        Object obj = ln4Var2.v;
        int i2 = ln4Var2.w;
        woi woiVar = woi.a;
        tji tjiVar2 = null;
        if (i2 != 0) {
            if (i2 == 1 || i2 == 2) {
                d26.N(obj);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(obj);
        if (s57Var2 != null) {
            boolean z = s57Var2 instanceof oqb;
            tjiVar = a;
            if (z || (s57Var2 instanceof sg4) || (s57Var2 instanceof jl6) || (s57Var2 instanceof mj5)) {
                tjiVar2 = tjiVar;
            }
        } else if (s57Var != null) {
            boolean z2 = s57Var instanceof oqb;
            tjiVar = b;
            if (z2 || (s57Var instanceof sg4)) {
                tjiVar2 = tjiVar;
            } else if (s57Var instanceof jl6) {
                tjiVar2 = c;
            } else if (s57Var instanceof mj5) {
                tjiVar2 = tjiVar;
            }
        }
        Object obj2 = jc3.q;
        if (tjiVar2 != null) {
            cf4 cf4Var = new cf4(f);
            ln4Var2.w = 1;
            if (yz.a(yzVar, cf4Var, tjiVar2, null, null, ln4Var2, 12) == obj2) {
                return obj2;
            }
            return woiVar;
        }
        Object cf4Var2 = new cf4(f);
        ln4Var2.w = 2;
        if (yzVar.f(ln4Var2, cf4Var2) == obj2) {
            return obj2;
        }
        return woiVar;
    }
}
