package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hr3 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ sj5 t;
    public final /* synthetic */ cz2 u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ cz2 w;

    public /* synthetic */ hr3(sj5 sj5Var, cz2 cz2Var, boolean z, cz2 cz2Var2, byte b) {
        this.q = b;
        this.t = sj5Var;
        this.u = cz2Var;
        this.v = z;
        this.w = cz2Var2;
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
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        byte b = this.q;
        woi woiVar = woi.a;
        switch (b) {
            case 0:
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    float f = ((cf4) uu5Var.k(x57.c)).q;
                    if (Float.isNaN(f)) {
                        f = 0.0f;
                    }
                    pm.b(((cf4) zsk.x(new cf4(8.0f - (f - qr1.i())), new cf4(0.0f), new cf4(8.0f))).q, ul8.N(-1980163584, new hr3(this.t, this.u, this.v, this.w, (byte) 1), uu5Var), uu5Var, 384);
                }
                break;
            default:
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    sj5 sj5Var = this.t;
                    boolean zI = uu5Var2.i(sj5Var);
                    cz2 cz2Var = this.u;
                    boolean zG = zI | uu5Var2.g(cz2Var);
                    boolean z3 = this.v;
                    boolean zH = zG | uu5Var2.h(z3);
                    Object objT = uu5Var2.T();
                    Object obj3 = a13.a;
                    if (zH || objT == obj3) {
                        objT = new ir3(sj5Var, cz2Var, z3);
                        uu5Var2.t0(objT);
                    }
                    pr9 pr9Var = pr9.q;
                    sr9 sr9VarJ = ihk.j(pr9Var, (gt5) objT);
                    rg1 rg1Var = xe8.u;
                    wa9 wa9VarC = tn1.c(rg1Var, false);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ);
                    u03.d.getClass();
                    uu5Var2.m0();
                    boolean z4 = uu5Var2.T;
                    et5 et5Var = ci7.l0;
                    if (z4) {
                        uu5Var2.l(et5Var);
                    } else {
                        uu5Var2.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var2, wa9VarC);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var2, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var2, numValueOf);
                    tl8.K(uu5Var2);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var2, sr9VarF0);
                    this.w.p(uu5Var2, 0);
                    uu5Var2.r(true);
                    boolean zH2 = uu5Var2.h(z3) | uu5Var2.i(sj5Var);
                    Object objT2 = uu5Var2.T();
                    if (zH2 || objT2 == obj3) {
                        z = false;
                        objT2 = new jr3(z3, sj5Var, (byte) 0);
                        uu5Var2.t0(objT2);
                    } else {
                        z = false;
                    }
                    sr9 sr9VarJ2 = ihk.j(pr9Var, (gt5) objT2);
                    wa9 wa9VarC2 = tn1.c(rg1Var, z);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ2);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(et5Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, wa9VarC2);
                    tl8.P(e00Var2, uu5Var2, scbVarM2);
                    tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF1);
                    if (cz2Var == null) {
                        uu5Var2.i0(39777878);
                        z2 = false;
                    } else {
                        z2 = false;
                        uu5Var2.i0(1802398475);
                        cz2Var.p(uu5Var2, 0);
                    }
                    uu5Var2.r(z2);
                    uu5Var2.r(true);
                }
                break;
        }
        return woiVar;
    }
}
