package defpackage;

import android.content.Context;
import android.util.Log;
import com.cinopsys.movieshows.MainActivity;
import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yd3 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ yd3(et5 et5Var, cz2 cz2Var, e4a e4aVar) {
        this.q = (byte) 16;
        this.v = et5Var;
        this.t = cz2Var;
        this.u = e4aVar;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        byte b = this.q;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.u;
        Object obj5 = this.t;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                yy1.E((rd3) obj5, (gt5) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 1:
                String str = (String) obj5;
                Context context = (Context) obj4;
                nj3 nj3Var = (nj3) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var.b0();
                } else if (str == null || str.length() == 0) {
                    uu5Var.i0(-968793757);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-969142600);
                    hv6 hv6Var = new hv6(context);
                    hv6Var.c = str;
                    qgl.a(hv6Var.a(), nj3Var.c, ttf.d(pr9Var, 1.0f), s73.a, uu5Var, 1573248, 1976);
                    uu5Var.r(false);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                hz1.n((dw6) obj5, (et5) obj3, (gt5) obj4, (uu5) obj, nal.K(49));
                break;
            case 3:
                cz2 cz2Var = (cz2) obj5;
                cz2 cz2Var2 = (cz2) obj4;
                cz2 cz2Var3 = (cz2) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var2.b0();
                } else {
                    bo2 bo2VarA = zn2.a(jn4.g, xe8.G, uu5Var2, 6);
                    int iHashCode = Long.hashCode(uu5Var2.U);
                    scb scbVarM = uu5Var2.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
                    u03.d.getClass();
                    uu5Var2.m0();
                    boolean z = uu5Var2.T;
                    za7 za7Var = ci7.l0;
                    if (z) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var2, bo2VarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var2, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var2, numValueOf);
                    tl8.K(uu5Var2);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var2, sr9VarF0);
                    sj5 sj5Var = (sj5) uu5Var2.k(x13.f);
                    boolean z2 = uu5Var2.k(x13.j) == eh7.t;
                    do2 do2Var = do2.a;
                    sr9 sr9VarB = do2Var.b(1.0f, pr9Var, false);
                    rg1 rg1Var = xe8.u;
                    wa9 wa9VarC = tn1.c(rg1Var, false);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarB);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, wa9VarC);
                    tl8.P(e00Var2, uu5Var2, scbVarM2);
                    tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF1);
                    cz2Var.g(do2Var, uu5Var2, 6);
                    uu5Var2.r(true);
                    sr9 sr9VarE0 = leg.E0(do2Var.a(pr9Var, xe8.I), kr3.a);
                    wa9 wa9VarC2 = tn1.c(rg1Var, false);
                    int iHashCode3 = Long.hashCode(uu5Var2.U);
                    scb scbVarM3 = uu5Var2.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarE0);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var, uu5Var2, wa9VarC2);
                    tl8.P(e00Var2, uu5Var2, scbVarM3);
                    tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                    tl8.P(e00Var4, uu5Var2, sr9VarF2);
                    fcb.m(dn2.e(25, uu5Var2), wki.a(9, uu5Var2), ul8.N(-1103927529, new hr3(sj5Var, cz2Var2, z2, cz2Var3, (byte) 0), uu5Var2), uu5Var2, 384);
                    uu5Var2.r(true);
                    uu5Var2.r(true);
                }
                break;
            case 4:
                vs3 vs3Var = (vs3) obj5;
                lr3 lr3Var = (lr3) obj4;
                cr3 cr3Var = (cr3) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    gr3.a.a(vs3Var.b(), vs3Var.a(), lr3Var, leg.E0(pr9Var, us3.c), cr3Var.c, uu5Var3, 199680);
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                c44.d((yj2) obj5, (e4a) obj4, (b4b) obj3, (uu5) obj, nal.K(433));
                break;
            case 6:
                ((Integer) obj2).getClass();
                c44.k((y9h) obj5, (zd9) obj4, (do7) obj3, (uu5) obj, nal.K(1));
                break;
            case 7:
                ((Integer) obj2).getClass();
                c44.c((do7) obj5, (yj2) obj4, (e4a) obj3, (uu5) obj, nal.K(385));
                break;
            case 8:
                ((Integer) obj2).getClass();
                c44.j((z9h) obj5, (qx3) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                hz1.m((String) obj5, (ev6) obj4, (et5) obj3, (uu5) obj, nal.K(385));
                break;
            case 10:
                ((Integer) obj2).getClass();
                in4.c(nal.K(385), (cz2) obj3, (uu5) obj, (sr9) obj4, (String) obj5);
                break;
            case 11:
                ((Integer) obj2).getClass();
                qw4.g((String) obj5, (lqd) obj4, (cz2) obj3, (uu5) obj, nal.K(385));
                break;
            case 12:
                ujc ujcVar = (ujc) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                ujcVar.getClass();
                Log.e("[Purchases] - ERROR", "Legacy event flush error: " + ujcVar + '.');
                vz4.a((vz4) obj5, new w10(zBooleanValue, (gy0) obj4, (List) obj3, (byte) 2));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                ick.p((jqf) obj5, (gt5) obj4, (et5) obj3, (uu5) obj, nal.K(385));
                break;
            case 14:
                ((Integer) obj2).getClass();
                ick.k((ma4) obj5, (gt5) obj4, (et5) obj3, (uu5) obj, nal.K(385));
                break;
            case 15:
                ((Integer) obj2).getClass();
                ick.j((la4) obj5, (gt5) obj4, (et5) obj3, (uu5) obj, nal.K(385));
                break;
            case 16:
                et5 et5Var = (et5) obj3;
                cz2 cz2Var4 = (cz2) obj5;
                e4a e4aVar = (e4a) obj4;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    a7e.e0(ual.d0(R.string.followed_people_title, uu5Var4), et5Var, uu5Var4, 0);
                    if (((vm5) e4aVar.getValue()).b && !((vm5) e4aVar.getValue()).a.isEmpty()) {
                        bvc.r(uu5Var4, -1023347894, 6, cz2Var4, uu5Var4);
                        bvc.s(pr9Var, 12.0f, uu5Var4, false);
                    } else {
                        uu5Var4.i0(-1023236418);
                        uu5Var4.r(false);
                    }
                }
                break;
            case 17:
                ((Integer) obj2).getClass();
                gq4.D((n85) obj5, (gt5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 18:
                ((Integer) obj2).getClass();
                lt4.k((ejh) obj5, (dw6) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 19:
                ((Integer) obj2).getClass();
                zr4.n((epa) obj5, (et5) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                lt4.p((lke) obj5, (fz1) obj4, (ike) obj3, (uu5) obj, nal.K(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                k2a.b((bu7) obj5, (et5) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                hw7.d((String) obj5, (k3b) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                break;
            case 23:
                ((Integer) obj2).getClass();
                uh7.a((j38) obj5, (et5) obj3, (sr9) obj4, (uu5) obj, nal.K(385));
                break;
            case 24:
                hx4 hx4Var = (hx4) obj3;
                Integer num = (Integer) obj;
                num.getClass();
                ((Integer) obj2).getClass();
                ((d28) obj5).q(kx7.a);
                ((vt5) obj4).g(hx4Var.a, Integer.valueOf(hx4Var.c), num);
                break;
            case 25:
                ((Integer) obj2).getClass();
                a18.C((mx6) obj5, (gt5) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                xg7.k((n58) obj5, (et5) obj3, (sr9) obj4, (uu5) obj, nal.K(433));
                break;
            case 27:
                ((Integer) obj2).getClass();
                yg7.h((ka4) obj5, (et5) obj3, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case 28:
                ti8 ti8Var = (ti8) obj5;
                MainActivity mainActivity = (MainActivity) obj4;
                e4a e4aVar2 = (e4a) obj3;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                int i = MainActivity.M0;
                if (!uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var5.b0();
                } else {
                    boolean zBooleanValue2 = ((Boolean) e4aVar2.getValue()).booleanValue();
                    boolean zI = uu5Var5.i(ti8Var);
                    Object objT = uu5Var5.T();
                    jy1 jy1Var = a13.a;
                    if (zI || objT == jy1Var) {
                        objT = new ik5(ti8Var, e4aVar2, (byte) 22);
                        uu5Var5.t0(objT);
                    }
                    et5 et5Var2 = (et5) objT;
                    boolean zI2 = uu5Var5.i(mainActivity);
                    Object objT2 = uu5Var5.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new ik5(mainActivity, e4aVar2, (byte) 23);
                        uu5Var5.t0(objT2);
                    }
                    sy1.a(0, et5Var2, (et5) objT2, uu5Var5, zBooleanValue2);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                uh7.o((String) obj5, (String) obj4, (sr9) obj3, (uu5) obj, nal.K(3457));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ yd3(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }

    public /* synthetic */ yd3(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
    }

    public /* synthetic */ yd3(Object obj, Object obj2, Object obj3, boolean z, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.v = obj2;
        this.u = obj3;
    }
}
