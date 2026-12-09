package defpackage;

import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f7e implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ f7e(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        int i;
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        Object obj3 = this.t;
        switch (b) {
            case 0:
                ((jmb) obj).a();
                ((n1d) obj3).q = ((rma) obj2).a;
                return woiVar;
            case 1:
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                for (wma wmaVar : ((p2f) obj3).b) {
                    wmaVar.a.i(obj, Boolean.valueOf(zBooleanValue != e77.i(wmaVar.a.q.get(obj), Boolean.TRUE)));
                }
                return woiVar;
            case 2:
                ((Integer) obj2).getClass();
                z6e.r((kxf) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 3:
                jxf jxfVar = (jxf) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    dq4.a(null, new ee0(8.0f, true, new ds()), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(-297726187, new old(jxfVar, (byte) 7), uu5Var), uu5Var, 1573296, 57);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 4:
                wxf wxfVar = (wxf) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    r4h.b(((zxf) wxfVar).a.a, null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var2, 0, 0, 262142);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 5:
                ((Integer) obj2).getClass();
                h6e.O((vx5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 6:
                zd9 zd9Var = (zd9) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    zd9Var.getClass();
                    int iOrdinal = zd9Var.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.filter_all;
                    } else if (iOrdinal == 1) {
                        i = R.string.movies;
                    } else {
                        if (iOrdinal != 2) {
                            qp3.c();
                            return null;
                        }
                        i = R.string.shows;
                    }
                    r4h.b(ual.d0(i, uu5Var3), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var3, 0, 0, 262142);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 7:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                charSequence.getClass();
                int iV0 = xcg.V0(charSequence, (char[]) obj3, iIntValue4, false);
                if (iV0 >= 0) {
                    return new k3b(Integer.valueOf(iV0), 1);
                }
                return null;
            case 8:
                ((Integer) obj2).getClass();
                qkg.g((rkg) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 9:
                ((vmg) obj3).l(new ctg(cng.C, (nlg) null, (String) null, ((Integer) obj).intValue(), ((Integer) obj2).intValue(), (String) null, 102));
                return woiVar;
            case 10:
                ((Integer) obj2).getClass();
                ((z4h) obj3).a(nal.K(9), (uu5) obj);
                return woiVar;
            case 11:
                lke lkeVar = (lke) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    g9h.g(lkeVar, uu5Var4, 0);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 12:
                cn2 cn2Var = (cn2) obj3;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    rs6.a(cz1.f0(), ual.d0(R.string.close, uu5Var5), ttf.p(pr9Var, 16.0f), cn2Var.s, uu5Var5, 384, 0);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                rqh.i((yth) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 14:
                rah rahVar = (rah) obj3;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    wa9 wa9VarC = tn1.c(xe8.y, false);
                    int iHashCode = Long.hashCode(uu5Var6.U);
                    scb scbVarM = uu5Var6.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var6, sr9VarF);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(ci7.l0);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(akd.y, uu5Var6, wa9VarC);
                    tl8.P(akd.x, uu5Var6, scbVarM);
                    tl8.P(akd.z, uu5Var6, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var6);
                    tl8.P(akd.w, uu5Var6, sr9VarF0);
                    oah.j(rahVar, null, null, 0, uu5Var6, 0);
                    uu5Var6.r(true);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            default:
                ((Integer) obj2).getClass();
                xuh.g((a58) obj3, (uu5) obj, nal.K(1));
                return woiVar;
        }
    }

    public /* synthetic */ f7e(Object obj, int i, byte b) {
        this.q = b;
        this.t = obj;
    }
}
