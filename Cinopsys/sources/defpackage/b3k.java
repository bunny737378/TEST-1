package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b3k extends a25 {
    public final mbj k;
    public final ne4 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3k(mbj mbjVar, ne4 ne4Var, ne4 ne4Var2, hc3 hc3Var) {
        super(wv0.x, 86400000L, ne4Var2, hc3Var, new ef8("WetrakrTokenManager"));
        mbjVar.getClass();
        ne4Var.getClass();
        ne4Var2.getClass();
        hc3Var.getClass();
        this.k = mbjVar;
        this.l = ne4Var;
    }

    @Override // defpackage.a25
    public final Object b(abg abgVar, w15 w15Var) {
        vbj vbjVar = (vbj) this.l.getValue();
        String str = abgVar.b;
        bm2 bm2Var = vbjVar.a;
        return bm2Var.e(qo6.c, "oauth/token/refresh", new i9i(str, (byte) 24), new xdi(bm2Var, (byte) 12), w15Var);
    }

    @Override // defpackage.a25
    public final Object g(ja3 ja3Var) {
        return bf3.v(this.k.A, ja3Var);
    }

    @Override // defpackage.a25
    public final Object h(la3 la3Var) {
        return bf3.v(this.k.B, la3Var);
    }

    @Override // defpackage.a25
    public final Object p(z15 z15Var) {
        Object objA = this.k.a(z15Var);
        return objA == jc3.q ? objA : woi.a;
    }

    @Override // defpackage.a25
    public final Object q(String str, String str2, long j, y15 y15Var) {
        Object objJ = this.k.j(str, str2, j, y15Var);
        return objJ == jc3.q ? objJ : woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006a, code lost:
    
        if (r7.i(r8, r0) == r6) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object r(java.lang.String r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, defpackage.la3 r13) {
        /*
            r7 = this;
            boolean r0 = r13 instanceof defpackage.a3k
            if (r0 == 0) goto L13
            r0 = r13
            a3k r0 = (defpackage.a3k) r0
            int r1 = r0.z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.z = r1
            goto L18
        L13:
            a3k r0 = new a3k
            r0.<init>(r7, r13)
        L18:
            java.lang.Object r13 = r0.x
            int r1 = r0.z
            r2 = 3
            r3 = 2
            r4 = 1
            mbj r7 = r7.k
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L44
            if (r1 == r4) goto L3c
            if (r1 == r3) goto L36
            if (r1 != r2) goto L30
            defpackage.d26.N(r13)
            goto L6d
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            return r5
        L36:
            java.lang.String r8 = r0.v
            defpackage.d26.N(r13)
            goto L60
        L3c:
            java.lang.String r12 = r0.w
            java.lang.String r11 = r0.v
            defpackage.d26.N(r13)
            goto L53
        L44:
            defpackage.d26.N(r13)
            r0.v = r11
            r0.w = r12
            r0.z = r4
            java.lang.Object r8 = r7.g(r8, r9, r10, r0)
            if (r8 == r6) goto L6c
        L53:
            r0.v = r11
            r0.w = r5
            r0.z = r3
            java.lang.Object r8 = r7.k(r12, r0)
            if (r8 == r6) goto L6c
            r8 = r11
        L60:
            r0.v = r5
            r0.w = r5
            r0.z = r2
            java.lang.Object r7 = r7.i(r8, r0)
            if (r7 != r6) goto L6d
        L6c:
            return r6
        L6d:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.b3k.r(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, la3):java.lang.Object");
    }
}
