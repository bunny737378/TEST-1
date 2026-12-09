package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ku6 extends ojg implements ut5 {
    public final /* synthetic */ long A;
    public byte w;
    public final /* synthetic */ yz x;
    public final /* synthetic */ float y;
    public final /* synthetic */ yz z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ku6(yz yzVar, float f, yz yzVar2, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = yzVar;
        this.y = f;
        this.z = yzVar2;
        this.A = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((ku6) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new ku6(this.x, this.y, this.z, this.A, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
    
        if (r6.z.f(r6, r7) == r3) goto L14;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r7) {
        /*
            r6 = this;
            byte r0 = r6.w
            r1 = 2
            r2 = 1
            jc3 r3 = defpackage.jc3.q
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            if (r0 != r1) goto L10
            defpackage.d26.N(r7)
            goto L41
        L10:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            r6 = 0
            return r6
        L17:
            defpackage.d26.N(r7)
            goto L2f
        L1b:
            defpackage.d26.N(r7)
            java.lang.Float r7 = new java.lang.Float
            float r0 = r6.y
            r7.<init>(r0)
            r6.w = r2
            yz r0 = r6.x
            java.lang.Object r7 = r0.f(r6, r7)
            if (r7 == r3) goto L40
        L2f:
            rma r7 = new rma
            long r4 = r6.A
            r7.<init>(r4)
            r6.w = r1
            yz r0 = r6.z
            java.lang.Object r6 = r0.f(r6, r7)
            if (r6 != r3) goto L41
        L40:
            return r3
        L41:
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ku6.x(java.lang.Object):java.lang.Object");
    }
}
