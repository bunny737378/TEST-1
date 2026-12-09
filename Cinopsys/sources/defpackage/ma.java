package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ma extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ float B;
    public byte w;
    public final /* synthetic */ az3 x;
    public final /* synthetic */ w81 y;
    public final /* synthetic */ int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma(az3 az3Var, w81 w81Var, int i, boolean z, float f, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = az3Var;
        this.y = w81Var;
        this.z = i;
        this.A = z;
        this.B = f;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((ma) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new ma(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004d, code lost:
    
        if (r12 == r3) goto L16;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r12) {
        /*
            r11 = this;
            byte r0 = r11.w
            r1 = 2
            r2 = 1
            jc3 r3 = defpackage.jc3.q
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            if (r0 != r1) goto L10
            defpackage.d26.N(r12)
            goto L50
        L10:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            r11 = 0
            return r11
        L17:
            defpackage.d26.N(r12)
            goto L28
        L1b:
            defpackage.d26.N(r12)
            r11.w = r2
            az3 r12 = r11.x
            java.lang.Object r12 = r12.C(r11)
            if (r12 == r3) goto L4f
        L28:
            s81 r12 = defpackage.t81.a
            int r12 = r11.z
            boolean r0 = r11.A
            w81 r4 = r11.y
            rt6 r12 = defpackage.t81.a(r4, r12, r0, r2)
            if (r12 != 0) goto L52
            ac3 r12 = defpackage.pa.a
            y9 r4 = new y9
            r9 = 0
            r10 = 2
            w81 r5 = r11.y
            int r6 = r11.z
            boolean r7 = r11.A
            float r8 = r11.B
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r11.w = r1
            java.lang.Object r12 = defpackage.i53.T(r12, r4, r11)
            if (r12 != r3) goto L50
        L4f:
            return r3
        L50:
            rt6 r12 = (defpackage.rt6) r12
        L52:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ma.x(java.lang.Object):java.lang.Object");
    }
}
