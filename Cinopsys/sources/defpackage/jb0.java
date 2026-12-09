package defpackage;

import com.cinopsys.movieshows.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jb0 {
    public static final List a;
    public static final int b;
    public static final int c;
    public static final float d;
    public static final float e;

    static {
        List listO = bn1.O(new ta0(R.drawable.ic_launcher_classic_background, R.drawable.ic_launcher_classic_foreground, "classic"), new ta0(R.drawable.ic_launcher_premiere_background, R.drawable.ic_launcher_premiere_foreground, "premiere"), new ta0(R.drawable.ic_launcher_noir_background, R.drawable.ic_launcher_noir_foreground, "noir"), new ta0(R.drawable.ic_launcher_golden_hour_background, R.drawable.ic_launcher_golden_hour_foreground, "golden_hour"), new ta0(R.drawable.ic_launcher_afterglow_background, R.drawable.ic_launcher_afterglow_foreground, "afterglow"), new ta0(R.drawable.ic_launcher_popcorn_background, R.drawable.ic_launcher_popcorn_foreground, "popcorn"));
        a = listO;
        int size = listO.size();
        b = size;
        c = size * 1700;
        d = 0.14f / size;
        e = 3.95f / size;
    }

    public static final void a(gri griVar, boolean z, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        boolean z2 = z;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-1289700635);
        int i2 = i | (uu5Var.g(griVar) ? 4 : 2) | (uu5Var.h(z2) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            zz zzVarB = b00.b(z2 ? 1.0f : 0.0f, ayc.o0(300, 0, null, 6), "iconsStage", null, uu5Var, 3120, 20);
            String strD0 = ual.d0(R.string.whats_new_app_icons_stage_desc, uu5Var);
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
            boolean z3 = uu5Var.T;
            et5 et5Var3 = ci7.l0;
            if (z3) {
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
            sr9 sr9VarW = v76.w(dtk.g(ttf.h(ttf.f(leg.F0(pr9Var, 12.0f), 1.0f), 256.0f), hw7.a), ((pl8) uu5Var.k(sl8.a)).a.H, qt.e);
            boolean zG = uu5Var.g(strD0);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new u6(strD0, (byte) 6);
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
            ick.c(x13.j.a(eh7.q), ul8.N(-1692652511, new wa(zzVarB, (byte) 1), uu5Var), uu5Var, 56);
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
            int i3 = ((i2 >> 3) & 14) | 432;
            u6e.u(120, i3, ul8.N(-2074676259, new ab(griVar, (byte) 4), uu5Var), uu5Var, z);
            ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
            u6e.u(180, i3, ul8.N(1616729044, new ab(griVar, (byte) 5), uu5Var), uu5Var, z);
            ayc.k(uu5Var, ttf.h(pr9Var, 20.0f));
            z2 = z;
            u6e.u(240, i3, ul8.N(1694850133, new bb(griVar, et5Var2, et5Var, z, (byte) 2), uu5Var), uu5Var, z2);
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bb(griVar, z2, et5Var, et5Var2, i, (byte) 3);
        }
    }

    public static final void b(int i, uu5 uu5Var, sr9 sr9Var) {
        uu5Var.k0(-1041199363);
        int i2 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = bf3.a(e);
                uu5Var.t0(objT);
            }
            final yz yzVar = (yz) objT;
            boolean zI = uu5Var.i(yzVar);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == obj) {
                objT2 = new eb(yzVar, null, b2);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, woi.a);
            egc egcVar = sl8.a;
            final long jC = wl2.c(0.07f, ((pl8) uu5Var.k(egcVar)).a.q);
            final long j = ((pl8) uu5Var.k(egcVar)).a.a;
            qt.a(ttf.d(sr9Var, 1.0f), null, ul8.N(1953177703, new vt5() { // from class: ib0
                /* JADX WARN: Multi-variable type inference failed */
                @Override // defpackage.vt5
                public final Object g(Object obj2, Object obj3, Object obj4) {
                    final float f;
                    final float f2;
                    yz yzVar2;
                    boolean z;
                    boolean z2;
                    e00 e00Var = akd.w;
                    e00 e00Var2 = akd.z;
                    e00 e00Var3 = akd.x;
                    e00 e00Var4 = akd.y;
                    ao1 ao1Var = (ao1) obj2;
                    uu5 uu5Var2 = (uu5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    rg1 rg1Var = xe8.y;
                    ao1Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var2.g(ao1Var) ? 4 : 2;
                    }
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fC = (ao1Var.c() / 2.0f) + 0.0f;
                        float fB = (ao1Var.b() / 2.0f) + 0.0f;
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                        boolean zD = uu5Var2.d(fC) | uu5Var2.d(fB);
                        final long j2 = jC;
                        boolean zF = zD | uu5Var2.f(j2);
                        final yz yzVar3 = yzVar;
                        boolean zI2 = zF | uu5Var2.i(yzVar3);
                        final long j3 = j;
                        boolean zF2 = zI2 | uu5Var2.f(j3);
                        Object objT3 = uu5Var2.T();
                        Object obj5 = a13.a;
                        if (zF2 || objT3 == obj5) {
                            f = fB;
                            f2 = fC;
                            objT3 = new gt5() { // from class: fb0
                                @Override // defpackage.gt5
                                public final Object j(Object obj6) {
                                    char c2;
                                    long j4;
                                    int i3;
                                    int i4;
                                    float f3;
                                    ph4 ph4Var = (ph4) obj6;
                                    ph4Var.getClass();
                                    char c3 = ' ';
                                    long j5 = 4294967295L;
                                    long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(ph4Var.y0(f2))) << 32) | (((long) Float.floatToRawIntBits(ph4Var.y0(f))) & 4294967295L);
                                    float fY0 = ph4Var.y0(50.0f);
                                    float fY1 = ph4Var.y0(40.0f) * 0.7f;
                                    int i5 = -1;
                                    while (true) {
                                        float f4 = 2.0f;
                                        int i6 = 2;
                                        if (i5 >= 2) {
                                            break;
                                        }
                                        int i7 = -1;
                                        while (i7 < i6) {
                                            if (i5 == 0 && i7 == 0) {
                                                i3 = i5;
                                                i4 = i6;
                                                c2 = c3;
                                                j4 = j5;
                                                f3 = f4;
                                            } else {
                                                long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits((ph4Var.y0(96.0f) * i7) + Float.intBitsToFloat((int) (jFloatToRawIntBits >> c3)))) << c3) | (((long) Float.floatToRawIntBits((ph4Var.y0(82.0f) * i5) + Float.intBitsToFloat((int) (jFloatToRawIntBits & j5)))) & j5);
                                                int i8 = (int) (jFloatToRawIntBits2 >> c3);
                                                float f5 = fY0 / f4;
                                                int i9 = (int) (jFloatToRawIntBits2 & j5);
                                                long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i8) - f5)) << c3) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i9) - f5)) & j5);
                                                long jFloatToRawIntBits4 = (((long) Float.floatToRawIntBits(fY0)) << c3) | (((long) Float.floatToRawIntBits(fY0)) & j5);
                                                float fY2 = ph4Var.y0(13.0f);
                                                c2 = c3;
                                                j4 = j5;
                                                long jFloatToRawIntBits5 = (((long) Float.floatToRawIntBits(fY2)) << c2) | (((long) Float.floatToRawIntBits(fY2)) & j4);
                                                int i10 = i5;
                                                long j6 = j2;
                                                i3 = i10;
                                                i4 = 2;
                                                f3 = 2.0f;
                                                ph4.H(ph4Var, j6, jFloatToRawIntBits3, jFloatToRawIntBits4, jFloatToRawIntBits5, null, 0.0f, 240);
                                                long jFloatToRawIntBits6 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i8) - (fY1 / 2.0f))) << c2) | (((long) Float.floatToRawIntBits(ph4Var.y0(6.0f) + Float.intBitsToFloat(i9) + f5)) & j4);
                                                long jFloatToRawIntBits7 = (((long) Float.floatToRawIntBits(fY1)) << c2) | (((long) Float.floatToRawIntBits(ph4Var.y0(7.0f))) & j4);
                                                float fY3 = ph4Var.y0(7.0f) / 2.0f;
                                                ph4.H(ph4Var, j6, jFloatToRawIntBits6, jFloatToRawIntBits7, (((long) Float.floatToRawIntBits(fY3)) << c2) | (((long) Float.floatToRawIntBits(fY3)) & j4), null, 0.0f, 240);
                                            }
                                            i7++;
                                            i5 = i3;
                                            f4 = f3;
                                            i6 = i4;
                                            c3 = c2;
                                            j5 = j4;
                                        }
                                        i5++;
                                    }
                                    char c4 = c3;
                                    long j7 = j5;
                                    float fD = jb0.d(jb0.c(((Number) yzVar3.d()).floatValue()), 0.0f, 0.4f);
                                    if (0.001f <= fD && fD <= 0.999f) {
                                        float fB2 = nl4.d.b(fD) * ph4Var.y0(16.0f);
                                        float fY4 = (fB2 * 2.0f) + ph4Var.y0(72.0f);
                                        long jC2 = wl2.c((1.0f - fD) * 0.4f, j3);
                                        float f6 = fY4 / 2.0f;
                                        long jFloatToRawIntBits8 = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits >> c4)) - f6)) << c4) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (jFloatToRawIntBits & j7)) - f6)) & j7);
                                        long jFloatToRawIntBits9 = (((long) Float.floatToRawIntBits(fY4)) << c4) | (((long) Float.floatToRawIntBits(fY4)) & j7);
                                        float fY5 = ph4Var.y0(17.0f) + fB2;
                                        ph4.H(ph4Var, jC2, jFloatToRawIntBits8, jFloatToRawIntBits9, (((long) Float.floatToRawIntBits(fY5)) << c4) | (((long) Float.floatToRawIntBits(fY5)) & j7), new gdg(ph4Var.y0(2.0f), 0.0f, 0, 0, null, 30), 0.0f, 224);
                                    }
                                    return woi.a;
                                }
                            };
                            yzVar2 = yzVar3;
                            uu5Var2.t0(objT3);
                        } else {
                            f = fB;
                            f2 = fC;
                            yzVar2 = yzVar3;
                        }
                        bn1.a(sr9VarD, (gt5) objT3, uu5Var2, 6);
                        float f3 = (f2 - 36.0f) + 0.0f;
                        float f4 = (f - 36.0f) + 0.0f;
                        sr9 sr9VarP = ttf.p(tl8.F(pr9Var, f3, f4), 72.0f);
                        boolean zI3 = uu5Var2.i(yzVar2);
                        Object objT4 = uu5Var2.T();
                        if (zI3 || objT4 == obj5) {
                            z = false;
                            objT4 = new gb0(yzVar2, 0 == true ? 1 : 0);
                            uu5Var2.t0(objT4);
                        } else {
                            z = false;
                        }
                        sr9 sr9VarH = b3.h(17.0f, 17.0f, 17.0f, 17.0f, ick.Z(sr9VarP, (gt5) objT4));
                        wa9 wa9VarC = tn1.c(rg1Var, z);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH);
                        u03.d.getClass();
                        uu5Var2.m0();
                        boolean z3 = uu5Var2.T;
                        et5 et5Var = ci7.l0;
                        if (z3) {
                            uu5Var2.l(et5Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var4, uu5Var2, wa9VarC);
                        tl8.P(e00Var3, uu5Var2, scbVarM);
                        tb2.x(iHashCode, uu5Var2, e00Var2, uu5Var2);
                        tl8.P(e00Var, uu5Var2, sr9VarF0);
                        uu5Var2.i0(575935442);
                        int i3 = 0;
                        for (Object obj6 : jb0.a) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            ta0 ta0Var = (ta0) obj6;
                            sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
                            boolean zI4 = uu5Var2.i(yzVar2) | uu5Var2.e(i3);
                            Object objT5 = uu5Var2.T();
                            if (zI4 || objT5 == obj5) {
                                z2 = false;
                                objT5 = new hb0(yzVar2, i3, 0 == true ? 1 : 0);
                                uu5Var2.t0(objT5);
                            } else {
                                z2 = false;
                            }
                            sr9 sr9VarZ = ick.Z(sr9VarD2, (gt5) objT5);
                            wa9 wa9VarC2 = tn1.c(rg1Var, z2);
                            float f5 = f3;
                            rg1 rg1Var2 = rg1Var;
                            int iHashCode2 = Long.hashCode(uu5Var2.U);
                            scb scbVarM2 = uu5Var2.m();
                            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarZ);
                            u03.d.getClass();
                            uu5Var2.m0();
                            if (uu5Var2.T) {
                                uu5Var2.l(et5Var);
                            } else {
                                uu5Var2.w0();
                            }
                            tl8.P(e00Var4, uu5Var2, wa9VarC2);
                            tl8.P(e00Var3, uu5Var2, scbVarM2);
                            tb2.x(iHashCode2, uu5Var2, e00Var2, uu5Var2);
                            tl8.P(e00Var, uu5Var2, sr9VarF1);
                            pr9 pr9Var2 = pr9Var;
                            dq4.d(ck7.O(ta0Var.b, 0, uu5Var2), null, ttf.l(pr9Var2, 108.0f), null, null, 0.0f, null, uu5Var2, 440, 120);
                            dq4.d(ck7.O(ta0Var.c, 0, uu5Var2), null, ttf.l(pr9Var2, 108.0f), null, null, 0.0f, null, uu5Var2, 440, 120);
                            uu5Var2.r(true);
                            pr9Var = pr9Var2;
                            et5Var = et5Var;
                            obj5 = obj5;
                            i3 = i4;
                            f4 = f4;
                            rg1Var = rg1Var2;
                            e00Var = e00Var;
                            e00Var2 = e00Var2;
                            e00Var3 = e00Var3;
                            f3 = f5;
                            e00Var4 = e00Var4;
                        }
                        float f6 = f4;
                        e00 e00Var5 = e00Var;
                        e00 e00Var6 = e00Var2;
                        e00 e00Var7 = e00Var3;
                        e00 e00Var8 = e00Var4;
                        pr9 pr9Var3 = pr9Var;
                        Object obj7 = obj5;
                        et5 et5Var2 = et5Var;
                        uu5Var2.r(false);
                        uu5Var2.r(true);
                        tn1.a(0, uu5Var2, v76.w(ttf.q(tl8.F(pr9Var3, (f2 - 20.0f) + 0.0f, f6 + 72.0f + 0.0f + 8.0f + 0.0f), 40.0f, 7.0f), wl2.c(0.14f, ((pl8) uu5Var2.k(sl8.a)).a.q), khd.b(3.5f)));
                        sr9 sr9VarF = tl8.F(pr9Var3, (((((f3 + 72.0f) + 0.0f) - 10.0f) + 0.0f) - 2.0f) + 0.0f, (f6 - 10.0f) + 0.0f + 2.0f + 0.0f);
                        boolean zI5 = uu5Var2.i(yzVar2);
                        Object objT6 = uu5Var2.T();
                        if (zI5 || objT6 == obj7) {
                            objT6 = new gb0(yzVar2, (byte) 1);
                            uu5Var2.t0(objT6);
                        }
                        sr9 sr9VarZ2 = ick.Z(sr9VarF, (gt5) objT6);
                        wa9 wa9VarC3 = tn1.c(xe8.u, false);
                        int iHashCode3 = Long.hashCode(uu5Var2.U);
                        scb scbVarM3 = uu5Var2.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarZ2);
                        u03.d.getClass();
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(et5Var2);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var8, uu5Var2, wa9VarC3);
                        tl8.P(e00Var7, uu5Var2, scbVarM3);
                        tb2.x(iHashCode3, uu5Var2, e00Var6, uu5Var2);
                        tl8.P(e00Var5, uu5Var2, sr9VarF2);
                        float f7 = r9g.a;
                        r9g.a(-93458488360960L, uh7.Q(), 0.0f, uu5Var2, 384, 0);
                        uu5Var2.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 3072, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new db(sr9Var, i, (byte) 1);
        }
    }

    public static final float c(float f) {
        int i = b;
        float f2 = i * f;
        int i2 = (int) (f * i);
        int i3 = i - 1;
        if (i2 > i3) {
            i2 = i3;
        }
        return f2 - i2;
    }

    public static final float d(float f, float f2, float f3) {
        return ee6.b(f, f2, f3, 0.0f, 1.0f);
    }
}
