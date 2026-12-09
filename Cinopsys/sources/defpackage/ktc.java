package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class ktc {
    public static final zk4 a = new zk4(new wg((byte) 22), (byte) 1);
    public static final float b = 52.0f;
    public static final float c = 28.0f;

    public static final void a(double d, gt5 gt5Var, long j, long j2, boolean z, uu5 uu5Var, int i) {
        gt5 gt5Var2;
        yz yzVar;
        yz yzVar2;
        gt5 gt5Var3;
        int i2;
        int i3;
        e00 e00Var = akd.w;
        e00 e00Var2 = akd.z;
        e00 e00Var3 = akd.x;
        e00 e00Var4 = akd.y;
        uu5Var.k0(1368171598);
        int i4 = i | (uu5Var.c(d) ? 4 : 2) | (uu5Var.f(j) ? 256 : 128) | (uu5Var.f(j2) ? 2048 : 1024) | (uu5Var.h(z) ? 16384 : 8192);
        if (uu5Var.Y(i4 & 1, (i4 & 9363) != 9362)) {
            l76 l76Var = (l76) uu5Var.k(x13.h);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = jn4.B(uu5Var);
                uu5Var.t0(objT);
            }
            hc3 hc3Var = (hc3) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = tb2.g(uu5Var);
            }
            ea6 ea6Var = (ea6) objT2;
            Object objT3 = uu5Var.T();
            if (objT3 == obj) {
                objT3 = bf3.a(0.0f);
                uu5Var.t0(objT3);
            }
            yz yzVar3 = (yz) objT3;
            Object objT4 = uu5Var.T();
            if (objT4 == obj) {
                objT4 = bf3.a(0.0f);
                uu5Var.t0(objT4);
            }
            yz yzVar4 = (yz) objT4;
            e4a e4aVarN = tl8.N(Double.valueOf(d), uu5Var);
            w16 w16Var = (w16) uu5Var.k(x16.a);
            Object objT5 = uu5Var.T();
            if (objT5 == obj) {
                objT5 = gzf.a(new r9(yzVar4, (byte) 9));
                uu5Var.t0(objT5);
            }
            d5g d5gVar = (d5g) objT5;
            boolean z2 = uu5Var.k(x13.j) == eh7.t;
            boolean zG = uu5Var.g(e4aVarN) | uu5Var.i(l76Var);
            Object objT6 = uu5Var.T();
            if (zG || objT6 == obj) {
                objT6 = new qxb(l76Var, gt5Var, e4aVarN);
                uu5Var.t0(objT6);
            }
            gt5 gt5Var4 = (gt5) objT6;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = ttf.h(ttf.f(pr9Var, 1.0f), b);
            Boolean boolValueOf = Boolean.valueOf(z2);
            Boolean boolValueOf2 = Boolean.valueOf(z);
            boolean zH = uu5Var.h(z2);
            boolean z3 = z2;
            int i5 = i4 & 57344;
            boolean zI = zH | (i5 == 16384) | uu5Var.i(hc3Var) | uu5Var.i(yzVar3) | uu5Var.i(yzVar4) | uu5Var.g(gt5Var4);
            Object objT7 = uu5Var.T();
            if (zI || objT7 == obj) {
                objT7 = new itc(z3, z, hc3Var, gt5Var4, yzVar3, yzVar4);
                gt5Var2 = gt5Var4;
                yzVar = yzVar3;
                yzVar2 = yzVar4;
                uu5Var.t0(objT7);
            } else {
                gt5Var2 = gt5Var4;
                yzVar2 = yzVar4;
                yzVar = yzVar3;
            }
            sr9 sr9VarC = rjg.c(sr9VarH, boolValueOf, boolValueOf2, (PointerInputEventHandler) objT7);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarC);
            u03.d.getClass();
            uu5Var.m0();
            boolean z4 = uu5Var.T;
            et5 et5Var = ci7.l0;
            if (z4) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, wa9VarC);
            tl8.P(e00Var3, uu5Var, scbVarM);
            tb2.x(iHashCode, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF0);
            sr9 sr9VarB = d26.B(yn1.a.b(pr9Var), ea6Var, 1.0f, 4);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarB);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var4, uu5Var, xhdVarA);
            tl8.P(e00Var3, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var2, uu5Var);
            tl8.P(e00Var, uu5Var, sr9VarF1);
            uu5Var.i0(-1272948795);
            int i6 = 1;
            while (i6 < 11) {
                String strE0 = ual.e0(R.string.rate_rating, new Object[]{Integer.valueOf(i6)}, uu5Var);
                double d2 = i6;
                double d3 = d2 - 0.5d;
                Object objE0 = ual.e0(R.string.rate_rating_exact, new Object[]{d3 % 1.0d == 0.0d ? String.valueOf((int) d3) : String.valueOf(d3)}, uu5Var);
                e00 e00Var5 = e00Var;
                xj7 xj7Var = new xj7(1.0f, true);
                boolean zG2 = uu5Var.g(strE0) | uu5Var.g(gt5Var2) | uu5Var.e(i6) | (i5 == 16384) | uu5Var.g(objE0);
                Object objT8 = uu5Var.T();
                if (zG2 || objT8 == obj) {
                    int i7 = i6;
                    gt5Var3 = gt5Var2;
                    objT8 = new kb6(strE0, z, i7, objE0, gt5Var3, (byte) 1);
                    i2 = i7;
                    uu5Var.t0(objT8);
                } else {
                    i2 = i6;
                    gt5Var3 = gt5Var2;
                }
                sr9 sr9VarB2 = a8e.b(xj7Var, true, (gt5) objT8);
                boolean zI2 = uu5Var.i(yzVar) | uu5Var.e(i2) | uu5Var.i(yzVar2);
                Object objT9 = uu5Var.T();
                if (zI2 || objT9 == obj) {
                    objT9 = new i32((Object) yzVar, i2, (Object) yzVar2, (byte) 4);
                    uu5Var.t0(objT9);
                }
                sr9 sr9VarZ = ick.Z(sr9VarB2, (gt5) objT9);
                wa9 wa9VarC2 = tn1.c(xe8.y, false);
                int i8 = i5;
                int iHashCode3 = Long.hashCode(uu5Var.U);
                scb scbVarM3 = uu5Var.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarZ);
                u03.d.getClass();
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(et5Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var4, uu5Var, wa9VarC2);
                tl8.P(e00Var3, uu5Var, scbVarM3);
                tb2.x(iHashCode3, uu5Var, e00Var2, uu5Var);
                tl8.P(e00Var5, uu5Var, sr9VarF2);
                if (d >= d2) {
                    i3 = 2;
                } else {
                    i3 = d >= d3 ? 1 : 0;
                }
                e00 e00Var6 = e00Var4;
                int i9 = i2;
                e(i9, i3, j, j2, null, c, uu5Var, (i4 & 896) | 196608 | (i4 & 7168), 16);
                uu5Var.r(true);
                yzVar2 = yzVar2;
                i6 = i9 + 1;
                obj = obj;
                e00Var4 = e00Var6;
                e00Var2 = e00Var2;
                i5 = i8;
                et5Var = et5Var;
                e00Var3 = e00Var3;
                gt5Var2 = gt5Var3;
                e00Var = e00Var5;
            }
            yz yzVar5 = yzVar2;
            Object obj2 = obj;
            uu5Var.r(false);
            uu5Var.r(true);
            sr9 sr9VarJ = qt.J(pr9Var, new z16(yzVar5, yzVar, (byte) 1));
            boolean zI3 = uu5Var.i(yzVar5);
            Object objT10 = uu5Var.T();
            if (zI3 || objT10 == obj2) {
                objT10 = new gb0(yzVar5, (byte) 14);
                uu5Var.t0(objT10);
            }
            tn1.a(0, uu5Var, bv3.B(dtk.g(ick.Z(sr9VarJ, (gt5) objT10), khd.a), new j96(ea6Var, null, 6), ((Boolean) d5gVar.getValue()).booleanValue() ? w16Var.f : w16Var.g));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new btc(d, gt5Var, j, j2, z, i, (byte) 1);
        }
    }

    public static final void b(final double d, final Double d2, final long j, final long j2, final gt5 gt5Var, final et5 et5Var, uu5 uu5Var, final int i) {
        uu5 uu5Var2;
        uu5Var.k0(923145863);
        int i2 = i | (uu5Var.c(d) ? 4 : 2) | (uu5Var.g(d2) ? 32 : 16) | (uu5Var.f(j) ? 256 : 128) | (uu5Var.f(j2) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.i(et5Var) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            boolean z = ((57344 & i2) == 16384) | ((i2 & 14) == 4);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new et5() { // from class: ctc
                    @Override // defpackage.et5
                    public final Object b() {
                        gt5Var.j(Double.valueOf(d));
                        return woi.a;
                    }
                };
                uu5Var.t0(objT);
            }
            et5 et5VarZ = qgl.Z(16, (et5) objT, uu5Var, 0);
            pr9 pr9Var = pr9.q;
            rpe.j(et5VarZ, ttf.j(ttf.f(pr9Var, 1.0f), 48.0f, 0.0f, 2), d > 0.0d, new z3g(24.0f, 24.0f, 24.0f, 24.0f), qr1.b(j, j2, 0L, 0L, uu5Var, 12), null, null, null, null, ul8.N(495874199, new dv4(d2, (byte) 1), uu5Var), uu5Var, 805306368, 480);
            uu5Var2 = uu5Var;
            if (d2 == null || et5Var == null) {
                uu5Var2.i0(764162427);
                uu5Var2.r(false);
            } else {
                bvc.p(12.0f, 763770339, uu5Var2, uu5Var2, pr9Var);
                rpe.y(et5Var, null, false, null, null, null, lyb.B, uu5Var, ((i2 >> 15) & 14) | 805306368, 510);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(d, d2, j, j2, gt5Var, et5Var, i) { // from class: etc
                public final /* synthetic */ double q;
                public final /* synthetic */ Double t;
                public final /* synthetic */ long u;
                public final /* synthetic */ long v;
                public final /* synthetic */ gt5 w;
                public final /* synthetic */ et5 x;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    ktc.b(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    /* JADX WARN: Code duplicated, block: B:26:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0058  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:55:0x0096  */
    /* JADX WARN: Code duplicated, block: B:58:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:79:0x0110 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0112  */
    /* JADX WARN: Code duplicated, block: B:81:0x0117  */
    /* JADX WARN: Code duplicated, block: B:84:0x0158  */
    /* JADX WARN: Code duplicated, block: B:87:0x0165  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    public static final void c(final String str, String str2, final Double d, final et5 et5Var, final gt5 gt5Var, et5 et5Var2, long j, long j2, uu5 uu5Var, final int i, final int i2) {
        int i3;
        final String str3;
        int i4;
        final et5 et5Var3;
        int i5;
        boolean z;
        final long j3;
        final long j4;
        f0d f0dVarW;
        int i6;
        final long j5;
        final String str4;
        final long j6;
        Object objT;
        double dDoubleValue;
        int i7;
        int i8;
        int i9;
        str.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(1923901217);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                str3 = str2;
                i3 |= uu5Var.g(str3) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                if (uu5Var.g(d)) {
                    i9 = 256;
                } else {
                    i9 = 128;
                }
                i3 |= i9;
            }
            if ((i & 3072) == 0) {
                if (uu5Var.i(et5Var)) {
                    i8 = 2048;
                } else {
                    i8 = 1024;
                }
                i3 |= i8;
            }
            if ((i & 24576) == 0) {
                if (uu5Var.i(gt5Var)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    et5Var3 = et5Var2;
                    if (uu5Var.i(et5Var3)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                if ((1572864 & i) == 0) {
                    i3 |= 524288;
                }
                if ((i & 12582912) == 0) {
                    i3 |= 4194304;
                }
                if ((4793491 & i3) != 4793490) {
                    z = true;
                } else {
                    z = false;
                }
                if (uu5Var.Y(i3 & 1, z)) {
                    uu5Var.d0();
                    if ((i & 1) != 0 || uu5Var.D()) {
                        if (i10 != 0) {
                            str3 = null;
                        }
                        if (i4 != 0) {
                            et5Var3 = null;
                        }
                        zk4 zk4Var = sl8.a;
                        long j7 = ((pl8) uu5Var.k(zk4Var)).a.a;
                        i6 = i3 & (-33030145);
                        j5 = ((pl8) uu5Var.k(zk4Var)).a.b;
                        str4 = str3;
                        j6 = j7;
                    } else {
                        uu5Var.b0();
                        i6 = i3 & (-33030145);
                        j5 = j2;
                        str4 = str3;
                        j6 = j;
                    }
                    int i11 = i6;
                    final et5 et5Var4 = et5Var3;
                    uu5Var.s();
                    final boolean zBooleanValue = ((Boolean) uu5Var.k(a)).booleanValue();
                    objT = uu5Var.T();
                    if (objT == a13.a) {
                        if (d != null) {
                            dDoubleValue = d.doubleValue();
                        } else {
                            dDoubleValue = 0.0d;
                        }
                        objT = c6e.p0(dDoubleValue);
                        uu5Var.t0(objT);
                    }
                    final a4b a4bVar = (a4b) objT;
                    long j8 = j6;
                    qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1856101254, new vt5() { // from class: xsc
                        @Override // defpackage.vt5
                        public final Object g(Object obj, Object obj2, Object obj3) {
                            uu5 uu5Var2 = (uu5) obj2;
                            int iIntValue = ((Integer) obj3).intValue();
                            ((do2) obj).getClass();
                            final byte b2 = 1;
                            final byte b3 = 0;
                            if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                                pr9 pr9Var = pr9.q;
                                sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                                pg1 pg1Var = xe8.H;
                                be0 be0Var = jn4.c;
                                bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 48);
                                int iHashCode = Long.hashCode(uu5Var2.U);
                                scb scbVarM = uu5Var2.m();
                                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
                                u03.d.getClass();
                                uu5Var2.m0();
                                boolean z2 = uu5Var2.T;
                                za7 za7Var = ci7.l0;
                                if (z2) {
                                    uu5Var2.l(za7Var);
                                } else {
                                    uu5Var2.w0();
                                }
                                e00 e00Var = akd.y;
                                tl8.P(e00Var, uu5Var2, bo2VarA);
                                e00 e00Var2 = akd.x;
                                tl8.P(e00Var2, uu5Var2, scbVarM);
                                Integer numValueOf = Integer.valueOf(iHashCode);
                                e00 e00Var3 = akd.z;
                                tl8.P(e00Var3, uu5Var2, numValueOf);
                                tl8.K(uu5Var2);
                                e00 e00Var4 = akd.w;
                                tl8.P(e00Var4, uu5Var2, sr9VarF0);
                                sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var2), true);
                                bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 48);
                                int iHashCode2 = Long.hashCode(uu5Var2.U);
                                scb scbVarM2 = uu5Var2.m();
                                sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarC0);
                                uu5Var2.m0();
                                if (uu5Var2.T) {
                                    uu5Var2.l(za7Var);
                                } else {
                                    uu5Var2.w0();
                                }
                                tl8.P(e00Var, uu5Var2, bo2VarA2);
                                tl8.P(e00Var2, uu5Var2, scbVarM2);
                                tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                                tl8.P(e00Var4, uu5Var2, sr9VarF1);
                                ktc.f(str, str4, uu5Var2, 0);
                                ayc.k(uu5Var2, ttf.h(pr9Var, 32.0f));
                                final a4b a4bVar2 = a4bVar;
                                double dH = a4bVar2.h();
                                long j9 = j6;
                                ktc.d(dH, j9, uu5Var2, 0);
                                ayc.k(uu5Var2, ttf.h(pr9Var, 32.0f));
                                long jC = wl2.c(0.4f, ((pl8) uu5Var2.k(sl8.a)).a.q);
                                boolean zBooleanValue2 = ((Boolean) uu5Var2.k(n86.a)).booleanValue();
                                boolean z3 = zBooleanValue;
                                jy1 jy1Var = a13.a;
                                if (zBooleanValue2) {
                                    uu5Var2.i0(-933317392);
                                    double dH2 = a4bVar2.h();
                                    Object objT2 = uu5Var2.T();
                                    if (objT2 == jy1Var) {
                                        objT2 = new gt5() { // from class: gtc
                                            @Override // defpackage.gt5
                                            public final Object j(Object obj4) {
                                                byte b4 = b3;
                                                woi woiVar = woi.a;
                                                a4b a4bVar3 = a4bVar2;
                                                double dDoubleValue2 = ((Double) obj4).doubleValue();
                                                switch (b4) {
                                                    case 0:
                                                        a4bVar3.i(dDoubleValue2);
                                                        break;
                                                    default:
                                                        a4bVar3.i(dDoubleValue2);
                                                        break;
                                                }
                                                return woiVar;
                                            }
                                        };
                                        uu5Var2.t0(objT2);
                                    }
                                    ktc.a(dH2, (gt5) objT2, j9, jC, z3, uu5Var2, 48);
                                    uu5Var2.r(false);
                                } else {
                                    uu5Var2.i0(-933180651);
                                    double dH3 = a4bVar2.h();
                                    Object objT3 = uu5Var2.T();
                                    if (objT3 == jy1Var) {
                                        objT3 = new gt5() { // from class: gtc
                                            @Override // defpackage.gt5
                                            public final Object j(Object obj4) {
                                                byte b4 = b2;
                                                woi woiVar = woi.a;
                                                a4b a4bVar3 = a4bVar2;
                                                double dDoubleValue2 = ((Double) obj4).doubleValue();
                                                switch (b4) {
                                                    case 0:
                                                        a4bVar3.i(dDoubleValue2);
                                                        break;
                                                    default:
                                                        a4bVar3.i(dDoubleValue2);
                                                        break;
                                                }
                                                return woiVar;
                                            }
                                        };
                                        uu5Var2.t0(objT3);
                                    }
                                    ktc.g(dH3, (gt5) objT3, j9, jC, z3, uu5Var2, 48);
                                    uu5Var2.r(false);
                                }
                                b3.t(uu5Var2, true, pr9Var, 32.0f, uu5Var2);
                                ktc.b(a4bVar2.h(), d, j9, j5, gt5Var, et5Var4, uu5Var2, 0);
                                uu5Var2.r(true);
                            } else {
                                uu5Var2.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var), uu5Var, ((i11 >> 9) & 14) | 12582912, 126);
                    str3 = str4;
                    et5Var3 = et5Var4;
                    j3 = j8;
                    j4 = j5;
                } else {
                    uu5Var.b0();
                    j3 = j;
                    j4 = j2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: dtc
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            ktc.c(str, str3, d, et5Var, gt5Var, et5Var3, j3, j4, (uu5) obj, nal.K(i | 1), i2);
                            return woi.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            et5Var3 = et5Var2;
            if ((1572864 & i) == 0) {
                i3 |= 524288;
            }
            if ((i & 12582912) == 0) {
                i3 |= 4194304;
            }
            if ((4793491 & i3) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i3 & 1, z)) {
                uu5Var.d0();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        str3 = null;
                    }
                    if (i4 != 0) {
                        et5Var3 = null;
                    }
                    zk4 zk4Var2 = sl8.a;
                    long j9 = ((pl8) uu5Var.k(zk4Var2)).a.a;
                    i6 = i3 & (-33030145);
                    j5 = ((pl8) uu5Var.k(zk4Var2)).a.b;
                    str4 = str3;
                    j6 = j9;
                } else {
                    if (i10 != 0) {
                        str3 = null;
                    }
                    if (i4 != 0) {
                        et5Var3 = null;
                    }
                    zk4 zk4Var3 = sl8.a;
                    long j10 = ((pl8) uu5Var.k(zk4Var3)).a.a;
                    i6 = i3 & (-33030145);
                    j5 = ((pl8) uu5Var.k(zk4Var3)).a.b;
                    str4 = str3;
                    j6 = j10;
                }
                int i12 = i6;
                final et5 et5Var5 = et5Var3;
                uu5Var.s();
                final boolean zBooleanValue2 = ((Boolean) uu5Var.k(a)).booleanValue();
                objT = uu5Var.T();
                if (objT == a13.a) {
                    if (d != null) {
                        dDoubleValue = d.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    objT = c6e.p0(dDoubleValue);
                    uu5Var.t0(objT);
                }
                final a4b a4bVar2 = (a4b) objT;
                long j11 = j6;
                qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1856101254, new vt5() { // from class: xsc
                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        uu5 uu5Var2 = (uu5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((do2) obj).getClass();
                        final byte b2 = 1;
                        final byte b3 = 0;
                        if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                            pr9 pr9Var = pr9.q;
                            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                            pg1 pg1Var = xe8.H;
                            be0 be0Var = jn4.c;
                            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 48);
                            int iHashCode = Long.hashCode(uu5Var2.U);
                            scb scbVarM = uu5Var2.m();
                            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
                            u03.d.getClass();
                            uu5Var2.m0();
                            boolean z2 = uu5Var2.T;
                            za7 za7Var = ci7.l0;
                            if (z2) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            e00 e00Var = akd.y;
                            tl8.P(e00Var, uu5Var2, bo2VarA);
                            e00 e00Var2 = akd.x;
                            tl8.P(e00Var2, uu5Var2, scbVarM);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            e00 e00Var3 = akd.z;
                            tl8.P(e00Var3, uu5Var2, numValueOf);
                            tl8.K(uu5Var2);
                            e00 e00Var4 = akd.w;
                            tl8.P(e00Var4, uu5Var2, sr9VarF0);
                            sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var2), true);
                            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 48);
                            int iHashCode2 = Long.hashCode(uu5Var2.U);
                            scb scbVarM2 = uu5Var2.m();
                            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarC0);
                            uu5Var2.m0();
                            if (uu5Var2.T) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            tl8.P(e00Var, uu5Var2, bo2VarA2);
                            tl8.P(e00Var2, uu5Var2, scbVarM2);
                            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                            tl8.P(e00Var4, uu5Var2, sr9VarF1);
                            ktc.f(str, str4, uu5Var2, 0);
                            ayc.k(uu5Var2, ttf.h(pr9Var, 32.0f));
                            final a4b a4bVar3 = a4bVar2;
                            double dH = a4bVar3.h();
                            long j12 = j6;
                            ktc.d(dH, j12, uu5Var2, 0);
                            ayc.k(uu5Var2, ttf.h(pr9Var, 32.0f));
                            long jC = wl2.c(0.4f, ((pl8) uu5Var2.k(sl8.a)).a.q);
                            boolean zBooleanValue3 = ((Boolean) uu5Var2.k(n86.a)).booleanValue();
                            boolean z3 = zBooleanValue2;
                            jy1 jy1Var = a13.a;
                            if (zBooleanValue3) {
                                uu5Var2.i0(-933317392);
                                double dH2 = a4bVar3.h();
                                Object objT2 = uu5Var2.T();
                                if (objT2 == jy1Var) {
                                    objT2 = new gt5() { // from class: gtc
                                        @Override // defpackage.gt5
                                        public final Object j(Object obj4) {
                                            byte b4 = b3;
                                            woi woiVar = woi.a;
                                            a4b a4bVar4 = a4bVar3;
                                            double dDoubleValue2 = ((Double) obj4).doubleValue();
                                            switch (b4) {
                                                case 0:
                                                    a4bVar4.i(dDoubleValue2);
                                                    break;
                                                default:
                                                    a4bVar4.i(dDoubleValue2);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    };
                                    uu5Var2.t0(objT2);
                                }
                                ktc.a(dH2, (gt5) objT2, j12, jC, z3, uu5Var2, 48);
                                uu5Var2.r(false);
                            } else {
                                uu5Var2.i0(-933180651);
                                double dH3 = a4bVar3.h();
                                Object objT3 = uu5Var2.T();
                                if (objT3 == jy1Var) {
                                    objT3 = new gt5() { // from class: gtc
                                        @Override // defpackage.gt5
                                        public final Object j(Object obj4) {
                                            byte b4 = b2;
                                            woi woiVar = woi.a;
                                            a4b a4bVar4 = a4bVar3;
                                            double dDoubleValue2 = ((Double) obj4).doubleValue();
                                            switch (b4) {
                                                case 0:
                                                    a4bVar4.i(dDoubleValue2);
                                                    break;
                                                default:
                                                    a4bVar4.i(dDoubleValue2);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    };
                                    uu5Var2.t0(objT3);
                                }
                                ktc.g(dH3, (gt5) objT3, j12, jC, z3, uu5Var2, 48);
                                uu5Var2.r(false);
                            }
                            b3.t(uu5Var2, true, pr9Var, 32.0f, uu5Var2);
                            ktc.b(a4bVar3.h(), d, j12, j5, gt5Var, et5Var5, uu5Var2, 0);
                            uu5Var2.r(true);
                        } else {
                            uu5Var2.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, ((i12 >> 9) & 14) | 12582912, 126);
                str3 = str4;
                et5Var3 = et5Var5;
                j3 = j11;
                j4 = j5;
            } else {
                uu5Var.b0();
                j3 = j;
                j4 = j2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: dtc
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ktc.c(str, str3, d, et5Var, gt5Var, et5Var3, j3, j4, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 48;
        str3 = str2;
        if ((i & 384) == 0) {
            if (uu5Var.g(d)) {
                i9 = 256;
            } else {
                i9 = 128;
            }
            i3 |= i9;
        }
        if ((i & 3072) == 0) {
            if (uu5Var.i(et5Var)) {
                i8 = 2048;
            } else {
                i8 = 1024;
            }
            i3 |= i8;
        }
        if ((i & 24576) == 0) {
            if (uu5Var.i(gt5Var)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i3 |= i7;
        }
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                et5Var3 = et5Var2;
                if (uu5Var.i(et5Var3)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            if ((1572864 & i) == 0) {
                i3 |= 524288;
            }
            if ((i & 12582912) == 0) {
                i3 |= 4194304;
            }
            if ((4793491 & i3) != 4793490) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i3 & 1, z)) {
                uu5Var.d0();
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        str3 = null;
                    }
                    if (i4 != 0) {
                        et5Var3 = null;
                    }
                    zk4 zk4Var4 = sl8.a;
                    long j12 = ((pl8) uu5Var.k(zk4Var4)).a.a;
                    i6 = i3 & (-33030145);
                    j5 = ((pl8) uu5Var.k(zk4Var4)).a.b;
                    str4 = str3;
                    j6 = j12;
                } else {
                    if (i10 != 0) {
                        str3 = null;
                    }
                    if (i4 != 0) {
                        et5Var3 = null;
                    }
                    zk4 zk4Var5 = sl8.a;
                    long j13 = ((pl8) uu5Var.k(zk4Var5)).a.a;
                    i6 = i3 & (-33030145);
                    j5 = ((pl8) uu5Var.k(zk4Var5)).a.b;
                    str4 = str3;
                    j6 = j13;
                }
                int i13 = i6;
                final et5 et5Var6 = et5Var3;
                uu5Var.s();
                final boolean zBooleanValue3 = ((Boolean) uu5Var.k(a)).booleanValue();
                objT = uu5Var.T();
                if (objT == a13.a) {
                    if (d != null) {
                        dDoubleValue = d.doubleValue();
                    } else {
                        dDoubleValue = 0.0d;
                    }
                    objT = c6e.p0(dDoubleValue);
                    uu5Var.t0(objT);
                }
                final a4b a4bVar3 = (a4b) objT;
                long j14 = j6;
                qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1856101254, new vt5() { // from class: xsc
                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        uu5 uu5Var2 = (uu5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        ((do2) obj).getClass();
                        final byte b2 = 1;
                        final byte b3 = 0;
                        if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                            pr9 pr9Var = pr9.q;
                            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                            pg1 pg1Var = xe8.H;
                            be0 be0Var = jn4.c;
                            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 48);
                            int iHashCode = Long.hashCode(uu5Var2.U);
                            scb scbVarM = uu5Var2.m();
                            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
                            u03.d.getClass();
                            uu5Var2.m0();
                            boolean z2 = uu5Var2.T;
                            za7 za7Var = ci7.l0;
                            if (z2) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            e00 e00Var = akd.y;
                            tl8.P(e00Var, uu5Var2, bo2VarA);
                            e00 e00Var2 = akd.x;
                            tl8.P(e00Var2, uu5Var2, scbVarM);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            e00 e00Var3 = akd.z;
                            tl8.P(e00Var3, uu5Var2, numValueOf);
                            tl8.K(uu5Var2);
                            e00 e00Var4 = akd.w;
                            tl8.P(e00Var4, uu5Var2, sr9VarF0);
                            sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var2), true);
                            bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 48);
                            int iHashCode2 = Long.hashCode(uu5Var2.U);
                            scb scbVarM2 = uu5Var2.m();
                            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarC0);
                            uu5Var2.m0();
                            if (uu5Var2.T) {
                                uu5Var2.l(za7Var);
                            } else {
                                uu5Var2.w0();
                            }
                            tl8.P(e00Var, uu5Var2, bo2VarA2);
                            tl8.P(e00Var2, uu5Var2, scbVarM2);
                            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                            tl8.P(e00Var4, uu5Var2, sr9VarF1);
                            ktc.f(str, str4, uu5Var2, 0);
                            ayc.k(uu5Var2, ttf.h(pr9Var, 32.0f));
                            final a4b a4bVar4 = a4bVar3;
                            double dH = a4bVar4.h();
                            long j15 = j6;
                            ktc.d(dH, j15, uu5Var2, 0);
                            ayc.k(uu5Var2, ttf.h(pr9Var, 32.0f));
                            long jC = wl2.c(0.4f, ((pl8) uu5Var2.k(sl8.a)).a.q);
                            boolean zBooleanValue4 = ((Boolean) uu5Var2.k(n86.a)).booleanValue();
                            boolean z3 = zBooleanValue3;
                            jy1 jy1Var = a13.a;
                            if (zBooleanValue4) {
                                uu5Var2.i0(-933317392);
                                double dH2 = a4bVar4.h();
                                Object objT2 = uu5Var2.T();
                                if (objT2 == jy1Var) {
                                    objT2 = new gt5() { // from class: gtc
                                        @Override // defpackage.gt5
                                        public final Object j(Object obj4) {
                                            byte b4 = b3;
                                            woi woiVar = woi.a;
                                            a4b a4bVar5 = a4bVar4;
                                            double dDoubleValue2 = ((Double) obj4).doubleValue();
                                            switch (b4) {
                                                case 0:
                                                    a4bVar5.i(dDoubleValue2);
                                                    break;
                                                default:
                                                    a4bVar5.i(dDoubleValue2);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    };
                                    uu5Var2.t0(objT2);
                                }
                                ktc.a(dH2, (gt5) objT2, j15, jC, z3, uu5Var2, 48);
                                uu5Var2.r(false);
                            } else {
                                uu5Var2.i0(-933180651);
                                double dH3 = a4bVar4.h();
                                Object objT3 = uu5Var2.T();
                                if (objT3 == jy1Var) {
                                    objT3 = new gt5() { // from class: gtc
                                        @Override // defpackage.gt5
                                        public final Object j(Object obj4) {
                                            byte b4 = b2;
                                            woi woiVar = woi.a;
                                            a4b a4bVar5 = a4bVar4;
                                            double dDoubleValue2 = ((Double) obj4).doubleValue();
                                            switch (b4) {
                                                case 0:
                                                    a4bVar5.i(dDoubleValue2);
                                                    break;
                                                default:
                                                    a4bVar5.i(dDoubleValue2);
                                                    break;
                                            }
                                            return woiVar;
                                        }
                                    };
                                    uu5Var2.t0(objT3);
                                }
                                ktc.g(dH3, (gt5) objT3, j15, jC, z3, uu5Var2, 48);
                                uu5Var2.r(false);
                            }
                            b3.t(uu5Var2, true, pr9Var, 32.0f, uu5Var2);
                            ktc.b(a4bVar4.h(), d, j15, j5, gt5Var, et5Var6, uu5Var2, 0);
                            uu5Var2.r(true);
                        } else {
                            uu5Var2.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, ((i13 >> 9) & 14) | 12582912, 126);
                str3 = str4;
                et5Var3 = et5Var6;
                j3 = j14;
                j4 = j5;
            } else {
                uu5Var.b0();
                j3 = j;
                j4 = j2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: dtc
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ktc.c(str, str3, d, et5Var, gt5Var, et5Var3, j3, j4, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 196608;
        et5Var3 = et5Var2;
        if ((1572864 & i) == 0) {
            i3 |= 524288;
        }
        if ((i & 12582912) == 0) {
            i3 |= 4194304;
        }
        if ((4793491 & i3) != 4793490) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i3 & 1, z)) {
            uu5Var.d0();
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    str3 = null;
                }
                if (i4 != 0) {
                    et5Var3 = null;
                }
                zk4 zk4Var6 = sl8.a;
                long j15 = ((pl8) uu5Var.k(zk4Var6)).a.a;
                i6 = i3 & (-33030145);
                j5 = ((pl8) uu5Var.k(zk4Var6)).a.b;
                str4 = str3;
                j6 = j15;
            } else {
                if (i10 != 0) {
                    str3 = null;
                }
                if (i4 != 0) {
                    et5Var3 = null;
                }
                zk4 zk4Var7 = sl8.a;
                long j16 = ((pl8) uu5Var.k(zk4Var7)).a.a;
                i6 = i3 & (-33030145);
                j5 = ((pl8) uu5Var.k(zk4Var7)).a.b;
                str4 = str3;
                j6 = j16;
            }
            int i14 = i6;
            final et5 et5Var7 = et5Var3;
            uu5Var.s();
            final boolean zBooleanValue4 = ((Boolean) uu5Var.k(a)).booleanValue();
            objT = uu5Var.T();
            if (objT == a13.a) {
                if (d != null) {
                    dDoubleValue = d.doubleValue();
                } else {
                    dDoubleValue = 0.0d;
                }
                objT = c6e.p0(dDoubleValue);
                uu5Var.t0(objT);
            }
            final a4b a4bVar4 = (a4b) objT;
            long j17 = j6;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1856101254, new vt5() { // from class: xsc
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((do2) obj).getClass();
                    final byte b2 = 1;
                    final byte b3 = 0;
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.x(ttf.f(pr9Var, 1.0f), 3), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 32.0f, 7);
                        pg1 pg1Var = xe8.H;
                        be0 be0Var = jn4.c;
                        bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 48);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
                        u03.d.getClass();
                        uu5Var2.m0();
                        boolean z2 = uu5Var2.T;
                        za7 za7Var = ci7.l0;
                        if (z2) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        e00 e00Var = akd.y;
                        tl8.P(e00Var, uu5Var2, bo2VarA);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var2, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var2, numValueOf);
                        tl8.K(uu5Var2);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var2, sr9VarF0);
                        sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var, 1.0f), false), bf3.a0(uu5Var2), true);
                        bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 48);
                        int iHashCode2 = Long.hashCode(uu5Var2.U);
                        scb scbVarM2 = uu5Var2.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarC0);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, bo2VarA2);
                        tl8.P(e00Var2, uu5Var2, scbVarM2);
                        tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF1);
                        ktc.f(str, str4, uu5Var2, 0);
                        ayc.k(uu5Var2, ttf.h(pr9Var, 32.0f));
                        final a4b a4bVar5 = a4bVar4;
                        double dH = a4bVar5.h();
                        long j18 = j6;
                        ktc.d(dH, j18, uu5Var2, 0);
                        ayc.k(uu5Var2, ttf.h(pr9Var, 32.0f));
                        long jC = wl2.c(0.4f, ((pl8) uu5Var2.k(sl8.a)).a.q);
                        boolean zBooleanValue5 = ((Boolean) uu5Var2.k(n86.a)).booleanValue();
                        boolean z3 = zBooleanValue4;
                        jy1 jy1Var = a13.a;
                        if (zBooleanValue5) {
                            uu5Var2.i0(-933317392);
                            double dH2 = a4bVar5.h();
                            Object objT2 = uu5Var2.T();
                            if (objT2 == jy1Var) {
                                objT2 = new gt5() { // from class: gtc
                                    @Override // defpackage.gt5
                                    public final Object j(Object obj4) {
                                        byte b4 = b3;
                                        woi woiVar = woi.a;
                                        a4b a4bVar6 = a4bVar5;
                                        double dDoubleValue2 = ((Double) obj4).doubleValue();
                                        switch (b4) {
                                            case 0:
                                                a4bVar6.i(dDoubleValue2);
                                                break;
                                            default:
                                                a4bVar6.i(dDoubleValue2);
                                                break;
                                        }
                                        return woiVar;
                                    }
                                };
                                uu5Var2.t0(objT2);
                            }
                            ktc.a(dH2, (gt5) objT2, j18, jC, z3, uu5Var2, 48);
                            uu5Var2.r(false);
                        } else {
                            uu5Var2.i0(-933180651);
                            double dH3 = a4bVar5.h();
                            Object objT3 = uu5Var2.T();
                            if (objT3 == jy1Var) {
                                objT3 = new gt5() { // from class: gtc
                                    @Override // defpackage.gt5
                                    public final Object j(Object obj4) {
                                        byte b4 = b2;
                                        woi woiVar = woi.a;
                                        a4b a4bVar6 = a4bVar5;
                                        double dDoubleValue2 = ((Double) obj4).doubleValue();
                                        switch (b4) {
                                            case 0:
                                                a4bVar6.i(dDoubleValue2);
                                                break;
                                            default:
                                                a4bVar6.i(dDoubleValue2);
                                                break;
                                        }
                                        return woiVar;
                                    }
                                };
                                uu5Var2.t0(objT3);
                            }
                            ktc.g(dH3, (gt5) objT3, j18, jC, z3, uu5Var2, 48);
                            uu5Var2.r(false);
                        }
                        b3.t(uu5Var2, true, pr9Var, 32.0f, uu5Var2);
                        ktc.b(a4bVar5.h(), d, j18, j5, gt5Var, et5Var7, uu5Var2, 0);
                        uu5Var2.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, ((i14 >> 9) & 14) | 12582912, 126);
            str3 = str4;
            et5Var3 = et5Var7;
            j3 = j17;
            j4 = j5;
        } else {
            uu5Var.b0();
            j3 = j;
            j4 = j2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: dtc
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ktc.c(str, str3, d, et5Var, gt5Var, et5Var3, j3, j4, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void d(final double d, final long j, uu5 uu5Var, final int i) {
        long jC;
        uu5Var.k0(1126552008);
        int i2 = i | (uu5Var.c(d) ? 4 : 2) | (uu5Var.f(j) ? 32 : 16);
        byte b2 = 1;
        byte b3 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            if (d > 0.0d) {
                uu5Var.i0(236619863);
                uu5Var.r(false);
                jC = j;
            } else {
                uu5Var.i0(236661868);
                jC = wl2.c(0.3f, ((pl8) uu5Var.k(sl8.a)).a.q);
                uu5Var.r(false);
            }
            zz zzVarA = lsf.a(jC, ayc.o0(200, 0, null, 6), "ratingNumberColor", uu5Var, 384, 8);
            Double dValueOf = Double.valueOf(d);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new ysc(b3);
                uu5Var.t0(objT);
            }
            rn3.b(dValueOf, null, (gt5) objT, null, "ratingNumber", null, ul8.N(-1369135842, new jz7(zzVarA, b2), uu5Var), uu5Var, (i2 & 14) | 1597824, 42);
            String strD0 = ual.d0(R.string.out_of_10, uu5Var);
            zk4 zk4Var = sl8.a;
            r4h.b(strD0, null, wl2.c(0.6f, ((pl8) uu5Var.k(zk4Var)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(d, j, i) { // from class: zsc
                public final /* synthetic */ double q;
                public final /* synthetic */ long t;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    ktc.d(this.q, this.t, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x007e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x008c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:50:0x009a  */
    /* JADX WARN: Code duplicated, block: B:52:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:64:0x0127  */
    /* JADX WARN: Code duplicated, block: B:67:0x0131  */
    /* JADX WARN: Code duplicated, block: B:69:? A[RETURN, SYNTHETIC] */
    public static final void e(final int i, final int i2, final long j, final long j2, sr9 sr9Var, float f, uu5 uu5Var, final int i3, final int i4) {
        sr9 sr9Var2;
        int i5;
        final float f2;
        boolean z;
        final sr9 sr9Var3;
        f0d f0dVarW;
        sr9 sr9Var4;
        boolean z2;
        long j3;
        jw6 jw6VarF;
        uu5Var.k0(530225210);
        int i6 = i3 | (uu5Var.e(i) ? 4 : 2) | (uu5Var.e(i2) ? 32 : 16) | (uu5Var.f(j) ? 256 : 128) | (uu5Var.f(j2) ? 2048 : 1024);
        int i7 = i4 & 16;
        if (i7 != 0) {
            i5 = i6 | 24576;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i5 = i6 | (uu5Var.g(sr9Var2) ? 16384 : 8192);
        }
        int i8 = i4 & 32;
        if (i8 == 0) {
            if ((i3 & 196608) == 0) {
                f2 = f;
                i5 |= uu5Var.d(f2) ? 131072 : 65536;
            }
            if ((74899 & i5) != 74898) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var.Y(i5 & 1, z)) {
                if (i7 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i8 != 0) {
                    f2 = 32.0f;
                }
                if (i2 > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    j3 = j;
                } else {
                    j3 = j2;
                }
                float f3 = f2;
                zz zzVarA = lsf.a(j3, ayc.o0(120, z2 ? (i - 1) * 15 : 0, null, 4), "starColor", uu5Var, 384, 8);
                zz zzVarY = qgl.Y(Integer.valueOf(i2), new tm1(14, 1.25f), uu5Var, (i5 >> 3) & 14);
                if (i2 != 1) {
                    jw6VarF = q6e.F();
                } else if (i2 != 2) {
                    jw6VarF = h6e.j0();
                } else {
                    jw6VarF = a7e.T0();
                }
                rs6.a(jw6VarF, ual.e0(R.string.rate_rating, new Object[]{Integer.valueOf(i)}, uu5Var), q7b.h0(ttf.p(sr9Var4, f3), ((Number) zzVarY.getValue()).floatValue()), ((wl2) zzVarA.getValue()).a, uu5Var, 0, 0);
                f2 = f3;
                sr9Var3 = sr9Var4;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: ftc
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        ktc.e(i, i2, j, j2, sr9Var3, f2, (uu5) obj, nal.K(i3 | 1), i4);
                        return woi.a;
                    }
                };
            }
        }
        i5 |= 196608;
        f2 = f;
        if ((74899 & i5) != 74898) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var.Y(i5 & 1, z)) {
            if (i7 != 0) {
                sr9Var4 = pr9.q;
            } else {
                sr9Var4 = sr9Var2;
            }
            if (i8 != 0) {
                f2 = 32.0f;
            }
            if (i2 > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                j3 = j;
            } else {
                j3 = j2;
            }
            float f4 = f2;
            zz zzVarA2 = lsf.a(j3, ayc.o0(120, z2 ? (i - 1) * 15 : 0, null, 4), "starColor", uu5Var, 384, 8);
            zz zzVarY2 = qgl.Y(Integer.valueOf(i2), new tm1(14, 1.25f), uu5Var, (i5 >> 3) & 14);
            if (i2 != 1) {
                jw6VarF = q6e.F();
            } else if (i2 != 2) {
                jw6VarF = h6e.j0();
            } else {
                jw6VarF = a7e.T0();
            }
            rs6.a(jw6VarF, ual.e0(R.string.rate_rating, new Object[]{Integer.valueOf(i)}, uu5Var), q7b.h0(ttf.p(sr9Var4, f4), ((Number) zzVarY2.getValue()).floatValue()), ((wl2) zzVarA2.getValue()).a, uu5Var, 0, 0);
            f2 = f4;
            sr9Var3 = sr9Var4;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ftc
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    ktc.e(i, i2, j, j2, sr9Var3, f2, (uu5) obj, nal.K(i3 | 1), i4);
                    return woi.a;
                }
            };
        }
    }

    public static final void f(String str, String str2, uu5 uu5Var, int i) {
        String str3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-128262285);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, 0L, null, 0L, null, po5.A, 0L, null, new xyg(3), 0L, 2, false, 2, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.h, uu5Var, (i2 & 14) | 1572864, 24960, 109502);
            uu5Var2 = uu5Var;
            if (str2 == null) {
                uu5Var2.i0(1459467813);
                uu5Var2.r(false);
                str3 = str2;
            } else {
                uu5Var2.i0(1459467814);
                ayc.k(uu5Var2, ttf.h(pr9.q, 4.0f));
                str3 = str2;
                r4h.b(str3, null, wl2.c(0.7f, ((pl8) uu5Var2.k(zk4Var)).a.q), null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 2, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, 0, 24960, 109562);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
        } else {
            str3 = str2;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hz0(str, str3, i, (byte) 5);
        }
    }

    public static final void g(final double d, final gt5 gt5Var, long j, long j2, boolean z, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        gt5 gt5Var2;
        int i2;
        double d2;
        pr9 pr9Var;
        sr9 sr9VarQ;
        int i3;
        boolean z2;
        int i4;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(970325838);
        long j3 = j;
        int i5 = i | (uu5Var3.c(d) ? 4 : 2) | (uu5Var3.f(j3) ? 256 : 128) | (uu5Var3.f(j2) ? 2048 : 1024) | (uu5Var3.h(z) ? 16384 : 8192);
        if (uu5Var3.Y(i5 & 1, (i5 & 9363) != 9362)) {
            final l76 l76Var = (l76) uu5Var3.k(x13.h);
            boolean z3 = uu5Var3.k(x13.j) == eh7.t;
            boolean zI = ((i5 & 14) == 4) | uu5Var3.i(l76Var);
            Object objT = uu5Var3.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new gt5() { // from class: atc
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        Double d3 = (Double) obj;
                        if (d != d3.doubleValue()) {
                            l76Var.a(26);
                            gt5Var.j(d3);
                        }
                        return woi.a;
                    }
                };
                uu5Var3.t0(objT);
            }
            gt5 gt5Var3 = (gt5) objT;
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
            xhd xhdVarA = uhd.a(jn4.f, xe8.D, uu5Var3, 6);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarF);
            u03.d.getClass();
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(ci7.l0);
            } else {
                uu5Var3.w0();
            }
            tl8.P(akd.y, uu5Var3, xhdVarA);
            tl8.P(akd.x, uu5Var3, scbVarM);
            tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
            tl8.K(uu5Var3);
            tl8.P(akd.w, uu5Var3, sr9VarF0);
            uu5Var3.i0(936794972);
            int i6 = 1;
            while (i6 < 11) {
                if (z) {
                    uu5Var3.i0(-1024078888);
                    String strE0 = ual.e0(R.string.rate_rating, new Object[]{Integer.valueOf(i6)}, uu5Var3);
                    d2 = 0.5d;
                    double d3 = ((double) i6) - 0.5d;
                    String strE1 = ual.e0(R.string.rate_rating_exact, new Object[]{d3 % 1.0d == 0.0d ? String.valueOf((int) d3) : String.valueOf(d3)}, uu5Var3);
                    Object[] objArr = {Integer.valueOf(i6), Boolean.valueOf(z3), Double.valueOf(d)};
                    boolean zH = uu5Var3.h(z3) | uu5Var3.g(gt5Var3) | uu5Var3.e(i6);
                    Object objT2 = uu5Var3.T();
                    if (zH || objT2 == jy1Var) {
                        objT2 = new jtc(z3, gt5Var3, i6);
                        uu5Var3.t0(objT2);
                    }
                    sr9 sr9VarD = rjg.d(pr9Var2, objArr, (PointerInputEventHandler) objT2);
                    boolean zG = uu5Var3.g(strE0) | uu5Var3.g(gt5Var3) | uu5Var3.e(i6) | uu5Var3.g(strE1);
                    Object objT3 = uu5Var3.T();
                    if (zG || objT3 == jy1Var) {
                        gt5 gt5Var4 = gt5Var3;
                        objT3 = new w6((Object) strE0, i6, (Object) strE1, (Object) gt5Var4, (byte) 4);
                        gt5Var2 = gt5Var4;
                        uu5Var3.t0(objT3);
                    } else {
                        gt5Var2 = gt5Var3;
                    }
                    i2 = 1;
                    sr9VarQ = a8e.b(sr9VarD, true, (gt5) objT3);
                    i3 = 0;
                    uu5Var3.r(false);
                    pr9Var = pr9Var2;
                } else {
                    gt5Var2 = gt5Var3;
                    i2 = 1;
                    d2 = 0.5d;
                    uu5Var3.i0(-1022755808);
                    boolean zG2 = uu5Var3.g(gt5Var2) | uu5Var3.e(i6);
                    Object objT4 = uu5Var3.T();
                    if (zG2 || objT4 == jy1Var) {
                        objT4 = new pf(gt5Var2, i6, (byte) 11);
                        uu5Var3.t0(objT4);
                    }
                    pr9Var = pr9Var2;
                    sr9VarQ = ayc.q(pr9Var, false, null, null, (et5) objT4, 15);
                    i3 = 0;
                    uu5Var3.r(false);
                }
                sr9 sr9Var = sr9VarQ;
                double d4 = i6;
                if (d >= d4) {
                    z2 = z3;
                    i4 = 2;
                } else {
                    double d5 = d4 - d2;
                    z2 = z3;
                    i4 = d >= d5 ? i2 : i3;
                }
                uu5 uu5Var4 = uu5Var3;
                e(i6, i4, j3, j2, sr9Var, 0.0f, uu5Var4, i5 & 8064, 32);
                i6++;
                j3 = j;
                z3 = z2;
                uu5Var3 = uu5Var4;
                gt5Var3 = gt5Var2;
                pr9Var2 = pr9Var;
            }
            uu5Var2 = uu5Var3;
            uu5Var2.r(false);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var3;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new btc(d, gt5Var, j, j2, z, i, (byte) 0);
        }
    }
}
