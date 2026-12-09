package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class smc extends ojg implements ut5 {
    public final /* synthetic */ int A;
    public final /* synthetic */ double B;
    public final /* synthetic */ snc C;
    public byte w;
    public final /* synthetic */ qnc x;
    public final /* synthetic */ String y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public smc(qnc qncVar, String str, int i, int i2, double d, snc sncVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = qncVar;
        this.y = str;
        this.z = i;
        this.A = i2;
        this.B = d;
        this.C = sncVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((smc) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new smc(this.x, this.y, this.z, this.A, this.B, this.C, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
    
        if (r0.b(r18) == r15) goto L20;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r19) {
        /*
            r18 = this;
            r11 = r18
            double r0 = r11.B
            byte r2 = r11.w
            r3 = 0
            r13 = 2
            r4 = 1
            qnc r14 = r11.x
            jc3 r15 = defpackage.jc3.q
            if (r2 == 0) goto L21
            if (r2 == r4) goto L1d
            if (r2 != r13) goto L17
            defpackage.d26.N(r19)     // Catch: java.lang.Exception -> L73
            goto L6b
        L17:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r3
        L1d:
            defpackage.d26.N(r19)     // Catch: java.lang.Exception -> L73
            goto L60
        L21:
            defpackage.d26.N(r19)
            lxc r2 = r14.f     // Catch: java.lang.Exception -> L73
            java.lang.String r5 = r11.y     // Catch: java.lang.Exception -> L73
            r6 = r2
            int r2 = r11.z     // Catch: java.lang.Exception -> L73
            int r3 = r11.A     // Catch: java.lang.Exception -> L73
            int r8 = defpackage.ul8.Q(r0)     // Catch: java.lang.Exception -> L73
            snc r9 = r11.C     // Catch: java.lang.Exception -> L73
            r10 = r5
            java.lang.String r5 = r9.a     // Catch: java.lang.Exception -> L73
            r12 = r6
            java.lang.Integer r6 = r9.q     // Catch: java.lang.Exception -> L73
            java.lang.Integer r9 = r9.x     // Catch: java.lang.Exception -> L73
            java.lang.Double r7 = new java.lang.Double     // Catch: java.lang.Exception -> L73
            r7.<init>(r0)     // Catch: java.lang.Exception -> L73
            double r0 = r7.doubleValue()     // Catch: java.lang.Exception -> L73
            r16 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 % r16
            r16 = 0
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 != 0) goto L4f
            r7 = 0
        L4f:
            r11.w = r4     // Catch: java.lang.Exception -> L73
            r4 = r8
            r8 = 0
            r1 = r10
            r10 = r7
            r7 = r9
            r9 = 0
            r0 = r12
            r12 = 2880(0xb40, float:4.036E-42)
            java.lang.Object r0 = defpackage.lxc.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L73
            if (r0 == r15) goto L6a
        L60:
            fy6 r0 = r14.j     // Catch: java.lang.Exception -> L73
            r11.w = r13     // Catch: java.lang.Exception -> L73
            java.lang.Object r0 = r0.b(r11)     // Catch: java.lang.Exception -> L73
            if (r0 != r15) goto L6b
        L6a:
            return r15
        L6b:
            fy6 r0 = r14.j     // Catch: java.lang.Exception -> L73
            ced r1 = defpackage.ced.u     // Catch: java.lang.Exception -> L73
            r0.a(r1)     // Catch: java.lang.Exception -> L73
            goto L78
        L73:
            vni r0 = defpackage.vni.a
            r14.A(r0)
        L78:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.smc.x(java.lang.Object):java.lang.Object");
    }
}
