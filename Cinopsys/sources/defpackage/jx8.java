package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jx8 extends ojg implements gt5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ long B;
    public byte w;
    public final /* synthetic */ xx8 x;
    public final /* synthetic */ n0a y;
    public final /* synthetic */ vjh z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx8(xx8 xx8Var, n0a n0aVar, vjh vjhVar, Integer num, long j, ja3 ja3Var) {
        super(1, ja3Var);
        this.x = xx8Var;
        this.y = n0aVar;
        this.z = vjhVar;
        this.A = num;
        this.B = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((jx8) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new jx8(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007f, code lost:
    
        if (r0 == r14) goto L32;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            r16 = this;
            r10 = r16
            byte r0 = r10.w
            n0a r11 = r10.y
            xx8 r12 = r10.x
            r13 = 2
            r1 = 1
            r2 = 0
            jc3 r14 = defpackage.jc3.q
            if (r0 == 0) goto L24
            if (r0 == r1) goto L20
            if (r0 != r13) goto L1a
            defpackage.d26.N(r17)
            r0 = r17
            goto L82
        L1a:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r2
        L20:
            defpackage.d26.N(r17)
            goto L6d
        L24:
            defpackage.d26.N(r17)
            mv9 r0 = r12.i
            java.lang.String r3 = r11.b
            vjh r4 = r10.z
            int r5 = r4.a
            java.lang.Integer r6 = new java.lang.Integer
            r6.<init>(r5)
            int r5 = r6.intValue()
            if (r5 > 0) goto L3b
            r6 = r2
        L3b:
            java.lang.String r5 = r4.b
            if (r5 == 0) goto L45
            boolean r7 = defpackage.xcg.X0(r5)
            if (r7 == 0) goto L46
        L45:
            r5 = r2
        L46:
            java.lang.String r7 = r4.g
            if (r7 == 0) goto L50
            boolean r8 = defpackage.xcg.X0(r7)
            if (r8 == 0) goto L51
        L50:
            r7 = r2
        L51:
            java.lang.String r4 = r4.c
            boolean r8 = defpackage.xcg.X0(r4)
            if (r8 != 0) goto L5a
            r2 = r4
        L5a:
            r10.w = r1
            java.lang.Integer r4 = r10.A
            r1 = r3
            r3 = r5
            r5 = 0
            long r8 = r10.B
            r15 = r7
            r7 = r2
            r2 = r6
            r6 = r15
            java.lang.Object r0 = r0.E(r1, r2, r3, r4, r5, r6, r7, r8, r10)
            if (r0 == r14) goto L81
        L6d:
            java.lang.Integer r0 = r10.A
            if (r0 == 0) goto L8b
            int r0 = r0.intValue()
            w1j r1 = r12.l
            java.lang.String r2 = r11.b
            r10.w = r13
            java.lang.Object r0 = r1.D(r0, r10, r2)
            if (r0 != r14) goto L82
        L81:
            return r14
        L82:
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            defpackage.s06.k(r0)
        L8b:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jx8.x(java.lang.Object):java.lang.Object");
    }
}
