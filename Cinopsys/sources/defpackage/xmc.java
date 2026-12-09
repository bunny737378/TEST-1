package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class xmc extends ojg implements ut5 {
    public final /* synthetic */ double A;
    public final /* synthetic */ snc B;
    public byte w;
    public final /* synthetic */ qnc x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xmc(qnc qncVar, String str, int i, double d, snc sncVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = qncVar;
        this.y = str;
        this.z = i;
        this.A = d;
        this.B = sncVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((xmc) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new xmc(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0060, code lost:
    
        if (r0.b(r16) == r13) goto L20;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            r16 = this;
            r9 = r16
            double r0 = r9.A
            byte r2 = r9.w
            r3 = 0
            r11 = 2
            r4 = 1
            qnc r12 = r9.x
            jc3 r13 = defpackage.jc3.q
            if (r2 == 0) goto L21
            if (r2 == r4) goto L1d
            if (r2 != r11) goto L17
            defpackage.d26.N(r17)     // Catch: java.lang.Exception -> L6b
            goto L63
        L17:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r3
        L1d:
            defpackage.d26.N(r17)     // Catch: java.lang.Exception -> L6b
            goto L58
        L21:
            defpackage.d26.N(r17)
            lxc r2 = r12.f     // Catch: java.lang.Exception -> L6b
            java.lang.String r5 = r9.y     // Catch: java.lang.Exception -> L6b
            r6 = r2
            int r2 = r9.z     // Catch: java.lang.Exception -> L6b
            r7 = r3
            int r3 = defpackage.ul8.Q(r0)     // Catch: java.lang.Exception -> L6b
            snc r8 = r9.B     // Catch: java.lang.Exception -> L6b
            java.lang.Integer r8 = r8.x     // Catch: java.lang.Exception -> L6b
            java.lang.Double r10 = new java.lang.Double     // Catch: java.lang.Exception -> L6b
            r10.<init>(r0)     // Catch: java.lang.Exception -> L6b
            double r0 = r10.doubleValue()     // Catch: java.lang.Exception -> L6b
            r14 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 % r14
            r14 = 0
            int r0 = (r0 > r14 ? 1 : (r0 == r14 ? 0 : -1))
            if (r0 == 0) goto L47
            r7 = r10
        L47:
            r9.w = r4     // Catch: java.lang.Exception -> L6b
            r4 = 0
            r0 = r6
            r6 = 0
            r1 = r5
            r5 = r8
            r8 = r7
            r7 = 0
            r10 = 360(0x168, float:5.04E-43)
            java.lang.Object r0 = defpackage.lxc.f(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L6b
            if (r0 == r13) goto L62
        L58:
            fy6 r0 = r12.j     // Catch: java.lang.Exception -> L6b
            r9.w = r11     // Catch: java.lang.Exception -> L6b
            java.lang.Object r0 = r0.b(r9)     // Catch: java.lang.Exception -> L6b
            if (r0 != r13) goto L63
        L62:
            return r13
        L63:
            fy6 r0 = r12.j     // Catch: java.lang.Exception -> L6b
            ced r1 = defpackage.ced.u     // Catch: java.lang.Exception -> L6b
            r0.a(r1)     // Catch: java.lang.Exception -> L6b
            goto L70
        L6b:
            vni r0 = defpackage.vni.a
            r12.A(r0)
        L70:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xmc.x(java.lang.Object):java.lang.Object");
    }
}
