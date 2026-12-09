package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class off extends ojg implements gt5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ String B;
    public final /* synthetic */ String C;
    public final /* synthetic */ long D;
    public byte w;
    public final /* synthetic */ kgf x;
    public final /* synthetic */ n0a y;
    public final /* synthetic */ Double z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public off(kgf kgfVar, n0a n0aVar, Double d, Integer num, String str, String str2, long j, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = kgfVar;
        this.y = n0aVar;
        this.z = d;
        this.A = num;
        this.B = str;
        this.C = str2;
        this.D = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((off) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new off(this.x, this.y, this.z, this.A, this.B, this.C, this.D, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        if (r0 == r6) goto L18;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            byte r1 = r0.w
            n0a r2 = r0.y
            kgf r3 = r0.x
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L23
            if (r1 == r5) goto L1f
            if (r1 != r4) goto L18
            defpackage.d26.N(r17)
            r0 = r17
            goto L64
        L18:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            r0 = 0
            return r0
        L1f:
            defpackage.d26.N(r17)
            goto L49
        L23:
            defpackage.d26.N(r17)
            mv9 r1 = r3.e
            java.lang.String r14 = r2.b
            r0.w = r5
            tgd r1 = r1.a
            jv9 r7 = new jv9
            r15 = 0
            java.lang.Double r8 = r0.z
            java.lang.Integer r9 = r0.A
            java.lang.String r10 = r0.B
            java.lang.String r11 = r0.C
            long r12 = r0.D
            r7.<init>(r8, r9, r10, r11, r12, r14, r15)
            r8 = 0
            java.lang.Object r1 = defpackage.leg.M0(r0, r7, r1, r8, r5)
            if (r1 == r6) goto L47
            woi r1 = defpackage.woi.a
        L47:
            if (r1 == r6) goto L63
        L49:
            z1d r1 = defpackage.fmf.a
            java.lang.Integer r1 = r0.A
            java.lang.Integer r1 = defpackage.fmf.b(r1)
            if (r1 == 0) goto L6d
            int r1 = r1.intValue()
            w1j r3 = r3.i
            java.lang.String r2 = r2.b
            r0.w = r4
            java.lang.Object r0 = r3.D(r1, r0, r2)
            if (r0 != r6) goto L64
        L63:
            return r6
        L64:
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            defpackage.s06.k(r0)
        L6d:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.off.x(java.lang.Object):java.lang.Object");
    }
}
