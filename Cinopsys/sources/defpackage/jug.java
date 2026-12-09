package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jug extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ y01 B;
    public final /* synthetic */ pug C;
    public final /* synthetic */ cug D;
    public final /* synthetic */ int E;
    public final /* synthetic */ long F;
    public byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ lp6 y;
    public final /* synthetic */ wv0 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jug(lp6 lp6Var, wv0 wv0Var, boolean z, y01 y01Var, pug pugVar, cug cugVar, int i, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = lp6Var;
        this.z = wv0Var;
        this.A = z;
        this.B = y01Var;
        this.C = pugVar;
        this.D = cugVar;
        this.E = i;
        this.F = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((jug) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        jug jugVar = new jug(this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, ja3Var);
        jugVar.x = obj;
        return jugVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0059, code lost:
    
        if (r15 == r4) goto L15;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            r14 = this;
            java.lang.Object r0 = r14.x
            r1 = r0
            hc3 r1 = (defpackage.hc3) r1
            byte r0 = r14.w
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r0 == 0) goto L20
            if (r0 == r3) goto L1c
            if (r0 != r2) goto L15
            defpackage.d26.N(r15)     // Catch: java.lang.Throwable -> L66
            goto L5c
        L15:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r14)
            r14 = 0
            return r14
        L1c:
            defpackage.d26.N(r15)
            goto L3e
        L20:
            defpackage.d26.N(r15)
            wkg r15 = new wkg
            y01 r0 = r14.B
            rg5 r0 = r0.c()
            wv0 r5 = r14.z
            boolean r6 = r14.A
            r15.<init>(r5, r6, r0)
            r14.x = r1
            r14.w = r3
            lp6 r0 = r14.y
            java.lang.Object r15 = r0.g(r1, r15, r14)
            if (r15 == r4) goto L5b
        L3e:
            pug r5 = r14.C     // Catch: java.lang.Throwable -> L66
            wv0 r6 = r14.z     // Catch: java.lang.Throwable -> L66
            y01 r7 = r14.B     // Catch: java.lang.Throwable -> L66
            boolean r8 = r14.A     // Catch: java.lang.Throwable -> L66
            cug r15 = r14.D     // Catch: java.lang.Throwable -> L66
            boolean r9 = r15.c     // Catch: java.lang.Throwable -> L66
            int r10 = r14.E     // Catch: java.lang.Throwable -> L66
            long r11 = r14.F     // Catch: java.lang.Throwable -> L66
            r14.x = r1     // Catch: java.lang.Throwable -> L66
            r14.w = r2     // Catch: java.lang.Throwable -> L66
            ef8 r15 = defpackage.pug.n     // Catch: java.lang.Throwable -> L66
            r13 = r14
            java.lang.Enum r15 = r5.d(r6, r7, r8, r9, r10, r11, r13)     // Catch: java.lang.Throwable -> L66
            if (r15 != r4) goto L5c
        L5b:
            return r4
        L5c:
            wmg r15 = (defpackage.wmg) r15     // Catch: java.lang.Throwable -> L66
            yb3 r14 = r1.i()
            defpackage.ick.z(r14)
            return r15
        L66:
            r0 = move-exception
            r14 = r0
            yb3 r15 = r1.i()
            defpackage.ick.z(r15)
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jug.x(java.lang.Object):java.lang.Object");
    }
}
