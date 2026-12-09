package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class z9 extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ int B;
    public final /* synthetic */ float C;
    public final /* synthetic */ et5 D;
    public final /* synthetic */ e4a E;
    public final /* synthetic */ e4a F;
    public e4a w;
    public byte x;
    public final /* synthetic */ e4a y;
    public final /* synthetic */ w81 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9(e4a e4aVar, w81 w81Var, boolean z, int i, float f, et5 et5Var, e4a e4aVar2, e4a e4aVar3, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = e4aVar;
        this.z = w81Var;
        this.A = z;
        this.B = i;
        this.C = f;
        this.D = et5Var;
        this.E = e4aVar2;
        this.F = e4aVar3;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((z9) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new z9(this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005c  */
    /* JADX WARN: Code duplicated, block: B:24:0x0082  */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004f, code lost:
    
        if (r15 != r2) goto L19;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r15) {
        /*
            r14 = this;
            da1 r0 = defpackage.da1.q
            woi r1 = defpackage.woi.a
            jc3 r2 = defpackage.jc3.q
            byte r3 = r14.x
            r4 = 0
            r5 = 2
            r6 = 1
            if (r3 == 0) goto L21
            if (r3 == r6) goto L1b
            if (r3 != r5) goto L15
            defpackage.d26.N(r15)
            return r1
        L15:
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r14)
            return r4
        L1b:
            e4a r0 = r14.w
            defpackage.d26.N(r15)
            goto L51
        L21:
            defpackage.d26.N(r15)
            int r15 = android.os.Build.VERSION.SDK_INT
            boolean r3 = defpackage.k2g.h
            r7 = 33
            if (r15 < r7) goto L30
            if (r3 == 0) goto L30
            r15 = r0
            goto L32
        L30:
            da1 r15 = defpackage.da1.t
        L32:
            if (r15 != r0) goto L54
            e4a r0 = r14.y
            ay3 r15 = defpackage.xc4.a
            y9 r7 = new y9
            w81 r8 = r14.z
            int r9 = r14.B
            boolean r10 = r14.A
            float r11 = r14.C
            r12 = 0
            r13 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r14.w = r0
            r14.x = r6
            java.lang.Object r15 = defpackage.i53.T(r15, r7, r14)
            if (r15 == r2) goto L85
        L51:
            r0.setValue(r15)
        L54:
            e4a r15 = r14.y
            java.lang.Object r15 = r15.getValue()
            if (r15 != 0) goto L86
            w81 r9 = r14.z
            boolean r10 = r14.A
            int r7 = r14.B
            float r8 = r14.C
            et5 r12 = r14.D
            e4a r15 = r14.E
            e4a r0 = r14.F
            x9 r11 = new x9
            r3 = 0
            r11.<init>(r15, r0, r3)
            r14.w = r4
            r14.x = r5
            ac3 r15 = defpackage.pa.a
            oa r6 = new oa
            r13 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r14 = defpackage.bv3.q(r14, r6)
            if (r14 == r2) goto L83
            r14 = r1
        L83:
            if (r14 != r2) goto L86
        L85:
            return r2
        L86:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z9.x(java.lang.Object):java.lang.Object");
    }
}
