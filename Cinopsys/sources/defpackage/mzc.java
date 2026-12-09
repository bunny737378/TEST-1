package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class mzc {
    public final long a;
    public final xv2 b;
    public final lzc c;

    public mzc(long j, xv2 xv2Var) {
        this.a = j;
        this.b = xv2Var;
        this.c = new lzc(this, j);
    }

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
    public final void a(hj9 hj9Var, qt6 qt6Var, Map map, long j) {
        lzc lzcVar = this.c;
        long j2 = lzcVar.q;
        LinkedHashMap linkedHashMap = (LinkedHashMap) lzcVar.u;
        if (j > j2) {
            Object objRemove = linkedHashMap.remove(hj9Var);
            if (objRemove != null) {
                lzcVar.t = lzcVar.c() - lzcVar.g(hj9Var, objRemove);
                lzcVar.a(hj9Var, objRemove, null);
            }
            this.b.m(hj9Var, qt6Var, map, j);
            return;
        }
        kzc kzcVar = new kzc(qt6Var, map, j);
        Object objPut = linkedHashMap.put(hj9Var, kzcVar);
        lzcVar.t = lzcVar.g(hj9Var, kzcVar) + lzcVar.c();
        if (objPut != null) {
            lzcVar.t = lzcVar.c() - lzcVar.g(hj9Var, objPut);
            lzcVar.a(hj9Var, objPut, kzcVar);
        }
        lzcVar.m(lzcVar.q);
    }
}
