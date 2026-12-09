package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xo3 extends ojg implements gt5 {
    public int w;
    public byte x;
    public final /* synthetic */ mp3 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo3(mp3 mp3Var, ja3 ja3Var) {
        super(1, ja3Var);
        this.y = mp3Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((xo3) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new xo3(this.y, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0044, code lost:
    
        if (r10 != r7) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0061, code lost:
    
        if (r10 != r7) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0073, code lost:
    
        if (r0.q(r9) == r7) goto L29;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            byte r0 = r9.x
            r1 = 4
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            mp3 r6 = r9.y
            jc3 r7 = defpackage.jc3.q
            if (r0 == 0) goto L2f
            if (r0 == r4) goto L2b
            if (r0 == r3) goto L27
            if (r0 == r2) goto L23
            if (r0 != r1) goto L1d
            int r9 = r9.w
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> L1b
            goto L76
        L1b:
            r10 = move-exception
            goto L7d
        L1d:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r5
        L23:
            defpackage.d26.N(r10)
            goto L63
        L27:
            defpackage.d26.N(r10)
            goto L50
        L2b:
            defpackage.d26.N(r10)
            goto L46
        L2f:
            defpackage.d26.N(r10)
            cvg r10 = r6.k
            boolean r10 = r10.a()
            if (r10 == 0) goto L4d
            r57 r10 = r6.d()
            r9.x = r4
            java.lang.Object r10 = r10.b(r9)
            if (r10 == r7) goto L75
        L46:
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            goto L69
        L4d:
            r9.x = r3
            r10 = r5
        L50:
            mfc r10 = (defpackage.mfc) r10
            da3 r0 = r6.c
            yb3 r0 = r0.q
            ho3 r3 = new ho3
            r3.<init>(r6, r10, r5)
            r9.x = r2
            java.lang.Object r10 = defpackage.i53.T(r0, r3, r9)
            if (r10 == r7) goto L75
        L63:
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
        L69:
            bm2 r0 = r6.i     // Catch: java.lang.Throwable -> L79
            r9.w = r10     // Catch: java.lang.Throwable -> L79
            r9.x = r1     // Catch: java.lang.Throwable -> L79
            java.lang.Object r9 = r0.q(r9)     // Catch: java.lang.Throwable -> L79
            if (r9 != r7) goto L76
        L75:
            return r7
        L76:
            woi r9 = defpackage.woi.a
            return r9
        L79:
            r9 = move-exception
            r8 = r10
            r10 = r9
            r9 = r8
        L7d:
            p26 r0 = r6.h
            jyc r1 = new jyc
            r1.<init>(r10, r9)
            r0.G(r1)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xo3.x(java.lang.Object):java.lang.Object");
    }
}
