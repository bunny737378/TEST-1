package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e62 extends ojg implements ut5 {
    public final /* synthetic */ String A;
    public final /* synthetic */ byte w = 0;
    public byte x;
    public final /* synthetic */ u82 y;
    public final /* synthetic */ m62 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e62(m62 m62Var, u82 u82Var, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.z = m62Var;
        this.y = u82Var;
        this.A = str;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.w;
        woi woiVar = woi.a;
        hc3 hc3Var = (hc3) obj;
        ja3 ja3Var = (ja3) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((e62) v(ja3Var, hc3Var)).x(woiVar);
    }

    @Override // defpackage.bd1
    public final ja3 v(ja3 ja3Var, Object obj) {
        byte b = this.w;
        String str = this.A;
        m62 m62Var = this.z;
        u82 u82Var = this.y;
        switch (b) {
            case 0:
                return new e62(m62Var, u82Var, str, ja3Var);
            default:
                return new e62(u82Var, m62Var, str, ja3Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x0307  */
    /* JADX WARN: Code duplicated, block: B:122:0x033b  */
    /* JADX WARN: Code duplicated, block: B:124:0x033f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0368  */
    /* JADX WARN: Code duplicated, block: B:130:0x036c  */
    /* JADX WARN: Code duplicated, block: B:134:0x0397  */
    /* JADX WARN: Code duplicated, block: B:140:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:141:0x01de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x013c  */
    /* JADX WARN: Code duplicated, block: B:57:0x0173 A[LOOP:1: B:55:0x013e->B:57:0x0173, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x0175  */
    /* JADX WARN: Code duplicated, block: B:61:0x01ab A[LOOP:2: B:59:0x0178->B:61:0x01ab, LOOP_END] */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x02c1, code lost:
    
        if (r0 != r13) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02fc, code lost:
    
        if (r0 == r13) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
    
        if (r0 != r13) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00aa, code lost:
    
        if (r0 == r13) goto L27;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.bd1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object x(java.lang.Object r36) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 938
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e62.x(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e62(u82 u82Var, m62 m62Var, String str, ja3 ja3Var) {
        super(2, ja3Var);
        this.y = u82Var;
        this.z = m62Var;
        this.A = str;
    }
}
