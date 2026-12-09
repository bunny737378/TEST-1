package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vyf extends ybd implements ut5 {
    public long[] u;
    public int v;
    public int w;
    public byte x;
    public /* synthetic */ ja3 y;
    public final /* synthetic */ wyf z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vyf(wyf wyfVar, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = wyfVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((vyf) v((ja3) obj2, (c9e) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        vyf vyfVar = new vyf(this.z, ja3Var);
        vyfVar.y = (ja3) obj;
        return vyfVar;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006d  */
    /* JADX WARN: Code duplicated, block: B:24:0x0075  */
    /* JADX WARN: Code duplicated, block: B:27:0x008a  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    /* JADX WARN: Code duplicated, block: B:33:0x0099  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0073 -> B:26:0x0088). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x0097 -> B:35:0x00b0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r24) {
        /*
            r23 = this;
            r0 = r23
            wyf r1 = r0.z
            long r2 = r1.q
            long r4 = r1.u
            long r6 = r1.t
            ja3 r8 = r0.y
            c9e r8 = (defpackage.c9e) r8
            byte r9 = r0.x
            r10 = 0
            r13 = 64
            r14 = 3
            r15 = 2
            r16 = 0
            r17 = 0
            r19 = 1
            r11 = 1
            jc3 r12 = defpackage.jc3.q
            if (r9 == 0) goto L44
            if (r9 == r11) goto L39
            if (r9 == r15) goto L33
            if (r9 != r14) goto L2d
            int r1 = r0.v
            defpackage.d26.N(r24)
            goto Lb0
        L2d:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r0)
            return r10
        L33:
            int r1 = r0.v
            defpackage.d26.N(r24)
            goto L88
        L39:
            int r1 = r0.w
            int r9 = r0.v
            long[] r14 = r0.u
            defpackage.d26.N(r24)
            int r9 = r9 + r11
            goto L4e
        L44:
            defpackage.d26.N(r24)
            long[] r14 = r1.v
            if (r14 == 0) goto L65
            int r1 = r14.length
            r9 = r16
        L4e:
            if (r9 >= r1) goto L65
            r2 = r14[r9]
            java.lang.Long r4 = new java.lang.Long
            r4.<init>(r2)
            r0.y = r8
            r0.u = r14
            r0.v = r9
            r0.w = r1
            r0.x = r11
            r8.d(r0, r4)
            return r12
        L65:
            int r1 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r1 == 0) goto L8a
            r1 = r16
        L6b:
            if (r1 >= r13) goto L8a
            long r21 = r19 << r1
            long r21 = r6 & r21
            int r9 = (r21 > r17 ? 1 : (r21 == r17 ? 0 : -1))
            if (r9 == 0) goto L88
            long r2 = (long) r1
            long r4 = r4 + r2
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r4)
            r0.y = r8
            r0.u = r10
            r0.v = r1
            r0.x = r15
            r8.d(r0, r2)
            return r12
        L88:
            int r1 = r1 + r11
            goto L6b
        L8a:
            int r1 = (r2 > r17 ? 1 : (r2 == r17 ? 0 : -1))
            if (r1 == 0) goto Lb2
            r1 = r16
        L90:
            if (r1 >= r13) goto Lb2
            long r6 = r19 << r1
            long r6 = r6 & r2
            int r6 = (r6 > r17 ? 1 : (r6 == r17 ? 0 : -1))
            if (r6 == 0) goto Lb0
            long r2 = (long) r1
            long r4 = r4 + r2
            r2 = 64
            long r4 = r4 + r2
            java.lang.Long r2 = new java.lang.Long
            r2.<init>(r4)
            r0.y = r8
            r0.u = r10
            r0.v = r1
            r6 = 3
            r0.x = r6
            r8.d(r0, r2)
            return r12
        Lb0:
            int r1 = r1 + r11
            goto L90
        Lb2:
            woi r0 = defpackage.woi.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vyf.x(java.lang.Object):java.lang.Object");
    }
}
