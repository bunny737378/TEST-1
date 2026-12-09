package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pza extends ojg implements vt5 {
    public long w;
    public byte x;
    public /* synthetic */ sg5 y;
    public /* synthetic */ dtg z;

    public pza() {
        super(3, null);
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        pza pzaVar = new pza(3, (ja3) obj3);
        pzaVar.y = (sg5) obj;
        pzaVar.z = (dtg) obj2;
        return pzaVar.x(woi.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0064, code lost:
    
        if (defpackage.bf3.p(r1, r11) != r8) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0075, code lost:
    
        if (r0.m(defpackage.atg.a, r11) == r8) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
    
        if (r0.m(r1, r11) == r8) goto L28;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r12) {
        /*
            r11 = this;
            sg5 r0 = r11.y
            dtg r1 = r11.z
            byte r2 = r11.x
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            jc3 r8 = defpackage.jc3.q
            if (r2 == 0) goto L2d
            if (r2 == r6) goto L27
            if (r2 == r5) goto L21
            if (r2 == r4) goto L1d
            if (r2 == r3) goto L1d
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r11)
            return r7
        L1d:
            defpackage.d26.N(r12)
            goto L85
        L21:
            long r1 = r11.w
            defpackage.d26.N(r12)
            goto L66
        L27:
            long r1 = r11.w
            defpackage.d26.N(r12)
            goto L58
        L2d:
            defpackage.d26.N(r12)
            boolean r12 = r1 instanceof defpackage.btg
            if (r12 == 0) goto L78
            gu3 r12 = defpackage.gu3.a
            long r2 = defpackage.gu3.A()
            r12 = r1
            btg r12 = (defpackage.btg) r12
            long r9 = r12.c
            long r2 = r2 - r9
            r9 = 6000(0x1770, double:2.9644E-320)
            long r9 = r9 - r2
            r2 = 0
            int r12 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r12 <= 0) goto L67
            r11.y = r0
            r11.z = r7
            r11.w = r9
            r11.x = r6
            java.lang.Object r12 = r0.m(r1, r11)
            if (r12 == r8) goto L84
            r1 = r9
        L58:
            r11.y = r0
            r11.z = r7
            r11.w = r1
            r11.x = r5
            java.lang.Object r12 = defpackage.bf3.p(r1, r11)
            if (r12 == r8) goto L84
        L66:
            r9 = r1
        L67:
            r11.y = r7
            r11.z = r7
            r11.w = r9
            r11.x = r4
            atg r12 = defpackage.atg.a
            java.lang.Object r11 = r0.m(r12, r11)
            if (r11 != r8) goto L85
            goto L84
        L78:
            r11.y = r7
            r11.z = r7
            r11.x = r3
            java.lang.Object r11 = r0.m(r1, r11)
            if (r11 != r8) goto L85
        L84:
            return r8
        L85:
            woi r11 = defpackage.woi.a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pza.x(java.lang.Object):java.lang.Object");
    }
}
