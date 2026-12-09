package defpackage;

import android.graphics.Bitmap;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ixe implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ ixe(byte b, gt5 gt5Var, Object obj) {
        this.q = b;
        this.u = obj;
        this.t = gt5Var;
    }

    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        uu5 uu5Var;
        int i;
        uu5 uu5Var2;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        boolean z = true;
        woi woiVar = woi.a;
        Object obj4 = this.u;
        Object obj5 = this.t;
        switch (b) {
            case 0:
                String str = (String) obj;
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                str.getClass();
                ((gt5) obj5).j(new wue(((d0e) obj4).a, str, zBooleanValue));
                return woiVar;
            case 1:
                yd9 yd9Var = (yd9) obj4;
                gt5 gt5Var = (gt5) obj5;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                    boolean zG = uu5Var3.g(gt5Var);
                    Object objT = uu5Var3.T();
                    if (zG || objT == jy1Var) {
                        objT = new fxe(gt5Var, (byte) 20);
                        uu5Var3.t0(objT);
                    }
                    dr4.k(yd9Var, (et5) objT, null, uu5Var3, 0);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 2:
                iwf iwfVar = (iwf) obj5;
                et5 et5Var = (et5) obj4;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (!uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    uu5Var4.b0();
                    return woiVar;
                }
                pr9 pr9Var2 = pr9.q;
                sr9 sr9VarJ0 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var2, 1.0f), bf3.a0(uu5Var4), true), 16.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var4, 0);
                int iHashCode = Long.hashCode(uu5Var4.U);
                scb scbVarM = uu5Var4.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarJ0);
                u03.d.getClass();
                uu5Var4.m0();
                if (uu5Var4.T) {
                    uu5Var4.l(za7Var);
                } else {
                    uu5Var4.w0();
                }
                e00 e00Var = akd.y;
                tl8.P(e00Var, uu5Var4, bo2VarA);
                e00 e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var4, scbVarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                e00 e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var4, numValueOf);
                tl8.K(uu5Var4);
                e00 e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var4, sr9VarF0);
                String str2 = iwfVar.b;
                zk4 zk4Var = sl8.a;
                r4h.b(str2, leg.J0(pr9Var2, 0.0f, 0.0f, 0.0f, 16.0f, 7), 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var4.k(zk4Var)).b.h, uu5Var4, 1572912, 0, 131004);
                sr9 sr9VarH0 = leg.H0(ayc.q(ttf.f(pr9Var2, 1.0f), false, null, null, et5Var, 15), 0.0f, 16.0f, 1);
                xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var4, 48);
                int iHashCode2 = Long.hashCode(uu5Var4.U);
                scb scbVarM2 = uu5Var4.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var4, sr9VarH0);
                uu5Var4.m0();
                if (uu5Var4.T) {
                    uu5Var4.l(za7Var);
                } else {
                    uu5Var4.w0();
                }
                tl8.P(e00Var, uu5Var4, xhdVarA);
                tl8.P(e00Var2, uu5Var4, scbVarM2);
                tb2.x(iHashCode2, uu5Var4, e00Var3, uu5Var4);
                tl8.P(e00Var4, uu5Var4, sr9VarF1);
                rs6.a(hz1.b0(), null, ttf.p(pr9Var2, 24.0f), ((pl8) uu5Var4.k(zk4Var)).a.w, uu5Var4, 48, 0);
                ayc.k(uu5Var4, ttf.t(pr9Var2, 16.0f));
                r4h.b(ual.d0(R.string.delete_list, uu5Var4), null, ((pl8) uu5Var4.k(zk4Var)).a.w, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var4.k(zk4Var)).b.j, uu5Var4, 0, 0, 131066);
                uu5Var4.r(true);
                uu5Var4.r(true);
                return woiVar;
            case 3:
                t8g t8gVar = (t8g) obj5;
                String str3 = (String) obj4;
                ao1 ao1Var = (ao1) obj;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ao1Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= uu5Var5.g(ao1Var) ? 4 : 2;
                }
                if (uu5Var5.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    float fC = (ao1Var.c() / 2.0f) + 0.0f;
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var5, 48);
                    int iHashCode3 = Long.hashCode(uu5Var5.U);
                    scb scbVarM3 = uu5Var5.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var5, sr9VarF);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(akd.y, uu5Var5, xhdVarA2);
                    tl8.P(akd.x, uu5Var5, scbVarM3);
                    tl8.P(akd.z, uu5Var5, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var5);
                    tl8.P(akd.w, uu5Var5, sr9VarF2);
                    sr9 sr9VarP = ttf.p(pr9Var, 9.0f);
                    long j = t8gVar.e;
                    jhd jhdVar = khd.a;
                    tn1.a(0, uu5Var5, ual.d(sr9VarP, 2.0f, j, jhdVar));
                    h6e.S(t8gVar, uu5Var5, 6);
                    if (str3 != null) {
                        uu5Var5.i0(-1199652315);
                        zk4 zk4Var2 = sl8.a;
                        r4h.b(str3, leg.H0(ttf.v(pr9Var, 0.0f, fC, 1), 8.0f, 0.0f, 2), ((pl8) uu5Var5.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, t5h.a(((pl8) uu5Var5.k(zk4Var2)).b.o, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777211), uu5Var5, 0, 0, 130040);
                        uu5Var = uu5Var5;
                        h6e.S(t8gVar, uu5Var, 6);
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var5;
                        uu5Var.i0(-1199168932);
                        uu5Var.r(false);
                    }
                    tn1.a(0, uu5Var, v76.w(ttf.p(pr9Var, 9.0f), t8gVar.f, jhdVar));
                    uu5Var.r(true);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 4:
                deb debVar = (deb) obj4;
                gt5 gt5Var2 = (gt5) obj5;
                uu5 uu5Var6 = (uu5) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var6.Y(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    for (v9g v9gVar : v9g.y) {
                        v9gVar.getClass();
                        int iOrdinal = v9gVar.ordinal();
                        if (iOrdinal == 0) {
                            i = R.string.watched;
                        } else if (iOrdinal == 1) {
                            i = R.string.watching;
                        } else if (iOrdinal == 2) {
                            i = R.string.watchlist;
                        } else if (iOrdinal == 3) {
                            i = R.string.collected;
                        } else {
                            if (iOrdinal != 4) {
                                qp3.c();
                                return null;
                            }
                            i = R.string.favourite;
                        }
                        String strD0 = ual.d0(i, uu5Var6);
                        boolean zContains = debVar.contains(v9gVar);
                        boolean zG2 = uu5Var6.g(gt5Var2) | uu5Var6.e(v9gVar.ordinal());
                        Object objT2 = uu5Var6.T();
                        if (zG2 || objT2 == jy1Var) {
                            objT2 = new ghe((Object) gt5Var2, (Object) v9gVar, (byte) 19);
                            uu5Var6.t0(objT2);
                        }
                        p7e.c(strD0, zContains, (et5) objT2, null, null, uu5Var6, 0, 24);
                    }
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 5:
                oz ozVar = (oz) obj5;
                pp5 pp5Var = (pp5) obj4;
                ujc ujcVar = (ujc) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                JSONObject jSONObject = (JSONObject) obj3;
                jSONObject.getClass();
                if (ujcVar != null) {
                    if (200 > iIntValue5 || (iIntValue5 >= 400 && (iIntValue5 >= 500 || iIntValue5 == 404))) {
                        z = false;
                    }
                    pp5Var.g(ujcVar, Boolean.valueOf(z), ujcVar.q == wjc.InvalidSubscriberAttributesError ? k2g.F(jSONObject) : mp4.q);
                } else {
                    ozVar.b();
                }
                return woiVar;
            case 6:
                String str4 = (String) obj5;
                Integer num = (Integer) obj4;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var7.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    r4h.b(str4, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var7.k(sl8.a)).b.i, uu5Var7, 1572864, 0, 131006);
                    if (num == null || num.intValue() <= 0) {
                        uu5Var7.i0(-2055563359);
                        uu5Var7.r(false);
                    } else {
                        uu5Var7.i0(-2055694055);
                        mhg.s(0, uu5Var7, null, ual.e0(R.string.support_sheet_subscribe_save, new Object[]{num}, uu5Var7));
                        uu5Var7.r(false);
                    }
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 7:
                fk9 fk9Var = (fk9) obj5;
                c3a c3aVar = (c3a) obj4;
                uu5 uu5Var8 = (uu5) obj2;
                ((Integer) obj3).getClass();
                uu5Var8.i0(-102778667);
                Object objT3 = uu5Var8.T();
                if (objT3 == jy1Var) {
                    objT3 = jn4.B(uu5Var8);
                    uu5Var8.t0(objT3);
                }
                hc3 hc3Var = (hc3) objT3;
                Object objT4 = uu5Var8.T();
                if (objT4 == jy1Var) {
                    objT4 = tl8.B(null);
                    uu5Var8.t0(objT4);
                }
                e4a e4aVar = (e4a) objT4;
                e4a e4aVarN = tl8.N(fk9Var, uu5Var8);
                boolean zG3 = uu5Var8.g(c3aVar);
                Object objT5 = uu5Var8.T();
                if (zG3 || objT5 == jy1Var) {
                    objT5 = new hyd((Object) e4aVar, (Object) c3aVar, (byte) 26);
                    uu5Var8.t0(objT5);
                }
                jn4.c(c3aVar, (gt5) objT5, uu5Var8);
                boolean zI = uu5Var8.i(hc3Var) | uu5Var8.g(c3aVar) | uu5Var8.g(e4aVarN);
                Object objT6 = uu5Var8.T();
                if (zI || objT6 == jy1Var) {
                    objT6 = new mk0(hc3Var, e4aVar, c3aVar, e4aVarN);
                    uu5Var8.t0(objT6);
                }
                sr9 sr9VarB = rjg.b(pr9Var, c3aVar, (PointerInputEventHandler) objT6);
                uu5Var8.r(false);
                return sr9VarB;
            case 8:
                et5 et5Var2 = (et5) obj5;
                e4a e4aVar2 = (e4a) obj4;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var9.Y(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    cz2 cz2Var = d77.q0;
                    boolean zG4 = uu5Var9.g(et5Var2);
                    Object objT7 = uu5Var9.T();
                    if (zG4 || objT7 == jy1Var) {
                        objT7 = new pui(et5Var2, e4aVar2, (byte) 0);
                        uu5Var9.t0(objT7);
                    }
                    o7g.o(cz2Var, (et5) objT7, null, null, null, false, null, null, uu5Var9, 6, 508);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 9:
                vs3 vs3Var = (vs3) obj5;
                cr3 cr3Var = (cr3) obj4;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((do2) obj).getClass();
                if (uu5Var10.Y(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    us3.b(vs3Var, null, null, cr3Var, null, null, false, null, uu5Var10, 0);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            default:
                Bitmap bitmap = (Bitmap) obj5;
                cz2 cz2Var2 = (cz2) obj4;
                zhd zhdVar = (zhd) obj;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                zhdVar.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= (iIntValue9 & 8) == 0 ? uu5Var11.g(zhdVar) : uu5Var11.i(zhdVar) ? 4 : 2;
                }
                if (uu5Var11.Y(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    tx5 tx5Var = tx5.a;
                    vx5 vx5VarT = cz1.T(a7e.d1(tx5Var, 56.0f, 84.0f), 6.0f);
                    if (bitmap != null) {
                        uu5Var11.i0(-935129547);
                        lt4.i(new ui1(bitmap), null, vx5VarT, 0, null, uu5Var11, 48, 16);
                        uu5Var2 = uu5Var11;
                        uu5Var2.r(false);
                    } else {
                        uu5Var2 = uu5Var11;
                        uu5Var2.i0(-934995596);
                        k2g.k(vx5VarT.d(new b21(new mf5(-59341548789170176L))), null, ihk.Y, uu5Var2, 384, 2);
                        uu5Var2.r(false);
                    }
                    h6e.O(a7e.i1(tx5Var, 10.0f), uu5Var2, 0);
                    cz2Var2.g(zhdVar, uu5Var2, Integer.valueOf(iIntValue9 & 14));
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ ixe(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
