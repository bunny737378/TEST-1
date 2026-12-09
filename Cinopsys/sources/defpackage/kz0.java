package defpackage;

import android.content.res.Resources;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kz0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;

    public /* synthetic */ kz0(e75 e75Var, d75 d75Var, gt5 gt5Var, et5 et5Var, et5 et5Var2, int i) {
        this.q = (byte) 14;
        this.t = e75Var;
        this.u = d75Var;
        this.x = gt5Var;
        this.v = et5Var;
        this.w = et5Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v33 */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        uu5 uu5Var;
        Object acdVar;
        ?? r2;
        uu5 uu5Var2;
        byte b = this.q;
        byte b2 = 7;
        pr9 pr9Var = pr9.q;
        byte b3 = 8;
        Object obj3 = null;
        za7 za7Var = ci7.l0;
        byte b4 = 6;
        jy1 jy1Var = a13.a;
        byte b5 = 2;
        woi woiVar = woi.a;
        Object obj4 = this.x;
        Object obj5 = this.w;
        Object obj6 = this.v;
        Object obj7 = this.u;
        Object obj8 = this.t;
        byte b6 = 1;
        switch (b) {
            case 0:
                wv0 wv0Var = (wv0) obj8;
                String str = (String) obj7;
                et5 et5Var = (et5) obj6;
                et5 et5Var2 = (et5) obj5;
                et5 et5Var3 = (et5) obj4;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    uu5Var3.b0();
                } else {
                    bo2 bo2VarA = zn2.a(new ee0(10.0f, true, new ds()), xe8.G, uu5Var3, 6);
                    int iHashCode = Long.hashCode(uu5Var3.U);
                    scb scbVarM = uu5Var3.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var3, pr9Var);
                    u03.d.getClass();
                    uu5Var3.m0();
                    if (uu5Var3.T) {
                        uu5Var3.l(za7Var);
                    } else {
                        uu5Var3.w0();
                    }
                    tl8.P(akd.y, uu5Var3, bo2VarA);
                    tl8.P(akd.x, uu5Var3, scbVarM);
                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var3);
                    tl8.P(akd.w, uu5Var3, sr9VarF0);
                    u6e.a(wv0Var, str, et5Var, uu5Var3, 0);
                    if (et5Var2 != null) {
                        uu5Var3.i0(-1935328323);
                        u6e.p(ual.d0(R.string.backend_sheet_action_device_only, uu5Var3), et5Var2, ttf.f(pr9Var, 1.0f), null, 0L, uu5Var3, 384, 24);
                        uu5Var = uu5Var3;
                        uu5Var.r(false);
                    } else {
                        uu5Var = uu5Var3;
                        uu5Var.i0(-1935089034);
                        uu5Var.r(false);
                    }
                    u6e.p(ual.d0(R.string.cancel, uu5Var), et5Var3, ttf.f(pr9Var, 1.0f), null, 0L, uu5Var, 384, 24);
                    uu5Var.r(true);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                hz1.a((sr9) obj8, (fje) obj7, (xy1) obj6, (zy1) obj5, (cz2) obj4, (uu5) obj, nal.K(196609));
                break;
            case 2:
                ((Integer) obj2).getClass();
                o62.a((ze) obj8, (et5) obj6, (et5) obj5, (et5) obj4, (sr9) obj7, (uu5) obj, nal.K(1));
                break;
            case 3:
                m7a m7aVar = (m7a) obj8;
                a6a a6aVar = (a6a) obj7;
                bze bzeVar = (bze) obj6;
                owe oweVar = (owe) obj5;
                Resources resources = (Resources) obj4;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    uu5Var4.b0();
                } else {
                    boolean zI = uu5Var4.i(m7aVar);
                    Object objT = uu5Var4.T();
                    if (zI || objT == jy1Var) {
                        objT = new od2(m7aVar, (byte) 6);
                        uu5Var4.t0(objT);
                    }
                    et5 et5Var4 = (et5) objT;
                    boolean zI2 = uu5Var4.i(a6aVar) | uu5Var4.i(m7aVar);
                    Object objT2 = uu5Var4.T();
                    if (zI2 || objT2 == jy1Var) {
                        objT2 = new cd2((byte) 1, a6aVar, m7aVar);
                        uu5Var4.t0(objT2);
                    }
                    gt5 gt5Var = (gt5) objT2;
                    boolean zI3 = uu5Var4.i(m7aVar) | uu5Var4.i(bzeVar);
                    Object objT3 = uu5Var4.T();
                    if (zI3 || objT3 == jy1Var) {
                        objT3 = new zh1(m7aVar, bzeVar, (byte) 8);
                        uu5Var4.t0(objT3);
                    }
                    gt5 gt5Var2 = (gt5) objT3;
                    boolean zI4 = uu5Var4.i(m7aVar);
                    Object objT4 = uu5Var4.T();
                    if (zI4 || objT4 == jy1Var) {
                        objT4 = new gd2(m7aVar, (byte) 3);
                        uu5Var4.t0(objT4);
                    }
                    vt5 vt5Var = (vt5) objT4;
                    boolean zI5 = uu5Var4.i(m7aVar) | uu5Var4.i(bzeVar);
                    Object objT5 = uu5Var4.T();
                    if (zI5 || objT5 == jy1Var) {
                        objT5 = new nb(m7aVar, bzeVar, (byte) 15);
                        uu5Var4.t0(objT5);
                    }
                    vt5 vt5Var2 = (vt5) objT5;
                    boolean zI6 = uu5Var4.i(m7aVar);
                    Object objT6 = uu5Var4.T();
                    if (zI6 || objT6 == jy1Var) {
                        objT6 = new qd2(m7aVar, (byte) 3);
                        uu5Var4.t0(objT6);
                    }
                    gt5 gt5Var3 = (gt5) objT6;
                    boolean zI7 = uu5Var4.i(m7aVar);
                    Object objT7 = uu5Var4.T();
                    if (zI7 || objT7 == jy1Var) {
                        objT7 = new qd2(m7aVar, (byte) 4);
                        uu5Var4.t0(objT7);
                    }
                    gt5 gt5Var4 = (gt5) objT7;
                    boolean zI8 = uu5Var4.i(m7aVar);
                    Object objT8 = uu5Var4.T();
                    if (zI8 || objT8 == jy1Var) {
                        objT8 = new xc2(m7aVar, (byte) 26);
                        uu5Var4.t0(objT8);
                    }
                    ut5 ut5Var = (ut5) objT8;
                    boolean zI9 = uu5Var4.i(a6aVar) | uu5Var4.i(m7aVar);
                    Object objT9 = uu5Var4.T();
                    if (zI9 || objT9 == jy1Var) {
                        objT9 = new kd2((byte) 2, a6aVar, m7aVar);
                        uu5Var4.t0(objT9);
                    }
                    wt5 wt5Var = (wt5) objT9;
                    boolean zI10 = uu5Var4.i(m7aVar);
                    Object objT10 = uu5Var4.T();
                    if (zI10 || objT10 == jy1Var) {
                        objT10 = new qd2(m7aVar, (byte) 5);
                        uu5Var4.t0(objT10);
                    }
                    gt5 gt5Var5 = (gt5) objT10;
                    boolean zI11 = uu5Var4.i(m7aVar) | uu5Var4.i(oweVar);
                    Object objT11 = uu5Var4.T();
                    if (zI11 || objT11 == jy1Var) {
                        objT11 = new ed2(m7aVar, oweVar, b6);
                        uu5Var4.t0(objT11);
                    }
                    xt5 xt5Var = (xt5) objT11;
                    boolean zI12 = uu5Var4.i(m7aVar) | uu5Var4.i(oweVar);
                    Object objT12 = uu5Var4.T();
                    if (zI12 || objT12 == jy1Var) {
                        objT12 = new bd2(m7aVar, oweVar, b2);
                        uu5Var4.t0(objT12);
                    }
                    ut5 ut5Var2 = (ut5) objT12;
                    boolean zI13 = uu5Var4.i(m7aVar);
                    Object objT13 = uu5Var4.T();
                    if (zI13 || objT13 == jy1Var) {
                        objT13 = new xc2(m7aVar, (byte) 24);
                        uu5Var4.t0(objT13);
                    }
                    ut5 ut5Var3 = (ut5) objT13;
                    boolean zI14 = uu5Var4.i(m7aVar) | uu5Var4.i(resources) | uu5Var4.i(oweVar);
                    Object objT14 = uu5Var4.T();
                    if (zI14 || objT14 == jy1Var) {
                        objT14 = new vb((Object) m7aVar, (Object) resources, (Object) oweVar, (byte) 3);
                        uu5Var4.t0(objT14);
                    }
                    wt5 wt5Var2 = (wt5) objT14;
                    boolean zI15 = uu5Var4.i(m7aVar);
                    Object objT15 = uu5Var4.T();
                    if (zI15 || objT15 == jy1Var) {
                        objT15 = new xc2(m7aVar, (byte) 25);
                        uu5Var4.t0(objT15);
                    }
                    ut5 ut5Var4 = (ut5) objT15;
                    boolean zI16 = uu5Var4.i(m7aVar) | uu5Var4.i(bzeVar);
                    Object objT16 = uu5Var4.T();
                    if (zI16 || objT16 == jy1Var) {
                        objT16 = new bd2(m7aVar, bzeVar, b3);
                        uu5Var4.t0(objT16);
                    }
                    ut5 ut5Var5 = (ut5) objT16;
                    boolean zI17 = uu5Var4.i(m7aVar) | uu5Var4.i(resources);
                    Object objT17 = uu5Var4.T();
                    if (zI17 || objT17 == jy1Var) {
                        objT17 = new nd2(m7aVar, resources, b5);
                        uu5Var4.t0(objT17);
                    }
                    c6e.A(et5Var4, gt5Var, gt5Var2, vt5Var, vt5Var2, gt5Var3, gt5Var4, ut5Var, wt5Var, gt5Var5, xt5Var, ut5Var2, ut5Var3, wt5Var2, ut5Var4, ut5Var5, (wt5) objT17, bzeVar, uu5Var4, 0);
                }
                break;
            case 4:
                fge fgeVar = (fge) obj8;
                m7a m7aVar2 = (m7a) obj7;
                qge qgeVar = (qge) obj6;
                ige igeVar = (ige) obj5;
                kie kieVar = (kie) obj4;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!uu5Var5.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    uu5Var5.b0();
                } else {
                    boolean zI18 = uu5Var5.i(m7aVar2);
                    Object objT18 = uu5Var5.T();
                    if (zI18 || objT18 == jy1Var) {
                        objT18 = new od2(m7aVar2, (byte) 15);
                        uu5Var5.t0(objT18);
                    }
                    et5 et5Var5 = (et5) objT18;
                    String str2 = igeVar.b;
                    if (str2 != null) {
                        try {
                            acdVar = gce.valueOf(str2);
                        } catch (Throwable th) {
                            acdVar = new acd(th);
                        }
                        obj3 = (gce) (acdVar instanceof acd ? null : acdVar);
                    }
                    c6e.r(fgeVar, et5Var5, qgeVar, obj3, kieVar, null, uu5Var5, 0);
                }
                break;
            case 5:
                m7a m7aVar3 = (m7a) obj8;
                wzd wzdVar = (wzd) obj7;
                a6a a6aVar2 = (a6a) obj6;
                Resources resources2 = (Resources) obj5;
                exd exdVar = (exd) obj4;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var6.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var6.b0();
                } else {
                    boolean zI19 = uu5Var6.i(m7aVar3);
                    Object objT19 = uu5Var6.T();
                    if (zI19 || objT19 == jy1Var) {
                        objT19 = new zc2(m7aVar3, (byte) 27);
                        uu5Var6.t0(objT19);
                    }
                    et5 et5Var6 = (et5) objT19;
                    boolean zI20 = uu5Var6.i(m7aVar3);
                    Object objT20 = uu5Var6.T();
                    if (zI20 || objT20 == jy1Var) {
                        objT20 = new dd2(m7aVar3, (byte) 23);
                        uu5Var6.t0(objT20);
                    }
                    gt5 gt5Var6 = (gt5) objT20;
                    boolean zI21 = uu5Var6.i(m7aVar3) | uu5Var6.i(wzdVar);
                    Object objT21 = uu5Var6.T();
                    if (zI21 || objT21 == jy1Var) {
                        objT21 = new bd2(m7aVar3, wzdVar, b4);
                        uu5Var6.t0(objT21);
                    }
                    ut5 ut5Var6 = (ut5) objT21;
                    boolean zI22 = uu5Var6.i(m7aVar3) | uu5Var6.i(wzdVar);
                    Object objT22 = uu5Var6.T();
                    if (zI22 || objT22 == jy1Var) {
                        objT22 = new nb(m7aVar3, wzdVar, (byte) 14);
                        uu5Var6.t0(objT22);
                    }
                    vt5 vt5Var3 = (vt5) objT22;
                    boolean zI23 = uu5Var6.i(m7aVar3);
                    Object objT23 = uu5Var6.T();
                    if (zI23 || objT23 == jy1Var) {
                        objT23 = new dd2(m7aVar3, (byte) 24);
                        uu5Var6.t0(objT23);
                    }
                    gt5 gt5Var7 = (gt5) objT23;
                    boolean zI24 = uu5Var6.i(m7aVar3);
                    Object objT24 = uu5Var6.T();
                    if (zI24 || objT24 == jy1Var) {
                        objT24 = new dd2(m7aVar3, (byte) 25);
                        uu5Var6.t0(objT24);
                    }
                    gt5 gt5Var8 = (gt5) objT24;
                    boolean zI25 = uu5Var6.i(a6aVar2) | uu5Var6.i(m7aVar3);
                    Object objT25 = uu5Var6.T();
                    if (zI25 || objT25 == jy1Var) {
                        objT25 = new kd2((byte) 1, a6aVar2, m7aVar3);
                        uu5Var6.t0(objT25);
                    }
                    wt5 wt5Var3 = (wt5) objT25;
                    boolean zI26 = uu5Var6.i(m7aVar3) | uu5Var6.i(resources2);
                    Object objT26 = uu5Var6.T();
                    if (zI26 || objT26 == jy1Var) {
                        objT26 = new nd2(m7aVar3, resources2, (byte) 1);
                        uu5Var6.t0(objT26);
                    }
                    wt5 wt5Var4 = (wt5) objT26;
                    boolean zI27 = uu5Var6.i(m7aVar3) | uu5Var6.i(resources2) | uu5Var6.i(exdVar);
                    Object objT27 = uu5Var6.T();
                    if (zI27 || objT27 == jy1Var) {
                        objT27 = new vb(m7aVar3, resources2, exdVar, b5);
                        uu5Var6.t0(objT27);
                    }
                    syd.k(et5Var6, gt5Var6, ut5Var6, vt5Var3, gt5Var7, gt5Var8, wt5Var3, wt5Var4, (wt5) objT27, wzdVar, uu5Var6, 0);
                }
                break;
            case 6:
                ((Integer) obj2).getClass();
                ry1.e((v2) obj7, (br2) obj5, (wv0) obj8, (gt5) obj4, (et5) obj6, (uu5) obj, nal.K(24577));
                break;
            case 7:
                fje fjeVar = (fje) obj8;
                cr3 cr3Var = (cr3) obj7;
                cz2 cz2Var = (cz2) obj6;
                cz2 cz2Var2 = (cz2) obj5;
                cz2 cz2Var3 = (cz2) obj4;
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (!uu5Var7.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    uu5Var7.b0();
                } else {
                    gjg.a(ttf.j(ttf.o(pr9Var, 360.0f), 0.0f, 568.0f, 1), fjeVar, cr3Var.a, 0L, 0.0f, 0.0f, null, ul8.N(1782015378, new yd3(cz2Var, cz2Var2, cz2Var3, (byte) 3), uu5Var7), uu5Var7, 12582912, 104);
                }
                break;
            case 8:
                cz2 cz2Var4 = (cz2) obj8;
                cz2 cz2Var5 = (cz2) obj7;
                cz2 cz2Var6 = (cz2) obj6;
                cr3 cr3Var2 = (cr3) obj5;
                t5h t5hVar = (t5h) obj4;
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (!uu5Var8.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    uu5Var8.b0();
                } else {
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var8, 0);
                    int iHashCode2 = Long.hashCode(uu5Var8.U);
                    scb scbVarM2 = uu5Var8.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var8, sr9VarF);
                    u03.d.getClass();
                    uu5Var8.m0();
                    if (uu5Var8.T) {
                        uu5Var8.l(za7Var);
                    } else {
                        uu5Var8.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var8, bo2VarA2);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var8, scbVarM2);
                    Integer numValueOf = Integer.valueOf(iHashCode2);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var8, numValueOf);
                    tl8.K(uu5Var8);
                    e00 e00Var4 = akd.w;
                    tl8.P(e00Var4, uu5Var8, sr9VarF1);
                    de0 de0Var = cz2Var4 != null ? cz2Var5 != null ? jn4.g : jn4.a : jn4.b;
                    sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
                    xhd xhdVarA = uhd.a(de0Var, xe8.E, uu5Var8, 48);
                    int iHashCode3 = Long.hashCode(uu5Var8.U);
                    scb scbVarM3 = uu5Var8.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var8, sr9VarF2);
                    uu5Var8.m0();
                    if (uu5Var8.T) {
                        uu5Var8.l(za7Var);
                    } else {
                        uu5Var8.w0();
                    }
                    tl8.P(e00Var, uu5Var8, xhdVarA);
                    tl8.P(e00Var2, uu5Var8, scbVarM3);
                    tb2.x(iHashCode3, uu5Var8, e00Var3, uu5Var8);
                    tl8.P(e00Var4, uu5Var8, sr9VarF3);
                    if (cz2Var4 != null) {
                        uu5Var8.i0(1552443252);
                        r4h.a(t5hVar, ul8.N(-818278020, new gm(cz2Var4, (byte) 10), uu5Var8), uu5Var8, 48);
                        r2 = 0;
                        uu5Var8.r(false);
                    } else {
                        r2 = 0;
                        uu5Var8.i0(1552633530);
                        uu5Var8.r(false);
                    }
                    if (cz2Var5 == null) {
                        uu5Var8.i0(1552672465);
                    } else {
                        bvc.r(uu5Var8, -504103120, r2, cz2Var5, uu5Var8);
                    }
                    uu5Var8.r(r2);
                    uu5Var8.r(true);
                    if (cz2Var6 == null && cz2Var4 == null && cz2Var5 == null) {
                        uu5Var8.i0(555234774);
                        uu5Var8.r(r2);
                        uu5Var2 = uu5Var8;
                    } else {
                        uu5Var8.i0(555152128);
                        jz1.l(null, 0.0f, cr3Var2.x, uu5Var8, 0, 3);
                        uu5 uu5Var9 = uu5Var8;
                        uu5Var9.r(false);
                        uu5Var2 = uu5Var9;
                    }
                    uu5Var2.r(true);
                }
                break;
            case 9:
                vs3 vs3Var = (vs3) obj8;
                vv1 vv1Var = (vv1) obj7;
                lr3 lr3Var = (lr3) obj6;
                cr3 cr3Var3 = (cr3) obj5;
                ck5 ck5Var = (ck5) obj4;
                uu5 uu5Var10 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (!uu5Var10.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    uu5Var10.b0();
                } else {
                    Long lB = vs3Var.b();
                    long j = ((zv1) vs3Var.e.getValue()).e;
                    int iA = vs3Var.a();
                    boolean zG = uu5Var10.g(vs3Var);
                    Object objT28 = uu5Var10.T();
                    if (zG || objT28 == jy1Var) {
                        objT28 = new ls3(vs3Var, (byte) 1);
                        uu5Var10.t0(objT28);
                    }
                    gt5 gt5Var9 = (gt5) objT28;
                    boolean zG2 = uu5Var10.g(vs3Var);
                    Object objT29 = uu5Var10.T();
                    if (zG2 || objT29 == jy1Var) {
                        objT29 = new ls3(vs3Var, (byte) 2);
                        uu5Var10.t0(objT29);
                    }
                    us3.k(lB, j, iA, gt5Var9, (gt5) objT29, vv1Var, vs3Var.a, lr3Var, (er3) vs3Var.d.getValue(), cr3Var3, ck5Var, uu5Var10, 0);
                }
                break;
            case 10:
                ((Integer) obj2).getClass();
                sy1.m((String) obj7, (List) obj8, (et5) obj6, (gt5) obj5, (sr9) obj4, (uu5) obj, nal.K(3073));
                break;
            case 11:
                ((Integer) obj2).getClass();
                t94.b((et5) obj6, (ut5) obj8, (ut5) obj7, (wt5) obj5, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 12:
                ((Integer) obj2).getClass();
                in4.l((List) obj8, (List) obj6, (gt5) obj5, (String) obj7, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                in4.n((ArrayList) obj8, (gt5) obj6, (String) obj7, (gt5) obj5, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case 14:
                ((Integer) obj2).getClass();
                cs4.q((e75) obj8, (d75) obj7, (gt5) obj4, (et5) obj6, (et5) obj5, (uu5) obj, nal.K(1));
                break;
            case 15:
                ((Integer) obj2).getClass();
                gq4.C((n85) obj8, (gt5) obj7, (gt5) obj5, (wt5) obj4, (et5) obj6, (uu5) obj, nal.K(1));
                break;
            case 16:
                ((Integer) obj2).getClass();
                xg7.j((String) obj7, (h38) obj8, (et5) obj6, (gt5) obj4, (et5) obj5, (uu5) obj, nal.K(1));
                break;
            case 17:
                ((Integer) obj2).getClass();
                wj7.h((rke) obj8, (fz1) obj7, (rt6) obj6, (rt6) obj5, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 18:
                String str3 = (String) obj7;
                String str4 = (String) obj8;
                String str5 = (String) obj6;
                e4a e4aVar = (e4a) obj5;
                e4a e4aVar2 = (e4a) obj4;
                uu5 uu5Var11 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (!uu5Var11.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    uu5Var11.b0();
                } else {
                    boolean zBooleanValue = ((Boolean) e4aVar.getValue()).booleanValue();
                    String strG0 = xg7.G0(new String[]{str3, str4, str5}, uu5Var11);
                    boolean zG3 = uu5Var11.g(e4aVar);
                    Object objT30 = uu5Var11.T();
                    if (zG3 || objT30 == jy1Var) {
                        objT30 = new nl1(e4aVar, e4aVar2, (byte) 4);
                        uu5Var11.t0(objT30);
                    }
                    hi9.b(0, (et5) objT30, uu5Var11, strG0, zBooleanValue);
                }
                break;
            case 19:
                ((Integer) obj2).getClass();
                hi9.a((nj9) obj8, (oid) obj7, (v30) obj5, (et5) obj6, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 20:
                ((Integer) obj2).getClass();
                gk7.g((mx6) obj8, (v30) obj7, (do7) obj6, (au6) obj5, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case 21:
                ((Integer) obj2).getClass();
                xg7.p((et5) obj6, (ut5) obj8, (ut5) obj7, (wt5) obj5, (fj9) obj4, (uu5) obj, nal.K(1));
                break;
            case 22:
                ((Integer) obj2).getClass();
                uh7.q((ll8) obj8, (String) obj7, (gt5) obj5, (gt5) obj4, (et5) obj6, (uu5) obj, nal.K(1));
                break;
            case 23:
                fta ftaVar = (fta) obj8;
                ut5 ut5Var7 = (ut5) obj7;
                ut5 ut5Var8 = (ut5) obj6;
                gt5 gt5Var10 = (gt5) obj5;
                wt5 wt5Var5 = (wt5) obj4;
                uu5 uu5Var12 = (uu5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (!uu5Var12.Y(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    uu5Var12.b0();
                } else if (!ftaVar.h) {
                    uu5Var12.i0(-1995352794);
                    List list = ftaVar.s;
                    boolean zG4 = uu5Var12.g(gt5Var10);
                    Object objT31 = uu5Var12.T();
                    if (zG4 || objT31 == jy1Var) {
                        objT31 = new ve2(gt5Var10, (byte) 2);
                        uu5Var12.t0(objT31);
                    }
                    fcb.n(list, ut5Var7, ut5Var8, (vt5) objT31, wt5Var5, null, uu5Var12, 0);
                    uu5Var12.r(false);
                } else {
                    uu5Var12.i0(-1995447251);
                    lyb.i(0, uu5Var12, null);
                    uu5Var12.r(false);
                }
                break;
            case 24:
                fta ftaVar2 = (fta) obj8;
                ut5 ut5Var9 = (ut5) obj7;
                ut5 ut5Var10 = (ut5) obj6;
                e4a e4aVar3 = (e4a) obj5;
                e4a e4aVar4 = (e4a) obj4;
                uu5 uu5Var13 = (uu5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (!uu5Var13.Y(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    uu5Var13.b0();
                } else if (!ftaVar2.f) {
                    uu5Var13.i0(962984686);
                    List listQ1 = ql2.q1(ftaVar2.o, 6);
                    Object objT32 = uu5Var13.T();
                    if (objT32 == jy1Var) {
                        objT32 = new j15(e4aVar3, e4aVar4, b3);
                        uu5Var13.t0(objT32);
                    }
                    lyb.b(listQ1, ut5Var9, ut5Var10, null, (gt5) objT32, false, uu5Var13, 221184);
                    uu5Var13.r(false);
                } else {
                    uu5Var13.i0(962885486);
                    lyb.i(0, uu5Var13, null);
                    uu5Var13.r(false);
                }
                break;
            case 25:
                ((Integer) obj2).getClass();
                n7b.p((y9h) obj8, (zd9) obj7, (v2) obj5, (l8g) obj4, (et5) obj6, (uu5) obj, nal.K(1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                vbb.K((List) obj8, (qhb) obj7, (gt5) obj6, (ea6) obj5, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case 27:
                ((Integer) obj2).getClass();
                rib.a((String) obj7, (bw6) obj8, (ev6) obj5, (et5) obj6, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 28:
                sr9 sr9Var = (sr9) obj8;
                e4a e4aVar5 = (e4a) obj7;
                cz2 cz2Var7 = (cz2) obj5;
                re1 re1Var = (re1) obj4;
                et5 et5Var7 = (et5) obj6;
                uu5 uu5Var14 = (uu5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (!uu5Var14.Y(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    uu5Var14.b0();
                } else {
                    Object objT33 = uu5Var14.T();
                    if (objT33 == jy1Var) {
                        objT33 = new ixa(e4aVar5, (byte) 7);
                        uu5Var14.t0(objT33);
                    }
                    sr9 sr9VarS = ayc.S(sr9Var, (gt5) objT33);
                    wa9 wa9VarC = tn1.c(xe8.u, true);
                    int iHashCode4 = Long.hashCode(uu5Var14.U);
                    scb scbVarM4 = uu5Var14.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var14, sr9VarS);
                    u03.d.getClass();
                    uu5Var14.m0();
                    if (uu5Var14.T) {
                        uu5Var14.l(za7Var);
                    } else {
                        uu5Var14.w0();
                    }
                    tl8.P(akd.y, uu5Var14, wa9VarC);
                    tl8.P(akd.x, uu5Var14, scbVarM4);
                    tl8.P(akd.z, uu5Var14, Integer.valueOf(iHashCode4));
                    tl8.K(uu5Var14);
                    tl8.P(akd.w, uu5Var14, sr9VarF4);
                    cz2Var7.p(uu5Var14, 0);
                    re1Var.b(et5Var7, uu5Var14, 6);
                    uu5Var14.r(true);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                lyb.f((List) obj8, (ut5) obj7, (ut5) obj6, (sr9) obj5, (gt5) obj4, (uu5) obj, nal.K(221185));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ kz0(v2 v2Var, br2 br2Var, wv0 wv0Var, gt5 gt5Var, et5 et5Var, int i) {
        this.q = (byte) 6;
        this.u = v2Var;
        this.w = br2Var;
        this.t = wv0Var;
        this.x = gt5Var;
        this.v = et5Var;
    }

    public /* synthetic */ kz0(ze zeVar, et5 et5Var, et5 et5Var2, et5 et5Var3, sr9 sr9Var, int i) {
        this.q = (byte) 2;
        this.t = zeVar;
        this.v = et5Var;
        this.w = et5Var2;
        this.x = et5Var3;
        this.u = sr9Var;
    }

    public /* synthetic */ kz0(byte b, int i, et5 et5Var, Object obj, Object obj2, Object obj3, Object obj4) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.w = obj3;
        this.x = obj4;
        this.v = et5Var;
    }

    public /* synthetic */ kz0(et5 et5Var, ut5 ut5Var, ut5 ut5Var2, wt5 wt5Var, Object obj, int i, byte b) {
        this.q = b;
        this.v = et5Var;
        this.t = ut5Var;
        this.u = ut5Var2;
        this.w = wt5Var;
        this.x = obj;
    }

    public /* synthetic */ kz0(nj9 nj9Var, oid oidVar, v30 v30Var, et5 et5Var, gt5 gt5Var, int i) {
        this.q = (byte) 19;
        this.t = nj9Var;
        this.u = oidVar;
        this.w = v30Var;
        this.v = et5Var;
        this.x = gt5Var;
    }

    public /* synthetic */ kz0(sr9 sr9Var, e4a e4aVar, cz2 cz2Var, re1 re1Var, et5 et5Var) {
        this.q = (byte) 28;
        this.t = sr9Var;
        this.u = e4aVar;
        this.w = cz2Var;
        this.x = re1Var;
        this.v = et5Var;
    }

    public /* synthetic */ kz0(fge fgeVar, m7a m7aVar, qge qgeVar, ige igeVar, kie kieVar, pe8 pe8Var) {
        this.q = (byte) 4;
        this.t = fgeVar;
        this.u = m7aVar;
        this.v = qgeVar;
        this.w = igeVar;
        this.x = kieVar;
    }

    public /* synthetic */ kz0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
    }

    public /* synthetic */ kz0(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
        this.v = obj3;
        this.w = obj4;
        this.x = obj5;
    }

    public /* synthetic */ kz0(String str, bw6 bw6Var, ev6 ev6Var, et5 et5Var, gt5 gt5Var, int i) {
        this.q = (byte) 27;
        this.u = str;
        this.t = bw6Var;
        this.w = ev6Var;
        this.v = et5Var;
        this.x = gt5Var;
    }

    public /* synthetic */ kz0(String str, h38 h38Var, et5 et5Var, gt5 gt5Var, et5 et5Var2, int i) {
        this.q = (byte) 16;
        this.u = str;
        this.t = h38Var;
        this.v = et5Var;
        this.x = gt5Var;
        this.w = et5Var2;
    }

    public /* synthetic */ kz0(String str, String str2, String str3, e4a e4aVar, e4a e4aVar2) {
        this.q = (byte) 18;
        this.u = str;
        this.t = str2;
        this.v = str3;
        this.w = e4aVar;
        this.x = e4aVar2;
    }

    public /* synthetic */ kz0(String str, List list, et5 et5Var, gt5 gt5Var, sr9 sr9Var, int i) {
        this.q = (byte) 10;
        this.u = str;
        this.t = list;
        this.v = et5Var;
        this.w = gt5Var;
        this.x = sr9Var;
    }

    public /* synthetic */ kz0(ArrayList arrayList, gt5 gt5Var, String str, gt5 gt5Var2, sr9 sr9Var, int i) {
        this.q = (byte) 13;
        this.t = arrayList;
        this.v = gt5Var;
        this.u = str;
        this.w = gt5Var2;
        this.x = sr9Var;
    }

    public /* synthetic */ kz0(List list, List list2, gt5 gt5Var, String str, sr9 sr9Var, int i) {
        this.q = (byte) 12;
        this.t = list;
        this.v = list2;
        this.w = gt5Var;
        this.u = str;
        this.x = sr9Var;
    }
}
