package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class uab implements xxc {
    public final m1g q;
    public final ep1 t;
    public p5e u;
    public int v;
    public boolean w;
    public long x;

    public uab(m1g m1gVar) {
        this.q = m1gVar;
        ep1 ep1VarB = m1gVar.b();
        this.t = ep1VarB;
        p5e p5eVar = ep1VarB.q;
        this.u = p5eVar;
        this.v = p5eVar != null ? p5eVar.b : -1;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.w = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001b, code lost:
    
        if (r3 != r5.b) goto L12;
     */
    @Override // defpackage.xxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long u(defpackage.ep1 r12, long r13) {
        /*
            r11 = this;
            boolean r0 = r11.w
            r1 = 0
            if (r0 != 0) goto Lbe
            int r0 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r0 < 0) goto Lb2
            p5e r3 = r11.u
            ep1 r4 = r11.t
            if (r3 == 0) goto L23
            p5e r5 = r4.q
            if (r3 != r5) goto L1d
            int r3 = r11.v
            r5.getClass()
            int r5 = r5.b
            if (r3 == r5) goto L23
        L1d:
            java.lang.String r11 = "Peek source is invalid because upstream source was used"
            defpackage.ds.r(r11)
            return r1
        L23:
            if (r0 != 0) goto L26
            return r1
        L26:
            long r5 = r11.x
            r7 = 1
            long r5 = r5 + r7
            m1g r0 = r11.q
            boolean r0 = r0.request(r5)
            if (r0 != 0) goto L36
            r11 = -1
            return r11
        L36:
            p5e r0 = r11.u
            if (r0 != 0) goto L44
            p5e r0 = r4.q
            if (r0 == 0) goto L44
            r11.u = r0
            int r0 = r0.b
            r11.v = r0
        L44:
            long r5 = r4.u
            long r7 = r11.x
            long r5 = r5 - r7
            long r13 = java.lang.Math.min(r13, r5)
            long r7 = r11.x
            long r9 = r7 + r13
            long r5 = r4.u
            defpackage.qgl.s(r5, r7, r9)
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 == 0) goto Lac
            long r9 = r9 - r7
            long r5 = r12.u
            long r5 = r5 + r9
            r12.u = r5
            p5e r0 = r4.q
        L62:
            r0.getClass()
            int r3 = r0.c
            int r4 = r0.b
            int r3 = r3 - r4
            long r3 = (long) r3
            int r5 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r5 < 0) goto L73
            long r7 = r7 - r3
            p5e r0 = r0.f
            goto L62
        L73:
            int r3 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r3 <= 0) goto Lac
            r0.getClass()
            p5e r3 = r0.e()
            int r4 = r3.b
            int r5 = (int) r7
            int r4 = r4 + r5
            r3.b = r4
            int r5 = (int) r9
            int r4 = r4 + r5
            int r5 = r3.c
            int r4 = java.lang.Math.min(r4, r5)
            r3.c = r4
            p5e r4 = r12.q
            if (r4 != 0) goto L97
            r12.q = r3
            r12.t = r3
            goto La1
        L97:
            p5e r4 = r12.t
            r4.getClass()
            r4.d(r3)
            r12.t = r3
        La1:
            int r4 = r3.c
            int r3 = r3.b
            int r4 = r4 - r3
            long r3 = (long) r4
            long r9 = r9 - r3
            p5e r0 = r0.f
            r7 = r1
            goto L73
        Lac:
            long r0 = r11.x
            long r0 = r0 + r13
            r11.x = r0
            return r13
        Lb2:
            java.lang.String r11 = "byteCount ("
            java.lang.String r12 = ") < 0"
            java.lang.String r11 = defpackage.bjb.k(r13, r11, r12)
            defpackage.ds.g(r11)
            return r1
        Lbe:
            java.lang.String r11 = "Source is closed."
            defpackage.ds.r(r11)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uab.u(ep1, long):long");
    }
}
