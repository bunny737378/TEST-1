package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class sg0 implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ cz2 v;
    public final /* synthetic */ boolean w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ sg0(b7a b7aVar, boolean z, boolean z2, id5 id5Var, cz2 cz2Var, boolean z3, cz2 cz2Var2) {
        this.x = b7aVar;
        this.t = z;
        this.u = z2;
        this.y = id5Var;
        this.v = cz2Var;
        this.w = z3;
        this.z = cz2Var2;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.z;
        Object obj4 = this.y;
        Object obj5 = this.x;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                o7g.p(this.t, this.u, this.w, (et5) obj5, (sr9) obj4, (String) obj3, this.v, (uu5) obj, nal.K(1572865));
                break;
            default:
                b7a b7aVar = (b7a) obj5;
                id5 id5Var = (id5) obj4;
                cz2 cz2Var = (cz2) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    boolean z = this.t;
                    zz zzVarA = lsf.a(this.u ? z ? b7aVar.a : b7aVar.d : b7aVar.f, id5Var, null, uu5Var, 0, 12);
                    sr9 sr9VarA = pr9.q;
                    if (this.v == null || !(this.w || z)) {
                        uu5Var.i0(453016797);
                    } else {
                        uu5Var.i0(453015884);
                        Object objT = uu5Var.T();
                        if (objT == a13.a) {
                            objT = new c7a((byte) 1);
                            uu5Var.t0(objT);
                        }
                        sr9VarA = a8e.a(sr9VarA, (gt5) objT);
                    }
                    uu5Var.r(false);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarA);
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
                    zk4 zk4Var = a73.a;
                    wl2 wl2Var = (wl2) zzVarA.getValue();
                    long j = wl2Var.a;
                    ick.c(zk4Var.a(wl2Var), cz2Var, uu5Var, 8);
                    uu5Var.r(true);
                }
                break;
        }
        return woiVar;
    }

    public /* synthetic */ sg0(boolean z, boolean z2, boolean z3, et5 et5Var, sr9 sr9Var, String str, cz2 cz2Var, int i) {
        this.t = z;
        this.u = z2;
        this.w = z3;
        this.x = et5Var;
        this.y = sr9Var;
        this.z = str;
        this.v = cz2Var;
    }
}
