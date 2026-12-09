package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vs5 implements wt5 {
    public final /* synthetic */ Object A;
    public final /* synthetic */ Object B;
    public final /* synthetic */ Object C;
    public final /* synthetic */ byte q = 1;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;
    public final /* synthetic */ Object w;
    public final /* synthetic */ Object x;
    public final /* synthetic */ Object y;
    public final /* synthetic */ Object z;

    public /* synthetic */ vs5(whc whcVar, zs5 zs5Var, e4a e4aVar, do7 do7Var, gt5 gt5Var, gt5 gt5Var2, gt5 gt5Var3, wt5 wt5Var, gt5 gt5Var4, e4a e4aVar2) {
        this.t = whcVar;
        this.u = zs5Var;
        this.v = e4aVar;
        this.x = do7Var;
        this.y = gt5Var;
        this.z = gt5Var2;
        this.A = gt5Var3;
        this.C = wt5Var;
        this.B = gt5Var4;
        this.w = e4aVar2;
    }

    /* JADX WARN: Code duplicated, block: B:197:0x08af  */
    /* JADX WARN: Code duplicated, block: B:198:0x08b3  */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // defpackage.wt5
    public final Object n(Object obj, Object obj2, Object obj3, Object obj4) {
        do7 do7Var;
        e4a e4aVar;
        boolean z;
        pr9 pr9Var;
        t5h t5hVar;
        Object obj5;
        uub uubVar;
        Float fValueOf;
        lke lkeVar;
        k3b k3bVar;
        byte b = this.q;
        woi woiVar = woi.a;
        za7 za7Var = ci7.l0;
        Object obj6 = this.C;
        Object obj7 = this.B;
        Object obj8 = this.A;
        Object obj9 = this.z;
        Object obj10 = this.y;
        Object obj11 = this.x;
        Object obj12 = this.w;
        Object obj13 = this.v;
        Object obj14 = this.u;
        Object obj15 = this.t;
        switch (b) {
            case 0:
                e00 e00Var = akd.w;
                e00 e00Var2 = akd.z;
                e00 e00Var3 = akd.x;
                e00 e00Var4 = akd.y;
                whc whcVar = (whc) obj15;
                zs5 zs5Var = (zs5) obj14;
                e4a e4aVar2 = (e4a) obj13;
                do7 do7Var2 = (do7) obj11;
                gt5 gt5Var = (gt5) obj10;
                gt5 gt5Var2 = (gt5) obj9;
                gt5 gt5Var3 = (gt5) obj8;
                wt5 wt5Var = (wt5) obj6;
                gt5 gt5Var4 = (gt5) obj7;
                e4a e4aVar3 = (e4a) obj12;
                cf4 cf4Var = (cf4) obj2;
                uu5 uu5Var = (uu5) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                rg1 rg1Var = xe8.u;
                rg1 rg1Var2 = xe8.y;
                ((do2) obj).getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= uu5Var.d(cf4Var.q) ? 32 : 16;
                }
                int i = iIntValue;
                if (uu5Var.Y(i & 1, (i & 145) != 144)) {
                    pr9 pr9Var2 = pr9.q;
                    sr9 sr9VarD = ttf.d(pr9Var2, 1.0f);
                    boolean z2 = ((xs5) e4aVar2.getValue()).d;
                    boolean zI = uu5Var.i(zs5Var);
                    Object objT = uu5Var.T();
                    jy1 jy1Var = a13.a;
                    if (zI || objT == jy1Var) {
                        objT = new us5(zs5Var, (byte) 1);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarN0 = leg.N0(sr9VarD, z2, whcVar, false, (et5) objT, 12);
                    wa9 wa9VarC = tn1.c(rg1Var, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarN0);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var4, uu5Var, wa9VarC);
                    tl8.P(e00Var3, uu5Var, scbVarM);
                    tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
                    tl8.P(e00Var, uu5Var, sr9VarF0);
                    if (((xs5) e4aVar2.getValue()).b) {
                        uu5Var.i0(-399072775);
                        sr9 sr9VarD2 = ttf.d(pr9Var2, 1.0f);
                        wa9 wa9VarC2 = tn1.c(rg1Var2, false);
                        int iHashCode2 = Long.hashCode(uu5Var.U);
                        scb scbVarM2 = uu5Var.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarD2);
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(za7Var);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(e00Var4, uu5Var, wa9VarC2);
                        tl8.P(e00Var3, uu5Var, scbVarM2);
                        tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
                        tl8.P(e00Var, uu5Var, sr9VarF1);
                        r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var, 0, 63);
                        uu5Var.r(true);
                        z = false;
                        uu5Var.r(false);
                    } else if (((xs5) e4aVar2.getValue()).g) {
                        uu5Var.i0(-398823349);
                        sr9 sr9VarD3 = ttf.d(pr9Var2, 1.0f);
                        wa9 wa9VarC3 = tn1.c(rg1Var2, false);
                        int iHashCode3 = Long.hashCode(uu5Var.U);
                        scb scbVarM3 = uu5Var.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarD3);
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(za7Var);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(e00Var4, uu5Var, wa9VarC3);
                        tl8.P(e00Var3, uu5Var, scbVarM3);
                        tb2.x(iHashCode3, uu5Var, e00Var2, uu5Var);
                        tl8.P(e00Var, uu5Var, sr9VarF2);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var, 48);
                        int iHashCode4 = Long.hashCode(uu5Var.U);
                        scb scbVarM4 = uu5Var.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var, pr9Var2);
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(za7Var);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(e00Var4, uu5Var, bo2VarA);
                        tl8.P(e00Var3, uu5Var, scbVarM4);
                        tb2.x(iHashCode4, uu5Var, e00Var2, uu5Var);
                        tl8.P(e00Var, uu5Var, sr9VarF3);
                        String strD0 = ual.d0(R.string.error_network, uu5Var);
                        zk4 zk4Var = sl8.a;
                        r4h.b(strD0, null, wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
                        String strD1 = ual.d0(R.string.retry, uu5Var);
                        t5h t5hVar2 = ((pl8) uu5Var.k(zk4Var)).b.m;
                        po5 po5Var = po5.z;
                        long j = ((hc2) uu5Var.k(p6h.g)).i;
                        sr9 sr9VarJ0 = leg.J0(pr9Var2, 0.0f, 8.0f, 0.0f, 0.0f, 13);
                        boolean zI2 = uu5Var.i(zs5Var);
                        Object objT2 = uu5Var.T();
                        if (zI2 || objT2 == jy1Var) {
                            objT2 = new us5(zs5Var, (byte) 2);
                            uu5Var.t0(objT2);
                        }
                        r4h.b(strD1, ayc.q(sr9VarJ0, false, null, null, (et5) objT2, 15), j, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var, 1572864, 0, 131000);
                        z = false;
                        lra.x(uu5Var, true, true, false);
                    } else {
                        if (((k0) ((xs5) e4aVar2.getValue()).a).isEmpty()) {
                            uu5Var.i0(-397702668);
                            sr9 sr9VarD4 = ttf.d(pr9Var2, 1.0f);
                            wa9 wa9VarC4 = tn1.c(rg1Var2, false);
                            int iHashCode5 = Long.hashCode(uu5Var.U);
                            scb scbVarM5 = uu5Var.m();
                            sr9 sr9VarF4 = v7h.f0(uu5Var, sr9VarD4);
                            uu5Var.m0();
                            if (uu5Var.T) {
                                uu5Var.l(za7Var);
                            } else {
                                uu5Var.w0();
                            }
                            tl8.P(e00Var4, uu5Var, wa9VarC4);
                            tl8.P(e00Var3, uu5Var, scbVarM5);
                            tb2.x(iHashCode5, uu5Var, e00Var2, uu5Var);
                            tl8.P(e00Var, uu5Var, sr9VarF4);
                            String strD2 = ual.d0(((wv0) e4aVar3.getValue()) == wv0.w ? R.string.feed_empty : R.string.feed_empty_friends, uu5Var);
                            zk4 zk4Var2 = sl8.a;
                            r4h.b(strD2, null, wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var2)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var2)).b.k, uu5Var, 0, 0, 131066);
                            uu5Var.r(true);
                            z = false;
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-396883989);
                            boolean zG = uu5Var.g(((xs5) e4aVar2.getValue()).a);
                            Object objT3 = uu5Var.T();
                            Object obj16 = objT3;
                            if (zG || objT3 == jy1Var) {
                                mx6<n85> mx6Var = ((xs5) e4aVar2.getValue()).a;
                                mx6Var.getClass();
                                ArrayList arrayList = new ArrayList();
                                for (n85 n85Var : mx6Var) {
                                    List list = (List) ql2.T0(arrayList);
                                    if (list == null || !e77.i(((n85) ql2.K0(list)).a.b.a, n85Var.a.b.a)) {
                                        arrayList.add(bn1.R(n85Var));
                                    } else {
                                        list.add(n85Var);
                                    }
                                }
                                uu5Var.t0(arrayList);
                                obj16 = arrayList;
                            }
                            List list2 = (List) obj16;
                            sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
                            s1b s1bVarM = leg.M(0.0f, cf4Var.q, 0.0f, 16.0f, 5);
                            boolean zI3 = uu5Var.i(list2) | uu5Var.g(gt5Var) | uu5Var.g(do7Var2) | uu5Var.g(gt5Var2) | uu5Var.g(gt5Var3) | uu5Var.g(wt5Var) | uu5Var.g(gt5Var4) | uu5Var.g(e4aVar2) | uu5Var.g(e4aVar3);
                            Object objT4 = uu5Var.T();
                            if (zI3 || objT4 == jy1Var) {
                                do7Var = do7Var2;
                                objT4 = new g8c(list2, gt5Var, do7Var, gt5Var2, gt5Var3, wt5Var, gt5Var4, e4aVar2, e4aVar3);
                                e4aVar = e4aVar2;
                                uu5Var.t0(objT4);
                            } else {
                                do7Var = do7Var2;
                                e4aVar = e4aVar2;
                            }
                            gk7.b(sr9VarF, do7Var, s1bVarM, null, null, null, false, null, null, (gt5) objT4, uu5Var, 6, 0, 1016);
                            z = false;
                            uu5Var.r(false);
                        }
                        sr9 sr9VarJ1 = leg.J0(yn1.a.a(pr9Var2, xe8.v), 0.0f, cf4Var.q, 0.0f, 0.0f, 13);
                        wa9 wa9VarC5 = tn1.c(rg1Var, z);
                        int iHashCode6 = Long.hashCode(uu5Var.U);
                        scb scbVarM6 = uu5Var.m();
                        sr9 sr9VarF5 = v7h.f0(uu5Var, sr9VarJ1);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(za7Var);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(e00Var4, uu5Var, wa9VarC5);
                        tl8.P(e00Var3, uu5Var, scbVarM6);
                        tb2.x(iHashCode6, uu5Var, e00Var2, uu5Var);
                        tl8.P(e00Var, uu5Var, sr9VarF5);
                        mhc.a.a(whcVar, ((xs5) e4aVar.getValue()).d, null, 0L, 0L, 0.0f, uu5Var, 1572864, 60);
                        uu5Var.r(true);
                        uu5Var.r(true);
                    }
                    e4aVar = e4aVar2;
                    sr9 sr9VarJ2 = leg.J0(yn1.a.a(pr9Var2, xe8.v), 0.0f, cf4Var.q, 0.0f, 0.0f, 13);
                    wa9 wa9VarC6 = tn1.c(rg1Var, z);
                    int iHashCode7 = Long.hashCode(uu5Var.U);
                    scb scbVarM7 = uu5Var.m();
                    sr9 sr9VarF6 = v7h.f0(uu5Var, sr9VarJ2);
                    u03.d.getClass();
                    uu5Var.m0();
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var4, uu5Var, wa9VarC6);
                    tl8.P(e00Var3, uu5Var, scbVarM7);
                    tb2.x(iHashCode7, uu5Var, e00Var2, uu5Var);
                    tl8.P(e00Var, uu5Var, sr9VarF6);
                    mhc.a.a(whcVar, ((xs5) e4aVar.getValue()).d, null, 0L, 0L, 0.0f, uu5Var, 1572864, 60);
                    uu5Var.r(true);
                    uu5Var.r(true);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            default:
                e00 e00Var5 = akd.w;
                e00 e00Var6 = akd.z;
                e00 e00Var7 = akd.x;
                e00 e00Var8 = akd.y;
                lke lkeVar2 = (lke) obj15;
                fz1 fz1Var = (fz1) obj14;
                d17 d17Var = (d17) obj13;
                List list3 = (List) obj12;
                hke hkeVar = (hke) obj11;
                kn5 kn5Var = (kn5) obj10;
                t5h t5hVar3 = (t5h) obj9;
                List list4 = (List) obj8;
                c5h c5hVar = (c5h) obj7;
                t5h t5hVar4 = (t5h) obj6;
                uub uubVar2 = (uub) obj;
                v3g v3gVar = (v3g) obj2;
                uu5 uu5Var2 = (uu5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                pg1 pg1Var = xe8.G;
                be0 be0Var = jn4.c;
                uubVar2.getClass();
                boolean z3 = uubVar2.d;
                v3gVar.getClass();
                int i2 = (iIntValue2 & 6) == 0 ? iIntValue2 | ((iIntValue2 & 8) == 0 ? uu5Var2.g(uubVar2) : uu5Var2.i(uubVar2) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i2 |= (iIntValue2 & 64) == 0 ? uu5Var2.g(v3gVar) : uu5Var2.i(v3gVar) ? 32 : 16;
                }
                int i3 = i2;
                if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
                    bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
                    int iHashCode8 = Long.hashCode(uu5Var2.U);
                    scb scbVarM8 = uu5Var2.m();
                    List list5 = list4;
                    pr9 pr9Var3 = pr9.q;
                    sr9 sr9VarF7 = v7h.f0(uu5Var2, pr9Var3);
                    u03.d.getClass();
                    uu5Var2.m0();
                    uub uubVar3 = uubVar2;
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var8, uu5Var2, bo2VarA2);
                    tl8.P(e00Var7, uu5Var2, scbVarM8);
                    tb2.x(iHashCode8, uu5Var2, e00Var6, uu5Var2);
                    tl8.P(e00Var5, uu5Var2, sr9VarF7);
                    g9h.k(lkeVar2, fz1Var, d17Var, null, false, g9h.o(lkeVar2), uu5Var2, 0, 24);
                    lke lkeVar3 = lkeVar2;
                    ayc.k(uu5Var2, ttf.h(pr9Var3, z3 ? 48 : g9h.l(lkeVar3.a, v3gVar)));
                    bo2 bo2VarA3 = zn2.a(new ee0(z3 ? 24 : v3gVar.a + 48, true, new ds()), pg1Var, uu5Var2, 0);
                    int iHashCode9 = Long.hashCode(uu5Var2.U);
                    scb scbVarM9 = uu5Var2.m();
                    sr9 sr9VarF8 = v7h.f0(uu5Var2, pr9Var3);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var8, uu5Var2, bo2VarA3);
                    tl8.P(e00Var7, uu5Var2, scbVarM9);
                    tb2.x(iHashCode9, uu5Var2, e00Var6, uu5Var2);
                    tl8.P(e00Var5, uu5Var2, sr9VarF8);
                    bo2 bo2VarA4 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
                    int iHashCode10 = Long.hashCode(uu5Var2.U);
                    scb scbVarM10 = uu5Var2.m();
                    sr9 sr9VarF9 = v7h.f0(uu5Var2, pr9Var3);
                    uu5Var2.m0();
                    if (uu5Var2.T) {
                        uu5Var2.l(za7Var);
                    } else {
                        uu5Var2.w0();
                    }
                    tl8.P(e00Var8, uu5Var2, bo2VarA4);
                    tl8.P(e00Var7, uu5Var2, scbVarM10);
                    tb2.x(iHashCode10, uu5Var2, e00Var6, uu5Var2);
                    tl8.P(e00Var5, uu5Var2, sr9VarF9);
                    hke hkeVar2 = hkeVar;
                    String str = hkeVar2.a;
                    int i4 = hkeVar2.g;
                    leg.I(str, null, fke.o(new t5h(d17Var.a, 0L, null, null, kn5Var, fke.r(str, -0.02d), 0L, 0, 0, 0L, null, null, 0, 16777054), 60.0f, 72.0f, po5.A), null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                    String str2 = hkeVar2.b;
                    String str3 = (str2 == null || z3) ? null : str2;
                    if (str3 == null) {
                        uu5Var2.i0(1271063600);
                        uu5Var2.r(false);
                        pr9Var = pr9Var3;
                        t5hVar = t5hVar3;
                    } else {
                        uu5Var2.i0(1271063601);
                        pr9Var = pr9Var3;
                        t5hVar = t5hVar3;
                        leg.I(str3, leg.J0(pr9Var3, 0.0f, 12.0f, 0.0f, 0.0f, 13), t5hVar, null, 0, false, 0, 0, null, uu5Var2, 48, 1016);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(true);
                    uu5Var2.i0(-1980356642);
                    Iterator it = list3.iterator();
                    int i5 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            bn1.b0();
                            throw null;
                        }
                        mx6 mx6Var2 = (mx6) next;
                        List list6 = list5;
                        int iIntValue3 = ((Number) list6.get(i5)).intValue();
                        int i7 = i4;
                        mx6 mx6Var3 = hkeVar2.f;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<E> it2 = mx6Var3.iterator();
                        int i8 = 0;
                        while (true) {
                            obj5 = "";
                            if (it2.hasNext()) {
                                Object next2 = it2.next();
                                int i9 = i8 + 1;
                                if (i8 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                Iterator it3 = it;
                                int iIntValue4 = ((Number) next2).intValue() - iIntValue3;
                                Integer numValueOf = Integer.valueOf(iIntValue4);
                                mx6 mx6Var4 = mx6Var2;
                                if (iIntValue4 < 0 || iIntValue4 >= mx6Var4.size()) {
                                    numValueOf = null;
                                }
                                if (numValueOf != null) {
                                    Integer numValueOf2 = Integer.valueOf(numValueOf.intValue());
                                    mx6 mx6Var5 = hkeVar2.e;
                                    if (i8 >= 0) {
                                        lkeVar = lkeVar3;
                                        if (i8 < ((k0) mx6Var5).b()) {
                                            obj5 = mx6Var5.get(i8);
                                        }
                                    } else {
                                        lkeVar = lkeVar3;
                                    }
                                    k3bVar = new k3b(numValueOf2, obj5);
                                } else {
                                    lkeVar = lkeVar3;
                                    k3bVar = null;
                                }
                                if (k3bVar != null) {
                                    arrayList2.add(k3bVar);
                                }
                                it = it3;
                                i8 = i9;
                                mx6Var2 = mx6Var4;
                                lkeVar3 = lkeVar;
                            }
                        }
                        lke lkeVar4 = lkeVar3;
                        Iterator it4 = it;
                        mx6 mx6Var6 = mx6Var2;
                        u47 u47Var = new u47(i7 - iIntValue3, hkeVar2.h - iIntValue3, 1);
                        if (i7 < 0) {
                            u47Var = null;
                        }
                        bo2 bo2VarA5 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
                        int i10 = i5;
                        int iHashCode11 = Long.hashCode(uu5Var2.U);
                        scb scbVarM11 = uu5Var2.m();
                        u47 u47Var2 = u47Var;
                        sr9 sr9VarF10 = v7h.f0(uu5Var2, pr9Var);
                        u03.d.getClass();
                        uu5Var2.m0();
                        pg1 pg1Var2 = pg1Var;
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var8, uu5Var2, bo2VarA5);
                        tl8.P(e00Var7, uu5Var2, scbVarM11);
                        tb2.x(iHashCode11, uu5Var2, e00Var6, uu5Var2);
                        tl8.P(e00Var5, uu5Var2, sr9VarF10);
                        mx6 mx6Var7 = hkeVar2.d;
                        if (i10 >= 0 && i10 < ((k0) mx6Var7).b()) {
                            obj5 = mx6Var7.get(i10);
                        }
                        leg.I((String) obj5, null, t5hVar, null, 0, false, 0, 0, null, uu5Var2, 0, 1018);
                        t5h t5hVar5 = t5hVar;
                        nz1 nz1Var = lkeVar4.b;
                        long j2 = lkeVar4.C << 32;
                        if (z3) {
                            fValueOf = Float.valueOf(20.0f);
                            uubVar = uubVar3;
                        } else {
                            uubVar = uubVar3;
                            fValueOf = uubVar.c ? Float.valueOf(24.0f) : null;
                        }
                        pr9 pr9Var4 = pr9Var;
                        sr9 sr9VarJ3 = leg.J0(pr9Var4, 0.0f, 12.0f, 0.0f, 0.0f, 13);
                        e00 e00Var9 = e00Var5;
                        ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                        int size = arrayList2.size();
                        int i11 = 0;
                        while (i11 < size) {
                            int i12 = size;
                            k3b k3bVar2 = (k3b) arrayList2.get(i11);
                            arrayList3.add(new k3b(Integer.valueOf(((Number) k3bVar2.q).intValue()), c5h.a(c5hVar, (String) k3bVar2.t, t5hVar4, false, 0, 0L, null, null, 2044)));
                            i11++;
                            size = i12;
                            hkeVar2 = hkeVar2;
                        }
                        bgk.a(mx6Var6, nz1Var, j2, fValueOf, sr9VarJ3, arrayList3, u47Var2, uu5Var2, 24576);
                        uu5Var2.r(true);
                        i4 = i7;
                        it = it4;
                        uubVar3 = uubVar;
                        i5 = i6;
                        list5 = list6;
                        pg1Var = pg1Var2;
                        e00Var5 = e00Var9;
                        pr9Var = pr9Var4;
                        lkeVar3 = lkeVar4;
                        t5hVar = t5hVar5;
                    }
                    lra.x(uu5Var2, false, true, true);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
        }
    }

    public /* synthetic */ vs5(lke lkeVar, fz1 fz1Var, d17 d17Var, List list, hke hkeVar, kn5 kn5Var, t5h t5hVar, List list2, c5h c5hVar, t5h t5hVar2) {
        this.t = lkeVar;
        this.u = fz1Var;
        this.v = d17Var;
        this.w = list;
        this.x = hkeVar;
        this.y = kn5Var;
        this.z = t5hVar;
        this.A = list2;
        this.B = c5hVar;
        this.C = t5hVar2;
    }
}
