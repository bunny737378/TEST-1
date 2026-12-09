package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class s5a extends ojg implements ut5 {
    public final /* synthetic */ fsf A;
    public byte w;
    public final /* synthetic */ float x;
    public final /* synthetic */ float y;
    public final /* synthetic */ o5e z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5a(float f, float f2, o5e o5eVar, fsf fsfVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = f;
        this.y = f2;
        this.z = o5eVar;
        this.A = fsfVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((s5a) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new s5a(this.x, this.y, this.z, this.A, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        if (r1.k0(r7.A, r7) == r6) goto L18;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r8) {
        /*
            r7 = this;
            byte r0 = r7.w
            o5e r1 = r7.z
            float r2 = r7.y
            float r3 = r7.x
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r0 == 0) goto L21
            if (r0 == r5) goto L1d
            if (r0 != r4) goto L16
            defpackage.d26.N(r8)
            goto L45
        L16:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L1d:
            defpackage.d26.N(r8)
            goto L36
        L21:
            defpackage.d26.N(r8)
            int r8 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r8 == 0) goto L36
            r7.w = r5
            f4b r8 = r1.t
            java.lang.Object r8 = r8.getValue()
            java.lang.Object r8 = r1.g0(r3, r8, r7)
            if (r8 == r6) goto L44
        L36:
            int r8 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r8 != 0) goto L45
            r7.w = r4
            fsf r8 = r7.A
            java.lang.Object r7 = r1.k0(r8, r7)
            if (r7 != r6) goto L45
        L44:
            return r6
        L45:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s5a.x(java.lang.Object):java.lang.Object");
    }
}
