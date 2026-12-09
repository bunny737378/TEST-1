package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f0g implements ut5 {
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ float t;
    public final /* synthetic */ boolean u;
    public final /* synthetic */ et5 v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ f0g(kv2 kv2Var, float f, boolean z, et5 et5Var, t8g t8gVar, int i) {
        this.w = kv2Var;
        this.t = f;
        this.u = z;
        this.v = et5Var;
        this.x = t8gVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        woi woiVar = woi.a;
        Object obj3 = this.x;
        Object obj4 = this.w;
        switch (b) {
            case 0:
                cz2 cz2Var = (cz2) obj4;
                String str = (String) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else {
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(ci7.l0);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, bo2VarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    float f = this.t;
                    boolean z = this.u;
                    cz2 cz2VarN = ul8.N(-564616602, new sfb(f, str, z), uu5Var);
                    cz2 cz2VarN2 = ul8.N(-680934040, new im(f, this.v), uu5Var);
                    s1b s1bVar = nqh.a;
                    v60.b(cz2VarN, null, cz2VarN2, null, 0.0f, null, m26.l(nqh.a(((pl8) uu5Var.k(sl8.a)).a.n, uu5Var, 62), uu5Var), null, uu5Var, 390, 442);
                    if (z) {
                        bvc.r(uu5Var, -1200166101, 6, cz2Var, uu5Var);
                    } else {
                        uu5Var.i0(1449565184);
                    }
                    uu5Var.r(false);
                    uu5Var.r(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                s6e.p((kv2) obj4, this.t, this.u, this.v, (t8g) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ f0g(boolean z, cz2 cz2Var, String str, float f, et5 et5Var) {
        this.u = z;
        this.w = cz2Var;
        this.x = str;
        this.t = f;
        this.v = et5Var;
    }
}
