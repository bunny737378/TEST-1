package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class grd {
    public final yqd a;
    public final hc3 b;
    public final i8d c;
    public p4g d;
    public final rp1 e = rn3.d(-1, 6, null);

    public grd(yqd yqdVar, hc3 hc3Var, i8d i8dVar) {
        this.a = yqdVar;
        this.b = hc3Var;
        this.c = i8dVar;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0061  */
    /* JADX WARN: Code duplicated, block: B:22:0x0064  */
    /* JADX WARN: Code duplicated, block: B:26:0x0097  */
    /* JADX WARN: Code duplicated, block: B:29:0x00a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:33:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:49:0x010b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.la3 r19) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.grd.a(la3):java.lang.Object");
    }

    public final boolean b(zqd zqdVar, float f, et5 et5Var, gt5 gt5Var) {
        boolean zC;
        int iOrdinal = zqdVar.ordinal();
        byte b = 0;
        yqd yqdVar = this.a;
        if (iOrdinal == 0) {
            zC = yqdVar.c();
        } else {
            if (iOrdinal != 1) {
                qp3.c();
                return false;
            }
            zC = yqdVar.d();
        }
        if (!zC) {
            return false;
        }
        if (this.d == null) {
            this.d = i53.A(this.b, null, null, new erd(this, null, b), 3);
        }
        this.e.j(new crd(zqdVar, f, et5Var, gt5Var));
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
    
        if (defpackage.ick.y(r7, r0) == r5) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.la3 r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.frd
            if (r0 == 0) goto L13
            r0 = r7
            frd r0 = (defpackage.frd) r0
            int r1 = r0.y
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.y = r1
            goto L18
        L13:
            frd r0 = new frd
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.w
            int r1 = r0.y
            r2 = 0
            r3 = 2
            r4 = 1
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L39
            if (r1 == r4) goto L33
            if (r1 != r3) goto L2d
            grd r6 = r0.v
            defpackage.d26.N(r7)
            goto L59
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r2
        L33:
            grd r6 = r0.v
            defpackage.d26.N(r7)
            goto L4a
        L39:
            defpackage.d26.N(r7)
            crd r7 = defpackage.crd.e
            r0.v = r6
            r0.y = r4
            rp1 r1 = r6.e
            java.lang.Object r7 = r1.b(r0, r7)
            if (r7 == r5) goto L58
        L4a:
            p4g r7 = r6.d
            if (r7 == 0) goto L59
            r0.v = r6
            r0.y = r3
            java.lang.Object r7 = defpackage.ick.y(r7, r0)
            if (r7 != r5) goto L59
        L58:
            return r5
        L59:
            r6.d = r2
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.grd.c(la3):java.lang.Object");
    }
}
