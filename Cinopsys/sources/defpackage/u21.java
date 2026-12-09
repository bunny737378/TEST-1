package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class u21 implements wt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ List t;
    public final /* synthetic */ gt5 u;

    public /* synthetic */ u21(List list, gt5 gt5Var, byte b) {
        this.q = b;
        this.t = list;
        this.u = gt5Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v5 */
    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        ?? r10;
        int i2;
        int i3;
        int i4;
        boolean z;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        String str;
        int i11;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        pr9 pr9Var = pr9.q;
        woi woiVar = woi.a;
        Object obj5 = a13.a;
        List list = this.t;
        gt5 gt5Var = this.u;
        switch (b) {
            case 0:
                rl7 rl7Var = (rl7) obj;
                int iIntValue = ((Number) obj2).intValue();
                uu5 uu5Var = (uu5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = (uu5Var.g(rl7Var) ? 4 : 2) | iIntValue2;
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= uu5Var.e(iIntValue) ? 32 : 16;
                }
                if (uu5Var.Y(i & 1, (i & 147) != 146)) {
                    j31 j31Var = (j31) list.get(iIntValue);
                    uu5Var.i0(-1679204846);
                    boolean zG = uu5Var.g(gt5Var) | uu5Var.g(j31Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == obj5) {
                        r10 = 0;
                        objT = new t21(gt5Var, j31Var, (byte) 0);
                        uu5Var.t0(objT);
                    } else {
                        r10 = 0;
                    }
                    o7g.F(j31Var, (et5) objT, uu5Var, r10);
                    uu5Var.r(r10);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 1:
                qk7 qk7Var = (qk7) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i2 = (uu5Var2.g(qk7Var) ? 4 : 2) | iIntValue4;
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= uu5Var2.e(iIntValue3) ? 32 : 16;
                }
                if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
                    j31 j31Var2 = (j31) list.get(iIntValue3);
                    uu5Var2.i0(-670773216);
                    boolean zG2 = uu5Var2.g(gt5Var) | uu5Var2.g(j31Var2);
                    Object objT2 = uu5Var2.T();
                    if (zG2 || objT2 == obj5) {
                        objT2 = new t21(gt5Var, j31Var2, (byte) 1);
                        uu5Var2.t0(objT2);
                    }
                    yy1.D(j31Var2, (et5) objT2, uu5Var2, 0);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                qo7 qo7Var = (qo7) obj;
                int iIntValue5 = ((Number) obj2).intValue();
                uu5 uu5Var3 = (uu5) obj3;
                int iIntValue6 = ((Number) obj4).intValue();
                if ((iIntValue6 & 6) == 0) {
                    i3 = (uu5Var3.g(qo7Var) ? 4 : 2) | iIntValue6;
                } else {
                    i3 = iIntValue6;
                }
                if ((iIntValue6 & 48) == 0) {
                    i3 |= uu5Var3.e(iIntValue5) ? 32 : 16;
                }
                if (uu5Var3.Y(i3 & 1, (i3 & 147) != 146)) {
                    uw5 uw5Var = (uw5) list.get(iIntValue5);
                    uu5Var3.i0(-661425654);
                    boolean zG3 = uu5Var3.g(gt5Var) | uu5Var3.i(uw5Var);
                    Object objT3 = uu5Var3.T();
                    if (zG3 || objT3 == obj5) {
                        objT3 = new zh(gt5Var, uw5Var, (byte) 18);
                        uu5Var3.t0(objT3);
                    }
                    gq4.t(uw5Var, (et5) objT3, uu5Var3, 0);
                    uu5Var3.r(false);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 3:
                rl7 rl7Var2 = (rl7) obj;
                int iIntValue7 = ((Number) obj2).intValue();
                uu5 uu5Var4 = (uu5) obj3;
                int iIntValue8 = ((Number) obj4).intValue();
                if ((iIntValue8 & 6) == 0) {
                    i4 = (uu5Var4.g(rl7Var2) ? 4 : 2) | iIntValue8;
                } else {
                    i4 = iIntValue8;
                }
                if ((iIntValue8 & 48) == 0) {
                    i4 |= uu5Var4.e(iIntValue7) ? 32 : 16;
                }
                if (uu5Var4.Y(i4 & 1, (i4 & 147) != 146)) {
                    ka4 ka4Var = (ka4) list.get(iIntValue7);
                    uu5Var4.i0(-732372037);
                    String str2 = ka4Var.c;
                    int i12 = ka4Var.f;
                    String str3 = ka4Var.d;
                    String str4 = ka4Var.e;
                    ArrayList arrayListN = k2a.N(ka4Var);
                    String str5 = ka4Var.h;
                    boolean zG4 = uu5Var4.g(gt5Var) | uu5Var4.i(ka4Var);
                    Object objT4 = uu5Var4.T();
                    if (zG4 || objT4 == obj5) {
                        z = false;
                        objT4 = new vt7(gt5Var, ka4Var, (byte) 0);
                        uu5Var4.t0(objT4);
                    } else {
                        z = false;
                    }
                    o2e.r(str2, i12, str3, str4, arrayListN, (et5) objT4, null, null, str5, null, uu5Var4, 0, 704);
                    uu5Var4.r(z);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 4:
                rl7 rl7Var3 = (rl7) obj;
                int iIntValue9 = ((Number) obj2).intValue();
                uu5 uu5Var5 = (uu5) obj3;
                int iIntValue10 = ((Number) obj4).intValue();
                if ((iIntValue10 & 6) == 0) {
                    i5 = iIntValue10 | (uu5Var5.g(rl7Var3) ? 4 : 2);
                } else {
                    i5 = iIntValue10;
                }
                if ((iIntValue10 & 48) == 0) {
                    i5 |= uu5Var5.e(iIntValue9) ? 32 : 16;
                }
                int i13 = i5;
                if (uu5Var5.Y(i13 & 1, (i13 & 147) != 146)) {
                    za8 za8Var = (za8) list.get(iIntValue9);
                    uu5Var5.i0(1155113200);
                    sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                    boolean zG5 = uu5Var5.g(gt5Var) | uu5Var5.i(za8Var);
                    Object objT5 = uu5Var5.T();
                    if (zG5 || objT5 == obj5) {
                        objT5 = new xj3(gt5Var, za8Var, (byte) 2);
                        uu5Var5.t0(objT5);
                    }
                    sr9 sr9VarG0 = leg.G0(ayc.q(sr9VarF, false, null, null, (et5) objT5, 15), 20.0f, 12.0f);
                    xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var5, 48);
                    int iHashCode = Long.hashCode(uu5Var5.U);
                    scb scbVarM = uu5Var5.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var5, sr9VarG0);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    e00 e00Var = akd.y;
                    tl8.P(e00Var, uu5Var5, xhdVarA);
                    e00 e00Var2 = akd.x;
                    tl8.P(e00Var2, uu5Var5, scbVarM);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    e00 e00Var3 = akd.z;
                    tl8.P(e00Var3, uu5Var5, numValueOf);
                    tl8.K(uu5Var5);
                    e00 e00Var4 = akd.w;
                    xj7 xj7VarH = bvc.h(uu5Var5, sr9VarF0, e00Var4, 1.0f, true);
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var5, 0);
                    int iHashCode2 = Long.hashCode(uu5Var5.U);
                    scb scbVarM2 = uu5Var5.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var5, xj7VarH);
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(e00Var, uu5Var5, bo2VarA);
                    tl8.P(e00Var2, uu5Var5, scbVarM2);
                    tb2.x(iHashCode2, uu5Var5, e00Var3, uu5Var5);
                    tl8.P(e00Var4, uu5Var5, sr9VarF1);
                    String str6 = za8Var.e;
                    zk4 zk4Var = sl8.a;
                    r4h.b(str6, null, 0L, null, 0L, null, po5.y, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var5.k(zk4Var)).b.j, uu5Var5, 1572864, 24960, 110526);
                    r4h.b(ez1.H(za8Var.m, 0, uu5Var5), null, ((pl8) uu5Var5.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var5.k(zk4Var)).b.l, uu5Var5, 0, 0, 131066);
                    lra.x(uu5Var5, true, true, false);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 5:
                qk7 qk7Var2 = (qk7) obj;
                int iIntValue11 = ((Number) obj2).intValue();
                uu5 uu5Var6 = (uu5) obj3;
                int iIntValue12 = ((Number) obj4).intValue();
                if ((iIntValue12 & 6) == 0) {
                    i6 = (uu5Var6.g(qk7Var2) ? 4 : 2) | iIntValue12;
                } else {
                    i6 = iIntValue12;
                }
                if ((iIntValue12 & 48) == 0) {
                    i6 |= uu5Var6.e(iIntValue11) ? 32 : 16;
                }
                if (uu5Var6.Y(i6 & 1, (i6 & 147) != 146)) {
                    i85 i85Var = (i85) list.get(iIntValue11);
                    uu5Var6.i0(-1366077495);
                    wa9 wa9VarC = tn1.c(xe8.v, false);
                    int iHashCode3 = Long.hashCode(uu5Var6.U);
                    scb scbVarM3 = uu5Var6.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var6, pr9Var);
                    u03.d.getClass();
                    uu5Var6.m0();
                    if (uu5Var6.T) {
                        uu5Var6.l(za7Var);
                    } else {
                        uu5Var6.w0();
                    }
                    tl8.P(akd.y, uu5Var6, wa9VarC);
                    tl8.P(akd.x, uu5Var6, scbVarM3);
                    tl8.P(akd.z, uu5Var6, Integer.valueOf(iHashCode3));
                    tl8.K(uu5Var6);
                    tl8.P(akd.w, uu5Var6, sr9VarF2);
                    String str7 = i85Var.b;
                    String str8 = i85Var.c;
                    boolean zG6 = uu5Var6.g(gt5Var) | uu5Var6.i(i85Var);
                    Object objT6 = uu5Var6.T();
                    if (zG6 || objT6 == obj5) {
                        objT6 = new zh(gt5Var, i85Var, (byte) 19);
                        uu5Var6.t0(objT6);
                    }
                    ry1.a(str7, null, str8, (et5) objT6, null, i85Var.a, null, uu5Var6, 48, 80);
                    uu5Var6.r(true);
                    uu5Var6.r(false);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 6:
                rl7 rl7Var4 = (rl7) obj;
                int iIntValue13 = ((Number) obj2).intValue();
                uu5 uu5Var7 = (uu5) obj3;
                int iIntValue14 = ((Number) obj4).intValue();
                if ((iIntValue14 & 6) == 0) {
                    i7 = (uu5Var7.g(rl7Var4) ? 4 : 2) | iIntValue14;
                } else {
                    i7 = iIntValue14;
                }
                if ((iIntValue14 & 48) == 0) {
                    i7 |= uu5Var7.e(iIntValue13) ? 32 : 16;
                }
                if (uu5Var7.Y(i7 & 1, (i7 & 147) != 146)) {
                    qti qtiVar = (qti) list.get(iIntValue13);
                    uu5Var7.i0(1348421168);
                    boolean zG7 = uu5Var7.g(qtiVar) | uu5Var7.g(gt5Var);
                    Object objT7 = uu5Var7.T();
                    if (zG7 || objT7 == obj5) {
                        objT7 = new z4a(qtiVar, gt5Var, (byte) 2);
                        uu5Var7.t0(objT7);
                    }
                    et5 et5Var = (et5) objT7;
                    boolean zG8 = uu5Var7.g(qtiVar) | uu5Var7.g(gt5Var);
                    Object objT8 = uu5Var7.T();
                    if (zG8 || objT8 == obj5) {
                        objT8 = new z4a(qtiVar, gt5Var, (byte) 3);
                        uu5Var7.t0(objT8);
                    }
                    rqh.n(qtiVar, et5Var, (et5) objT8, null, true, null, null, null, false, false, null, null, null, uu5Var7, 24576, 8168);
                    uu5Var7.r(false);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 7:
                rl7 rl7Var5 = (rl7) obj;
                int iIntValue15 = ((Number) obj2).intValue();
                uu5 uu5Var8 = (uu5) obj3;
                int iIntValue16 = ((Number) obj4).intValue();
                if ((iIntValue16 & 6) == 0) {
                    i8 = (uu5Var8.g(rl7Var5) ? 4 : 2) | iIntValue16;
                } else {
                    i8 = iIntValue16;
                }
                if ((iIntValue16 & 48) == 0) {
                    i8 |= uu5Var8.e(iIntValue15) ? 32 : 16;
                }
                if (uu5Var8.Y(i8 & 1, (i8 & 147) != 146)) {
                    ka4 ka4Var2 = (ka4) list.get(iIntValue15);
                    uu5Var8.i0(-655438483);
                    boolean zG9 = uu5Var8.g(gt5Var) | uu5Var8.i(ka4Var2);
                    Object objT9 = uu5Var8.T();
                    if (zG9 || objT9 == obj5) {
                        objT9 = new vt7(gt5Var, ka4Var2, (byte) 2);
                        uu5Var8.t0(objT9);
                    }
                    yg7.h(ka4Var2, (et5) objT9, et9.b(rl7Var5, false), uu5Var8, 0);
                    uu5Var8.r(false);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 8:
                rl7 rl7Var6 = (rl7) obj;
                int iIntValue17 = ((Number) obj2).intValue();
                uu5 uu5Var9 = (uu5) obj3;
                int iIntValue18 = ((Number) obj4).intValue();
                if ((iIntValue18 & 6) == 0) {
                    i9 = iIntValue18 | (uu5Var9.g(rl7Var6) ? 4 : 2);
                } else {
                    i9 = iIntValue18;
                }
                if ((iIntValue18 & 48) == 0) {
                    i9 |= uu5Var9.e(iIntValue17) ? 32 : 16;
                }
                int i14 = i9;
                if (!uu5Var9.Y(i14 & 1, (i14 & 147) != 146)) {
                    uu5Var9.b0();
                    return woiVar;
                }
                jce jceVar = (jce) list.get(iIntValue17);
                uu5Var9.i0(-663659549);
                sr9 sr9VarF3 = ttf.f(pr9Var, 1.0f);
                boolean zG10 = uu5Var9.g(gt5Var) | uu5Var9.i(jceVar);
                Object objT10 = uu5Var9.T();
                if (zG10 || objT10 == obj5) {
                    objT10 = new rkc(gt5Var, jceVar, (byte) 6);
                    uu5Var9.t0(objT10);
                }
                sr9 sr9VarG1 = leg.G0(ayc.q(sr9VarF3, false, null, null, (et5) objT10, 15), 4.0f, 12.0f);
                bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var9, 0);
                int iHashCode4 = Long.hashCode(uu5Var9.U);
                scb scbVarM4 = uu5Var9.m();
                sr9 sr9VarF4 = v7h.f0(uu5Var9, sr9VarG1);
                u03.d.getClass();
                uu5Var9.m0();
                if (uu5Var9.T) {
                    uu5Var9.l(za7Var);
                } else {
                    uu5Var9.w0();
                }
                tl8.P(akd.y, uu5Var9, bo2VarA2);
                tl8.P(akd.x, uu5Var9, scbVarM4);
                tl8.P(akd.z, uu5Var9, Integer.valueOf(iHashCode4));
                tl8.K(uu5Var9);
                tl8.P(akd.w, uu5Var9, sr9VarF4);
                String str9 = jceVar.a.c;
                zk4 zk4Var2 = sl8.a;
                r4h.b(str9, null, ((pl8) uu5Var9.k(zk4Var2)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var9.k(zk4Var2)).b.j, uu5Var9, 0, 0, 131066);
                wad wadVar = jceVar.a;
                tge tgeVar = wadVar.b;
                switch (tgeVar.ordinal()) {
                    case 0:
                        i10 = R.string.settings;
                        break;
                    case 1:
                        i10 = R.string.sync_backup_screen_title;
                        break;
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        fge.x.getClass();
                        fge fgeVarJ = okb.j(tgeVar);
                        fgeVarJ.getClass();
                        i10 = fgeVarJ.u;
                        break;
                    case 7:
                        i10 = R.string.settings_spoilers_title;
                        break;
                    case 8:
                        i10 = R.string.settings_push_notifications;
                        break;
                    default:
                        qp3.c();
                        return null;
                }
                String strD0 = ual.d0(i10, uu5Var9);
                String str10 = wadVar.f;
                if (tgeVar == tge.q) {
                    if (str10 != null) {
                        str = str10;
                    }
                    r4h.b(str, null, ((pl8) uu5Var9.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var9.k(zk4Var2)).b.l, uu5Var9, 0, 0, 131066);
                    uu5Var9.r(true);
                    uu5Var9.r(false);
                    return woiVar;
                }
                if (str10 != null && !str10.equals(strD0)) {
                    strD0 = cg5.m(strD0, " › ", str10);
                }
                str = strD0;
                r4h.b(str, null, ((pl8) uu5Var9.k(zk4Var2)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var9.k(zk4Var2)).b.l, uu5Var9, 0, 0, 131066);
                uu5Var9.r(true);
                uu5Var9.r(false);
                return woiVar;
            default:
                rl7 rl7Var7 = (rl7) obj;
                int iIntValue19 = ((Number) obj2).intValue();
                uu5 uu5Var10 = (uu5) obj3;
                int iIntValue20 = ((Number) obj4).intValue();
                if ((iIntValue20 & 6) == 0) {
                    i11 = (uu5Var10.g(rl7Var7) ? 4 : 2) | iIntValue20;
                } else {
                    i11 = iIntValue20;
                }
                if ((iIntValue20 & 48) == 0) {
                    i11 |= uu5Var10.e(iIntValue19) ? 32 : 16;
                }
                if (uu5Var10.Y(i11 & 1, (i11 & 147) != 146)) {
                    snh snhVar = (snh) list.get(iIntValue19);
                    uu5Var10.i0(-116259497);
                    boolean zG11 = uu5Var10.g(gt5Var) | uu5Var10.i(snhVar);
                    Object objT11 = uu5Var10.T();
                    if (zG11 || objT11 == obj5) {
                        objT11 = new rkc(gt5Var, snhVar, (byte) 15);
                        uu5Var10.t0(objT11);
                    }
                    qsh.b(snhVar, (et5) objT11, uu5Var10, 0);
                    uu5Var10.r(false);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
        }
    }
}
