package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class nd9 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public /* synthetic */ nd9(et5 et5Var, sr9 sr9Var, cz2 cz2Var, int i) {
        this.q = (byte) 9;
        this.v = et5Var;
        this.t = sr9Var;
        this.u = cz2Var;
    }

    /* JADX WARN: Code duplicated, block: B:182:0x073f  */
    /* JADX WARN: Code duplicated, block: B:209:0x0788  */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        Double d;
        Double d2;
        Double d3;
        Double d4;
        boolean z;
        s25 s25Var;
        s25 s25Var2;
        boolean z2;
        byte b = this.q;
        wne wneVar = null;
        za7 za7Var = ci7.l0;
        jy1 jy1Var = a13.a;
        pr9 pr9Var = pr9.q;
        boolean z3 = false;
        boolean z4 = true;
        woi woiVar = woi.a;
        Object obj3 = this.v;
        Object obj4 = this.t;
        Object obj5 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                wj7.a((ce9) obj5, (et5) obj3, (sr9) obj4, (uu5) obj, nal.K(385));
                break;
            case 1:
                ((Integer) obj2).getClass();
                hi9.e((ne6) obj5, (sr9) obj4, (cz2) obj3, (uu5) obj, nal.K(385));
                break;
            case 2:
                ((Integer) obj2).getClass();
                xg7.L((qj9) obj5, (v30) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            case 3:
                sr9 sr9Var = (sr9) obj4;
                lqd lqdVar = (lqd) obj5;
                cz2 cz2Var = (cz2) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    sr9 sr9VarC0 = bf3.c0(lyb.z(leg.H0(sr9Var, 0.0f, 8.0f, 1), y67.t), lqdVar, true);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarC0);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(akd.y, uu5Var, bo2VarA);
                    tl8.P(akd.x, uu5Var, scbVarM);
                    tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var);
                    tl8.P(akd.w, uu5Var, sr9VarF0);
                    cz2Var.g(do2.a, uu5Var, 6);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                break;
            case 4:
                ((Integer) obj2).getClass();
                xg7.u((lke) obj5, (fz1) obj3, (jke) obj4, (uu5) obj, nal.K(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                xg7.x((v82) obj5, (nv9) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 6:
                ut5 ut5Var = (ut5) obj5;
                nv9 nv9Var = (nv9) obj3;
                e4a e4aVar = (e4a) obj4;
                String str = (String) obj;
                String str2 = (String) obj2;
                nz9 nz9Var = (nz9) e4aVar.getValue();
                z1d z1dVar = aoe.a;
                nz9Var.getClass();
                nv9 nv9Var2 = nz9Var.d;
                if (nv9Var2 != null) {
                    s25 s25Var3 = nv9Var2.y;
                    String str3 = nv9Var2.b;
                    sdh sdhVar = new sdh(nv9Var2.c);
                    String str4 = nz9Var.R;
                    ea8 ea8VarA = str4 != null ? aoe.a(str4) : null;
                    Integer num = nz9Var.L;
                    Double dValueOf = nz9Var.M;
                    if (dValueOf != null) {
                        d = dValueOf;
                    } else if (num != null) {
                        dValueOf = Double.valueOf(num.intValue());
                        d = dValueOf;
                    } else {
                        d = null;
                    }
                    String str5 = nv9Var2.d;
                    if (nv9Var2 == null) {
                        d2 = null;
                    } else {
                        Double d5 = nv9Var2.w;
                        if (d5 == null) {
                            s25 s25Var4 = nv9Var2.y;
                            if (s25Var4 != null) {
                                d5 = s25Var4.a;
                            } else {
                                d2 = null;
                            }
                        }
                        d2 = d5;
                    }
                    Integer num2 = (nv9Var2 == null || (s25Var2 = nv9Var2.y) == null) ? null : s25Var2.c;
                    Integer num3 = (nv9Var2 == null || (s25Var = nv9Var2.y) == null) ? null : s25Var.b;
                    Double d6 = s25Var3 != null ? s25Var3.e : null;
                    Double d7 = nv9Var2.x;
                    if (d7 != null) {
                        d3 = d7;
                    } else if (s25Var3 != null) {
                        d7 = s25Var3.j;
                        d3 = d7;
                    } else {
                        d3 = null;
                    }
                    wv0 wv0Var = nz9Var.f;
                    Double d8 = nv9Var2.g;
                    if (d8 != null) {
                        double dDoubleValue = d8.doubleValue();
                        if (wv0Var != wv0.v || dDoubleValue <= 0.0d) {
                            d4 = null;
                        } else {
                            d4 = d8;
                        }
                    } else {
                        d4 = null;
                    }
                    List listB = aoe.b(d2, num2, num3, d6, d3, d4, s25Var3 != null ? s25Var3.d : null);
                    if (str == null) {
                        str = nv9Var2.e;
                    }
                    String str6 = str;
                    if (str2 == null) {
                        str2 = (String) ql2.M0(nv9Var2.f);
                        z = false;
                    } else {
                        z = true;
                    }
                    wneVar = new wne(new edh(sdhVar, str3, ea8VarA, null, d, str5, listB, str6, str2, z, 8424), new zne("movie", nv9Var2.a, (Integer) null, (Integer) null, gk7.B(nv9Var2), gk7.s(nv9Var2), 12));
                }
                String str7 = bne.a;
                ut5Var.p(wneVar, bne.c(((nz9) e4aVar.getValue()).f, true, nv9Var.b, nv9Var.c, gk7.A(nv9Var), nv9Var.a, nv9Var.u != null, gk7.B(nv9Var)));
                break;
            case 7:
                ((Integer) obj2).getClass();
                b5a.b((et5) obj3, (gt5) obj5, (f5a) obj4, (uu5) obj, nal.K(1));
                break;
            case 8:
                zz zzVar = (zz) obj5;
                b7a b7aVar = (b7a) obj3;
                fje fjeVar = (fje) obj4;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    sr9 sr9VarM = f81.m(pr9Var, "indicator");
                    boolean zG = uu5Var2.g(zzVar);
                    Object objT = uu5Var2.T();
                    if (zG || objT == jy1Var) {
                        objT = new cb(zzVar, (byte) 17);
                        uu5Var2.t0(objT);
                    }
                    tn1.a(0, uu5Var2, v76.w(ick.Z(sr9VarM, (gt5) objT), b7aVar.c, fjeVar));
                } else {
                    uu5Var2.b0();
                }
                break;
            case 9:
                ((Integer) obj2).getClass();
                uh7.C((et5) obj3, (sr9) obj4, (cz2) obj5, (uu5) obj, nal.K(385));
                break;
            case 10:
                ((Integer) obj2).getClass();
                xg7.R((List) obj5, (Integer) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 11:
                ((Integer) obj2).getClass();
                yfa.c((et5) obj3, (gt5) obj5, (ega) obj4, (uu5) obj, nal.K(1));
                break;
            case 12:
                ypa ypaVar = (ypa) obj5;
                String str8 = (String) obj3;
                wt5 wt5Var = (wt5) obj4;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    k2a.n(ypaVar, str8, wt5Var, true, uu5Var3, 3072, 0);
                } else {
                    uu5Var3.b0();
                }
                break;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                k2a.a((Set) obj5, (Set) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 14:
                fta ftaVar = (fta) obj5;
                vt5 vt5Var = (vt5) obj3;
                String str9 = (String) obj4;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var4.b0();
                } else if (ftaVar.e) {
                    uu5Var4.i0(2014463370);
                    lyb.g(0, uu5Var4, null);
                    uu5Var4.r(false);
                } else {
                    uu5Var4.i0(2014549984);
                    List listQ1 = ql2.q1(ftaVar.w, 5);
                    tdb tdbVar = ftaVar.y;
                    boolean zG2 = uu5Var4.g(vt5Var) | uu5Var4.g(str9);
                    Object objT2 = uu5Var4.T();
                    if (zG2 || objT2 == jy1Var) {
                        objT2 = new fu6(vt5Var, str9, (byte) 28);
                        uu5Var4.t0(objT2);
                    }
                    lyb.k(listQ1, tdbVar, (gt5) objT2, null, uu5Var4, 0);
                    uu5Var4.r(false);
                }
                break;
            case 15:
                fta ftaVar2 = (fta) obj5;
                et5 et5Var = (et5) obj3;
                et5 et5Var2 = (et5) obj4;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    as4.h(ftaVar2.A, et5Var, et5Var2, null, false, uu5Var5, 0, 24);
                } else {
                    uu5Var5.b0();
                }
                break;
            case 16:
                ((Integer) obj2).getClass();
                vbb.t((String) obj5, (et5) obj3, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case 17:
                b4b b4bVar = (b4b) obj5;
                e4a e4aVar2 = (e4a) obj3;
                e4a e4aVar3 = (e4a) obj4;
                rma rmaVar = (rma) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                int i = rib.b;
                if (b4bVar.h() != 0.0f && ((int) (((a57) e4aVar2.getValue()).a & 4294967295L)) != 0) {
                    float fIntBitsToFloat = (Float.intBitsToFloat((int) (rmaVar.a >> 32)) / ((int) (((a57) e4aVar2.getValue()).a >> 32))) + ((ev6) e4aVar3.getValue()).a;
                    float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (rmaVar.a & 4294967295L)) / ((int) (((a57) e4aVar2.getValue()).a & 4294967295L))) + ((ev6) e4aVar3.getValue()).b;
                    float f = ((ev6) e4aVar3.getValue()).c * fFloatValue;
                    float fH = b4bVar.h();
                    float f2 = ((int) (((a57) e4aVar2.getValue()).a >> 32)) / ((int) (((a57) e4aVar2.getValue()).a & 4294967295L));
                    float fT = zsk.t(f, 1.0f, 4.0f);
                    float f3 = (fH <= 0.0f || f2 <= 0.0f) ? 1.0f : fH / f2;
                    float fMax = ((Math.max(f3, 1.0f) * fT) - 1.0f) / 2.0f;
                    float fMax2 = ((Math.max(1.0f / f3, 1.0f) * fT) - 1.0f) / 2.0f;
                    e4aVar3.setValue(new ev6(zsk.t(fIntBitsToFloat, -fMax, fMax) + 0.0f, zsk.t(fIntBitsToFloat2, -fMax2, fMax2) + 0.0f, fT));
                }
                break;
            case 18:
                e00 e00Var = akd.w;
                e00 e00Var2 = akd.z;
                e00 e00Var3 = akd.x;
                e00 e00Var4 = akd.y;
                fw0 fw0Var = (fw0) obj5;
                String str10 = (String) obj3;
                uv4 uv4Var = (uv4) obj4;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                qg1 qg1Var = xe8.E;
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    sr9 sr9VarG0 = leg.G0(pr9Var, 12.0f, 10.0f);
                    xhd xhdVarA = uhd.a(new ee0(10.0f, true, new ds()), qg1Var, uu5Var6, 54);
                    int iHashCode2 = Long.hashCode(uu5Var6.U);
                    scb scbVarM2 = uu5Var6.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var6, sr9VarG0);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(za7Var);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(e00Var4, uu5Var6, xhdVarA);
                    tl8.P(e00Var3, uu5Var6, scbVarM2);
                    tb2.x(iHashCode2, uu5Var6, e00Var2, uu5Var6);
                    tl8.P(e00Var, uu5Var6, sr9VarF1);
                    rs6.b(ck7.O(fw0Var.a, 0, uu5Var6), str10, ttf.p(pr9Var, 16.0f), e77.G(fw0Var, uu5Var6), uu5Var6, 392);
                    xj7 xj7Var = new xj7(1.0f, true);
                    bo2 bo2VarA2 = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var6, 6);
                    int iHashCode3 = Long.hashCode(uu5Var6.U);
                    scb scbVarM3 = uu5Var6.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var6, xj7Var);
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(za7Var);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(e00Var4, uu5Var6, bo2VarA2);
                    tl8.P(e00Var3, uu5Var6, scbVarM3);
                    tb2.x(iHashCode3, uu5Var6, e00Var2, uu5Var6);
                    tl8.P(e00Var, uu5Var6, sr9VarF2);
                    if (((k0) uv4Var.c).isEmpty()) {
                        uu5Var6.i0(-1257020644);
                        r4h.b(ual.e0(R.string.needs_attention_pick_on, new Object[]{str10}, uu5Var6), null, ((hc2) uu5Var6.k(p6h.g)).i, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var6.k(sl8.a)).b.k, uu5Var6, 1572864, 0, 131002);
                        uu5Var6.r(false);
                        z2 = true;
                    } else {
                        uu5Var6.i0(-1256655960);
                        for (dyg dygVar : uv4Var.c) {
                            xhd xhdVarA2 = uhd.a(new ee0(8.0f, z4, new ds()), qg1Var, uu5Var6, 54);
                            int iHashCode4 = Long.hashCode(uu5Var6.U);
                            scb scbVarM4 = uu5Var6.m();
                            sr9 sr9VarF3 = v7h.f0(uu5Var6, pr9Var);
                            u03.d.getClass();
                            uu5Var6.m0();
                            if (uu5Var6.T) {
                                uu5Var6.l(za7Var);
                            } else {
                                uu5Var6.w0();
                            }
                            tl8.P(e00Var4, uu5Var6, xhdVarA2);
                            tl8.P(e00Var3, uu5Var6, scbVarM4);
                            tb2.x(iHashCode4, uu5Var6, e00Var2, uu5Var6);
                            tl8.P(e00Var, uu5Var6, sr9VarF3);
                            int i2 = dygVar.a;
                            int i3 = uv4Var.b.b;
                            int i4 = dygVar.b;
                            xg7.a(0, uu5Var6, i2 != i3 ? lt4.x(i2, i4) : String.format("E%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i4)}, 1)));
                            String str11 = dygVar.c;
                            if (str11 == null) {
                                str11 = "";
                            }
                            String str12 = str11;
                            zk4 zk4Var = sl8.a;
                            r4h.b(str12, null, ((pl8) uu5Var6.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var6.k(zk4Var)).b.l, uu5Var6, 0, 24960, 110586);
                            uu5Var6.r(true);
                            z4 = true;
                            z3 = false;
                        }
                        z2 = z4;
                        uu5Var6.r(z3);
                    }
                    uu5Var6.r(z2);
                    rs6.a(cs4.K(), null, ttf.p(pr9Var, 18.0f), wl2.c(0.5f, ((pl8) uu5Var6.k(sl8.a)).a.s), uu5Var6, 48, 0);
                    uu5Var6.r(true);
                } else {
                    uu5Var6.b0();
                }
                break;
            case 19:
                ((Integer) obj2).getClass();
                p7b.a((kv1) obj5, (gt5) obj4, (et5) obj3, (uu5) obj, nal.K(385));
                break;
            case 20:
                ((Integer) obj2).getClass();
                aab.p((s4c) obj5, (et5) obj3, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case 21:
                String str13 = (String) obj5;
                Context context = (Context) obj3;
                snc sncVar = (snc) obj4;
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (!uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    uu5Var7.b0();
                } else if (str13 != null && str13.length() != 0) {
                    uu5Var7.i0(1178042052);
                    hv6 hv6Var = new hv6(context);
                    hv6Var.c = str13;
                    qgl.a(hv6Var.a(), sncVar.c, ttf.d(pr9Var, 1.0f), s73.a, uu5Var7, 1573248, 1976);
                    uu5Var7.r(false);
                } else if (sncVar.h0) {
                    uu5Var7.i0(1178462133);
                    tn1.a(0, uu5Var7, ere.g(uu5Var7, ttf.d(pr9Var, 1.0f)));
                    uu5Var7.r(false);
                } else {
                    uu5Var7.i0(1178552467);
                    uu5Var7.r(false);
                }
                break;
            case 22:
                msc mscVar = (msc) obj5;
                qx3 qx3Var = (qx3) obj3;
                e4a e4aVar4 = (e4a) obj4;
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    lrc lrcVar = ((csc) e4aVar4.getValue()).b;
                    boolean zI = uu5Var8.i(mscVar);
                    Object objT3 = uu5Var8.T();
                    if (zI || objT3 == jy1Var) {
                        objT3 = new wrc(mscVar, (byte) 1);
                        uu5Var8.t0(objT3);
                    }
                    dbb.i(lrcVar, (gt5) objT3, ttf.f(pr9Var, 1.0f), ((c4b) qx3Var.e.u).h(), ((b4b) qx3Var.e.v).h(), uu5Var8, 384);
                } else {
                    uu5Var8.b0();
                }
                break;
            case 23:
                ((Integer) obj2).getClass();
                aab.C((deb) obj5, (et5) obj3, (sr9) obj4, (uu5) obj, nal.K(385));
                break;
            case 24:
                ((Integer) obj2).getClass();
                n7b.y((deb) obj5, (et5) obj3, (gt5) obj4, (uu5) obj, nal.K(1));
                break;
            case 25:
                ((Integer) obj2).getClass();
                avc.f((tdb) obj5, (Integer) obj3, (sr9) obj4, (uu5) obj, nal.K(1));
                break;
            case 26:
                ((Integer) obj2).getClass();
                aab.c((evc) obj5, (Integer) obj3, (sr9) obj4, (uu5) obj, nal.K(385));
                break;
            case 27:
                jmb jmbVar = (jmb) obj;
                ((Float) obj2).getClass();
                jmbVar.getClass();
                jmbVar.a();
                ((gt5) obj5).j(Integer.valueOf(aab.U((omb) obj3, Float.intBitsToFloat((int) (jmbVar.c >> 32)), ((k0) ((evc) obj4).a).b())));
                break;
            case 28:
                ((Integer) obj2).getClass();
                hyc.d((p7i) obj5, (iyc) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
            default:
                ((Integer) obj2).getClass();
                hyc.c((iyc) obj5, (gt5) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                break;
        }
        return woiVar;
    }

    public /* synthetic */ nd9(et5 et5Var, gt5 gt5Var, pzi pziVar, int i, byte b) {
        this.q = b;
        this.v = et5Var;
        this.u = gt5Var;
        this.t = pziVar;
    }

    public /* synthetic */ nd9(byte b, int i, qt5 qt5Var, Object obj, Object obj2) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
        this.v = qt5Var;
    }

    public /* synthetic */ nd9(sr9 sr9Var, lqd lqdVar, cz2 cz2Var) {
        this.q = (byte) 3;
        this.t = sr9Var;
        this.u = lqdVar;
        this.v = cz2Var;
    }

    public /* synthetic */ nd9(Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = obj3;
    }

    public /* synthetic */ nd9(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = obj3;
    }
}
