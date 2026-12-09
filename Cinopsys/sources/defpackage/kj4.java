package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.MainActivity;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class kj4 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ kj4(qx3 qx3Var, boolean z, e4a e4aVar) {
        this.q = (byte) 9;
        this.u = qx3Var;
        this.t = e4aVar;
    }

    private final Object a(Object obj, Object obj2) {
        fje fjeVar = (fje) this.u;
        ik8 ik8Var = (ik8) this.t;
        uu5 uu5Var = (uu5) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
            tn1.a(0, uu5Var, pz6.a(dtk.g(f81.m(pr9.q, "indicatorRipple"), fjeVar), ik8Var, sfd.a(false, 0.0f, 0L, fjeVar, 247)));
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        jy1 jy1Var;
        et5 et5Var;
        boolean z;
        boolean z2;
        boolean z3;
        int i;
        bkh bkhVar;
        byte b = this.q;
        byte b2 = 16;
        za7 za7Var = ci7.l0;
        jy1 jy1Var2 = a13.a;
        pr9 pr9Var = pr9.q;
        int i2 = 0;
        boolean z4 = true;
        woi woiVar = woi.a;
        Object obj3 = this.t;
        Object obj4 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hz1.o((b41) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 1:
                ((Integer) obj2).getClass();
                in4.k((ym4) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 2:
                ((Integer) obj2).getClass();
                qw4.r((w1g) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 3:
                ((Integer) obj2).getClass();
                qw4.q((gvc) obj4, (ut5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 4:
                d75 d75Var = (d75) obj4;
                et5 et5Var2 = (et5) obj3;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    p7e.d(0, et5Var2, uu5Var, d75Var == d75.q);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 5:
                an5 an5Var = (an5) obj4;
                String str = (String) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    String str2 = an5Var.c;
                    if (str2 == null || str2.length() == 0) {
                        uu5Var2.i0(1502040991);
                        sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                        wa9 wa9VarC = tn1.c(xe8.y, false);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarD);
                        u03.d.getClass();
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(akd.y, uu5Var2, wa9VarC);
                        tl8.P(akd.x, uu5Var2, scbVarM);
                        tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var2);
                        tl8.P(akd.w, uu5Var2, sr9VarF0);
                        String strA = c17.a(str);
                        zk4 zk4Var = sl8.a;
                        r4h.b(strA, null, wl2.c(0.6f, ((pl8) uu5Var2.k(zk4Var)).a.s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.g, uu5Var2, 0, 0, 131066);
                        uu5Var2.r(true);
                        uu5Var2.r(false);
                    } else {
                        uu5Var2.i0(1501629962);
                        hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                        hv6Var.c = an5Var.c;
                        qgl.a(hv6Var.a(), str, ttf.d(pr9Var, 1.0f), s73.a, uu5Var2, 1573248, 1976);
                        uu5Var2.r(false);
                    }
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 6:
                ((Integer) obj2).getClass();
                gq4.t((uw5) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 7:
                yj2 yj2Var = (yj2) obj4;
                l1d l1dVar = (l1d) obj3;
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                if (yj2Var.b.h() != l1dVar.q) {
                    throw new CancellationException();
                }
                yj2Var.f(fFloatValue);
                l1dVar.q = yj2Var.b.h();
                return woiVar;
            case 8:
                ((Integer) obj2).getClass();
                gq4.u((ued) obj4, (String) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 9:
                qx3 qx3Var = (qx3) obj4;
                e4a e4aVar = (e4a) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    r4h.b(ual.e0(R.string.image_pagination, new Object[]{Integer.valueOf(((c4b) qx3Var.e.u).h() + 1), Integer.valueOf(((List) e4aVar.getValue()).size())}, uu5Var3), leg.G0(pr9Var, 12.0f, 6.0f), -4294967296L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(((pl8) uu5Var3.k(sl8.a)).b.n, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16769023), uu5Var3, 432, 0, 131064);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 10:
                e00 e00Var = akd.w;
                e00 e00Var2 = akd.z;
                e00 e00Var3 = akd.x;
                e00 e00Var4 = akd.y;
                t07 t07Var = (t07) obj4;
                gt5 gt5Var = (gt5) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                qg1 qg1Var = xe8.D;
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    sr9 sr9VarF1 = leg.F0(pr9Var, 16.0f);
                    bo2 bo2VarA = zn2.a(new ee0(16.0f, true, new ds()), xe8.G, uu5Var4, 0);
                    int iHashCode2 = Long.hashCode(uu5Var4.U);
                    scb scbVarM2 = uu5Var4.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var4, sr9VarF1);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(e00Var4, uu5Var4, bo2VarA);
                    tl8.P(e00Var3, uu5Var4, scbVarM2);
                    tb2.x(iHashCode2, uu5Var4, e00Var2, uu5Var4);
                    tl8.P(e00Var, uu5Var4, sr9VarF2);
                    v2 v2Var = t07Var.a;
                    uu5Var4.i0(-525888921);
                    int i3 = 0;
                    while (i3 < v2Var.b()) {
                        w07 w07Var = (w07) v2Var.get(i3);
                        int i4 = i3 + 1;
                        w07 w07Var2 = (w07) ql2.N0(i4, v2Var);
                        boolean zF = z07.f(w07Var);
                        aid aidVar = aid.a;
                        if (zF || w07Var2 == null || z07.f(w07Var2)) {
                            v2 v2Var2 = v2Var;
                            jy1 jy1Var3 = jy1Var2;
                            uu5Var4.i0(877979972);
                            u07 u07Var = w07Var instanceof u07 ? (u07) w07Var : null;
                            if (u07Var == null) {
                                uu5Var4.i0(878026750);
                                uu5Var4.r(false);
                                z = false;
                                et5Var = null;
                                jy1Var = jy1Var3;
                            } else {
                                uu5Var4.i0(878026751);
                                boolean zG = uu5Var4.g(gt5Var) | uu5Var4.g(u07Var);
                                Object objT = uu5Var4.T();
                                if (zG) {
                                    jy1Var = jy1Var3;
                                } else {
                                    jy1Var = jy1Var3;
                                    if (objT == jy1Var) {
                                    }
                                    et5Var = (et5) objT;
                                    z = false;
                                    uu5Var4.r(false);
                                }
                                objT = new ik5(gt5Var, u07Var, (byte) 12);
                                uu5Var4.t0(objT);
                                et5Var = (et5) objT;
                                z = false;
                                uu5Var4.r(false);
                            }
                            if (z07.f(w07Var)) {
                                uu5Var4.i0(878169785);
                                z07.a(w07Var, et5Var, ttf.f(pr9Var, 1.0f), uu5Var4, 384);
                                uu5Var4.r(z);
                                z3 = z;
                                z2 = true;
                            } else {
                                uu5Var4.i0(878322367);
                                sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                                xhd xhdVarA = uhd.a(new ee0(16.0f, true, new ds()), qg1Var, uu5Var4, 0);
                                int iHashCode3 = Long.hashCode(uu5Var4.U);
                                scb scbVarM3 = uu5Var4.m();
                                sr9 sr9VarF3 = v7h.f0(uu5Var4, sr9VarF);
                                u03.d.getClass();
                                uu5Var4.m0();
                                if (uu5Var4.T) {
                                    uu5Var4.l(za7Var);
                                } else {
                                    uu5Var4.w0();
                                }
                                tl8.P(e00Var4, uu5Var4, xhdVarA);
                                tl8.P(e00Var3, uu5Var4, scbVarM3);
                                tb2.x(iHashCode3, uu5Var4, e00Var2, uu5Var4);
                                tl8.P(e00Var, uu5Var4, sr9VarF3);
                                z2 = true;
                                z3 = false;
                                z07.a(w07Var, et5Var, aidVar.b(1.0f, pr9Var, true), uu5Var4, 0);
                                ayc.k(uu5Var4, aidVar.b(1.0f, pr9Var, true));
                                uu5Var4.r(true);
                                uu5Var4.r(false);
                            }
                            uu5Var4.r(z3);
                            z4 = z2;
                            v2Var = v2Var2;
                            jy1Var2 = jy1Var;
                            i3 = i4;
                        } else {
                            uu5Var4.i0(877469650);
                            sr9 sr9VarF4 = ttf.f(pr9Var, 1.0f);
                            v2 v2Var3 = v2Var;
                            int i5 = i3;
                            jy1 jy1Var4 = jy1Var2;
                            xhd xhdVarA2 = uhd.a(new ee0(16.0f, true, new ds()), qg1Var, uu5Var4, 0);
                            int iHashCode4 = Long.hashCode(uu5Var4.U);
                            scb scbVarM4 = uu5Var4.m();
                            sr9 sr9VarF5 = v7h.f0(uu5Var4, sr9VarF4);
                            u03.d.getClass();
                            uu5Var4.m0();
                            if (uu5Var4.T) {
                                uu5Var4.l(za7Var);
                            } else {
                                uu5Var4.w0();
                            }
                            tl8.P(e00Var4, uu5Var4, xhdVarA2);
                            tl8.P(e00Var3, uu5Var4, scbVarM4);
                            tb2.x(iHashCode4, uu5Var4, e00Var2, uu5Var4);
                            tl8.P(e00Var, uu5Var4, sr9VarF5);
                            z07.a(w07Var, null, aidVar.b(1.0f, pr9Var, true), uu5Var4, 48);
                            z07.a(w07Var2, null, aidVar.b(1.0f, pr9Var, true), uu5Var4, 48);
                            uu5Var4.r(true);
                            i3 = i5 + 2;
                            uu5Var4.r(false);
                            v2Var = v2Var3;
                            jy1Var2 = jy1Var4;
                            z4 = true;
                        }
                    }
                    uu5Var4.r(false);
                    uu5Var4.r(z4);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 11:
                ((Integer) obj2).getClass();
                ck7.b((vx5) obj4, (gt5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 12:
                ArrayList arrayList = (ArrayList) obj4;
                tm tmVar = (tm) obj3;
                uu5 uu5Var5 = (uu5) obj;
                if ((((Integer) obj2).intValue() & 3) == 2 && uu5Var5.G()) {
                    uu5Var5.b0();
                } else {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        Object obj5 = arrayList.get(i6);
                        i6++;
                        int i7 = i2 + 1;
                        if (i2 < 0) {
                            bn1.b0();
                            throw null;
                        }
                        k3b k3bVar = (k3b) obj5;
                        Long l = (Long) k3bVar.q;
                        vt5 vt5Var = (vt5) k3bVar.t;
                        if (l != null && l.longValue() == Long.MIN_VALUE) {
                            l = null;
                        }
                        long jLongValue = l != null ? l.longValue() : (-4611686018427387904L) - ((long) i2);
                        if (jLongValue == -9223372036854775808) {
                            ds.r("Implicit list item ids exhausted.");
                            return null;
                        }
                        ck7.c(jLongValue, tmVar, ul8.N(1419565165, new om5(vt5Var, (byte) 3), uu5Var5), uu5Var5, 384);
                        i2 = i7;
                    }
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                s1b s1bVar = (s1b) obj4;
                de0 de0Var = (de0) obj3;
                w04 w04Var = (w04) obj;
                g63 g63Var = (g63) obj2;
                if (g63.h(g63Var.a) == Integer.MAX_VALUE) {
                    m17.a("LazyVerticalStaggeredGrid's width should be bound by parent.");
                }
                eh7 eh7Var = eh7.q;
                int iH = g63.h(g63Var.a) - w04Var.N0((leg.T(s1bVar, eh7Var) + leg.U(s1bVar, eh7Var)) + 0.0f);
                int iN0 = iH - w04Var.N0(de0Var.a());
                int i8 = iN0 / 2;
                int i9 = iN0 % 2;
                int[] iArr = new int[2];
                int i10 = 0;
                while (i10 < 2) {
                    if (i8 < 0) {
                        i = 0;
                    } else {
                        i = (i10 < i9 ? 1 : 0) + i8;
                    }
                    iArr[i10] = i;
                    i10++;
                }
                int[] iArr2 = new int[2];
                de0Var.e(w04Var, iH, iArr, eh7Var, iArr2);
                return new j27((Object) iArr2, (Object) iArr, (byte) 18);
            case 14:
                gl glVar = (gl) obj4;
                e4a e4aVar2 = (e4a) obj3;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    boolean zI = uu5Var6.i(glVar);
                    Object objT2 = uu5Var6.T();
                    if (zI || objT2 == jy1Var2) {
                        objT2 = new ik5(glVar, e4aVar2, (byte) 15);
                        uu5Var6.t0(objT2);
                    }
                    rpe.y((et5) objT2, null, false, null, null, null, wpa.v, uu5Var6, 805306368, 510);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 15:
                sv7 sv7Var = (sv7) obj4;
                Context context = (Context) obj3;
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var7.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    String str3 = sv7Var.a;
                    int i11 = sv7Var.b;
                    boolean z5 = sv7Var.d;
                    boolean zI2 = uu5Var7.i(context) | uu5Var7.g(sv7Var);
                    Object objT3 = uu5Var7.T();
                    if (zI2 || objT3 == jy1Var2) {
                        objT3 = new ik5(context, sv7Var, b2);
                        uu5Var7.t0(objT3);
                    }
                    wj7.g(str3, i11, (et5) objT3, null, z5, false, null, uu5Var7, 0, 104);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 16:
                b18 b18Var = (b18) obj4;
                et5 et5Var3 = (et5) obj3;
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (uu5Var8.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    p7e.d(0, et5Var3, uu5Var8, b18Var == b18.q);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 17:
                Integer num = (Integer) obj;
                num.getClass();
                ((Integer) obj2).getClass();
                ((d28) obj4).q(kx7.a);
                ((gt5) obj3).j(num);
                return woiVar;
            case 18:
                ((Integer) obj2).getClass();
                ((f78) obj4).v((a58) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 19:
                MainActivity mainActivity = (MainActivity) obj4;
                m7a m7aVar = (m7a) obj3;
                uu5 uu5Var9 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                int i12 = MainActivity.M0;
                if (uu5Var9.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    la0 la0Var = mainActivity.z0;
                    if (la0Var == null) {
                        e77.X("appIconLapseNotice");
                        throw null;
                    }
                    boolean zI3 = uu5Var9.i(m7aVar);
                    Object objT4 = uu5Var9.T();
                    if (zI3 || objT4 == jy1Var2) {
                        objT4 = new sd2(m7aVar, (byte) 3);
                        uu5Var9.t0(objT4);
                    }
                    zsk.b(la0Var, (et5) objT4, uu5Var9, 8);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 20:
                String str4 = (String) obj4;
                Set set = (Set) obj3;
                cnh cnhVar = (cnh) obj;
                String str5 = (String) obj2;
                cnhVar.getClass();
                str5.getClass();
                str4.getClass();
                Integer numValueOf = Integer.valueOf(cnhVar.a);
                wh9 wh9Var = wh9.u;
                String str6 = cnhVar.b;
                Integer numJ = cnhVar.j();
                String str7 = cnhVar.e;
                List list = cnhVar.p;
                String str8 = (list == null || (bkhVar = (bkh) ql2.M0(list)) == null) ? null : bkhVar.b;
                String str9 = cnhVar.g;
                String str10 = cnhVar.l;
                String strConcat = str10 != null ? "https://image.tmdb.org/t/p/w500".concat(str10) : null;
                String str11 = cnhVar.m;
                String strConcat2 = str11 != null ? "https://image.tmdb.org/t/p/w780".concat(str11) : null;
                List list2 = cnhVar.f;
                Integer num2 = list2 != null ? (Integer) ql2.M0(list2) : null;
                List listE = cnhVar.e();
                List list3 = !listE.isEmpty() ? listE : null;
                String strR0 = list3 != null ? ql2.R0(list3, ",", null, null, null, 62) : null;
                String strA2 = cnhVar.a(str4);
                if (strA2 == null) {
                    strA2 = cnhVar.a("US");
                }
                gu3 gu3Var = gu3.a;
                rb9 rb9Var = new rb9(str5, numValueOf, null, null, wh9Var, str6, numJ, str7, str8, null, str9, strConcat, strConcat2, num2, strR0, strA2, null, gu3.A(), 524313);
                return set.contains(str5) ? rb9.a(rb9Var, null, 1048511) : rb9Var;
            case 21:
                ynh ynhVar = (ynh) obj4;
                String str12 = (String) obj3;
                uu5 uu5Var10 = (uu5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (uu5Var10.Y(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    sr9 sr9VarG0 = leg.G0(pr9Var, 10.0f, 8.0f);
                    xhd xhdVarA3 = uhd.a(new ee0(8.0f, true, new ds()), xe8.E, uu5Var10, 54);
                    int iHashCode5 = Long.hashCode(uu5Var10.U);
                    scb scbVarM5 = uu5Var10.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var10, sr9VarG0);
                    u03.d.getClass();
                    uu5Var10.m0();
                    if (uu5Var10.T) {
                        uu5Var10.l(za7Var);
                    } else {
                        uu5Var10.w0();
                    }
                    e00 e00Var5 = akd.y;
                    tl8.P(e00Var5, uu5Var10, xhdVarA3);
                    e00 e00Var6 = akd.x;
                    tl8.P(e00Var6, uu5Var10, scbVarM5);
                    Integer numValueOf2 = Integer.valueOf(iHashCode5);
                    e00 e00Var7 = akd.z;
                    tl8.P(e00Var7, uu5Var10, numValueOf2);
                    tl8.K(uu5Var10);
                    e00 e00Var8 = akd.w;
                    tl8.P(e00Var8, uu5Var10, sr9VarF6);
                    sr9 sr9VarP = ttf.p(pr9Var, 28.0f);
                    jhd jhdVarB = khd.b(6.0f);
                    zk4 zk4Var2 = sl8.a;
                    gjg.a(sr9VarP, jhdVarB, ((pl8) uu5Var10.k(zk4Var2)).a.p, 0L, 0.0f, 0.0f, null, ul8.N(2062253010, new om5(ynhVar, (byte) 7), uu5Var10), uu5Var10, 12582918, 120);
                    bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var10, 0);
                    int iHashCode6 = Long.hashCode(uu5Var10.U);
                    scb scbVarM6 = uu5Var10.m();
                    sr9 sr9VarF7 = v7h.f0(uu5Var10, pr9Var);
                    uu5Var10.m0();
                    if (uu5Var10.T) {
                        uu5Var10.l(za7Var);
                    } else {
                        uu5Var10.w0();
                    }
                    tl8.P(e00Var5, uu5Var10, bo2VarA2);
                    tl8.P(e00Var6, uu5Var10, scbVarM6);
                    tb2.x(iHashCode6, uu5Var10, e00Var7, uu5Var10);
                    tl8.P(e00Var8, uu5Var10, sr9VarF7);
                    String str13 = ynhVar.c;
                    if (str13 == null) {
                        str13 = "";
                    }
                    r4h.b(str13, null, ((pl8) uu5Var10.k(zk4Var2)).a.q, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 1, 0, null, ((pl8) uu5Var10.k(zk4Var2)).b.n, uu5Var10, 1572864, 24576, 114618);
                    r4h.b(str12, null, wl2.c(0.6f, ((pl8) uu5Var10.k(zk4Var2)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var10.k(zk4Var2)).b.o, uu5Var10, 0, 0, 131066);
                    uu5Var10.r(true);
                    uu5Var10.r(true);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 22:
                ((Integer) obj2).getClass();
                wj7.p((b3j) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 23:
                String str14 = (String) obj4;
                zz zzVar = (zz) obj3;
                uu5 uu5Var11 = (uu5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (uu5Var11.Y(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    sr9 sr9VarW = v76.w(ttf.p(pr9Var, hi9.h), ((t8g) uu5Var11.k(w8g.a)).c, khd.a);
                    wa9 wa9VarC2 = tn1.c(xe8.y, false);
                    int iHashCode7 = Long.hashCode(uu5Var11.U);
                    scb scbVarM7 = uu5Var11.m();
                    sr9 sr9VarF8 = v7h.f0(uu5Var11, sr9VarW);
                    u03.d.getClass();
                    uu5Var11.m0();
                    if (uu5Var11.T) {
                        uu5Var11.l(za7Var);
                    } else {
                        uu5Var11.w0();
                    }
                    tl8.P(akd.y, uu5Var11, wa9VarC2);
                    tl8.P(akd.x, uu5Var11, scbVarM7);
                    tl8.P(akd.z, uu5Var11, Integer.valueOf(iHashCode7));
                    tl8.K(uu5Var11);
                    tl8.P(akd.w, uu5Var11, sr9VarF8);
                    jw6 jw6VarB = dq4.b;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("Rounded.ExpandMore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        q6b q6bVarE = cg5.e(15.88f, 9.29f, 12.0f, 13.17f);
                        q6bVarE.h(8.12f, 9.29f);
                        q6bVarE.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                        q6bVarE.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                        q6bVarE.i(4.59f, 4.59f);
                        q6bVarE.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                        q6bVarE.i(4.59f, -4.59f);
                        q6bVarE.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                        q6bVarE.e(-0.39f, -0.38f, -1.03f, -0.39f, -1.42f, 0.0f);
                        q6bVarE.c();
                        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        dq4.b = jw6VarB;
                    }
                    sr9 sr9VarP2 = ttf.p(pr9Var, hi9.i);
                    boolean zG2 = uu5Var11.g(zzVar);
                    Object objT5 = uu5Var11.T();
                    if (zG2 || objT5 == jy1Var2) {
                        objT5 = new cb(zzVar, b2);
                        uu5Var11.t0(objT5);
                    }
                    rs6.a(jw6VarB, str14, ick.Z(sr9VarP2, (gt5) objT5), ((pl8) uu5Var11.k(sl8.a)).a.q, uu5Var11, 0, 0);
                    uu5Var11.r(true);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 24:
                List list4 = (List) obj4;
                e4a e4aVar3 = (e4a) obj3;
                uu5 uu5Var12 = (uu5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (uu5Var12.Y(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    hi9.f(list4, ((Boolean) e4aVar3.getValue()).booleanValue(), uu5Var12, 0);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 25:
                qj9 qj9Var = (qj9) obj4;
                String str15 = (String) obj3;
                uu5 uu5Var13 = (uu5) obj;
                int iIntValue12 = ((Integer) obj2).intValue();
                if (uu5Var13.Y(iIntValue12 & 1, (iIntValue12 & 3) != 2)) {
                    xg7.s(3072, 3, null, ul8.N(377693124, new df2(str15, (byte) 10), uu5Var13), uu5Var13, null, bjb.p("rated_", qj9Var.e));
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            case 26:
                et5 et5Var4 = (et5) obj3;
                do7 do7Var = (do7) obj4;
                uu5 uu5Var14 = (uu5) obj;
                int iIntValue13 = ((Integer) obj2).intValue();
                if (uu5Var14.Y(iIntValue13 & 1, (iIntValue13 & 3) != 2)) {
                    bo2 bo2VarA3 = zn2.a(jn4.c, xe8.G, uu5Var14, 0);
                    int iHashCode8 = Long.hashCode(uu5Var14.U);
                    scb scbVarM8 = uu5Var14.m();
                    sr9 sr9VarF9 = v7h.f0(uu5Var14, pr9Var);
                    u03.d.getClass();
                    uu5Var14.m0();
                    if (uu5Var14.T) {
                        uu5Var14.l(za7Var);
                    } else {
                        uu5Var14.w0();
                    }
                    e00 e00Var9 = akd.y;
                    tl8.P(e00Var9, uu5Var14, bo2VarA3);
                    e00 e00Var10 = akd.x;
                    tl8.P(e00Var10, uu5Var14, scbVarM8);
                    Integer numValueOf3 = Integer.valueOf(iHashCode8);
                    e00 e00Var11 = akd.z;
                    tl8.P(e00Var11, uu5Var14, numValueOf3);
                    tl8.K(uu5Var14);
                    e00 e00Var12 = akd.w;
                    tl8.P(e00Var12, uu5Var14, sr9VarF9);
                    WeakHashMap weakHashMap = mak.w;
                    ayc.k(uu5Var14, rpe.h0(e9e.j(uu5Var14).f));
                    sr9 sr9VarH0 = leg.H0(ttf.j(ttf.f(pr9Var, 1.0f), 56.0f, 0.0f, 2), 4.0f, 0.0f, 2);
                    xhd xhdVarA4 = uhd.a(jn4.a, xe8.E, uu5Var14, 48);
                    int iHashCode9 = Long.hashCode(uu5Var14.U);
                    scb scbVarM9 = uu5Var14.m();
                    sr9 sr9VarF10 = v7h.f0(uu5Var14, sr9VarH0);
                    uu5Var14.m0();
                    if (uu5Var14.T) {
                        uu5Var14.l(za7Var);
                    } else {
                        uu5Var14.w0();
                    }
                    tl8.P(e00Var9, uu5Var14, xhdVarA4);
                    tl8.P(e00Var10, uu5Var14, scbVarM9);
                    tb2.x(iHashCode9, uu5Var14, e00Var11, uu5Var14);
                    tl8.P(e00Var12, uu5Var14, sr9VarF10);
                    m26.g(0, 2, et5Var4, uu5Var14, null, ual.d0(R.string.back, uu5Var14));
                    m26.c(new xj7(1.0f, true), do7Var, d77.S, uu5Var14, 384, 0);
                    uu5Var14.r(true);
                    uu5Var14.r(true);
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
            case 27:
                du7 du7Var = (du7) obj4;
                cz2 cz2Var = (cz2) obj3;
                uu5 uu5Var15 = (uu5) obj;
                int iIntValue14 = ((Integer) obj2).intValue();
                if (uu5Var15.Y(iIntValue14 & 1, (iIntValue14 & 3) != 2)) {
                    sr9 sr9VarY = s6e.Y(leg.H0(ttf.v(h8e.A0(ttf.c(pr9Var, 1.0f), du7Var), 80.0f, 0.0f, 2), 0.0f, 4.0f, 1));
                    Object objT6 = uu5Var15.T();
                    if (objT6 == jy1Var2) {
                        objT6 = new c7a(0 == true ? (byte) 1 : (byte) 0);
                        uu5Var15.t0(objT6);
                    }
                    sr9 sr9VarB = a8e.b(sr9VarY, false, (gt5) objT6);
                    bo2 bo2VarA4 = zn2.a(new ee0(4.0f, true, new ds()), xe8.H, uu5Var15, 48);
                    int iHashCode10 = Long.hashCode(uu5Var15.U);
                    scb scbVarM10 = uu5Var15.m();
                    sr9 sr9VarF11 = v7h.f0(uu5Var15, sr9VarB);
                    u03.d.getClass();
                    uu5Var15.m0();
                    if (uu5Var15.T) {
                        uu5Var15.l(za7Var);
                    } else {
                        uu5Var15.w0();
                    }
                    tl8.P(akd.y, uu5Var15, bo2VarA4);
                    tl8.P(akd.x, uu5Var15, scbVarM10);
                    tl8.P(akd.z, uu5Var15, Integer.valueOf(iHashCode10));
                    tl8.K(uu5Var15);
                    tl8.P(akd.w, uu5Var15, sr9VarF11);
                    uu5Var15.i0(-381406283);
                    uu5Var15.r(false);
                    cz2Var.g(do2.a, uu5Var15, 6);
                    uu5Var15.r(true);
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
            case 28:
                return a(obj, obj2);
            default:
                ((Integer) obj2).getClass();
                uh7.u((l8a) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
        }
    }

    public /* synthetic */ kj4(et5 et5Var, do7 do7Var) {
        this.q = (byte) 26;
        this.t = et5Var;
        this.u = do7Var;
    }

    public /* synthetic */ kj4(s1b s1bVar, n4g n4gVar, de0 de0Var) {
        this.q = (byte) 13;
        this.u = s1bVar;
        this.t = de0Var;
    }

    public /* synthetic */ kj4(Object obj, Object obj2, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
    }

    public /* synthetic */ kj4(Object obj, Object obj2, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.t = obj2;
    }
}
