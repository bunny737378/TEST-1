package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d40 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ int t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ d40(lke lkeVar, d17 d17Var, int i, int i2) {
        this.q = (byte) 26;
        this.u = lkeVar;
        this.v = d17Var;
        this.t = i;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        jy1 jy1Var = a13.a;
        woi woiVar = woi.a;
        int i = this.t;
        Object obj3 = this.v;
        Object obj4 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                e40.a((b40) obj4, (List) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((fj1) obj4).a((ued) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 2:
                wt5 wt5Var = (wt5) obj4;
                m1d m1dVar = (m1d) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    wt5Var.n(Integer.valueOf(i), Integer.valueOf(m1dVar.q), uu5Var, 0);
                } else {
                    uu5Var.b0();
                }
                break;
            case 3:
                cz2 cz2Var = (cz2) obj4;
                v3g v3gVar = (v3g) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    cz2Var.n(Integer.valueOf(i), v3gVar, uu5Var2, 0);
                } else {
                    uu5Var2.b0();
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                cz1.J((List) obj3, i, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                aj2.b((ued) obj4, (String) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                hz1.u((btg) obj4, (sr9) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 7:
                ((Integer) obj2).intValue();
                yy1.z((String) obj4, (gt5) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 8:
                ((Integer) obj2).intValue();
                yy1.B((r58) obj4, (gt5) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 9:
                gt5 gt5Var = (gt5) obj4;
                sr9 sr9Var = (sr9) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else if (i == 0) {
                    uu5Var3.i0(-101251783);
                    jw6 jw6VarB = lt4.l;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("Filled.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        q6b q6bVar = new q6b();
                        q6bVar.j(3.0f, 17.25f);
                        q6bVar.n(21.0f);
                        q6bVar.g(3.75f);
                        q6bVar.h(17.81f, 9.94f);
                        bvc.t(q6bVar, -3.75f, -3.75f, 3.0f, 17.25f);
                        q6bVar.j(20.71f, 7.04f);
                        q6bVar.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                        q6bVar.i(-2.34f, -2.34f);
                        q6bVar.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                        q6bVar.i(-1.83f, 1.83f);
                        tb2.B(q6bVar, 3.75f, 3.75f, 1.83f, -1.83f);
                        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        lt4.l = jw6VarB;
                    }
                    jw6 jw6Var = jw6VarB;
                    String strA = bv3.A(R.string.m3c_date_picker_switch_to_input_mode, uu5Var3);
                    boolean zG = uu5Var3.g(gt5Var);
                    Object objT = uu5Var3.T();
                    if (zG || objT == jy1Var) {
                        objT = new hu2(gt5Var, (byte) 1);
                        uu5Var3.t0(objT);
                    }
                    us3.h((et5) objT, jw6Var, strA, sr9Var, false, uu5Var3, 0, 16);
                    uu5Var3.r(false);
                } else {
                    uu5Var3.i0(-100953904);
                    jw6 jw6VarB2 = lt4.m;
                    if (jw6VarB2 == null) {
                        iw6 iw6Var2 = new iw6("Filled.DateRange", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 224);
                        h1g h1gVar2 = new h1g(-72057594037927936L);
                        q6b q6bVar2 = new q6b();
                        q6bVar2.j(9.0f, 11.0f);
                        q6bVar2.h(7.0f, 11.0f);
                        q6bVar2.o(2.0f);
                        q6bVar2.g(2.0f);
                        q6bVar2.o(-2.0f);
                        q6bVar2.c();
                        q6bVar2.j(13.0f, 11.0f);
                        q6bVar2.g(-2.0f);
                        q6bVar2.o(2.0f);
                        q6bVar2.g(2.0f);
                        q6bVar2.o(-2.0f);
                        q6bVar2.c();
                        cg5.B(q6bVar2, 17.0f, 11.0f, -2.0f, 2.0f);
                        q6bVar2.g(2.0f);
                        q6bVar2.o(-2.0f);
                        q6bVar2.c();
                        q6bVar2.j(19.0f, 4.0f);
                        q6bVar2.g(-1.0f);
                        q6bVar2.h(18.0f, 2.0f);
                        q6bVar2.g(-2.0f);
                        q6bVar2.o(2.0f);
                        q6bVar2.h(8.0f, 4.0f);
                        q6bVar2.h(8.0f, 2.0f);
                        q6bVar2.h(6.0f, 2.0f);
                        q6bVar2.o(2.0f);
                        q6bVar2.h(5.0f, 4.0f);
                        q6bVar2.e(-1.11f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
                        q6bVar2.h(3.0f, 20.0f);
                        q6bVar2.e(0.0f, 1.1f, 0.89f, 2.0f, 2.0f, 2.0f);
                        q6bVar2.g(14.0f);
                        q6bVar2.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                        q6bVar2.h(21.0f, 6.0f);
                        q6bVar2.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                        lra.y(q6bVar2, 19.0f, 20.0f, 5.0f, 20.0f);
                        tb2.C(q6bVar2, 5.0f, 9.0f, 14.0f, 11.0f);
                        iw6.a(iw6Var2, q6bVar2.a, 0, h1gVar2);
                        jw6VarB2 = iw6Var2.b();
                        lt4.m = jw6VarB2;
                    }
                    jw6 jw6Var2 = jw6VarB2;
                    String strA2 = bv3.A(R.string.m3c_date_picker_switch_to_calendar_mode, uu5Var3);
                    boolean zG2 = uu5Var3.g(gt5Var);
                    Object objT2 = uu5Var3.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new hu2(gt5Var, (byte) 2);
                        uu5Var3.t0(objT2);
                    }
                    us3.h((et5) objT2, jw6Var2, strA2, sr9Var, false, uu5Var3, 0, 16);
                    uu5Var3.r(false);
                }
                break;
            case 10:
                s1b s1bVar = (s1b) obj4;
                cz2 cz2Var2 = (cz2) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    for (int i2 = 0; i2 < i; i2++) {
                        sr9 sr9VarE0 = leg.E0(pr9.q, s1bVar);
                        wa9 wa9VarC = tn1.c(xe8.u, false);
                        int iHashCode = Long.hashCode(uu5Var4.U);
                        scb scbVarM = uu5Var4.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarE0);
                        u03.d.getClass();
                        uu5Var4.m0();
                        if (uu5Var4.T) {
                            uu5Var4.l(ci7.l0);
                        } else {
                            uu5Var4.w0();
                        }
                        tl8.P(akd.y, uu5Var4, wa9VarC);
                        tl8.P(akd.x, uu5Var4, scbVarM);
                        tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var4);
                        tl8.P(akd.w, uu5Var4, sr9VarF0);
                        cz2Var2.g(Integer.valueOf(i2), uu5Var4, 0);
                        uu5Var4.r(true);
                    }
                } else {
                    uu5Var4.b0();
                }
                break;
            case 11:
                fz1 fz1Var = (fz1) obj4;
                ike ikeVar = (ike) obj3;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    int i3 = 0;
                    while (i3 < i) {
                        lt4.r((rt6) ql2.N0(i3, fz1Var.f), (String) ql2.N0(i3, ikeVar.d), i3 == 0, uu5Var5, 0);
                        i3++;
                    }
                } else {
                    uu5Var5.b0();
                }
                break;
            case 12:
                ((Integer) obj2).getClass();
                ((nn7) obj4).d(i, obj3, (uu5) obj, nal.K(1));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                ((po7) obj4).d(i, obj3, (uu5) obj, nal.K(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                uh7.x((yhd) obj4, (String) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                vbb.S((teb) obj4, (sr9) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                h9c.K((w48) obj4, (gt5) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                mbc.a(i, (mzf) obj4, (lqd) obj3, (uu5) obj, nal.K(49));
                break;
            case 18:
                ((Integer) obj2).getClass();
                q7b.j((Double) obj4, (et5) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                dbb.q((oke) obj4, (d17) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 20:
                omd omdVar = (omd) obj4;
                xld xldVar = (xld) obj3;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    String strD0 = ual.d0(R.string.calendar_filter_year, uu5Var6);
                    Object objT3 = uu5Var6.T();
                    if (objT3 == jy1Var) {
                        List list = zwf.a;
                        objT3 = zwf.c(i);
                        uu5Var6.t0(objT3);
                    }
                    List list2 = (List) objT3;
                    Integer num = omdVar.e;
                    Integer num2 = omdVar.f;
                    List list3 = zwf.a;
                    int i4 = i + 10;
                    boolean zI = uu5Var6.i(xldVar);
                    Object objT4 = uu5Var6.T();
                    if (zI || objT4 == jy1Var) {
                        eb1 eb1Var = new eb1(2, xldVar, xld.class, "setYears", "setYears(Ljava/lang/Integer;Ljava/lang/Integer;)V", 0, (byte) 21);
                        uu5Var6.t0(eb1Var);
                        objT4 = eb1Var;
                    }
                    gq4.w(strD0, list2, num, num2, 1900, i4, (ut5) ((fu5) objT4), uu5Var6, 24576);
                } else {
                    uu5Var6.b0();
                }
                break;
            case 21:
                ((Integer) obj2).getClass();
                syd.A((tdb) obj4, i, (gt5) obj3, (uu5) obj, nal.K(1));
                break;
            case 22:
                ((Integer) obj2).intValue();
                q6e.k((kie) obj4, (et5) obj3, (uu5) obj, nal.K(i | 1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                h6e.P(i, (t8g) obj4, (k9g) obj3, (uu5) obj, nal.K(1));
                break;
            case 24:
                ((Integer) obj2).getClass();
                z6e.H((mx6) obj4, i, (t8g) obj3, (uu5) obj, nal.K(1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                qkg.i((kie) obj4, (cyf) obj3, (uu5) obj, nal.K(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                g9h.c((lke) obj4, (d17) obj3, i, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ d40(int i, Object obj, Object obj2, int i2, byte b) {
        this.q = b;
        this.t = i;
        this.u = obj;
        this.v = obj2;
    }

    public /* synthetic */ d40(int i, Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = i;
        this.u = obj;
        this.v = obj2;
    }

    public /* synthetic */ d40(Object obj, int i, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
        this.v = obj2;
    }

    public /* synthetic */ d40(Object obj, int i, Object obj2, int i2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = i;
        this.v = obj2;
    }

    public /* synthetic */ d40(Object obj, Object obj2, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = i;
    }

    public /* synthetic */ d40(List list, int i, gt5 gt5Var, int i2) {
        this.q = (byte) 4;
        this.v = list;
        this.t = i;
        this.u = gt5Var;
    }
}
