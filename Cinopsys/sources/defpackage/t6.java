package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.Surface;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class t6 implements vt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ t6(sla slaVar, Object obj) {
        this.q = (byte) 3;
        this.t = obj;
    }

    private final Object a(Object obj, Object obj2, Object obj3) {
        qw7 qw7Var = (qw7) this.t;
        ao1 ao1Var = (ao1) obj;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ao1Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= uu5Var.g(ao1Var) ? 4 : 2;
        }
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
            yg7.v(qw7Var.b, ((cf4) pv2.n0(new cf4(84.0f), new cf4(ao1Var.c()))).q, ao1Var.c(), new wl2(((pl8) uu5Var.k(sl8.a)).a.F), null, qw7Var.j != null, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object c(Object obj, Object obj2, Object obj3) {
        ne6 ne6Var = (ne6) this.t;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((xn1) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            zr4.h(ne6Var, null, ttf.d(pr9.q, 1.0f), uu5Var, 432);
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object e(Object obj, Object obj2, Object obj3) {
        fta ftaVar = (fta) this.t;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((rl7) obj).getClass();
        if (!uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            uu5Var.b0();
        } else if (ftaVar.Q.isEmpty() && ftaVar.S.isEmpty()) {
            uu5Var.i0(1587226748);
            ayc.k(uu5Var, ttf.h(pr9.q, 32.0f));
            sui suiVar = ftaVar.j;
            if (suiVar == null || !suiVar.e) {
                uu5Var.i0(-780078595);
                lyb.d(0, uu5Var, null);
            } else {
                uu5Var.i0(-780079457);
                lyb.m(0, uu5Var, null);
            }
            uu5Var.r(false);
            uu5Var.r(false);
        } else {
            uu5Var.i0(1587407416);
            uu5Var.r(false);
        }
        return woi.a;
    }

    private final Object f(Object obj, Object obj2, Object obj3) {
        sr9 sr9Var = (sr9) this.t;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((rl7) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            vbb.i(3, 54, 0, uu5Var, leg.J0(sr9Var, 0.0f, 8.0f, 0.0f, 0.0f, 13));
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object h(Object obj, Object obj2, Object obj3) {
        gvb gvbVar = (gvb) this.t;
        uu5 uu5Var = (uu5) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((wi5) obj).getClass();
        if (uu5Var.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
            if (gvbVar.i) {
                uu5Var.i0(489389029);
                p7b.b(R.plurals.profile_followers_inline, gvbVar.a, gvbVar.e, ul8.N(-1730670418, new om5(gvbVar, (byte) 17), uu5Var), uu5Var, 3072, 0);
                uu5Var.r(false);
            } else {
                uu5Var.i0(489788805);
                uu5Var.r(false);
            }
            if (gvbVar.j) {
                uu5Var.i0(489836328);
                p7b.b(R.plurals.profile_following_inline, gvbVar.b, gvbVar.f, null, uu5Var, 0, 8);
                uu5Var.r(false);
            } else {
                uu5Var.i0(489987205);
                uu5Var.r(false);
            }
            if (gvbVar.k) {
                uu5Var.i0(490032558);
                p7b.b(R.plurals.profile_friends_inline, gvbVar.c, gvbVar.g, null, uu5Var, 0, 8);
                uu5Var.r(false);
            } else {
                uu5Var.i0(490177669);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        return woi.a;
    }

    private final Object k(Object obj, Object obj2, Object obj3) {
        yec yecVar = (yec) this.t;
        String str = (String) obj;
        str.getClass();
        yecVar.B(new j0c(str, ((Boolean) obj2).booleanValue(), (qk8) obj3));
        return woi.a;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x06a7  */
    @Override // defpackage.vt5
    public final Object g(Object obj, Object obj2, Object obj3) {
        byte b;
        Object obj4;
        float f;
        Object obj5;
        pr9 pr9Var;
        boolean z;
        sr9 sr9VarT;
        boolean z2;
        long jC;
        int i;
        int i2;
        int i3;
        byte b2 = this.q;
        jy1 jy1Var = a13.a;
        np4 np4Var = np4.q;
        pr9 pr9Var2 = pr9.q;
        woi woiVar = woi.a;
        boolean z3 = true;
        Object obj6 = this.t;
        int i4 = 0;
        switch (b2) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                int iIntValue2 = ((Integer) obj2).intValue();
                Object[] objArr = (Object[]) obj3;
                objArr.getClass();
                String quantityString = ((Resources) obj6).getQuantityString(iIntValue, iIntValue2, Arrays.copyOf(objArr, objArr.length));
                quantityString.getClass();
                return quantityString;
            case 1:
                yz yzVar = (yz) obj6;
                ao1 ao1Var = (ao1) obj;
                uu5 uu5Var = (uu5) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                Float fValueOf = Float.valueOf(0.7f);
                Float fValueOf2 = Float.valueOf(0.0f);
                ao1Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= uu5Var.g(ao1Var) ? 4 : 2;
                }
                if (uu5Var.Y(iIntValue3 & 1, (iIntValue3 & 19) != 18)) {
                    float fC = ao1Var.c();
                    float fH = g63.h(ao1Var.b) / 2.0f;
                    boolean zD = uu5Var.d(fC);
                    Object objT = uu5Var.T();
                    Object obj7 = objT;
                    if (zD || objT == jy1Var) {
                        m14 m14VarA = gzf.a(new qa(yzVar, fC, i4 == true ? (byte) 1 : (byte) 0));
                        uu5Var.t0(m14VarA);
                        obj7 = m14VarA;
                    }
                    final d5g d5gVar = (d5g) obj7;
                    Object objT2 = uu5Var.T();
                    Object obj8 = objT2;
                    if (objT2 == jy1Var) {
                        m14 m14VarA2 = gzf.a(new ta(d5gVar, (byte) 1));
                        uu5Var.t0(m14VarA2);
                        obj8 = m14VarA2;
                    }
                    List list = (List) lb.b.get(((Number) ((d5g) obj8).getValue()).intValue());
                    qb1 qb1Var = (qb1) list.get(2);
                    ae0 ae0Var = w81.q;
                    List list2 = list;
                    long jI = f81.i(x71.b(ae0Var, qb1Var)) << 32;
                    final jb jbVar = (jb) lb.a.get(2);
                    boolean zI = uu5Var.i(jbVar);
                    Object objT3 = uu5Var.T();
                    Object obj9 = objT3;
                    if (zI || objT3 == jy1Var) {
                        final byte b3 = i4 == true ? (byte) 1 : (byte) 0;
                        et5 et5Var = new et5() { // from class: ua
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b4 = b3;
                                jb jbVar2 = jbVar;
                                switch (b4) {
                                    case 0:
                                        float f2 = jbVar2.a;
                                        float f3 = jbVar2.b;
                                        return new rma((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L));
                                    default:
                                        float f4 = jbVar2.a;
                                        float f5 = jbVar2.b;
                                        return new rma((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L));
                                }
                            }
                        };
                        uu5Var.t0(et5Var);
                        obj9 = et5Var;
                    }
                    et5 et5Var2 = (et5) obj9;
                    boolean zG = uu5Var.g(d5gVar);
                    Object objT4 = uu5Var.T();
                    Object obj10 = objT4;
                    if (zG || objT4 == jy1Var) {
                        va vaVar = new va(d5gVar, (byte) 0);
                        uu5Var.t0(vaVar);
                        obj10 = vaVar;
                    }
                    sr9 sr9VarC = fb.c(200.0f, fH, et5Var2, (gt5) obj10);
                    pr9 pr9Var3 = pr9Var2;
                    ae0 ae0Var2 = ae0Var;
                    xpc xpcVarX = pp6.x(new k3b[]{new k3b(fValueOf2, new wl2(wl2.c(0.55f, jI))), new k3b(Float.valueOf(0.4f), new wl2(wl2.c(0.18f, jI))), new k3b(fValueOf, new wl2(0L))}, 0L, 0.0f, 14);
                    jhd jhdVar = khd.a;
                    tn1.a(0, uu5Var, v76.v(sr9VarC, xpcVarX, jhdVar, 4));
                    boolean zI2 = uu5Var.i(jbVar);
                    Object objT5 = uu5Var.T();
                    Object obj11 = objT5;
                    if (zI2 || objT5 == jy1Var) {
                        final byte b4 = 1;
                        et5 et5Var3 = new et5() { // from class: ua
                            @Override // defpackage.et5
                            public final Object b() {
                                byte b5 = b4;
                                jb jbVar2 = jbVar;
                                switch (b5) {
                                    case 0:
                                        float f2 = jbVar2.a;
                                        float f3 = jbVar2.b;
                                        return new rma((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L));
                                    default:
                                        float f4 = jbVar2.a;
                                        float f5 = jbVar2.b;
                                        return new rma((((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L));
                                }
                            }
                        };
                        uu5Var.t0(et5Var3);
                        obj11 = et5Var3;
                    }
                    et5 et5Var4 = (et5) obj11;
                    boolean zG2 = uu5Var.g(d5gVar);
                    Object objT6 = uu5Var.T();
                    Object obj12 = objT6;
                    if (zG2 || objT6 == jy1Var) {
                        va vaVar2 = new va(d5gVar, (byte) 1);
                        uu5Var.t0(vaVar2);
                        obj12 = vaVar2;
                    }
                    sr9 sr9VarC2 = fb.c(300.0f, fH, et5Var4, (gt5) obj12);
                    boolean zF = uu5Var.f(jI);
                    Object objT7 = uu5Var.T();
                    if (zF || objT7 == jy1Var) {
                        b = 0;
                        xa xaVar = new xa(jI, b);
                        uu5Var.t0(xaVar);
                        obj4 = xaVar;
                    } else {
                        b = 0;
                        obj4 = objT7;
                    }
                    bn1.a(sr9VarC2, (gt5) obj4, uu5Var, b);
                    float f2 = fb.b;
                    Object objT8 = uu5Var.T();
                    Object obj13 = objT8;
                    if (objT8 == jy1Var) {
                        y5 y5Var = new y5((byte) 20);
                        uu5Var.t0(y5Var);
                        obj13 = y5Var;
                    }
                    et5 et5Var5 = (et5) obj13;
                    boolean zG3 = uu5Var.g(d5gVar);
                    Object objT9 = uu5Var.T();
                    Object obj14 = objT9;
                    if (zG3 || objT9 == jy1Var) {
                        va vaVar3 = new va(d5gVar, (byte) 2);
                        uu5Var.t0(vaVar3);
                        obj14 = vaVar3;
                    }
                    float f3 = fH;
                    tn1.a(0, uu5Var, v76.v(fb.c(f2, fH, et5Var5, (gt5) obj14), pp6.x(new k3b[]{new k3b(fValueOf2, new wl2(wl2.c(0.5f, jI))), new k3b(Float.valueOf(0.42f), new wl2(fb.d)), new k3b(fValueOf, new wl2(0L))}, 0L, 0.0f, 14), jhdVar, 4));
                    uu5Var.i0(1465521807);
                    Iterator it = fb.a.iterator();
                    while (it.hasNext()) {
                        final int iIntValue4 = ((Number) it.next()).intValue();
                        uu5Var.f0(467549602, Integer.valueOf(iIntValue4));
                        jb jbVar2 = (jb) lb.a.get(iIntValue4);
                        List list3 = list2;
                        qb1 qb1Var2 = (qb1) list3.get(iIntValue4);
                        float f4 = jbVar2.c;
                        float f5 = (1.2f * f4) + 0.0f;
                        boolean zG4 = uu5Var.g(d5gVar) | uu5Var.e(iIntValue4);
                        Object objT10 = uu5Var.T();
                        Object obj15 = objT10;
                        if (zG4 || objT10 == jy1Var) {
                            final byte b5 = 2;
                            et5 et5Var6 = new et5() { // from class: sa
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b6 = b5;
                                    d5g d5gVar2 = d5gVar;
                                    int i5 = iIntValue4;
                                    switch (b6) {
                                        case 0:
                                            return Float.valueOf(((gb) ((ib) d5gVar2.getValue()).b.get(i5)).f);
                                        case 1:
                                            return Float.valueOf(((gb) ((ib) d5gVar2.getValue()).b.get(i5)).e);
                                        default:
                                            gb gbVar = (gb) ((ib) d5gVar2.getValue()).b.get(i5);
                                            float f6 = gbVar.a;
                                            float f7 = gbVar.b;
                                            return new rma((((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L));
                                    }
                                }
                            };
                            uu5Var.t0(et5Var6);
                            obj15 = et5Var6;
                        }
                        et5 et5Var7 = (et5) obj15;
                        boolean zG5 = uu5Var.g(d5gVar) | uu5Var.e(iIntValue4);
                        Object objT11 = uu5Var.T();
                        Object obj16 = objT11;
                        if (zG5 || objT11 == jy1Var) {
                            ra raVar = new ra(iIntValue4, (Object) d5gVar, (byte) 0);
                            uu5Var.t0(raVar);
                            obj16 = raVar;
                        }
                        float f6 = f3;
                        sr9 sr9VarC3 = fb.c(f5, f6, et5Var7, (gt5) obj16);
                        if (iIntValue4 == 2) {
                            uu5Var.i0(467569284);
                            float f7 = f4 + 0.0f;
                            boolean zG6 = uu5Var.g(d5gVar) | uu5Var.e(iIntValue4);
                            Object objT12 = uu5Var.T();
                            Object obj17 = objT12;
                            if (zG6 || objT12 == jy1Var) {
                                final byte b6 = 0;
                                et5 et5Var8 = new et5() { // from class: sa
                                    @Override // defpackage.et5
                                    public final Object b() {
                                        byte b7 = b6;
                                        d5g d5gVar2 = d5gVar;
                                        int i5 = iIntValue4;
                                        switch (b7) {
                                            case 0:
                                                return Float.valueOf(((gb) ((ib) d5gVar2.getValue()).b.get(i5)).f);
                                            case 1:
                                                return Float.valueOf(((gb) ((ib) d5gVar2.getValue()).b.get(i5)).e);
                                            default:
                                                gb gbVar = (gb) ((ib) d5gVar2.getValue()).b.get(i5);
                                                float f8 = gbVar.a;
                                                float f9 = gbVar.b;
                                                return new rma((((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(f9)) & 4294967295L));
                                        }
                                    }
                                };
                                uu5Var.t0(et5Var8);
                                obj17 = et5Var8;
                            }
                            pr9Var = pr9Var3;
                            z = false;
                            sr9VarT = bv3.t(ick.Z(pr9Var, new k5((byte) 17)), new ya(obj17, f7, (byte) (false ? 1 : 0)));
                            uu5Var.r(false);
                        } else {
                            pr9Var = pr9Var3;
                            z = false;
                            uu5Var.i0(467570879);
                            uu5Var.r(false);
                            sr9VarT = pr9Var;
                        }
                        sr9 sr9VarK = sr9VarC3.K(sr9VarT);
                        wa9 wa9VarC = tn1.c(xe8.y, z);
                        int iHashCode = Long.hashCode(uu5Var.U);
                        scb scbVarM = uu5Var.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarK);
                        u03.d.getClass();
                        uu5Var.m0();
                        if (uu5Var.T) {
                            uu5Var.l(ci7.l0);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(akd.y, uu5Var, wa9VarC);
                        tl8.P(akd.x, uu5Var, scbVarM);
                        tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var);
                        tl8.P(akd.w, uu5Var, sr9VarF0);
                        ae0 ae0Var3 = ae0Var2;
                        w81 w81VarB = x71.b(ae0Var3, qb1Var2);
                        float[] fArrH = z6.h(qb1Var2);
                        float f8 = f4 + 0.0f;
                        boolean zG7 = uu5Var.g(d5gVar) | uu5Var.e(iIntValue4);
                        Object objT13 = uu5Var.T();
                        if (zG7 || objT13 == jy1Var) {
                            z2 = true;
                            final boolean z4 = true ? 1 : 0;
                            objT13 = new et5() { // from class: sa
                                @Override // defpackage.et5
                                public final Object b() {
                                    byte b7 = z4;
                                    d5g d5gVar2 = d5gVar;
                                    int i5 = iIntValue4;
                                    switch (b7) {
                                        case 0:
                                            return Float.valueOf(((gb) ((ib) d5gVar2.getValue()).b.get(i5)).f);
                                        case 1:
                                            return Float.valueOf(((gb) ((ib) d5gVar2.getValue()).b.get(i5)).e);
                                        default:
                                            gb gbVar = (gb) ((ib) d5gVar2.getValue()).b.get(i5);
                                            float f9 = gbVar.a;
                                            float f10 = gbVar.b;
                                            return new rma((((long) Float.floatToRawIntBits(f9)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L));
                                    }
                                }
                            };
                            uu5Var.t0(objT13);
                        } else {
                            z2 = true;
                        }
                        pa.b(w81.B, w81VarB, fArrH, f8, (et5) objT13, null, uu5Var, 6, 32);
                        uu5Var.r(z2);
                        uu5Var.r(false);
                        it = it;
                        ae0Var2 = ae0Var3;
                        f3 = f6;
                        pr9Var3 = pr9Var;
                        iIntValue3 = iIntValue3;
                        list2 = list3;
                    }
                    int i5 = iIntValue3;
                    pr9 pr9Var4 = pr9Var3;
                    uu5Var.r(false);
                    Object objT14 = uu5Var.T();
                    if (objT14 == jy1Var) {
                        ew ewVarA = hw.a();
                        ewVarA.j(0.0f, -1.0f);
                        ewVarA.i(0.2f, -0.2f);
                        f = 1.0f;
                        ewVarA.i(1.0f, 0.0f);
                        ewVarA.i(0.2f, 0.2f);
                        ewVarA.i(0.0f, 1.0f);
                        ewVarA.i(-0.2f, 0.2f);
                        ewVarA.i(-1.0f, 0.0f);
                        ewVarA.i(-0.2f, -0.2f);
                        ewVarA.f();
                        uu5Var.t0(ewVarA);
                        obj5 = ewVarA;
                    } else {
                        f = 1.0f;
                        obj5 = objT14;
                    }
                    ew ewVar = (ew) obj5;
                    sr9 sr9VarD = ttf.d(pr9Var4, f);
                    boolean zG8 = uu5Var.g(d5gVar) | uu5Var.i(ewVar);
                    Object objT15 = uu5Var.T();
                    Object obj18 = objT15;
                    if (zG8 || objT15 == jy1Var) {
                        z zVar = new z(d5gVar, ewVar, (byte) 4);
                        uu5Var.t0(zVar);
                        obj18 = zVar;
                    }
                    bn1.a(sr9VarD, (gt5) obj18, uu5Var, 6);
                    boolean zG9 = uu5Var.g(d5gVar);
                    Object objT16 = uu5Var.T();
                    Object obj19 = objT16;
                    if (zG9 || objT16 == jy1Var) {
                        ta taVar = new ta(d5gVar, (byte) 0);
                        uu5Var.t0(taVar);
                        obj19 = taVar;
                    }
                    tne.a(ao1Var, R.string.achievements_title, (et5) obj19, uu5Var, i5 & 14);
                } else {
                    uu5Var.b0();
                }
                return woiVar;
            case 2:
                ued uedVar = (ued) obj6;
                di0 di0Var = (di0) obj;
                uu5 uu5Var2 = (uu5) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                di0Var.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= uu5Var2.g(di0Var) ? 4 : 2;
                }
                if (uu5Var2.Y(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    lyb.y(uedVar, di0Var, uu5Var2, (iIntValue5 << 3) & 112);
                } else {
                    uu5Var2.b0();
                }
                return woiVar;
            case 3:
                wj7.u(null, obj6, (yb3) obj3);
                return woiVar;
            case 4:
                bh3 bh3Var = (bh3) obj6;
                uu5 uu5Var3 = (uu5) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((qk7) obj).getClass();
                if (uu5Var3.Y(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    cz1.I(0, uu5Var3, cz1.m0(bh3Var, uu5Var3));
                } else {
                    uu5Var3.b0();
                }
                return woiVar;
            case 5:
                wj2 wj2Var = (wj2) obj6;
                ab9 ab9Var = (ab9) obj;
                sa9 sa9Var = (sa9) obj2;
                ab9Var.getClass();
                sa9Var.getClass();
                lib libVarI = sa9Var.I(g63.a(((g63) obj3).a, 0, 0, 0, Integer.MAX_VALUE, 3));
                wj2Var.q = libVarI.t;
                int iR = ul8.R(zsk.t(wj2Var.t.h(), -wj2Var.q, 0.0f));
                int i6 = libVarI.q;
                int i7 = libVarI.t + iR;
                return ab9Var.a0(i6, i7 >= 0 ? i7 : 0, np4Var, new l5(libVarI, iR, (byte) 4));
            case 6:
                uq2 uq2Var = (uq2) obj6;
                ued uedVar2 = (ued) obj;
                uu5 uu5Var4 = (uu5) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                uedVar2.getClass();
                if ((iIntValue7 & 6) == 0) {
                    iIntValue7 |= uu5Var4.g(uedVar2) ? 4 : 2;
                }
                if (uu5Var4.Y(iIntValue7 & 1, (iIntValue7 & 19) != 18)) {
                    wj7.i(uedVar2, uq2Var.a, null, uu5Var4, iIntValue7 & 14);
                } else {
                    uu5Var4.b0();
                }
                return woiVar;
            case 7:
                tq2 tq2Var = (tq2) obj6;
                ued uedVar3 = (ued) obj;
                uu5 uu5Var5 = (uu5) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                uedVar3.getClass();
                if ((iIntValue8 & 6) == 0) {
                    iIntValue8 |= uu5Var5.g(uedVar3) ? 4 : 2;
                }
                if (uu5Var5.Y(iIntValue8 & 1, (iIntValue8 & 19) != 18)) {
                    wj7.i(uedVar3, tq2Var.a, null, uu5Var5, iIntValue8 & 14);
                } else {
                    uu5Var5.b0();
                }
                return woiVar;
            case 8:
                lb3 lb3Var = (lb3) obj6;
                int iIntValue9 = ((Integer) obj).intValue();
                int iIntValue10 = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                if (!zBooleanValue) {
                    iIntValue9 = lb3Var.M.a(iIntValue9);
                    iIntValue10 = lb3Var.M.a(iIntValue10);
                }
                if (lb3Var.L) {
                    long j = lb3Var.J.b;
                    int i8 = h5h.c;
                    if (iIntValue9 == ((int) (j >> 32)) && iIntValue10 == ((int) (j & 4294967295L))) {
                        z3 = false;
                    } else {
                        int iMin = Math.min(iIntValue9, iIntValue10);
                        c76 c76Var = c76.q;
                        if (iMin < 0 || Math.max(iIntValue9, iIntValue10) > lb3Var.J.a.t.length()) {
                            z2h z2hVar = lb3Var.N;
                            z2hVar.u(false);
                            z2hVar.r(c76Var);
                            z3 = false;
                        } else {
                            if (zBooleanValue || iIntValue9 == iIntValue10) {
                                z2h z2hVar2 = lb3Var.N;
                                z2hVar2.u(false);
                                z2hVar2.r(c76Var);
                            } else {
                                lb3Var.N.e(true);
                            }
                            lb3Var.K.v.j(new c4h(lb3Var.J.a, ual.c(iIntValue9, iIntValue10), (h5h) null));
                        }
                    }
                } else {
                    z3 = false;
                }
                return Boolean.valueOf(z3);
            case 9:
                id5 id5Var = (id5) obj6;
                uu5 uu5Var6 = (uu5) obj2;
                ((Integer) obj3).intValue();
                uu5Var6.i0(955869654);
                uu5Var6.r(false);
                return id5Var;
            case 10:
                ab9 ab9Var2 = (ab9) obj;
                sa9 sa9Var2 = (sa9) obj2;
                ab9Var2.getClass();
                sa9Var2.getClass();
                lib libVarI2 = sa9Var2.I(((g63) obj3).a);
                int iR2 = ul8.R(((yj2) obj6).b.h());
                int i9 = libVarI2.q;
                int i10 = libVarI2.t + iR2;
                return ab9Var2.a0(i9, i10 >= 0 ? i10 : 0, np4Var, new l5(libVarI2, iR2, (byte) 7));
            case 11:
                Integer num = (Integer) obj6;
                uu5 uu5Var7 = (uu5) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var7.Y(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    r4h.b(ual.d0(num.intValue(), uu5Var7), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var7, 0, 0, 262142);
                } else {
                    uu5Var7.b0();
                }
                return woiVar;
            case 12:
                lhe lheVar = (lhe) obj6;
                uu5 uu5Var8 = (uu5) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var8.Y(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    String strD0 = ual.d0(R.string.settings_drive_disconnect, uu5Var8);
                    zk4 zk4Var = sl8.a;
                    t5h t5hVar = ((pl8) uu5Var8.k(zk4Var)).b.n;
                    if (lheVar.B0 || lheVar.A0) {
                        uu5Var8.i0(1703696637);
                        jC = wl2.c(0.38f, ((pl8) uu5Var8.k(zk4Var)).a.q);
                        uu5Var8.r(false);
                    } else {
                        uu5Var8.i0(1703603637);
                        jC = ((pl8) uu5Var8.k(zk4Var)).a.w;
                        uu5Var8.r(false);
                    }
                    r4h.b(strD0, null, jC, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var8, 0, 0, 131066);
                } else {
                    uu5Var8.b0();
                }
                return woiVar;
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                z9e z9eVar = (z9e) obj6;
                uu5 uu5Var9 = (uu5) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var9.Y(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    r4h.b(ual.e0(R.string.edit_profile_open_service, new Object[]{z9eVar.a}, uu5Var9), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var9, 0, 0, 262142);
                } else {
                    uu5Var9.b0();
                }
                return woiVar;
            case 14:
                int[] iArr = (int[]) obj6;
                ab9 ab9Var3 = (ab9) obj;
                sa9 sa9Var3 = (sa9) obj2;
                g63 g63Var = (g63) obj3;
                ab9Var3.getClass();
                sa9Var3.getClass();
                lib libVarI3 = sa9Var3.I(g63.a(g63Var.a, 0, 0, zsk.u(iArr[0], g63.i(g63Var.a), g63.g(g63Var.a)), 0, 11));
                iArr[0] = Math.max(iArr[0], libVarI3.t);
                return ab9Var3.a0(libVarI3.q, libVarI3.t, np4Var, new r20(libVarI3, (byte) 7));
            case 15:
                cy4 cy4Var = (cy4) obj6;
                uu5 uu5Var10 = (uu5) obj2;
                int iIntValue14 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var10.Y(iIntValue14 & 1, (iIntValue14 & 17) != 16)) {
                    rs6.a(q7b.P(), null, ttf.p(pr9Var2, 20.0f), 0L, uu5Var10, 48, 8);
                    ayc.k(uu5Var10, ttf.t(pr9Var2, 8.0f));
                    r4h.b(cy4Var.f, null, 0L, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var10.k(sl8.a)).b.m, uu5Var10, 1572864, 0, 131006);
                } else {
                    uu5Var10.b0();
                }
                return woiVar;
            case 16:
                dw6 dw6Var = (dw6) obj6;
                uu5 uu5Var11 = (uu5) obj2;
                int iIntValue15 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var11.Y(iIntValue15 & 1, (iIntValue15 & 17) != 16)) {
                    int iOrdinal = dw6Var.ordinal();
                    if (iOrdinal == 0) {
                        i = R.string.custom_image_set_poster;
                    } else {
                        if (iOrdinal != 1) {
                            qp3.c();
                            return null;
                        }
                        i = R.string.custom_image_set_backdrop;
                    }
                    r4h.b(ual.d0(i, uu5Var11), null, 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var11, 1572864, 0, 262078);
                } else {
                    uu5Var11.b0();
                }
                return woiVar;
            case 17:
                qx3 qx3Var = (qx3) obj6;
                uu5 uu5Var12 = (uu5) obj2;
                int iIntValue16 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var12.Y(iIntValue16 & 1, (iIntValue16 & 17) != 16)) {
                    if (((c4b) qx3Var.e.u).h() == 1) {
                        i2 = 1792410229;
                        i3 = R.string.intro_got_it_continue;
                    } else {
                        i2 = 1792517148;
                        i3 = R.string.intro_continue;
                    }
                    r4h.b(cg5.l(uu5Var12, i2, i3, uu5Var12, false), null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var12.k(sl8.a)).b.h, uu5Var12, 1572864, 0, 131006);
                    ayc.k(uu5Var12, ttf.t(pr9Var2, 8.0f));
                    jw6 jw6VarB = o7g.j;
                    if (jw6VarB == null) {
                        iw6 iw6Var = new iw6("AutoMirrored.Rounded.ArrowForward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                        h1g h1gVar = new h1g(-72057594037927936L);
                        q6b q6bVar = new q6b();
                        q6bVar.j(5.0f, 13.0f);
                        q6bVar.g(11.17f);
                        q6bVar.i(-4.88f, 4.88f);
                        q6bVar.e(-0.39f, 0.39f, -0.39f, 1.03f, 0.0f, 1.42f);
                        q6bVar.e(0.39f, 0.39f, 1.02f, 0.39f, 1.41f, 0.0f);
                        q6bVar.i(6.59f, -6.59f);
                        q6bVar.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
                        q6bVar.i(-6.58f, -6.6f);
                        q6bVar.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, 0.0f);
                        q6bVar.e(-0.39f, 0.39f, -0.39f, 1.02f, 0.0f, 1.41f);
                        q6bVar.h(16.17f, 11.0f);
                        q6bVar.f(5.0f);
                        q6bVar.e(-0.55f, 0.0f, -1.0f, 0.45f, -1.0f, 1.0f);
                        q6bVar.m(0.45f, 1.0f, 1.0f, 1.0f);
                        q6bVar.c();
                        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                        jw6VarB = iw6Var.b();
                        o7g.j = jw6VarB;
                    }
                    rs6.a(jw6VarB, null, ttf.p(pr9Var2, 20.0f), 0L, uu5Var12, 432, 8);
                } else {
                    uu5Var12.b0();
                }
                return woiVar;
            case 18:
                bu7 bu7Var = (bu7) obj6;
                uu5 uu5Var13 = (uu5) obj2;
                int iIntValue17 = ((Integer) obj3).intValue();
                ((rl7) obj).getClass();
                if (uu5Var13.Y(iIntValue17 & 1, (iIntValue17 & 17) != 16)) {
                    boolean zI3 = uu5Var13.i(bu7Var);
                    Object objT17 = uu5Var13.T();
                    if (zI3 || objT17 == jy1Var) {
                        objT17 = new ut7(0, bu7Var, bu7.class, "retryLoadMore", "retryLoadMore()V", 0, (byte) 1);
                        uu5Var13.t0(objT17);
                    }
                    dr4.k(null, (et5) ((fu5) objT17), null, uu5Var13, 6);
                } else {
                    uu5Var13.b0();
                }
                return woiVar;
            case 19:
                gri griVar = (gri) obj6;
                uu5 uu5Var14 = (uu5) obj2;
                int iIntValue18 = ((Integer) obj3).intValue();
                ((yhd) obj).getClass();
                if (uu5Var14.Y(iIntValue18 & 1, (iIntValue18 & 17) != 16)) {
                    r4h.b(ual.d0(griVar.f.intValue(), uu5Var14), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var14, 0, 0, 262142);
                } else {
                    uu5Var14.b0();
                }
                return woiVar;
            case 20:
                j38 j38Var = (j38) obj6;
                uu5 uu5Var15 = (uu5) obj2;
                int iIntValue19 = ((Integer) obj3).intValue();
                ((wi5) obj).getClass();
                if (uu5Var15.Y(iIntValue19 & 1, (iIntValue19 & 17) != 16)) {
                    ArrayList arrayList = j38Var.c;
                    int size = arrayList.size();
                    int i11 = 0;
                    while (i11 < size) {
                        Object obj20 = arrayList.get(i11);
                        i11++;
                        uh7.e(0, uu5Var15, (String) obj20);
                    }
                } else {
                    uu5Var15.b0();
                }
                return woiVar;
            case 21:
                return a(obj, obj2, obj3);
            case 22:
                t8g t8gVar = (t8g) obj6;
                uu5 uu5Var16 = (uu5) obj2;
                int iIntValue20 = ((Integer) obj3).intValue();
                ((xn1) obj).getClass();
                if (uu5Var16.Y(iIntValue20 & 1, (iIntValue20 & 17) != 16)) {
                    tn1.a(0, uu5Var16, v76.w(ttf.d(pr9Var2, 1.0f), wl2.c(0.35f, t8gVar.t), qt.e));
                } else {
                    uu5Var16.b0();
                }
                return woiVar;
            case 23:
                return c(obj, obj2, obj3);
            case 24:
                return e(obj, obj2, obj3);
            case 25:
                return f(obj, obj2, obj3);
            case 26:
                return h(obj, obj2, obj3);
            case 27:
                return k(obj, obj2, obj3);
            case 28:
                String str = (String) obj;
                Boolean bool = (Boolean) obj2;
                bool.getClass();
                str.getClass();
                ((qmc) obj6).h.p(str, bool);
                return woiVar;
            default:
                a6d a6dVar = (a6d) obj;
                j56 j56Var = (j56) obj2;
                w04 w04Var = (w04) obj3;
                a6dVar.getClass();
                j56Var.getClass();
                w04Var.getClass();
                Surface surface = a6dVar.d.getSurface();
                surface.getClass();
                oy1 oy1Var = ((y5d) obj6).g;
                Canvas canvasLockHardwareCanvas = surface.lockHardwareCanvas();
                try {
                    canvasLockHardwareCanvas.getClass();
                    canvasLockHardwareCanvas.drawColor(0, PorterDuff.Mode.CLEAR);
                    ny1 ny1Var = oy1Var.q;
                    eh7 eh7Var = ny1Var.b;
                    fs fsVarB = gs.b(canvasLockHardwareCanvas);
                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(canvasLockHardwareCanvas.getWidth())) << 32) | (((long) Float.floatToRawIntBits(canvasLockHardwareCanvas.getHeight())) & 4294967295L);
                    w04 w04Var2 = ny1Var.a;
                    eh7 eh7Var2 = ny1Var.b;
                    my1 my1Var = ny1Var.c;
                    long j2 = ny1Var.d;
                    ny1Var.a = w04Var;
                    ny1Var.b = eh7Var;
                    ny1Var.c = fsVarB;
                    ny1Var.d = jFloatToRawIntBits;
                    fsVarB.j();
                    qt.t(oy1Var, j56Var);
                    fsVarB.q();
                    ny1Var.a = w04Var2;
                    ny1Var.b = eh7Var2;
                    ny1Var.c = my1Var;
                    ny1Var.d = j2;
                    return woiVar;
                } finally {
                    surface.unlockCanvasAndPost(canvasLockHardwareCanvas);
                }
        }
    }

    public /* synthetic */ t6(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }
}
