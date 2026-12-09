package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class yzc extends ojg implements vt5 {
    public final /* synthetic */ byte w;
    public byte x;
    public /* synthetic */ dib y;
    public final /* synthetic */ vt5 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yzc(vt5 vt5Var, ja3 ja3Var, byte b) {
        super(3, ja3Var);
        this.w = b;
        this.z = vt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b = this.w;
        woi woiVar = woi.a;
        vt5 vt5Var = this.z;
        dib dibVar = (dib) obj;
        switch (b) {
            case 0:
                yzc yzcVar = new yzc(vt5Var, (ja3) obj3, (byte) 0);
                yzcVar.y = dibVar;
                return yzcVar.x(woiVar);
            default:
                yzc yzcVar2 = new yzc(vt5Var, (ja3) obj3, (byte) 1);
                yzcVar2.y = dibVar;
                return yzcVar2.x(woiVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        if (r9 == r4) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0049, code lost:
    
        if (r10 == r4) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0075, code lost:
    
        if (r9 == r4) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0089, code lost:
    
        if (r10 == r4) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:?, code lost:
    
        return r4;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10 */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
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
    public final java.lang.Object x(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            byte r0 = r9.w
            woi r1 = defpackage.woi.a
            vt5 r2 = r9.z
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            jc3 r4 = defpackage.jc3.q
            r5 = 1
            r6 = 2
            r7 = 0
            switch(r0) {
                case 0: goto L53;
                default: goto L10;
            }
        L10:
            dib r0 = r9.y
            byte r8 = r9.x
            if (r8 == 0) goto L27
            if (r8 == r5) goto L23
            if (r8 != r6) goto L1e
            defpackage.d26.N(r10)
            goto L4d
        L1e:
            defpackage.ds.r(r3)
            r1 = r7
            goto L51
        L23:
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> L35
            goto L51
        L27:
            defpackage.d26.N(r10)
            r9.y = r0     // Catch: java.lang.Throwable -> L35
            r9.x = r5     // Catch: java.lang.Throwable -> L35
            java.lang.Object r9 = r0.c(r9)     // Catch: java.lang.Throwable -> L35
            if (r9 != r4) goto L51
            goto L4b
        L35:
            r10 = move-exception
            java.lang.Object r0 = r0.q
            ip6 r0 = (defpackage.ip6) r0
            ff8 r3 = defpackage.gn6.a
            fn6 r3 = new fn6
            r3.<init>(r0)
            r9.y = r7
            r9.x = r6
            java.lang.Object r10 = r2.g(r3, r10, r9)
            if (r10 != r4) goto L4d
        L4b:
            r1 = r4
            goto L51
        L4d:
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            if (r10 != 0) goto L52
        L51:
            return r1
        L52:
            throw r10
        L53:
            dib r0 = r9.y
            byte r8 = r9.x
            if (r8 == 0) goto L6a
            if (r8 == r5) goto L66
            if (r8 != r6) goto L61
            defpackage.d26.N(r10)
            goto L8d
        L61:
            defpackage.ds.r(r3)
            r1 = r7
            goto L91
        L66:
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> L78
            goto L91
        L6a:
            defpackage.d26.N(r10)
            r9.y = r0     // Catch: java.lang.Throwable -> L78
            r9.x = r5     // Catch: java.lang.Throwable -> L78
            java.lang.Object r9 = r0.c(r9)     // Catch: java.lang.Throwable -> L78
            if (r9 != r4) goto L91
            goto L8b
        L78:
            r10 = move-exception
            java.lang.Object r0 = r0.q
            ln6 r0 = (defpackage.ln6) r0
            fp6 r0 = r0.c()
            r9.y = r7
            r9.x = r6
            java.lang.Object r10 = r2.g(r0, r10, r9)
            if (r10 != r4) goto L8d
        L8b:
            r1 = r4
            goto L91
        L8d:
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            if (r10 != 0) goto L92
        L91:
            return r1
        L92:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yzc.x(java.lang.Object):java.lang.Object");
    }
}
