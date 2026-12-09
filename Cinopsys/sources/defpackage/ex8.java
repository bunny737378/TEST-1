package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ex8 extends ojg implements gt5 {
    public Integer A;
    public byte B;
    public final /* synthetic */ xx8 C;
    public final /* synthetic */ cte D;
    public final /* synthetic */ int E;
    public final /* synthetic */ String F;
    public final /* synthetic */ long G;
    public ate w;
    public String x;
    public Integer y;
    public String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex8(xx8 xx8Var, cte cteVar, int i, String str, long j, ja3 ja3Var) {
        super(1, ja3Var);
        this.C = xx8Var;
        this.D = cteVar;
        this.E = i;
        this.F = str;
        this.G = j;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((ex8) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new ex8(this.C, this.D, this.E, this.F, this.G, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0093, code lost:
    
        if (defpackage.ate.V(r7, r1, r6, r9, r4, r2, r8, r0, null, r14.G, r14) == r12) goto L24;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            r14 = this;
            cte r0 = r14.D
            java.lang.String r1 = r0.a
            byte r2 = r14.B
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r12 = defpackage.jc3.q
            if (r2 == 0) goto L30
            if (r2 == r4) goto L1c
            if (r2 != r3) goto L16
            defpackage.d26.N(r15)
            goto L96
        L16:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r5
        L1c:
            java.lang.Integer r1 = r14.A
            java.lang.String r2 = r14.z
            java.lang.Integer r4 = r14.y
            java.lang.String r6 = r14.x
            ate r7 = r14.w
            defpackage.d26.N(r15)
            r9 = r4
            r4 = r1
            r1 = r6
            r6 = r9
            r9 = r2
            r2 = r15
            goto L61
        L30:
            defpackage.d26.N(r15)
            xx8 r2 = r14.C
            ate r7 = r2.h
            java.lang.Integer r6 = new java.lang.Integer
            int r8 = r14.E
            r6.<init>(r8)
            java.lang.Integer r8 = r0.c
            wu4 r2 = r2.k
            r14.w = r7
            r14.x = r1
            r14.y = r6
            java.lang.String r9 = r14.F
            r14.z = r9
            r14.A = r8
            r14.B = r4
            tgd r2 = r2.a
            n90 r10 = new n90
            r13 = 18
            r10.<init>(r1, r5, r13)
            r13 = 0
            java.lang.Object r2 = defpackage.leg.M0(r14, r10, r2, r4, r13)
            if (r2 == r12) goto L95
            r4 = r8
        L61:
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.String r8 = r0.l
            if (r8 == 0) goto L6d
            boolean r10 = defpackage.xcg.X0(r8)
            if (r10 == 0) goto L6e
        L6d:
            r8 = r5
        L6e:
            ea8 r0 = r0.k
            if (r0 == 0) goto L77
            java.lang.String r0 = r0.toString()
            goto L78
        L77:
            r0 = r5
        L78:
            r14.w = r5
            r14.x = r5
            r14.y = r5
            r14.z = r5
            r14.A = r5
            r14.B = r3
            r5 = r2
            r2 = r6
            r6 = r8
            r8 = 0
            r3 = r9
            long r9 = r14.G
            r11 = r7
            r7 = r0
            r0 = r11
            r11 = r14
            java.lang.Object r0 = defpackage.ate.V(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r11)
            if (r0 != r12) goto L96
        L95:
            return r12
        L96:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ex8.x(java.lang.Object):java.lang.Object");
    }
}
