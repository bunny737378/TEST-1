package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class io1 {
    public final h4a a = new h4a(0, new jo1[16]);

    /* JADX WARN: Code duplicated, block: B:16:0x0045  */
    /* JADX WARN: Code duplicated, block: B:18:0x0062 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0060 -> B:19:0x0063). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object a(defpackage.b1d r8, defpackage.la3 r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof defpackage.ho1
            if (r0 == 0) goto L13
            r0 = r9
            ho1 r0 = (defpackage.ho1) r0
            int r1 = r0.B
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.B = r1
            goto L18
        L13:
            ho1 r0 = new ho1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.z
            int r1 = r0.B
            r2 = 1
            if (r1 == 0) goto L35
            if (r1 != r2) goto L2e
            int r7 = r0.y
            int r8 = r0.x
            java.lang.Object[] r1 = r0.w
            b1d r3 = r0.v
            defpackage.d26.N(r9)
            r9 = r3
            goto L63
        L2e:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r7)
            r7 = 0
            return r7
        L35:
            defpackage.d26.N(r9)
            h4a r7 = r7.a
            java.lang.Object[] r9 = r7.q
            int r7 = r7.u
            r1 = 0
            r6 = r9
            r9 = r8
            r8 = r1
            r1 = r6
        L43:
            if (r8 >= r7) goto L65
            r3 = r1[r8]
            jo1 r3 = (defpackage.jo1) r3
            qi r4 = new qi
            r5 = 16
            r4.<init>(r9, r5)
            r0.v = r9
            r0.w = r1
            r0.x = r8
            r0.y = r7
            r0.B = r2
            java.lang.Object r3 = defpackage.o7g.L(r3, r4, r0)
            jc3 r4 = defpackage.jc3.q
            if (r3 != r4) goto L63
            return r4
        L63:
            int r8 = r8 + r2
            goto L43
        L65:
            woi r7 = defpackage.woi.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.io1.a(b1d, la3):java.lang.Object");
    }
}
