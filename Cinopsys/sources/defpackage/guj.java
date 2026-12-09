package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class guj {
    public final t9j a;
    public final mbj b;
    public final ef8 c;
    public Long d;

    public guj(t9j t9jVar, mbj mbjVar) {
        t9jVar.getClass();
        mbjVar.getClass();
        this.a = t9jVar;
        this.b = mbjVar;
        this.c = new ef8("WetrakrPlanLimits");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0080, code lost:
    
        if (r0.h(r2, r7) == r12) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.la3 r14) {
        /*
            r13 = this;
            ef8 r0 = r13.c
            java.lang.String r1 = r0.a
            boolean r0 = r14 instanceof defpackage.fuj
            if (r0 == 0) goto L18
            r0 = r14
            fuj r0 = (defpackage.fuj) r0
            int r2 = r0.x
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L18
            int r2 = r2 - r3
            r0.x = r2
        L16:
            r7 = r0
            goto L1e
        L18:
            fuj r0 = new fuj
            r0.<init>(r13, r14)
            goto L16
        L1e:
            java.lang.Object r14 = r7.v
            int r0 = r7.x
            r8 = 0
            r9 = 0
            woi r10 = defpackage.woi.a
            r11 = 2
            r2 = 1
            jc3 r12 = defpackage.jc3.q
            if (r0 == 0) goto L3e
            if (r0 == r2) goto L3a
            if (r0 != r11) goto L34
            defpackage.d26.N(r14)     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            goto L83
        L34:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r13)
            return r9
        L3a:
            defpackage.d26.N(r14)     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            goto L59
        L3e:
            defpackage.d26.N(r14)
            t9j r14 = r13.a     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            r7.x = r2     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            bm2 r2 = r14.a     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            qo6 r3 = defpackage.qo6.b     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            java.lang.String r4 = "account/plan-usage"
            d60 r5 = defpackage.d60.t     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            xdi r6 = new xdi     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            r14 = 7
            r6.<init>(r2, r14)     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            java.lang.Object r14 = r2.e(r3, r4, r5, r6, r7)     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            if (r14 == r12) goto L82
        L59:
            pbd r14 = (defpackage.pbd) r14     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            java.lang.Object r14 = r14.d     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            juj r14 = (defpackage.juj) r14     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            if (r14 == 0) goto Lc0
            mbj r0 = r13.b     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            vnj r2 = new vnj     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            java.lang.String r3 = "lists"
            java.lang.Integer r3 = defpackage.xuh.v(r14, r3)     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            java.lang.String r4 = "list_items"
            java.lang.Integer r4 = defpackage.xuh.v(r14, r4)     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            java.lang.String r5 = "total_list_items"
            java.lang.Integer r14 = defpackage.xuh.v(r14, r5)     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            r2.<init>(r3, r4, r14)     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            r7.x = r11     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            java.lang.Object r14 = r0.h(r2, r7)     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            if (r14 != r12) goto L83
        L82:
            return r12
        L83:
            gu3 r14 = defpackage.gu3.a     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            long r2 = defpackage.gu3.A()     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            java.lang.Long r14 = new java.lang.Long     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            r14.<init>(r2)     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            r13.d = r14     // Catch: defpackage.o9e -> L91 java.io.IOException -> La9
            return r10
        L91:
            r0 = move-exception
            r13 = r0
            java.lang.String r13 = r13.getMessage()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "Plan usage unreadable: "
            r14.<init>(r0)
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            defpackage.leg.X0(r1, r9, r13, r8)
            goto Lc0
        La9:
            r0 = move-exception
            r13 = r0
            java.lang.String r13 = r13.getMessage()
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            java.lang.String r0 = "Plan usage read failed: "
            r14.<init>(r0)
            r14.append(r13)
            java.lang.String r13 = r14.toString()
            defpackage.leg.X0(r1, r9, r13, r8)
        Lc0:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.guj.a(la3):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0016  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e A[RETURN] */
    public final Object b(la3 la3Var) {
        Object objA;
        Long l = this.d;
        if (l != null) {
            gu3 gu3Var = gu3.a;
            if (gu3.A() - l.longValue() >= 600000) {
                objA = a(la3Var);
                if (objA == jc3.q) {
                    return objA;
                }
            }
        } else {
            objA = a(la3Var);
            if (objA == jc3.q) {
                return objA;
            }
        }
        return woi.a;
    }
}
