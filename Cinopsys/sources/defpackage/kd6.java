package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kd6 extends ojg implements ut5 {
    public final /* synthetic */ vd6 A;
    public final /* synthetic */ String B;
    public final /* synthetic */ String C;
    public final /* synthetic */ Integer D;
    public final /* synthetic */ Integer E;
    public final /* synthetic */ String F;
    public final /* synthetic */ Double G;
    public final /* synthetic */ boolean H;
    public vd6 w;
    public bn9 x;
    public boolean y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd6(ja3 ja3Var, vd6 vd6Var, Double d, Integer num, Integer num2, String str, String str2, String str3, boolean z) {
        super(2, ja3Var);
        this.A = vd6Var;
        this.B = str;
        this.C = str2;
        this.D = num;
        this.E = num2;
        this.F = str3;
        this.G = d;
        this.H = z;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((kd6) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new kd6(ja3Var, this.A, this.G, this.D, this.E, this.B, this.C, this.F, this.H);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007b, code lost:
    
        if (r6.b(r7, r8, (defpackage.cze) r3, r15.E, r15.C, r15.D, r15.F, r15) == r5) goto L22;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r16) {
        /*
            r15 = this;
            byte r0 = r15.z
            r1 = 0
            r2 = 3
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r0 == 0) goto L2e
            if (r0 == r4) goto L2a
            if (r0 == r3) goto L1b
            if (r0 != r2) goto L15
            defpackage.d26.N(r16)
            goto L7e
        L15:
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r15)
            return r1
        L1b:
            boolean r4 = r15.y
            bn9 r0 = r15.x
            vd6 r3 = r15.w
            defpackage.d26.N(r16)
            r6 = r3
            r3 = r16
        L27:
            r7 = r0
            r8 = r4
            goto L65
        L2a:
            defpackage.d26.N(r16)
            goto L4a
        L2e:
            defpackage.d26.N(r16)
            r15.z = r4
            vd6 r6 = r15.A
            de6 r7 = defpackage.de6.u
            java.lang.String r8 = r15.B
            java.lang.String r9 = r15.C
            java.lang.Integer r10 = r15.D
            java.lang.Integer r11 = r15.E
            java.lang.String r12 = r15.F
            java.lang.Double r13 = r15.G
            r14 = r15
            java.lang.Object r0 = r6.i(r7, r8, r9, r10, r11, r12, r13, r14)
            if (r0 == r5) goto L7d
        L4a:
            boolean r0 = r15.H
            if (r0 == 0) goto L7e
            bn9 r0 = defpackage.bn9.B
            vd6 r6 = r15.A
            ate r7 = r6.e
            r15.w = r6
            r15.x = r0
            r15.y = r4
            r15.z = r3
            java.lang.String r3 = r15.B
            java.lang.Object r3 = r7.k(r3, r15)
            if (r3 != r5) goto L27
            goto L7d
        L65:
            r9 = r3
            cze r9 = (defpackage.cze) r9
            r15.w = r1
            r15.x = r1
            r15.z = r2
            java.lang.Integer r10 = r15.E
            java.lang.String r11 = r15.C
            java.lang.Integer r12 = r15.D
            java.lang.String r13 = r15.F
            r14 = r15
            java.lang.Object r15 = r6.b(r7, r8, r9, r10, r11, r12, r13, r14)
            if (r15 != r5) goto L7e
        L7d:
            return r5
        L7e:
            woi r15 = defpackage.woi.a
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kd6.x(java.lang.Object):java.lang.Object");
    }
}
