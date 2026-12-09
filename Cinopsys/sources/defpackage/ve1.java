package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ve1 implements ut5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ Object D;
    public final /* synthetic */ Object E;
    public final /* synthetic */ Object F;
    public final /* synthetic */ Object G;
    public final /* synthetic */ Object H;
    public final /* synthetic */ byte q = 0;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ ve1(c3a c3aVar, f2h f2hVar, t5h t5hVar, w4h w4hVar, boolean z, f3h f3hVar, egi egiVar, s3h s3hVar, xo1 xo1Var, boolean z2, lqd lqdVar, dsa dsaVar, wph wphVar, tjb tjbVar, xd7 xd7Var) {
        this.v = c3aVar;
        this.w = f2hVar;
        this.x = t5hVar;
        this.y = w4hVar;
        this.t = z;
        this.z = f3hVar;
        this.A = egiVar;
        this.B = s3hVar;
        this.C = xo1Var;
        this.u = z2;
        this.D = lqdVar;
        this.E = dsaVar;
        this.F = wphVar;
        this.G = tjbVar;
        this.H = xd7Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.H;
        Object obj4 = this.G;
        Object obj5 = this.F;
        Object obj6 = this.E;
        Object obj7 = this.D;
        Object obj8 = this.C;
        Object obj9 = this.B;
        Object obj10 = this.A;
        Object obj11 = this.z;
        Object obj12 = this.y;
        Object obj13 = this.x;
        Object obj14 = this.w;
        Object obj15 = this.v;
        switch (b) {
            case 0:
                c3a c3aVar = (c3a) obj15;
                f2h f2hVar = (f2h) obj14;
                t5h t5hVar = (t5h) obj13;
                w4h w4hVar = (w4h) obj12;
                f3h f3hVar = (f3h) obj11;
                egi egiVar = (egi) obj10;
                s3h s3hVar = (s3h) obj9;
                xo1 xo1Var = (xo1) obj8;
                lqd lqdVar = (lqd) obj7;
                dsa dsaVar = (dsa) obj6;
                wph wphVar = (wph) obj5;
                tjb tjbVar = (tjb) obj4;
                xd7 xd7Var = (xd7) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    e4a e4aVarZ = zr4.z(c3aVar, uu5Var, 0);
                    Object objT = uu5Var.T();
                    jy1 jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = tl8.B(Boolean.FALSE);
                        uu5Var.t0(objT);
                    }
                    e4a e4aVar = (e4a) objT;
                    boolean zG = uu5Var.g(c3aVar);
                    Object objT2 = uu5Var.T();
                    if (zG || objT2 == jy1Var) {
                        objT2 = new lf4(c3aVar, e4aVar, null, (byte) 0);
                        uu5Var.t0(objT2);
                    }
                    jn4.h((ut5) objT2, uu5Var, c3aVar);
                    c9k c9kVar = (c9k) uu5Var.k(x13.q);
                    boolean zG2 = uu5Var.g(c3aVar) | uu5Var.g(c9kVar);
                    Object objT3 = uu5Var.T();
                    if (zG2 || objT3 == jy1Var) {
                        objT3 = gzf.a(new e5(c9kVar, e4aVarZ, (byte) 24));
                        uu5Var.t0(objT3);
                    }
                    d5g d5gVar = (d5g) objT3;
                    ((Boolean) e4aVarZ.getValue()).getClass();
                    int i = f2hVar instanceof e2h ? Integer.MAX_VALUE : 1;
                    v76.j0(1, i);
                    boolean z = this.t;
                    sr9 sr9VarH = dtk.h(new v3h(t5hVar, 1, i, z, z, w4hVar));
                    boolean zBooleanValue = ((Boolean) d5gVar.getValue()).booleanValue();
                    boolean zBooleanValue2 = ((Boolean) e4aVar.getValue()).booleanValue();
                    boolean z2 = f3hVar == f3h.t;
                    boolean z3 = this.u;
                    sr9 sr9VarK = sr9VarH.K(new t0h(zBooleanValue, zBooleanValue2, z2, w4hVar, egiVar, s3hVar, xo1Var, z3, lqdVar, dsaVar, wphVar, tjbVar));
                    wa9 wa9VarC = tn1.c(xe8.u, true);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    tn1.a(0, uu5Var, new z3h(w4hVar, egiVar, t5hVar, z, xd7Var));
                    if (z3 && ((Boolean) d5gVar.getValue()).booleanValue() && ((Boolean) s3hVar.k.getValue()).booleanValue()) {
                        uu5Var.i0(-810643092);
                        dbg.v(s3hVar, uu5Var, 8);
                        uu5Var.i0(-810515961);
                        dbg.u(s3hVar, uu5Var, 8);
                        uu5Var.r(false);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-810379778);
                        uu5Var.r(false);
                    }
                    uu5Var.r(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                c6e.g((cte) obj15, this.t, (Double) obj14, (Integer) obj13, (tdb) obj12, (Double) obj11, (Integer) obj10, (tdb) obj9, (Double) obj8, (Double) obj7, (Integer) obj6, (Integer) obj5, this.u, (Integer) obj4, (wv0) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ ve1(cte cteVar, boolean z, Double d, Integer num, tdb tdbVar, Double d2, Integer num2, tdb tdbVar2, Double d3, Double d4, Integer num3, Integer num4, boolean z2, Integer num5, wv0 wv0Var, int i) {
        this.v = cteVar;
        this.t = z;
        this.w = d;
        this.x = num;
        this.y = tdbVar;
        this.z = d2;
        this.A = num2;
        this.B = tdbVar2;
        this.C = d3;
        this.D = d4;
        this.E = num3;
        this.F = num4;
        this.u = z2;
        this.G = num5;
        this.H = wv0Var;
    }
}
