package defpackage;

import android.graphics.Bitmap;
import android.graphics.ColorMatrixColorFilter;
import com.cinopsys.movieshows.R;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fke {
    public static final Set a = ze0.f1(new tub[]{tub.y, tub.u, tub.x});
    public static final List b;

    static {
        Float fValueOf = Float.valueOf(12.0f);
        k3b k3bVar = new k3b(fValueOf, Float.valueOf(2.6f));
        Float fValueOf2 = Float.valueOf(14.9f);
        Float fValueOf3 = Float.valueOf(8.7f);
        k3b k3bVar2 = new k3b(fValueOf2, fValueOf3);
        Float fValueOf4 = Float.valueOf(21.5f);
        Float fValueOf5 = Float.valueOf(9.5f);
        k3b k3bVar3 = new k3b(fValueOf4, fValueOf5);
        Float fValueOf6 = Float.valueOf(16.6f);
        Float fValueOf7 = Float.valueOf(14.1f);
        k3b k3bVar4 = new k3b(fValueOf6, fValueOf7);
        Float fValueOf8 = Float.valueOf(17.9f);
        Float fValueOf9 = Float.valueOf(20.7f);
        b = bn1.O(k3bVar, k3bVar2, k3bVar3, k3bVar4, new k3b(fValueOf8, fValueOf9), new k3b(fValueOf, Float.valueOf(17.4f)), new k3b(Float.valueOf(6.1f), fValueOf9), new k3b(Float.valueOf(7.4f), fValueOf7), new k3b(Float.valueOf(2.5f), fValueOf5), new k3b(Float.valueOf(9.1f), fValueOf3));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:56:0x00cd  */
    public static final void a(vke vkeVar, float f, uu5 uu5Var, int i) {
        int i2;
        int i3;
        uu5Var.k0(1920884906);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(vkeVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.d(f) ? 32 : 16;
        }
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            ma3 ma3Var = new ma3((0.225f * f) + 0.0f);
            nz1 nz1VarF = vkeVar.f();
            nz1 nz1Var = nz1.q;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarD = nz1VarF == nz1Var ? ual.d(pr9Var, 1.5f, 2594073385365405696L, ma3Var) : pr9Var;
            switch (vkeVar.d()) {
                case "late_show":
                    i3 = R.drawable.share_card_appicon_late_show;
                    break;
                case "golden_hour":
                    i3 = R.drawable.share_card_appicon_golden_hour;
                    break;
                case "premiere":
                    i3 = R.drawable.share_card_appicon_premiere;
                    break;
                case "straw_hat":
                    i3 = R.drawable.share_card_appicon_straw_hat;
                    break;
                case "popcorn":
                    i3 = R.drawable.share_card_appicon_popcorn;
                    break;
                case "green_room":
                    i3 = R.drawable.share_card_appicon_green_room;
                    break;
                case "noir":
                    i3 = R.drawable.share_card_appicon_noir;
                    break;
                case "afterglow":
                    i3 = R.drawable.share_card_appicon_afterglow;
                    break;
                case "film_element":
                    i3 = R.drawable.share_card_appicon_film_element;
                    break;
                default:
                    i3 = R.drawable.share_card_appicon_classic;
                    break;
            }
            dq4.d(ck7.O(i3, 0, uu5Var), null, dtk.g(ttf.p(pr9Var, f), ma3Var).K(sr9VarD), null, null, 0.0f, null, uu5Var, 56, 120);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new r34(vkeVar, f, i, b2);
        }
    }

    public static final void b(final long j, final float f, final float f2, uu5 uu5Var, final int i) {
        long j2;
        int i2;
        uu5Var.k0(98232150);
        if ((i & 6) == 0) {
            j2 = j;
            i2 = (uu5Var.f(j2) ? 4 : 2) | i;
        } else {
            j2 = j;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.d(f) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.d(f2) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            leg.I("cinopsysapp.com", null, o(new t5h(j2, 0L, null, null, cki.a, 0L, 0L, 0, 1, 0L, null, null, 0, 16711646), f, f2, po5.y), null, 0, false, 0, 0, null, uu5Var, 6, 1018);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: zje
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    fke.b(j, f, f2, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void c(final long j, uu5 uu5Var, final int i) {
        int i2;
        uu5Var.k0(109131565);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var.f(j) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            leg.I("Cinopsys", null, o(new t5h(j, 0L, null, null, cki.a, qt.z(0.01d), 0L, 0, 0, 0L, null, null, 0, 16777054), 36.0f, 48.0f, po5.z), null, 0, false, 0, 0, null, uu5Var, 6, 1018);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ake
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i | 1);
                    fke.c(j, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void d(final vke vkeVar, final int i, final long j, fz1 fz1Var, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        final fz1 fz1Var2;
        fz1 fz1Var3;
        vkeVar.getClass();
        uu5Var.k0(-1741314181);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(vkeVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.f(j) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= uu5Var.g(fz1Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 1171) != 1170)) {
            fz1 fz1Var4 = i5 != 0 ? null : fz1Var;
            if (vkeVar instanceof rke) {
                uu5Var.i0(1634322209);
                fz1 fz1Var5 = fz1Var4;
                n((rke) vkeVar, i, j, fz1Var5, uu5Var, i4 & 8190);
                fz1Var3 = fz1Var5;
                uu5Var.r(false);
            } else {
                fz1Var3 = fz1Var4;
                if (!(vkeVar instanceof lke)) {
                    throw q8k.g(1634320735, uu5Var, false);
                }
                uu5Var.i0(1634324635);
                h((lke) vkeVar, i, j, uu5Var, i4 & 1022);
                uu5Var.r(false);
            }
            fz1Var2 = fz1Var3;
        } else {
            uu5Var.b0();
            fz1Var2 = fz1Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: eke
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    fke.d(vkeVar, i, j, fz1Var2, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final void e(final int i, final int i2, final cz2 cz2Var, uu5 uu5Var, final boolean z) {
        uu5Var.k0(-523802501);
        int i3 = (uu5Var.e(i) ? 4 : 2) | i2 | (uu5Var.h(z) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            ick.d(new ggc[]{x13.e.a(new z04(1.0f, 1.0f)), x13.j.a(z ? eh7.t : eh7.q)}, ul8.N(1773472699, new u77(i, cz2Var), uu5Var), uu5Var, 48);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(i, i2, cz2Var, z) { // from class: dke
                public final /* synthetic */ short q;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ cz2 u;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.t = z;
                    this.u = cz2Var;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(385);
                    fke.e(this.q, iK, this.u, (uu5) obj, this.t);
                    return woi.a;
                }
            };
        }
    }

    public static final void f(final lke lkeVar, final fz1 fz1Var, final vub vubVar, long j, uu5 uu5Var, final int i, final int i2) {
        int i3;
        long jN;
        lke lkeVar2;
        vub vubVar2;
        f0d f0dVarW;
        ut5 ut5Var;
        float f;
        lkeVar.getClass();
        nz1 nz1Var = lkeVar.b;
        fz1Var.getClass();
        int i4 = vubVar.d;
        uu5Var.k0(192863879);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(lkeVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.g(fz1Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= (i & 512) == 0 ? uu5Var.g(vubVar) : uu5Var.i(vubVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            jN = j;
            i3 |= ((i2 & 8) == 0 && uu5Var.f(jN)) ? 2048 : 1024;
        } else {
            jN = j;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                if ((i2 & 8) != 0) {
                    jN = g9h.n(nz1Var);
                    i3 &= -7169;
                }
                f0dVarW.d = ut5Var;
            }
            uu5Var.b0();
            if ((i2 & 8) != 0) {
                i3 &= -7169;
            }
            uu5Var.s();
            int i5 = i3;
            rt6 rt6Var = fz1Var.e;
            if (rt6Var == null) {
                uu5Var.i0(-1058203742);
                i(lkeVar, fz1Var, uu5Var, i5 & 126);
                uu5Var.r(false);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 1;
                final long j2 = jN;
                ut5Var = new ut5() { // from class: vje
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        int i6 = i;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(i6 | 1);
                                fke.f(lkeVar, fz1Var, vubVar, j2, (uu5) obj, iK, i2);
                                break;
                            case 1:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(i6 | 1);
                                fke.f(lkeVar, fz1Var, vubVar, j2, (uu5) obj, iK2, i2);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK3 = nal.K(i6 | 1);
                                fke.f(lkeVar, fz1Var, vubVar, j2, (uu5) obj, iK3, i2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                uu5Var.i0(-1058148965);
                uu5Var.r(false);
                pr9 pr9Var = pr9.q;
                sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                float[] fArr = {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f};
                fArr[0] = 1.0f;
                fArr[1] = 0.0f;
                fArr[2] = 0.0f;
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = 0.0f;
                fArr[6] = 1.0f;
                fArr[7] = 0.0f;
                fArr[8] = 0.0f;
                fArr[9] = 0.0f;
                fArr[10] = 0.0f;
                fArr[11] = 0.0f;
                fArr[12] = 1.0f;
                fArr[13] = 0.0f;
                fArr[14] = 0.0f;
                fArr[15] = 0.0f;
                fArr[16] = 0.0f;
                fArr[17] = 0.0f;
                fArr[18] = 1.0f;
                fArr[19] = 0.0f;
                fArr[0] = 1.0393499f;
                fArr[1] = -0.035749964f;
                fArr[2] = -0.0035999964f;
                fArr[5] = -0.010649989f;
                fArr[6] = 1.01425f;
                fArr[7] = -0.0035999964f;
                fArr[10] = -0.010649989f;
                fArr[11] = -0.035749964f;
                fArr[12] = 1.0464f;
                vm2 vm2Var = new vm2(new ColorMatrixColorFilter(fArr));
                vm2Var.b = fArr;
                jy1 jy1Var = s73.a;
                dq4.e(rt6Var, sr9VarD, null, jy1Var, vm2Var, uu5Var, 25008, 168);
                long j3 = -72057594037927936L;
                final long j4 = jN;
                tn1.a(6, uu5Var, v76.v(ttf.d(pr9Var, 1.0f), pp6.B(new k3b[]{new k3b(Float.valueOf(0.0f), new wl2(wl2.c(0.25f, -72057594037927936L))), new k3b(Float.valueOf(0.4f), new wl2(wl2.c(0.05f, -72057594037927936L))), new k3b(Float.valueOf(1.0f), new wl2(wl2.c(0.35f, -72057594037927936L)))}), null, 6));
                if (i4 < 0) {
                    f0dVarW = uu5Var.w();
                    if (f0dVarW == null) {
                        return;
                    }
                    final byte b3 = 2;
                    ut5Var = new ut5() { // from class: vje
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b4 = b3;
                            woi woiVar = woi.a;
                            int i6 = i;
                            switch (b4) {
                                case 0:
                                    ((Integer) obj2).getClass();
                                    int iK = nal.K(i6 | 1);
                                    fke.f(lkeVar, fz1Var, vubVar, j4, (uu5) obj, iK, i2);
                                    break;
                                case 1:
                                    ((Integer) obj2).getClass();
                                    int iK2 = nal.K(i6 | 1);
                                    fke.f(lkeVar, fz1Var, vubVar, j4, (uu5) obj, iK2, i2);
                                    break;
                                default:
                                    ((Integer) obj2).getClass();
                                    int iK3 = nal.K(i6 | 1);
                                    fke.f(lkeVar, fz1Var, vubVar, j4, (uu5) obj, iK3, i2);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                } else {
                    lkeVar2 = lkeVar;
                    vubVar2 = vubVar;
                    jN = j4;
                    ma3 ma3Var = new ma3(40.0f);
                    if (nz1Var == nz1.q) {
                        f = 0.1f;
                    } else {
                        j3 = -4294967296L;
                        f = 0.18f;
                    }
                    long jC = wl2.c(f, j3);
                    boolean zG = uu5Var.g(rt6Var);
                    Object objT = uu5Var.T();
                    if (zG || objT == a13.a) {
                        Bitmap bitmapB = p37.b(rt6Var);
                        if (bitmapB.getConfig() == Bitmap.Config.HARDWARE) {
                            bitmapB = bitmapB.copy(Bitmap.Config.ARGB_8888, false);
                        }
                        int width = bitmapB.getWidth();
                        int height = bitmapB.getHeight();
                        while (width > 12 && height > 12) {
                            width = Math.max(1, width / 2);
                            height = Math.max(1, height / 2);
                            bitmapB = Bitmap.createScaledBitmap(bitmapB, width, height, true);
                        }
                        bitmapB.getClass();
                        objT = new hv(bitmapB);
                        uu5Var.t0(objT);
                    }
                    rt6 rt6Var2 = (rt6) objT;
                    float f2 = i4;
                    sr9 sr9VarD2 = ual.d(dtk.g(ttf.q(tl8.F(pr9Var, 24.0f, f2), 1032.0f, vubVar2.e - i4), ma3Var), 1.0f, jC, ma3Var);
                    rg1 rg1Var = xe8.u;
                    wa9 wa9VarC = tn1.c(rg1Var, false);
                    int iHashCode = Long.hashCode(uu5Var.U);
                    scb scbVarM = uu5Var.m();
                    sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarD2);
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
                    dq4.e(rt6Var2, tl8.F(ttf.q(ttf.y(pr9Var, rg1Var, true), 1080.0f, lkeVar2.a.q), -24.0f, (-f2) + 0.0f), null, jy1Var, null, uu5Var, 24624, 104);
                    tn1.a(0, uu5Var, v76.w(ttf.d(pr9Var, 1.0f), wl2.c(0.88f, jN), qt.e));
                    uu5Var.r(true);
                }
            }
            f0dVarW.d = ut5Var;
        }
        lkeVar2 = lkeVar;
        vubVar2 = vubVar;
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b4 = 0;
            final lke lkeVar3 = lkeVar2;
            final long j5 = jN;
            final vub vubVar3 = vubVar2;
            ut5Var = new ut5() { // from class: vje
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b5 = b4;
                    woi woiVar = woi.a;
                    int i6 = i;
                    switch (b5) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(i6 | 1);
                            fke.f(lkeVar3, fz1Var, vubVar3, j5, (uu5) obj, iK, i2);
                            break;
                        case 1:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(i6 | 1);
                            fke.f(lkeVar3, fz1Var, vubVar3, j5, (uu5) obj, iK2, i2);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK3 = nal.K(i6 | 1);
                            fke.f(lkeVar3, fz1Var, vubVar3, j5, (uu5) obj, iK3, i2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void g(lke lkeVar, fz1 fz1Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1782806140);
        byte b2 = 2;
        int i2 = (uu5Var.g(lkeVar) ? 4 : 2) | i | (uu5Var.g(fz1Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            hke hkeVar = lkeVar.v;
            ike ikeVar = lkeVar.w;
            tke tkeVar = lkeVar.y;
            jke jkeVar = lkeVar.B;
            tub tubVar = lkeVar.f;
            if (tubVar == tub.t && lkeVar.m != null) {
                uu5Var.i0(415259399);
                k2g.j(lkeVar, fz1Var, uu5Var, i2 & 126);
                uu5Var.r(false);
            } else if (tubVar == tub.u && hkeVar != null) {
                uu5Var.i0(415262897);
                bgk.b(lkeVar, fz1Var, hkeVar, uu5Var, i2 & 126);
                uu5Var.r(false);
            } else if (tubVar == tub.w && ikeVar != null) {
                uu5Var.i0(415266476);
                lt4.p(lkeVar, fz1Var, ikeVar, uu5Var, i2 & 126);
                uu5Var.r(false);
            } else if (tubVar == tub.x) {
                uu5Var.i0(415269349);
                dbb.j(lkeVar, fz1Var, uu5Var, i2 & 126);
                uu5Var.r(false);
            } else if (tubVar == tub.y && tkeVar != null) {
                uu5Var.i0(415272424);
                c2i.j(lkeVar, fz1Var, tkeVar, uu5Var, i2 & 126);
                uu5Var.r(false);
            } else if (tubVar != tub.v || jkeVar == null) {
                uu5Var.i0(415277411);
                g9h.i(lkeVar, fz1Var, uu5Var, i2 & 126);
                uu5Var.r(false);
            } else {
                uu5Var.i0(415275658);
                xg7.u(lkeVar, fz1Var, jkeVar, uu5Var, i2 & 126);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new tg1(lkeVar, fz1Var, i, b2);
        }
    }

    public static final void h(final lke lkeVar, final int i, final long j, uu5 uu5Var, final int i2) {
        int i3;
        uu5Var.k0(-310308229);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(lkeVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.f(j) ? 256 : 128;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            sr9 sr9VarH = ttf.h(ttf.f(leg.H0(tl8.G(pr9.q, 0.0f, i, 1), 72.0f, 0.0f, 2), 1.0f), 48.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH);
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
            a(lkeVar, 44.0f, uu5Var, (i3 & 14) | 48);
            int i4 = (i3 >> 6) & 14;
            c(j, uu5Var, i4);
            if (((k0) lkeVar.s).isEmpty()) {
                uu5Var.i0(777101966);
                ayc.k(uu5Var, new xj7(1.0f, true));
                b(j, 32.0f, 40.0f, uu5Var, i4 | 432);
                uu5Var.r(false);
            } else {
                uu5Var.i0(777191339);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: xje
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    fke.h(lkeVar, i, j, (uu5) obj, nal.K(i2 | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void i(final lke lkeVar, final fz1 fz1Var, uu5 uu5Var, final int i) {
        int i2;
        f0d f0dVarW;
        ut5 ut5Var;
        uu5Var.k0(-17111039);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(lkeVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(fz1Var) ? 32 : 16;
        }
        final byte b2 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            rt6 rt6Var = (rt6) ql2.M0(fz1Var.g);
            if (rt6Var == null) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    ut5Var = new ut5() { // from class: wje
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            byte b3 = b2;
                            woi woiVar = woi.a;
                            int i3 = i;
                            fz1 fz1Var2 = fz1Var;
                            lke lkeVar2 = lkeVar;
                            uu5 uu5Var2 = (uu5) obj;
                            ((Integer) obj2).intValue();
                            int i4 = i3 | 1;
                            switch (b3) {
                                case 0:
                                    fke.i(lkeVar2, fz1Var2, uu5Var2, nal.K(i4));
                                    break;
                                default:
                                    fke.i(lkeVar2, fz1Var2, uu5Var2, nal.K(i4));
                                    break;
                            }
                            return woiVar;
                        }
                    };
                }
            } else {
                boolean zG = uu5Var.g(rt6Var);
                Object objT = uu5Var.T();
                if (zG || objT == a13.a) {
                    iji ijiVarE = d77.e(ez1.m(rt6Var));
                    double dDoubleValue = ((Number) ijiVarE.q).doubleValue();
                    double dDoubleValue2 = ((Number) ijiVarE.t).doubleValue();
                    if (dDoubleValue2 >= 0.03d) {
                        dDoubleValue2 = zsk.s(dDoubleValue2, 0.45d, 0.75d);
                    }
                    objT = new wl2(d77.f(dDoubleValue, dDoubleValue2, 0.5d) << 32);
                    uu5Var.t0(objT);
                }
                long j = ((wl2) objT).a;
                float f = lkeVar.b == nz1.q ? 0.14f : 0.34f;
                tn1.a(0, uu5Var, v76.v(ttf.d(pr9.q, 1.0f), pp6.x(new k3b[]{new k3b(Float.valueOf(0.0f), new wl2(wl2.c(f, j))), new k3b(Float.valueOf(0.45f), new wl2(wl2.c(f * 0.5f, j))), new k3b(Float.valueOf(1.0f), new wl2(wl2.c(0.0f, j)))}, ((long) Float.floatToRawIntBits(1080.0f * (uu5Var.k(x13.j) == eh7.t ? 0.92f : 0.08f))) << 32, 1100.0f, 8), null, 6));
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var = new ut5() { // from class: wje
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = b3;
                    woi woiVar = woi.a;
                    int i3 = i;
                    fz1 fz1Var2 = fz1Var;
                    lke lkeVar2 = lkeVar;
                    uu5 uu5Var2 = (uu5) obj;
                    ((Integer) obj2).intValue();
                    int i4 = i3 | 1;
                    switch (b4) {
                        case 0:
                            fke.i(lkeVar2, fz1Var2, uu5Var2, nal.K(i4));
                            break;
                        default:
                            fke.i(lkeVar2, fz1Var2, uu5Var2, nal.K(i4));
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void j(final float f, final float f2, final d17 d17Var, final boolean z, uu5 uu5Var, final int i) {
        int i2;
        float f3;
        uu5Var.k0(1772920584);
        int i3 = i | (uu5Var.d(f) ? 4 : 2) | (uu5Var.d(f2) ? 32 : 16) | (uu5Var.g(d17Var) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            final float f4 = (f2 / 6.0f) + 0.0f;
            if (z) {
                f3 = f / 2.0f;
                i2 = 5;
            } else {
                i2 = 10;
                f3 = f;
            }
            sr9 sr9VarQ = ttf.q(pr9.q, ((i2 - 1) * f4) + 0.0f + (i2 * f2) + 0.0f + 0.0f, f2);
            boolean zD = ((i3 & 112) == 32) | uu5Var.d(f4) | uu5Var.e(i2) | ((i3 & 896) == 256) | uu5Var.d(f3);
            Object objT = uu5Var.T();
            if (zD || objT == a13.a) {
                final float f5 = f3;
                final int i4 = i2;
                gt5 gt5Var = new gt5() { // from class: bke
                    @Override // defpackage.gt5
                    public final Object j(Object obj) throws Throwable {
                        long j;
                        long j2;
                        d17 d17Var2 = d17Var;
                        float f6 = f5;
                        ph4 ph4Var = (ph4) obj;
                        ph4Var.getClass();
                        float fY0 = ph4Var.y0(f2);
                        float fY1 = ph4Var.y0(f4);
                        float f7 = fY0 / 24.0f;
                        ew ewVarA = hw.a();
                        int i5 = 0;
                        for (Object obj2 : fke.b) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                bn1.b0();
                                throw null;
                            }
                            k3b k3bVar = (k3b) obj2;
                            float fFloatValue = ((Number) k3bVar.q).floatValue();
                            float fFloatValue2 = ((Number) k3bVar.t).floatValue();
                            if (i5 == 0) {
                                ewVarA.j(fFloatValue, fFloatValue2);
                            } else {
                                ewVarA.i(fFloatValue, fFloatValue2);
                            }
                            i5 = i6;
                        }
                        ewVarA.f();
                        int i7 = 0;
                        while (i7 < i4) {
                            ai2 ai2VarE0 = ph4Var.E0();
                            long jO = ai2VarE0.O();
                            ai2VarE0.H().j();
                            try {
                                p26 p26Var = (p26) ai2VarE0.t;
                                float f8 = i7;
                                p26Var.E((fY0 + fY1) * f8, 0.0f);
                                p26Var.A(f7, f7, 0L);
                                try {
                                    float f9 = fY0;
                                    float f10 = fY1;
                                    j = jO;
                                    try {
                                        ph4.d1(ph4Var, ewVarA, d17Var2.d, 0.0f, null, 60);
                                        float fT = zsk.t(f6 - f8, 0.0f, 1.0f);
                                        if (fT > 0.0f) {
                                            float f11 = (fT * 19.0f) + 2.5f;
                                            ai2 ai2VarE1 = ph4Var.E0();
                                            long jO2 = ai2VarE1.O();
                                            ai2VarE1.H().j();
                                            try {
                                                ((p26) ai2VarE1.t).h(0.0f, 0.0f, f11, 24.0f, 1);
                                                try {
                                                    long j3 = d17Var2.c;
                                                    j2 = jO2;
                                                    try {
                                                        ph4.d1(ph4Var, ewVarA, j3, 0.0f, null, 60);
                                                        ai2VarE1.H().q();
                                                        ai2VarE1.j0(j2);
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        ai2VarE1.H().q();
                                                        ai2VarE1.j0(j2);
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    j2 = jO2;
                                                }
                                            } catch (Throwable th3) {
                                                th = th3;
                                                j2 = jO2;
                                            }
                                        }
                                        ai2VarE0.H().q();
                                        ai2VarE0.j0(j);
                                        i7++;
                                        fY0 = f9;
                                        fY1 = f10;
                                        d17Var2 = d17Var2;
                                        f6 = f6;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        lra.v(ai2VarE0, j);
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                    j = jO;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                j = jO;
                            }
                        }
                        return woi.a;
                    }
                };
                uu5Var.t0(gt5Var);
                objT = gt5Var;
            }
            bn1.a(sr9VarQ, (gt5) objT, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(f, f2, d17Var, z, i) { // from class: cke
                public final /* synthetic */ float q;
                public final /* synthetic */ float t;
                public final /* synthetic */ d17 u;
                public final /* synthetic */ boolean v;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    fke.j(this.q, this.t, this.u, this.v, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void k(vke vkeVar, fz1 fz1Var, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1063979796);
        int i2 = (uu5Var.g(vkeVar) ? 4 : 2) | i | (uu5Var.g(fz1Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            e(vkeVar.getFormat().q, 384, ul8.N(1485513500, new uje(vkeVar, fz1Var, gt5Var), uu5Var), uu5Var, vkeVar.b());
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uje(vkeVar, fz1Var, gt5Var, i);
        }
    }

    public static final void l(float f, long j, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(1092437793);
        if ((i & 6) == 0) {
            i2 = (uu5Var.d(f) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (uu5Var.f(j) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            sr9 sr9VarP = ttf.p(pr9.q, f);
            boolean z = (i3 & 112) == 32;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new xa(j, (byte) 20);
                uu5Var.t0(objT);
            }
            bn1.a(sr9VarP, (gt5) objT, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new voc(f, i, j);
        }
    }

    public static final void m(rke rkeVar, fz1 fz1Var, gt5 gt5Var, uu5 uu5Var, int i) {
        gt5 gt5Var2 = gt5Var;
        String str = rkeVar.m;
        rt6 rt6Var = fz1Var.b;
        uu5Var.k0(-158638987);
        int i2 = i | (uu5Var.g(rkeVar) ? 4 : 2) | (uu5Var.g(fz1Var) ? 32 : 16) | (uu5Var.i(gt5Var2) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            hdh hdhVar = rkeVar.f;
            hdh hdhVar2 = hdh.t;
            if (str == null || hdhVar == hdhVar2) {
                uu5Var.i0(-2128202988);
                boolean z = (i2 & 896) == 256;
                Object objT = uu5Var.T();
                if (z || objT == a13.a) {
                    objT = new gyd(gt5Var2, (byte) 13);
                    uu5Var.t0(objT);
                }
                jn4.p((et5) objT, uu5Var);
            } else {
                uu5Var.i0(-1549753395);
            }
            uu5Var.r(false);
            sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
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
            if (hdhVar == hdhVar2) {
                uu5Var.i0(-2109699527);
                n7b.q(rkeVar, fz1Var, uu5Var, i2 & 126);
                uu5Var.r(false);
            } else if (hdhVar == hdh.u && rt6Var != null) {
                uu5Var.i0(-2109696060);
                yy1.e(rkeVar, fz1Var, gt5Var2, uu5Var, i2 & 1022);
                uu5Var.r(false);
            } else if (hdhVar == hdh.v) {
                uu5Var.i0(-2109693116);
                h7e.F(rkeVar, fz1Var, gt5Var2, uu5Var, i2 & 1022);
                uu5Var.r(false);
            } else if (hdhVar == hdh.w && str != null && rkeVar.n == uk1.q) {
                uu5Var.i0(-2109687741);
                kpc.a(rkeVar, fz1Var, gt5Var2, uu5Var, i2 & 1022);
                uu5Var.r(false);
            } else if (hdhVar != hdh.x || fz1Var.c == null || rt6Var == null) {
                uu5Var.i0(-2109679899);
                ch2.b(rkeVar, fz1Var, gt5Var2, uu5Var, i2 & 1022);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-2109682752);
                wj7.h(rkeVar, fz1Var, fz1Var.b, fz1Var.c, gt5Var, uu5Var, ((i2 << 6) & 57344) | (i2 & 126));
                gt5Var2 = gt5Var;
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ab2(rkeVar, fz1Var, gt5Var2, i, (byte) 3);
        }
    }

    public static final void n(rke rkeVar, final int i, final long j, final fz1 fz1Var, uu5 uu5Var, final int i2) {
        int i3;
        e00 e00Var;
        e00 e00Var2;
        za7 za7Var;
        e00 e00Var3;
        boolean z;
        int i4;
        final rke rkeVar2 = rkeVar;
        uu5 uu5Var2 = uu5Var;
        String str = rkeVar2.w;
        uu5Var2.k0(-1981442457);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var2.g(rkeVar2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var2.e(i) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var2.f(j) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var2.g(fz1Var) ? 2048 : 1024;
        }
        if (uu5Var2.Y(i3 & 1, (i3 & 1171) != 1170)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = ttf.h(ttf.f(leg.H0(tl8.G(pr9Var, 0.0f, i, 1), 72.0f, 0.0f, 2), 1.0f), 84.0f);
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(new ee0(24.0f, true, new ds()), qg1Var, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var2 = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var4 = akd.y;
            tl8.P(e00Var4, uu5Var2, xhdVarA);
            e00 e00Var5 = akd.x;
            tl8.P(e00Var5, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var6 = akd.z;
            tl8.P(e00Var6, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var7 = akd.w;
            tl8.P(e00Var7, uu5Var2, sr9VarF0);
            if ((xcg.X0(str) && rkeVar2.x == null) || fz1Var == null) {
                e00Var = e00Var6;
                za7Var = za7Var2;
                e00Var3 = e00Var5;
                e00Var2 = e00Var4;
                z = true;
                i4 = 0;
                uu5Var2.i0(1724870583);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1724513091);
                xj7 xj7Var = new xj7(1.0f, true);
                wa9 wa9VarC = tn1.c(xe8.u, false);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var2, xj7Var);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var2);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var4, uu5Var2, wa9VarC);
                tl8.P(e00Var5, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var6, uu5Var2);
                tl8.P(e00Var7, uu5Var2, sr9VarF1);
                e00Var = e00Var6;
                e00Var2 = e00Var4;
                za7Var = za7Var2;
                e00Var3 = e00Var5;
                z = true;
                ht6.b(str, rkeVar2.x, fz1Var.d, rkeVar2.z << 32, dq4.w(rkeVar2.b), ht6.b, false, null, rkeVar2.B, null, uu5Var, 0, 1472);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                i4 = 0;
                uu5Var2.r(false);
            }
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, i4);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, r21);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var2, uu5Var2, bo2VarA);
            tl8.P(e00Var3, uu5Var2, scbVarM3);
            e00 e00Var8 = e00Var;
            tb2.x(iHashCode3, uu5Var2, e00Var8, uu5Var2);
            tl8.P(e00Var7, uu5Var2, sr9VarF2);
            sr9 sr9VarH2 = ttf.h(pr9Var, 48.0f);
            xhd xhdVarA2 = uhd.a(new ee0(18.0f, z, new ds()), qg1Var, uu5Var2, 54);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarH2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var2, uu5Var2, xhdVarA2);
            tl8.P(e00Var3, uu5Var2, scbVarM4);
            tb2.x(iHashCode4, uu5Var2, e00Var8, uu5Var2);
            tl8.P(e00Var7, uu5Var2, sr9VarF3);
            rkeVar2 = rkeVar;
            a(rkeVar2, 48.0f, uu5Var2, (i3 & 14) | 48);
            int i5 = (i3 >> 6) & 14;
            c(j, uu5Var2, i5);
            uu5Var2.r(z);
            b(j, 30.0f, 36.0f, uu5Var2, i5 | 432);
            uu5Var2.r(z);
            uu5Var2.r(z);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: yje
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    fke.n(rkeVar2, i, j, fz1Var, (uu5) obj, nal.K(i2 | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final t5h o(t5h t5hVar, float f, float f2, po5 po5Var) {
        po5Var.getClass();
        return t5h.a(t5hVar, 0L, qt.M(f, 4294967296L), po5Var, null, 0L, null, qt.M(f2, 4294967296L), null, null, 0, 16646137);
    }

    public static final vub p(lke lkeVar, fz1 fz1Var) {
        vub vubVar;
        int i;
        bz1 bz1Var = lkeVar.a;
        List list = g9h.a;
        int iOrdinal = bz1Var.ordinal();
        if (iOrdinal == 0) {
            vubVar = new vub(288, 1420, 1492);
        } else if (iOrdinal == 1) {
            vubVar = new vub(72, 1158, 1230);
        } else {
            if (iOrdinal != 2) {
                qp3.c();
                return null;
            }
            vubVar = new vub(72, 888, 960);
        }
        if (fz1Var.e == null) {
            return vubVar;
        }
        if (bz1Var == bz1.t) {
            i = 240;
        } else if (bz1Var == bz1.u) {
            i = 297;
        } else {
            i = a.contains(lkeVar.f) ? 120 : 237;
        }
        int i2 = i;
        short s = vubVar.c;
        return new vub(i2 + 48, vubVar.b, s, i2, s + 96);
    }

    public static sr9 q(sr9 sr9Var, float f, float f2) {
        sr9Var.getClass();
        return bv3.r(sr9Var, new r22(f2, f, (byte) 16));
    }

    public static final long r(String str, double d) {
        str.getClass();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (1536 <= cCharAt && cCharAt < 1792) {
                return qt.M(0.0f, 8589934592L);
            }
        }
        return qt.z(d);
    }
}
