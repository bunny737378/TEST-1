package defpackage;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class m7b implements Comparator {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mx6 t;

    public /* synthetic */ m7b(mx6 mx6Var, byte b) {
        this.q = b;
        this.t = mx6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        byte b = this.q;
        mx6 mx6Var = this.t;
        switch (b) {
            case 0:
                return Integer.valueOf(((cv3) mx6Var.get(((Number) obj2).intValue())).b).compareTo(Integer.valueOf(((cv3) mx6Var.get(((Number) obj).intValue())).b));
            case 1:
                int iIndexOf = mx6Var.indexOf(((ntc) obj).a);
                Integer numValueOf = Integer.valueOf(iIndexOf);
                if (iIndexOf < 0) {
                    numValueOf = null;
                }
                Integer numValueOf2 = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : ((k0) mx6Var).b());
                int iIndexOf2 = mx6Var.indexOf(((ntc) obj2).a);
                Integer numValueOf3 = iIndexOf2 >= 0 ? Integer.valueOf(iIndexOf2) : null;
                return numValueOf2.compareTo(Integer.valueOf(numValueOf3 != null ? numValueOf3.intValue() : ((k0) mx6Var).b()));
            default:
                return Integer.valueOf(((cv3) mx6Var.get(((Number) obj2).intValue())).b).compareTo(Integer.valueOf(((cv3) mx6Var.get(((Number) obj).intValue())).b));
        }
    }
}
