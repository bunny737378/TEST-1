package defpackage;

import android.content.Intent;
import android.view.View;
import com.cinopsys.movieshows.MainActivity;
import com.cinopsys.movieshows.R;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oa0 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    public /* synthetic */ oa0(et5 et5Var, et5 et5Var2) {
        this.q = (byte) 20;
        this.u = et5Var;
        this.t = et5Var2;
    }

    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [ja3, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r8v18 */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        boolean z;
        Object y53Var;
        e4a e4aVar;
        final e4a e4aVar2;
        final yz yzVar;
        ?? r8;
        l76 l76Var;
        byte b = this.q;
        ja3 ja3Var = null;
        jy1 jy1Var = a13.a;
        byte b2 = 2;
        woi woiVar = woi.a;
        Object obj3 = this.t;
        Object obj4 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                zsk.b((la0) obj3, (et5) obj4, (uu5) obj, nal.K(9));
                return woiVar;
            case 1:
                xdg xdgVar = (xdg) obj;
                g63 g63Var = (g63) obj2;
                return ((wa9) obj3).b(xdgVar, xdgVar.J(new cz2(-431986394, true, new oa0((cz2) obj4, new ao1(xdgVar, g63Var.a), b2)), woiVar), g63Var.a);
            case 2:
                cz2 cz2Var = (cz2) obj3;
                ao1 ao1Var = (ao1) obj4;
                uu5 uu5Var = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (uu5Var.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    cz2Var.g(ao1Var, uu5Var, 0);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 3:
                oae oaeVar = (oae) obj3;
                e4a e4aVar3 = (e4a) obj4;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    e9e.d(null, ((wv0) e4aVar3.getValue()) != null, uu5Var2, 0);
                    nal.b(oaeVar, uu5Var2, 0);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 4:
                ze zeVar = (ze) obj3;
                final qi8 qi8Var = (qi8) obj4;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    String str = zeVar.d;
                    boolean zI = uu5Var3.i(qi8Var);
                    Object objT = uu5Var3.T();
                    if (zI || objT == jy1Var) {
                        final byte b3 = 0;
                        objT = new et5() { // from class: oe2
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b4 = b3;
                                woi woiVar2 = woi.a;
                                qi8 qi8Var2 = qi8Var;
                                switch (b4) {
                                    case 0:
                                        qi8Var2.e(jh8.a);
                                        break;
                                    default:
                                        qi8Var2.e(kh8.a);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var3.t0(objT);
                    }
                    et5 et5Var = (et5) objT;
                    boolean zI2 = uu5Var3.i(qi8Var);
                    Object objT2 = uu5Var3.T();
                    if (zI2 || objT2 == jy1Var) {
                        final boolean z2 = true ? 1 : 0;
                        objT2 = new et5() { // from class: oe2
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b4 = z2;
                                woi woiVar2 = woi.a;
                                qi8 qi8Var2 = qi8Var;
                                switch (b4) {
                                    case 0:
                                        qi8Var2.e(jh8.a);
                                        break;
                                    default:
                                        qi8Var2.e(kh8.a);
                                        break;
                                }
                                return woiVar2;
                            }
                        };
                        uu5Var3.t0(objT2);
                    }
                    k2g.l(str, et5Var, (et5) objT2, null, false, uu5Var3, 0, 24);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 5:
                e4a e4aVar4 = (e4a) obj3;
                gt5 gt5Var = (gt5) obj4;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    boolean zG = uu5Var4.g(e4aVar4);
                    Object objT3 = uu5Var4.T();
                    if (zG || objT3 == jy1Var) {
                        objT3 = new rd(e4aVar4, (byte) 26);
                        uu5Var4.t0(objT3);
                    }
                    et5 et5Var2 = (et5) objT3;
                    boolean zG2 = uu5Var4.g(gt5Var);
                    Object objT4 = uu5Var4.T();
                    if (zG2 || objT4 == jy1Var) {
                        objT4 = new ab0(gt5Var, true ? 1 : 0);
                        uu5Var4.t0(objT4);
                    }
                    hoe.h(et5Var2, (et5) objT4, null, uu5Var4, 0);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 6:
                st9 st9Var = (st9) obj3;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var5.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    st9Var.a.g(obj4, uu5Var5, 0);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 7:
                o2f o2fVar = (o2f) obj;
                o2fVar.getClass();
                ((o1d) obj3).q = o2fVar;
                ((o1d) obj4).q = (Date) obj2;
                return woiVar;
            case 8:
                x96 x96Var = (x96) obj3;
                hc3 hc3Var = (hc3) obj4;
                ((Set) obj).getClass();
                ((syf) obj2).getClass();
                if (x96Var.F) {
                    i53.A(hc3Var, null, null, new vb2(x96Var, ja3Var, b2), 3);
                }
                return woiVar;
            case 9:
                ii7 ii7Var = (ii7) obj3;
                ut5 ut5Var = (ut5) obj4;
                uu5 uu5Var6 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var6.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    Boolean bool = (Boolean) ii7Var.g.getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    uu5Var6.l0(bool);
                    boolean zH = uu5Var6.h(zBooleanValue);
                    if (zBooleanValue) {
                        ut5Var.p(uu5Var6, 0);
                    } else {
                        if (uu5Var6.l != 0) {
                            g13.a("No nodes can be emitted before calling deactivateToEndGroup");
                        }
                        if (!uu5Var6.T) {
                            if (zH) {
                                yuf yufVar = uu5Var6.H;
                                int i = yufVar.g;
                                int i2 = yufVar.h;
                                c13 c13Var = uu5Var6.N;
                                c13Var.getClass();
                                c13Var.d(false);
                                c13Var.b.g.n0(fqa.c);
                                v7h.m0(uu5Var6.s, i, i2);
                                uu5Var6.H.t();
                            } else {
                                uu5Var6.a0();
                            }
                        }
                    }
                    if (uu5Var6.y && uu5Var6.H.i == uu5Var6.z) {
                        uu5Var6.z = -1;
                        z = false;
                        uu5Var6.y = false;
                    } else {
                        z = false;
                    }
                    uu5Var6.r(z);
                } else {
                    uu5Var6.b0();
                }
                return woiVar;
            case 10:
                w56 w56Var = (w56) obj3;
                de0 de0Var = (de0) obj4;
                w04 w04Var = (w04) obj;
                g63 g63Var2 = (g63) obj2;
                if (g63.h(g63Var2.a) == Integer.MAX_VALUE) {
                    m17.a("LazyVerticalGrid's width should be bound by parent.");
                }
                int iH = g63.h(g63Var2.a);
                int[] iArrX1 = ql2.x1(w56Var.a(w04Var, iH, w04Var.N0(de0Var.a())));
                int[] iArr = new int[iArrX1.length];
                de0Var.e(w04Var, iH, iArrX1, eh7.q, iArr);
                return new pq6(iArrX1, iArr, true ? 1 : 0);
            case 11:
                km7 km7Var = (km7) obj3;
                jm7 jm7Var = (jm7) obj4;
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (uu5Var7.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    lm7 lm7Var = (lm7) km7Var.b.b();
                    int iE = jm7Var.c;
                    Object obj5 = jm7Var.a;
                    if ((iE >= lm7Var.b() || !lm7Var.a(iE).equals(obj5)) && (iE = lm7Var.e(obj5)) != -1) {
                        jm7Var.c = iE;
                    }
                    int i3 = iE;
                    if (i3 != -1) {
                        uu5Var7.i0(-1664741271);
                        leg.N(lm7Var, km7Var.a, i3, jm7Var.a, uu5Var7, 0);
                        uu5Var7.r(false);
                    } else {
                        uu5Var7.i0(-1664505826);
                        uu5Var7.r(false);
                    }
                    boolean zI3 = uu5Var7.i(jm7Var);
                    Object objT5 = uu5Var7.T();
                    if (zI3 || objT5 == jy1Var) {
                        objT5 = new pn6(jm7Var, (byte) 5);
                        uu5Var7.t0(objT5);
                    }
                    jn4.c(obj5, (gt5) objT5, uu5Var7);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 12:
                return ((nm7) obj4).a(new om7((km7) obj3, (xdg) obj), ((g63) obj2).a);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                cz2 cz2Var2 = (cz2) obj3;
                ho7 ho7Var = (ho7) obj4;
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (uu5Var8.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    cz2Var2.g(ho7Var, uu5Var8, 0);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 14:
                ((Integer) obj2).getClass();
                wc8.a((puc) obj3, (cz2) obj4, (uu5) obj, nal.K(49));
                return woiVar;
            case 15:
                ((Integer) obj2).getClass();
                zc8.a((y2g) obj3, (cz2) obj4, (uu5) obj, nal.K(49));
                return woiVar;
            case 16:
                final MainActivity mainActivity = (MainActivity) obj3;
                final pbe pbeVar = (pbe) obj4;
                uu5 uu5Var9 = (uu5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                int i4 = MainActivity.M0;
                if (uu5Var9.Y(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    final e4a e4aVarB = zsk.B(mainActivity.t().o, uu5Var9);
                    boolean zF = uu5Var9.f(((zy0) e4aVarB.getValue()).a);
                    Object objT6 = uu5Var9.T();
                    Object obj6 = objT6;
                    if (zF || objT6 == jy1Var) {
                        ((zy0) e4aVarB.getValue()).c.d(mainActivity);
                        Long lValueOf = Long.valueOf(((zy0) e4aVarB.getValue()).a);
                        uu5Var9.t0(lValueOf);
                        obj6 = lValueOf;
                    }
                    ((Number) obj6).longValue();
                    Object objT7 = uu5Var9.T();
                    Object obj7 = objT7;
                    if (objT7 == jy1Var) {
                        Long lValueOf2 = Long.valueOf(((zy0) e4aVarB.getValue()).a);
                        uu5Var9.t0(lValueOf2);
                        obj7 = lValueOf2;
                    }
                    final long jLongValue = ((Number) obj7).longValue();
                    Object objT8 = uu5Var9.T();
                    Object obj8 = objT8;
                    if (objT8 == jy1Var) {
                        f4b f4bVarB = tl8.B(Long.valueOf(((zy0) e4aVarB.getValue()).a));
                        uu5Var9.t0(f4bVarB);
                        obj8 = f4bVarB;
                    }
                    final e4a e4aVar5 = (e4a) obj8;
                    l7h l7hVar = mainActivity.T;
                    ja3 ja3Var2 = null;
                    if (l7hVar == null) {
                        e77.X("themePreferencesManager");
                        throw null;
                    }
                    e4a e4aVarZ = zsk.z(l7hVar.c, q6h.x, uu5Var9, 48);
                    l7h l7hVar2 = mainActivity.T;
                    if (l7hVar2 == null) {
                        e77.X("themePreferencesManager");
                        throw null;
                    }
                    e4a e4aVarZ2 = zsk.z(l7hVar2.d, i4.u, uu5Var9, 48);
                    l7h l7hVar3 = mainActivity.T;
                    if (l7hVar3 == null) {
                        e77.X("themePreferencesManager");
                        throw null;
                    }
                    e4a e4aVarZ3 = zsk.z(l7hVar3.e, j7a.u, uu5Var9, 48);
                    ia5 ia5Var = mainActivity.U;
                    if (ia5Var == null) {
                        e77.X("festiveThemes");
                        throw null;
                    }
                    e4a e4aVarB2 = zsk.B(ia5Var.b(), uu5Var9);
                    Object objT9 = uu5Var9.T();
                    Object obj9 = objT9;
                    if (objT9 == jy1Var) {
                        t95 t95Var = new t95();
                        uu5Var9.t0(t95Var);
                        obj9 = t95Var;
                    }
                    final t95 t95Var2 = (t95) obj9;
                    final e4a e4aVarB3 = zsk.B(mainActivity.t().m, uu5Var9);
                    boolean zE = uu5Var9.e(((wv0) e4aVarB3.getValue()).ordinal());
                    Object objT10 = uu5Var9.T();
                    Object obj10 = objT10;
                    if (zE || objT10 == jy1Var) {
                        l5g l5gVarC = mainActivity.t().c((wv0) e4aVarB3.getValue());
                        uu5Var9.t0(l5gVarC);
                        obj10 = l5gVarC;
                    }
                    final e4a e4aVarB4 = zsk.B((l5g) obj10, uu5Var9);
                    e4a e4aVarB5 = zsk.B(mainActivity.u().d, uu5Var9);
                    ey6 ey6Var = mainActivity.a0;
                    if (ey6Var == null) {
                        e77.X("inAppReviewManager");
                        throw null;
                    }
                    e4a e4aVarB6 = zsk.B(ey6Var.f, uu5Var9);
                    Object objT11 = uu5Var9.T();
                    Object objF = objT11;
                    if (objT11 == jy1Var) {
                        objF = cg5.f(uu5Var9);
                    }
                    final cyf cyfVar = (cyf) objF;
                    Object objT12 = uu5Var9.T();
                    Object obj11 = objT12;
                    if (objT12 == jy1Var) {
                        f4b f4bVarB2 = tl8.B(null);
                        uu5Var9.t0(f4bVarB2);
                        obj11 = f4bVarB2;
                    }
                    e4a e4aVar6 = (e4a) obj11;
                    Object objT13 = uu5Var9.T();
                    Object obj12 = objT13;
                    if (objT13 == jy1Var) {
                        f4b f4bVarB3 = tl8.B(Boolean.TRUE);
                        uu5Var9.t0(f4bVarB3);
                        obj12 = f4bVarB3;
                    }
                    final e4a e4aVar7 = (e4a) obj12;
                    Object objT14 = uu5Var9.T();
                    Object obj13 = objT14;
                    if (objT14 == jy1Var) {
                        yz yzVarA = bf3.a(1.0f);
                        uu5Var9.t0(yzVarA);
                        obj13 = yzVarA;
                    }
                    yz yzVar2 = (yz) obj13;
                    Object objT15 = uu5Var9.T();
                    Object obj14 = objT15;
                    if (objT15 == jy1Var) {
                        u97[] u97VarArr = new u97[1];
                        uu5Var9.t0(u97VarArr);
                        obj14 = u97VarArr;
                    }
                    final u97[] u97VarArr2 = (u97[]) obj14;
                    boolean zI4 = uu5Var9.i(mainActivity) | uu5Var9.i(yzVar2) | uu5Var9.i(u97VarArr2);
                    Object objT16 = uu5Var9.T();
                    if (zI4 || objT16 == jy1Var) {
                        e4aVar = e4aVarB6;
                        y53Var = new y53((Object) mainActivity, (Object) yzVar2, (Object) u97VarArr2, (Object) e4aVar7, (Object) e4aVar6, (ja3) null, (byte) 1);
                        e4aVar2 = e4aVar6;
                        uu5Var9.t0(y53Var);
                    } else {
                        e4aVar = e4aVarB6;
                        y53Var = objT16;
                        e4aVar2 = e4aVar6;
                    }
                    jn4.h((ut5) y53Var, uu5Var9, woiVar);
                    rt6 rt6Var = (rt6) e4aVar2.getValue();
                    boolean zI5 = uu5Var9.i(yzVar2);
                    Object objT17 = uu5Var9.T();
                    byte b4 = 16;
                    Object obj15 = objT17;
                    if (zI5 || objT17 == jy1Var) {
                        cr crVar = new cr(b4, ja3Var2, yzVar2, e4aVar2);
                        uu5Var9.t0(crVar);
                        obj15 = crVar;
                    }
                    jn4.h((ut5) obj15, uu5Var9, rt6Var);
                    fji fjiVar = (fji) e4aVar.getValue();
                    boolean zG3 = uu5Var9.g(e4aVar) | uu5Var9.i(mainActivity);
                    Object objT18 = uu5Var9.T();
                    Object obj16 = objT18;
                    if (zG3 || objT18 == jy1Var) {
                        it7 it7Var = new it7((byte) 9, ja3Var2, e4aVar, mainActivity);
                        uu5Var9.t0(it7Var);
                        obj16 = it7Var;
                    }
                    jn4.h((ut5) obj16, uu5Var9, fjiVar);
                    String strD0 = ual.d0(R.string.update_downloaded, uu5Var9);
                    String strD1 = ual.d0(R.string.restart, uu5Var9);
                    dsi dsiVar = (dsi) e4aVarB5.getValue();
                    boolean zG4 = uu5Var9.g(e4aVarB5) | uu5Var9.i(mainActivity) | uu5Var9.g(strD0) | uu5Var9.g(strD1);
                    Object objT19 = uu5Var9.T();
                    if (zG4 || objT19 == jy1Var) {
                        yzVar = yzVar2;
                        ha haVar = new ha(mainActivity, cyfVar, strD0, strD1, e4aVarB5, null, (byte) 14);
                        uu5Var9.t0(haVar);
                        objT19 = haVar;
                    } else {
                        yzVar = yzVar2;
                    }
                    jn4.h((ut5) objT19, uu5Var9, dsiVar);
                    ba1 ba1Var = mainActivity.v().b;
                    Boolean bool2 = Boolean.TRUE;
                    e4a e4aVarZ4 = zsk.z(ba1Var, bool2, uu5Var9, 48);
                    Object[] objArr = new Object[0];
                    Object objT20 = uu5Var9.T();
                    Object obj17 = objT20;
                    if (objT20 == jy1Var) {
                        za7 za7Var = new za7((byte) 16);
                        uu5Var9.t0(za7Var);
                        obj17 = za7Var;
                    }
                    e4a e4aVar8 = (e4a) bf3.W(objArr, (et5) obj17, uu5Var9, 48);
                    Boolean bool3 = (Boolean) e4aVarZ4.getValue();
                    bool3.getClass();
                    boolean zG5 = uu5Var9.g(e4aVarZ4) | uu5Var9.g(e4aVar8) | uu5Var9.i(mainActivity);
                    Object objT21 = uu5Var9.T();
                    if (zG5 || objT21 == jy1Var) {
                        iw1 iw1Var = new iw1(mainActivity, e4aVarZ4, e4aVar8, null, (byte) 17);
                        r8 = 0;
                        uu5Var9.t0(iw1Var);
                        objT21 = iw1Var;
                    } else {
                        r8 = 0;
                    }
                    jn4.h((ut5) objT21, uu5Var9, bool3);
                    ca1 ca1Var = mainActivity.g0;
                    if (ca1Var == null) {
                        e77.X("badgePreferencesManager");
                        throw r8;
                    }
                    final e4a e4aVarB7 = zsk.B(ca1Var.c, uu5Var9);
                    mgg mggVar = mainActivity.j0;
                    if (mggVar == null) {
                        e77.X("supportPromptManager");
                        throw r8;
                    }
                    final e4a e4aVarB8 = zsk.B(mggVar.f, uu5Var9);
                    final e4a e4aVarZ5 = zsk.z(mainActivity.r().c, bool2, uu5Var9, 48);
                    final e4a e4aVarZ6 = zsk.z(mainActivity.r().d, bool2, uu5Var9, 48);
                    e4a e4aVarZ7 = zsk.z(mainActivity.r().e, bool2, uu5Var9, 48);
                    final e4a e4aVarZ8 = zsk.z(mainActivity.r().g, bool2, uu5Var9, 48);
                    if (((Boolean) e4aVarZ7.getValue()).booleanValue()) {
                        uu5Var9.i0(-596360964);
                        l76Var = (l76) uu5Var9.k(x13.h);
                        uu5Var9.r(false);
                    } else {
                        uu5Var9.i0(-596360537);
                        uu5Var9.r(false);
                        l76Var = uba.a;
                    }
                    final l76 l76Var2 = l76Var;
                    final o7h o7hVarB = p7h.b(uu5Var9);
                    q6h q6hVar = (q6h) e4aVarZ.getValue();
                    boolean zI6 = uu5Var9.i(o7hVarB);
                    Object objT22 = uu5Var9.T();
                    Object obj18 = objT22;
                    if (zI6 || objT22 == jy1Var) {
                        tf1 tf1Var = new tf1(o7hVarB, r8, (byte) 11);
                        uu5Var9.t0(tf1Var);
                        obj18 = tf1Var;
                    }
                    jn4.h((ut5) obj18, uu5Var9, q6hVar);
                    p6h.a((q6h) e4aVarZ.getValue(), (i4) e4aVarZ2.getValue(), (wv0) e4aVarB3.getValue(), (j7a) e4aVarZ3.getValue(), (y95) e4aVarB2.getValue(), ul8.N(417279712, new ut5() { // from class: uh8
                        @Override // defpackage.ut5
                        public final Object p(Object obj19, Object obj20) {
                            uu5 uu5Var10 = (uu5) obj19;
                            int iIntValue10 = ((Integer) obj20).intValue();
                            int i5 = MainActivity.M0;
                            if (uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                                zk4 zk4Var = zl9.a;
                                final MainActivity mainActivity2 = mainActivity;
                                gc0 gc0Var = mainActivity2.V;
                                if (gc0Var == null) {
                                    e77.X("viewModelFactory");
                                    throw null;
                                }
                                ggc ggcVarA = zk4Var.a(gc0Var);
                                zk4 zk4VarE = w95.e();
                                final t95 t95Var3 = t95Var2;
                                ggc ggcVarA2 = zk4VarE.a(t95Var3);
                                zk4 zk4VarA = p7h.a();
                                final o7h o7hVar = o7hVarB;
                                ggc ggcVarA3 = zk4VarA.a(o7hVar);
                                zk4 zk4Var2 = f5d.a;
                                Boolean bool4 = (Boolean) e4aVarB4.getValue();
                                bool4.getClass();
                                ggc ggcVarA4 = zk4Var2.a(bool4);
                                zk4 zk4Var3 = pf9.a;
                                of9 of9Var = mainActivity2.b0;
                                if (of9Var == null) {
                                    e77.X("mediaStatusStore");
                                    throw null;
                                }
                                ggc ggcVarA5 = zk4Var3.a(of9Var);
                                zk4 zk4Var4 = vi3.a;
                                ui3 ui3Var = mainActivity2.e0;
                                if (ui3Var == null) {
                                    e77.X("customImageStore");
                                    throw null;
                                }
                                ggc ggcVarA6 = zk4Var4.a(ui3Var);
                                ggc ggcVarA7 = rb1.a.a((sb1) e4aVarB7.getValue());
                                zk4 zk4Var5 = eze.a;
                                Boolean bool5 = (Boolean) e4aVarZ5.getValue();
                                bool5.getClass();
                                ggc ggcVarA8 = zk4Var5.a(bool5);
                                zk4 zk4Var6 = gy6.a;
                                Boolean bool6 = (Boolean) e4aVarZ6.getValue();
                                bool6.getClass();
                                ggc ggcVarA9 = zk4Var6.a(bool6);
                                ggc ggcVarA10 = x13.h.a(l76Var2);
                                zk4 zk4Var7 = op2.d;
                                yr2 yr2Var = mainActivity2.f0;
                                if (yr2Var == null) {
                                    e77.X("commentTranslator");
                                    throw null;
                                }
                                ggc ggcVarA11 = zk4Var7.a(yr2Var);
                                zk4 zk4Var8 = op2.b;
                                Object objT23 = uu5Var10.T();
                                jy1 jy1Var2 = a13.a;
                                if (objT23 == jy1Var2) {
                                    objT23 = new mzf();
                                    uu5Var10.t0(objT23);
                                }
                                ggc ggcVarA12 = zk4Var8.a((mzf) objT23);
                                zk4 zk4Var9 = op2.a;
                                final e4a e4aVar9 = e4aVarB3;
                                ggc ggcVarA13 = zk4Var9.a(((wv0) e4aVar9.getValue()) == wv0.x ? mp2.t : mp2.q);
                                zk4 zk4Var10 = ktc.a;
                                gw0 gw0Var = mainActivity2.w0;
                                if (gw0Var == null) {
                                    e77.X("backendCapabilities");
                                    throw null;
                                }
                                wv0 wv0Var = (wv0) e4aVar9.getValue();
                                Set set = gw0.b;
                                ggc ggcVarA14 = zk4Var10.a(Boolean.valueOf(gw0Var.b(wv0Var, ty1.D, null)));
                                ggc ggcVarA15 = n86.a.a(Boolean.valueOf(((Boolean) e4aVarZ8.getValue()).booleanValue() && g86.a));
                                ggc ggcVarA16 = dy5.a.a(n86.o(uu5Var10));
                                zk4 zk4Var11 = n86.i;
                                Object objT24 = uu5Var10.T();
                                if (objT24 == jy1Var2) {
                                    objT24 = new gy5();
                                    uu5Var10.t0(objT24);
                                }
                                ggc ggcVarA17 = zk4Var11.a((gy5) objT24);
                                zk4 zk4Var12 = lch.a;
                                bch bchVar = mainActivity2.A0;
                                if (bchVar == null) {
                                    e77.X("tipCoordinator");
                                    throw null;
                                }
                                ggc ggcVarA18 = zk4Var12.a(bchVar);
                                zk4 zk4VarD = jpi.d();
                                mpi mpiVar = mainActivity2.d0;
                                if (mpiVar == null) {
                                    e77.X("unlockStrip");
                                    throw null;
                                }
                                ggc ggcVarA19 = zk4VarD.a(mpiVar);
                                zk4 zk4Var13 = lch.b;
                                boolean zI7 = uu5Var10.i(mainActivity2);
                                Object objT25 = uu5Var10.T();
                                if (zI7 || objT25 == jy1Var2) {
                                    objT25 = new nh8(mainActivity2, (byte) 0);
                                    uu5Var10.t0(objT25);
                                }
                                ggc ggcVarA20 = zk4Var13.a((et5) objT25);
                                ggc ggcVarA21 = qf2.e.a(mainActivity2.H0);
                                zk4 zk4Var14 = lch.c;
                                boolean zI8 = uu5Var10.i(mainActivity2);
                                Object objT26 = uu5Var10.T();
                                if (zI8 || objT26 == jy1Var2) {
                                    objT26 = new nh8(mainActivity2, (byte) 1);
                                    uu5Var10.t0(objT26);
                                }
                                ggc ggcVarA22 = zk4Var14.a((et5) objT26);
                                zk4 zk4Var15 = lch.d;
                                boolean zI9 = uu5Var10.i(mainActivity2);
                                Object objT27 = uu5Var10.T();
                                if (zI9 || objT27 == jy1Var2) {
                                    objT27 = new nh8(mainActivity2, (byte) 2);
                                    uu5Var10.t0(objT27);
                                }
                                ggc[] ggcVarArr = {ggcVarA, ggcVarA2, ggcVarA3, ggcVarA4, ggcVarA5, ggcVarA6, ggcVarA7, ggcVarA8, ggcVarA9, ggcVarA10, ggcVarA11, ggcVarA12, ggcVarA13, ggcVarA14, ggcVarA15, ggcVarA16, ggcVarA17, ggcVarA18, ggcVarA19, ggcVarA20, ggcVarA21, ggcVarA22, zk4Var15.a((et5) objT27)};
                                final e4a e4aVar10 = e4aVarB;
                                final u97[] u97VarArr3 = u97VarArr2;
                                final yz yzVar3 = yzVar;
                                final cyf cyfVar2 = cyfVar;
                                final long j = jLongValue;
                                final e4a e4aVar11 = e4aVar5;
                                final pbe pbeVar2 = pbeVar;
                                final e4a e4aVar12 = e4aVar2;
                                final e4a e4aVar13 = e4aVar7;
                                final e4a e4aVar14 = e4aVarB8;
                                ick.d(ggcVarArr, ul8.N(-1212132448, new ut5() { // from class: oh8
                                    @Override // defpackage.ut5
                                    public final Object p(Object obj21, Object obj22) {
                                        uu5 uu5Var11 = (uu5) obj21;
                                        int iIntValue11 = ((Integer) obj22).intValue();
                                        int i6 = MainActivity.M0;
                                        if (uu5Var11.Y(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                                            sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
                                            zk4 zk4Var16 = p7h.a;
                                            sr9VarD.getClass();
                                            o7h o7hVar2 = o7hVar;
                                            o7hVar2.getClass();
                                            sr9 sr9VarT = bv3.t(rjg.b(sr9VarD, Boolean.valueOf((((j56) o7hVar2.b.getValue()) == null && ((rt6) o7hVar2.c.getValue()) == null) ? false : true), new aa(o7hVar2, (byte) 11)), new tof((Object) o7hVar2, (byte) 21));
                                            long j2 = ((pl8) uu5Var11.k(sl8.a)).a.n;
                                            final MainActivity mainActivity3 = mainActivity2;
                                            final e4a e4aVar15 = e4aVar10;
                                            final u97[] u97VarArr4 = u97VarArr3;
                                            final yz yzVar4 = yzVar3;
                                            final cyf cyfVar3 = cyfVar2;
                                            final t95 t95Var4 = t95Var3;
                                            final long j3 = j;
                                            final e4a e4aVar16 = e4aVar11;
                                            final e4a e4aVar17 = e4aVar9;
                                            final pbe pbeVar3 = pbeVar2;
                                            final e4a e4aVar18 = e4aVar12;
                                            final e4a e4aVar19 = e4aVar13;
                                            final e4a e4aVar20 = e4aVar14;
                                            gjg.a(sr9VarT, null, j2, 0L, 0.0f, 0.0f, null, ul8.N(168332219, new ut5() { // from class: ph8
                                                /* JADX WARN: Code duplicated, block: B:48:0x01d5  */
                                                /* JADX WARN: Multi-variable type inference failed */
                                                /* JADX WARN: Type inference failed for: r10v2, types: [uu5] */
                                                /* JADX WARN: Type inference failed for: r10v4, types: [uu5] */
                                                /* JADX WARN: Type inference failed for: r10v5, types: [uu5] */
                                                /* JADX WARN: Type inference failed for: r10v6 */
                                                /* JADX WARN: Type inference failed for: r10v7 */
                                                /* JADX WARN: Type inference failed for: r10v8 */
                                                /* JADX WARN: Type inference failed for: r10v9 */
                                                /* JADX WARN: Type inference failed for: r1v11 */
                                                /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.String] */
                                                /* JADX WARN: Type inference failed for: r1v60 */
                                                /* JADX WARN: Type inference failed for: r32v0, types: [java.lang.Throwable] */
                                                /* JADX WARN: Type inference failed for: r32v1, types: [java.lang.Throwable] */
                                                /* JADX WARN: Type inference failed for: r3v21, types: [boolean] */
                                                /* JADX WARN: Type inference failed for: r3v22, types: [boolean] */
                                                /* JADX WARN: Type inference failed for: r3v23 */
                                                /* JADX WARN: Type inference failed for: r3v24 */
                                                @Override // defpackage.ut5
                                                public final Object p(Object obj23, Object obj24) {
                                                    long j4;
                                                    e4a e4aVar21;
                                                    int i7;
                                                    Object obj25;
                                                    MainActivity mainActivity4;
                                                    uc2 uc2Var;
                                                    ?? Z;
                                                    boolean z3;
                                                    Object obj26;
                                                    e4a e4aVar22;
                                                    cyf cyfVar4;
                                                    MainActivity mainActivity5;
                                                    e4a e4aVar23;
                                                    MainActivity mainActivity6;
                                                    rg1 rg1Var;
                                                    ?? r10;
                                                    pr9 pr9Var;
                                                    cyf cyfVar5;
                                                    boolean z4;
                                                    float f;
                                                    cyf cyfVar6;
                                                    boolean z5;
                                                    Object obj27;
                                                    gri griVar;
                                                    Object obj28;
                                                    byte b5;
                                                    Object obj29;
                                                    ?? r11;
                                                    ?? r3;
                                                    e00 e00Var = akd.w;
                                                    e00 e00Var2 = akd.z;
                                                    e00 e00Var3 = akd.x;
                                                    e00 e00Var4 = akd.y;
                                                    uu5 uu5Var12 = (uu5) obj23;
                                                    int iIntValue12 = ((Integer) obj24).intValue();
                                                    int i8 = MainActivity.M0;
                                                    rg1 rg1Var2 = xe8.u;
                                                    boolean zY = uu5Var12.Y(iIntValue12 & 1, (iIntValue12 & 3) != 2);
                                                    woi woiVar2 = woi.a;
                                                    if (!zY) {
                                                        uu5Var12.b0();
                                                        return woiVar2;
                                                    }
                                                    pr9 pr9Var2 = pr9.q;
                                                    sr9 sr9VarD2 = ttf.d(pr9Var2, 1.0f);
                                                    MainActivity mainActivity7 = mainActivity3;
                                                    boolean zI10 = uu5Var12.i(mainActivity7);
                                                    Object objT28 = uu5Var12.T();
                                                    jy1 jy1Var3 = a13.a;
                                                    Object obj30 = objT28;
                                                    if (zI10 || objT28 == jy1Var3) {
                                                        nh8 nh8Var = new nh8(mainActivity7, (byte) 3);
                                                        uu5Var12.t0(nh8Var);
                                                        obj30 = nh8Var;
                                                    }
                                                    et5 et5Var3 = (et5) obj30;
                                                    et5Var3.getClass();
                                                    View view = (View) uu5Var12.k(st.f);
                                                    boolean zG6 = uu5Var12.g(view);
                                                    Object objT29 = uu5Var12.T();
                                                    if (zG6 || objT29 == jy1Var3) {
                                                        view.getClass();
                                                        View rootView = view.getRootView();
                                                        Object tag = rootView.getTag(R.id.metricsStateHolder);
                                                        if (tag == null) {
                                                            tbb tbbVar = new tbb();
                                                            rootView.setTag(R.id.metricsStateHolder, tbbVar);
                                                            tag = tbbVar;
                                                        }
                                                        o97 o97Var = new o97(et5Var3, (tbb) tag);
                                                        uu5Var12.t0(o97Var);
                                                        objT29 = o97Var;
                                                    }
                                                    sr9 sr9VarL = e77.L(sr9VarD2, (o97) objT29, null);
                                                    wa9 wa9VarC = tn1.c(rg1Var2, false);
                                                    int iHashCode = Long.hashCode(uu5Var12.U);
                                                    scb scbVarM = uu5Var12.m();
                                                    sr9 sr9VarF0 = v7h.f0(uu5Var12, sr9VarL);
                                                    u03.d.getClass();
                                                    uu5Var12.m0();
                                                    boolean z6 = uu5Var12.T;
                                                    za7 za7Var2 = ci7.l0;
                                                    if (z6) {
                                                        uu5Var12.l(za7Var2);
                                                    } else {
                                                        uu5Var12.w0();
                                                    }
                                                    tl8.P(e00Var4, uu5Var12, wa9VarC);
                                                    tl8.P(e00Var3, uu5Var12, scbVarM);
                                                    tb2.x(iHashCode, uu5Var12, e00Var2, uu5Var12);
                                                    tl8.P(e00Var, uu5Var12, sr9VarF0);
                                                    wzi wziVarA = zl9.a(uu5Var12);
                                                    m7a m7aVar = (m7a) d26.R(r1d.a(m7a.class), wziVarA, null, (szi) uu5Var12.k(zl9.a), v76.I(wziVarA), uu5Var12);
                                                    n5g n5gVar = m7aVar.g;
                                                    kzf kzfVar = m7aVar.e;
                                                    e4a e4aVarB9 = zsk.B(n5gVar, uu5Var12);
                                                    e4a e4aVar24 = e4aVar15;
                                                    Long lValueOf3 = Long.valueOf(((zy0) e4aVar24.getValue()).a);
                                                    boolean zI11 = uu5Var12.i(mainActivity7) | uu5Var12.g(e4aVar24) | uu5Var12.i(m7aVar);
                                                    Object objT30 = uu5Var12.T();
                                                    long j5 = j3;
                                                    e4a e4aVar25 = e4aVar16;
                                                    if (zI11 || objT30 == jy1Var3) {
                                                        objT30 = new zh8(mainActivity7, j5, m7aVar, e4aVar24, e4aVar25, null);
                                                        j4 = j5;
                                                        e4aVar21 = e4aVar25;
                                                        uu5Var12.t0(objT30);
                                                    } else {
                                                        e4aVar21 = e4aVar25;
                                                        j4 = j5;
                                                    }
                                                    jn4.h((ut5) objT30, uu5Var12, lValueOf3);
                                                    boolean zI12 = uu5Var12.i(mainActivity7);
                                                    Object objT31 = uu5Var12.T();
                                                    if (zI12 || objT31 == jy1Var3) {
                                                        i7 = 0;
                                                        ci8 ci8Var = new ci8(mainActivity7, null, false ? 1 : 0);
                                                        uu5Var12.t0(ci8Var);
                                                        obj25 = ci8Var;
                                                    } else {
                                                        i7 = 0;
                                                        obj25 = objT31;
                                                    }
                                                    jn4.h((ut5) obj25, uu5Var12, woiVar2);
                                                    Object[] objArr2 = new Object[i7];
                                                    Object objT32 = uu5Var12.T();
                                                    Object obj31 = objT32;
                                                    if (objT32 == jy1Var3) {
                                                        n08 n08Var = new n08((byte) 27);
                                                        uu5Var12.t0(n08Var);
                                                        obj31 = n08Var;
                                                    }
                                                    e4a e4aVar26 = (e4a) bf3.W(objArr2, (et5) obj31, uu5Var12, 48);
                                                    Object objT0 = ql2.T0(kzfVar);
                                                    boolean zI13 = uu5Var12.i(m7aVar) | uu5Var12.g(e4aVar26) | uu5Var12.i(mainActivity7);
                                                    Object objT33 = uu5Var12.T();
                                                    if (zI13 || objT33 == jy1Var3) {
                                                        objT33 = new iw1(m7aVar, mainActivity7, e4aVar26, null, (byte) 18);
                                                        mainActivity4 = mainActivity7;
                                                        uc2Var = null;
                                                        uu5Var12.t0(objT33);
                                                    } else {
                                                        mainActivity4 = mainActivity7;
                                                        uc2Var = null;
                                                    }
                                                    jn4.h((ut5) objT33, uu5Var12, objT0);
                                                    uc2 uc2Var2 = (uc2) ql2.T0(kzfVar);
                                                    if (uc2Var2 == null) {
                                                        Z = uc2Var;
                                                    } else {
                                                        if (uc2Var2 instanceof ond) {
                                                            uc2Var2 = uc2Var;
                                                        }
                                                        if (uc2Var2 != null) {
                                                            Z = v76.Z(uc2Var2);
                                                        } else {
                                                            Z = uc2Var;
                                                        }
                                                    }
                                                    if (Z == 0) {
                                                        uu5Var12.i0(2111737777);
                                                        z3 = false;
                                                    } else {
                                                        z3 = false;
                                                        uu5Var12.i0(2111737778);
                                                        as4.q(0, uu5Var12, Z);
                                                    }
                                                    uu5Var12.r(z3);
                                                    f4b f4bVar = mainActivity4.D0;
                                                    f4b f4bVar2 = mainActivity4.E0;
                                                    hri hriVar = mainActivity4.x0;
                                                    if (hriVar == null) {
                                                        ?? r32 = uc2Var;
                                                        e77.X("updateAnnouncementManager");
                                                        throw r32;
                                                    }
                                                    e4a e4aVarB10 = zsk.B(hriVar.b, uu5Var12);
                                                    f41 f41Var = mainActivity4.y0;
                                                    if (f41Var == null) {
                                                        ?? r33 = uc2Var;
                                                        e77.X("backupFolderPromptManager");
                                                        throw r33;
                                                    }
                                                    e4a e4aVarB11 = zsk.B(f41Var.i, uu5Var12);
                                                    la0 la0Var = mainActivity4.z0;
                                                    if (la0Var == null) {
                                                        e77.X("appIconLapseNotice");
                                                        throw null;
                                                    }
                                                    e4a e4aVarB12 = zsk.B(la0Var.c, uu5Var12);
                                                    pae paeVar = mainActivity4.B0;
                                                    if (paeVar == null) {
                                                        e77.X("sessionExpiryManager");
                                                        throw null;
                                                    }
                                                    woi woiVar3 = woiVar2;
                                                    e4a e4aVarZ9 = zsk.z(paeVar.d, null, uu5Var12, 48);
                                                    Boolean bool7 = (Boolean) e4aVarB11.getValue();
                                                    bool7.getClass();
                                                    boolean zG7 = uu5Var12.g(e4aVarB11) | uu5Var12.i(mainActivity4);
                                                    Object objT34 = uu5Var12.T();
                                                    if (zG7 || objT34 == jy1Var3) {
                                                        p6 p6Var = new p6((byte) 26, null, mainActivity4, e4aVarB11);
                                                        uu5Var12.t0(p6Var);
                                                        obj26 = p6Var;
                                                    } else {
                                                        obj26 = objT34;
                                                    }
                                                    jn4.h((ut5) obj26, uu5Var12, bool7);
                                                    boolean z7 = (((wv0) f4bVar2.getValue()) == null && ((gri) e4aVarB10.getValue()) == null && !((Boolean) e4aVarB11.getValue()).booleanValue() && !((Boolean) e4aVarB12.getValue()).booleanValue() && ((wv0) e4aVarZ9.getValue()) == null) ? false : true;
                                                    boolean zI14 = uu5Var12.i(mainActivity4) | uu5Var12.h(z7);
                                                    Object objT35 = uu5Var12.T();
                                                    Object obj32 = objT35;
                                                    if (zI14 || objT35 == jy1Var3) {
                                                        se1 se1Var = new se1(mainActivity4, z7);
                                                        uu5Var12.t0(se1Var);
                                                        obj32 = se1Var;
                                                    }
                                                    jn4.p((et5) obj32, uu5Var12);
                                                    String strD2 = ual.d0(R.string.deep_link_resolution_failed, uu5Var12);
                                                    String strD3 = ual.d0(R.string.backend_set_as_active_disabled_hint, uu5Var12);
                                                    String strD4 = ual.d0(R.string.backup_prompt_enabled_confirmation, uu5Var12);
                                                    Object objT36 = uu5Var12.T();
                                                    Object obj33 = objT36;
                                                    if (objT36 == jy1Var3) {
                                                        f4b f4bVarB4 = tl8.B(Boolean.FALSE);
                                                        uu5Var12.t0(f4bVarB4);
                                                        obj33 = f4bVarB4;
                                                    }
                                                    e4a e4aVar27 = (e4a) obj33;
                                                    boolean z8 = z7;
                                                    pg pgVar = new pg((byte) 0);
                                                    boolean zI15 = uu5Var12.i(mainActivity4) | uu5Var12.g(strD4);
                                                    Object objT37 = uu5Var12.T();
                                                    MainActivity mainActivity8 = mainActivity4;
                                                    cyf cyfVar7 = cyfVar3;
                                                    if (zI15 || objT37 == jy1Var3) {
                                                        objT37 = new mf((Object) mainActivity8, (Object) e4aVar27, (Object) cyfVar7, (Object) strD4, (byte) 19);
                                                        e4aVar22 = e4aVar27;
                                                        cyfVar4 = cyfVar7;
                                                        uu5Var12.t0(objT37);
                                                    } else {
                                                        cyfVar4 = cyfVar7;
                                                        e4aVar22 = e4aVar27;
                                                    }
                                                    ti8 ti8VarA0 = qgl.a0(pgVar, (gt5) objT37, uu5Var12);
                                                    Intent intent = (Intent) f4bVar.getValue();
                                                    e4a e4aVar28 = e4aVar22;
                                                    Boolean bool8 = (Boolean) e4aVarB9.getValue();
                                                    bool8.getClass();
                                                    boolean zG8 = uu5Var12.g(e4aVarB9) | uu5Var12.g(f4bVar) | uu5Var12.i(mainActivity8) | uu5Var12.g(strD2) | uu5Var12.i(m7aVar);
                                                    Object objT38 = uu5Var12.T();
                                                    if (zG8 || objT38 == jy1Var3) {
                                                        mainActivity5 = mainActivity8;
                                                        objT38 = new fd6(mainActivity5, cyfVar4, strD2, m7aVar, e4aVarB9, f4bVar, null);
                                                        e4aVar23 = e4aVarB9;
                                                        uu5Var12.t0(objT38);
                                                    } else {
                                                        e4aVar23 = e4aVarB9;
                                                        mainActivity5 = mainActivity8;
                                                    }
                                                    jn4.i(intent, bool8, (ut5) objT38, uu5Var12);
                                                    wv0 wv0Var2 = (wv0) f4bVar2.getValue();
                                                    if (wv0Var2 == null) {
                                                        uu5Var12.i0(2117364370);
                                                        uu5Var12.r(false);
                                                        mainActivity6 = mainActivity5;
                                                    } else {
                                                        uu5Var12.i0(2117364371);
                                                        MainActivity mainActivity9 = mainActivity5;
                                                        cyf cyfVar8 = cyfVar4;
                                                        mainActivity6 = mainActivity9;
                                                        cyfVar4 = cyfVar8;
                                                        n86.c(ul8.N(667909372, new ob(wv0Var2, mainActivity5.t().b(wv0Var2), mainActivity9, strD3, cyfVar8), uu5Var12), uu5Var12, 6);
                                                        uu5Var12.r(false);
                                                    }
                                                    if (((wv0) f4bVar2.getValue()) == null) {
                                                        uu5Var12.i0(-1455661179);
                                                        gri griVar2 = (gri) e4aVarB10.getValue();
                                                        if (griVar2 == null) {
                                                            uu5Var12.i0(2119143708);
                                                            uu5Var12.r(false);
                                                            rg1Var = rg1Var2;
                                                            r3 = 0;
                                                            r11 = uu5Var12;
                                                        } else {
                                                            uu5Var12.i0(2119143709);
                                                            uu5Var12.i0(-1455662251);
                                                            ws4 ws4Var = wv0.z;
                                                            int iQ = kk8.Q(rl2.t0(ws4Var, 10));
                                                            if (iQ < 16) {
                                                                iQ = 16;
                                                            }
                                                            LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                                                            for (Object obj34 : ws4Var) {
                                                                Boolean bool9 = (Boolean) zsk.B(mainActivity6.t().c((wv0) obj34), uu5Var12).getValue();
                                                                bool9.getClass();
                                                                linkedHashMap.put(obj34, bool9);
                                                            }
                                                            uu5Var12.r(false);
                                                            e4a e4aVar29 = e4aVar17;
                                                            wv0 wv0Var3 = (wv0) e4aVar29.getValue();
                                                            boolean zI16 = uu5Var12.i(linkedHashMap);
                                                            Object objT39 = uu5Var12.T();
                                                            Object obj35 = objT39;
                                                            if (zI16 || objT39 == jy1Var3) {
                                                                rh8 rh8Var = new rh8(linkedHashMap, (byte) 0);
                                                                uu5Var12.t0(rh8Var);
                                                                obj35 = rh8Var;
                                                            }
                                                            gt5 gt5Var2 = (gt5) obj35;
                                                            wv0Var3.getClass();
                                                            gt5Var2.getClass();
                                                            ws4 ws4Var2 = wv0.z;
                                                            g2 g2VarE = tb2.e(ws4Var2, ws4Var2);
                                                            while (true) {
                                                                if (!g2VarE.hasNext()) {
                                                                    griVar = griVar2;
                                                                    obj28 = null;
                                                                    break;
                                                                }
                                                                Object next = g2VarE.next();
                                                                griVar = griVar2;
                                                                wv0 wv0Var4 = (wv0) next;
                                                                if (wv0Var4 != wv0Var3 && ((Boolean) gt5Var2.j(wv0Var4)).booleanValue()) {
                                                                    obj28 = next;
                                                                    break;
                                                                }
                                                                griVar2 = griVar;
                                                            }
                                                            wv0 wv0Var5 = (wv0) obj28;
                                                            Object objT40 = uu5Var12.T();
                                                            Object obj36 = objT40;
                                                            if (objT40 == jy1Var3) {
                                                                h4d h4dVar = mainActivity6.p0;
                                                                if (h4dVar == null) {
                                                                    e77.X("remoteConfigManager");
                                                                    throw null;
                                                                }
                                                                List list = h4dVar.d().a;
                                                                uu5Var12.t0(list);
                                                                obj36 = list;
                                                            }
                                                            List list2 = (List) obj36;
                                                            wv0 wv0Var6 = (wv0) e4aVar29.getValue();
                                                            boolean zI17 = uu5Var12.i(mainActivity6) | uu5Var12.e(wv0Var5 == null ? -1 : wv0Var5.ordinal()) | uu5Var12.i(m7aVar);
                                                            Object objT41 = uu5Var12.T();
                                                            Object obj37 = objT41;
                                                            if (zI17 || objT41 == jy1Var3) {
                                                                sm4 sm4Var = new sm4(mainActivity6, wv0Var5, m7aVar, (byte) 16);
                                                                uu5Var12.t0(sm4Var);
                                                                obj37 = sm4Var;
                                                            }
                                                            gt5 gt5Var3 = (gt5) obj37;
                                                            boolean zI18 = uu5Var12.i(mainActivity6);
                                                            Object objT42 = uu5Var12.T();
                                                            if (zI18 || objT42 == jy1Var3) {
                                                                b5 = 0;
                                                                sh8 sh8Var = new sh8(mainActivity6, b5);
                                                                uu5Var12.t0(sh8Var);
                                                                obj29 = sh8Var;
                                                            } else {
                                                                b5 = 0;
                                                                obj29 = objT42;
                                                            }
                                                            rg1Var = rg1Var2;
                                                            ?? r4 = b5;
                                                            lri.g(griVar, list2, wv0Var6, wv0Var5, gt5Var3, (gt5) obj29, uu5Var12, 0);
                                                            ?? r12 = uu5Var12;
                                                            r12.r(r4);
                                                            r3 = r4;
                                                            r11 = r12;
                                                        }
                                                        r11.r(r3);
                                                        r10 = r11;
                                                    } else {
                                                        woiVar3 = woiVar3;
                                                        rg1Var = rg1Var2;
                                                        e00Var3 = e00Var3;
                                                        m7aVar = m7aVar;
                                                        e4aVarB11 = e4aVarB11;
                                                        cyfVar4 = cyfVar4;
                                                        za7Var2 = za7Var2;
                                                        e4aVar28 = e4aVar28;
                                                        e00Var4 = e00Var4;
                                                        mainActivity6 = mainActivity6;
                                                        uu5Var12.i0(2123032845);
                                                        uu5Var12.r(false);
                                                        r10 = uu5Var12;
                                                    }
                                                    if (((wv0) f4bVar2.getValue()) == null && ((gri) e4aVarB10.getValue()) == null && ((Boolean) e4aVarB11.getValue()).booleanValue()) {
                                                        r10.i0(2123577856);
                                                        boolean zI19 = r10.i(mainActivity6);
                                                        Object objT43 = r10.T();
                                                        if (zI19 || objT43 == jy1Var3) {
                                                            z5 = false;
                                                            ai8 ai8Var = new ai8(mainActivity6, null, false ? 1 : 0);
                                                            r10.t0(ai8Var);
                                                            obj27 = ai8Var;
                                                        } else {
                                                            z5 = false;
                                                            obj27 = objT43;
                                                        }
                                                        jn4.h((ut5) obj27, r10, woiVar3);
                                                        n86.c(ul8.N(952816656, new yd3(ti8VarA0, mainActivity6, e4aVar28, (byte) 28), r10), r10, 6);
                                                        r10.r(z5);
                                                    } else {
                                                        r10.i0(2124666669);
                                                        r10.r(false);
                                                    }
                                                    if (((wv0) f4bVar2.getValue()) == null && ((gri) e4aVarB10.getValue()) == null && !((Boolean) e4aVarB11.getValue()).booleanValue()) {
                                                        r10.i0(2125002616);
                                                        n86.c(ul8.N(-379982545, new kj4(mainActivity6, m7aVar, (byte) 19), r10), r10, 6);
                                                        r10.r(false);
                                                    } else {
                                                        r10.i0(2125391821);
                                                        r10.r(false);
                                                    }
                                                    boolean zBooleanValue2 = ((Boolean) e4aVar23.getValue()).booleanValue();
                                                    yz yzVar5 = yzVar4;
                                                    e4a e4aVar30 = e4aVar18;
                                                    e4a e4aVar31 = e4aVar19;
                                                    if (zBooleanValue2 && ((Number) e4aVar21.getValue()).longValue() == ((zy0) e4aVar24.getValue()).a) {
                                                        r10.i0(2125634551);
                                                        r10.f0(-1455450835, Long.valueOf(((zy0) e4aVar24.getValue()).a));
                                                        Object objT44 = r10.T();
                                                        Object obj38 = objT44;
                                                        if (objT44 == jy1Var3) {
                                                            long j6 = ((zy0) e4aVar24.getValue()).a;
                                                            LinkedHashMap linkedHashMap2 = pbeVar3.b;
                                                            Long lValueOf4 = Long.valueOf(j6);
                                                            Object obj39 = linkedHashMap2.get(lValueOf4);
                                                            Object obj40 = obj39;
                                                            if (obj39 == null) {
                                                                Collection collectionValues = linkedHashMap2.values();
                                                                collectionValues.getClass();
                                                                Iterator it = collectionValues.iterator();
                                                                while (it.hasNext()) {
                                                                    ((uzi) it.next()).a();
                                                                }
                                                                linkedHashMap2.clear();
                                                                uzi uziVar = new uzi();
                                                                linkedHashMap2.put(lValueOf4, uziVar);
                                                                obj40 = uziVar;
                                                            }
                                                            obe obeVar = new obe((uzi) obj40);
                                                            r10.t0(obeVar);
                                                            obj38 = obeVar;
                                                        }
                                                        obe obeVar2 = (obe) obj38;
                                                        Object objT45 = r10.T();
                                                        Object obj41 = objT45;
                                                        if (objT45 == jy1Var3) {
                                                            yz yzVarA2 = bf3.a(((zy0) e4aVar24.getValue()).a == j4 ? 1.0f : 0.0f);
                                                            r10.t0(yzVarA2);
                                                            obj41 = yzVarA2;
                                                        }
                                                        yz yzVar6 = (yz) obj41;
                                                        Object objT46 = r10.T();
                                                        Object obj42 = objT46;
                                                        if (objT46 == jy1Var3) {
                                                            Boolean boolValueOf = Boolean.valueOf(((rt6) e4aVar30.getValue()) != null);
                                                            r10.t0(boolValueOf);
                                                            obj42 = boolValueOf;
                                                        }
                                                        boolean zBooleanValue3 = ((Boolean) obj42).booleanValue();
                                                        boolean zI20 = r10.i(yzVar6);
                                                        u97[] u97VarArr5 = u97VarArr4;
                                                        boolean zI21 = zI20 | r10.i(u97VarArr5) | r10.i(yzVar5);
                                                        Object objT47 = r10.T();
                                                        if (zI21 || objT47 == jy1Var3) {
                                                            objT47 = new bi8(zBooleanValue3, yzVar6, u97VarArr5, yzVar5, e4aVar30, null);
                                                            r10.t0(objT47);
                                                        }
                                                        jn4.h((ut5) objT47, r10, woiVar3);
                                                        pr9Var = pr9Var2;
                                                        sr9 sr9VarD3 = ttf.d(pr9Var, 1.0f);
                                                        boolean zI22 = r10.i(yzVar6) | r10.i(yzVar5);
                                                        Object objT48 = r10.T();
                                                        if (zI22 || objT48 == jy1Var3) {
                                                            objT48 = new mn(yzVar6, zBooleanValue3, yzVar5, e4aVar31, (byte) 5);
                                                            r10.t0(objT48);
                                                        }
                                                        sr9 sr9VarZ = ick.Z(sr9VarD3, (gt5) objT48);
                                                        wa9 wa9VarC2 = tn1.c(rg1Var, false);
                                                        int iHashCode2 = Long.hashCode(r10.U);
                                                        scb scbVarM2 = r10.m();
                                                        sr9 sr9VarF1 = v7h.f0(r10, sr9VarZ);
                                                        u03.d.getClass();
                                                        r10.m0();
                                                        if (r10.T) {
                                                            r10.l(za7Var2);
                                                        } else {
                                                            r10.w0();
                                                        }
                                                        tl8.P(e00Var4, r10, wa9VarC2);
                                                        tl8.P(e00Var3, r10, scbVarM2);
                                                        tb2.x(iHashCode2, r10, e00Var2, r10);
                                                        tl8.P(e00Var, r10, sr9VarF1);
                                                        ggc ggcVarA23 = jd8.a.a(obeVar2);
                                                        ggc ggcVarA24 = zl9.a.a((gc0) ((zy0) e4aVar24.getValue()).c.a3.getValue());
                                                        zk4 zk4Var17 = pf9.a;
                                                        of9 of9Var2 = mainActivity6.b0;
                                                        if (of9Var2 == null) {
                                                            e77.X("mediaStatusStore");
                                                            throw null;
                                                        }
                                                        ggc ggcVarA25 = zk4Var17.a(of9Var2);
                                                        zk4 zk4Var18 = vi3.a;
                                                        ui3 ui3Var2 = mainActivity6.e0;
                                                        if (ui3Var2 == null) {
                                                            e77.X("customImageStore");
                                                            throw null;
                                                        }
                                                        ggc[] ggcVarArr2 = {ggcVarA23, ggcVarA24, ggcVarA25, zk4Var18.a(ui3Var2)};
                                                        cyfVar5 = cyfVar4;
                                                        z4 = false;
                                                        ick.d(ggcVarArr2, ul8.N(141418452, new qh8(mainActivity6, m7aVar, cyfVar5, false ? 1 : 0), r10), r10, 48);
                                                        lra.x(r10, true, false, false);
                                                    } else {
                                                        pr9Var = pr9Var2;
                                                        cyfVar5 = cyfVar4;
                                                        r10.i0(2130576013);
                                                        z4 = false;
                                                        r10.r(false);
                                                    }
                                                    rt6 rt6Var2 = (rt6) e4aVar30.getValue();
                                                    if (rt6Var2 == null) {
                                                        r10.i0(2130646351);
                                                        r10.r(z4);
                                                        cyfVar6 = cyfVar5;
                                                        f = 1.0f;
                                                    } else {
                                                        r10.i0(2130646352);
                                                        f = 1.0f;
                                                        sr9 sr9VarD4 = ttf.d(pr9Var, 1.0f);
                                                        boolean zI23 = r10.i(yzVar5);
                                                        Object objT49 = r10.T();
                                                        Object obj43 = objT49;
                                                        if (zI23 || objT49 == jy1Var3) {
                                                            fu6 fu6Var = new fu6(yzVar5, e4aVar31, (byte) 17);
                                                            r10.t0(fu6Var);
                                                            obj43 = fu6Var;
                                                        }
                                                        cyfVar6 = cyfVar5;
                                                        dq4.e(rt6Var2, ick.Z(sr9VarD4, (gt5) obj43), null, s73.f, null, r10, 24624, 232);
                                                        r10.r(false);
                                                    }
                                                    n86.c(ul8.N(918987426, new vd(z8, mainActivity6, ql2.T0(kzfVar) instanceof ond, m7aVar, e4aVar20, e4aVar23), r10), r10, 6);
                                                    ick.b(cyfVar6, leg.F0(hoe.N(yn1.a.a(pr9Var, xe8.B)), 16.0f), r10, 6, 0);
                                                    ia5 ia5Var2 = mainActivity6.U;
                                                    if (ia5Var2 == null) {
                                                        e77.X("festiveThemes");
                                                        throw null;
                                                    }
                                                    w95.a(t95Var4, ia5Var2, ttf.d(pr9Var, f), r10, 392);
                                                    r10.r(true);
                                                    return woiVar3;
                                                }
                                            }, uu5Var11), uu5Var11, 12582912, 122);
                                        } else {
                                            uu5Var11.b0();
                                        }
                                        return woi.a;
                                    }
                                }, uu5Var10), uu5Var10, 48);
                            } else {
                                uu5Var10.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var9), uu5Var9, 196608);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 17:
                gca gcaVar = (gca) obj3;
                bca bcaVar = (bca) obj4;
                my1 my1Var = (my1) obj;
                j56 j56Var = (j56) obj2;
                ci7 ci7Var = gcaVar.M;
                if (ci7Var.K()) {
                    gcaVar.j0 = my1Var;
                    gcaVar.i0 = j56Var;
                    ((gt) fi7.a(ci7Var)).getSnapshotObserver().a.d(gcaVar, gca.q0, bcaVar);
                    gcaVar.m0 = false;
                } else {
                    gcaVar.m0 = true;
                }
                return woiVar;
            case 18:
                ((Integer) obj2).getClass();
                hqe.a((sr9) obj3, (cz2) obj4, (uu5) obj, nal.K(49));
                return woiVar;
            case 19:
                cz2 cz2Var3 = (cz2) obj3;
                wxf wxfVar = (wxf) obj4;
                uu5 uu5Var10 = (uu5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (uu5Var10.Y(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    wxfVar.getClass();
                    cz2Var3.g(wxfVar, uu5Var10, 0);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            default:
                et5 et5Var3 = (et5) obj4;
                et5 et5Var4 = (et5) obj3;
                uu5 uu5Var11 = (uu5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (uu5Var11.Y(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    g06.a(gq4.S(), ual.d0(R.string.support_prompt_title, uu5Var11), ual.d0(R.string.support_prompt_body, uu5Var11), null, null, ual.d0(R.string.support_prompt_action, uu5Var11), et5Var3, ual.d0(R.string.support_prompt_not_now, uu5Var11), et5Var4, false, false, false, uu5Var11, 0, 0, 3608);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ oa0(byte b, int i, qt5 qt5Var, Object obj) {
        this.q = b;
        this.t = obj;
        this.u = qt5Var;
    }

    public /* synthetic */ oa0(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }
}
