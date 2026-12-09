package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ch5 extends ojg implements vt5 {
    public /* synthetic */ hc3 A;
    public /* synthetic */ sg5 B;
    public final /* synthetic */ gt5 C;
    public final /* synthetic */ rg5 D;
    public s32 w;
    public o1d x;
    public n1d y;
    public byte z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch5(gt5 gt5Var, rg5 rg5Var, ja3 ja3Var) {
        super(3, ja3Var);
        this.C = gt5Var;
        this.D = rg5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        ch5 ch5Var = new ch5(this.C, this.D, (ja3) obj3);
        ch5Var.A = (hc3) obj;
        ch5Var.B = (sg5) obj2;
        return ch5Var.x(woi.a);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0047  */
    /* JADX WARN: Code duplicated, block: B:28:0x0082 A[PHI: r0 r2 r7
      0x0082: PHI (r0v2 n1d) = (r0v4 n1d), (r0v7 n1d), (r0v7 n1d) binds: [B:27:0x0080, B:15:0x004c, B:21:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r2v3 o1d) = (r2v5 o1d), (r2v6 o1d), (r2v6 o1d) binds: [B:27:0x0080, B:15:0x004c, B:21:0x0067] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r7v2 s32) = (r7v4 s32), (r7v5 s32), (r7v5 s32) binds: [B:27:0x0080, B:15:0x004c, B:21:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x009a  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cf  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.bd1
    public final java.lang.Object x(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ch5.x(java.lang.Object):java.lang.Object");
    }
}
