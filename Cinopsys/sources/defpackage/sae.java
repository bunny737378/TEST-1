package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class sae {
    public static final double f = Math.random();
    public static final /* synthetic */ int g = 0;
    public final nd5 a;
    public final wd5 b;
    public final xbe c;
    public final zy4 d;
    public final yb3 e;

    public sae(nd5 nd5Var, wd5 wd5Var, xbe xbeVar, zy4 zy4Var, yb3 yb3Var) {
        nd5Var.getClass();
        wd5Var.getClass();
        xbeVar.getClass();
        zy4Var.getClass();
        yb3Var.getClass();
        this.a = nd5Var;
        this.b = wd5Var;
        this.c = xbeVar;
        this.d = zy4Var;
        this.e = yb3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0079, code lost:
    
        if (r6.b(r0) == r5) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.la3 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.rae
            if (r0 == 0) goto L13
            r0 = r7
            rae r0 = (defpackage.rae) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            rae r0 = new rae
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            java.lang.String r4 = "FirebaseSessions"
            xbe r6 = r6.c
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L39
            if (r1 == r3) goto L35
            if (r1 != r2) goto L2e
            defpackage.d26.N(r7)
            goto L7c
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            r6 = 0
            return r6
        L35:
            defpackage.d26.N(r7)
            goto L46
        L39:
            defpackage.d26.N(r7)
            bf5 r7 = defpackage.bf5.a
            r0.x = r3
            java.lang.Object r7 = r7.b(r0)
            if (r7 == r5) goto L7b
        L46:
            java.util.Map r7 = (java.util.Map) r7
            java.util.Collection r7 = r7.values()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            boolean r1 = r7 instanceof java.util.Collection
            if (r1 == 0) goto L5b
            r1 = r7
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto Laf
        L5b:
            java.util.Iterator r7 = r7.iterator()
        L5f:
            boolean r1 = r7.hasNext()
            if (r1 == 0) goto Laf
            java.lang.Object r1 = r7.next()
            ge3 r1 = (defpackage.ge3) r1
            pn3 r1 = r1.a
            boolean r1 = r1.k()
            if (r1 == 0) goto L5f
            r0.x = r2
            java.lang.Object r7 = r6.b(r0)
            if (r7 != r5) goto L7c
        L7b:
            return r5
        L7c:
            rge r7 = r6.a
            java.lang.Boolean r7 = r7.a()
            if (r7 != 0) goto L8c
            rge r7 = r6.b
            java.lang.Boolean r7 = r7.a()
            if (r7 == 0) goto L90
        L8c:
            boolean r3 = r7.booleanValue()
        L90:
            if (r3 != 0) goto L9a
            java.lang.String r6 = "Sessions SDK disabled through settings API. Events will not be sent."
            android.util.Log.d(r4, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L9a:
            double r0 = defpackage.sae.f
            double r6 = r6.a()
            int r6 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r6 > 0) goto La7
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        La7:
            java.lang.String r6 = "Sessions SDK has dropped this session due to sampling."
            android.util.Log.d(r4, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        Laf:
            java.lang.String r6 = "Sessions SDK disabled through data collection. Events will not be sent."
            android.util.Log.d(r4, r6)
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sae.a(la3):java.lang.Object");
    }
}
