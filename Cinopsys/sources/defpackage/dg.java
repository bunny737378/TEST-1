package defpackage;

import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class dg {
    public static final float a = 4.0f;
    public static final List b = bn1.O(wv0.u, wv0.v, wv0.w, wv0.x);
    public static final List c = bn1.O(Float.valueOf(0.03f), Float.valueOf(0.76f), Float.valueOf(0.84f));
    public static final List d = bn1.O(Float.valueOf(0.7f), Float.valueOf(0.78f), Float.valueOf(0.86f));
    public static final List e = bn1.O(Float.valueOf(0.6f), Float.valueOf(0.83f), Float.valueOf(0.91f));
    public static final float f = 30.0f;
    public static final float g = 18.0f;
    public static final float h = 6.0f;
    public static final float i = 96.0f;
    public static final float j = 44.0f;
    public static final float k = 14.0f;
    public static final float l = 22.0f;
    public static final List m;

    static {
        float f2 = r9g.a;
        m = bn1.O(new ag5(-56138606992949248L, ul8.A()), new ag5(-93458488360960L, nal.o()), new ag5(-16281396385415168L, gq4.S()));
    }

    public static final void a(et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        byte b2;
        et5Var.getClass();
        uu5Var.k0(-364685279);
        int i3 = (uu5Var.i(et5Var) ? 4 : 2) | i2 | (uu5Var.g(sr9Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            zk4 zk4Var = sl8.a;
            long jC = wl2.c(0.12f, ((pl8) uu5Var.k(zk4Var)).a.q);
            sr9 sr9VarH = ttf.h(ttf.t(sr9Var, 216.0f), 72.0f);
            boolean z = (i3 & 14) == 4;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new qf(et5Var, (byte) 3);
                uu5Var.t0(objT);
            }
            sr9 sr9VarF0 = leg.F0(v76.w(b3.h(12.0f, 12.0f, 12.0f, 12.0f, ick.Z(sr9VarH, (gt5) objT)), ((pl8) uu5Var.k(zk4Var)).a.p, qt.e), 12.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            pr9 pr9Var = pr9.q;
            tn1.a(0, uu5Var, v76.w(ttf.q(pr9Var, 32.0f, 48.0f), jC, khd.b(6.0f)));
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(6.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            tn1.a(0, uu5Var, v76.w(ttf.h(ttf.t(pr9Var, 64.0f), 8.0f), jC, khd.b(4.0f)));
            tn1.a(0, uu5Var, v76.w(ttf.h(ttf.t(pr9Var, 40.0f), 8.0f), jC, khd.b(4.0f)));
            b2 = 1;
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            b2 = 1;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xf(et5Var, sr9Var, i2, b2);
        }
    }

    public static final void b(gri griVar, wv0 wv0Var, wv0 wv0Var2, boolean z, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i2) {
        boolean z2 = z;
        wv0Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(271943647);
        int i3 = i2 | (uu5Var.g(griVar) ? 4 : 2) | (uu5Var.e(wv0Var.ordinal()) ? 32 : 16) | (uu5Var.e(wv0Var2 == null ? -1 : wv0Var2.ordinal()) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192) | (uu5Var.i(et5Var2) ? 131072 : 65536);
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            boolean z3 = wv0Var2 != null;
            egc egcVar = x13.j;
            boolean z4 = uu5Var.k(egcVar) == eh7.t;
            wv0 wv0VarK = k(wv0Var, wv0Var2);
            String strN = e77.n(wv0VarK, uu5Var);
            String strM = cg5.m(ual.e0(R.string.backend_copy_activity, new Object[]{strN}, uu5Var), ". ", ual.e0(R.string.backend_copy_activity_desc, new Object[]{strN}, uu5Var));
            zz zzVarB = b00.b(z2 ? 1.0f : 0.0f, ayc.o0(300, 0, null, 6), "copyStage", null, uu5Var, 3120, 20);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var), true), 0.0f, 0.0f, 0.0f, 24.0f, 7);
            be0 be0Var = jn4.c;
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarJ0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z5 = uu5Var.T;
            et5 et5Var3 = ci7.l0;
            if (z5) {
                uu5Var.l(et5Var3);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            jhd jhdVar = hw7.a;
            boolean z6 = z3;
            sr9 sr9VarW = v76.w(dtk.g(ttf.h(ttf.f(leg.F0(pr9Var, 12.0f), 1.0f), 256.0f), hw7.a), ((pl8) uu5Var.k(sl8.a)).a.H, qt.e);
            boolean zG = uu5Var.g(strM);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new u6(strM, (byte) 1);
                uu5Var.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9VarW, (gt5) objT);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarA);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var3);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            ick.c(egcVar.a(eh7.q), ul8.N(-998243045, new s9((Object) wv0Var, (Object) wv0VarK, z4, (Object) zzVarB, (byte) 1), uu5Var), uu5Var, 56);
            uu5Var.r(true);
            sr9 sr9VarH0 = leg.H0(pr9Var, 24.0f, 0.0f, 2);
            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var, 0);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarH0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var3);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA2);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            ayc.k(uu5Var, ttf.h(pr9Var, 12.0f));
            int i4 = ((i3 >> 9) & 14) | 432;
            u6e.u(120, i4, ul8.N(-1089578793, new ab(griVar, (byte) 2), uu5Var), uu5Var, z);
            ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
            u6e.u(180, i4, ul8.N(-532544562, new ab(griVar, (byte) 3), uu5Var), uu5Var, z);
            ayc.k(uu5Var, ttf.h(pr9Var, 20.0f));
            z2 = z;
            u6e.u(240, i4, ul8.N(-1951868593, new zf(griVar, et5Var2, z6, et5Var, z), uu5Var), uu5Var, z2);
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ag(griVar, (Object) wv0Var, (Object) wv0Var2, z2, et5Var, et5Var2, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    /* JADX WARN: Code duplicated, block: B:35:0x0076  */
    /* JADX WARN: Code duplicated, block: B:38:0x007f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:43:0x008e  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00df  */
    /* JADX WARN: Code duplicated, block: B:61:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:65:0x0112  */
    /* JADX WARN: Code duplicated, block: B:67:0x015c  */
    /* JADX WARN: Code duplicated, block: B:70:0x0166  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public static final void c(wv0 wv0Var, wv0 wv0Var2, final boolean z, sr9 sr9Var, boolean z2, uu5 uu5Var, int i2, int i3) {
        boolean z3;
        boolean z4;
        boolean z5;
        f0d f0dVarW;
        boolean z6;
        int iIndexOf;
        final ArrayList arrayListP;
        final int iIndexOf2;
        boolean zI;
        Object objT;
        Object obj;
        Object objT2;
        yz yzVar;
        boolean zI2;
        Object objT3;
        boolean zI3;
        Object objT4;
        boolean zI4;
        Object objT5;
        wv0Var.getClass();
        wv0Var2.getClass();
        sr9Var.getClass();
        uu5Var.k0(-1081700789);
        int i4 = (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | i2 | (uu5Var.e(wv0Var2.ordinal()) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128);
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        int i5 = i3 & 16;
        if (i5 == 0) {
            if ((i2 & 24576) == 0) {
                z3 = z2;
                i4 |= uu5Var.h(z3) ? 16384 : 8192;
            }
            if ((i4 & 9363) != 9362) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i4 & 1, z4)) {
                if (i5 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                List list = b;
                iIndexOf = list.indexOf(wv0Var);
                if (iIndexOf < 0) {
                    iIndexOf = 0;
                }
                arrayListP = p(iIndexOf);
                iIndexOf2 = list.indexOf(wv0Var2);
                zI = uu5Var.i(arrayListP) | uu5Var.e(iIndexOf2);
                objT = uu5Var.T();
                obj = a13.a;
                if (zI || objT == obj) {
                    objT = new bg(arrayListP, iIndexOf2, (byte) 0);
                    uu5Var.t0(objT);
                }
                final gt5 gt5Var = (gt5) objT;
                objT2 = uu5Var.T();
                if (objT2 == obj) {
                    objT2 = bf3.a(0.9471f);
                    uu5Var.t0(objT2);
                }
                yzVar = (yz) objT2;
                zI2 = ((i4 & 57344) == 16384) | uu5Var.i(yzVar);
                objT3 = uu5Var.T();
                if (zI2 || objT3 == obj) {
                    objT3 = new cg(yzVar, null, z6);
                    uu5Var.t0(objT3);
                }
                jn4.h((ut5) objT3, uu5Var, woi.a);
                zI3 = uu5Var.i(yzVar);
                objT4 = uu5Var.T();
                if (zI3 || objT4 == obj) {
                    objT4 = new r9(yzVar, (byte) 2);
                    uu5Var.t0(objT4);
                }
                final et5 et5Var = (et5) objT4;
                zI4 = uu5Var.i(yzVar);
                objT5 = uu5Var.T();
                if (zI4 || objT5 == obj) {
                    objT5 = new r9(yzVar, (byte) 1);
                    uu5Var.t0(objT5);
                }
                final et5 et5Var2 = (et5) objT5;
                egc egcVar = sl8.a;
                final long j2 = ((pl8) uu5Var.k(egcVar)).a.a;
                long j3 = ((pl8) uu5Var.k(egcVar)).a.b;
                final int i6 = iIndexOf;
                qt.a(ttf.d(sr9Var, 1.0f), null, ul8.N(-1679313759, new vt5() { // from class: ef
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // defpackage.vt5
                    public final Object g(Object obj2, Object obj3, Object obj4) {
                        et5 et5Var3;
                        ArrayList arrayList;
                        gt5 gt5Var2;
                        et5 et5Var4;
                        ArrayList arrayList2;
                        byte b2;
                        byte b3;
                        gt5 gt5Var3;
                        int i7;
                        gt5 gt5Var4;
                        int i8;
                        et5 et5Var5;
                        uu5 uu5Var2;
                        gt5 gt5Var5;
                        List list2;
                        pr9 pr9Var;
                        et5 et5Var6;
                        long j4;
                        gt5 gt5Var6;
                        jy1 jy1Var;
                        float f2;
                        ef efVar = this;
                        ao1 ao1Var = (ao1) obj2;
                        uu5 uu5Var3 = (uu5) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        List list3 = dg.b;
                        List list4 = dg.m;
                        ao1Var.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= uu5Var3.g(ao1Var) ? 4 : 2;
                        }
                        byte b4 = 1;
                        int i9 = 0;
                        Object[] objArr = 0;
                        Object[] objArr2 = 0;
                        if (uu5Var3.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                            float fC = (((ao1Var.c() - ((list3.size() * 52.0f) + 0.0f)) + 0.0f) / (list3.size() + 1)) + 0.0f;
                            boolean zD = uu5Var3.d(fC);
                            Object objT6 = uu5Var3.T();
                            jy1 jy1Var2 = a13.a;
                            if (zD || objT6 == jy1Var2) {
                                objT6 = new gf(fC, (byte) (objArr == true ? 1 : 0));
                                uu5Var3.t0(objT6);
                            }
                            gt5 gt5Var7 = (gt5) objT6;
                            et5 et5Var7 = et5Var;
                            boolean zG = uu5Var3.g(et5Var7);
                            int i10 = i6;
                            boolean zE = zG | uu5Var3.e(i10);
                            float f3 = 0.0f;
                            Object objT7 = uu5Var3.T();
                            if (zE || objT7 == jy1Var2) {
                                objT7 = new lf(et5Var7, i10, objArr2 == true ? 1 : 0);
                                uu5Var3.t0(objT7);
                            }
                            gt5 gt5Var8 = (gt5) objT7;
                            float fC2 = (((ao1Var.c() - 216.0f) + 0.0f) / 2.0f) + 0.0f;
                            boolean zD2 = uu5Var3.d(fC2);
                            Object objT8 = uu5Var3.T();
                            if (zD2 || objT8 == jy1Var2) {
                                objT8 = new gf(fC2, b4);
                                uu5Var3.t0(objT8);
                            }
                            gt5 gt5Var9 = (gt5) objT8;
                            long jO = dg.o(((cf4) gt5Var7.j(Integer.valueOf(i10))).q);
                            pw7 pw7VarW = bn1.w();
                            ArrayList arrayList3 = arrayListP;
                            int size = arrayList3.size();
                            int i11 = 0;
                            while (i11 < size) {
                                Object obj5 = arrayList3.get(i11);
                                i11++;
                                int i12 = i9 + 1;
                                if (i9 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                ((Number) obj5).intValue();
                                int i13 = i10;
                                long j5 = ((ef4) gt5Var9.j(Integer.valueOf(i9))).a;
                                pw7VarW.add(new np7((ag5) list4.get(i9), jO, (((long) Float.floatToRawIntBits(ef4.a(j5))) << 32) | (((long) Float.floatToRawIntBits(ef4.b(jO))) & 4294967295L), j5, (i9 * 0.06f) + 0.05f, 0.17f));
                                i9 = i12;
                                size = size;
                                list3 = list3;
                                i10 = i13;
                            }
                            int i14 = i10;
                            List list5 = list3;
                            int size2 = arrayList3.size();
                            int i15 = 0;
                            int i16 = 0;
                            while (i16 < size2) {
                                Object obj6 = arrayList3.get(i16);
                                int i17 = i16 + 1;
                                int i18 = i15 + 1;
                                if (i15 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                int iIntValue2 = ((Number) obj6).intValue();
                                long j6 = ((ef4) gt5Var9.j(Integer.valueOf(i15))).a;
                                long jO2 = dg.o(((cf4) gt5Var7.j(Integer.valueOf(iIntValue2))).q);
                                pw7VarW.add(new np7((ag5) list4.get(i15), j6, (((long) Float.floatToRawIntBits(ef4.a(j6))) << 32) | (((long) Float.floatToRawIntBits(ef4.b(jO2))) & 4294967295L), jO2, (i15 * 0.07f) + 0.42f, 0.2f));
                                i15 = i18;
                                size2 = size2;
                                i16 = i17;
                            }
                            pw7 pw7VarN = bn1.n(pw7VarW);
                            pr9 pr9Var2 = pr9.q;
                            sr9 sr9VarD = ttf.d(pr9Var2, 1.0f);
                            boolean zG2 = uu5Var3.g(et5Var7) | uu5Var3.i(pw7VarN) | uu5Var3.i(arrayList3) | uu5Var3.g(gt5Var7);
                            Object objT9 = uu5Var3.T();
                            if (zG2 || objT9 == jy1Var2) {
                                objT9 = new mf((Object) et5Var7, (Object) pw7VarN, (Object) arrayList3, (Object) gt5Var7, (byte) 0);
                                et5Var3 = et5Var7;
                                arrayList = arrayList3;
                                gt5Var2 = gt5Var7;
                                uu5Var3.t0(objT9);
                            } else {
                                arrayList = arrayList3;
                                et5Var3 = et5Var7;
                                gt5Var2 = gt5Var7;
                            }
                            bn1.a(sr9VarD, (gt5) objT9, uu5Var3, 6);
                            sr9 sr9VarP = ttf.p(tl8.F(pr9Var2, (((cf4) gt5Var2.j(Integer.valueOf(i14))).q - 4.0f) + 0.0f, 172.0f), 60.0f);
                            z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
                            gt5 gt5Var10 = gt5Var9;
                            long j7 = j2;
                            tn1.a(0, uu5Var3, ual.d(sr9VarP, 2.0f, j7, z3gVar));
                            uu5Var3.i0(1087299685);
                            Iterator it = list5.iterator();
                            int i19 = 0;
                            while (true) {
                                boolean zHasNext = it.hasNext();
                                final et5 et5Var8 = et5Var2;
                                pw7 pw7Var = pw7VarN;
                                final gt5 gt5Var11 = gt5Var;
                                if (!zHasNext) {
                                    final gt5 gt5Var12 = gt5Var2;
                                    et5 et5Var9 = et5Var3;
                                    uu5 uu5Var4 = uu5Var3;
                                    pr9 pr9Var3 = pr9Var2;
                                    List list6 = list4;
                                    final long j8 = j7;
                                    float f4 = f3;
                                    ao1 ao1Var2 = ao1Var;
                                    final ArrayList arrayList4 = arrayList;
                                    jy1 jy1Var3 = jy1Var2;
                                    uu5Var4.r(false);
                                    boolean zG3 = uu5Var4.g(et5Var8);
                                    Object objT10 = uu5Var4.T();
                                    if (zG3 || objT10 == jy1Var3) {
                                        objT10 = new ga(et5Var8, (byte) 5);
                                        uu5Var4.t0(objT10);
                                    }
                                    et5 et5Var10 = (et5) objT10;
                                    boolean zG4 = uu5Var4.g(et5Var8);
                                    Object objT11 = uu5Var4.T();
                                    if (zG4 || objT11 == jy1Var3) {
                                        objT11 = new ga(et5Var8, (byte) 3);
                                        uu5Var4.t0(objT11);
                                    }
                                    final int i20 = iIndexOf2;
                                    float f5 = ((cf4) gt5Var12.j(Integer.valueOf(i20))).q + 52.0f + f4;
                                    float f6 = (dg.l / 2.0f) + f4;
                                    dg.f(0, et5Var10, (et5) objT11, uu5Var4, tl8.F(pr9Var3, (((f5 - f6) + f4) - 4.0f) + f4, (((228.0f - f6) + f4) - 4.0f) + f4));
                                    final float f7 = ((cf4) pv2.n0(new cf4((ao1Var2.c() - 24.0f) + f4), new cf4(320.0f))).q;
                                    wv0 wv0Var3 = (wv0) list5.get(i20);
                                    rg1 rg1Var = xe8.v;
                                    sr9 sr9VarG = tl8.G(ao1Var2.a(pr9Var3, rg1Var), f4, 24.0f, 1);
                                    final boolean z7 = z;
                                    List list7 = list6;
                                    dg.h(wv0Var3, et5Var8, j8, f7, z7, sr9VarG, uu5Var4, 0);
                                    sr9 sr9VarD2 = ttf.d(pr9Var3, 1.0f);
                                    boolean zG5 = uu5Var4.g(et5Var8) | uu5Var4.g(gt5Var12) | uu5Var4.e(i20) | uu5Var4.d(f7) | uu5Var4.h(z7) | uu5Var4.i(arrayList4) | uu5Var4.g(gt5Var11) | uu5Var4.f(j8);
                                    Object objT12 = uu5Var4.T();
                                    if (zG5 || objT12 == jy1Var3) {
                                        objT12 = new gt5() { // from class: hf
                                            @Override // defpackage.gt5
                                            public final Object j(Object obj7) {
                                                pw7 pw7Var2;
                                                long j9;
                                                ph4 ph4Var = (ph4) obj7;
                                                ph4Var.getClass();
                                                float fFloatValue = ((Number) et5Var8.b()).floatValue();
                                                int i21 = i20;
                                                Integer numValueOf = Integer.valueOf(i21);
                                                gt5 gt5Var13 = gt5Var12;
                                                float f8 = 52.0f;
                                                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((ph4Var.y0(52.0f) + ph4Var.y0(((cf4) gt5Var13.j(numValueOf)).q)) - ph4Var.y0(4.0f))) << 32) | (((long) Float.floatToRawIntBits((ph4Var.y0(52.0f) + ph4Var.y0(176.0f)) - ph4Var.y0(4.0f))) & 4294967295L);
                                                float f9 = 2.0f;
                                                float fY0 = ((ph4Var.y0(f7) / 2.0f) - ph4Var.y0(dg.k)) - (ph4Var.y0(dg.j) / 2.0f);
                                                float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32)) / 2.0f;
                                                if (z7) {
                                                    fY0 = -fY0;
                                                }
                                                long j10 = 4294967295L;
                                                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat + fY0)) << 32) | (((long) Float.floatToRawIntBits(ph4Var.y0((dg.i / 2.0f) + 0.0f + 24.0f + 0.0f))) & 4294967295L);
                                                pw7 pw7VarW2 = bn1.w();
                                                pw7VarW2.add(new iji(Float.valueOf(0.24f), new rma(jFloatToRawIntBits), new cf4(10.0f)));
                                                pw7VarW2.add(new iji(Float.valueOf(0.43f), new rma(jFloatToRawIntBits2), new cf4(10.0f)));
                                                ArrayList arrayList5 = arrayList4;
                                                int size3 = arrayList5.size();
                                                int i22 = 0;
                                                int i23 = 0;
                                                while (i23 < size3) {
                                                    Object obj8 = arrayList5.get(i23);
                                                    i23++;
                                                    int i24 = i22 + 1;
                                                    if (i22 < 0) {
                                                        bn1.b0();
                                                        throw null;
                                                    }
                                                    int iIntValue3 = ((Number) obj8).intValue();
                                                    if (iIntValue3 != i21) {
                                                        float fY1 = (ph4Var.y0(f8) / f9) + ph4Var.y0(((cf4) gt5Var13.j(Integer.valueOf(iIntValue3))).q);
                                                        float fY2 = ph4Var.y0((dg.g / f9) + 0.0f + 228.0f + dg.h + 0.0f + 0.0f);
                                                        j9 = j10;
                                                        long jFloatToRawIntBits3 = Float.floatToRawIntBits(fY1);
                                                        int iFloatToRawIntBits = Float.floatToRawIntBits(fY2);
                                                        pw7Var2 = pw7VarW2;
                                                        pw7Var2.add(new iji(Float.valueOf(((Number) dg.e.get(((Number) gt5Var11.j(Integer.valueOf(i22))).intValue())).floatValue() - 0.02f), new rma((jFloatToRawIntBits3 << 32) | (((long) iFloatToRawIntBits) & j9)), new cf4(6.0f)));
                                                    } else {
                                                        pw7Var2 = pw7VarW2;
                                                        j9 = j10;
                                                    }
                                                    pw7VarW2 = pw7Var2;
                                                    i22 = i24;
                                                    j10 = j9;
                                                    f8 = 52.0f;
                                                    f9 = 2.0f;
                                                }
                                                ListIterator listIterator = bn1.n(pw7VarW2).listIterator(0);
                                                while (true) {
                                                    ow7 ow7Var = (ow7) listIterator;
                                                    if (!ow7Var.hasNext()) {
                                                        return woi.a;
                                                    }
                                                    iji ijiVar = (iji) ow7Var.next();
                                                    float fFloatValue2 = ((Number) ijiVar.q).floatValue();
                                                    long j11 = ((rma) ijiVar.t).a;
                                                    float f10 = ((cf4) ijiVar.u).q;
                                                    float fN = dg.n(fFloatValue, fFloatValue2, 0.06f);
                                                    if (0.001f <= fN && fN <= 0.999f) {
                                                        ph4.X0(ph4Var, wl2.c((1.0f - fN) * 0.45f, j8), (nl4.d.b(fN) * ph4Var.y0(12.0f)) + ph4Var.y0(f10), j11, 0.0f, new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0, 104);
                                                    }
                                                }
                                            }
                                        };
                                        et5Var4 = et5Var8;
                                        arrayList2 = arrayList4;
                                        uu5Var4.t0(objT12);
                                    } else {
                                        et5Var4 = et5Var8;
                                        arrayList2 = arrayList4;
                                    }
                                    bn1.a(sr9VarD2, (gt5) objT12, uu5Var4, 6);
                                    boolean zG6 = uu5Var4.g(et5Var4) | uu5Var4.g(et5Var9);
                                    Object objT13 = uu5Var4.T();
                                    if (zG6 || objT13 == jy1Var3) {
                                        b2 = 0;
                                        objT13 = new jf(et5Var4, et5Var9, b2);
                                        uu5Var4.t0(objT13);
                                    } else {
                                        b2 = 0;
                                    }
                                    dg.a((et5) objT13, tl8.G(ao1Var2.a(pr9Var3, rg1Var), 0.0f, 24.0f, 1), uu5Var4, b2);
                                    uu5Var4.i0(1087463784);
                                    int size3 = arrayList2.size();
                                    int i21 = 0;
                                    int i22 = 0;
                                    while (i22 < size3) {
                                        Object obj7 = arrayList2.get(i22);
                                        i22++;
                                        int i23 = i21 + 1;
                                        if (i21 < 0) {
                                            bn1.b0();
                                            throw null;
                                        }
                                        ((Number) obj7).intValue();
                                        gt5 gt5Var13 = gt5Var10;
                                        long j9 = ((ef4) gt5Var13.j(Integer.valueOf(i21))).a;
                                        List list8 = list7;
                                        ag5 ag5Var = (ag5) list8.get(i21);
                                        boolean zG7 = uu5Var4.g(et5Var9) | uu5Var4.e(i21);
                                        Object objT14 = uu5Var4.T();
                                        if (zG7 || objT14 == jy1Var3) {
                                            b3 = 0;
                                            objT14 = new kf(et5Var9, i21, b3);
                                            uu5Var4.t0(objT14);
                                        } else {
                                            b3 = 0;
                                        }
                                        dg.i(ag5Var, (et5) objT14, tl8.F(pr9Var3, (ef4.a(j9) - 10.0f) + 0.0f, (ef4.b(j9) - 10.0f) + 0.0f), uu5Var4, b3);
                                        list7 = list8;
                                        i21 = i23;
                                        gt5Var10 = gt5Var13;
                                    }
                                    uu5Var4.r(false);
                                    ListIterator listIterator = pw7Var.listIterator(0);
                                    while (true) {
                                        ow7 ow7Var = (ow7) listIterator;
                                        if (!ow7Var.hasNext()) {
                                            break;
                                        }
                                        np7 np7Var = (np7) ow7Var.next();
                                        boolean zG8 = uu5Var4.g(np7Var) | uu5Var4.g(et5Var9);
                                        Object objT15 = uu5Var4.T();
                                        if (zG8 || objT15 == jy1Var3) {
                                            objT15 = new e5(np7Var, et5Var9, (byte) 2);
                                            uu5Var4.t0(objT15);
                                        }
                                        et5 et5Var11 = (et5) objT15;
                                        boolean zG9 = uu5Var4.g(et5Var9);
                                        Object objT16 = uu5Var4.T();
                                        if (zG9 || objT16 == jy1Var3) {
                                            objT16 = new ga(et5Var9, (byte) 4);
                                            uu5Var4.t0(objT16);
                                        }
                                        dg.d(np7Var, et5Var11, (et5) objT16, uu5Var4, 0);
                                    }
                                } else {
                                    Object next = it.next();
                                    int i24 = i19 + 1;
                                    if (i19 < 0) {
                                        bn1.b0();
                                        throw null;
                                    }
                                    wv0 wv0Var4 = (wv0) next;
                                    et5 et5Var12 = et5Var3;
                                    sr9 sr9VarP2 = ttf.p(tl8.F(pr9Var2, ((cf4) gt5Var2.j(Integer.valueOf(i19))).q, 176.0f), 52.0f);
                                    int i25 = i14;
                                    boolean zE2 = uu5Var3.e(i19) | uu5Var3.e(i25) | uu5Var3.g(gt5Var8) | uu5Var3.g(et5Var8) | uu5Var3.g(gt5Var11) | uu5Var3.i(arrayList);
                                    gt5 gt5Var14 = gt5Var2;
                                    Object objT17 = uu5Var3.T();
                                    if (zE2 || objT17 == jy1Var2) {
                                        gt5Var3 = gt5Var11;
                                        i7 = i19;
                                        gt5Var4 = gt5Var8;
                                        i8 = i25;
                                        objT17 = new nf(i7, i8, gt5Var4, et5Var8, gt5Var3, arrayList);
                                        et5Var5 = et5Var8;
                                        uu5Var3.t0(objT17);
                                    } else {
                                        gt5Var3 = gt5Var11;
                                        i7 = i19;
                                        gt5Var4 = gt5Var8;
                                        i8 = i25;
                                        et5Var5 = et5Var8;
                                    }
                                    sr9 sr9VarZ = ick.Z(sr9VarP2, (gt5) objT17);
                                    wa9 wa9VarC = tn1.c(xe8.u, false);
                                    int iHashCode = Long.hashCode(uu5Var3.U);
                                    scb scbVarM = uu5Var3.m();
                                    sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarZ);
                                    u03.d.getClass();
                                    uu5Var3.m0();
                                    if (uu5Var3.T) {
                                        uu5Var3.l(ci7.l0);
                                    } else {
                                        uu5Var3.w0();
                                    }
                                    tl8.P(akd.y, uu5Var3, wa9VarC);
                                    tl8.P(akd.x, uu5Var3, scbVarM);
                                    tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                                    tl8.K(uu5Var3);
                                    tl8.P(akd.w, uu5Var3, sr9VarF0);
                                    h3b h3bVarO = ck7.O(e77.o(wv0Var4).d, 0, uu5Var3);
                                    sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.d(pr9Var2, 1.0f));
                                    jy1 jy1Var4 = jy1Var2;
                                    et5 et5Var13 = et5Var5;
                                    ArrayList arrayList5 = arrayList;
                                    ao1 ao1Var3 = ao1Var;
                                    pr9 pr9Var4 = pr9Var2;
                                    List list9 = list4;
                                    long j10 = j7;
                                    int i26 = i7;
                                    int i27 = i8;
                                    gt5 gt5Var15 = gt5Var4;
                                    gt5 gt5Var16 = gt5Var3;
                                    byte b5 = 1;
                                    dq4.d(h3bVarO, null, sr9VarH, null, null, 0.0f, null, uu5Var3, 56, 120);
                                    uu5Var3.r(true);
                                    if (i26 != i27) {
                                        uu5Var3.i0(1720119386);
                                        int iIndexOf3 = arrayList5.indexOf(Integer.valueOf(i26));
                                        int iIntValue3 = ((Number) gt5Var16.j(Integer.valueOf(iIndexOf3))).intValue();
                                        boolean zG10 = uu5Var3.g(et5Var13) | uu5Var3.e(iIntValue3);
                                        Object objT18 = uu5Var3.T();
                                        jy1Var = jy1Var4;
                                        if (zG10 || objT18 == jy1Var) {
                                            objT18 = new kf(et5Var13, iIntValue3, b5);
                                            uu5Var3.t0(objT18);
                                        }
                                        gt5Var5 = gt5Var14;
                                        float f8 = ((cf4) gt5Var5.j(Integer.valueOf(i26))).q + 52.0f + 0.0f;
                                        float f9 = dg.a;
                                        float f10 = (((176.0f - f9) + 0.0f) - 10.0f) + 0.0f;
                                        dg.g((et5) objT18, tl8.F(pr9Var4, (((f8 + f9) + 0.0f) - 10.0f) + 0.0f, f10), uu5Var3, 0);
                                        boolean zG11 = uu5Var3.g(et5Var13) | uu5Var3.e(iIntValue3) | uu5Var3.g(et5Var12);
                                        Object objT19 = uu5Var3.T();
                                        if (zG11 || objT19 == jy1Var) {
                                            objT19 = new of((byte) 0, iIntValue3, et5Var13, et5Var12);
                                            uu5Var3.t0(objT19);
                                        }
                                        et5 et5Var14 = (et5) objT19;
                                        boolean zG12 = uu5Var3.g(et5Var13) | uu5Var3.e(iIntValue3);
                                        Object objT20 = uu5Var3.T();
                                        if (zG12 || objT20 == jy1Var) {
                                            objT20 = new kf(et5Var13, iIntValue3, (byte) 2);
                                            uu5Var3.t0(objT20);
                                        }
                                        et5Var6 = et5Var12;
                                        uu5Var2 = uu5Var3;
                                        f2 = 0.0f;
                                        pr9Var = pr9Var4;
                                        j4 = j10;
                                        dg.e(et5Var14, (et5) objT20, j4, tl8.F(pr9Var4, (((52.0f - dg.f) + 0.0f) / 2.0f) + 0.0f + ((cf4) gt5Var5.j(Integer.valueOf(i26))).q + 0.0f, 228.0f + dg.h + 0.0f), uu5Var2, 0);
                                        list2 = list9;
                                        ag5 ag5Var2 = (ag5) list2.get(iIndexOf3);
                                        gt5Var6 = gt5Var15;
                                        boolean zG13 = uu5Var2.g(gt5Var6) | uu5Var2.e(i26);
                                        Object objT21 = uu5Var2.T();
                                        if (zG13 || objT21 == jy1Var) {
                                            objT21 = new pf(gt5Var6, i26, (byte) 0);
                                            uu5Var2.t0(objT21);
                                        }
                                        dg.i(ag5Var2, (et5) objT21, tl8.F(pr9Var, (((((((cf4) gt5Var5.j(Integer.valueOf(i26))).q + 52.0f) + 0.0f) + f9) + 0.0f) - 10.0f) + 0.0f, f10), uu5Var2, 0);
                                        uu5Var2.r(false);
                                    } else {
                                        uu5Var2 = uu5Var3;
                                        gt5Var5 = gt5Var14;
                                        list2 = list9;
                                        pr9Var = pr9Var4;
                                        et5Var6 = et5Var12;
                                        j4 = j10;
                                        gt5Var6 = gt5Var15;
                                        jy1Var = jy1Var4;
                                        f2 = 0.0f;
                                        uu5Var2.i0(1721337934);
                                        uu5Var2.r(false);
                                    }
                                    list4 = list2;
                                    gt5Var2 = gt5Var5;
                                    pr9Var2 = pr9Var;
                                    uu5Var3 = uu5Var2;
                                    gt5Var8 = gt5Var6;
                                    arrayList = arrayList5;
                                    ao1Var = ao1Var3;
                                    i14 = i27;
                                    jy1Var2 = jy1Var;
                                    f3 = f2;
                                    pw7VarN = pw7Var;
                                    efVar = this;
                                    j7 = j4;
                                    i19 = i24;
                                    et5Var3 = et5Var6;
                                }
                            }
                        } else {
                            uu5Var3.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 3072, 6);
                z5 = z6;
            } else {
                uu5Var.b0();
                z5 = z3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ff(wv0Var, wv0Var2, z, sr9Var, z5, i2, i3);
            }
        }
        i4 |= 24576;
        z3 = z2;
        if ((i4 & 9363) != 9362) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (uu5Var.Y(i4 & 1, z4)) {
            if (i5 != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            List list2 = b;
            iIndexOf = list2.indexOf(wv0Var);
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
            arrayListP = p(iIndexOf);
            iIndexOf2 = list2.indexOf(wv0Var2);
            zI = uu5Var.i(arrayListP) | uu5Var.e(iIndexOf2);
            objT = uu5Var.T();
            obj = a13.a;
            if (zI) {
                objT = new bg(arrayListP, iIndexOf2, (byte) 0);
                uu5Var.t0(objT);
            } else {
                objT = new bg(arrayListP, iIndexOf2, (byte) 0);
                uu5Var.t0(objT);
            }
            final gt5 gt5Var2 = (gt5) objT;
            objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = bf3.a(0.9471f);
                uu5Var.t0(objT2);
            }
            yzVar = (yz) objT2;
            zI2 = ((i4 & 57344) == 16384) | uu5Var.i(yzVar);
            objT3 = uu5Var.T();
            if (zI2) {
                objT3 = new cg(yzVar, null, z6);
                uu5Var.t0(objT3);
            } else {
                objT3 = new cg(yzVar, null, z6);
                uu5Var.t0(objT3);
            }
            jn4.h((ut5) objT3, uu5Var, woi.a);
            zI3 = uu5Var.i(yzVar);
            objT4 = uu5Var.T();
            if (zI3) {
                objT4 = new r9(yzVar, (byte) 2);
                uu5Var.t0(objT4);
            } else {
                objT4 = new r9(yzVar, (byte) 2);
                uu5Var.t0(objT4);
            }
            final et5 et5Var3 = (et5) objT4;
            zI4 = uu5Var.i(yzVar);
            objT5 = uu5Var.T();
            if (zI4) {
                objT5 = new r9(yzVar, (byte) 1);
                uu5Var.t0(objT5);
            } else {
                objT5 = new r9(yzVar, (byte) 1);
                uu5Var.t0(objT5);
            }
            final et5 et5Var4 = (et5) objT5;
            egc egcVar2 = sl8.a;
            final long j4 = ((pl8) uu5Var.k(egcVar2)).a.a;
            long j5 = ((pl8) uu5Var.k(egcVar2)).a.b;
            final int i7 = iIndexOf;
            qt.a(ttf.d(sr9Var, 1.0f), null, ul8.N(-1679313759, new vt5() { // from class: ef
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.vt5
                public final Object g(Object obj2, Object obj3, Object obj4) {
                    et5 et5Var5;
                    ArrayList arrayList;
                    gt5 gt5Var3;
                    et5 et5Var6;
                    ArrayList arrayList2;
                    byte b2;
                    byte b3;
                    gt5 gt5Var4;
                    int i8;
                    gt5 gt5Var5;
                    int i9;
                    et5 et5Var7;
                    uu5 uu5Var2;
                    gt5 gt5Var6;
                    List list3;
                    pr9 pr9Var;
                    et5 et5Var8;
                    long j6;
                    gt5 gt5Var7;
                    jy1 jy1Var;
                    float f2;
                    ef efVar = this;
                    ao1 ao1Var = (ao1) obj2;
                    uu5 uu5Var3 = (uu5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    List list4 = dg.b;
                    List list5 = dg.m;
                    ao1Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var3.g(ao1Var) ? 4 : 2;
                    }
                    byte b4 = 1;
                    int i10 = 0;
                    Object[] objArr = 0;
                    Object[] objArr2 = 0;
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fC = (((ao1Var.c() - ((list4.size() * 52.0f) + 0.0f)) + 0.0f) / (list4.size() + 1)) + 0.0f;
                        boolean zD = uu5Var3.d(fC);
                        Object objT6 = uu5Var3.T();
                        jy1 jy1Var2 = a13.a;
                        if (zD || objT6 == jy1Var2) {
                            objT6 = new gf(fC, (byte) (objArr == true ? 1 : 0));
                            uu5Var3.t0(objT6);
                        }
                        gt5 gt5Var8 = (gt5) objT6;
                        et5 et5Var9 = et5Var3;
                        boolean zG = uu5Var3.g(et5Var9);
                        int i11 = i7;
                        boolean zE = zG | uu5Var3.e(i11);
                        float f3 = 0.0f;
                        Object objT7 = uu5Var3.T();
                        if (zE || objT7 == jy1Var2) {
                            objT7 = new lf(et5Var9, i11, objArr2 == true ? 1 : 0);
                            uu5Var3.t0(objT7);
                        }
                        gt5 gt5Var9 = (gt5) objT7;
                        float fC2 = (((ao1Var.c() - 216.0f) + 0.0f) / 2.0f) + 0.0f;
                        boolean zD2 = uu5Var3.d(fC2);
                        Object objT8 = uu5Var3.T();
                        if (zD2 || objT8 == jy1Var2) {
                            objT8 = new gf(fC2, b4);
                            uu5Var3.t0(objT8);
                        }
                        gt5 gt5Var10 = (gt5) objT8;
                        long jO = dg.o(((cf4) gt5Var8.j(Integer.valueOf(i11))).q);
                        pw7 pw7VarW = bn1.w();
                        ArrayList arrayList3 = arrayListP;
                        int size = arrayList3.size();
                        int i12 = 0;
                        while (i12 < size) {
                            Object obj5 = arrayList3.get(i12);
                            i12++;
                            int i13 = i10 + 1;
                            if (i10 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            ((Number) obj5).intValue();
                            int i14 = i11;
                            long j7 = ((ef4) gt5Var10.j(Integer.valueOf(i10))).a;
                            pw7VarW.add(new np7((ag5) list5.get(i10), jO, (((long) Float.floatToRawIntBits(ef4.a(j7))) << 32) | (((long) Float.floatToRawIntBits(ef4.b(jO))) & 4294967295L), j7, (i10 * 0.06f) + 0.05f, 0.17f));
                            i10 = i13;
                            size = size;
                            list4 = list4;
                            i11 = i14;
                        }
                        int i15 = i11;
                        List list6 = list4;
                        int size2 = arrayList3.size();
                        int i16 = 0;
                        int i17 = 0;
                        while (i17 < size2) {
                            Object obj6 = arrayList3.get(i17);
                            int i18 = i17 + 1;
                            int i19 = i16 + 1;
                            if (i16 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            int iIntValue2 = ((Number) obj6).intValue();
                            long j8 = ((ef4) gt5Var10.j(Integer.valueOf(i16))).a;
                            long jO2 = dg.o(((cf4) gt5Var8.j(Integer.valueOf(iIntValue2))).q);
                            pw7VarW.add(new np7((ag5) list5.get(i16), j8, (((long) Float.floatToRawIntBits(ef4.a(j8))) << 32) | (((long) Float.floatToRawIntBits(ef4.b(jO2))) & 4294967295L), jO2, (i16 * 0.07f) + 0.42f, 0.2f));
                            i16 = i19;
                            size2 = size2;
                            i17 = i18;
                        }
                        pw7 pw7VarN = bn1.n(pw7VarW);
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarD = ttf.d(pr9Var2, 1.0f);
                        boolean zG2 = uu5Var3.g(et5Var9) | uu5Var3.i(pw7VarN) | uu5Var3.i(arrayList3) | uu5Var3.g(gt5Var8);
                        Object objT9 = uu5Var3.T();
                        if (zG2 || objT9 == jy1Var2) {
                            objT9 = new mf((Object) et5Var9, (Object) pw7VarN, (Object) arrayList3, (Object) gt5Var8, (byte) 0);
                            et5Var5 = et5Var9;
                            arrayList = arrayList3;
                            gt5Var3 = gt5Var8;
                            uu5Var3.t0(objT9);
                        } else {
                            arrayList = arrayList3;
                            et5Var5 = et5Var9;
                            gt5Var3 = gt5Var8;
                        }
                        bn1.a(sr9VarD, (gt5) objT9, uu5Var3, 6);
                        sr9 sr9VarP = ttf.p(tl8.F(pr9Var2, (((cf4) gt5Var3.j(Integer.valueOf(i15))).q - 4.0f) + 0.0f, 172.0f), 60.0f);
                        z3g z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
                        gt5 gt5Var11 = gt5Var10;
                        long j9 = j4;
                        tn1.a(0, uu5Var3, ual.d(sr9VarP, 2.0f, j9, z3gVar));
                        uu5Var3.i0(1087299685);
                        Iterator it = list6.iterator();
                        int i110 = 0;
                        while (true) {
                            boolean zHasNext = it.hasNext();
                            final et5 et5Var10 = et5Var4;
                            pw7 pw7Var = pw7VarN;
                            final gt5 gt5Var12 = gt5Var2;
                            if (!zHasNext) {
                                final gt5 gt5Var13 = gt5Var3;
                                et5 et5Var11 = et5Var5;
                                uu5 uu5Var4 = uu5Var3;
                                pr9 pr9Var3 = pr9Var2;
                                List list7 = list5;
                                final long j10 = j9;
                                float f4 = f3;
                                ao1 ao1Var2 = ao1Var;
                                final ArrayList arrayList4 = arrayList;
                                jy1 jy1Var3 = jy1Var2;
                                uu5Var4.r(false);
                                boolean zG3 = uu5Var4.g(et5Var10);
                                Object objT10 = uu5Var4.T();
                                if (zG3 || objT10 == jy1Var3) {
                                    objT10 = new ga(et5Var10, (byte) 5);
                                    uu5Var4.t0(objT10);
                                }
                                et5 et5Var12 = (et5) objT10;
                                boolean zG4 = uu5Var4.g(et5Var10);
                                Object objT11 = uu5Var4.T();
                                if (zG4 || objT11 == jy1Var3) {
                                    objT11 = new ga(et5Var10, (byte) 3);
                                    uu5Var4.t0(objT11);
                                }
                                final int i20 = iIndexOf2;
                                float f5 = ((cf4) gt5Var13.j(Integer.valueOf(i20))).q + 52.0f + f4;
                                float f6 = (dg.l / 2.0f) + f4;
                                dg.f(0, et5Var12, (et5) objT11, uu5Var4, tl8.F(pr9Var3, (((f5 - f6) + f4) - 4.0f) + f4, (((228.0f - f6) + f4) - 4.0f) + f4));
                                final float f7 = ((cf4) pv2.n0(new cf4((ao1Var2.c() - 24.0f) + f4), new cf4(320.0f))).q;
                                wv0 wv0Var3 = (wv0) list6.get(i20);
                                rg1 rg1Var = xe8.v;
                                sr9 sr9VarG = tl8.G(ao1Var2.a(pr9Var3, rg1Var), f4, 24.0f, 1);
                                final boolean z7 = z;
                                List list8 = list7;
                                dg.h(wv0Var3, et5Var10, j10, f7, z7, sr9VarG, uu5Var4, 0);
                                sr9 sr9VarD2 = ttf.d(pr9Var3, 1.0f);
                                boolean zG5 = uu5Var4.g(et5Var10) | uu5Var4.g(gt5Var13) | uu5Var4.e(i20) | uu5Var4.d(f7) | uu5Var4.h(z7) | uu5Var4.i(arrayList4) | uu5Var4.g(gt5Var12) | uu5Var4.f(j10);
                                Object objT12 = uu5Var4.T();
                                if (zG5 || objT12 == jy1Var3) {
                                    objT12 = new gt5() { // from class: hf
                                        @Override // defpackage.gt5
                                        public final Object j(Object obj7) {
                                            pw7 pw7Var2;
                                            long j11;
                                            ph4 ph4Var = (ph4) obj7;
                                            ph4Var.getClass();
                                            float fFloatValue = ((Number) et5Var10.b()).floatValue();
                                            int i21 = i20;
                                            Integer numValueOf = Integer.valueOf(i21);
                                            gt5 gt5Var14 = gt5Var13;
                                            float f8 = 52.0f;
                                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((ph4Var.y0(52.0f) + ph4Var.y0(((cf4) gt5Var14.j(numValueOf)).q)) - ph4Var.y0(4.0f))) << 32) | (((long) Float.floatToRawIntBits((ph4Var.y0(52.0f) + ph4Var.y0(176.0f)) - ph4Var.y0(4.0f))) & 4294967295L);
                                            float f9 = 2.0f;
                                            float fY0 = ((ph4Var.y0(f7) / 2.0f) - ph4Var.y0(dg.k)) - (ph4Var.y0(dg.j) / 2.0f);
                                            float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32)) / 2.0f;
                                            if (z7) {
                                                fY0 = -fY0;
                                            }
                                            long j12 = 4294967295L;
                                            long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fIntBitsToFloat + fY0)) << 32) | (((long) Float.floatToRawIntBits(ph4Var.y0((dg.i / 2.0f) + 0.0f + 24.0f + 0.0f))) & 4294967295L);
                                            pw7 pw7VarW2 = bn1.w();
                                            pw7VarW2.add(new iji(Float.valueOf(0.24f), new rma(jFloatToRawIntBits), new cf4(10.0f)));
                                            pw7VarW2.add(new iji(Float.valueOf(0.43f), new rma(jFloatToRawIntBits2), new cf4(10.0f)));
                                            ArrayList arrayList5 = arrayList4;
                                            int size3 = arrayList5.size();
                                            int i22 = 0;
                                            int i23 = 0;
                                            while (i23 < size3) {
                                                Object obj8 = arrayList5.get(i23);
                                                i23++;
                                                int i24 = i22 + 1;
                                                if (i22 < 0) {
                                                    bn1.b0();
                                                    throw null;
                                                }
                                                int iIntValue3 = ((Number) obj8).intValue();
                                                if (iIntValue3 != i21) {
                                                    float fY1 = (ph4Var.y0(f8) / f9) + ph4Var.y0(((cf4) gt5Var14.j(Integer.valueOf(iIntValue3))).q);
                                                    float fY2 = ph4Var.y0((dg.g / f9) + 0.0f + 228.0f + dg.h + 0.0f + 0.0f);
                                                    j11 = j12;
                                                    long jFloatToRawIntBits3 = Float.floatToRawIntBits(fY1);
                                                    int iFloatToRawIntBits = Float.floatToRawIntBits(fY2);
                                                    pw7Var2 = pw7VarW2;
                                                    pw7Var2.add(new iji(Float.valueOf(((Number) dg.e.get(((Number) gt5Var12.j(Integer.valueOf(i22))).intValue())).floatValue() - 0.02f), new rma((jFloatToRawIntBits3 << 32) | (((long) iFloatToRawIntBits) & j11)), new cf4(6.0f)));
                                                } else {
                                                    pw7Var2 = pw7VarW2;
                                                    j11 = j12;
                                                }
                                                pw7VarW2 = pw7Var2;
                                                i22 = i24;
                                                j12 = j11;
                                                f8 = 52.0f;
                                                f9 = 2.0f;
                                            }
                                            ListIterator listIterator = bn1.n(pw7VarW2).listIterator(0);
                                            while (true) {
                                                ow7 ow7Var = (ow7) listIterator;
                                                if (!ow7Var.hasNext()) {
                                                    return woi.a;
                                                }
                                                iji ijiVar = (iji) ow7Var.next();
                                                float fFloatValue2 = ((Number) ijiVar.q).floatValue();
                                                long j13 = ((rma) ijiVar.t).a;
                                                float f10 = ((cf4) ijiVar.u).q;
                                                float fN = dg.n(fFloatValue, fFloatValue2, 0.06f);
                                                if (0.001f <= fN && fN <= 0.999f) {
                                                    ph4.X0(ph4Var, wl2.c((1.0f - fN) * 0.45f, j10), (nl4.d.b(fN) * ph4Var.y0(12.0f)) + ph4Var.y0(f10), j13, 0.0f, new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0, 104);
                                                }
                                            }
                                        }
                                    };
                                    et5Var6 = et5Var10;
                                    arrayList2 = arrayList4;
                                    uu5Var4.t0(objT12);
                                } else {
                                    et5Var6 = et5Var10;
                                    arrayList2 = arrayList4;
                                }
                                bn1.a(sr9VarD2, (gt5) objT12, uu5Var4, 6);
                                boolean zG6 = uu5Var4.g(et5Var6) | uu5Var4.g(et5Var11);
                                Object objT13 = uu5Var4.T();
                                if (zG6 || objT13 == jy1Var3) {
                                    b2 = 0;
                                    objT13 = new jf(et5Var6, et5Var11, b2);
                                    uu5Var4.t0(objT13);
                                } else {
                                    b2 = 0;
                                }
                                dg.a((et5) objT13, tl8.G(ao1Var2.a(pr9Var3, rg1Var), 0.0f, 24.0f, 1), uu5Var4, b2);
                                uu5Var4.i0(1087463784);
                                int size3 = arrayList2.size();
                                int i21 = 0;
                                int i22 = 0;
                                while (i22 < size3) {
                                    Object obj7 = arrayList2.get(i22);
                                    i22++;
                                    int i23 = i21 + 1;
                                    if (i21 < 0) {
                                        bn1.b0();
                                        throw null;
                                    }
                                    ((Number) obj7).intValue();
                                    gt5 gt5Var14 = gt5Var11;
                                    long j11 = ((ef4) gt5Var14.j(Integer.valueOf(i21))).a;
                                    List list9 = list8;
                                    ag5 ag5Var = (ag5) list9.get(i21);
                                    boolean zG7 = uu5Var4.g(et5Var11) | uu5Var4.e(i21);
                                    Object objT14 = uu5Var4.T();
                                    if (zG7 || objT14 == jy1Var3) {
                                        b3 = 0;
                                        objT14 = new kf(et5Var11, i21, b3);
                                        uu5Var4.t0(objT14);
                                    } else {
                                        b3 = 0;
                                    }
                                    dg.i(ag5Var, (et5) objT14, tl8.F(pr9Var3, (ef4.a(j11) - 10.0f) + 0.0f, (ef4.b(j11) - 10.0f) + 0.0f), uu5Var4, b3);
                                    list8 = list9;
                                    i21 = i23;
                                    gt5Var11 = gt5Var14;
                                }
                                uu5Var4.r(false);
                                ListIterator listIterator = pw7Var.listIterator(0);
                                while (true) {
                                    ow7 ow7Var = (ow7) listIterator;
                                    if (!ow7Var.hasNext()) {
                                        break;
                                    }
                                    np7 np7Var = (np7) ow7Var.next();
                                    boolean zG8 = uu5Var4.g(np7Var) | uu5Var4.g(et5Var11);
                                    Object objT15 = uu5Var4.T();
                                    if (zG8 || objT15 == jy1Var3) {
                                        objT15 = new e5(np7Var, et5Var11, (byte) 2);
                                        uu5Var4.t0(objT15);
                                    }
                                    et5 et5Var13 = (et5) objT15;
                                    boolean zG9 = uu5Var4.g(et5Var11);
                                    Object objT16 = uu5Var4.T();
                                    if (zG9 || objT16 == jy1Var3) {
                                        objT16 = new ga(et5Var11, (byte) 4);
                                        uu5Var4.t0(objT16);
                                    }
                                    dg.d(np7Var, et5Var13, (et5) objT16, uu5Var4, 0);
                                }
                            } else {
                                Object next = it.next();
                                int i24 = i110 + 1;
                                if (i110 < 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                wv0 wv0Var4 = (wv0) next;
                                et5 et5Var14 = et5Var5;
                                sr9 sr9VarP2 = ttf.p(tl8.F(pr9Var2, ((cf4) gt5Var3.j(Integer.valueOf(i110))).q, 176.0f), 52.0f);
                                int i25 = i15;
                                boolean zE2 = uu5Var3.e(i110) | uu5Var3.e(i25) | uu5Var3.g(gt5Var9) | uu5Var3.g(et5Var10) | uu5Var3.g(gt5Var12) | uu5Var3.i(arrayList);
                                gt5 gt5Var15 = gt5Var3;
                                Object objT17 = uu5Var3.T();
                                if (zE2 || objT17 == jy1Var2) {
                                    gt5Var4 = gt5Var12;
                                    i8 = i110;
                                    gt5Var5 = gt5Var9;
                                    i9 = i25;
                                    objT17 = new nf(i8, i9, gt5Var5, et5Var10, gt5Var4, arrayList);
                                    et5Var7 = et5Var10;
                                    uu5Var3.t0(objT17);
                                } else {
                                    gt5Var4 = gt5Var12;
                                    i8 = i110;
                                    gt5Var5 = gt5Var9;
                                    i9 = i25;
                                    et5Var7 = et5Var10;
                                }
                                sr9 sr9VarZ = ick.Z(sr9VarP2, (gt5) objT17);
                                wa9 wa9VarC = tn1.c(xe8.u, false);
                                int iHashCode = Long.hashCode(uu5Var3.U);
                                scb scbVarM = uu5Var3.m();
                                sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarZ);
                                u03.d.getClass();
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    uu5Var3.l(ci7.l0);
                                } else {
                                    uu5Var3.w0();
                                }
                                tl8.P(akd.y, uu5Var3, wa9VarC);
                                tl8.P(akd.x, uu5Var3, scbVarM);
                                tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                                tl8.K(uu5Var3);
                                tl8.P(akd.w, uu5Var3, sr9VarF0);
                                h3b h3bVarO = ck7.O(e77.o(wv0Var4).d, 0, uu5Var3);
                                sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.d(pr9Var2, 1.0f));
                                jy1 jy1Var4 = jy1Var2;
                                et5 et5Var15 = et5Var7;
                                ArrayList arrayList5 = arrayList;
                                ao1 ao1Var3 = ao1Var;
                                pr9 pr9Var4 = pr9Var2;
                                List list10 = list5;
                                long j12 = j9;
                                int i26 = i8;
                                int i27 = i9;
                                gt5 gt5Var16 = gt5Var5;
                                gt5 gt5Var17 = gt5Var4;
                                byte b5 = 1;
                                dq4.d(h3bVarO, null, sr9VarH, null, null, 0.0f, null, uu5Var3, 56, 120);
                                uu5Var3.r(true);
                                if (i26 != i27) {
                                    uu5Var3.i0(1720119386);
                                    int iIndexOf3 = arrayList5.indexOf(Integer.valueOf(i26));
                                    int iIntValue3 = ((Number) gt5Var17.j(Integer.valueOf(iIndexOf3))).intValue();
                                    boolean zG10 = uu5Var3.g(et5Var15) | uu5Var3.e(iIntValue3);
                                    Object objT18 = uu5Var3.T();
                                    jy1Var = jy1Var4;
                                    if (zG10 || objT18 == jy1Var) {
                                        objT18 = new kf(et5Var15, iIntValue3, b5);
                                        uu5Var3.t0(objT18);
                                    }
                                    gt5Var6 = gt5Var15;
                                    float f8 = ((cf4) gt5Var6.j(Integer.valueOf(i26))).q + 52.0f + 0.0f;
                                    float f9 = dg.a;
                                    float f10 = (((176.0f - f9) + 0.0f) - 10.0f) + 0.0f;
                                    dg.g((et5) objT18, tl8.F(pr9Var4, (((f8 + f9) + 0.0f) - 10.0f) + 0.0f, f10), uu5Var3, 0);
                                    boolean zG11 = uu5Var3.g(et5Var15) | uu5Var3.e(iIntValue3) | uu5Var3.g(et5Var14);
                                    Object objT19 = uu5Var3.T();
                                    if (zG11 || objT19 == jy1Var) {
                                        objT19 = new of((byte) 0, iIntValue3, et5Var15, et5Var14);
                                        uu5Var3.t0(objT19);
                                    }
                                    et5 et5Var16 = (et5) objT19;
                                    boolean zG12 = uu5Var3.g(et5Var15) | uu5Var3.e(iIntValue3);
                                    Object objT20 = uu5Var3.T();
                                    if (zG12 || objT20 == jy1Var) {
                                        objT20 = new kf(et5Var15, iIntValue3, (byte) 2);
                                        uu5Var3.t0(objT20);
                                    }
                                    et5Var8 = et5Var14;
                                    uu5Var2 = uu5Var3;
                                    f2 = 0.0f;
                                    pr9Var = pr9Var4;
                                    j6 = j12;
                                    dg.e(et5Var16, (et5) objT20, j6, tl8.F(pr9Var4, (((52.0f - dg.f) + 0.0f) / 2.0f) + 0.0f + ((cf4) gt5Var6.j(Integer.valueOf(i26))).q + 0.0f, 228.0f + dg.h + 0.0f), uu5Var2, 0);
                                    list3 = list10;
                                    ag5 ag5Var2 = (ag5) list3.get(iIndexOf3);
                                    gt5Var7 = gt5Var16;
                                    boolean zG13 = uu5Var2.g(gt5Var7) | uu5Var2.e(i26);
                                    Object objT21 = uu5Var2.T();
                                    if (zG13 || objT21 == jy1Var) {
                                        objT21 = new pf(gt5Var7, i26, (byte) 0);
                                        uu5Var2.t0(objT21);
                                    }
                                    dg.i(ag5Var2, (et5) objT21, tl8.F(pr9Var, (((((((cf4) gt5Var6.j(Integer.valueOf(i26))).q + 52.0f) + 0.0f) + f9) + 0.0f) - 10.0f) + 0.0f, f10), uu5Var2, 0);
                                    uu5Var2.r(false);
                                } else {
                                    uu5Var2 = uu5Var3;
                                    gt5Var6 = gt5Var15;
                                    list3 = list10;
                                    pr9Var = pr9Var4;
                                    et5Var8 = et5Var14;
                                    j6 = j12;
                                    gt5Var7 = gt5Var16;
                                    jy1Var = jy1Var4;
                                    f2 = 0.0f;
                                    uu5Var2.i0(1721337934);
                                    uu5Var2.r(false);
                                }
                                list5 = list3;
                                gt5Var3 = gt5Var6;
                                pr9Var2 = pr9Var;
                                uu5Var3 = uu5Var2;
                                gt5Var9 = gt5Var7;
                                arrayList = arrayList5;
                                ao1Var = ao1Var3;
                                i15 = i27;
                                jy1Var2 = jy1Var;
                                f3 = f2;
                                pw7VarN = pw7Var;
                                efVar = this;
                                j9 = j6;
                                i110 = i24;
                                et5Var5 = et5Var8;
                            }
                        }
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 3072, 6);
            z5 = z6;
        } else {
            uu5Var.b0();
            z5 = z3;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ff(wv0Var, wv0Var2, z, sr9Var, z5, i2, i3);
        }
    }

    public static final void d(np7 np7Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i2) {
        uu5Var.k0(-1996604954);
        int i3 = i2 | (uu5Var.g(np7Var) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            boolean z = ((i3 & 112) == 32) | ((i3 & 896) == 256) | ((i3 & 14) == 4);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new f5(et5Var, et5Var2, np7Var);
                uu5Var.t0(objT);
            }
            sr9 sr9VarZ = ick.Z(pr9.q, (gt5) objT);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarZ);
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
            ag5 ag5Var = np7Var.a;
            r9g.a(ag5Var.a, ag5Var.b, 0.0f, uu5Var, 0, 4);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(np7Var, et5Var, et5Var2, false, i2, (byte) 2);
        }
    }

    public static final void e(final et5 et5Var, final et5 et5Var2, final long j2, final sr9 sr9Var, uu5 uu5Var, final int i2) {
        uu5Var.k0(702742329);
        int i3 = i2 | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.i(et5Var2) ? 32 : 16) | (uu5Var.f(j2) ? 256 : 128) | (uu5Var.g(sr9Var) ? 2048 : 1024);
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            long j3 = ((pl8) uu5Var.k(sl8.a)).a.A;
            sr9 sr9VarQ = ttf.q(sr9Var, f, g);
            boolean z = (i3 & 14) == 4;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = new qf(et5Var, b2);
                uu5Var.t0(objT);
            }
            sr9 sr9VarZ = ick.Z(sr9VarQ, (gt5) objT);
            boolean zF = ((i3 & 112) == 32) | uu5Var.f(j3) | ((i3 & 896) == 256);
            Object objT2 = uu5Var.T();
            if (zF || objT2 == jy1Var) {
                rf rfVar = new rf(et5Var2, j3, j2, (byte) 0);
                uu5Var.t0(rfVar);
                objT2 = rfVar;
            }
            tn1.a(0, uu5Var, bv3.r(sr9VarZ, (gt5) objT2));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(et5Var2, j2, sr9Var, i2) { // from class: sf
                public final /* synthetic */ et5 t;
                public final /* synthetic */ long u;
                public final /* synthetic */ sr9 v;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    dg.e(this.q, this.t, this.u, this.v, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void f(int i2, et5 et5Var, et5 et5Var2, uu5 uu5Var, sr9 sr9Var) {
        uu5Var.k0(-159548721);
        int i3 = (uu5Var.i(et5Var) ? 4 : 2) | i2 | (uu5Var.i(et5Var2) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            zk4 zk4Var = sl8.a;
            long j2 = ((pl8) uu5Var.k(zk4Var)).a.s;
            sr9 sr9VarP = ttf.p(sr9Var, l);
            boolean z = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new tf(et5Var, et5Var2, (byte) 0);
                uu5Var.t0(objT);
            }
            sr9 sr9VarZ = ick.Z(sr9VarP, (gt5) objT);
            long j3 = ((pl8) uu5Var.k(zk4Var)).a.p;
            jhd jhdVar = khd.a;
            sr9 sr9VarD = ual.d(v76.w(sr9VarZ, j3, jhdVar), 1.0f, ((pl8) uu5Var.k(zk4Var)).a.B, jhdVar);
            xhd xhdVarA = uhd.a(new ee0(2.0f, true, new cc(xe8.H, (byte) 1)), xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarD);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            uu5Var.i0(-686150994);
            for (int i4 = 0; i4 < 3; i4++) {
                tn1.a(0, uu5Var, v76.w(ttf.p(pr9.q, 3.0f), j2, khd.a));
            }
            uu5Var.r(false);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uf(et5Var, et5Var2, sr9Var, i2, (byte) 0);
        }
    }

    public static final void g(et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-1719700710);
        byte b2 = 2;
        int i3 = (uu5Var.i(et5Var) ? 4 : 2) | i2 | (uu5Var.g(sr9Var) ? 32 : 16);
        byte b3 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            cn2 cn2Var = ((pl8) uu5Var.k(sl8.a)).a;
            sr9 sr9VarP = ttf.p(sr9Var, 20.0f);
            boolean z = (i3 & 14) == 4;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new qf(et5Var, b2);
                uu5Var.t0(objT);
            }
            sr9 sr9VarZ = ick.Z(sr9VarP, (gt5) objT);
            long j2 = cn2Var.p;
            jhd jhdVar = khd.a;
            sr9 sr9VarD = ual.d(v76.w(sr9VarZ, j2, jhdVar), 1.0f, cn2Var.B, jhdVar);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarD);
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
            jw6 jw6VarB = u6e.c;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Rounded.Add", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(18.0f, 13.0f);
                q6bVar.g(-5.0f);
                q6bVar.o(5.0f);
                q6bVar.e(0.0f, 0.55f, -0.45f, 1.0f, -1.0f, 1.0f);
                q6bVar.m(-1.0f, -0.45f, -1.0f, -1.0f);
                q6bVar.o(-5.0f);
                q6bVar.f(6.0f);
                q6bVar.e(-0.55f, 0.0f, -1.0f, -0.45f, -1.0f, -1.0f);
                q6bVar.m(0.45f, -1.0f, 1.0f, -1.0f);
                q6bVar.g(5.0f);
                q6bVar.n(6.0f);
                q6bVar.e(0.0f, -0.55f, 0.45f, -1.0f, 1.0f, -1.0f);
                q6bVar.m(1.0f, 0.45f, 1.0f, 1.0f);
                q6bVar.o(5.0f);
                q6bVar.g(5.0f);
                q6bVar.e(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                q6bVar.m(-0.45f, 1.0f, -1.0f, 1.0f);
                q6bVar.c();
                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                u6e.c = jw6VarB;
            }
            rs6.a(jw6VarB, null, ttf.p(pr9.q, 12.0f), cn2Var.s, uu5Var, 432, 0);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xf(et5Var, sr9Var, i2, b3);
        }
    }

    public static final void h(final wv0 wv0Var, final et5 et5Var, final long j2, final float f2, final boolean z, final sr9 sr9Var, uu5 uu5Var, final int i2) {
        uu5Var.k0(1382498960);
        int i3 = i2 | (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.f(j2) ? 256 : 128) | (uu5Var.d(f2) ? 2048 : 1024) | (uu5Var.h(z) ? 16384 : 8192) | (uu5Var.g(sr9Var) ? 131072 : 65536);
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            String strN = e77.n(wv0Var, uu5Var);
            ick.c(x13.j.a(z ? eh7.t : eh7.q), ul8.N(-1272551984, new vf(sr9Var, f2, et5Var, ((pl8) uu5Var.k(sl8.a)).a.A, j2, z, strN), uu5Var), uu5Var, 56);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(et5Var, j2, f2, z, sr9Var, i2) { // from class: wf
                public final /* synthetic */ et5 t;
                public final /* synthetic */ long u;
                public final /* synthetic */ float v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ sr9 x;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    dg.h(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void i(ag5 ag5Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        uu5Var.k0(737537177);
        int i3 = i2 | (uu5Var.g(ag5Var) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128);
        byte b2 = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            boolean z = (i3 & 112) == 32;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new qf(et5Var, b2);
                uu5Var.t0(objT);
            }
            sr9 sr9VarZ = ick.Z(sr9Var, (gt5) objT);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarZ);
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
            r9g.a(ag5Var.a, ag5Var.b, 0.0f, uu5Var, 0, 4);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(ag5Var, et5Var, sr9Var, false, i2, (byte) 1);
        }
    }

    public static final long j(float f2, long j2, long j3, long j4) {
        float f3 = 1.0f - f2;
        float f4 = f3 * f3;
        float f5 = 2.0f * f3 * f2;
        float f6 = f2 * f2;
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (j4 >> 32)) * f6) + (Float.intBitsToFloat((int) (j3 >> 32)) * f5) + (Float.intBitsToFloat((int) (j2 >> 32)) * f4);
        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (j4 & 4294967295L)) * f6) + (Float.intBitsToFloat((int) (j3 & 4294967295L)) * f5) + (Float.intBitsToFloat((int) (j2 & 4294967295L)) * f4);
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    public static final wv0 k(wv0 wv0Var, wv0 wv0Var2) {
        wv0Var.getClass();
        List list = b;
        int iIndexOf = list.indexOf(wv0Var);
        if (iIndexOf < 0) {
            iIndexOf = 0;
        }
        wv0 wv0Var3 = (wv0) list.get(((Number) ql2.K0(p(iIndexOf))).intValue());
        if (wv0Var2 != null) {
            if (wv0Var2 == wv0Var) {
                wv0Var2 = null;
            }
            if (wv0Var2 != null) {
                return wv0Var2;
            }
        }
        return wv0Var3;
    }

    public static final float l(float f2) {
        return ee6.b(0.96f, f2, 0.08f, 0.0f, 1.0f);
    }

    public static final long m(long j2, w04 w04Var) {
        float fY0 = w04Var.y0(ef4.a(j2));
        float fY1 = w04Var.y0(ef4.b(j2));
        return (((long) Float.floatToRawIntBits(fY0)) << 32) | (((long) Float.floatToRawIntBits(fY1)) & 4294967295L);
    }

    public static final float n(float f2, float f3, float f4) {
        return ee6.b(f2, f3, f4, 0.0f, 1.0f);
    }

    public static final long o(float f2) {
        float f3 = a;
        return (((long) Float.floatToRawIntBits((((f2 + 52.0f) + 0.0f) + f3) + 0.0f)) << 32) | (((long) Float.floatToRawIntBits((176.0f - f3) + 0.0f)) & 4294967295L);
    }

    public static final ArrayList p(int i2) {
        u47 u47VarE = bn1.E(b);
        ArrayList arrayList = new ArrayList();
        Iterator it = u47VarE.iterator();
        while (true) {
            t47 t47Var = (t47) it;
            if (!t47Var.u) {
                return arrayList;
            }
            Object next = t47Var.next();
            if (((Number) next).intValue() != i2) {
                arrayList.add(next);
            }
        }
    }
}
