package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class dhf extends ojg implements vt5 {
    public /* synthetic */ ip6 A;
    public final /* synthetic */ String B;
    public final /* synthetic */ eaf C;
    public final /* synthetic */ k60 D;
    public final /* synthetic */ p8f E;
    public ln6 w;
    public long x;
    public byte y;
    public /* synthetic */ t8e z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dhf(String str, eaf eafVar, k60 k60Var, p8f p8fVar, ja3 ja3Var) {
        super(3, ja3Var);
        this.B = str;
        this.C = eafVar;
        this.D = k60Var;
        this.E = p8fVar;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        k60 k60Var = this.D;
        p8f p8fVar = this.E;
        dhf dhfVar = new dhf(this.B, this.C, k60Var, p8fVar, (ja3) obj3);
        dhfVar.z = (t8e) obj;
        dhfVar.A = (ip6) obj2;
        return dhfVar.x(woi.a);
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:49:0x0117  */
    /* JADX WARN: Code duplicated, block: B:51:0x0127 A[PHI: r1 r13
      0x0127: PHI (r1v8 java.lang.Object) = (r1v7 java.lang.Object), (r1v15 java.lang.Object) binds: [B:50:0x0125, B:12:0x0030] A[DONT_GENERATE, DONT_INLINE]
      0x0127: PHI (r13v4 long) = (r13v3 long), (r13v7 long) binds: [B:50:0x0125, B:12:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0139, code lost:
    
        if (r0 == r12) goto L53;
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dhf.x(java.lang.Object):java.lang.Object");
    }
}
