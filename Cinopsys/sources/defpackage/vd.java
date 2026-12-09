package defpackage;

import com.cinopsys.movieshows.MainActivity;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vd implements ut5 {
    public final /* synthetic */ byte q = 7;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ boolean v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;

    public /* synthetic */ vd(eu0 eu0Var, String str, Long l, boolean z, boolean z2, et5 et5Var, int i) {
        this.w = eu0Var;
        this.x = str;
        this.y = l;
        this.t = z;
        this.v = z2;
        this.u = et5Var;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        long jC;
        long j;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        Object obj3 = this.y;
        Object obj4 = this.x;
        Object obj5 = this.u;
        Object obj6 = this.w;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                rpe.b((jw6) obj6, (String) obj4, (et5) obj5, this.t, this.v, (Integer) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 1:
                ((Integer) obj2).getClass();
                m20.n(this.t, (et5) obj5, (et5) obj6, (et5) obj4, (et5) obj3, this.v, (uu5) obj, nal.K(7));
                return woiVar;
            case 2:
                ((Integer) obj2).getClass();
                cz1.k((yth) obj6, this.t, (String) obj4, (w2j) obj5, (gt5) obj3, this.v, (uu5) obj, nal.K(1));
                return woiVar;
            case 3:
                ((Integer) obj2).getClass();
                in4.h((String) obj4, this.t, (gt5) obj6, (sr9) obj5, (String) obj3, this.v, (uu5) obj, nal.K(1));
                return woiVar;
            case 4:
                ((Integer) obj2).getClass();
                sj6.o((ma4) obj6, (la4) obj4, (et5) obj5, (et5) obj3, this.t, this.v, (uu5) obj, nal.K(3457));
                return woiVar;
            case 5:
                MainActivity mainActivity = (MainActivity) obj6;
                m7a m7aVar = (m7a) obj4;
                e4a e4aVar = (e4a) obj5;
                e4a e4aVar2 = (e4a) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                int i = MainActivity.M0;
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                    wa9 wa9VarC = tn1.c(xe8.B, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarD);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, wa9VarC);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    boolean z = ((Boolean) e4aVar.getValue()).booleanValue() && ((Boolean) e4aVar2.getValue()).booleanValue();
                    boolean z2 = this.t || mainActivity.H0.h() > 0;
                    boolean zI = uu5Var.i(mainActivity) | uu5Var.i(m7aVar);
                    Object objT = uu5Var.T();
                    jy1 jy1Var = a13.a;
                    if (zI || objT == jy1Var) {
                        objT = new ik5(mainActivity, m7aVar, (byte) 25);
                        uu5Var.t0(objT);
                    }
                    et5 et5Var = (et5) objT;
                    mgg mggVar = mainActivity.j0;
                    if (mggVar == null) {
                        e77.X("supportPromptManager");
                        throw null;
                    }
                    boolean zI2 = uu5Var.i(mggVar);
                    Object objT2 = uu5Var.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new ut7(0, mggVar, mgg.class, "onSupportPromptDismissed", "onSupportPromptDismissed()V", 0, (byte) 3);
                        uu5Var.t0(objT2);
                    }
                    lch.c(z, z2, this.v, et5Var, (et5) ((fu5) objT2), null, uu5Var, 0);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 6:
                ((Integer) obj2).getClass();
                xg7.D((vjh) obj6, (v2) obj4, this.t, (id9) obj3, this.v, (et5) obj5, (uu5) obj, nal.K(196609));
                return woiVar;
            case 7:
                ((Integer) obj2).getClass();
                a7e.g0((boe) obj6, this.t, this.v, (ea6) obj4, (sr9) obj5, (gt5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 8:
                ((Integer) obj2).getClass();
                z6e.s((k9c) obj6, this.t, this.v, (et5) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 9:
                ((Integer) obj2).getClass();
                h6e.R((eu0) obj6, (String) obj4, (Long) obj3, this.t, this.v, (et5) obj5, (uu5) obj, nal.K(1));
                return woiVar;
            case 10:
                ((Integer) obj2).getClass();
                rqh.a((String) obj4, (euh) obj6, this.t, this.v, (et5) obj5, (sr9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            default:
                jw6 jw6Var = (jw6) obj6;
                et5 et5Var2 = (et5) obj5;
                String str = (String) obj4;
                String str2 = (String) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                    return woiVar;
                }
                sr9 sr9VarF1 = leg.F0(ttf.f(pr9Var, 1.0f), 16.0f);
                xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var2, 54);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF1);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                e00 e00Var = akd.y;
                tl8.P(e00Var, uu5Var2, xhdVarA);
                e00 e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var2, scbVarM2);
                Integer numValueOf = Integer.valueOf(iHashCode2);
                e00 e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var2, numValueOf);
                tl8.K(uu5Var2);
                e00 e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var2, sr9VarF2);
                sr9 sr9VarP = ttf.p(pr9Var, 24.0f);
                boolean z3 = this.t;
                if (z3) {
                    uu5Var2.i0(-1412234730);
                    jC = akd.n(uu5Var2).a;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1412154285);
                    jC = wl2.c(0.7f, akd.n(uu5Var2).q);
                    uu5Var2.r(false);
                }
                rs6.a(jw6Var, null, sr9VarP, jC, uu5Var2, 48, 0);
                xj7 xj7Var = new xj7(1.0f, true);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                int iHashCode3 = Long.hashCode(uu5Var2.U);
                scb scbVarM3 = uu5Var2.m();
                sr9 sr9VarF3 = v7h.f0(uu5Var2, xj7Var);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, bo2VarA);
                tl8.P(e00Var2, uu5Var2, scbVarM3);
                tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF3);
                t5h t5hVar = akd.o(uu5Var2).j;
                po5 po5Var = this.v ? po5.z : po5.y;
                if (z3) {
                    uu5Var2.i0(1374099392);
                    j = akd.n(uu5Var2).a;
                } else {
                    uu5Var2.i0(1374100642);
                    j = akd.n(uu5Var2).q;
                }
                uu5Var2.r(false);
                r4h.b(str, null, j, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var2, 0, 0, 131002);
                r4h.b(str2, null, wl2.c(0.6f, akd.n(uu5Var2).q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).l, uu5Var2, 0, 0, 131066);
                uu5Var2.r(true);
                long j2 = akd.n(uu5Var2).a;
                long jC2 = wl2.c(0.4f, akd.n(uu5Var2).q);
                ned nedVar = in2.u;
                long jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
                long jE2 = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar);
                cn2 cn2Var = ((pl8) uu5Var2.k(sl8.a)).a;
                ypc ypcVar = cn2Var.m0;
                if (ypcVar == null) {
                    ypc ypcVar2 = new ypc(dn2.d(cn2Var, 25), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 17)), wl2.c(0.38f, dn2.d(cn2Var, 17)));
                    cn2Var.m0 = ypcVar2;
                    ypcVar = ypcVar2;
                }
                long j3 = j2 != 16 ? j2 : ypcVar.a;
                if (jC2 == 16) {
                    jC2 = ypcVar.b;
                }
                long j4 = jC2;
                if (jE == 16) {
                    jE = ypcVar.c;
                }
                long j5 = jE;
                if (jE2 == 16) {
                    jE2 = ypcVar.d;
                }
                aab.y(z3, et5Var2, null, false, new ypc(j3, j4, j5, jE2), uu5Var2, 0, 44);
                uu5Var2.r(true);
                return woiVar;
        }
    }

    public /* synthetic */ vd(ma4 ma4Var, la4 la4Var, et5 et5Var, et5 et5Var2, boolean z, boolean z2, int i) {
        this.w = ma4Var;
        this.x = la4Var;
        this.u = et5Var;
        this.y = et5Var2;
        this.t = z;
        this.v = z2;
    }

    public /* synthetic */ vd(jw6 jw6Var, String str, et5 et5Var, boolean z, boolean z2, Integer num, int i) {
        this.w = jw6Var;
        this.x = str;
        this.u = et5Var;
        this.t = z;
        this.v = z2;
        this.y = num;
    }

    public /* synthetic */ vd(jw6 jw6Var, boolean z, et5 et5Var, boolean z2, String str, String str2) {
        this.w = jw6Var;
        this.t = z;
        this.u = et5Var;
        this.v = z2;
        this.x = str;
        this.y = str2;
    }

    public /* synthetic */ vd(k9c k9cVar, boolean z, boolean z2, et5 et5Var, et5 et5Var2, sr9 sr9Var, int i) {
        this.w = k9cVar;
        this.t = z;
        this.v = z2;
        this.u = et5Var;
        this.x = et5Var2;
        this.y = sr9Var;
    }

    public /* synthetic */ vd(boe boeVar, boolean z, boolean z2, ea6 ea6Var, sr9 sr9Var, gt5 gt5Var, int i) {
        this.w = boeVar;
        this.t = z;
        this.v = z2;
        this.x = ea6Var;
        this.u = sr9Var;
        this.y = gt5Var;
    }

    public /* synthetic */ vd(vjh vjhVar, v2 v2Var, boolean z, id9 id9Var, boolean z2, et5 et5Var, int i) {
        this.w = vjhVar;
        this.x = v2Var;
        this.t = z;
        this.y = id9Var;
        this.v = z2;
        this.u = et5Var;
    }

    public /* synthetic */ vd(yth ythVar, boolean z, String str, w2j w2jVar, gt5 gt5Var, boolean z2, int i) {
        this.w = ythVar;
        this.t = z;
        this.x = str;
        this.u = w2jVar;
        this.y = gt5Var;
        this.v = z2;
    }

    public /* synthetic */ vd(String str, euh euhVar, boolean z, boolean z2, et5 et5Var, sr9 sr9Var, int i) {
        this.x = str;
        this.w = euhVar;
        this.t = z;
        this.v = z2;
        this.u = et5Var;
        this.y = sr9Var;
    }

    public /* synthetic */ vd(String str, boolean z, gt5 gt5Var, sr9 sr9Var, String str2, boolean z2, int i) {
        this.x = str;
        this.t = z;
        this.w = gt5Var;
        this.u = sr9Var;
        this.y = str2;
        this.v = z2;
    }

    public /* synthetic */ vd(boolean z, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, boolean z2, int i) {
        this.t = z;
        this.u = et5Var;
        this.w = et5Var2;
        this.x = et5Var3;
        this.y = et5Var4;
        this.v = z2;
    }

    public /* synthetic */ vd(boolean z, MainActivity mainActivity, boolean z2, m7a m7aVar, e4a e4aVar, e4a e4aVar2) {
        this.t = z;
        this.w = mainActivity;
        this.v = z2;
        this.x = m7aVar;
        this.u = e4aVar;
        this.y = e4aVar2;
    }
}
