package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class v0h extends ojg implements ut5 {
    public final /* synthetic */ boolean A;
    public final /* synthetic */ long B;
    public final /* synthetic */ b1d C;
    public float w;
    public byte x;
    public final /* synthetic */ float y;
    public final /* synthetic */ w0h z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0h(float f, w0h w0hVar, boolean z, long j, b1d b1dVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = f;
        this.z = w0hVar;
        this.A = z;
        this.B = j;
        this.C = b1dVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((v0h) v((ja3) obj2, (hc3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new v0h(this.y, this.z, this.A, this.B, this.C, ja3Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x008d, code lost:
    
        if (r9.a(r6, r8) == r5) goto L33;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r9) {
        /*
            r8 = this;
            byte r0 = r8.x
            w0h r1 = r8.z
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r0 == 0) goto L21
            if (r0 == r4) goto L1b
            if (r0 != r3) goto L14
            defpackage.d26.N(r9)
            goto L90
        L14:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            r8 = 0
            return r8
        L1b:
            float r0 = r8.w
            defpackage.d26.N(r9)
            goto L4f
        L21:
            defpackage.d26.N(r9)
            float r9 = r8.y
            boolean r0 = java.lang.Float.isNaN(r9)
            if (r0 != 0) goto L3c
            boolean r0 = java.lang.Float.isInfinite(r9)
            if (r0 != 0) goto L3c
            int r0 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            double r6 = (double) r9
            if (r0 <= 0) goto L3e
            double r6 = java.lang.Math.ceil(r6)
        L3b:
            float r9 = (float) r6
        L3c:
            r0 = r9
            goto L43
        L3e:
            double r6 = java.lang.Math.floor(r6)
            goto L3b
        L43:
            lqd r9 = r1.P
            r8.w = r0
            r8.x = r4
            java.lang.Object r9 = defpackage.vbb.L0(r9, r0, r8)
            if (r9 == r5) goto L8f
        L4f:
            java.lang.Number r9 = (java.lang.Number) r9
            float r9 = r9.floatValue()
            boolean r4 = r8.A
            if (r4 == 0) goto L90
            long r6 = r8.B
            boolean r4 = defpackage.h5h.d(r6)
            b1d r6 = r8.C
            if (r4 == 0) goto L81
            float r4 = r6.c
            float r7 = r6.a
            float r4 = r4 - r7
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 > 0) goto L81
            float r9 = r0 - r9
            float r9 = java.lang.Math.abs(r9)
            r4 = 1065353216(0x3f800000, float:1.0)
            int r9 = (r9 > r4 ? 1 : (r9 == r4 ? 0 : -1))
            if (r9 < 0) goto L81
            float r9 = r6.c
            float r9 = r9 + r4
            r4 = 11
            b1d r6 = defpackage.b1d.b(r6, r2, r9, r4)
        L81:
            w4h r9 = r1.K
            io1 r9 = r9.g
            r8.w = r0
            r8.x = r3
            java.lang.Object r8 = r9.a(r6, r8)
            if (r8 != r5) goto L90
        L8f:
            return r5
        L90:
            woi r8 = defpackage.woi.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.v0h.x(java.lang.Object):java.lang.Object");
    }
}
