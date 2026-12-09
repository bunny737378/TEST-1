package defpackage;

/* JADX INFO: loaded from: classes2.dex */
final class zsf extends wr9 {
    public final id5 q;

    public zsf(id5 id5Var) {
        this.q = id5Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new ctf(this.q);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        ((ctf) rr9Var).G = this.q;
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
        if (!(obj instanceof zsf) || !e77.i(((zsf) obj).q, this.q)) {
            return false;
        }
        rg1 rg1Var = xe8.u;
        return rg1Var.equals(rg1Var);
    }

    public final int hashCode() {
        return ((((-1082130432) * 31) - 1082130432) + (this.q.hashCode() * 31)) * 31;
    }
}
