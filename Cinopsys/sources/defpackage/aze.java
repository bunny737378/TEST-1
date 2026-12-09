package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class aze extends ojg implements ut5 {
    public final /* synthetic */ double A;
    public byte w;
    public final /* synthetic */ bze x;
    public final /* synthetic */ int y;
    public final /* synthetic */ cte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aze(bze bzeVar, int i, cte cteVar, double d, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = bzeVar;
        this.y = i;
        this.z = cteVar;
        this.A = d;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((aze) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new aze(this.x, this.y, this.z, this.A, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x006b, code lost:
    
        if (r11.b(r18) == r13) goto L17;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r19) {
        /*
            r18 = this;
            r9 = r18
            bze r0 = r9.x
            fy6 r11 = r0.z
            byte r1 = r9.w
            r2 = 0
            r12 = 2
            r3 = 1
            jc3 r13 = defpackage.jc3.q
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r12) goto L17
            defpackage.d26.N(r19)
            goto L6e
        L17:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r2
        L1d:
            defpackage.d26.N(r19)
            goto L65
        L21:
            defpackage.d26.N(r19)
            lxc r1 = r0.k
            r4 = r1
            java.lang.String r1 = r0.F
            cte r5 = r9.z
            java.lang.String r0 = r0.w0(r5)
            r6 = r0
            r0 = r4
            java.lang.Integer r4 = r5.c
            r7 = r5
            java.lang.Integer r5 = defpackage.h7e.W(r7)
            r8 = r6
            java.lang.String r6 = defpackage.h7e.P(r7)
            java.lang.Integer r7 = defpackage.h7e.X(r7)
            java.lang.Double r10 = new java.lang.Double
            double r14 = r9.A
            r10.<init>(r14)
            double r14 = r10.doubleValue()
            r16 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r14 = r14 % r16
            r16 = 0
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 == 0) goto L57
            r2 = r10
        L57:
            r9.w = r3
            r3 = r8
            r8 = r2
            int r2 = r9.y
            r10 = 256(0x100, float:3.59E-43)
            java.lang.Object r0 = defpackage.lxc.h(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            if (r0 == r13) goto L6d
        L65:
            r9.w = r12
            java.lang.Object r0 = r11.b(r9)
            if (r0 != r13) goto L6e
        L6d:
            return r13
        L6e:
            ced r0 = defpackage.ced.u
            r11.a(r0)
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aze.x(java.lang.Object):java.lang.Object");
    }
}
