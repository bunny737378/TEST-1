package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l08 implements et5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ e4a t;
    public final /* synthetic */ fj3 u;

    public /* synthetic */ l08(fj3 fj3Var, e4a e4aVar, byte b) {
        this.q = b;
        this.u = fj3Var;
        this.t = e4aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [ja3] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v7 */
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
    @Override // defpackage.et5
    public final Object b() {
        String str;
        String str2;
        Integer numC;
        String str3;
        Double d;
        byte b = this.q;
        nj3 nj3Var = 0;
        nj3Var = 0;
        woi woiVar = woi.a;
        e4a e4aVar = this.t;
        fj3 fj3Var = this.u;
        switch (b) {
            case 0:
                e28 e28Var = ((d18) e4aVar.getValue()).a;
                if (e28Var != null && (str = e28Var.a) != null) {
                    i53.A(e9e.r(fj3Var), null, null, new bj3(fj3Var, str, nj3Var, (byte) 2), 3);
                }
                break;
            case 1:
                e28 e28Var2 = ((d18) e4aVar.getValue()).a;
                if (e28Var2 != null && (str2 = e28Var2.a) != null) {
                    i53.A(e9e.r(fj3Var), null, null, new bj3(fj3Var, str2, nj3Var, (byte) 1), 3);
                }
                break;
            case 2:
                bgb bgbVar = (bgb) e4aVar.getValue();
                teb tebVar = bgbVar.c;
                if (tebVar != null && (numC = dbb.C(tebVar)) != null) {
                    String strValueOf = String.valueOf(numC.intValue());
                    String str4 = tebVar.b;
                    String str5 = tebVar.k;
                    teb tebVar2 = bgbVar.c;
                    String strG = tebVar2 != null ? dbb.G(tebVar2) : null;
                    Integer numO = dbb.O(tebVar);
                    String strF = dbb.F(tebVar);
                    String strM = dbb.M(tebVar);
                    strValueOf.getClass();
                    str4.getClass();
                    nj3Var = new nj3(r48.w, strValueOf, str4, strG, str5, null, null, null, strF, numO, strM, null, null, null, null, null, null, null, 260320);
                }
                if (nj3Var != 0) {
                    fj3Var.o(nj3Var);
                }
                break;
            case 3:
                e4aVar.setValue(Boolean.FALSE);
                fj3Var.f();
                break;
            case 4:
                e4aVar.setValue(Boolean.FALSE);
                fj3Var.f();
                break;
            default:
                tyd tydVar = (tyd) e4aVar.getValue();
                String str6 = tydVar.C;
                if (str6 != null) {
                    int i = tydVar.c;
                    sud sudVar = tydVar.g;
                    String strC = sudVar != null ? sudVar.c : null;
                    String str7 = tydVar.b;
                    String str8 = tydVar.j;
                    Integer num = tydVar.k0;
                    String str9 = tydVar.n;
                    if (sudVar != null) {
                        str3 = sudVar.d;
                        d = sudVar.j;
                    } else {
                        str3 = null;
                        d = null;
                    }
                    Integer num2 = tydVar.l;
                    str7.getClass();
                    if (strC == null) {
                        strC = bjb.C(i, "Season ");
                    }
                    fj3Var.o(new nj3(r48.u, str6, strC, str8, str9, str3, d, null, null, num, null, null, Integer.valueOf(i), null, str7, num, str8, num2, 11648));
                } else {
                    vc7 vc7Var = ef8.b;
                    leg.X0("SeasonDetail", null, "Add-to-list tapped without seasonBackendId (backend=" + tydVar.t0 + ")", false);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ l08(e4a e4aVar, fj3 fj3Var, byte b) {
        this.q = b;
        this.t = e4aVar;
        this.u = fj3Var;
    }
}
