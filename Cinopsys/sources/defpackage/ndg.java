package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ndg extends wr9 {
    public final gf4 q;

    public ndg(gf4 gf4Var) {
        this.q = gf4Var;
    }

    @Override // defpackage.wr9
    public final rr9 b() {
        return new odg(h8e.c, this.q);
    }

    @Override // defpackage.wr9
    public final void d(rr9 rr9Var) {
        odg odgVar = (odg) rr9Var;
        mw mwVar = h8e.c;
        if (!e77.i(odgVar.H, mwVar)) {
            odgVar.H = mwVar;
            if (odgVar.I) {
                odgVar.v1();
            }
        }
        odgVar.G = this.q;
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
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ndg)) {
            return false;
        }
        ndg ndgVar = (ndg) obj;
        mw mwVar = h8e.c;
        return mwVar.equals(mwVar) && e77.i(this.q, ndgVar.q);
    }

    public final int hashCode() {
        return (((1022 * 31) + 1237) * 31) + (this.q == null ? 0 : 905970895);
    }

    public final String toString() {
        return "StylusHoverIconModifierElement(icon=" + h8e.c + ", overrideDescendants=false, touchBoundsExpansion=" + this.q + ")";
    }
}
