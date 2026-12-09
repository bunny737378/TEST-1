package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f10 implements fje {
    public final /* synthetic */ h10 a;

    public f10(h10 h10Var) {
        this.a = h10Var;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0042  */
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
    @Override // defpackage.fje
    public final uua a(long j, eh7 eh7Var, w04 w04Var) {
        Object obj;
        h10 h10Var = this.a;
        float fFloatValue = ((Number) h10Var.d.d()).floatValue();
        jhd jhdVar = h10Var.f;
        if (fFloatValue != h10Var.e || jhdVar == null) {
            jhd jhdVar2 = h10Var.b;
            jhd jhdVar3 = h10Var.c;
            if (e77.i(jhdVar2, jhdVar3)) {
                obj = jhdVar2;
                if (fFloatValue >= 0.5f) {
                    obj = jhdVar3;
                }
            } else {
                Object objC = jhdVar2 != null ? jhdVar2.c(fFloatValue, jhdVar3) : null;
                if (objC == null && jhdVar3 != null) {
                    objC = jhdVar3.c(1.0f - fFloatValue, jhdVar2);
                }
                if (objC == null) {
                    obj = jhdVar2;
                    if (fFloatValue >= 0.5f) {
                        obj = jhdVar3;
                    }
                } else {
                    obj = objC;
                }
            }
            obj.getClass();
            jhdVar = (jhd) obj;
            h10Var.e = fFloatValue;
            h10Var.f = jhdVar;
        }
        return jhdVar.a(j, eh7Var, w04Var);
    }
}
