package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class xbe {
    public final rge a;
    public final rge b;

    public xbe(rge rgeVar, rge rgeVar2) {
        rgeVar.getClass();
        rgeVar2.getClass();
        this.a = rgeVar;
        this.b = rgeVar2;
    }

    public final double a() {
        Double d = this.a.d();
        if (d != null) {
            double dDoubleValue = d.doubleValue();
            if (0.0d <= dDoubleValue && dDoubleValue <= 1.0d) {
                return dDoubleValue;
            }
        }
        Double d2 = this.b.d();
        if (d2 != null) {
            double dDoubleValue2 = d2.doubleValue();
            if (0.0d <= dDoubleValue2 && dDoubleValue2 <= 1.0d) {
                return dDoubleValue2;
            }
        }
        return 1.0d;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (r5.b.b(r0) == r4) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.la3 r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof defpackage.wbe
            if (r0 == 0) goto L13
            r0 = r6
            wbe r0 = (defpackage.wbe) r0
            int r1 = r0.x
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.x = r1
            goto L18
        L13:
            wbe r0 = new wbe
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.v
            int r1 = r0.x
            r2 = 2
            r3 = 1
            jc3 r4 = defpackage.jc3.q
            if (r1 == 0) goto L35
            if (r1 == r3) goto L31
            if (r1 != r2) goto L2a
            defpackage.d26.N(r6)
            goto L4d
        L2a:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r5)
            r5 = 0
            return r5
        L31:
            defpackage.d26.N(r6)
            goto L42
        L35:
            defpackage.d26.N(r6)
            r0.x = r3
            rge r6 = r5.a
            java.lang.Object r6 = r6.b(r0)
            if (r6 == r4) goto L4c
        L42:
            r0.x = r2
            rge r5 = r5.b
            java.lang.Object r5 = r5.b(r0)
            if (r5 != r4) goto L4d
        L4c:
            return r4
        L4d:
            woi r5 = defpackage.woi.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xbe.b(la3):java.lang.Object");
    }
}
