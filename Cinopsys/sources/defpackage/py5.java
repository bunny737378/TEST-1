package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class py5 extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public byte w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ qy5 y;
    public final /* synthetic */ long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py5(boolean z, qy5 qy5Var, long j, boolean z2, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = z;
        this.y = qy5Var;
        this.z = j;
        this.A = z2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((py5) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new py5(this.x, this.y, this.z, this.A, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
    
        if (r9.f(r8, r2) != r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
    
        if (defpackage.yz.a(r1, r2, r4, null, r5, r8, 4) == r0) goto L19;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r9) {
        /*
            r8 = this;
            byte r0 = r8.w
            qy5 r1 = r8.y
            r2 = 2
            r3 = 1
            if (r0 == 0) goto L1b
            if (r0 == r3) goto L17
            if (r0 != r2) goto L10
            defpackage.d26.N(r9)
            goto L60
        L10:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            r8 = 0
            return r8
        L17:
            defpackage.d26.N(r9)
            goto L35
        L1b:
            defpackage.d26.N(r9)
            boolean r9 = r8.x
            long r4 = r8.z
            jc3 r0 = defpackage.jc3.q
            if (r9 != 0) goto L3f
            yz r9 = r1.j
            rma r2 = new rma
            r2.<init>(r4)
            r8.w = r3
            java.lang.Object r9 = r9.f(r8, r2)
            if (r9 == r0) goto L5f
        L35:
            boolean r8 = r8.A
            if (r8 == 0) goto L60
            bt r8 = r1.d
            r8.b()
            goto L60
        L3f:
            r9 = r1
            yz r1 = r9.j
            r3 = r2
            rma r2 = new rma
            r2.<init>(r4)
            ry5 r4 = r9.k
            id5 r4 = r4.b
            d2 r5 = new d2
            r6 = 19
            r5.<init>(r9, r6)
            r8.w = r3
            r3 = r4
            r4 = 0
            r7 = 4
            r6 = r8
            java.lang.Object r8 = defpackage.yz.a(r1, r2, r3, r4, r5, r6, r7)
            if (r8 != r0) goto L60
        L5f:
            return r0
        L60:
            woi r8 = defpackage.woi.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.py5.x(java.lang.Object):java.lang.Object");
    }
}
