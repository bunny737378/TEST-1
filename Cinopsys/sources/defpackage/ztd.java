package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ztd extends p4 {
    public static final ztd c = new ztd((byte) 3);

    @Override // defpackage.p4
    public final /* bridge */ /* synthetic */ void c(Object obj, uu5 uu5Var) {
        v((lsd) obj, uu5Var, 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0091, code lost:
    
        if (r6 == r4) goto L21;
     */
    @Override // defpackage.p4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object o(android.content.Context r7, int r8, defpackage.la3 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof defpackage.ytd
            if (r0 == 0) goto L13
            r0 = r9
            ytd r0 = (defpackage.ytd) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.B = r1
            goto L18
        L13:
            ytd r0 = new ytd
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r6 = r0.z
            int r9 = r0.B
            r1 = 0
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r9 == 0) goto L43
            if (r9 == r3) goto L35
            if (r9 != r2) goto L2f
            java.lang.Object r7 = r0.x
            k8k r7 = (defpackage.k8k) r7
            defpackage.d26.N(r6)
            goto L94
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r1
        L35:
            int r8 = r0.y
            java.lang.Object r7 = r0.x
            j8k r7 = (defpackage.j8k) r7
            ea0 r9 = r0.w
            android.content.Context r3 = r0.v
            defpackage.d26.N(r6)
            goto L78
        L43:
            defpackage.d26.N(r6)
            r7.getClass()
            android.content.Context r6 = r7.getApplicationContext()
            r6.getClass()
            ga0 r6 = (defpackage.ga0) r6
            com.cinopsys.movieshows.CinopsysApp r6 = (com.cinopsys.movieshows.CinopsysApp) r6
            ea0 r9 = r6.d()
            fa0 r6 = r9.a
            ne4 r6 = r6.Z
            java.lang.Object r6 = r6.getValue()
            l7h r6 = (defpackage.l7h) r6
            oyc r6 = r6.c
            r0.v = r7
            r0.w = r9
            j8k r5 = defpackage.k8k.q
            r0.x = r5
            r0.y = r8
            r0.B = r3
            java.lang.Object r6 = defpackage.bf3.v(r6, r0)
            if (r6 == r4) goto L93
            r3 = r7
            r7 = r5
        L78:
            q6h r6 = (defpackage.q6h) r6
            r7.getClass()
            k8k r7 = defpackage.j8k.a(r6)
            r0.v = r1
            r0.w = r1
            r0.x = r7
            r0.y = r8
            r0.B = r2
            j7k r6 = defpackage.l7k.k
            java.lang.Object r6 = r6.d(r3, r9, r0)
            if (r6 != r4) goto L94
        L93:
            return r4
        L94:
            android.content.Context r6 = (android.content.Context) r6
            r8 = 2131823204(0x7f110a64, float:1.9279201E38)
            java.lang.String r6 = r6.getString(r8)
            r6.getClass()
            lsd r8 = new lsd
            r8.<init>(r7, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ztd.o(android.content.Context, int, la3):java.lang.Object");
    }

    public final void v(lsd lsdVar, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        lsdVar.getClass();
        uu5Var.k0(-1604073070);
        int i2 = (uu5Var.g(lsdVar) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            uu5Var2 = uu5Var;
            k2g.k(a7e.K0(tx5.a), tm.e, ul8.N(-1790540044, new om5(lsdVar, (byte) 27), uu5Var), uu5Var2, 384, 0);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jja(this, lsdVar, i, (byte) 28);
        }
    }
}
