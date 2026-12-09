package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
public final class d2g {
    public static final d2g a;

    static {
        new crh(crh.a);
        a = new d2g();
    }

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
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d2g)) {
            return false;
        }
        wqh wqhVar = wqh.q;
        if (!wqhVar.equals(wqhVar)) {
            return false;
        }
        e2g e2gVar = e2g.q;
        if (!e2gVar.equals(e2gVar)) {
            return false;
        }
        brh brhVar = brh.b;
        return brhVar.equals(brhVar);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{wqh.q, e2g.q, brh.b});
    }

    public final String toString() {
        return "SpanContext{traceId=" + wqh.q + ", spanId=" + e2g.q + ", traceOptions=" + brh.b + "}";
    }
}
