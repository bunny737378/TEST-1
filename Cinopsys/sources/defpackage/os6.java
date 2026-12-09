package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class os6 {
    public final bjg a;
    public final ya0 b;
    public final vr c;

    public os6(bjg bjgVar, ya0 ya0Var, vr vrVar) {
        bjgVar.getClass();
        ya0Var.getClass();
        vrVar.getClass();
        this.a = bjgVar;
        this.b = ya0Var;
        this.c = vrVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(la3 la3Var) {
        ls6 ls6Var;
        if (la3Var instanceof ls6) {
            ls6Var = (ls6) la3Var;
            int i = ls6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ls6Var.x = i - Integer.MIN_VALUE;
            } else {
                ls6Var = new ls6(this, la3Var);
            }
        } else {
            ls6Var = new ls6(this, la3Var);
        }
        Object objV = ls6Var.v;
        int i2 = ls6Var.x;
        woi woiVar = woi.a;
        Enum r5 = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            ph5 ph5Var = this.a.e;
            ls6Var.x = 1;
            objV = bf3.v(ph5Var, ls6Var);
            if (objV != r5) {
            }
            return r5;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                d26.N(objV);
                return woiVar;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        d26.N(objV);
        if (!((Boolean) objV).booleanValue()) {
            ls6Var.x = 2;
            if (c(ls6Var) == r5) {
                return r5;
            }
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0061  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ja3 ja3Var) {
        ms6 ms6Var;
        if (ja3Var instanceof ms6) {
            ms6Var = (ms6) ja3Var;
            int i = ms6Var.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ms6Var.x = i - Integer.MIN_VALUE;
            } else {
                ms6Var = new ms6(this, ja3Var);
            }
        } else {
            ms6Var = new ms6(this, ja3Var);
        }
        Object objV = ms6Var.v;
        int i2 = ms6Var.x;
        bjg bjgVar = this.a;
        woi woiVar = woi.a;
        jc3 jc3Var = jc3.q;
        if (i2 == 0) {
            d26.N(objV);
            xrb xrbVar = bjgVar.f;
            ms6Var.x = 1;
            objV = bf3.v(xrbVar, ms6Var);
            if (objV != jc3Var) {
            }
            return jc3Var;
        }
        if (i2 == 1) {
            d26.N(objV);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    d26.N(objV);
                    return woiVar;
                }
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objV);
        }
        if (objV != ks6.u) {
            ms6Var.x = 3;
            if (bjgVar.a(ms6Var) == jc3Var) {
                return jc3Var;
            }
        }
        return woiVar;
        if (((Boolean) objV).booleanValue()) {
            ms6Var.x = 2;
            objV = c(ms6Var);
            if (objV != jc3Var) {
                if (objV != ks6.u) {
                    ms6Var.x = 3;
                    if (bjgVar.a(ms6Var) == jc3Var) {
                    }
                }
            }
            return jc3Var;
        }
        return woiVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006c, code lost:
    
        if (r2.a(r0) == r5) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Enum c(defpackage.ja3 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.ns6
            if (r0 == 0) goto L13
            r0 = r7
            ns6 r0 = (defpackage.ns6) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            ns6 r0 = new ns6
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.v
            int r1 = r0.x
            ya0 r2 = r6.b
            r3 = 2
            r4 = 1
            vr r6 = r6.c
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L39
            if (r1 == r4) goto L35
            if (r1 != r3) goto L2e
            defpackage.d26.N(r7)
            goto L6f
        L2e:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            r6 = 0
            return r6
        L35:
            defpackage.d26.N(r7)
            goto L5e
        L39:
            defpackage.d26.N(r7)
            et5 r7 = r6.b
            java.lang.Object r7 = r7.b()
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            ks6 r1 = defpackage.ks6.q
            if (r7 != 0) goto L4d
            return r1
        L4d:
            ha0 r7 = r6.b()
            boolean r7 = r7.b
            if (r7 == 0) goto L56
            return r1
        L56:
            r0.x = r4
            java.lang.Object r7 = r2.b(r0)
            if (r7 == r5) goto L6e
        L5e:
            ha0 r7 = defpackage.ia0.b
            boolean r6 = r6.a(r7)
            if (r6 != 0) goto L72
            r0.x = r3
            java.lang.Object r6 = r2.a(r0)
            if (r6 != r5) goto L6f
        L6e:
            return r5
        L6f:
            ks6 r6 = defpackage.ks6.u
            return r6
        L72:
            ks6 r6 = defpackage.ks6.t
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.os6.c(ja3):java.lang.Enum");
    }
}
