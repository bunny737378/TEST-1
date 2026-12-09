package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class u8h extends ojg implements ut5 {
    public byte w;
    public /* synthetic */ Object x;
    public final /* synthetic */ long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u8h(long j, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = j;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        ((u8h) v((ja3) obj2, (sg5) obj)).x(woi.a);
        return jc3.q;
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        u8h u8hVar = new u8h(this.y, ja3Var);
        u8hVar.x = obj;
        return u8hVar;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0031  */
    /* JADX WARN: Code duplicated, block: B:15:0x003d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0045 -> B:13:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = r9.x
            sg5 r0 = (defpackage.sg5) r0
            byte r1 = r9.w
            woi r2 = defpackage.woi.a
            r3 = 3
            r4 = 2
            r5 = 1
            jc3 r6 = defpackage.jc3.q
            if (r1 == 0) goto L24
            if (r1 == r5) goto L20
            if (r1 == r4) goto L1c
            if (r1 == r3) goto L20
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            r9 = 0
            return r9
        L1c:
            defpackage.d26.N(r10)
            goto L3d
        L20:
            defpackage.d26.N(r10)
            goto L31
        L24:
            defpackage.d26.N(r10)
            r9.x = r0
            r9.w = r5
            java.lang.Object r10 = r0.m(r2, r9)
            if (r10 == r6) goto L47
        L31:
            r9.x = r0
            r9.w = r4
            long r7 = r9.y
            java.lang.Object r10 = defpackage.bf3.q(r7, r9)
            if (r10 == r6) goto L47
        L3d:
            r9.x = r0
            r9.w = r3
            java.lang.Object r10 = r0.m(r2, r9)
            if (r10 != r6) goto L31
        L47:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.u8h.x(java.lang.Object):java.lang.Object");
    }
}
