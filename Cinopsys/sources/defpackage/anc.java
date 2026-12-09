package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class anc extends ojg implements ut5 {
    public final /* synthetic */ Integer A;
    public final /* synthetic */ String B;
    public final /* synthetic */ Integer C;
    public final /* synthetic */ Integer D;
    public final /* synthetic */ String E;
    public final /* synthetic */ Integer F;
    public final /* synthetic */ Double G;
    public final /* synthetic */ boolean H;
    public byte w;
    public final /* synthetic */ qnc x;
    public final /* synthetic */ String y;
    public final /* synthetic */ String z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public anc(qnc qncVar, String str, String str2, Integer num, String str3, Integer num2, Integer num3, String str4, Integer num4, Double d, boolean z, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = qncVar;
        this.y = str;
        this.z = str2;
        this.A = num;
        this.B = str3;
        this.C = num2;
        this.D = num3;
        this.E = str4;
        this.F = num4;
        this.G = d;
        this.H = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((anc) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new anc(this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0054, code lost:
    
        if (r0.b(r16) == r15) goto L17;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r17) {
        /*
            r16 = this;
            r11 = r16
            byte r0 = r11.w
            r13 = 2
            r1 = 1
            qnc r14 = r11.x
            jc3 r15 = defpackage.jc3.q
            if (r0 == 0) goto L1f
            if (r0 == r1) goto L1b
            if (r0 != r13) goto L14
            defpackage.d26.N(r17)     // Catch: java.lang.Exception -> L5f
            goto L57
        L14:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            r0 = 0
            return r0
        L1b:
            defpackage.d26.N(r17)     // Catch: java.lang.Exception -> L5f
            goto L4c
        L1f:
            defpackage.d26.N(r17)
            x7j r0 = r14.c     // Catch: java.lang.Exception -> L5f
            java.lang.String r2 = r11.y     // Catch: java.lang.Exception -> L5f
            r3 = r2
            java.lang.String r2 = r11.z     // Catch: java.lang.Exception -> L5f
            r4 = r3
            java.lang.Integer r3 = r11.A     // Catch: java.lang.Exception -> L5f
            r5 = r4
            java.lang.String r4 = r11.B     // Catch: java.lang.Exception -> L5f
            r6 = r5
            java.lang.Integer r5 = r11.C     // Catch: java.lang.Exception -> L5f
            r7 = r6
            java.lang.Integer r6 = r11.D     // Catch: java.lang.Exception -> L5f
            r8 = r7
            java.lang.String r7 = r11.E     // Catch: java.lang.Exception -> L5f
            r9 = r8
            java.lang.Integer r8 = r11.F     // Catch: java.lang.Exception -> L5f
            r10 = r9
            java.lang.Double r9 = r11.G     // Catch: java.lang.Exception -> L5f
            r12 = r10
            boolean r10 = r11.H     // Catch: java.lang.Exception -> L5f
            r11.w = r1     // Catch: java.lang.Exception -> L5f
            r1 = r12
            r12 = 3072(0xc00, float:4.305E-42)
            java.lang.Object r0 = defpackage.x7j.d(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Exception -> L5f
            if (r0 == r15) goto L56
        L4c:
            fy6 r0 = r14.j     // Catch: java.lang.Exception -> L5f
            r11.w = r13     // Catch: java.lang.Exception -> L5f
            java.lang.Object r0 = r0.b(r11)     // Catch: java.lang.Exception -> L5f
            if (r0 != r15) goto L57
        L56:
            return r15
        L57:
            fy6 r0 = r14.j     // Catch: java.lang.Exception -> L5f
            ced r1 = defpackage.ced.t     // Catch: java.lang.Exception -> L5f
            r0.a(r1)     // Catch: java.lang.Exception -> L5f
            goto L64
        L5f:
            fni r0 = defpackage.fni.a
            r14.A(r0)
        L64:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.anc.x(java.lang.Object):java.lang.Object");
    }
}
