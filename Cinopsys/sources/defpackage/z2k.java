package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class z2k {
    public final rcj a;
    public final ef8 b;
    public final LinkedHashMap c;
    public final v4a d;

    public z2k(rcj rcjVar) {
        rcjVar.getClass();
        this.a = rcjVar;
        this.b = new ef8("WetrakrTmdbIds");
        this.c = new LinkedHashMap();
        this.d = new v4a();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, la3 la3Var) throws Throwable {
        w2k w2kVar;
        if (la3Var instanceof w2k) {
            w2kVar = (w2k) la3Var;
            int i = w2kVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                w2kVar.x = i - Integer.MIN_VALUE;
            } else {
                w2kVar = new w2k(this, la3Var);
            }
        } else {
            w2kVar = new w2k(this, la3Var);
        }
        Object objB = w2kVar.v;
        int i2 = w2kVar.x;
        if (i2 == 0) {
            d26.N(objB);
            w2kVar.x = 1;
            objB = b(w2kVar, str, false);
            Object obj = jc3.q;
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            d26.N(objB);
        }
        return String.valueOf(((Number) objB).intValue());
    }

    /* JADX WARN: Code duplicated, block: B:64:0x015f A[Catch: Exception -> 0x01b7, efh -> 0x01dd, CancellationException -> 0x01df, TryCatch #7 {Exception -> 0x01b7, blocks: (B:62:0x0159, B:64:0x015f, B:66:0x0165, B:68:0x016b, B:70:0x0171, B:87:0x01af, B:88:0x01b4), top: B:120:0x0159 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0165 A[Catch: Exception -> 0x01b7, efh -> 0x01dd, CancellationException -> 0x01df, TryCatch #7 {Exception -> 0x01b7, blocks: (B:62:0x0159, B:64:0x015f, B:66:0x0165, B:68:0x016b, B:70:0x0171, B:87:0x01af, B:88:0x01b4), top: B:120:0x0159 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0179  */
    /* JADX WARN: Code duplicated, block: B:87:0x01af A[Catch: Exception -> 0x01b7, efh -> 0x01dd, CancellationException -> 0x01df, TRY_ENTER, TryCatch #7 {Exception -> 0x01b7, blocks: (B:62:0x0159, B:64:0x015f, B:66:0x0165, B:68:0x016b, B:70:0x0171, B:87:0x01af, B:88:0x01b4), top: B:120:0x0159 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x018b, code lost:
    
        if (r9.c(r7) == r15) goto L115;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [d60, gt5] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v8 */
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.la3 r20, java.lang.String r21, boolean r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z2k.b(la3, java.lang.String, boolean):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
    
        if (r9 != r1) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0082, code lost:
    
        if (r9 != r1) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.mr2 r8, defpackage.la3 r9) {
        /*
            Method dump skipped, instruction units count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.z2k.c(mr2, la3):java.lang.Object");
    }
}
