package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wmc extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ Integer B;
    public final /* synthetic */ Integer C;
    public final /* synthetic */ String D;
    public final /* synthetic */ Integer E;
    public final /* synthetic */ Double F;
    public final /* synthetic */ String G;
    public final /* synthetic */ boolean H;
    public final /* synthetic */ String I;
    public byte w;
    public final /* synthetic */ qnc x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wmc(qnc qncVar, String str, String str2, String str3, Integer num, Integer num2, String str4, Integer num3, Double d, String str5, boolean z, String str6, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = qncVar;
        this.y = str;
        this.z = str2;
        this.A = str3;
        this.B = num;
        this.C = num2;
        this.D = str4;
        this.E = num3;
        this.F = d;
        this.G = str5;
        this.H = z;
        this.I = str6;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((wmc) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new wmc(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        if (r0.b(r17) == r13) goto L23;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r18) {
        /*
            r17 = this;
            r11 = r17
            byte r0 = r11.w
            java.lang.String r3 = r11.A
            woi r14 = defpackage.woi.a
            r13 = 2
            r1 = 1
            qnc r15 = r11.x
            jc3 r2 = defpackage.jc3.q
            if (r0 == 0) goto L26
            if (r0 == r1) goto L1f
            if (r0 != r13) goto L18
            defpackage.d26.N(r18)     // Catch: java.lang.Exception -> L96
            goto L72
        L18:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            r0 = 0
            return r0
        L1f:
            defpackage.d26.N(r18)     // Catch: java.lang.Exception -> L96
            r0 = r18
            r13 = r2
            goto L52
        L26:
            defpackage.d26.N(r18)
            w6j r0 = r15.g     // Catch: java.lang.Exception -> L96
            java.lang.String r4 = r11.y     // Catch: java.lang.Exception -> L96
            r5 = r2
            java.lang.String r2 = r11.z     // Catch: java.lang.Exception -> L96
            r6 = r4
            java.lang.Integer r4 = r11.B     // Catch: java.lang.Exception -> L96
            r7 = r5
            java.lang.Integer r5 = r11.C     // Catch: java.lang.Exception -> L96
            r8 = r6
            java.lang.String r6 = r11.D     // Catch: java.lang.Exception -> L96
            r9 = r7
            java.lang.Integer r7 = r11.E     // Catch: java.lang.Exception -> L96
            r10 = r8
            java.lang.Double r8 = r11.F     // Catch: java.lang.Exception -> L96
            r12 = r9
            java.lang.String r9 = r11.G     // Catch: java.lang.Exception -> L96
            r11.w = r1     // Catch: java.lang.Exception -> L96
            r1 = r10
            r10 = 0
            r16 = r12
            r12 = 7680(0x1e00, float:1.0762E-41)
            r13 = r16
            java.lang.Object r0 = defpackage.w6j.b(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L96
            if (r0 == r13) goto L71
        L52:
            tk8 r0 = (defpackage.tk8) r0     // Catch: java.lang.Exception -> L96
            rk8 r1 = defpackage.rk8.a     // Catch: java.lang.Exception -> L96
            boolean r0 = defpackage.e77.i(r0, r1)     // Catch: java.lang.Exception -> L96
            if (r0 == 0) goto L66
            boolean r0 = r11.H     // Catch: java.lang.Exception -> L96
            if (r0 == 0) goto L66
            wni r0 = defpackage.wni.a     // Catch: java.lang.Exception -> L96
            r15.A(r0)     // Catch: java.lang.Exception -> L96
            return r14
        L66:
            fy6 r0 = r15.j     // Catch: java.lang.Exception -> L96
            r1 = 2
            r11.w = r1     // Catch: java.lang.Exception -> L96
            java.lang.Object r0 = r0.b(r11)     // Catch: java.lang.Exception -> L96
            if (r0 != r13) goto L72
        L71:
            return r13
        L72:
            fy6 r0 = r15.j     // Catch: java.lang.Exception -> L96
            ced r1 = defpackage.ced.q     // Catch: java.lang.Exception -> L96
            r0.a(r1)     // Catch: java.lang.Exception -> L96
            fpc r0 = r15.n     // Catch: java.lang.Exception -> L96
            gpc r1 = new gpc     // Catch: java.lang.Exception -> L96
            wh9 r2 = defpackage.wh9.t     // Catch: java.lang.Exception -> L96
            java.lang.String r4 = r11.y     // Catch: java.lang.Exception -> L96
            java.lang.String r5 = r11.I     // Catch: java.lang.Exception -> L96
            java.lang.Integer r9 = r11.B     // Catch: java.lang.Exception -> L96
            java.lang.Integer r10 = r11.C     // Catch: java.lang.Exception -> L96
            java.lang.String r11 = r11.D     // Catch: java.lang.Exception -> L96
            r12 = 0
            r13 = 1136(0x470, float:1.592E-42)
            r6 = 0
            r7 = 0
            r8 = 0
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)     // Catch: java.lang.Exception -> L96
            r0.a(r1)     // Catch: java.lang.Exception -> L96
            return r14
        L96:
            lni r0 = defpackage.lni.a
            r15.A(r0)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wmc.x(java.lang.Object):java.lang.Object");
    }
}
