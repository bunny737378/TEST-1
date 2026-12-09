package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ca7 extends ybd implements ut5 {
    public ica u;
    public aa2 v;
    public byte w;
    public /* synthetic */ ja3 x;
    public final /* synthetic */ da7 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca7(ja3 ja3Var, da7 da7Var) {
        super(2, ja3Var);
        this.y = da7Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        return ((ca7) v((ja3) obj2, (c9e) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        ca7 ca7Var = new ca7(ja3Var, this.y);
        ca7Var.x = (ja3) obj;
        return ca7Var;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0058  */
    /* JADX WARN: Code duplicated, block: B:23:0x005c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x005a -> B:25:0x006c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r7) {
        /*
            r6 = this;
            ja3 r0 = r6.x
            c9e r0 = (defpackage.c9e) r0
            byte r1 = r6.w
            r2 = 2
            r3 = 1
            r4 = 0
            jc3 r5 = defpackage.jc3.q
            if (r1 == 0) goto L23
            if (r1 == r3) goto L1f
            if (r1 != r2) goto L19
            aa2 r1 = r6.v
            ica r3 = r6.u
            defpackage.d26.N(r7)
            goto L6c
        L19:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r6)
            return r4
        L1f:
            defpackage.d26.N(r7)
            goto L71
        L23:
            defpackage.d26.N(r7)
            da7 r7 = r6.y
            java.lang.Object r7 = r7.a0()
            boolean r1 = r7 instanceof defpackage.aa2
            if (r1 == 0) goto L3c
            aa2 r7 = (defpackage.aa2) r7
            da7 r7 = r7.y
            r6.x = r4
            r6.w = r3
            r0.d(r6, r7)
            return r5
        L3c:
            boolean r1 = r7 instanceof defpackage.qy6
            if (r1 == 0) goto L71
            qy6 r7 = (defpackage.qy6) r7
            ica r7 = r7.d()
            if (r7 == 0) goto L71
            java.lang.Object r1 = r7.h()
            r1.getClass()
            he8 r1 = (defpackage.he8) r1
            r3 = r7
        L52:
            boolean r7 = r1.equals(r3)
            if (r7 != 0) goto L71
            boolean r7 = r1 instanceof defpackage.aa2
            if (r7 == 0) goto L6c
            aa2 r1 = (defpackage.aa2) r1
            da7 r7 = r1.y
            r6.x = r0
            r6.u = r3
            r6.v = r1
            r6.w = r2
            r0.d(r6, r7)
            return r5
        L6c:
            he8 r1 = r1.i()
            goto L52
        L71:
            woi r6 = defpackage.woi.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ca7.x(java.lang.Object):java.lang.Object");
    }
}
