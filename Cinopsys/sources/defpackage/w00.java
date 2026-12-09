package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class w00 extends ojg implements ut5 {
    public final /* synthetic */ float A;
    public final /* synthetic */ long B;
    public byte w;
    public final /* synthetic */ boolean x;
    public final /* synthetic */ x3g y;
    public final /* synthetic */ x00 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w00(boolean z, x3g x3gVar, x00 x00Var, float f, long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.x = z;
        this.y = x3gVar;
        this.z = x00Var;
        this.A = f;
        this.B = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((w00) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new w00(this.x, this.y, this.z, this.A, this.B, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        if (defpackage.yz.a(r1, r2, r9.y, null, r5, r6, 4) == r8) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005a, code lost:
    
        if (r1.f(r6, r9) == r8) goto L21;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r10) {
        /*
            r9 = this;
            x00 r0 = r9.z
            yz r1 = r0.f
            byte r2 = r9.w
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L1f
            if (r2 == r4) goto L1a
            if (r2 != r3) goto L13
            defpackage.d26.N(r10)
            r6 = r9
            goto L62
        L13:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            r9 = 0
            return r9
        L1a:
            defpackage.d26.N(r10)
            r6 = r9
            goto L5d
        L1f:
            defpackage.d26.N(r10)
            boolean r10 = r9.x
            float r2 = r9.A
            jc3 r8 = defpackage.jc3.q
            if (r10 != 0) goto L4d
            x3g r10 = r9.y
            if (r10 == 0) goto L4d
            boolean r10 = r0.e
            if (r10 == 0) goto L4d
            r10 = r2
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r10)
            j0 r5 = new j0
            r10 = 10
            r5.<init>(r0, r10)
            r9.w = r3
            x3g r3 = r9.y
            r4 = 0
            r7 = 4
            r6 = r9
            java.lang.Object r9 = defpackage.yz.a(r1, r2, r3, r4, r5, r6, r7)
            if (r9 != r8) goto L62
            goto L5c
        L4d:
            r6 = r9
            r10 = r2
            java.lang.Float r9 = new java.lang.Float
            r9.<init>(r10)
            r6.w = r4
            java.lang.Object r9 = r1.f(r6, r9)
            if (r9 != r8) goto L5d
        L5c:
            return r8
        L5d:
            et5 r9 = r0.c
            r9.b()
        L62:
            long r9 = r6.B
            long r1 = r0.j
            int r9 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r9 != 0) goto L72
            r9 = 0
            r0.k = r9
            et5 r9 = r0.d
            r9.b()
        L72:
            woi r9 = defpackage.woi.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w00.x(java.lang.Object):java.lang.Object");
    }
}
