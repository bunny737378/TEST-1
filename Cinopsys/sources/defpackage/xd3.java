package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xd3 implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ mx6 t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ xd3(gt5 gt5Var, mx6 mx6Var) {
        this.q = (byte) 2;
        this.u = gt5Var;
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
    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        woi woiVar = woi.a;
        mx6 mx6Var = this.t;
        gt5 gt5Var = this.u;
        switch (b) {
            case 0:
                nk7 nk7Var = (nk7) obj;
                nk7Var.getClass();
                nk7Var.t0(((k0) mx6Var).b(), new g6(new v52((byte) 22), mx6Var, (byte) 17), null, new h6(mx6Var, (byte) 14), new cz2(-1117249557, true, new u21(mx6Var, gt5Var, (byte) 1)));
                break;
            case 1:
                mn7 mn7Var = (mn7) obj;
                mn7Var.getClass();
                mn7Var.u0(((k0) mx6Var).b(), new gl5(new rw7((byte) 2), mx6Var, (byte) 14), new h6(mx6Var, (byte) 25), new cz2(802480018, true, new u21(mx6Var, gt5Var, (byte) 4)));
                break;
            default:
                gt5Var.j(mx6Var.get(((Integer) obj).intValue()));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ xd3(mx6 mx6Var, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = mx6Var;
        this.u = gt5Var;
    }
}
