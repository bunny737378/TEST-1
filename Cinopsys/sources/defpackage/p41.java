package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class p41 {
    public final n5g a;
    public final n5g b;
    public final rg5 c;
    public final v4a d;

    public p41() {
        n5g n5gVarA = o5g.a(0);
        this.a = n5gVarA;
        this.b = o5g.a(0);
        this.c = leg.a0(new ba0(n5gVarA, (byte) 1));
        this.d = new v4a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        if (r11 == r6) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.gt5 r10, defpackage.la3 r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.j41
            if (r0 == 0) goto L13
            r0 = r11
            j41 r0 = (defpackage.j41) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            j41 r0 = new j41
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 2
            n5g r4 = r9.a
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L3c
            if (r1 == r5) goto L33
            if (r1 != r3) goto L2d
            defpackage.d26.N(r11)     // Catch: java.lang.Throwable -> L8f
            goto L77
        L2d:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r2
        L33:
            ojg r9 = r0.v
            r10 = r9
            gt5 r10 = (defpackage.gt5) r10
            defpackage.d26.N(r11)     // Catch: java.lang.Throwable -> L8f
            goto L6c
        L3c:
            defpackage.d26.N(r11)
        L3f:
            java.lang.Object r11 = r4.getValue()
            r1 = r11
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r1 = r1 + r5
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r1)
            boolean r11 = r4.i(r11, r7)
            if (r11 == 0) goto L3f
            k6 r11 = new k6     // Catch: java.lang.Throwable -> L8f
            r1 = 10
            r11.<init>(r9, r2, r1)     // Catch: java.lang.Throwable -> L8f
            r9 = r10
            ojg r9 = (defpackage.ojg) r9     // Catch: java.lang.Throwable -> L8f
            r0.v = r9     // Catch: java.lang.Throwable -> L8f
            r0.y = r5     // Catch: java.lang.Throwable -> L8f
            r7 = 15000(0x3a98, double:7.411E-320)
            java.lang.Object r9 = defpackage.bv3.W(r7, r11, r0)     // Catch: java.lang.Throwable -> L8f
            if (r9 == r6) goto L76
        L6c:
            r0.v = r2     // Catch: java.lang.Throwable -> L8f
            r0.y = r3     // Catch: java.lang.Throwable -> L8f
            java.lang.Object r11 = r10.j(r0)     // Catch: java.lang.Throwable -> L8f
            if (r11 != r6) goto L77
        L76:
            return r6
        L77:
            java.lang.Object r9 = r4.getValue()
            r10 = r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            int r10 = r10 - r5
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r10)
            boolean r9 = r4.i(r9, r0)
            if (r9 == 0) goto L77
            return r11
        L8f:
            r9 = move-exception
        L90:
            java.lang.Object r10 = r4.getValue()
            r11 = r10
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            int r11 = r11 - r5
            java.lang.Integer r0 = new java.lang.Integer
            r0.<init>(r11)
            boolean r10 = r4.i(r10, r0)
            if (r10 != 0) goto La8
            goto L90
        La8:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p41.a(gt5, la3):java.lang.Object");
    }

    public final boolean b() {
        return ((Number) this.a.getValue()).intValue() > 0;
    }
}
