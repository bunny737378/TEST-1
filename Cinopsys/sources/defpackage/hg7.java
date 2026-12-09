package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class hg7 {
    public static final qpb g = new qpb("app_language");
    public final eo3 a;
    public final zsg b;
    public final n5g c;
    public final oyc d;
    public final oyc e;
    public final ba1 f;

    public hg7(hc3 hc3Var, eo3 eo3Var, zsg zsgVar) {
        hc3Var.getClass();
        eo3Var.getClass();
        zsgVar.getClass();
        this.a = eo3Var;
        this.b = zsgVar;
        n5g n5gVarA = o5g.a(0);
        this.c = n5gVarA;
        this.d = rn3.s(n5gVarA);
        ba1 ba1Var = new ba1(eo3Var.b(), (byte) 25);
        ay3 ay3Var = xc4.a;
        this.e = rn3.W(qgl.K(ba1Var, gx3.u), hc3Var, nqe.a, kb0.ENGLISH);
        this.f = new ba1(eo3Var.b(), (byte) 26);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(kb0 kb0Var, la3 la3Var) {
        zf7 zf7Var;
        if (la3Var instanceof zf7) {
            zf7Var = (zf7) la3Var;
            int i = zf7Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                zf7Var.x = i - Integer.MIN_VALUE;
            } else {
                zf7Var = new zf7(this, la3Var);
            }
        } else {
            zf7Var = new zf7(this, la3Var);
        }
        Object obj = zf7Var.v;
        int i2 = zf7Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            ag7 ag7Var = new ag7(kb0Var, ja3Var, (byte) 0);
            zf7Var.x = 1;
            Object objE = jn4.E(this.a, ag7Var, zf7Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        if (defpackage.jn4.E(r8.a, r10, r0) == r6) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.kb0 r9, defpackage.d31 r10, defpackage.la3 r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof defpackage.bg7
            if (r0 == 0) goto L13
            r0 = r11
            bg7 r0 = (defpackage.bg7) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            bg7 r0 = new bg7
            r0.<init>(r8, r11)
        L18:
            java.lang.Object r11 = r0.w
            int r1 = r0.y
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L40
            if (r1 == r4) goto L3a
            if (r1 == r3) goto L34
            if (r1 != r2) goto L2e
            defpackage.d26.N(r11)
            goto L88
        L2e:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r8)
            return r5
        L34:
            kb0 r9 = r0.v
            defpackage.d26.N(r11)
            goto L72
        L3a:
            kb0 r9 = r0.v
            defpackage.d26.N(r11)
            goto L64
        L40:
            defpackage.d26.N(r11)
            n5g r11 = r8.c
            java.lang.Object r1 = r11.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r1 = r1 + r4
            java.lang.Integer r7 = new java.lang.Integer
            r7.<init>(r1)
            r11.n(r5, r7)
            if (r10 == 0) goto L64
            r0.v = r9
            r0.y = r4
            java.lang.Object r10 = r10.j(r0)
            if (r10 == r6) goto L87
        L64:
            zsg r10 = r8.b
            nsg r10 = r10.f
            r0.v = r9
            r0.y = r3
            java.lang.Object r11 = defpackage.bf3.v(r10, r0)
            if (r11 == r6) goto L87
        L72:
            wv0 r11 = (defpackage.wv0) r11
            iw1 r10 = new iw1
            r1 = 11
            r10.<init>(r1, r5, r9, r11)
            r0.v = r5
            r0.y = r2
            eo3 r8 = r8.a
            java.lang.Object r8 = defpackage.jn4.E(r8, r10, r0)
            if (r8 != r6) goto L88
        L87:
            return r6
        L88:
            woi r8 = defpackage.woi.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hg7.b(kb0, d31, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(wv0 wv0Var, String str, la3 la3Var) {
        cg7 cg7Var;
        if (la3Var instanceof cg7) {
            cg7Var = (cg7) la3Var;
            int i = cg7Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                cg7Var.x = i - Integer.MIN_VALUE;
            } else {
                cg7Var = new cg7(this, la3Var);
            }
        } else {
            cg7Var = new cg7(this, la3Var);
        }
        Object obj = cg7Var.v;
        int i2 = cg7Var.x;
        ja3 ja3Var = null;
        if (i2 == 0) {
            d26.N(obj);
            iw1 iw1Var = new iw1((byte) 12, ja3Var, (Object) wv0Var, (Object) str);
            cg7Var.x = 1;
            Object objE = jn4.E(this.a, iw1Var, cg7Var);
            jc3 jc3Var = jc3.q;
            if (objE == jc3Var) {
                return jc3Var;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(obj);
        }
        return woi.a;
    }
}
