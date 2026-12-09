package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gw7 extends ojg implements ut5 {
    public byte w;
    public byte x;
    public final /* synthetic */ yz y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw7(yz yzVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = yzVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        ((gw7) v((ja3) obj2, (hc3) obj)).x(woi.a);
        return jc3.q;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        return new gw7(this.y, ja3Var);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0037  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0057, code lost:
    
        if (defpackage.yz.a(r11.y, r5, r6, null, null, r9, 12) == r3) goto L17;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0057 -> B:7:0x0012). Please report as a decompilation issue!!! */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r12) {
        /*
            r11 = this;
            byte r0 = r11.x
            r1 = 1
            r2 = 2
            jc3 r3 = defpackage.jc3.q
            if (r0 == 0) goto L21
            if (r0 == r1) goto L1b
            if (r0 != r2) goto L14
            byte r0 = r11.w
            defpackage.d26.N(r12)
            r9 = r11
        L12:
            r12 = r0
            goto L5a
        L14:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            r11 = 0
            return r11
        L1b:
            byte r0 = r11.w
            defpackage.d26.N(r12)
            goto L38
        L21:
            defpackage.d26.N(r12)
            r12 = 4
        L25:
            java.lang.Float r0 = new java.lang.Float
            r4 = 0
            r0.<init>(r4)
            r11.w = r12
            r11.x = r1
            yz r4 = r11.y
            java.lang.Object r0 = r4.f(r11, r0)
            if (r0 == r3) goto L59
            r0 = r12
        L38:
            java.lang.Float r5 = new java.lang.Float
            r12 = 1065353216(0x3f800000, float:1.0)
            r5.<init>(r12)
            int r12 = r0 * 7000
            r4 = 0
            qp3 r6 = defpackage.ol4.d
            tji r6 = defpackage.ayc.o0(r12, r4, r6, r2)
            r11.w = r0
            r11.x = r2
            yz r4 = r11.y
            r7 = 0
            r8 = 0
            r10 = 12
            r9 = r11
            java.lang.Object r11 = defpackage.yz.a(r4, r5, r6, r7, r8, r9, r10)
            if (r11 != r3) goto L12
        L59:
            return r3
        L5a:
            r11 = r9
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gw7.x(java.lang.Object):java.lang.Object");
    }
}
