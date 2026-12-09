package defpackage;

import android.content.Context;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class s9 implements ut5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ boolean t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;

    public /* synthetic */ s9(ebg ebgVar, g8k g8kVar, k8k k8kVar, boolean z) {
        this.q = (byte) 27;
        this.u = ebgVar;
        this.v = g8kVar;
        this.w = k8kVar;
        this.t = z;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ut5
    public final Object p(Object obj, Object obj2) {
        uu5 uu5Var;
        gfd gfdVar;
        byte b = this.q;
        za7 za7Var = ci7.l0;
        byte b2 = 8;
        byte b3 = 6;
        pr9 pr9Var = pr9.q;
        jy1 jy1Var = a13.a;
        boolean z = this.t;
        boolean z2 = false;
        byte b4 = 2;
        woi woiVar = woi.a;
        Object obj3 = this.w;
        Object obj4 = this.v;
        Object obj5 = this.u;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                pa.d((w81) obj5, (qb1) obj4, this.t, (sr9) obj3, (uu5) obj, nal.K(385));
                return woiVar;
            case 1:
                wv0 wv0Var = (wv0) obj5;
                wv0 wv0Var2 = (wv0) obj4;
                zz zzVar = (zz) obj3;
                uu5 uu5Var2 = (uu5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                byte b5 = 1;
                if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                    boolean zG = uu5Var2.g(zzVar);
                    Object objT = uu5Var2.T();
                    if (zG || objT == jy1Var) {
                        objT = new cb(zzVar, b5);
                        uu5Var2.t0(objT);
                    }
                    dg.c(wv0Var, wv0Var2, this.t, ick.Z(pr9Var, (gt5) objT), false, uu5Var2, 0, 16);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 2:
                ((Integer) obj2).getClass();
                u6e.f((wv0) obj5, this.t, (et5) obj4, (et5) obj3, (uu5) obj, nal.K(3073));
                return woiVar;
            case 3:
                ((Integer) obj2).getClass();
                rpe.t((String) obj5, (et5) obj4, (sr9) obj3, this.t, (uu5) obj, nal.K(1));
                return woiVar;
            case 4:
                ((Integer) obj2).getClass();
                dbg.d((kie) obj5, (et5) obj4, this.t, (b41) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 5:
                et5 et5Var = (et5) obj5;
                ti8 ti8Var = (ti8) obj4;
                Context context = (Context) obj3;
                uu5 uu5Var3 = (uu5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (uu5Var3.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    cz2 cz2VarN = ul8.N(-861457624, new x10(b4, z), uu5Var3);
                    cz2 cz2VarN2 = ul8.N(-522954454, new a6(et5Var, (byte) 4), uu5Var3);
                    cz2 cz2VarN3 = ul8.N(-1447256109, new t31(z, ti8Var, context, z2 ? (byte) 1 : (byte) 0), uu5Var3);
                    s1b s1bVar = nqh.a;
                    v60.b(cz2VarN, null, cz2VarN2, cz2VarN3, 0.0f, null, m26.l(nqh.a(((pl8) uu5Var3.k(sl8.a)).a.n, uu5Var3, 62), uu5Var3), null, uu5Var3, 3462, 434);
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 6:
                et5 et5Var2 = (et5) obj5;
                hc3 hc3Var = (hc3) obj4;
                qx3 qx3Var = (qx3) obj3;
                uu5 uu5Var4 = (uu5) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var4, 0);
                    int iHashCode = Long.hashCode(uu5Var4.U);
                    scb scbVarM = uu5Var4.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var4, pr9Var);
                    u03.d.getClass();
                    uu5Var4.m0();
                    if (uu5Var4.T) {
                        uu5Var4.l(za7Var);
                    } else {
                        uu5Var4.w0();
                    }
                    tl8.P(akd.y, uu5Var4, bo2VarA);
                    tl8.P(akd.x, uu5Var4, scbVarM);
                    tl8.P(akd.z, uu5Var4, Integer.valueOf(iHashCode));
                    tl8.K(uu5Var4);
                    tl8.P(akd.w, uu5Var4, sr9VarF0);
                    a7e.e0(ual.d0(R.string.blocked_users_title, uu5Var4), et5Var2, uu5Var4, 0);
                    List listO = bn1.O(Boolean.FALSE, Boolean.TRUE);
                    Boolean boolValueOf = Boolean.valueOf(z);
                    boolean zI = uu5Var4.i(hc3Var) | uu5Var4.g(qx3Var);
                    Object objT2 = uu5Var4.T();
                    if (zI || objT2 == jy1Var) {
                        objT2 = new sj1(hc3Var, qx3Var, z2 ? (byte) 1 : (byte) 0);
                        uu5Var4.t0(objT2);
                    }
                    pyk.f(listO, boolValueOf, (gt5) objT2, new j5(b3), leg.H0(pr9Var, 16.0f, 0.0f, 2), uu5Var4, 24582);
                    ayc.k(uu5Var4, ttf.p(pr9Var, 8.0f));
                    uu5Var4.r(true);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 7:
                ((Integer) obj2).getClass();
                hz1.c((ze) obj5, (et5) obj4, (et5) obj3, this.t, (uu5) obj, nal.K(1));
                return woiVar;
            case 8:
                ((Integer) obj2).getClass();
                ry1.k((br2) obj5, (wv0) obj4, this.t, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 9:
                List list = (List) obj5;
                sr9 sr9Var = (sr9) obj3;
                gfd gfdVar2 = (gfd) obj4;
                uu5 uu5Var5 = (uu5) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!uu5Var5.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    uu5Var5.b0();
                } else if (!z && list.size() == 1 && (list.get(0) instanceof uq2)) {
                    uu5Var5.i0(-89138587);
                    Object obj6 = list.get(0);
                    obj6.getClass();
                    k2g.i(sr9Var, gfdVar2, ul8.N(367522177, new df2(((uq2) obj6).a, b4), uu5Var5), uu5Var5, 384, 0);
                    uu5Var5.r(false);
                } else {
                    uu5Var5.i0(-88891424);
                    bo2 bo2VarA2 = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var5, 6);
                    int iHashCode2 = Long.hashCode(uu5Var5.U);
                    scb scbVarM2 = uu5Var5.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var5, sr9Var);
                    u03.d.getClass();
                    uu5Var5.m0();
                    if (uu5Var5.T) {
                        uu5Var5.l(za7Var);
                    } else {
                        uu5Var5.w0();
                    }
                    tl8.P(akd.y, uu5Var5, bo2VarA2);
                    tl8.P(akd.x, uu5Var5, scbVarM2);
                    tl8.P(akd.z, uu5Var5, Integer.valueOf(iHashCode2));
                    tl8.K(uu5Var5);
                    Iterator itP = b3.p(uu5Var5, sr9VarF1, akd.w, 858999915, list);
                    int i = 0;
                    while (itP.hasNext()) {
                        Object next = itP.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            bn1.b0();
                            throw null;
                        }
                        vq2 vq2Var = (vq2) next;
                        uu5Var5.f0(-1746979233, Integer.valueOf(i));
                        if (vq2Var instanceof uq2) {
                            uu5Var5.i0(1678302854);
                            gfd gfdVar3 = gfdVar2;
                            uu5 uu5Var6 = uu5Var5;
                            k2g.i(null, gfdVar3, ul8.N(602260382, new t6((uq2) vq2Var, b3), uu5Var5), uu5Var6, 384, 1);
                            gfdVar = gfdVar3;
                            uu5Var = uu5Var6;
                            uu5Var.r(false);
                        } else {
                            uu5Var = uu5Var5;
                            gfdVar = gfdVar2;
                            if (!(vq2Var instanceof tq2)) {
                                throw q8k.g(-1746978108, uu5Var, false);
                            }
                            uu5Var.i0(1678576553);
                            tq2 tq2Var = (tq2) vq2Var;
                            s6e.l(true, null, tq2Var.a, true, ul8.N(-105219369, new bd2((Object) gfdVar, (Object) tq2Var, (byte) 18), uu5Var), uu5Var, 27654, 2);
                            uu5Var.r(false);
                        }
                        uu5Var.r(false);
                        gfdVar2 = gfdVar;
                        uu5Var5 = uu5Var;
                        i = i2;
                    }
                    lra.x(uu5Var5, false, true, false);
                }
                return woiVar;
            case 10:
                ((Integer) obj2).getClass();
                hz1.l((dtg) obj5, (wv0) obj4, this.t, (sr9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 11:
                ea6 ea6Var = (ea6) obj5;
                do7 do7Var = (do7) obj4;
                et5 et5Var3 = (et5) obj3;
                uu5 uu5Var7 = (uu5) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (uu5Var7.Y(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    m26.e(ea6Var, do7Var, ul8.N(1137679488, new o21(b4, et5Var3, z), uu5Var7), uu5Var7, 384);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 12:
                ((Integer) obj2).getClass();
                gq4.g((Double) obj5, this.t, (et5) obj4, (et5) obj3, (uu5) obj, nal.K(385));
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                ((Integer) obj2).getClass();
                qw4.o((pw7) obj5, (vtc) obj4, this.t, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 14:
                ((Integer) obj2).getClass();
                cs4.l(this.t, (et5) obj5, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(3073));
                return woiVar;
            case 15:
                ((Integer) obj2).getClass();
                xb6.a((do7) obj5, (et5) obj4, (String) obj3, this.t, (uu5) obj, nal.K(1));
                return woiVar;
            case 16:
                pz7 pz7Var = (pz7) obj5;
                Context context2 = (Context) obj4;
                gt5 gt5Var = (gt5) obj3;
                uu5 uu5Var8 = (uu5) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (uu5Var8.Y(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    String strR = e77.R(pz7Var.b, pz7Var.p, pz7Var.f, pz7Var.a, uu5Var8, 0);
                    if (strR == null) {
                        uu5Var8.i0(-411966);
                        uu5Var8.r(false);
                    } else {
                        uu5Var8.i0(-411965);
                        hv6 hv6Var = new hv6(context2);
                        hv6Var.c = strR;
                        kv6 kv6VarA = hv6Var.a();
                        String str = z ? null : pz7Var.d;
                        sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                        boolean zG2 = uu5Var8.g(gt5Var) | uu5Var8.i(pz7Var);
                        Object objT3 = uu5Var8.T();
                        if (zG2 || objT3 == jy1Var) {
                            objT3 = new fu6((Object) gt5Var, (Object) pz7Var, (byte) 13);
                            uu5Var8.t0(objT3);
                        }
                        qgl.b(kv6VarA, str, sr9VarD, null, (gt5) objT3, s73.a, uu5Var8, 384, 6, 31480);
                        uu5Var8.r(false);
                    }
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case 17:
                ((Integer) obj2).getClass();
                xg7.K((ne6) obj5, this.t, (ej9) obj4, (li9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 18:
                c3a c3aVar = (c3a) obj5;
                s0h s0hVar = (s0h) obj4;
                fje fjeVar = (fje) obj3;
                uu5 uu5Var9 = (uu5) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (uu5Var9.Y(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    g.R.g(this.t, false, c3aVar, null, s0hVar, fjeVar, 0.0f, 0.0f, uu5Var9, 100663296, 200);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 19:
                ((Integer) obj2).getClass();
                aab.a((lv1) obj5, this.t, (et5) obj4, (sr9) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 20:
                ((Integer) obj2).getClass();
                n7b.d((snc) obj5, (wv0) obj4, (et5) obj3, this.t, (uu5) obj, nal.K(1));
                return woiVar;
            case 21:
                ArrayList arrayList = (ArrayList) obj5;
                suc sucVar = (suc) obj4;
                e4a e4aVar = (e4a) obj3;
                uu5 uu5Var10 = (uu5) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (uu5Var10.Y(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    Boolean boolValueOf2 = Boolean.valueOf(z);
                    Object objT4 = uu5Var10.T();
                    if (objT4 == jy1Var) {
                        objT4 = new ysc(b2);
                        uu5Var10.t0(objT4);
                    }
                    rn3.b(boolValueOf2, null, (gt5) objT4, null, "ratingsTransition", null, ul8.N(1917358443, new vb((byte) 10, e4aVar, (Object) arrayList, (Object) sucVar), uu5Var10), uu5Var10, 1597824, 42);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 22:
                ((Integer) obj2).getClass();
                syd.w((String) obj5, (String) obj4, this.t, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 23:
                ((Integer) obj2).getClass();
                a7e.c((i4) obj5, this.t, (wv0) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
            case 24:
                ((Integer) obj2).getClass();
                c6e.c((nx4) obj5, this.t, (gt5) obj4, (sr9) obj3, (uu5) obj, nal.K(3073));
                return woiVar;
            case 25:
                ((Integer) obj2).getClass();
                z6e.y((kv6) obj5, this.t, (String) obj4, (sr9) obj3, (uu5) obj, nal.K(27649));
                return woiVar;
            case 26:
                v2 v2Var = (v2) obj5;
                e4a e4aVar2 = (e4a) obj4;
                t8g t8gVar = (t8g) obj3;
                uu5 uu5Var11 = (uu5) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (uu5Var11.Y(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    boolean zG3 = uu5Var11.g(e4aVar2);
                    Object objT5 = uu5Var11.T();
                    if (zG3 || objT5 == jy1Var) {
                        objT5 = new axe(e4aVar2, b2);
                        uu5Var11.t0(objT5);
                    }
                    c6e.Q(v2Var, this.t ? 1 : 0, (gt5) objT5, t8gVar.l, ((pl8) uu5Var11.k(sl8.a)).a.s, null, true, uu5Var11, 1572864, 32);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 27:
                ebg ebgVar = (ebg) obj5;
                g8k g8kVar = (g8k) obj4;
                k8k k8kVar = (k8k) obj3;
                uu5 uu5Var12 = (uu5) obj;
                int iIntValue10 = ((Integer) obj2).intValue();
                if (uu5Var12.Y(iIntValue10 & 1, (iIntValue10 & 3) != 2)) {
                    vbb.L(k2g.w(wj7.Z(cz1.T(k2g.t(a7e.V0(a7e.L0(tx5.a), 56.0f), new cx(ebgVar.a.c)), 16.0f), 14.0f, 0.0f), xuh.y((Context) uu5Var12.k(v13.b), "cinopsys://profile")), 1, ul8.N(-693048752, new w52((Object) g8kVar, (Object) k8kVar, (Object) ebgVar, this.t, (byte) 9), uu5Var12), uu5Var12, 3072, 2);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 28:
                k8k k8kVar2 = (k8k) obj5;
                Integer num = (Integer) obj4;
                ebg ebgVar2 = (ebg) obj3;
                uu5 uu5Var13 = (uu5) obj;
                int iIntValue11 = ((Integer) obj2).intValue();
                if (uu5Var13.Y(iIntValue11 & 1, (iIntValue11 & 3) != 2)) {
                    if (z) {
                        uu5Var13.i0(-514503673);
                        pbg.c.w(R.drawable.widget_streak_today_ring, 11, 22, k8kVar2.c(), uu5Var13, 25008);
                    } else {
                        uu5Var13.i0(1230314905);
                    }
                    uu5Var13.r(false);
                    if (num == null) {
                        uu5Var13.i0(-514498714);
                        pbg.c.w(R.drawable.widget_streak_day_future, 7, 18, k8kVar2.c(), uu5Var13, 25008);
                        uu5Var13.r(false);
                    } else if (num.intValue() > 0 && z) {
                        uu5Var13.i0(-514494876);
                        pbg.c.w(R.drawable.widget_streak_day, 7, 18, ebgVar2.a.e, uu5Var13, 25008);
                        uu5Var13.r(false);
                    } else if (num.intValue() > 0) {
                        uu5Var13.i0(-514491388);
                        pbg.c.w(R.drawable.widget_streak_day_done, 7, 18, k8kVar2.c(), uu5Var13, 25008);
                        uu5Var13.r(false);
                    } else {
                        uu5Var13.i0(1230745526);
                        pbg pbgVar = pbg.c;
                        pbgVar.w(R.drawable.widget_streak_day_empty, 7, 18, k8kVar2.c(), uu5Var13, 25008);
                        if (z) {
                            uu5Var13.i0(-514483124);
                            pbgVar.w(R.drawable.widget_streak_day_outline, 7, 18, ebgVar2.a.e, uu5Var13, 25008);
                        } else {
                            uu5Var13.i0(1230956729);
                        }
                        uu5Var13.r(false);
                        uu5Var13.r(false);
                    }
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            default:
                ((Integer) obj2).getClass();
                mhg.j(this.t, (String) obj5, (Set) obj4, (et5) obj3, (uu5) obj, nal.K(1));
                return woiVar;
        }
    }

    public /* synthetic */ s9(Object obj, Object obj2, Object obj3, boolean z, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
        this.t = z;
    }

    public /* synthetic */ s9(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = z;
        this.w = obj3;
    }

    public /* synthetic */ s9(Object obj, Object obj2, boolean z, Object obj3, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.v = obj2;
        this.t = z;
        this.w = obj3;
    }

    public /* synthetic */ s9(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.u = obj;
        this.t = z;
        this.v = obj2;
        this.w = obj3;
    }

    public /* synthetic */ s9(Object obj, boolean z, Object obj2, Object obj3, int i, byte b) {
        this.q = b;
        this.u = obj;
        this.t = z;
        this.v = obj2;
        this.w = obj3;
    }

    public /* synthetic */ s9(boolean z, Object obj, Object obj2, Object obj3, byte b) {
        this.q = b;
        this.t = z;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
    }

    public /* synthetic */ s9(boolean z, Object obj, Object obj2, Object obj3, int i, byte b) {
        this.q = b;
        this.t = z;
        this.u = obj;
        this.v = obj2;
        this.w = obj3;
    }

    public /* synthetic */ s9(boolean z, List list, sr9 sr9Var, gfd gfdVar) {
        this.q = (byte) 9;
        this.t = z;
        this.u = list;
        this.w = sr9Var;
        this.v = gfdVar;
    }
}
