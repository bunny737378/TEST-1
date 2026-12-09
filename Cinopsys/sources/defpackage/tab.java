package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class tab implements l1g {
    public final wp1 q;
    public final dp1 t;
    public q5e u;
    public int v;
    public boolean w;
    public long x;

    public tab(wp1 wp1Var) {
        this.q = wp1Var;
        dp1 dp1VarB = wp1Var.b();
        this.t = dp1VarB;
        q5e q5eVar = dp1VarB.q;
        this.u = q5eVar;
        this.v = q5eVar != null ? q5eVar.b : -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r3 != r5.b) goto L12;
     */
    @Override // defpackage.l1g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long F(defpackage.dp1 r9, long r10) {
        /*
            r8 = this;
            r9.getClass()
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L64
            boolean r3 = r8.w
            if (r3 != 0) goto L5e
            q5e r3 = r8.u
            dp1 r4 = r8.t
            if (r3 == 0) goto L26
            q5e r5 = r4.q
            if (r3 != r5) goto L20
            int r3 = r8.v
            r5.getClass()
            int r5 = r5.b
            if (r3 == r5) goto L26
        L20:
            java.lang.String r8 = "Peek source is invalid because upstream source was used"
            defpackage.ds.r(r8)
            return r0
        L26:
            if (r2 != 0) goto L29
            return r0
        L29:
            long r0 = r8.x
            r2 = 1
            long r0 = r0 + r2
            wp1 r2 = r8.q
            boolean r0 = r2.request(r0)
            if (r0 != 0) goto L39
            r8 = -1
            return r8
        L39:
            q5e r0 = r8.u
            if (r0 != 0) goto L47
            q5e r0 = r4.q
            if (r0 == 0) goto L47
            r8.u = r0
            int r0 = r0.b
            r8.v = r0
        L47:
            long r0 = r4.t
            long r2 = r8.x
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            dp1 r2 = r8.t
            long r4 = r8.x
            r3 = r9
            r2.l(r3, r4, r6)
            long r9 = r8.x
            long r9 = r9 + r6
            r8.x = r9
            return r6
        L5e:
            java.lang.String r8 = "closed"
            defpackage.ds.r(r8)
            return r0
        L64:
            java.lang.String r8 = "byteCount < 0: "
            java.lang.String r8 = defpackage.tb2.m(r8, r10)
            defpackage.ds.g(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tab.F(dp1, long):long");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.w = true;
    }

    @Override // defpackage.l1g
    public final kbh d() {
        return this.q.d();
    }
}
