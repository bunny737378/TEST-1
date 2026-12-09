package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uc3 extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ d4b B;
    public final /* synthetic */ d4b C;
    public byte w;
    public final /* synthetic */ long x;
    public final /* synthetic */ d5g y;
    public final /* synthetic */ yz z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc3(long j, d5g d5gVar, yz yzVar, boolean z, d4b d4bVar, d4b d4bVar2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = j;
        this.y = d5gVar;
        this.z = yzVar;
        this.A = z;
        this.B = d4bVar;
        this.C = d4bVar2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((uc3) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new uc3(this.x, this.y, this.z, this.A, this.B, this.C, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
    
        if (r5.f(r12, r0) == r4) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0080, code lost:
    
        if (defpackage.yz.a(r5, r6, r7, null, null, r12, 12) == r4) goto L22;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r13) {
        /*
            r12 = this;
            byte r0 = r12.w
            r1 = 3
            r2 = 1
            r3 = 2
            jc3 r4 = defpackage.jc3.q
            if (r0 == 0) goto L1e
            if (r0 == r2) goto L1a
            if (r0 == r3) goto L16
            if (r0 == r1) goto L16
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r12)
            r12 = 0
            return r12
        L16:
            defpackage.d26.N(r13)
            goto L83
        L1a:
            defpackage.d26.N(r13)
            goto L51
        L1e:
            defpackage.d26.N(r13)
            d4b r13 = r12.B
            long r5 = r13.h()
            long r7 = r12.x
            int r0 = (r7 > r5 ? 1 : (r7 == r5 ? 0 : -1))
            if (r0 == 0) goto L51
            d5g r0 = r12.y
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            long r5 = r0.longValue()
            d4b r0 = r12.C
            r0.i(r5)
            r13.i(r7)
            java.lang.Float r13 = new java.lang.Float
            r0 = 0
            r13.<init>(r0)
            r12.w = r2
            yz r0 = r12.z
            java.lang.Object r13 = r0.f(r12, r13)
            if (r13 == r4) goto L82
        L51:
            r13 = 1065353216(0x3f800000, float:1.0)
            boolean r0 = r12.A
            yz r5 = r12.z
            if (r0 == 0) goto L67
            java.lang.Float r0 = new java.lang.Float
            r0.<init>(r13)
            r12.w = r3
            java.lang.Object r12 = r5.f(r12, r0)
            if (r12 != r4) goto L83
            goto L82
        L67:
            java.lang.Float r6 = new java.lang.Float
            r6.<init>(r13)
            r13 = 0
            sh3 r0 = defpackage.nl4.d
            r2 = 400(0x190, float:5.6E-43)
            tji r7 = defpackage.ayc.o0(r2, r13, r0, r3)
            r12.w = r1
            r8 = 0
            r9 = 0
            r11 = 12
            r10 = r12
            java.lang.Object r12 = defpackage.yz.a(r5, r6, r7, r8, r9, r10, r11)
            if (r12 != r4) goto L83
        L82:
            return r4
        L83:
            woi r12 = defpackage.woi.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uc3.x(java.lang.Object):java.lang.Object");
    }
}
