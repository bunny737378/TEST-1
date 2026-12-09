package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ih2 {
    public final mv9 a;
    public final ate b;
    public final utg c;
    public final cd9 d;

    public ih2(mv9 mv9Var, ate ateVar, utg utgVar, cd9 cd9Var, jy1 jy1Var) {
        mv9Var.getClass();
        ateVar.getClass();
        utgVar.getClass();
        cd9Var.getClass();
        this.a = mv9Var;
        this.b = ateVar;
        this.c = utgVar;
        this.d = cd9Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        eh2 eh2Var;
        if (la3Var instanceof eh2) {
            eh2Var = (eh2) la3Var;
            int i = eh2Var.y;
            if ((i & Integer.MIN_VALUE) != 0) {
                eh2Var.y = i - Integer.MIN_VALUE;
            } else {
                eh2Var = new eh2(this, la3Var);
            }
        } else {
            eh2Var = new eh2(this, la3Var);
        }
        Object objE = eh2Var.w;
        int i2 = eh2Var.y;
        ja3 ja3Var = null;
        Object obj = jc3.q;
        if (i2 == 0) {
            d26.N(objE);
            eh2Var.y = 1;
            objE = e(eh2Var);
            if (objE != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Object obj2 = eh2Var.v;
            d26.N(objE);
            return obj2;
        }
        d26.N(objE);
        eh2Var.v = objE;
        eh2Var.y = 2;
        cd9 cd9Var = this.d;
        cd9Var.getClass();
        gu3 gu3Var = gu3.a;
        Object objM0 = leg.M0(eh2Var, new w41(gu3.A() - 2592000000L, ja3Var, (byte) 9), cd9Var.b.a, false, true);
        Object obj3 = woi.a;
        if (objM0 != obj) {
            objM0 = obj3;
        }
        if (objM0 != obj) {
            objM0 = obj3;
        }
        if (objM0 == obj) {
            obj3 = objM0;
        }
        return obj3 == obj ? obj : objE;
    }

    public final Object b(la3 la3Var, wh9 wh9Var, String str) {
        switch (wh9Var.ordinal()) {
            case 0:
                return c(str, la3Var);
            case 1:
            case 2:
            case 3:
                return d(str, la3Var);
            case 4:
            case 5:
            case 6:
                return Boolean.FALSE;
            default:
                qp3.c();
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007a, code lost:
    
        if (r15 == r12) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(java.lang.String r14, defpackage.la3 r15) {
        /*
            r13 = this;
            boolean r0 = r15 instanceof defpackage.fh2
            if (r0 == 0) goto L13
            r0 = r15
            fh2 r0 = (defpackage.fh2) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            fh2 r0 = new fh2
            r0.<init>(r13, r15)
        L18:
            java.lang.Object r15 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 2
            r8 = 0
            r10 = 0
            r11 = 1
            jc3 r12 = defpackage.jc3.q
            if (r1 == 0) goto L39
            if (r1 == r11) goto L33
            if (r1 != r3) goto L2d
            defpackage.d26.N(r15)
            goto L7d
        L2d:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r13)
            return r2
        L33:
            java.lang.String r14 = r0.v
            defpackage.d26.N(r15)
            goto L54
        L39:
            defpackage.d26.N(r15)
            wh9 r6 = defpackage.wh9.t
            r0.v = r14
            r0.y = r11
            utg r5 = r13.c
            tgd r15 = r5.a
            ktg r4 = new ktg
            r9 = 0
            r7 = r14
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r15 = defpackage.leg.M0(r0, r4, r15, r11, r10)
            if (r15 == r12) goto L7c
            r14 = r7
        L54:
            java.lang.Number r15 = (java.lang.Number) r15
            int r15 = r15.intValue()
            if (r15 <= 0) goto L5e
            r15 = r11
            goto L5f
        L5e:
            r15 = r10
        L5f:
            wh9 r1 = defpackage.wh9.t
            ry1 r15 = defpackage.jy1.m(r1, r15, r10)
            boolean r1 = r15 instanceof defpackage.p54
            if (r1 == 0) goto L87
            r0.v = r8
            r0.y = r3
            mv9 r13 = r13.a
            tgd r13 = r13.a
            bu4 r15 = new bu4
            r15.<init>(r14, r8, r3)
            java.lang.Object r15 = defpackage.leg.M0(r0, r15, r13, r10, r11)
            if (r15 != r12) goto L7d
        L7c:
            return r12
        L7d:
            java.lang.Number r15 = (java.lang.Number) r15
            int r13 = r15.intValue()
            if (r13 <= 0) goto L8b
            r10 = r11
            goto L8b
        L87:
            boolean r13 = r15 instanceof defpackage.q54
            if (r13 == 0) goto L90
        L8b:
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r10)
            return r13
        L90:
            defpackage.qp3.c()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih2.c(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:31:0x00db  */
    /* JADX WARN: Code duplicated, block: B:34:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:40:0x0106  */
    /* JADX WARN: Code duplicated, block: B:44:0x010f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f9, code lost:
    
        if (r1 == r15) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [ja3, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(java.lang.String r18, defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ih2.d(java.lang.String, la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(la3 la3Var) {
        hh2 hh2Var;
        long jA;
        int i;
        if (la3Var instanceof hh2) {
            hh2Var = (hh2) la3Var;
            int i2 = hh2Var.z;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hh2Var.z = i2 - Integer.MIN_VALUE;
            } else {
                hh2Var = new hh2(this, la3Var);
            }
        } else {
            hh2Var = new hh2(this, la3Var);
        }
        Object objM0 = hh2Var.x;
        int i3 = hh2Var.z;
        ja3 ja3Var = null;
        byte b = 0;
        byte b2 = 1;
        jc3 jc3Var = jc3.q;
        if (i3 != 0) {
            if (i3 == 1) {
                jA = hh2Var.v;
                d26.N(objM0);
            } else {
                if (i3 != 2) {
                    ds.r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = hh2Var.w;
                d26.N(objM0);
            }
            return new jh2(i, ((Number) objM0).intValue());
        }
        d26.N(objM0);
        gu3 gu3Var = gu3.a;
        jA = gu3.A() - 86400000;
        hh2Var.v = jA;
        hh2Var.z = 1;
        objM0 = leg.M0(hh2Var, new uu9(jA, ja3Var, b), this.a.a, false, true);
        if (objM0 != jc3Var) {
        }
        return jc3Var;
        int iIntValue = ((Number) objM0).intValue();
        hh2Var.v = jA;
        hh2Var.w = iIntValue;
        hh2Var.z = 2;
        Object objM1 = leg.M0(hh2Var, new uu9(jA, ja3Var, b2), this.b.a, false, true);
        if (objM1 != jc3Var) {
            objM0 = objM1;
            i = iIntValue;
            return new jh2(i, ((Number) objM0).intValue());
        }
        return jc3Var;
    }
}
