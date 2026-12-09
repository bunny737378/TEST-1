package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class umc extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ String C;
    public final /* synthetic */ Integer D;
    public final /* synthetic */ String E;
    public byte w;
    public final /* synthetic */ qnc x;
    public final /* synthetic */ String y;
    public final /* synthetic */ double z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public umc(qnc qncVar, String str, double d, String str2, Integer num, String str3, Integer num2, String str4, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = qncVar;
        this.y = str;
        this.z = d;
        this.A = str2;
        this.B = num;
        this.C = str3;
        this.D = num2;
        this.E = str4;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((umc) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new umc(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0063, code lost:
    
        if (r0.b(r18) == r13) goto L20;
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
            double r0 = r9.z
            byte r2 = r9.w
            r3 = 0
            r11 = 2
            r4 = 1
            qnc r12 = r9.x
            jc3 r13 = defpackage.jc3.q
            if (r2 == 0) goto L21
            if (r2 == r4) goto L1d
            if (r2 != r11) goto L17
            defpackage.d26.N(r19)     // Catch: java.lang.Exception -> L6e
            goto L66
        L17:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r3
        L1d:
            defpackage.d26.N(r19)     // Catch: java.lang.Exception -> L6e
            goto L5b
        L21:
            defpackage.d26.N(r19)
            lxc r2 = r12.f     // Catch: java.lang.Exception -> L6e
            java.lang.String r5 = r9.y     // Catch: java.lang.Exception -> L6e
            r6 = r2
            int r2 = defpackage.ul8.Q(r0)     // Catch: java.lang.Exception -> L6e
            java.lang.String r3 = r9.A     // Catch: java.lang.Exception -> L6e
            java.lang.Integer r8 = r9.B     // Catch: java.lang.Exception -> L6e
            r10 = r5
            java.lang.String r5 = r9.C     // Catch: java.lang.Exception -> L6e
            r14 = r6
            java.lang.Integer r6 = r9.D     // Catch: java.lang.Exception -> L6e
            java.lang.String r7 = r9.E     // Catch: java.lang.Exception -> L6e
            java.lang.Double r15 = new java.lang.Double     // Catch: java.lang.Exception -> L6e
            r15.<init>(r0)     // Catch: java.lang.Exception -> L6e
            double r0 = r15.doubleValue()     // Catch: java.lang.Exception -> L6e
            r16 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r0 % r16
            r16 = 0
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 != 0) goto L4d
            r15 = 0
        L4d:
            r9.w = r4     // Catch: java.lang.Exception -> L6e
            r1 = r10
            r10 = 256(0x100, float:3.59E-43)
            r4 = r8
            r0 = r14
            r8 = r15
            java.lang.Object r0 = defpackage.lxc.d(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Exception -> L6e
            if (r0 == r13) goto L65
        L5b:
            fy6 r0 = r12.j     // Catch: java.lang.Exception -> L6e
            r9.w = r11     // Catch: java.lang.Exception -> L6e
            java.lang.Object r0 = r0.b(r9)     // Catch: java.lang.Exception -> L6e
            if (r0 != r13) goto L66
        L65:
            return r13
        L66:
            fy6 r0 = r12.j     // Catch: java.lang.Exception -> L6e
            ced r1 = defpackage.ced.u     // Catch: java.lang.Exception -> L6e
            r0.a(r1)     // Catch: java.lang.Exception -> L6e
            goto L73
        L6e:
            vni r0 = defpackage.vni.a
            r12.A(r0)
        L73:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.umc.x(java.lang.Object):java.lang.Object");
    }
}
