package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ee1 extends ojg implements gt5 {
    public final /* synthetic */ djd A;
    public final /* synthetic */ String B;
    public final /* synthetic */ String C;
    public bjd D;
    public byte w;
    public final /* synthetic */ g05 x;
    public final /* synthetic */ j1d y;
    public final /* synthetic */ ngd z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ee1(g05 g05Var, j1d j1dVar, ja3 ja3Var, ngd ngdVar, djd djdVar, String str, String str2) {
        super(1, ja3Var);
        this.x = g05Var;
        this.y = j1dVar;
        this.z = ngdVar;
        this.A = djdVar;
        this.B = str;
        this.C = str2;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        return ((ee1) t((ja3) obj)).x(woi.a);
    }

    @Override // defpackage.bd1
    public final ja3 t(ja3 ja3Var) {
        return new ee1(this.x, this.y, ja3Var, this.z, this.A, this.B, this.C);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x004c, code lost:
    
        if (r10 != r8) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005d, code lost:
    
        if (r10 == r8) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.AutoCloseable] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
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
    public final java.lang.Object x(java.lang.Object r10) {
        /*
            r9 = this;
            g05 r0 = r9.x
            pe8 r0 = r0.b
            byte r1 = r9.w
            r2 = 0
            r3 = 0
            j1d r4 = r9.y
            r5 = 2
            ngd r6 = r9.z
            r7 = 1
            if (r1 == 0) goto L26
            if (r1 == r7) goto L20
            if (r1 != r5) goto L1a
            bjd r1 = r9.D
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> L73
            goto L60
        L1a:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.ds.r(r9)
            return r2
        L20:
            bjd r1 = r9.D
            defpackage.d26.N(r10)     // Catch: java.lang.Throwable -> L51
            goto L4e
        L26:
            defpackage.d26.N(r10)
            if (r0 == 0) goto L2e
            r0.A()     // Catch: java.lang.Throwable -> L94
        L2e:
            r4.q = r7     // Catch: java.lang.Throwable -> L80
            boolean r10 = r6.b     // Catch: java.lang.Throwable -> L80
            if (r10 != 0) goto L78
            djd r10 = r9.A     // Catch: java.lang.Throwable -> L80
            java.lang.String r1 = r9.B     // Catch: java.lang.Throwable -> L80
            bjd r1 = r10.i(r1)     // Catch: java.lang.Throwable -> L80
            boolean r10 = r6.a     // Catch: java.lang.Throwable -> L73
            jc3 r8 = defpackage.jc3.q
            if (r10 != 0) goto L55
            r6.b = r7     // Catch: java.lang.Throwable -> L51
            r9.D = r1     // Catch: java.lang.Throwable -> L51
            r9.w = r7     // Catch: java.lang.Throwable -> L51
            java.lang.Object r10 = r6.d(r1, r9)     // Catch: java.lang.Throwable -> L51
            if (r10 == r8) goto L5f
        L4e:
            r6.b = r3     // Catch: java.lang.Throwable -> L73
            goto L60
        L51:
            r10 = move-exception
            r6.b = r3     // Catch: java.lang.Throwable -> L73
            throw r10     // Catch: java.lang.Throwable -> L73
        L55:
            r9.D = r1     // Catch: java.lang.Throwable -> L73
            r9.w = r5     // Catch: java.lang.Throwable -> L73
            java.lang.Object r10 = r6.b(r1, r9)     // Catch: java.lang.Throwable -> L73
            if (r10 != r8) goto L60
        L5f:
            return r8
        L60:
            if (r0 == 0) goto L72
            java.lang.Object r10 = r0.t     // Catch: java.lang.Throwable -> L94
            java.nio.channels.FileChannel r10 = (java.nio.channels.FileChannel) r10     // Catch: java.lang.Throwable -> L94
            if (r10 == 0) goto L72
            r10.close()     // Catch: java.lang.Throwable -> L6e
            r0.t = r2     // Catch: java.lang.Throwable -> L94
            return r1
        L6e:
            r10 = move-exception
            r0.t = r2     // Catch: java.lang.Throwable -> L94
            throw r10     // Catch: java.lang.Throwable -> L94
        L72:
            return r1
        L73:
            r10 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L80
            throw r10     // Catch: java.lang.Throwable -> L80
        L78:
            java.lang.String r10 = "Recursive database initialization detected. Did you try to use the database instance during initialization? Maybe in one of the callbacks?"
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L80
            r1.<init>(r10)     // Catch: java.lang.Throwable -> L80
            throw r1     // Catch: java.lang.Throwable -> L80
        L80:
            r10 = move-exception
            if (r0 == 0) goto L93
            java.lang.Object r1 = r0.t     // Catch: java.lang.Throwable -> L94
            java.nio.channels.FileChannel r1 = (java.nio.channels.FileChannel) r1     // Catch: java.lang.Throwable -> L94
            if (r1 == 0) goto L93
            r1.close()     // Catch: java.lang.Throwable -> L8f
            r0.t = r2     // Catch: java.lang.Throwable -> L94
            goto L93
        L8f:
            r10 = move-exception
            r0.t = r2     // Catch: java.lang.Throwable -> L94
            throw r10     // Catch: java.lang.Throwable -> L94
        L93:
            throw r10     // Catch: java.lang.Throwable -> L94
        L94:
            r10 = move-exception
            boolean r0 = r4.q
            if (r0 == 0) goto L9a
            throw r10
        L9a:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Unable to open database '"
            java.lang.String r2 = "'. Was a proper path / name used in Room's database builder?"
            java.lang.String r9 = r9.C
            java.lang.String r9 = defpackage.lra.p(r1, r9, r2)
            r0.<init>(r9, r10)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ee1.x(java.lang.Object):java.lang.Object");
    }
}
