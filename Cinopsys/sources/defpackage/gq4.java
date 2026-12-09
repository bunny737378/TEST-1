package defpackage;

import android.content.res.Configuration;
import android.os.Parcel;
import android.view.KeyEvent;
import com.cinopsys.movieshows.R;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Serializable;
import java.io.StringWriter;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class gq4 {
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;
    public static jw6 g;
    public static jw6 h;
    public static jw6 i;
    public final /* synthetic */ byte a = 0;

    public static final void A(final int i2, final int i3, final et5 et5Var, final long j, final long j2, sr9 sr9Var, int i4, float f2, float f3, float f4, float f5, uu5 uu5Var, final int i5) {
        int i6;
        uu5 uu5Var2;
        final sr9 sr9Var2;
        final int i7;
        final float f6;
        final float f7;
        final float f8;
        final float f9;
        uu5Var.k0(-2026434042);
        if ((i5 & 6) == 0) {
            i6 = (uu5Var.e(i2) ? 4 : 2) | i5;
        } else {
            i6 = i5;
        }
        if ((i5 & 48) == 0) {
            i6 |= uu5Var.e(i3) ? 32 : 16;
        }
        if ((i5 & 384) == 0) {
            i6 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        if ((i5 & 3072) == 0) {
            i6 |= uu5Var.f(j) ? 2048 : 1024;
        }
        if ((i5 & 24576) == 0) {
            i6 |= uu5Var.f(j2) ? 16384 : 8192;
        }
        int i8 = i6 | 920322048;
        if (uu5Var.Y(i8 & 1, (306783379 & i8) != 306783378)) {
            w04 w04Var = (w04) uu5Var.k(x13.e);
            final float fY0 = w04Var.y0(8.0f);
            final float fY1 = w04Var.y0(6.0f);
            final float fY2 = w04Var.y0(4.0f);
            final float fY3 = w04Var.y0(6.0f);
            int i9 = 5 >= i2 ? i2 : 5;
            int i10 = i2 - i9;
            final zz zzVarB = b00.b(zsk.u(i3 - (i9 / 2), 0, i10 < 0 ? 0 : i10), ayc.e0(0.8f, 400.0f, null, 4), "beltScroll", null, uu5Var, 3120, 20);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = ttf.h(ttf.t(pr9Var, ((i9 - 1) * 6.0f) + 0.0f + (8.0f * i9) + 0.0f + 0.0f), 8.0f);
            boolean zG = uu5Var.g(zzVarB) | uu5Var.d(fY0) | uu5Var.d(fY3) | ((i8 & 112) == 32) | uu5Var.e(i9) | ((i8 & 14) == 4) | uu5Var.d(fY2) | uu5Var.d(fY1) | ((57344 & i8) == 16384) | ((i8 & 896) == 256) | ((i8 & 7168) == 2048);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                uu5Var2 = uu5Var;
                final int i11 = i9;
                objT = new gt5() { // from class: fv4
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        int i12;
                        float f10;
                        ph4 ph4Var;
                        int i13;
                        int i14;
                        ph4 ph4Var2 = (ph4) obj;
                        ph4Var2.getClass();
                        zz zzVar = zzVarB;
                        float f11 = -((Number) zzVar.getValue()).floatValue();
                        float f12 = fY0;
                        float f13 = f12 + fY3;
                        float f14 = f11 * f13;
                        int i15 = i11;
                        int i16 = (i15 / 2) + 2;
                        int i17 = i3;
                        int i18 = i17 - i16;
                        if (i18 < 0) {
                            i18 = 0;
                        }
                        int i19 = i16 + i17;
                        int i20 = i2 - 1;
                        if (i19 > i20) {
                            i19 = i20;
                        }
                        if (i18 <= i19) {
                            while (true) {
                                float f15 = i18;
                                float f16 = f12 / 2.0f;
                                float f17 = (f15 * f13) + f14 + f16;
                                float fFloatValue = f15 - ((Number) zzVar.getValue()).floatValue();
                                float fC = 0.0f;
                                if (fFloatValue < 0.0f) {
                                    ph4Var = ph4Var2;
                                    f10 = 0.0f;
                                } else {
                                    float f18 = fY2;
                                    f10 = 0.0f;
                                    fC = fY1;
                                    if (fFloatValue < 1.0f) {
                                        fC = lra.c(fC, f18, fFloatValue, f18);
                                    } else {
                                        float f19 = i15 - 1;
                                        if (fFloatValue > f19) {
                                            fC = 0.0f;
                                        } else {
                                            ph4Var = ph4Var2;
                                            if (fFloatValue > i15 - 2) {
                                                fC = lra.c(fC, f18, f19 - fFloatValue, f18);
                                            }
                                        }
                                    }
                                    ph4Var = ph4Var2;
                                }
                                if (fC > f10) {
                                    i12 = i17;
                                    i13 = i19;
                                    ph4Var2 = ph4Var;
                                    i14 = i18;
                                    ph4.X0(ph4Var2, j2, fC / 2.0f, (((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L), 0.0f, null, 0, 120);
                                } else {
                                    ph4Var2 = ph4Var;
                                    i13 = i19;
                                    i12 = i17;
                                    i14 = i18;
                                }
                                if (i14 == i13) {
                                    break;
                                }
                                i18 = i14 + 1;
                                i19 = i13;
                                i17 = i12;
                                f12 = f12;
                                f13 = f13;
                                zzVar = zzVar;
                            }
                        } else {
                            f12 = f12;
                            f13 = f13;
                            i12 = i17;
                        }
                        float f20 = f12 / 2.0f;
                        ph4 ph4Var3 = ph4Var2;
                        ph4.X0(ph4Var3, j, f20, (((long) Float.floatToRawIntBits(f20)) & 4294967295L) | (Float.floatToRawIntBits((((((Number) et5Var.b()).floatValue() + i12) * f13) + f14) + f20) << 32), 0.0f, null, 0, 120);
                        return woi.a;
                    }
                };
                uu5Var2.t0(objT);
            } else {
                uu5Var2 = uu5Var;
            }
            bn1.a(sr9VarH, (gt5) objT, uu5Var2, 0);
            i7 = 5;
            f7 = 6.0f;
            f9 = 6.0f;
            sr9Var2 = pr9Var;
            f6 = 8.0f;
            f8 = 4.0f;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            sr9Var2 = sr9Var;
            i7 = i4;
            f6 = f2;
            f7 = f3;
            f8 = f4;
            f9 = f5;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: gv4
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i5 | 1);
                    gq4.A(i2, i3, et5Var, j, j2, sr9Var2, i7, f6, f7, f8, f9, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void B(final nx4 nx4Var, final Double d2, final et5 et5Var, final et5 et5Var2, gt5 gt5Var, final boolean z, final String str, final int i2, final et5 et5Var3, final boolean z2, final et5 et5Var4, final et5 et5Var5, final boolean z3, final et5 et5Var6, final et5 et5Var7, final boolean z4, final et5 et5Var8, final boolean z5, final zfh zfhVar, final boolean z6, final et5 et5Var9, final et5 et5Var10, final gt5 gt5Var2, final gt5 gt5Var3, final boolean z7, uu5 uu5Var, final int i3) {
        nx4 nx4Var2;
        gt5 gt5Var4;
        uu5 uu5Var2;
        nx4Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        gt5Var.getClass();
        uu5Var.k0(1539284657);
        int i4 = i3 | (uu5Var.i(nx4Var) ? 4 : 2) | (uu5Var.g(d2) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024) | (uu5Var.i(gt5Var) ? 16384 : 8192) | (uu5Var.h(z) ? 131072 : 65536) | (uu5Var.g(str) ? 1048576 : 524288) | (uu5Var.e(i2) ? 8388608 : 4194304) | (uu5Var.i(et5Var3) ? 67108864 : 33554432) | (uu5Var.h(z2) ? 536870912 : 268435456);
        if (uu5Var.Y(i4 & 1, ((i4 & 306783379) == 306783378 && (((((((((((uu5Var.i(et5Var4) ? (char) 4 : (char) 2) | (uu5Var.i(et5Var5) ? ' ' : (char) 16)) | (uu5Var.h(z3) ? 256 : 128)) | (uu5Var.i(et5Var6) ? (char) 2048 : (char) 1024)) | (uu5Var.i(et5Var7) ? 16384 : 8192)) | (uu5Var.h(z4) ? (char) 0 : (char) 0)) | (uu5Var.i(et5Var8) ? (char) 0 : (char) 0)) | (uu5Var.h(z5) ? (char) 0 : (char) 0)) | (uu5Var.i(zfhVar) ? (char) 0 : (char) 0)) | (uu5Var.h(z6) ? (char) 0 : (char) 0)) & 306783379) == 306783378 && (((((3072 | (uu5Var.i(et5Var9) ? (char) 4 : (char) 2)) | (uu5Var.i(et5Var10) ? 32 : 16)) | (uu5Var.i(gt5Var2) ? 256 : 128)) | (uu5Var.h(z7) ? (char) 16384 : (char) 8192)) & 9363) == 9362) ? false : true)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            final e4a e4aVar = (e4a) objT;
            final kpi kpiVarE = jpi.e(48, 1, uu5Var, false);
            nx4Var2 = nx4Var;
            uu5Var2 = uu5Var;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-756611510, new vt5() { // from class: yu4
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v11 */
                /* JADX WARN: Type inference failed for: r1v7 */
                /* JADX WARN: Type inference failed for: r1v8, types: [boolean, int] */
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    ?? r1;
                    uu5 uu5Var3;
                    uu5 uu5Var4;
                    boolean z8;
                    et5 et5Var11;
                    uu5 uu5Var5 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((do2) obj).getClass();
                    if (uu5Var5.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        nx4 nx4Var3 = nx4Var;
                        String str2 = nx4Var3.d;
                        int i5 = nx4Var3.a;
                        a3g a3gVar = (a3g) uu5Var5.k(zc8.a);
                        boolean z9 = a3gVar.a;
                        boolean z10 = z;
                        boolean z11 = z9 && !z10;
                        boolean z12 = a3gVar.b && !z10;
                        boolean z13 = a3gVar.c && !z10;
                        boolean z14 = a3gVar.d && !z10;
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarJ0 = leg.J0(leg.H0(bf3.c0(ttf.f(pr9Var, 1.0f), bf3.a0(uu5Var5), true), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, 24.0f, 7);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var5, 0);
                        int iHashCode = Long.hashCode(uu5Var5.U);
                        scb scbVarM = uu5Var5.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var5, sr9VarJ0);
                        u03.d.getClass();
                        uu5Var5.m0();
                        if (uu5Var5.T) {
                            uu5Var5.l(ci7.l0);
                        } else {
                            uu5Var5.w0();
                        }
                        tl8.P(akd.y, uu5Var5, bo2VarA);
                        tl8.P(akd.x, uu5Var5, scbVarM);
                        tl8.P(akd.z, uu5Var5, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var5);
                        tl8.P(akd.w, uu5Var5, sr9VarF0);
                        String strX = lt4.x(nx4Var3.e, i5);
                        String str3 = nx4Var3.b;
                        boolean zContainsKey = ((of9) uu5Var5.k(pf9.a)).l.containsKey(nx4Var3.f);
                        Double d3 = d2;
                        boolean z15 = z12;
                        boolean z16 = z3;
                        gq4.j(str2, str3, z10, d3, z16, zContainsKey, strX, z13, null, uu5Var5, 0, 256);
                        boolean z17 = z10;
                        ayc.k(uu5Var5, ttf.h(pr9Var, 16.0f));
                        String strE0 = nx4Var3.b;
                        if (strE0 == null) {
                            uu5Var5.i0(-2115055110);
                            strE0 = ual.e0(R.string.episode_fallback_title, new Object[]{Integer.valueOf(i5)}, uu5Var5);
                        } else {
                            uu5Var5.i0(-2115055637);
                        }
                        uu5Var5.r(false);
                        zk4 zk4Var = sl8.a;
                        a7e.j0(strE0, z11, null, t5h.a(((pl8) uu5Var5.k(zk4Var)).b.g, 0L, 0L, po5.A, null, 0L, null, 0L, null, null, 0, 16777211), ((pl8) uu5Var5.k(zk4Var)).a.q, 2, 2, uu5Var5, 1769472, 4);
                        ayc.k(uu5Var5, ttf.h(pr9Var, 8.0f));
                        Double d4 = nx4Var3.i;
                        Integer num = nx4Var3.j;
                        Integer num2 = nx4Var3.g;
                        ea8 ea8Var = nx4Var3.c;
                        gq4.h(d4, num, num2, ea8Var != null ? ea8Var.toString() : null, null, null, z14, uu5Var5, 0, 48);
                        ayc.k(uu5Var5, ttf.h(pr9Var, 16.0f));
                        et5 et5Var12 = et5Var4;
                        boolean z18 = z7;
                        et5 et5Var13 = et5Var2;
                        e4a e4aVar2 = e4aVar;
                        jy1 jy1Var2 = a13.a;
                        if (et5Var12 != null) {
                            uu5Var5.i0(-1141356853);
                            if (z18) {
                                uu5Var5.i0(-1141093818);
                                Object objT2 = uu5Var5.T();
                                if (objT2 == jy1Var2) {
                                    objT2 = new l94(e4aVar2, (byte) 13);
                                    uu5Var5.t0(objT2);
                                }
                                z8 = false;
                                uu5Var5.r(false);
                                et5Var11 = (et5) objT2;
                            } else {
                                z8 = false;
                                uu5Var5.i0(-1141017062);
                                uu5Var5.r(false);
                                et5Var11 = null;
                            }
                            boolean z19 = z8;
                            m20.e(z17, d3, et5Var12, et5Var5, et5Var11, et5Var13, et5Var7, z4, z16, et5Var6, et5Var8, z5, null, null, false, false, null, null, uu5Var5, 0, 384, 516096);
                            z17 = z17;
                            uu5 uu5Var6 = uu5Var5;
                            uu5Var6.r(z19);
                            r1 = z19;
                            uu5Var3 = uu5Var6;
                        } else {
                            r1 = 0;
                            uu5Var5.i0(-1140539755);
                            Object objT3 = uu5Var5.T();
                            if (objT3 == jy1Var2) {
                                objT3 = new l94(e4aVar2, (byte) 14);
                                uu5Var5.t0(objT3);
                            }
                            gq4.g(d3, z18, (et5) objT3, et5Var13, uu5Var5, 384);
                            uu5 uu5Var7 = uu5Var5;
                            uu5Var7.r(false);
                            uu5Var3 = uu5Var7;
                        }
                        jpi.c(kpiVarE, null, 0.0f, uu5Var3, 384, 2);
                        boolean z20 = z2;
                        String str4 = str;
                        gq4.F(i2, 6, et5Var3, uu5Var3, str4, (z20 && str4 != null && z17) ? 1 : r1);
                        String str5 = nx4Var3.h;
                        if (str5 == null || str5.length() <= 0) {
                            str5 = null;
                        }
                        if (str5 == null) {
                            uu5Var3.i0(-1139897591);
                            uu5Var3.r(r1);
                        } else {
                            uu5Var3.i0(-1139897590);
                            gq4.i(str5, z15, uu5Var3, r1);
                            uu5Var3.r(r1);
                        }
                        et5 et5Var14 = et5Var9;
                        if (et5Var14 != null) {
                            uu5Var3.i0(-1139748511);
                            uu5 uu5Var8 = uu5Var3;
                            gq4.d(zfhVar, z6, et5Var14, gt5Var2, et5Var10, gt5Var3, uu5Var8, 0);
                            uu5 uu5Var9 = uu5Var8;
                            uu5Var9.r(r1);
                            uu5Var4 = uu5Var9;
                        } else {
                            uu5Var3.i0(-1139366994);
                            uu5Var3.r(r1);
                            uu5Var4 = uu5Var3;
                        }
                        uu5Var4.r(true);
                    } else {
                        uu5Var5.b0();
                    }
                    return woi.a;
                }
            }, uu5Var2), uu5Var2, ((i4 >> 6) & 14) | 12582912, 126);
            if (((Boolean) e4aVar.getValue()).booleanValue()) {
                uu5Var2.i0(-530944552);
                String str2 = ual.d0(R.string.rate, uu5Var2) + " " + lt4.x(nx4Var2.e, nx4Var2.a);
                uu5Var2.i0(1783997909);
                String str3 = nx4Var2.b;
                if (((a3g) uu5Var2.k(zc8.a)).a && !z) {
                    str3 = null;
                }
                uu5Var2.r(false);
                Object objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = new l94(e4aVar, (byte) 15);
                    uu5Var2.t0(objT2);
                }
                et5 et5Var11 = (et5) objT2;
                boolean z8 = (i4 & 57344) == 16384;
                Object objT3 = uu5Var2.T();
                if (z8 || objT3 == jy1Var) {
                    gt5Var4 = gt5Var;
                    objT3 = new fp2(gt5Var4, e4aVar, (byte) 7);
                    uu5Var2.t0(objT3);
                } else {
                    gt5Var4 = gt5Var;
                }
                ktc.c(str2, str3, d2, et5Var11, (gt5) objT3, null, 0L, 0L, uu5Var, ((i4 << 3) & 896) | 3072, 224);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                gt5Var4 = gt5Var;
                uu5Var2.i0(-530274735);
                uu5Var2.r(false);
            }
        } else {
            nx4Var2 = nx4Var;
            gt5Var4 = gt5Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final nx4 nx4Var3 = nx4Var2;
            final gt5 gt5Var5 = gt5Var4;
            f0dVarW.d = new ut5(d2, et5Var, et5Var2, gt5Var5, z, str, i2, et5Var3, z2, et5Var4, et5Var5, z3, et5Var6, et5Var7, z4, et5Var8, z5, zfhVar, z6, et5Var9, et5Var10, gt5Var2, gt5Var3, z7, i3) { // from class: iv4
                public final /* synthetic */ et5 A;
                public final /* synthetic */ boolean B;
                public final /* synthetic */ et5 C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ boolean E;
                public final /* synthetic */ et5 F;
                public final /* synthetic */ et5 G;
                public final /* synthetic */ boolean H;
                public final /* synthetic */ et5 I;
                public final /* synthetic */ boolean J;
                public final /* synthetic */ zfh K;
                public final /* synthetic */ boolean L;
                public final /* synthetic */ et5 M;
                public final /* synthetic */ et5 N;
                public final /* synthetic */ gt5 O;
                public final /* synthetic */ gt5 P;
                public final /* synthetic */ boolean Q;
                public final /* synthetic */ Double t;
                public final /* synthetic */ et5 u;
                public final /* synthetic */ et5 v;
                public final /* synthetic */ gt5 w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ String y;
                public final /* synthetic */ int z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    gq4.B(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void C(n85 n85Var, gt5 gt5Var, gt5 gt5Var2, wt5 wt5Var, et5 et5Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-480906426);
        int i3 = i2 | (uu5Var.g(n85Var) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.i(gt5Var2) ? 256 : 128) | (uu5Var.i(wt5Var) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192);
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            eg egVar = n85Var.a;
            Object obj = (a6a) uu5Var.k(rh9.a);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarW = lyb.w(ttf.f(pr9Var, 1.0f), y67.q);
            xhd xhdVarA = uhd.a(jn4.a, xe8.D, uu5Var, 0);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
            u03.d.getClass();
            uu5Var.m0();
            boolean z = uu5Var.T;
            et5 et5Var2 = ci7.l0;
            if (z) {
                uu5Var.l(et5Var2);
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
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            sr9 sr9VarC = ttf.c(ttf.t(pr9Var, 52.0f), 1.0f);
            wa9 wa9VarC = tn1.c(xe8.v, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarC);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            tn1.a(0, uu5Var, v76.w(ttf.c(ttf.t(pr9Var, 2.0f), 1.0f), ((pl8) uu5Var.k(sl8.a)).a.B, qt.e));
            uu5Var.r(true);
            sr9 sr9VarJ0 = leg.J0(new xj7(1.0f, true), 0.0f, 10.0f, 16.0f, 10.0f, 1);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarJ0);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(et5Var2);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            int i4 = n85Var.b;
            boolean zG = uu5Var.g(egVar) | uu5Var.i(obj) | ((i3 & 112) == 32) | ((i3 & 7168) == 2048) | ((i3 & 896) == 256);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                Object kuVar = new ku(egVar, obj, gt5Var, wt5Var, gt5Var2, (byte) 1);
                uu5Var.t0(kuVar);
                objT = kuVar;
            }
            E(egVar, i4, (et5) objT, et5Var, uu5Var, (i3 >> 3) & 7168);
            uu5Var.r(true);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0((byte) 15, i2, et5Var, (Object) n85Var, (Object) gt5Var, (Object) gt5Var2, (Object) wt5Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void D(n85 n85Var, final gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        boolean z;
        Object obj;
        final byte b2;
        Object obj2;
        uu5 uu5Var3 = uu5Var;
        uu5Var3.k0(1417185833);
        int i3 = i2 | (uu5Var3.g(n85Var) ? 4 : 2) | (uu5Var3.i(gt5Var) ? 32 : 16) | (uu5Var3.g(sr9Var) ? 256 : 128);
        if (uu5Var3.Y(i3 & 1, (i3 & 147) != 146)) {
            final fg fgVar = n85Var.a.b;
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            egc egcVar = sl8.a;
            long j = ((pl8) uu5Var3.k(egcVar)).a.n;
            dl6 dl6Var = qt.e;
            sr9 sr9VarH = ttf.h(v76.w(sr9VarF, j, dl6Var), 40.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var3, 48);
            int iHashCode = Long.hashCode(uu5Var3.U);
            scb scbVarM = uu5Var3.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var3, sr9VarH);
            u03.d.getClass();
            uu5Var3.m0();
            boolean z2 = uu5Var3.T;
            et5 et5Var = ci7.l0;
            if (z2) {
                uu5Var3.l(et5Var);
            } else {
                uu5Var3.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var3, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var3, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var3, numValueOf);
            tl8.K(uu5Var3);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var3, sr9VarF0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarC = ttf.c(ttf.t(pr9Var, 52.0f), 1.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var3.U);
            scb scbVarM2 = uu5Var3.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarC);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(et5Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, wa9VarC);
            tl8.P(e00Var2, uu5Var3, scbVarM2);
            tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF1);
            tn1.a(0, uu5Var3, v76.w(ttf.c(ttf.t(pr9Var, 2.0f), 1.0f), ((pl8) uu5Var3.k(egcVar)).a.B, dl6Var));
            jhd jhdVar = khd.a;
            sr9 sr9VarG = dtk.g(leg.F0(v76.w(dtk.g(pr9Var, jhdVar), ((pl8) uu5Var3.k(egcVar)).a.n, dl6Var), 3.0f), jhdVar);
            int i4 = i3 & 112;
            boolean zG = (i4 == 32) | uu5Var3.g(fgVar);
            Object objT = uu5Var3.T();
            Object obj3 = a13.a;
            if (zG || objT == obj3) {
                z = false;
                final boolean z3 = false ? 1 : 0;
                Object obj4 = new et5() { // from class: rs5
                    @Override // defpackage.et5
                    public final Object b() {
                        byte b3 = z3;
                        woi woiVar = woi.a;
                        fg fgVar2 = fgVar;
                        gt5 gt5Var2 = gt5Var;
                        switch (b3) {
                            case 0:
                                gt5Var2.j(fgVar2.a);
                                break;
                            default:
                                gt5Var2.j(fgVar2.a);
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var3.t0(obj4);
                obj = obj4;
            } else {
                z = false;
                obj = objT;
            }
            sr9 sr9VarQ = ayc.q(sr9VarG, false, null, null, (et5) obj, 15);
            wa9 wa9VarC2 = tn1.c(xe8.u, z);
            int iHashCode3 = Long.hashCode(uu5Var3.U);
            scb scbVarM3 = uu5Var3.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarQ);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(et5Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var, uu5Var3, wa9VarC2);
            tl8.P(e00Var2, uu5Var3, scbVarM3);
            tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var4, uu5Var3, sr9VarF2);
            fcb.k(fgVar.d, 34.0f, null, xcg.x1(1, fgVar.b), null, uu5Var3, 48, 20);
            uu5Var3.r(true);
            uu5Var3.r(true);
            String str = fgVar.b;
            t5h t5hVar = ((pl8) uu5Var3.k(egcVar)).b.n;
            po5 po5Var = po5.z;
            long j2 = ((pl8) uu5Var3.k(egcVar)).a.q;
            sr9 sr9VarJ0 = leg.J0(new xj7(1.0f, true), 0.0f, 0.0f, 16.0f, 0.0f, 11);
            boolean zG2 = (i4 == 32) | uu5Var3.g(fgVar);
            Object objT2 = uu5Var3.T();
            if (zG2 || objT2 == obj3) {
                b2 = 1;
                Object obj5 = new et5() { // from class: rs5
                    @Override // defpackage.et5
                    public final Object b() {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        fg fgVar2 = fgVar;
                        gt5 gt5Var2 = gt5Var;
                        switch (b3) {
                            case 0:
                                gt5Var2.j(fgVar2.a);
                                break;
                            default:
                                gt5Var2.j(fgVar2.a);
                                break;
                        }
                        return woiVar;
                    }
                };
                uu5Var3.t0(obj5);
                obj2 = obj5;
            } else {
                b2 = 1;
                obj2 = objT2;
            }
            r4h.b(str, ayc.q(sr9VarJ0, false, null, null, (et5) obj2, 15), j2, null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, 1572864, 24960, 110520);
            uu5 uu5Var4 = uu5Var;
            uu5Var4.r(b2);
            uu5Var2 = uu5Var4;
        } else {
            uu5Var3.b0();
            uu5Var2 = uu5Var3;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(n85Var, gt5Var, sr9Var, i2, (byte) 17);
        }
    }

    public static final void E(eg egVar, int i2, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i3) {
        int i4;
        et5 et5Var3;
        et5 et5Var4;
        String strV;
        boolean z;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1992602027);
        if ((i3 & 6) == 0) {
            i4 = (uu5Var2.g(egVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= uu5Var2.e(i2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            et5Var3 = et5Var;
            i4 |= uu5Var2.i(et5Var3) ? 256 : 128;
        } else {
            et5Var3 = et5Var;
        }
        if ((i3 & 3072) == 0) {
            i4 |= uu5Var2.i(et5Var2) ? 2048 : 1024;
        }
        if (uu5Var2.Y(i4 & 1, (i4 & 1171) != 1170)) {
            l76 l76Var = (l76) uu5Var2.k(x13.h);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.f(pr9Var, 1.0f));
            long j = akd.n(uu5Var2).G;
            dl6 dl6Var = qt.e;
            sr9 sr9VarW = v76.w(sr9VarH, j, dl6Var);
            jy1 jy1Var = a13.a;
            String strValueOf = null;
            if (et5Var2 == null) {
                uu5Var2.i0(-863512025);
                uu5Var2.r(false);
                et5Var4 = null;
            } else {
                uu5Var2.i0(-863512024);
                boolean zI = uu5Var2.i(l76Var) | uu5Var2.g(et5Var2);
                Object objT = uu5Var2.T();
                if (zI || objT == jy1Var) {
                    objT = new vg0(l76Var, et5Var2, (byte) 7);
                    uu5Var2.t0(objT);
                }
                et5Var4 = (et5) objT;
                uu5Var2.r(false);
            }
            sr9 sr9VarF0 = leg.F0(ayc.s(sr9VarW, false, null, null, null, et5Var4, et5Var3, 239), 8.0f);
            ee0 ee0Var = new ee0(10.0f, true, new ds());
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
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
            tl8.P(e00Var, uu5Var2, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            if (i2 > 0) {
                uu5Var2.i0(-697835703);
                strV = ual.V(R.plurals.feed_more_episodes, i2, new Object[]{Integer.valueOf(i2)}, uu5Var2);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-697728939);
                uu5Var2.r(false);
                strV = null;
            }
            sr9 sr9VarW2 = v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(1.7777778f, ttf.t(pr9Var, 88.0f), false)), akd.n(uu5Var2).r, dl6Var);
            boolean zG = uu5Var2.g(strV);
            Object objT2 = uu5Var2.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new u6(strV, (byte) 28);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarB = a8e.b(sr9VarW2, false, (gt5) objT2);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarB);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            String str = egVar.i;
            String str2 = egVar.n;
            if (str == null) {
                str = egVar.h;
            }
            qgl.a(str, egVar.f, ttf.d(pr9Var, 1.0f), s73.a, uu5Var2, 1573248, 1976);
            if (i2 > 0) {
                uu5Var2.i0(905668007);
                String strConcat = "+".concat(x7g.d(i2));
                t8g t8gVar = (t8g) uu5Var2.k(w8g.a);
                sr9 sr9VarF3 = leg.F0(yn1.a.a(pr9Var, xe8.A), 4.0f);
                jw6 jw6VarB = yg7.a;
                if (jw6VarB != null) {
                    z = false;
                } else {
                    iw6 iw6Var = new iw6("Rounded.Layers", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar = new h1g(-72057594037927936L);
                    q6b q6bVarI = tb2.i(12.6f, 18.06f);
                    q6bVarI.e(-0.36f, 0.28f, -0.87f, 0.28f, -1.23f, 0.0f);
                    q6bVarI.i(-6.15f, -4.78f);
                    q6bVarI.e(-0.36f, -0.28f, -0.86f, -0.28f, -1.22f, 0.0f);
                    q6bVarI.e(-0.51f, 0.4f, -0.51f, 1.17f, 0.0f, 1.57f);
                    q6bVarI.i(6.76f, 5.26f);
                    q6bVarI.e(0.72f, 0.56f, 1.73f, 0.56f, 2.46f, 0.0f);
                    q6bVarI.i(6.76f, -5.26f);
                    q6bVarI.e(0.51f, -0.4f, 0.51f, -1.17f, 0.0f, -1.57f);
                    q6bVarI.i(-0.01f, -0.01f);
                    q6bVarI.e(-0.36f, -0.28f, -0.86f, -0.28f, -1.22f, 0.0f);
                    q6bVarI.i(-6.15f, 4.79f);
                    q6bVarI.c();
                    q6bVarI.j(13.23f, 15.04f);
                    q6bVarI.i(6.76f, -5.26f);
                    q6bVarI.e(0.51f, -0.4f, 0.51f, -1.18f, 0.0f, -1.58f);
                    q6bVarI.i(-6.76f, -5.26f);
                    q6bVarI.e(-0.72f, -0.56f, -1.73f, -0.56f, -2.46f, 0.0f);
                    q6bVarI.h(4.01f, 8.21f);
                    q6bVarI.e(-0.51f, 0.4f, -0.51f, 1.18f, 0.0f, 1.58f);
                    q6bVarI.i(6.76f, 5.26f);
                    q6bVarI.e(0.72f, 0.56f, 1.74f, 0.56f, 2.46f, -0.01f);
                    q6bVarI.c();
                    z = false;
                    iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
                    jw6VarB = iw6Var.b();
                    yg7.a = jw6VarB;
                }
                h9g.d(strConcat, t8gVar, sr9VarF3, jw6VarB, uu5Var2, 0, 16);
                uu5Var2.r(z);
            } else {
                uu5Var2.i0(905990903);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(2.0f, true, new ds()), xe8.G, uu5Var2, 6);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var2, xj7Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF4);
            xhd xhdVarA2 = uhd.a(new ee0(8.0f, true, new ds()), qg1Var, uu5Var2, 54);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM4);
            tb2.x(iHashCode4, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF5);
            String str3 = egVar.f;
            t5h t5hVar = akd.o(uu5Var2).i;
            po5 po5Var = po5.z;
            long j2 = akd.n(uu5Var2).q;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            r4h.b(str3, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j2, null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, 1572864, 24960, 110520);
            uu5Var2 = uu5Var;
            boolean zG2 = uu5Var2.g(str2);
            Object objT3 = uu5Var2.T();
            if (zG2 || objT3 == jy1Var) {
                objT3 = cz1.v0(str2);
                uu5Var2.t0(objT3);
            }
            String str4 = (String) objT3;
            if (str4 == null) {
                uu5Var2.i0(-1523132726);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1523132725);
                r4h.b(str4, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, akd.o(uu5Var2).o, uu5Var, 0, 24576, 114682);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            Integer num = egVar.j;
            Integer num2 = egVar.k;
            if (egVar.c != gg.u || num == null || num2 == null) {
                Integer num3 = egVar.g;
                if (num3 != null) {
                    strValueOf = String.valueOf(num3.intValue());
                }
            } else {
                String strX = lt4.x(num.intValue(), num2.intValue());
                String str5 = egVar.l;
                strValueOf = strX.concat(str5 != null ? " · ".concat(str5) : "");
            }
            String str6 = strValueOf;
            if (str6 == null) {
                uu5Var2.i0(1897250362);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1897250363);
                r4h.b(str6, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var2).o, uu5Var, 0, 24960, 110586);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ts5(egVar, i2, et5Var, et5Var2, i3);
        }
    }

    public static final void F(int i2, int i3, et5 et5Var, uu5 uu5Var, String str, boolean z) {
        String str2;
        uu5Var.k0(1301979256);
        int i4 = (uu5Var.h(z) ? 32 : 16) | i3 | (uu5Var.g(str) ? 256 : 128) | (uu5Var.e(i2) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192);
        byte b2 = 0;
        if (uu5Var.Y(i4 & 1, (i4 & 9363) != 9362)) {
            str2 = str;
            ul8.f(z, null, qr4.f(ayc.o0(200, 0, null, 6), 0.0f, 2).a(qr4.h(null, 0.9f, 5)), qr4.g(ayc.o0(150, 0, null, 6), 0.0f, 2).a(qr4.i(null, 0.9f, 5)), null, ul8.N(-525345632, new cv4(b2, i2, et5Var, str2), uu5Var), uu5Var, 1572870 | (i4 & 112), 18);
        } else {
            str2 = str;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rt0(i2, i3, et5Var, str2, z);
        }
    }

    public static void G(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = f97.a;
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = djb.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static final an4 H(gt5 gt5Var, Object obj) {
        if (gt5Var != null) {
            return new an4((byte) 1, gt5Var, obj);
        }
        return null;
    }

    public static final zj4 I(Exception exc) {
        return ((exc instanceof h60) && ((h60) exc).q.q == 4) ? xj4.a : new wj4(exc.getClass().getSimpleName());
    }

    public static void J(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            vbd.t("Unable to create parent directories of ", file);
        }
    }

    public static final ck5 K(lk5 lk5Var, int i2, eh7 eh7Var) {
        ck5 ck5Var;
        xj5 xj5VarV1 = lk5Var.v1();
        ck5 ck5Var2 = xj5VarV1.h;
        ck5 ck5Var3 = xj5VarV1.i;
        if (i2 == 1) {
            return xj5VarV1.b;
        }
        if (i2 == 2) {
            return xj5VarV1.c;
        }
        if (i2 == 5) {
            return xj5VarV1.d;
        }
        if (i2 == 6) {
            return xj5VarV1.e;
        }
        if (i2 == 3) {
            int iOrdinal = eh7Var.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    qp3.c();
                    return null;
                }
                ck5Var2 = ck5Var3;
            }
            ck5Var = ck5Var2 != ck5.b ? ck5Var2 : null;
            return ck5Var == null ? xj5VarV1.f : ck5Var;
        }
        if (i2 == 4) {
            int iOrdinal2 = eh7Var.ordinal();
            if (iOrdinal2 == 0) {
                ck5Var2 = ck5Var3;
            } else if (iOrdinal2 != 1) {
                qp3.c();
                return null;
            }
            ck5Var = ck5Var2 != ck5.b ? ck5Var2 : null;
            return ck5Var == null ? xj5VarV1.g : ck5Var;
        }
        if (i2 != 7 && i2 != 8) {
            ds.r("invalid FocusDirection");
            return null;
        }
        by1 by1Var = new by1(i2);
        uj5 uj5Var = (uj5) ((gt) rn3.T(lk5Var)).getFocusOwner();
        lk5 lk5VarG = uj5Var.g();
        if (i2 == 7) {
            xj5VarV1.j.j(by1Var);
        } else {
            xj5VarV1.k.j(by1Var);
        }
        if (by1Var.b) {
            return ck5.c;
        }
        return lk5VarG != uj5Var.g() ? ck5.d : ck5.b;
    }

    public static ev6 L(String str) {
        if (str != null) {
            List listL1 = xcg.l1(str, new char[]{','}, 6);
            ArrayList arrayList = new ArrayList(rl2.t0(listL1, 10));
            Iterator it = listL1.iterator();
            while (it.hasNext()) {
                Float fQ0 = ddg.q0((String) it.next());
                if (fQ0 != null) {
                    arrayList.add(fQ0);
                }
            }
            if (arrayList.size() == 3) {
                if (!arrayList.isEmpty()) {
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        float fFloatValue = ((Number) obj).floatValue();
                        if (Float.isNaN(fFloatValue) || Float.isInfinite(fFloatValue)) {
                        }
                    }
                }
                return new ev6(((Number) arrayList.get(0)).floatValue() + 0.0f, ((Number) arrayList.get(1)).floatValue() + 0.0f, zsk.t(((Number) arrayList.get(2)).floatValue(), 1.0f, 4.0f));
            }
        }
        return ev6.d;
    }

    public static final lk5 M(lk5 lk5Var) {
        lk5 lk5VarG = ((uj5) ((gt) rn3.T(lk5Var)).getFocusOwner()).g();
        if (lk5VarG == null || !lk5VarG.F) {
            return null;
        }
        return lk5VarG;
    }

    public static final b1d N(lk5 lk5Var) {
        gca gcaVar;
        if (lk5Var.F && (gcaVar = lk5Var.z) != null) {
            dh7 dh7VarT = i53.t(gcaVar);
            if (!dh7VarT.w()) {
                dh7VarT = null;
            }
            if (dh7VarT != null) {
                return lk5Var.w1(dh7VarT);
            }
        }
        return b1d.e;
    }

    public static final Boolean O(lk5 lk5Var, int i2, eh7 eh7Var, b1d b1dVar, sm4 sm4Var) {
        aca acaVar;
        boolean Z;
        if (i2 == 1) {
            Z = xg7.m0(lk5Var, sm4Var);
        } else {
            Object obj = null;
            if (i2 != 2) {
                int i3 = 3;
                if (i2 == 3 || i2 == 4 || i2 == 5 || i2 == 6) {
                    return sqh.L(i2, sm4Var, lk5Var, b1dVar);
                }
                if (i2 == 7) {
                    int iOrdinal = eh7Var.ordinal();
                    if (iOrdinal == 0) {
                        i3 = 4;
                    } else if (iOrdinal != 1) {
                        qp3.c();
                        return null;
                    }
                    lk5 lk5VarM = M(lk5Var);
                    if (lk5VarM != null) {
                        return sqh.L(i3, sm4Var, lk5VarM, b1dVar);
                    }
                    return null;
                }
                if (i2 != 8) {
                    throw new IllegalStateException("Focus search invoked with invalid FocusDirection ".concat(fj5.c(i2)).toString());
                }
                lk5 lk5VarM2 = M(lk5Var);
                boolean zBooleanValue = false;
                if (lk5VarM2 != null) {
                    if (!lk5VarM2.q.F) {
                        j17.c("visitAncestors called on an unattached node");
                    }
                    rr9 rr9Var = lk5VarM2.q.w;
                    ci7 ci7VarS = rn3.S(lk5VarM2);
                    loop0: while (ci7VarS != null) {
                        if ((((rr9) ci7VarS.Y.g).v & 1024) != 0) {
                            while (rr9Var != null) {
                                if ((rr9Var.u & 1024) != 0) {
                                    rr9 rr9VarK = rr9Var;
                                    h4a h4aVar = null;
                                    while (rr9VarK != null) {
                                        if (rr9VarK instanceof lk5) {
                                            lk5 lk5Var2 = (lk5) rr9VarK;
                                            if (lk5Var2.v1().a) {
                                                obj = lk5Var2;
                                                break loop0;
                                            }
                                        } else if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                                            int i4 = 0;
                                            for (rr9 rr9Var2 = ((sz3) rr9VarK).H; rr9Var2 != null; rr9Var2 = rr9Var2.x) {
                                                if ((rr9Var2.u & 1024) != 0) {
                                                    i4++;
                                                    if (i4 == 1) {
                                                        rr9VarK = rr9Var2;
                                                    } else {
                                                        if (h4aVar == null) {
                                                            h4aVar = new h4a(0, new rr9[16]);
                                                        }
                                                        if (rr9VarK != null) {
                                                            h4aVar.b(rr9VarK);
                                                            rr9VarK = null;
                                                        }
                                                        h4aVar.b(rr9Var2);
                                                    }
                                                }
                                            }
                                            if (i4 != 1) {
                                            }
                                        }
                                        rr9VarK = rn3.K(h4aVar);
                                    }
                                }
                                rr9Var = rr9Var.w;
                            }
                        }
                        ci7VarS = ci7VarS.v();
                        rr9Var = (ci7VarS == null || (acaVar = ci7VarS.Y) == null) ? null : (oxg) acaVar.f;
                    }
                }
                if (obj != null && obj != lk5Var) {
                    zBooleanValue = ((Boolean) sm4Var.j(obj)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            }
            if (i2 != 2) {
                ds.r("This function should only be used for 1-D focus search");
                return null;
            }
            Z = xg7.Z(lk5Var, sm4Var);
        }
        return Boolean.valueOf(Z);
    }

    public static final lk5 P(lk5 lk5Var) {
        boolean z = lk5Var.q.F;
        if (z) {
            if (!z) {
                j17.c("visitChildren called on an unattached node");
            }
            h4a h4aVar = new h4a(0, new rr9[16]);
            rr9 rr9Var = lk5Var.q;
            rr9 rr9Var2 = rr9Var.x;
            if (rr9Var2 == null) {
                rn3.p(h4aVar, rr9Var);
            } else {
                h4aVar.b(rr9Var2);
            }
            while (true) {
                int i2 = h4aVar.u;
                if (i2 == 0) {
                    break;
                }
                rr9 rr9VarK = (rr9) h4aVar.m(i2 - 1);
                if ((rr9VarK.v & 1024) == 0) {
                    rn3.p(h4aVar, rr9VarK);
                } else {
                    while (rr9VarK != null) {
                        if ((rr9VarK.u & 1024) != 0) {
                            h4a h4aVar2 = null;
                            while (rr9VarK != null) {
                                if (rr9VarK instanceof lk5) {
                                    lk5 lk5Var2 = (lk5) rr9VarK;
                                    if (lk5Var2.q.F) {
                                        int iOrdinal = lk5Var2.y1().ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            return lk5Var2;
                                        }
                                        if (iOrdinal != 3) {
                                            qp3.c();
                                            return null;
                                        }
                                    }
                                } else if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
                                    int i3 = 0;
                                    for (rr9 rr9Var3 = ((sz3) rr9VarK).H; rr9Var3 != null; rr9Var3 = rr9Var3.x) {
                                        if ((rr9Var3.u & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                rr9VarK = rr9Var3;
                                            } else {
                                                if (h4aVar2 == null) {
                                                    h4aVar2 = new h4a(0, new rr9[16]);
                                                }
                                                if (rr9VarK != null) {
                                                    h4aVar2.b(rr9VarK);
                                                    rr9VarK = null;
                                                }
                                                h4aVar2.b(rr9Var3);
                                            }
                                        }
                                    }
                                    if (i3 != 1) {
                                    }
                                }
                                rr9VarK = rn3.K(h4aVar2);
                            }
                            break;
                        }
                        rr9VarK = rr9VarK.x;
                    }
                }
            }
        }
        return null;
    }

    public static at6 Q() {
        return at6.a;
    }

    public static final jw6 R() {
        jw6 jw6Var = c;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.ExpandMore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(16.59f, 8.59f));
        arrayList.add(new w6b(12.0f, 13.17f));
        arrayList.add(new w6b(7.41f, 8.59f));
        arrayList.add(new w6b(6.0f, 10.0f));
        arrayList.add(new e7b(6.0f, 6.0f));
        arrayList.add(new e7b(6.0f, -6.0f));
        arrayList.add(t6b.c);
        iw6.a(iw6Var, arrayList, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        c = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 S() {
        jw6 jw6Var = e;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Favorite", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(12.0f, 21.35f, -1.45f, -1.32f);
        q6bVarJ.d(5.4f, 15.36f, 2.0f, 12.28f, 2.0f, 8.5f);
        q6bVarJ.d(2.0f, 5.42f, 4.42f, 3.0f, 7.5f, 3.0f);
        q6bVarJ.e(1.74f, 0.0f, 3.41f, 0.81f, 4.5f, 2.09f);
        q6bVarJ.d(13.09f, 3.81f, 14.76f, 3.0f, 16.5f, 3.0f);
        q6bVarJ.d(19.58f, 3.0f, 22.0f, 5.42f, 22.0f, 8.5f);
        q6bVarJ.e(0.0f, 3.78f, -3.4f, 6.86f, -8.55f, 11.54f);
        q6bVarJ.h(12.0f, 21.35f);
        q6bVarJ.c();
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        e = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 T() {
        jw6 jw6Var = f;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.FormatQuote", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(18.62f, 18.0f);
        q6bVar.g(-5.24f);
        q6bVar.i(2.0f, -4.0f);
        q6bVar.h(13.0f, 14.0f);
        q6bVar.h(13.0f, 6.0f);
        q6bVar.g(8.0f);
        q6bVar.o(7.24f);
        tb2.y(q6bVar, 18.62f, 18.0f, 16.62f, 16.0f);
        q6bVar.g(0.76f);
        q6bVar.h(19.0f, 12.76f);
        q6bVar.h(19.0f, 8.0f);
        q6bVar.g(-4.0f);
        q6bVar.o(4.0f);
        q6bVar.g(3.62f);
        q6bVar.i(-2.0f, 4.0f);
        q6bVar.c();
        q6bVar.j(8.62f, 18.0f);
        q6bVar.h(3.38f, 18.0f);
        q6bVar.i(2.0f, -4.0f);
        q6bVar.h(3.0f, 14.0f);
        q6bVar.h(3.0f, 6.0f);
        q6bVar.g(8.0f);
        q6bVar.o(7.24f);
        tb2.y(q6bVar, 8.62f, 18.0f, 6.62f, 16.0f);
        q6bVar.g(0.76f);
        q6bVar.h(9.0f, 12.76f);
        q6bVar.h(9.0f, 8.0f);
        q6bVar.h(5.0f, 8.0f);
        q6bVar.o(4.0f);
        q6bVar.g(3.62f);
        q6bVar.i(-2.0f, 4.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        f = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 U() {
        jw6 jw6Var = g;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Group", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(16.0f, 11.0f);
        q6bVarI.e(1.66f, 0.0f, 2.99f, -1.34f, 2.99f, -3.0f);
        q6bVarI.l(17.66f, 5.0f, 16.0f, 5.0f);
        q6bVarI.e(-1.66f, 0.0f, -3.0f, 1.34f, -3.0f, 3.0f);
        q6bVarI.m(1.34f, 3.0f, 3.0f, 3.0f);
        q6bVarI.c();
        q6bVarI.j(8.0f, 11.0f);
        q6bVarI.e(1.66f, 0.0f, 2.99f, -1.34f, 2.99f, -3.0f);
        q6bVarI.l(9.66f, 5.0f, 8.0f, 5.0f);
        q6bVarI.d(6.34f, 5.0f, 5.0f, 6.34f, 5.0f, 8.0f);
        q6bVarI.m(1.34f, 3.0f, 3.0f, 3.0f);
        q6bVarI.c();
        q6bVarI.j(8.0f, 13.0f);
        q6bVarI.e(-2.33f, 0.0f, -7.0f, 1.17f, -7.0f, 3.5f);
        q6bVarI.h(1.0f, 19.0f);
        q6bVarI.g(14.0f);
        q6bVarI.o(-2.5f);
        q6bVarI.e(0.0f, -2.33f, -4.67f, -3.5f, -7.0f, -3.5f);
        q6bVarI.c();
        q6bVarI.j(16.0f, 13.0f);
        q6bVarI.e(-0.29f, 0.0f, -0.62f, 0.02f, -0.97f, 0.05f);
        q6bVarI.e(1.16f, 0.84f, 1.97f, 1.97f, 1.97f, 3.45f);
        q6bVarI.h(17.0f, 19.0f);
        q6bVarI.g(6.0f);
        q6bVarI.o(-2.5f);
        q6bVarI.e(0.0f, -2.33f, -4.67f, -3.5f, -7.0f, -3.5f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        g = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 V() {
        jw6 jw6Var = h;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.History", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(13.0f, 3.0f);
        q6bVarI.e(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
        q6bVarI.h(1.0f, 12.0f);
        q6bVarI.i(3.89f, 3.89f);
        q6bVarI.i(0.07f, 0.14f);
        q6bVarI.h(9.0f, 12.0f);
        q6bVarI.h(6.0f, 12.0f);
        q6bVarI.e(0.0f, -3.87f, 3.13f, -7.0f, 7.0f, -7.0f);
        q6bVarI.m(7.0f, 3.13f, 7.0f, 7.0f);
        q6bVarI.m(-3.13f, 7.0f, -7.0f, 7.0f);
        q6bVarI.e(-1.93f, 0.0f, -3.68f, -0.79f, -4.94f, -2.06f);
        q6bVarI.i(-1.42f, 1.42f);
        q6bVarI.d(8.27f, 19.99f, 10.51f, 21.0f, 13.0f, 21.0f);
        q6bVarI.e(4.97f, 0.0f, 9.0f, -4.03f, 9.0f, -9.0f);
        q6bVarI.m(-4.03f, -9.0f, -9.0f, -9.0f);
        q6bVarI.c();
        q6bVarI.j(12.0f, 8.0f);
        q6bVarI.o(5.0f);
        q6bVarI.i(4.25f, 2.52f);
        q6bVarI.i(0.77f, -1.28f);
        bvc.t(q6bVarI, -3.52f, -2.09f, 13.5f, 8.0f);
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        h = jw6VarB;
        return jw6VarB;
    }

    public static final long W(KeyEvent keyEvent) {
        return ((long) keyEvent.getKeyCode()) << 32;
    }

    public static final int X(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static sr9 Y(sr9 sr9Var, j96 j96Var, y76 y76Var) {
        sr9Var.getClass();
        y76Var.getClass();
        return e9e.s(sr9Var, g.J, j96Var, new hk1(y76Var));
    }

    public static final void Z(gj5 gj5Var) {
        qj5 qj5Var = ((uj5) ((gt) rn3.T(gj5Var)).getFocusOwner()).e;
        if (qj5Var.d.a(gj5Var)) {
            qj5Var.a();
        }
    }

    public static final void a(int i2, int i3, uu5 uu5Var, int i4) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1596085026);
        int i5 = i4 | (uu5Var2.e(i2) ? 4 : 2) | (uu5Var2.e(i3) ? 32 : 16);
        byte b2 = 0;
        if (uu5Var2.Y(i5 & 1, (i5 & 19) != 18)) {
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            boolean z = ((i5 & 112) == 32) | ((i5 & 14) == 4);
            Object objT = uu5Var2.T();
            if (z || objT == a13.a) {
                objT = new qm5(i3, i2, b2);
                uu5Var2.t0(objT);
            }
            r4c.b((et5) objT, ttf.p(pr9Var, 16.0f), 0L, 2.0f, 0L, 0, 0.0f, uu5Var2, 3120);
            r4h.b(ual.e0(R.string.followed_people_ages_loading, new Object[]{Integer.valueOf(i2), Integer.valueOf(i3)}, uu5Var2), null, 0L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.o, uu5Var, 0, 0, 131070);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xb(i2, i3, i4, (byte) 2);
        }
    }

    public static final boolean a0(KeyEvent keyEvent) {
        return keyEvent.isCtrlPressed();
    }

    public static final void b(final int i2, final int i3, final int i4, final boolean z, final et5 et5Var, final sr9 sr9Var, uu5 uu5Var, final int i5) {
        String strE0;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-103204182);
        int i6 = i5 | (uu5Var2.e(i2) ? 4 : 2) | (uu5Var2.e(i3) ? 32 : 16) | (uu5Var2.e(i4) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024) | (uu5Var2.i(et5Var) ? 16384 : 8192);
        if (uu5Var2.Y(i6 & 1, (74899 & i6) != 74898)) {
            xhd xhdVarA = uhd.a(jn4.g, xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9Var);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            if (z) {
                uu5Var2.i0(376872691);
                strE0 = ual.e0(R.string.episode_x_of_y, new Object[]{Integer.valueOf(i4), Integer.valueOf(i3)}, uu5Var2);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(376982679);
                strE0 = ual.e0(R.string.episode_fallback_title, new Object[]{Integer.valueOf(i4)}, uu5Var2);
                uu5Var2.r(false);
            }
            zk4 zk4Var = sl8.a;
            r4h.b(strE0, null, wl2.c(0.6f, ((pl8) uu5Var2.k(zk4Var)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var2, 0, 0, 131066);
            A(i3, i2, et5Var, ((pl8) uu5Var2.k(zk4Var)).a.a, wl2.c(0.3f, ((pl8) uu5Var2.k(zk4Var)).a.q), null, 0, 0.0f, 0.0f, 0.0f, 0.0f, uu5Var2, ((i6 >> 3) & 14) | ((i6 << 3) & 112) | ((i6 >> 6) & 896));
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(i2, i3, i4, z, et5Var, sr9Var, i5) { // from class: av4
                public final /* synthetic */ int q;
                public final /* synthetic */ int t;
                public final /* synthetic */ int u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ et5 w;
                public final /* synthetic */ sr9 x;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(196609);
                    gq4.b(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final boolean b0(lk5 lk5Var) {
        ci7 ci7Var;
        gca gcaVar;
        ci7 ci7Var2;
        gca gcaVar2 = lk5Var.z;
        if (gcaVar2 == null || (ci7Var = gcaVar2.M) == null || !ci7Var.K() || (gcaVar = lk5Var.z) == null || (ci7Var2 = gcaVar.M) == null || !ci7Var2.J()) {
            return false;
        }
        c0(lk5Var);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x009b  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x00da A[LOOP:0: B:43:0x00d4->B:45:0x00da, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fd  */
    public static final void c(String str, Double d2, Double d3, ut5 ut5Var, uu5 uu5Var, int i2) {
        double dDoubleValue;
        String str2;
        int i3;
        double dDoubleValue2;
        ArrayList arrayList;
        Iterator it;
        int i4;
        Object objT;
        str.getClass();
        ut5Var.getClass();
        uu5Var.k0(-89460036);
        int i5 = i2 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(d2) ? 32 : 16) | (uu5Var.g(d3) ? 256 : 128) | (uu5Var.i(ut5Var) ? 2048 : 1024);
        if (uu5Var.Y(i5 & 1, (i5 & 1171) != 1170)) {
            String strD0 = ual.d0(R.string.filter_preset_any, uu5Var);
            if (d2 == null) {
                if (d3 == null) {
                    str2 = strD0;
                    i3 = 0;
                } else {
                    dDoubleValue = 0.0d;
                }
                ti2 ti2Var = new ti2(0.0f, 10.0f);
                float fDoubleValue = (float) (d2 != null ? d2.doubleValue() : 0.0d);
                if (d3 != null) {
                    dDoubleValue2 = d3.doubleValue();
                } else {
                    dDoubleValue2 = 10.0d;
                }
                float f2 = (float) dDoubleValue2;
                List listO = bn1.O(Integer.valueOf(i3), 5, Integer.valueOf(ul8.R(10.0f)));
                String str3 = str2;
                arrayList = new ArrayList(rl2.t0(listO, 10));
                it = listO.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(((Number) it.next()).intValue()));
                }
                if ((i5 & 7168) == 2048) {
                    i4 = 1;
                } else {
                    i4 = i3;
                }
                objT = uu5Var.T();
                if (i4 == 0 || objT == a13.a) {
                    objT = new jf2(ut5Var, (byte) 3);
                    uu5Var.t0(objT);
                }
                in4.j(str, str3, ti2Var, fDoubleValue, f2, arrayList, (ut5) objT, null, uu5Var, i5 & 14);
            } else {
                dDoubleValue = d2.doubleValue();
            }
            str2 = dDoubleValue + "–" + (d3 != null ? d3.doubleValue() : 10.0d);
            i3 = 0;
            ti2 ti2Var2 = new ti2(0.0f, 10.0f);
            float fDoubleValue2 = (float) (d2 != null ? d2.doubleValue() : 0.0d);
            if (d3 != null) {
                dDoubleValue2 = d3.doubleValue();
            } else {
                dDoubleValue2 = 10.0d;
            }
            float f3 = (float) dDoubleValue2;
            List listO2 = bn1.O(Integer.valueOf(i3), 5, Integer.valueOf(ul8.R(10.0f)));
            String str4 = str2;
            arrayList = new ArrayList(rl2.t0(listO2, 10));
            it = listO2.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((Number) it.next()).intValue()));
            }
            if ((i5 & 7168) == 2048) {
                i4 = 1;
            } else {
                i4 = i3;
            }
            objT = uu5Var.T();
            if (i4 == 0) {
                objT = new jf2(ut5Var, (byte) 3);
                uu5Var.t0(objT);
            } else {
                objT = new jf2(ut5Var, (byte) 3);
                uu5Var.t0(objT);
            }
            in4.j(str, str4, ti2Var2, fDoubleValue2, f3, arrayList, (ut5) objT, null, uu5Var, i5 & 14);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uc5(str, d2, d3, ut5Var, i2, (byte) 0);
        }
    }

    public static final void c0(lk5 lk5Var) {
        ci7 ci7Var;
        gt gtVar;
        gca gcaVar = lk5Var.z;
        if (gcaVar == null || (ci7Var = gcaVar.M) == null || (gtVar = ci7Var.G) == null) {
            return;
        }
        h4a h4aVar = ((uj5) gtVar.getFocusOwner()).c;
        if (h4aVar.u != 0) {
            b27 b27Var = (b27) gtVar.getRoot().Y.d;
            gca gcaVar2 = lk5Var.z;
            if (gcaVar2 == null || !gcaVar2.q1().F) {
                return;
            }
            b27Var.W(gcaVar2, false);
            if (h4aVar.u > 0) {
                throw lra.k(h4aVar.q[0]);
            }
        }
    }

    public static final void d(zfh zfhVar, boolean z, et5 et5Var, gt5 gt5Var, et5 et5Var2, gt5 gt5Var2, uu5 uu5Var, int i2) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1059551533);
        int i3 = i2 | (uu5Var2.i(zfhVar) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128) | (uu5Var2.i(gt5Var) ? 2048 : 1024) | (uu5Var2.i(et5Var2) ? 16384 : 8192) | (uu5Var2.i(gt5Var2) ? 131072 : 65536);
        byte b2 = 1;
        if (uu5Var2.Y(i3 & 1, (74899 & i3) != 74898)) {
            boolean z2 = (i3 & 896) == 256;
            Object objT = uu5Var2.T();
            if (z2 || objT == a13.a) {
                objT = new dk1(et5Var, null, b2);
                uu5Var2.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var2, woi.a);
            List listF1 = mp4.q;
            if (zfhVar != null) {
                List list = zfhVar.a;
                if (list == null) {
                    list = listF1;
                }
                List list2 = zfhVar.b;
                if (list2 != null) {
                    listF1 = list2;
                }
                listF1 = ql2.f1(list, listF1);
            }
            List list3 = listF1;
            if (!list3.isEmpty() || z) {
                uu5Var2.i0(1385559130);
                pr9 pr9Var = pr9.q;
                ayc.k(uu5Var2, ttf.h(pr9Var, 16.0f));
                jz1.l(null, 0.0f, wl2.c(0.1f, ((pl8) uu5Var2.k(sl8.a)).a.q), uu5Var, 0, 3);
                sr9 sr9VarJ = qt.J(pr9Var, new zz2((byte) 24));
                int i4 = i3 & 112;
                int i5 = i3 << 3;
                uu5Var2 = uu5Var;
                z6e.F(list3, z, sr9VarJ, 0, gt5Var, et5Var2, gt5Var2, uu5Var2, i4 | (57344 & i5) | (458752 & i5) | (i5 & 3670016), 8);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1386261621);
                uu5Var2.r(false);
            }
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ag(zfhVar, z, et5Var, gt5Var, et5Var2, gt5Var2, i2);
        }
    }

    public static final boolean d0(KeyEvent keyEvent) {
        return keyEvent.isShiftPressed();
    }

    public static final void e(final zwh zwhVar, final Double d2, final boolean z, final String str, final int i2, final et5 et5Var, final an4 an4Var, final et5 et5Var2, final et5 et5Var3, final an4 an4Var2, final boolean z2, final an4 an4Var3, final boolean z3, final an4 an4Var4, final boolean z4, final an4 an4Var5, final an4 an4Var6, final boolean z5, final an4 an4Var7, final et5 et5Var4, final gt5 gt5Var, final boolean z6, final boolean z7, final boolean z8, final wt5 wt5Var, zfh zfhVar, final boolean z9, final an4 an4Var8, final et5 et5Var5, final gt5 gt5Var2, final gt5 gt5Var3, final wv0 wv0Var, final boolean z10, final boolean z11, final kpi kpiVar, uu5 uu5Var, final int i3) {
        zfh zfhVar2;
        uu5 uu5Var2;
        boolean z12;
        int i4;
        pr9 pr9Var;
        List list;
        String str2;
        int i5 = zwhVar.b;
        et5Var.getClass();
        uu5Var.k0(604781849);
        int i6 = i3 | (uu5Var.i(zwhVar) ? 4 : 2) | (uu5Var.g(d2) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.g(str) ? 2048 : 1024) | (uu5Var.e(i2) ? 16384 : 8192) | (uu5Var.i(et5Var) ? 131072 : 65536) | (uu5Var.i(an4Var) ? 1048576 : 524288) | (uu5Var.i(et5Var2) ? 8388608 : 4194304) | (uu5Var.i(et5Var3) ? 67108864 : 33554432) | (uu5Var.i(an4Var2) ? 536870912 : 268435456);
        int i7 = (uu5Var.h(z2) ? 4 : 2) | (uu5Var.i(an4Var3) ? 32 : 16) | (uu5Var.h(z3) ? 256 : 128) | (uu5Var.i(an4Var4) ? 2048 : 1024) | (uu5Var.h(z4) ? 16384 : 8192) | (uu5Var.i(an4Var5) ? 131072 : 65536) | (uu5Var.i(an4Var6) ? 1048576 : 524288) | (uu5Var.h(z5) ? 8388608 : 4194304) | (uu5Var.i(an4Var7) ? 67108864 : 33554432) | (uu5Var.i(et5Var4) ? 536870912 : 268435456);
        int i8 = (uu5Var.i(gt5Var) ? 4 : 2) | (uu5Var.h(z6) ? 32 : 16) | (uu5Var.h(z7) ? 256 : 128) | (uu5Var.h(z8) ? 2048 : 1024) | (uu5Var.g(wt5Var) ? 16384 : 8192) | (uu5Var.i(zfhVar) ? 131072 : 65536) | (uu5Var.h(z9) ? 1048576 : 524288) | (uu5Var.i(an4Var8) ? 8388608 : 4194304) | (uu5Var.i(et5Var5) ? 67108864 : 33554432) | (uu5Var.i(gt5Var2) ? 536870912 : 268435456);
        int i9 = (uu5Var.i(gt5Var3) ? 4 : 2) | (uu5Var.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 32 : 16) | (uu5Var.h(z10) ? 256 : 128) | (uu5Var.h(z11) ? 2048 : 1024) | (uu5Var.g(kpiVar) ? 16384 : 8192);
        if (uu5Var.Y(i6 & 1, ((i6 & 306783379) == 306783378 && (i7 & 306783379) == 306783378 && (i8 & 306783379) == 306783378 && (i9 & 9363) == 9362) ? false : true)) {
            boolean z13 = (i8 & 29360128) == 8388608;
            Object objT = uu5Var.T();
            ja3 ja3Var = null;
            if (z13 || objT == a13.a) {
                objT = new tf1(an4Var8, ja3Var, (byte) 8);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, woi.a);
            a3g a3gVar = (a3g) uu5Var.k(zc8.a);
            boolean z14 = a3gVar.a && !z;
            boolean z15 = a3gVar.b && !z;
            boolean z16 = a3gVar.c && !z;
            boolean z17 = a3gVar.d && !z;
            bzh bzhVar = zwhVar.r;
            String strConcat = (bzhVar == null || (list = bzhVar.g) == null || (str2 = (String) ql2.M0(list)) == null) ? null : "https://".concat(str2);
            lqd lqdVarA0 = bf3.a0(uu5Var);
            float f2 = (((Configuration) uu5Var.k(st.a)).screenHeightDp * 0.7f) + 0.0f;
            pr9 pr9Var2 = pr9.q;
            String str3 = strConcat;
            sr9 sr9VarC0 = bf3.c0(ttf.j(ttf.f(pr9Var2, 1.0f), 0.0f, f2, 1), lqdVarA0, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarC0);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            String str4 = zwhVar.d;
            zk4 zk4Var = pf9.a;
            j(str3, str4, z, d2, z3, ((of9) uu5Var.k(zk4Var)).l.containsKey(String.valueOf(zwhVar.f.a)), bjb.C(i5, "E"), z16, et5Var4, uu5Var, (i6 & 896) | ((i6 << 6) & 7168) | ((i7 << 6) & 57344) | ((i7 >> 3) & 234881024), 0);
            ayc.k(uu5Var, ttf.h(pr9Var2, 16.0f));
            String strE0 = zwhVar.d;
            if (strE0 == null) {
                uu5Var.i0(1524622254);
                strE0 = ual.e0(R.string.episode_fallback_title, new Object[]{Integer.valueOf(i5)}, uu5Var);
                z12 = false;
            } else {
                z12 = false;
                uu5Var.i0(1524621727);
            }
            uu5Var.r(z12);
            t5h t5hVar = akd.o(uu5Var).g;
            po5 po5Var = po5.A;
            a7e.j0(strE0, z14, null, t5h.a(t5hVar, 0L, 0L, po5Var, null, 0L, null, 0L, null, null, 0, 16777211), akd.n(uu5Var).q, 2, 2, uu5Var, 1769472, 4);
            ayc.k(uu5Var, ttf.h(pr9Var2, 10.0f));
            h(zwhVar.i, zwhVar.j, zwhVar.h, zwhVar.l, wv0Var, null, z17, uu5Var, (i9 << 9) & 57344, 32);
            ayc.k(uu5Var, ttf.h(pr9Var2, 16.0f));
            et5 et5Var6 = z11 ? et5Var2 : null;
            Integer num = zwhVar.k;
            boolean zContainsKey = ((of9) uu5Var.k(zk4Var)).l.containsKey(String.valueOf(zwhVar.f.a));
            int i10 = i6 >> 9;
            int i11 = ((i6 >> 6) & 14) | (i6 & 112) | (i10 & 896) | (i10 & 7168) | (i10 & 458752) | (i10 & 3670016) | ((i7 << 21) & 29360128);
            int i12 = i7 << 18;
            int i13 = i11 | (i12 & 234881024) | (i12 & 1879048192);
            int i14 = ((i7 >> 18) & 126) | ((i7 >> 15) & 7168);
            int i15 = i7 << 3;
            boolean z18 = z12;
            m20.e(z, d2, et5Var, an4Var, et5Var6, et5Var3, an4Var2, z2, z3, an4Var4, an4Var6, z5, num, an4Var7, zContainsKey, z4, an4Var5, null, uu5Var, i13, i14 | (i15 & 458752) | (i15 & 3670016), 393216);
            uu5 uu5Var3 = uu5Var;
            if (kpiVar == null) {
                uu5Var3.i0(20339522);
            } else {
                uu5Var3.i0(20339523);
                jpi.c(kpiVar, null, 0.0f, uu5Var, 384, 2);
                uu5Var3 = uu5Var;
            }
            uu5Var3.r(z18);
            if (gt5Var != null) {
                uu5Var3.i0(20431562);
                i4 = i8;
                k2a.l((ypa) gt5Var.j(Integer.valueOf(i5)), z6, z7, (wt5Var == null || !z8) ? null : wt5Var, null, 12.0f, uu5Var, (i8 & 112) | 196608 | (i4 & 896), 16);
                uu5Var3 = uu5Var;
                uu5Var3.r(z18);
            } else {
                i4 = i8;
                uu5Var3.i0(20747731);
                uu5Var3.r(z18);
            }
            ul8.f((z10 && str != null && z) ? true : z18 ? 1 : 0, null, qr4.f(ayc.o0(200, z18 ? 1 : 0, null, 6), 0.0f, 2).a(qr4.h(null, 0.9f, 5)), qr4.g(ayc.o0(150, z18 ? 1 : 0, null, 6), 0.0f, 2).a(qr4.i(null, 0.9f, 5)), null, ul8.N(-505249945, new cv4((byte) 1, i2, an4Var3, str), uu5Var3), uu5Var, 1572870, 18);
            uu5Var2 = uu5Var;
            ayc.k(uu5Var2, ttf.h(pr9Var2, 16.0f));
            String str5 = zwhVar.g;
            String str6 = (str5 == null || str5.length() <= 0) ? null : str5;
            if (str6 == null) {
                uu5Var2.i0(21754052);
                uu5Var2.r(z18);
                pr9Var = pr9Var2;
            } else {
                uu5Var2.i0(21754053);
                jz1.l(null, 0.0f, wl2.c(0.1f, akd.n(uu5Var2).q), uu5Var2, 0, 3);
                pr9Var = pr9Var2;
                r4h.b(fk2.l(16.0f, R.string.overview, uu5Var2, uu5Var2, pr9Var2), null, akd.n(uu5Var2).q, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).i, uu5Var, 1572864, 0, 131002);
                ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
                a7e.j0(str6, z15, null, akd.o(uu5Var).k, wl2.c(0.8f, akd.n(uu5Var).q), 0, 0, uu5Var, 0, 100);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            List listF1 = mp4.q;
            zfhVar2 = zfhVar;
            if (zfhVar2 != null) {
                List list2 = zfhVar2.a;
                if (list2 == null) {
                    list2 = listF1;
                }
                List list3 = zfhVar2.b;
                if (list3 != null) {
                    listF1 = list3;
                }
                listF1 = ql2.f1(list2, listF1);
            }
            List list4 = listF1;
            if (z9 || !list4.isEmpty()) {
                bvc.p(16.0f, 22710682, uu5Var2, uu5Var2, pr9Var);
                jz1.l(null, 0.0f, wl2.c(0.1f, akd.n(uu5Var2).q), uu5Var2, 0, 3);
                int i16 = i4 >> 15;
                z6e.F(list4, z9, qt.J(pr9Var, new zz2((byte) 24)), 10, gt5Var2, et5Var5, gt5Var3, uu5Var, (i16 & 112) | 3072 | (i16 & 57344) | ((i4 >> 9) & 458752) | ((i9 << 18) & 3670016), 0);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(23349747);
                uu5Var2.r(false);
            }
            bvc.s(pr9Var, 24.0f, uu5Var2, true);
        } else {
            zfhVar2 = zfhVar;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final zfh zfhVar3 = zfhVar2;
            f0dVarW.d = new ut5(d2, z, str, i2, et5Var, an4Var, et5Var2, et5Var3, an4Var2, z2, an4Var3, z3, an4Var4, z4, an4Var5, an4Var6, z5, an4Var7, et5Var4, gt5Var, z6, z7, z8, wt5Var, zfhVar3, z9, an4Var8, et5Var5, gt5Var2, gt5Var3, wv0Var, z10, z11, kpiVar, i3) { // from class: hv4
                public final /* synthetic */ et5 A;
                public final /* synthetic */ an4 B;
                public final /* synthetic */ boolean C;
                public final /* synthetic */ an4 D;
                public final /* synthetic */ boolean E;
                public final /* synthetic */ an4 F;
                public final /* synthetic */ boolean G;
                public final /* synthetic */ an4 H;
                public final /* synthetic */ an4 I;
                public final /* synthetic */ boolean J;
                public final /* synthetic */ an4 K;
                public final /* synthetic */ et5 L;
                public final /* synthetic */ gt5 M;
                public final /* synthetic */ boolean N;
                public final /* synthetic */ boolean O;
                public final /* synthetic */ boolean P;
                public final /* synthetic */ wt5 Q;
                public final /* synthetic */ zfh R;
                public final /* synthetic */ boolean S;
                public final /* synthetic */ an4 T;
                public final /* synthetic */ et5 U;
                public final /* synthetic */ gt5 V;
                public final /* synthetic */ gt5 W;
                public final /* synthetic */ wv0 X;
                public final /* synthetic */ boolean Y;
                public final /* synthetic */ boolean Z;
                public final /* synthetic */ kpi a0;
                public final /* synthetic */ Double t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ String v;
                public final /* synthetic */ int w;
                public final /* synthetic */ et5 x;
                public final /* synthetic */ an4 y;
                public final /* synthetic */ et5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    gq4.e(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void e0(int i2) {
        throw new ua7(zsk.G("Json input is too nested and may be impossible to parse without stack overflow.", -1, null, tb2.k(i2, "Current nesting limit is ", ". To adjust it, use 'maxNestingDepth' in 'Json {}' builder."), null));
    }

    public static final void f(final v2 v2Var, final int i2, final Map map, final Map map2, final Map map3, final Map map4, final et5 et5Var, final ut5 ut5Var, final ut5 ut5Var2, final gt5 gt5Var, final gt5 gt5Var2, gt5 gt5Var3, final gt5 gt5Var4, final boolean z, final Integer num, final gt5 gt5Var5, final Map map5, final gt5 gt5Var6, Set set, Set set2, gt5 gt5Var7, final gt5 gt5Var8, final gt5 gt5Var9, ut5 ut5Var3, final d92 d92Var, gt5 gt5Var10, boolean z2, boolean z3, boolean z4, wt5 wt5Var, final tdb tdbVar, final deb debVar, final gt5 gt5Var11, final ut5 ut5Var4, final ut5 ut5Var5, final gt5 gt5Var12, final wv0 wv0Var, final boolean z5, final boolean z6, uu5 uu5Var, final int i3, final int i4, final int i5, final int i6) {
        gt5 gt5Var13;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        Map map6;
        Map map7;
        final Set set3;
        final Set set4;
        final gt5 gt5Var14;
        final ut5 ut5Var6;
        final boolean z7;
        final boolean z8;
        final boolean z9;
        final wt5 wt5Var2;
        gt5 gt5Var15;
        gt5 gt5Var16;
        final kpi kpiVar;
        jy1 jy1Var;
        final qx3 qx3Var;
        uu5 uu5Var2 = uu5Var;
        v2Var.getClass();
        map.getClass();
        map2.getClass();
        et5Var.getClass();
        ut5Var2.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        uu5Var2.k0(-1248192205);
        int i16 = i3 | (uu5Var2.i(v2Var) ? 4 : 2) | (uu5Var2.e(i2) ? 32 : 16) | (uu5Var2.g(map) ? 256 : 128) | (uu5Var2.g(map2) ? 2048 : 1024) | (uu5Var2.g(map3) ? 16384 : 8192) | (uu5Var2.g(map4) ? 131072 : 65536) | (uu5Var2.i(et5Var) ? 1048576 : 524288) | (uu5Var2.i(ut5Var) ? 8388608 : 4194304) | (uu5Var2.i(ut5Var2) ? 67108864 : 33554432) | (uu5Var2.i(gt5Var) ? 536870912 : 268435456);
        char c2 = uu5Var2.i(gt5Var2) ? (char) 4 : (char) 2;
        int i17 = i6 & 2048;
        if (i17 != 0) {
            i7 = c2 | '0';
            gt5Var13 = gt5Var3;
        } else {
            gt5Var13 = gt5Var3;
            i7 = c2 | (uu5Var2.i(gt5Var13) ? ' ' : (char) 16);
        }
        int i18 = i7 | (uu5Var2.i(gt5Var4) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024) | (uu5Var2.g(num) ? 16384 : 8192) | (uu5Var2.i(gt5Var5) ? 131072 : 65536) | (uu5Var2.g(map5) ? 1048576 : 524288) | (uu5Var2.i(gt5Var6) ? 8388608 : 4194304);
        int i19 = i6 & 262144;
        if (i19 != 0) {
            i8 = i18 | 100663296;
        } else {
            i8 = i18 | (uu5Var2.g(set) ? 67108864 : 33554432);
        }
        int i20 = i6 & 524288;
        if (i20 != 0) {
            i9 = i8 | 805306368;
        } else {
            i9 = i8 | (uu5Var2.g(set2) ? 536870912 : 268435456);
        }
        int i21 = i6 & 1048576;
        if (i21 != 0) {
            i10 = i4 | 6;
        } else {
            i10 = i4 | (uu5Var2.i(gt5Var7) ? 4 : 2);
        }
        int i22 = i10 | (uu5Var2.i(gt5Var8) ? 32 : 16) | (uu5Var2.i(gt5Var9) ? 256 : 128);
        int i23 = i6 & 8388608;
        if (i23 != 0) {
            i11 = i22 | 3072;
        } else {
            i11 = i22 | (uu5Var2.i(ut5Var3) ? 2048 : 1024);
        }
        int i24 = i11 | (uu5Var2.g(d92Var) ? 16384 : 8192);
        int i25 = i6 & 33554432;
        if (i25 != 0) {
            i12 = i24 | 196608;
        } else {
            i12 = i24 | (uu5Var2.i(gt5Var10) ? 131072 : 65536);
        }
        int i26 = i6 & 67108864;
        if (i26 != 0) {
            i13 = i12 | 1572864;
        } else {
            i13 = i12 | (uu5Var2.h(z2) ? 1048576 : 524288);
        }
        int i27 = i6 & 134217728;
        if (i27 != 0) {
            i14 = i13 | 12582912;
        } else {
            i14 = i13 | (uu5Var2.h(z3) ? 8388608 : 4194304);
        }
        int i28 = i6 & 268435456;
        if (i28 != 0) {
            i14 |= 100663296;
        } else if ((i4 & 100663296) == 0) {
            i14 |= uu5Var2.h(z4) ? 67108864 : 33554432;
        }
        int i29 = i6 & 536870912;
        if (i29 != 0) {
            i14 |= 805306368;
        } else if ((i4 & 805306368) == 0) {
            i14 |= (i4 & 1073741824) == 0 ? uu5Var2.g(wt5Var) : uu5Var2.i(wt5Var) ? 536870912 : 268435456;
        }
        if ((i5 & 6) == 0) {
            i15 = i5 | (uu5Var2.i(tdbVar) ? 4 : 2);
        } else {
            i15 = i5;
        }
        if ((i5 & 48) == 0) {
            i15 |= uu5Var2.g(debVar) ? 32 : 16;
        }
        int i30 = i15 | (uu5Var2.i(gt5Var11) ? 256 : 128) | (uu5Var2.i(ut5Var4) ? 2048 : 1024) | (uu5Var2.i(ut5Var5) ? 16384 : 8192);
        if ((i5 & 196608) == 0) {
            i30 |= uu5Var2.i(gt5Var12) ? 131072 : 65536;
        }
        if ((i5 & 1572864) == 0) {
            i30 |= uu5Var2.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 1048576 : 524288;
        }
        if ((i5 & 12582912) == 0) {
            i30 |= uu5Var2.h(z5) ? 8388608 : 4194304;
        }
        if ((i5 & 100663296) == 0) {
            i30 |= uu5Var2.h(z6) ? 67108864 : 33554432;
        }
        if (uu5Var2.Y(i16 & 1, ((i16 & 306783379) == 306783378 && (i9 & 306783379) == 306783378 && (i14 & 306783379) == 306783378 && (i30 & 38347923) == 38347922) ? false : true)) {
            ja3 ja3Var = null;
            final gt5 gt5Var17 = i17 != 0 ? null : gt5Var13;
            final Set set5 = i19 != 0 ? tp4.q : set;
            final Set set6 = i20 != 0 ? null : set2;
            final gt5 gt5Var18 = i21 != 0 ? null : gt5Var7;
            final ut5 ut5Var7 = i23 != 0 ? null : ut5Var3;
            final gt5 gt5Var19 = i25 != 0 ? null : gt5Var10;
            final boolean z10 = i26 != 0 ? false : z2;
            final boolean z11 = i27 != 0 ? false : z3;
            final boolean z12 = i28 != 0 ? false : z4;
            final wt5 wt5Var3 = i29 != 0 ? null : wt5Var;
            int iB = v2Var.b() - 1;
            if (iB < 0) {
                iB = 0;
            }
            int iU = zsk.u(i2, 0, iB);
            boolean zI = uu5Var2.i(v2Var);
            Object objT = uu5Var2.T();
            jy1 jy1Var2 = a13.a;
            if (zI || objT == jy1Var2) {
                objT = new qi((Object) v2Var, (byte) 27);
                uu5Var2.t0(objT);
            }
            qx3 qx3VarB = w2b.b(iU, (et5) objT, uu5Var2, 0, 2);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var2) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT2);
            }
            final e4a e4aVar = (e4a) objT2;
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var2) {
                objT3 = tl8.B(null);
                uu5Var2.t0(objT3);
            }
            final e4a e4aVar2 = (e4a) objT3;
            z(qx3VarB, v2Var, i2, uu5Var2, (i16 << 3) & 1008);
            kpi kpiVarE = jpi.e(48, 1, uu5Var2, false);
            mpi mpiVar = (mpi) uu5Var2.k(jpi.a);
            boolean zG = uu5Var2.g(qx3VarB) | uu5Var2.i(mpiVar) | uu5Var2.g(kpiVarE);
            Object objT4 = uu5Var2.T();
            if (zG || objT4 == jy1Var2) {
                kpiVar = kpiVarE;
                xg3 xg3Var = new xg3(qx3VarB, mpiVar, kpiVar, ja3Var, (byte) 7);
                jy1Var = jy1Var2;
                objT4 = xg3Var;
                qx3Var = qx3VarB;
                uu5Var2.t0(objT4);
            } else {
                qx3Var = qx3VarB;
                jy1Var = jy1Var2;
                kpiVar = kpiVarE;
            }
            jn4.i(qx3Var, mpiVar, (ut5) objT4, uu5Var2);
            jy1 jy1Var3 = jy1Var;
            vt5 vt5Var = new vt5() { // from class: jv4
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    boolean z13;
                    uu5 uu5Var3 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((do2) obj).getClass();
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        pr9 pr9Var = pr9.q;
                        sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, 0);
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
                        tl8.P(akd.y, uu5Var3, bo2VarA);
                        tl8.P(akd.x, uu5Var3, scbVarM);
                        tl8.P(akd.z, uu5Var3, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var3);
                        tl8.P(akd.w, uu5Var3, sr9VarF0);
                        final qx3 qx3Var2 = qx3Var;
                        int iH = ((c4b) qx3Var2.e.u).h();
                        final v2 v2Var2 = v2Var;
                        zwh zwhVar = (zwh) ql2.N0(iH, v2Var2);
                        if (zwhVar == null) {
                            zwhVar = (zwh) ql2.T0(v2Var2);
                        }
                        boolean zG2 = uu5Var3.g(v2Var2);
                        Object objT5 = uu5Var3.T();
                        jy1 jy1Var4 = a13.a;
                        if (zG2 || objT5 == jy1Var4) {
                            if (!v2Var2.isEmpty()) {
                                Iterator<E> it = v2Var2.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        z13 = true;
                                        break;
                                    }
                                    if (((zwh) it.next()).b > v2Var2.b()) {
                                        z13 = false;
                                        break;
                                    }
                                }
                            } else {
                                z13 = true;
                                break;
                            }
                            objT5 = Boolean.valueOf(z13);
                            uu5Var3.t0(objT5);
                        }
                        boolean zBooleanValue = ((Boolean) objT5).booleanValue();
                        if (zwhVar != null) {
                            uu5Var3.i0(-972742912);
                            int iH2 = ((c4b) qx3Var2.e.u).h();
                            v2 v2Var3 = v2Var2;
                            int size = v2Var3.size() - 1;
                            if (iH2 > size) {
                                iH2 = size;
                            }
                            int iB2 = v2Var3.b();
                            int i31 = zwhVar.b;
                            boolean zG3 = uu5Var3.g(qx3Var2);
                            Object objT6 = uu5Var3.T();
                            if (zG3 || objT6 == jy1Var4) {
                                objT6 = new z34(qx3Var2, (byte) 1);
                                uu5Var3.t0(objT6);
                            }
                            gq4.b(iH2, iB2, i31, zBooleanValue, (et5) objT6, leg.H0(ttf.f(pr9Var, 1.0f), 20.0f, 0.0f, 2), uu5Var3, 196608);
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(-972208596);
                            uu5Var3.r(false);
                        }
                        ayc.k(uu5Var3, ttf.h(pr9Var, 12.0f));
                        Object objT7 = uu5Var3.T();
                        if (objT7 == jy1Var4) {
                            objT7 = new int[1];
                            uu5Var3.t0(objT7);
                        }
                        int[] iArr = (int[]) objT7;
                        sr9 sr9VarF2 = ttf.f(pr9Var, 1.0f);
                        boolean zI2 = uu5Var3.i(iArr);
                        Object objT8 = uu5Var3.T();
                        if (zI2 || objT8 == jy1Var4) {
                            objT8 = new t6((Object) iArr, (byte) 14);
                            uu5Var3.t0(objT8);
                        }
                        sr9 sr9VarJ = qt.J(sr9VarF2, (vt5) objT8);
                        s1b s1bVarL = leg.L(2, 20.0f);
                        qg1 qg1Var = xe8.D;
                        final wv0 wv0Var2 = wv0Var;
                        final d92 d92Var2 = d92Var;
                        final gt5 gt5Var20 = gt5Var17;
                        final gt5 gt5Var21 = gt5Var4;
                        final gt5 gt5Var22 = gt5Var5;
                        final gt5 gt5Var23 = gt5Var6;
                        final gt5 gt5Var24 = gt5Var18;
                        final gt5 gt5Var25 = gt5Var8;
                        final gt5 gt5Var26 = gt5Var9;
                        final gt5 gt5Var27 = gt5Var11;
                        final gt5 gt5Var28 = gt5Var2;
                        final gt5 gt5Var29 = gt5Var19;
                        final gt5 gt5Var30 = gt5Var12;
                        final ut5 ut5Var8 = ut5Var;
                        final ut5 ut5Var9 = ut5Var7;
                        final ut5 ut5Var10 = ut5Var4;
                        final ut5 ut5Var11 = ut5Var5;
                        final wt5 wt5Var4 = wt5Var3;
                        final e4a e4aVar3 = e4aVar2;
                        final e4a e4aVar4 = e4aVar;
                        final tdb tdbVar2 = tdbVar;
                        final deb debVar2 = debVar;
                        final kpi kpiVar2 = kpiVar;
                        final Integer num2 = num;
                        final Map map8 = map2;
                        final Map map9 = map;
                        final Map map10 = map3;
                        final Map map11 = map4;
                        final Map map12 = map5;
                        final Set set7 = set5;
                        final Set set8 = set6;
                        final boolean z14 = z;
                        final boolean z15 = z6;
                        final boolean z16 = z10;
                        final boolean z17 = z11;
                        final boolean z18 = z12;
                        final boolean z19 = z5;
                        e77.d(qx3Var2, sr9VarJ, s1bVarL, null, 1, 20.0f, qg1Var, null, false, null, null, null, null, null, ul8.N(1046235318, new wt5() { // from class: xu4
                            /* JADX WARN: Code duplicated, block: B:102:0x02a5  */
                            /* JADX WARN: Code duplicated, block: B:106:0x02bd  */
                            /* JADX WARN: Code duplicated, block: B:107:0x02c2  */
                            /* JADX WARN: Code duplicated, block: B:111:0x02d7  */
                            /* JADX WARN: Code duplicated, block: B:80:0x0212  */
                            /* JADX WARN: Code duplicated, block: B:81:0x021f  */
                            /* JADX WARN: Code duplicated, block: B:87:0x0233  */
                            /* JADX WARN: Code duplicated, block: B:90:0x0243  */
                            /* JADX WARN: Code duplicated, block: B:91:0x0250  */
                            /* JADX WARN: Code duplicated, block: B:94:0x026c  */
                            /* JADX WARN: Code duplicated, block: B:98:0x0281  */
                            /* JADX WARN: Code duplicated, block: B:99:0x028d  */
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // defpackage.wt5
                            public final Object n(Object obj4, Object obj5, Object obj6, Object obj7) {
                                boolean z20;
                                et5 et5Var2;
                                boolean z21;
                                Object obj8;
                                et5 et5Var3;
                                Object obj9;
                                et5 et5Var4;
                                et5 et5Var5;
                                boolean z22;
                                tdb tdbVar3;
                                zfh zfhVar;
                                deb debVar3;
                                boolean z23;
                                final ut5 ut5Var12;
                                boolean zG4;
                                Object obj10;
                                boolean z24;
                                et5 et5Var6;
                                ut5 ut5Var13;
                                boolean zG5;
                                Object obj11;
                                gt5 gt5Var31;
                                kpi kpiVar3;
                                gt5 gt5Var32;
                                boolean zG6;
                                Object obj12;
                                Object obj13;
                                Integer num3;
                                int iIntValue2 = ((Integer) obj5).intValue();
                                uu5 uu5Var4 = (uu5) obj6;
                                int iIntValue3 = ((Integer) obj7).intValue();
                                ((l2b) obj4).getClass();
                                if ((iIntValue3 & 48) == 0) {
                                    iIntValue3 |= uu5Var4.e(iIntValue2) ? 32 : 16;
                                }
                                final byte b2 = 1;
                                boolean zY = uu5Var4.Y(iIntValue3 & 1, (iIntValue3 & 145) != 144);
                                woi woiVar = woi.a;
                                if (!zY) {
                                    uu5Var4.b0();
                                    return woiVar;
                                }
                                final zwh zwhVar2 = (zwh) ql2.N0(iIntValue2, v2Var2);
                                if (zwhVar2 == null) {
                                    return woiVar;
                                }
                                int i32 = zwhVar2.b;
                                boolean zI3 = e77.i(map8.get(Integer.valueOf(i32)), Boolean.TRUE);
                                boolean z25 = z14 && (num3 = num2) != null && num3.intValue() == i32;
                                Double d2 = (Double) map9.get(Integer.valueOf(i32));
                                String str = (String) map10.get(Integer.valueOf(i32));
                                Integer num4 = (Integer) map11.get(Integer.valueOf(i32));
                                int iIntValue4 = num4 != null ? num4.intValue() : 0;
                                an4 an4VarH = gq4.H(gt5Var20, Integer.valueOf(i32));
                                boolean z26 = z15;
                                jy1 jy1Var5 = a13.a;
                                if (z26) {
                                    uu5Var4.i0(-180499339);
                                    boolean zI4 = uu5Var4.i(zwhVar2);
                                    Object objT9 = uu5Var4.T();
                                    if (zI4 || objT9 == jy1Var5) {
                                        u01 u01Var = new u01((byte) 18, e4aVar3, zwhVar2, e4aVar4);
                                        uu5Var4.t0(u01Var);
                                        obj13 = u01Var;
                                    } else {
                                        obj13 = objT9;
                                    }
                                    et5Var2 = (et5) obj13;
                                    z20 = false;
                                    uu5Var4.r(false);
                                } else {
                                    zI3 = zI3;
                                    z20 = false;
                                    uu5Var4.i0(-180315912);
                                    uu5Var4.r(false);
                                    et5Var2 = null;
                                }
                                final ut5 ut5Var14 = ut5Var8;
                                final qx3 qx3Var3 = qx3Var2;
                                if (ut5Var14 == null) {
                                    uu5Var4.i0(-180199229);
                                    uu5Var4.r(z20);
                                    et5Var2 = et5Var2;
                                    et5Var3 = null;
                                } else {
                                    uu5Var4.i0(-180199228);
                                    boolean zG7 = uu5Var4.g(ut5Var14) | uu5Var4.i(zwhVar2) | uu5Var4.g(qx3Var3);
                                    Object objT10 = uu5Var4.T();
                                    if (zG7 || objT10 == jy1Var5) {
                                        z21 = false;
                                        final boolean z27 = false ? 1 : 0;
                                        et5 et5Var7 = new et5() { // from class: zu4
                                            @Override // defpackage.et5
                                            public final Object b() {
                                                byte b3 = z27;
                                                woi woiVar2 = woi.a;
                                                qx3 qx3Var4 = qx3Var3;
                                                zwh zwhVar3 = zwhVar2;
                                                ut5 ut5Var15 = ut5Var14;
                                                switch (b3) {
                                                    case 0:
                                                        ut5Var15.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                        break;
                                                    case 1:
                                                        ut5Var15.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                        break;
                                                    default:
                                                        ut5Var15.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                        break;
                                                }
                                                return woiVar2;
                                            }
                                        };
                                        uu5Var4.t0(et5Var7);
                                        obj8 = et5Var7;
                                    } else {
                                        z21 = false;
                                        obj8 = objT10;
                                    }
                                    et5Var3 = (et5) obj8;
                                    uu5Var4.r(z21);
                                }
                                an4 an4VarH2 = gq4.H(gt5Var21, Integer.valueOf(i32));
                                et5 et5Var8 = et5Var3;
                                an4 an4VarH3 = gq4.H(gt5Var22, String.valueOf(zwhVar2.f.a));
                                CharSequence charSequence = (CharSequence) map12.get(Integer.valueOf(i32));
                                boolean z28 = ((charSequence == null || xcg.X0(charSequence)) ? b2 : (char) 0) ^ 1;
                                an4 an4VarH4 = gq4.H(gt5Var23, Integer.valueOf(i32));
                                boolean zContains = set7.contains(Integer.valueOf(i32));
                                Set set9 = set8;
                                an4 an4VarH5 = gq4.H((set9 == null || set9.contains(Integer.valueOf(i32))) ? gt5Var24 : null, Integer.valueOf(i32));
                                an4 an4VarH6 = gq4.H(gt5Var25, Integer.valueOf(i32));
                                an4 an4VarH7 = gq4.H(gt5Var26, zwhVar2);
                                final ut5 ut5Var15 = ut5Var9;
                                if (ut5Var15 == null) {
                                    uu5Var4.i0(-179279273);
                                    uu5Var4.r(false);
                                    an4VarH7 = an4VarH7;
                                    et5Var4 = null;
                                } else {
                                    uu5Var4.i0(-179279272);
                                    boolean zG8 = uu5Var4.g(ut5Var15) | uu5Var4.i(zwhVar2) | uu5Var4.g(qx3Var3);
                                    Object objT11 = uu5Var4.T();
                                    if (zG8 || objT11 == jy1Var5) {
                                        et5 et5Var9 = new et5() { // from class: zu4
                                            @Override // defpackage.et5
                                            public final Object b() {
                                                byte b3 = b2;
                                                woi woiVar2 = woi.a;
                                                qx3 qx3Var4 = qx3Var3;
                                                zwh zwhVar3 = zwhVar2;
                                                ut5 ut5Var16 = ut5Var15;
                                                switch (b3) {
                                                    case 0:
                                                        ut5Var16.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                        break;
                                                    case 1:
                                                        ut5Var16.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                        break;
                                                    default:
                                                        ut5Var16.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                        break;
                                                }
                                                return woiVar2;
                                            }
                                        };
                                        uu5Var4.t0(et5Var9);
                                        obj9 = et5Var9;
                                    } else {
                                        obj9 = objT11;
                                    }
                                    et5Var4 = (et5) obj9;
                                    uu5Var4.r(false);
                                }
                                d92 d92Var3 = d92Var2;
                                if (d92Var3 != null) {
                                    et5Var5 = et5Var4;
                                    if (d92Var3.b == zwhVar2.a && d92Var3.c == i32) {
                                        z22 = true;
                                    }
                                    tdbVar3 = tdbVar2;
                                    if (tdbVar3 != null) {
                                        zfhVar = (zfh) tdbVar3.get(Integer.valueOf(i32));
                                    } else {
                                        zfhVar = null;
                                    }
                                    debVar3 = debVar2;
                                    if (debVar3 == null && debVar3.contains(Integer.valueOf(i32))) {
                                        z23 = true;
                                    } else {
                                        z23 = false;
                                    }
                                    an4 an4VarH8 = gq4.H(gt5Var27, Integer.valueOf(i32));
                                    ut5Var12 = ut5Var10;
                                    if (ut5Var12 == null) {
                                        uu5Var4.i0(-178380521);
                                        z24 = false;
                                        uu5Var4.r(false);
                                        et5Var6 = null;
                                    } else {
                                        uu5Var4.i0(-178380520);
                                        zG4 = uu5Var4.g(ut5Var12) | uu5Var4.i(zwhVar2) | uu5Var4.g(qx3Var3);
                                        Object objT12 = uu5Var4.T();
                                        obj10 = objT12;
                                        if (zG4 || objT12 == jy1Var5) {
                                            final byte b3 = 2;
                                            et5 et5Var10 = new et5() { // from class: zu4
                                                @Override // defpackage.et5
                                                public final Object b() {
                                                    byte b4 = b3;
                                                    woi woiVar2 = woi.a;
                                                    qx3 qx3Var4 = qx3Var3;
                                                    zwh zwhVar3 = zwhVar2;
                                                    ut5 ut5Var16 = ut5Var12;
                                                    switch (b4) {
                                                        case 0:
                                                            ut5Var16.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                            break;
                                                        case 1:
                                                            ut5Var16.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                            break;
                                                        default:
                                                            ut5Var16.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                            break;
                                                    }
                                                    return woiVar2;
                                                }
                                            };
                                            uu5Var4.t0(et5Var10);
                                            obj10 = et5Var10;
                                        }
                                        z24 = false;
                                        uu5Var4.r(false);
                                        et5Var6 = (et5) obj10;
                                    }
                                    ut5Var13 = ut5Var11;
                                    if (ut5Var13 == null) {
                                        uu5Var4.i0(-178212811);
                                        uu5Var4.r(z24);
                                        gt5Var31 = null;
                                    } else {
                                        uu5Var4.i0(-178212810);
                                        zG5 = uu5Var4.g(ut5Var13) | uu5Var4.g(qx3Var3);
                                        Object objT13 = uu5Var4.T();
                                        obj11 = objT13;
                                        if (zG5 || objT13 == jy1Var5) {
                                            zh1 zh1Var = new zh1(ut5Var13, qx3Var3, (byte) 20);
                                            uu5Var4.t0(zh1Var);
                                            obj11 = zh1Var;
                                        }
                                        uu5Var4.r(false);
                                        gt5Var31 = (gt5) obj11;
                                    }
                                    if (iIntValue2 == qx3Var3.p()) {
                                        kpiVar3 = kpiVar2;
                                    } else {
                                        kpiVar3 = null;
                                    }
                                    gt5Var32 = gt5Var28;
                                    zG6 = uu5Var4.g(gt5Var32) | uu5Var4.i(zwhVar2);
                                    Object objT14 = uu5Var4.T();
                                    obj12 = objT14;
                                    if (zG6 || objT14 == jy1Var5) {
                                        m12 m12Var = new m12(gt5Var32, zwhVar2, (byte) 20);
                                        uu5Var4.t0(m12Var);
                                        obj12 = m12Var;
                                    }
                                    boolean z29 = z22;
                                    gq4.e(zwhVar2, d2, zI3, str, iIntValue4, (et5) obj12, an4VarH, et5Var2, et5Var8, an4VarH2, z25, an4VarH3, z28, an4VarH4, zContains, an4VarH5, an4VarH6, z29, an4VarH7, et5Var5, gt5Var29, z16, z17, z18, wt5Var4, zfhVar, z23, an4VarH8, et5Var6, gt5Var31, gt5Var30, wv0Var2, z19, z26, kpiVar3, uu5Var4, 0);
                                    return woiVar;
                                }
                                et5Var5 = et5Var4;
                                z22 = false;
                                tdbVar3 = tdbVar2;
                                if (tdbVar3 != null) {
                                    zfhVar = (zfh) tdbVar3.get(Integer.valueOf(i32));
                                } else {
                                    zfhVar = null;
                                }
                                debVar3 = debVar2;
                                if (debVar3 == null) {
                                    z23 = false;
                                } else {
                                    z23 = false;
                                }
                                an4 an4VarH9 = gq4.H(gt5Var27, Integer.valueOf(i32));
                                ut5Var12 = ut5Var10;
                                if (ut5Var12 == null) {
                                    uu5Var4.i0(-178380521);
                                    z24 = false;
                                    uu5Var4.r(false);
                                    et5Var6 = null;
                                } else {
                                    uu5Var4.i0(-178380520);
                                    zG4 = uu5Var4.g(ut5Var12) | uu5Var4.i(zwhVar2) | uu5Var4.g(qx3Var3);
                                    Object objT15 = uu5Var4.T();
                                    obj10 = objT15;
                                    if (zG4) {
                                        final byte b4 = 2;
                                        et5 et5Var11 = new et5() { // from class: zu4
                                            @Override // defpackage.et5
                                            public final Object b() {
                                                byte b5 = b4;
                                                woi woiVar2 = woi.a;
                                                qx3 qx3Var4 = qx3Var3;
                                                zwh zwhVar3 = zwhVar2;
                                                ut5 ut5Var16 = ut5Var12;
                                                switch (b5) {
                                                    case 0:
                                                        ut5Var16.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                        break;
                                                    case 1:
                                                        ut5Var16.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                        break;
                                                    default:
                                                        ut5Var16.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                        break;
                                                }
                                                return woiVar2;
                                            }
                                        };
                                        uu5Var4.t0(et5Var11);
                                        obj10 = et5Var11;
                                    } else {
                                        final byte b5 = 2;
                                        et5 et5Var12 = new et5() { // from class: zu4
                                            @Override // defpackage.et5
                                            public final Object b() {
                                                byte b6 = b5;
                                                woi woiVar2 = woi.a;
                                                qx3 qx3Var4 = qx3Var3;
                                                zwh zwhVar3 = zwhVar2;
                                                ut5 ut5Var16 = ut5Var12;
                                                switch (b6) {
                                                    case 0:
                                                        ut5Var16.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                        break;
                                                    case 1:
                                                        ut5Var16.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                        break;
                                                    default:
                                                        ut5Var16.p(Integer.valueOf(zwhVar3.b), Integer.valueOf(((c4b) qx3Var4.e.u).h()));
                                                        break;
                                                }
                                                return woiVar2;
                                            }
                                        };
                                        uu5Var4.t0(et5Var12);
                                        obj10 = et5Var12;
                                    }
                                    z24 = false;
                                    uu5Var4.r(false);
                                    et5Var6 = (et5) obj10;
                                }
                                ut5Var13 = ut5Var11;
                                if (ut5Var13 == null) {
                                    uu5Var4.i0(-178212811);
                                    uu5Var4.r(z24);
                                    gt5Var31 = null;
                                } else {
                                    uu5Var4.i0(-178212810);
                                    zG5 = uu5Var4.g(ut5Var13) | uu5Var4.g(qx3Var3);
                                    Object objT16 = uu5Var4.T();
                                    obj11 = objT16;
                                    if (zG5) {
                                        zh1 zh1Var2 = new zh1(ut5Var13, qx3Var3, (byte) 20);
                                        uu5Var4.t0(zh1Var2);
                                        obj11 = zh1Var2;
                                    } else {
                                        zh1 zh1Var3 = new zh1(ut5Var13, qx3Var3, (byte) 20);
                                        uu5Var4.t0(zh1Var3);
                                        obj11 = zh1Var3;
                                    }
                                    uu5Var4.r(false);
                                    gt5Var31 = (gt5) obj11;
                                }
                                if (iIntValue2 == qx3Var3.p()) {
                                    kpiVar3 = kpiVar2;
                                } else {
                                    kpiVar3 = null;
                                }
                                gt5Var32 = gt5Var28;
                                zG6 = uu5Var4.g(gt5Var32) | uu5Var4.i(zwhVar2);
                                Object objT17 = uu5Var4.T();
                                obj12 = objT17;
                                if (zG6) {
                                    m12 m12Var2 = new m12(gt5Var32, zwhVar2, (byte) 20);
                                    uu5Var4.t0(m12Var2);
                                    obj12 = m12Var2;
                                } else {
                                    m12 m12Var3 = new m12(gt5Var32, zwhVar2, (byte) 20);
                                    uu5Var4.t0(m12Var3);
                                    obj12 = m12Var3;
                                }
                                boolean z210 = z22;
                                gq4.e(zwhVar2, d2, zI3, str, iIntValue4, (et5) obj12, an4VarH, et5Var2, et5Var8, an4VarH2, z25, an4VarH3, z28, an4VarH4, zContains, an4VarH5, an4VarH6, z210, an4VarH7, et5Var5, gt5Var29, z16, z17, z18, wt5Var4, zfhVar, z23, an4VarH9, et5Var6, gt5Var31, gt5Var30, wv0Var2, z19, z26, kpiVar3, uu5Var4, 0);
                                return woiVar;
                            }
                        }, uu5Var3), uu5Var3, 1794432, 199680, 24456);
                        uu5Var3.r(true);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            };
            gt5Var15 = gt5Var17;
            gt5Var16 = gt5Var19;
            map7 = map2;
            map6 = map;
            gt5 gt5Var20 = gt5Var18;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-463781172, vt5Var, uu5Var), uu5Var, ((i16 >> 18) & 14) | 12582912, 126);
            uu5Var2 = uu5Var;
            zwh zwhVar = (zwh) e4aVar2.getValue();
            if (z6 && ((Boolean) e4aVar.getValue()).booleanValue() && zwhVar != null) {
                int i31 = zwhVar.b;
                uu5Var2.i0(942680092);
                Object objT5 = uu5Var2.T();
                if (objT5 == jy1Var3) {
                    objT5 = new nl1(e4aVar, e4aVar2, (byte) 3);
                    uu5Var2.t0(objT5);
                }
                int i32 = i16 >> 12;
                y(zwhVar, e77.i(map7.get(Integer.valueOf(i31)), Boolean.TRUE), (Double) map6.get(Integer.valueOf(i31)), (et5) objT5, ut5Var2, gt5Var, uu5Var2, (i32 & 57344) | 3072 | (i32 & 458752));
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(943128879);
                uu5Var2.r(false);
            }
            gt5Var14 = gt5Var20;
            ut5Var6 = ut5Var7;
            wt5Var2 = wt5Var3;
            set3 = set5;
            set4 = set6;
            z7 = z10;
            z8 = z11;
            z9 = z12;
        } else {
            map6 = map;
            map7 = map2;
            uu5Var2.b0();
            set3 = set;
            set4 = set2;
            gt5Var14 = gt5Var7;
            ut5Var6 = ut5Var3;
            z7 = z2;
            z8 = z3;
            z9 = z4;
            wt5Var2 = wt5Var;
            gt5Var15 = gt5Var13;
            gt5Var16 = gt5Var10;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final Map map8 = map6;
            final Map map9 = map7;
            final gt5 gt5Var21 = gt5Var15;
            final gt5 gt5Var22 = gt5Var16;
            f0dVarW.d = new ut5(i2, map8, map9, map3, map4, et5Var, ut5Var, ut5Var2, gt5Var, gt5Var2, gt5Var21, gt5Var4, z, num, gt5Var5, map5, gt5Var6, set3, set4, gt5Var14, gt5Var8, gt5Var9, ut5Var6, d92Var, gt5Var22, z7, z8, z9, wt5Var2, tdbVar, debVar, gt5Var11, ut5Var4, ut5Var5, gt5Var12, wv0Var, z5, z6, i3, i4, i5, i6) { // from class: kv4
                public final /* synthetic */ ut5 A;
                public final /* synthetic */ gt5 B;
                public final /* synthetic */ gt5 C;
                public final /* synthetic */ gt5 D;
                public final /* synthetic */ gt5 E;
                public final /* synthetic */ boolean F;
                public final /* synthetic */ Integer G;
                public final /* synthetic */ gt5 H;
                public final /* synthetic */ Map I;
                public final /* synthetic */ gt5 J;
                public final /* synthetic */ Set K;
                public final /* synthetic */ Set L;
                public final /* synthetic */ gt5 M;
                public final /* synthetic */ gt5 N;
                public final /* synthetic */ gt5 O;
                public final /* synthetic */ ut5 P;
                public final /* synthetic */ d92 Q;
                public final /* synthetic */ gt5 R;
                public final /* synthetic */ boolean S;
                public final /* synthetic */ boolean T;
                public final /* synthetic */ boolean U;
                public final /* synthetic */ wt5 V;
                public final /* synthetic */ tdb W;
                public final /* synthetic */ deb X;
                public final /* synthetic */ gt5 Y;
                public final /* synthetic */ ut5 Z;
                public final /* synthetic */ ut5 a0;
                public final /* synthetic */ gt5 b0;
                public final /* synthetic */ wv0 c0;
                public final /* synthetic */ boolean d0;
                public final /* synthetic */ boolean e0;
                public final /* synthetic */ int f0;
                public final /* synthetic */ int g0;
                public final /* synthetic */ int h0;
                public final /* synthetic */ int t;
                public final /* synthetic */ Map u;
                public final /* synthetic */ Map v;
                public final /* synthetic */ Map w;
                public final /* synthetic */ Map x;
                public final /* synthetic */ et5 y;
                public final /* synthetic */ ut5 z;

                {
                    this.f0 = i4;
                    this.g0 = i5;
                    this.h0 = i6;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    int iK2 = nal.K(this.f0);
                    int iK3 = nal.K(this.g0);
                    gq4.f(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, this.W, this.X, this.Y, this.Z, this.a0, this.b0, this.c0, this.d0, this.e0, (uu5) obj, iK, iK2, iK3, this.h0);
                    return woi.a;
                }
            };
        }
    }

    public static final long f0(int i2, int i3, boolean z, boolean z2) {
        long j = i2;
        long j2 = ((long) i3) & 2147483647L;
        long j3 = j << 32;
        long j4 = z ? j3 | Long.MIN_VALUE : j3 & Long.MAX_VALUE;
        if (z2) {
            j2 |= 2147483648L;
        }
        return j4 | j2;
    }

    public static final void g(Double d2, boolean z, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i2) {
        float f2;
        uu5Var.k0(1468438314);
        int i3 = i2 | (uu5Var.g(d2) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(et5Var2) ? 2048 : 1024);
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, pr9.q);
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
            if (z) {
                uu5Var.i0(1722237205);
                f2 = 24.0f;
                rpe.u(et5Var, null, false, new z3g(24.0f, 24.0f, 24.0f, 24.0f), null, null, new s1b(16.0f, 8.0f, 16.0f, 8.0f), null, ul8.N(-1040027109, new dv4(d2, b2), uu5Var), uu5Var, 817889286, 374);
                uu5Var.r(false);
            } else {
                f2 = 24.0f;
                uu5Var.i0(1722974292);
                uu5Var.r(false);
            }
            rpe.u(et5Var2, null, false, new z3g(f2, f2, f2, f2), null, null, new s1b(16.0f, 8.0f, 16.0f, 8.0f), null, wpa.s, uu5Var, ((i3 >> 9) & 14) | 817889280, 374);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) d2, z, (Object) et5Var, (Object) et5Var2, i2, (byte) 12);
        }
    }

    public static final String g0(int i2, Integer num, uu5 uu5Var, int i3) {
        if (num == null) {
            return cg5.l(uu5Var, -839803509, i2, uu5Var, false);
        }
        uu5Var.i0(-839804779);
        String strE0 = ual.e0(i2, new Object[]{num}, uu5Var);
        uu5Var.r(false);
        return strE0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [boolean, int] */
    public static final void h(final Double d2, final Integer num, final Integer num2, final String str, wv0 wv0Var, sr9 sr9Var, final boolean z, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        final wv0 wv0Var2;
        final sr9 sr9Var2;
        uu5 uu5Var2;
        ?? r6;
        boolean z2;
        uu5 uu5Var3;
        uu5 uu5Var4;
        uu5 uu5Var5;
        uu5 uu5Var6;
        boolean z3;
        uu5 uu5Var7;
        uu5 uu5Var8;
        uu5 uu5Var9;
        uu5 uu5Var10 = uu5Var;
        uu5Var10.k0(-1225875194);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var10.g(d2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var10.g(num) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var10.g(num2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var10.g(str) ? 2048 : 1024;
        }
        int i5 = i3 & 16;
        if (i5 != 0) {
            i4 |= 24576;
        } else if ((i2 & 24576) == 0) {
            i4 |= uu5Var10.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 16384 : 8192;
        }
        int i6 = i4 | 196608;
        if ((1572864 & i2) == 0) {
            i6 |= uu5Var10.h(z) ? 1048576 : 524288;
        }
        if (uu5Var10.Y(i6 & 1, (599187 & i6) != 599186)) {
            wv0Var2 = i5 != 0 ? wv0.u : wv0Var;
            fw0 fw0VarO = e77.O(wv0Var2);
            Integer num3 = (num2 == null || num2.intValue() <= 0) ? null : num2;
            long jC = wl2.c(0.7f, akd.n(uu5Var10).q);
            long jC2 = wl2.c(0.3f, akd.n(uu5Var10).q);
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var10, 54);
            int iHashCode = Long.hashCode(uu5Var10.U);
            scb scbVarM = uu5Var10.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var10, pr9Var);
            u03.d.getClass();
            uu5Var10.m0();
            boolean z4 = uu5Var10.T;
            et5 et5Var = ci7.l0;
            if (z4) {
                uu5Var10.l(et5Var);
            } else {
                uu5Var10.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var10, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var10, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var10, numValueOf);
            tl8.K(uu5Var10);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var10, sr9VarF0);
            if (z) {
                pr9Var = pr9Var;
                r6 = 0;
                z2 = true;
                uu5Var10.i0(1728504504);
                uu5Var10.r(false);
                uu5Var3 = uu5Var10;
            } else {
                uu5Var10.i0(332805372);
                if (d2 == null) {
                    uu5Var10.i0(1727031941);
                    z3 = false;
                    uu5Var10.r(false);
                    z2 = true;
                    uu5Var9 = uu5Var10;
                } else {
                    uu5Var10.i0(1727031942);
                    double dDoubleValue = d2.doubleValue();
                    xhd xhdVarA2 = uhd.a(new ee0(4.0f, true, new ds()), qg1Var, uu5Var10, 54);
                    int iHashCode2 = Long.hashCode(uu5Var10.U);
                    scb scbVarM2 = uu5Var10.m();
                    sr9 sr9VarF1 = v7h.f0(uu5Var10, pr9Var);
                    uu5Var10.m0();
                    if (uu5Var10.T) {
                        uu5Var10.l(et5Var);
                    } else {
                        uu5Var10.w0();
                    }
                    tl8.P(e00Var, uu5Var10, xhdVarA2);
                    tl8.P(e00Var2, uu5Var10, scbVarM2);
                    tb2.x(iHashCode2, uu5Var10, e00Var3, uu5Var10);
                    tl8.P(e00Var4, uu5Var10, sr9VarF1);
                    z3 = false;
                    rs6.b(ck7.O(fw0VarO.a, 0, uu5Var10), ual.d0(fw0VarO.b, uu5Var10), ttf.p(pr9Var, 16.0f), e77.G(fw0VarO, uu5Var10), uu5Var10, 392);
                    z2 = true;
                    r4h.b(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1)), null, akd.n(uu5Var).q, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).k, uu5Var, 1572864, 0, 131002);
                    uu5 uu5Var11 = uu5Var;
                    if (num == null) {
                        uu5Var11.i0(-1840636040);
                        uu5Var11.r(false);
                        uu5Var7 = uu5Var11;
                    } else {
                        uu5Var11.i0(-1840636039);
                        r4h.b(lra.p("(", x7g.d(num.intValue()), ")"), null, jC, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var11).o, uu5Var, 0, 0, 131066);
                        uu5 uu5Var12 = uu5Var;
                        uu5Var12.r(false);
                        uu5Var7 = uu5Var12;
                    }
                    uu5Var7.r(true);
                    if (num3 == null && str == null) {
                        uu5Var7.i0(-257493925);
                        uu5Var7.r(false);
                        uu5Var8 = uu5Var7;
                    } else {
                        uu5Var7.i0(-257735694);
                        r4h.b("·", null, jC2, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var7).k, uu5Var, 1572870, 0, 131002);
                        uu5 uu5Var13 = uu5Var;
                        uu5Var13.r(false);
                        uu5Var8 = uu5Var13;
                    }
                    uu5Var8.r(false);
                    uu5Var9 = uu5Var8;
                }
                uu5Var9.r(z3);
                r6 = z3;
                uu5Var3 = uu5Var9;
            }
            if (num3 == null) {
                uu5Var3.i0(1728539316);
                uu5Var3.r(r6);
                uu5Var5 = uu5Var3;
            } else {
                uu5Var3.i0(1728539317);
                r4h.b(lyb.t(num3.intValue(), 2, r6, uu5Var3, z2), null, jC, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).k, uu5Var, 0, 0, 131066);
                uu5 uu5Var14 = uu5Var;
                if (str != null) {
                    uu5Var14.i0(1367274585);
                    r4h.b("·", null, jC2, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var14).k, uu5Var, 1572870, 0, 131002);
                    uu5 uu5Var15 = uu5Var;
                    uu5Var15.r(r6);
                    uu5Var4 = uu5Var15;
                } else {
                    uu5Var14.i0(1367493166);
                    uu5Var14.r(r6);
                    uu5Var4 = uu5Var14;
                }
                uu5Var4.r(r6);
                uu5Var5 = uu5Var4;
            }
            if (str == null) {
                uu5Var5.i0(1729062503);
                uu5Var5.r(r6);
                uu5Var6 = uu5Var5;
            } else {
                uu5Var5.i0(1729062504);
                r4h.b(dq4.m(str), null, jC, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var5).k, uu5Var, 0, 0, 131066);
                uu5 uu5Var16 = uu5Var;
                uu5Var16.r(r6);
                uu5Var6 = uu5Var16;
            }
            uu5Var6.r(z2);
            sr9Var2 = pr9Var;
            uu5Var2 = uu5Var6;
        } else {
            uu5Var10.b0();
            wv0Var2 = wv0Var;
            sr9Var2 = sr9Var;
            uu5Var2 = uu5Var10;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ev4
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    gq4.h(d2, num, num2, str, wv0Var2, sr9Var2, z, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final f4 h0(i4 i4Var, wv0 wv0Var, boolean z, y95 y95Var) {
        r85 r85Var = y95Var != null ? y95Var.d : null;
        if (i4Var != i4.u || r85Var == null) {
            return dtk.C(i4Var, wv0Var, z);
        }
        return z ? r85Var.a : r85Var.b;
    }

    public static final void i(String str, boolean z, uu5 uu5Var, int i2) {
        String str2 = str;
        boolean z2 = z;
        uu5Var.k0(73520449);
        int i3 = i2 | (uu5Var.g(str2) ? 4 : 2) | (uu5Var.h(z2) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            ayc.k(uu5Var, ttf.h(pr9Var, 16.0f));
            zk4 zk4Var = sl8.a;
            jz1.l(null, 0.0f, wl2.c(0.1f, ((pl8) uu5Var.k(zk4Var)).a.q), uu5Var, 0, 3);
            r4h.b(fk2.l(16.0f, R.string.overview, uu5Var, uu5Var, pr9Var), null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.i, uu5Var, 1572864, 0, 131002);
            ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
            str2 = str;
            z2 = z;
            a7e.j0(str2, z2, null, ((pl8) uu5Var.k(zk4Var)).b.k, wl2.c(0.8f, ((pl8) uu5Var.k(zk4Var)).a.q), 0, 0, uu5Var, i3 & 126, 100);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c11((byte) 5, i2, str2, z2);
        }
    }

    public static String i0(Throwable th) {
        th.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        printWriter.flush();
        String string = stringWriter.toString();
        string.getClass();
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:104:0x021f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0230  */
    /* JADX WARN: Code duplicated, block: B:109:0x023a  */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:83:0x010b  */
    /* JADX WARN: Code duplicated, block: B:84:0x0111  */
    /* JADX WARN: Code duplicated, block: B:87:0x016f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0173  */
    /* JADX WARN: Code duplicated, block: B:91:0x0178  */
    /* JADX WARN: Code duplicated, block: B:93:0x0186  */
    /* JADX WARN: Code duplicated, block: B:94:0x0189  */
    /* JADX WARN: Code duplicated, block: B:99:0x019d  */
    public static final void j(final String str, final String str2, final boolean z, final Double d2, final boolean z2, final boolean z3, final String str3, final boolean z4, et5 et5Var, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        boolean z5;
        et5 et5Var2;
        boolean z6;
        final et5 et5Var3;
        f0d f0dVarW;
        et5 et5Var4;
        pr9 pr9Var;
        jsh jshVar;
        Integer num;
        Double d3;
        yn1 yn1Var;
        int iQ;
        Integer numValueOf;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(915671493);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var2.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var2.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var2.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var2.g(d2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            z5 = z2;
            i4 |= uu5Var2.h(z5) ? 16384 : 8192;
        } else {
            z5 = z2;
        }
        if ((196608 & i2) == 0) {
            i4 |= uu5Var2.h(z3) ? 131072 : 65536;
        }
        if ((i2 & 1572864) == 0) {
            i4 |= uu5Var2.g(str3) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= uu5Var2.h(z4) ? 8388608 : 4194304;
        }
        int i5 = i3 & 256;
        if (i5 == 0) {
            if ((100663296 & i2) == 0) {
                et5Var2 = et5Var;
                i4 |= uu5Var2.i(et5Var2) ? 67108864 : 33554432;
            }
            if ((38347923 & i4) != 38347922) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (uu5Var2.Y(i4 & 1, z6)) {
                if (i5 != 0) {
                    et5Var4 = null;
                } else {
                    et5Var4 = et5Var2;
                }
                pr9Var = pr9.q;
                sr9 sr9VarF = d26.f(1.7777778f, ttf.f(pr9Var, 1.0f), false);
                rg1 rg1Var = xe8.u;
                wa9 wa9VarC = tn1.c(rg1Var, false);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarF);
                u03.d.getClass();
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(ci7.l0);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(akd.y, uu5Var2, wa9VarC);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                gjg.a(ttf.d(pr9Var, 1.0f), new z3g(12.0f, 12.0f, 12.0f, 12.0f), ((pl8) uu5Var2.k(sl8.a)).a.r, 0L, 0.0f, 0.0f, null, ul8.N(501136964, new iv1(str, z4, str2, str3), uu5Var2), uu5Var, 12582918, 120);
                if (z) {
                    jshVar = jsh.v;
                } else {
                    jshVar = jsh.q;
                }
                jsh jshVar2 = jshVar;
                if (d2 != null) {
                    iQ = ul8.Q(d2.doubleValue());
                    numValueOf = Integer.valueOf(iQ);
                    if (iQ > 0) {
                        num = numValueOf;
                    } else {
                        num = null;
                    }
                } else {
                    num = null;
                }
                if (d2 != null || d2.doubleValue() % 1.0d == 0.0d) {
                    d3 = null;
                } else {
                    d3 = d2;
                }
                yn1Var = yn1.a;
                r9g.c(jshVar2, false, leg.J0(yn1Var.a(pr9Var, rg1Var), 8.0f, 4.0f, 0.0f, 0.0f, 12), false, z5, z3, false, num, d3, null, uu5Var, (57344 & i4) | 48 | (458752 & i4), 584);
                uu5Var2 = uu5Var;
                if (et5Var4 != null) {
                    uu5Var2.i0(2119969075);
                    et5Var3 = et5Var4;
                    ick.e(et5Var3, ttf.p(leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 4.0f, 4.0f, 0.0f, 9), 40.0f), false, null, bki.y(wl2.c(0.45f, -72057594037927936L), -4294967296L, uu5Var2, 24630), wpa.t, uu5Var, ((i4 >> 24) & 14) | 1572864, 44);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    et5Var3 = et5Var4;
                    uu5Var2.i0(2120568739);
                    uu5Var2.r(false);
                }
                uu5Var2.r(true);
            } else {
                uu5Var2.b0();
                et5Var3 = et5Var2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: bv4
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        gq4.j(str, str2, z, d2, z2, z3, str3, z4, et5Var3, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 100663296;
        et5Var2 = et5Var;
        if ((38347923 & i4) != 38347922) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (uu5Var2.Y(i4 & 1, z6)) {
            if (i5 != 0) {
                et5Var4 = null;
            } else {
                et5Var4 = et5Var2;
            }
            pr9Var = pr9.q;
            sr9 sr9VarF2 = d26.f(1.7777778f, ttf.f(pr9Var, 1.0f), false);
            rg1 rg1Var2 = xe8.u;
            wa9 wa9VarC2 = tn1.c(rg1Var2, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF2);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, wa9VarC2);
            tl8.P(akd.x, uu5Var2, scbVarM2);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF1);
            gjg.a(ttf.d(pr9Var, 1.0f), new z3g(12.0f, 12.0f, 12.0f, 12.0f), ((pl8) uu5Var2.k(sl8.a)).a.r, 0L, 0.0f, 0.0f, null, ul8.N(501136964, new iv1(str, z4, str2, str3), uu5Var2), uu5Var, 12582918, 120);
            if (z) {
                jshVar = jsh.v;
            } else {
                jshVar = jsh.q;
            }
            jsh jshVar3 = jshVar;
            if (d2 != null) {
                iQ = ul8.Q(d2.doubleValue());
                numValueOf = Integer.valueOf(iQ);
                if (iQ > 0) {
                    num = numValueOf;
                } else {
                    num = null;
                }
            } else {
                num = null;
            }
            if (d2 != null) {
                d3 = null;
            } else {
                d3 = null;
            }
            yn1Var = yn1.a;
            r9g.c(jshVar3, false, leg.J0(yn1Var.a(pr9Var, rg1Var2), 8.0f, 4.0f, 0.0f, 0.0f, 12), false, z5, z3, false, num, d3, null, uu5Var, (57344 & i4) | 48 | (458752 & i4), 584);
            uu5Var2 = uu5Var;
            if (et5Var4 != null) {
                uu5Var2.i0(2119969075);
                et5Var3 = et5Var4;
                ick.e(et5Var3, ttf.p(leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 4.0f, 4.0f, 0.0f, 9), 40.0f), false, null, bki.y(wl2.c(0.45f, -72057594037927936L), -4294967296L, uu5Var2, 24630), wpa.t, uu5Var, ((i4 >> 24) & 14) | 1572864, 44);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                et5Var3 = et5Var4;
                uu5Var2.i0(2120568739);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
            et5Var3 = et5Var2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: bv4
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    gq4.j(str, str2, z, d2, z2, z3, str3, z4, et5Var3, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static jx6 j0(v2 v2Var, int i2, int i3) {
        return new jx6(v2Var, i2, i3);
    }

    public static final void k(int i2, uu5 uu5Var, mx6 mx6Var) {
        uu5Var.k0(15320838);
        int i3 = (uu5Var.g(mx6Var) ? 4 : 2) | i2;
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            boolean z = (i3 & 14) == 4;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                ArrayList arrayList = new ArrayList();
                Iterator<E> it = mx6Var.iterator();
                while (it.hasNext()) {
                    String str = ((an5) it.next()).c;
                    if (str == null || str.length() <= 0) {
                        str = null;
                    }
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
                objT = ql2.q1(arrayList, 4);
                uu5Var.t0(objT);
            }
            List list = (List) objT;
            if (list.isEmpty()) {
                uu5Var.i0(1157091132);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1156775924);
                sr9 sr9VarH = ttf.h(leg.J0(ttf.f(pr9.q, 1.0f), 0.0f, 12.0f, 0.0f, 16.0f, 5), 140.0f);
                wa9 wa9VarC = tn1.c(xe8.y, false);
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
                tl8.P(akd.y, uu5Var, wa9VarC);
                tl8.P(akd.x, uu5Var, scbVarM);
                tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
                tl8.K(uu5Var);
                tl8.P(akd.w, uu5Var, sr9VarF0);
                wj7.o(list, null, uu5Var, 0);
                uu5Var.r(true);
                uu5Var.r(false);
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new om5(mx6Var, i2, b2);
        }
    }

    public static final boolean k0(long j) {
        return (j & Long.MIN_VALUE) != 0;
    }

    public static final void l(et5 et5Var, gt5 gt5Var, gt5 gt5Var2, zm5 zm5Var, uu5 uu5Var, int i2) {
        zm5 zm5Var2;
        int i3;
        zm5 zm5Var3;
        ck5 ck5Var;
        e1g e1gVar;
        e4a e4aVar;
        Object objJ1;
        ea8 ea8VarF;
        e1g e1gVar2;
        Iterator it;
        byte b2;
        fj3 fj3Var;
        uu5 uu5Var2 = uu5Var;
        et5Var.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        uu5Var2.k0(414476118);
        int i4 = i2 | (uu5Var2.i(et5Var) ? 4 : 2) | (uu5Var2.i(gt5Var) ? 32 : 16) | (uu5Var2.i(gt5Var2) ? 256 : 128) | 1024;
        byte b3 = 1;
        if (uu5Var2.Y(i4 & 1, (i4 & 1171) != 1170)) {
            uu5Var2.d0();
            if ((i2 & 1) == 0 || uu5Var2.D()) {
                wzi wziVarA = zl9.a(uu5Var2);
                i3 = i4 & (-7169);
                zm5Var3 = (zm5) d26.R(r1d.a(zm5.class), wziVarA, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA), uu5Var2);
            } else {
                uu5Var2.b0();
                i3 = i4 & (-7169);
                zm5Var3 = zm5Var;
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(zm5Var3.h, uu5Var2);
            Object[] objArr = new Object[0];
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new ee4((byte) 28);
                uu5Var2.t0(objT);
            }
            e4a e4aVar2 = (e4a) bf3.W(objArr, (et5) objT, uu5Var2, 48);
            um5 um5Var = ((vm5) e4aVarB.getValue()).c;
            boolean z = ((vm5) e4aVarB.getValue()).d;
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT2);
            }
            e4a e4aVar3 = (e4a) objT2;
            Object[] objArr2 = new Object[0];
            Object objT3 = uu5Var2.T();
            byte b4 = 29;
            if (objT3 == jy1Var) {
                objT3 = new ee4(b4);
                uu5Var2.t0(objT3);
            }
            e4a e4aVar4 = (e4a) bf3.W(objArr2, (et5) objT3, uu5Var2, 48);
            Object objT4 = uu5Var2.T();
            ja3 ja3Var = null;
            if (objT4 == jy1Var) {
                objT4 = tl8.B(null);
                uu5Var2.t0(objT4);
            }
            e4a e4aVar5 = (e4a) objT4;
            wzi wziVarA2 = zl9.a(uu5Var2);
            fj3 fj3Var2 = (fj3) d26.R(r1d.a(fj3.class), wziVarA2, null, (szi) uu5Var2.k(zl9.a), v76.I(wziVarA2), uu5Var2);
            Object objT5 = uu5Var2.T();
            if (objT5 == jy1Var) {
                objT5 = fk2.g(uu5Var2);
            }
            ck5 ck5Var2 = (ck5) objT5;
            e1g e1gVar3 = (e1g) uu5Var2.k(x13.m);
            Boolean bool = (Boolean) e4aVar4.getValue();
            bool.getClass();
            e4a e4aVar6 = e4aVar4;
            boolean zG = uu5Var2.g(e4aVar6);
            Object objT6 = uu5Var2.T();
            if (zG || objT6 == jy1Var) {
                objT6 = new p6((byte) 20, ja3Var, ck5Var2, e4aVar6);
                uu5Var2.t0(objT6);
            }
            jn4.h((ut5) objT6, uu5Var2, bool);
            boolean zBooleanValue = ((Boolean) e4aVar6.getValue()).booleanValue();
            boolean zG2 = uu5Var2.g(e1gVar3) | uu5Var2.g(e4aVar2) | uu5Var2.g(e4aVar6);
            Object objT7 = uu5Var2.T();
            if (zG2 || objT7 == jy1Var) {
                objT7 = new nm5(e1gVar3, e4aVar2, e4aVar6, b3);
                uu5Var2.t0(objT7);
            }
            d26.a(0, 0, (et5) objT7, uu5Var2, zBooleanValue);
            String strD0 = ual.d0(R.string.followed_people_unresolved, uu5Var2);
            boolean zG3 = uu5Var2.g(((vm5) e4aVarB.getValue()).a) | uu5Var2.g((String) e4aVar2.getValue()) | uu5Var2.e(um5Var.ordinal()) | uu5Var2.h(z);
            Object objT8 = uu5Var2.T();
            if (zG3 || objT8 == jy1Var) {
                mx6 mx6Var = ((vm5) e4aVarB.getValue()).a;
                String str = (String) e4aVar2.getValue();
                mx6Var.getClass();
                str.getClass();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = mx6Var.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    ck5 ck5Var3 = ck5Var2;
                    an5 an5Var = (an5) next;
                    if (xcg.X0(str)) {
                        e1gVar2 = e1gVar3;
                        it = it2;
                        b2 = 1;
                    } else {
                        String str2 = an5Var.b;
                        if (str2 != null) {
                            e1gVar2 = e1gVar3;
                            it = it2;
                            b2 = 1;
                            if (xcg.K0(str2, xcg.y1(str).toString(), true)) {
                            }
                        } else {
                            e1gVar2 = e1gVar3;
                            it = it2;
                            b2 = 1;
                        }
                        b3 = b2;
                        e1gVar3 = e1gVar2;
                        ck5Var2 = ck5Var3;
                        it2 = it;
                    }
                    arrayList.add(next);
                    b3 = b2;
                    e1gVar3 = e1gVar2;
                    ck5Var2 = ck5Var3;
                    it2 = it;
                }
                ck5Var = ck5Var2;
                e1gVar = e1gVar3;
                byte b5 = b3;
                int iOrdinal = um5Var.ordinal();
                if (iOrdinal == 0) {
                    e4aVar = e4aVar6;
                    if (z) {
                        objT8 = arrayList;
                    } else {
                        objJ1 = ql2.j1(arrayList);
                    }
                    uu5Var2.t0(objT8);
                } else if (iOrdinal == b5) {
                    e4aVar = e4aVar6;
                    ArrayList arrayList2 = new ArrayList();
                    int size = arrayList.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj = arrayList.get(i5);
                        i5++;
                        if (((an5) obj).b != null) {
                            arrayList2.add(obj);
                        }
                    }
                    String.CASE_INSENSITIVE_ORDER.getClass();
                    List listN1 = ql2.n1(arrayList2, new n75((byte) 18));
                    if (z) {
                        listN1 = ql2.j1(listN1);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    int size2 = arrayList.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList.get(i6);
                        i6++;
                        if (((an5) obj2).b == null) {
                            arrayList3.add(obj2);
                        }
                    }
                    objJ1 = ql2.f1(listN1, arrayList3);
                } else {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return;
                    }
                    int iQ = kk8.Q(rl2.t0(arrayList, 10));
                    if (iQ < 16) {
                        iQ = 16;
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iQ);
                    int size3 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Object obj3 = arrayList.get(i7);
                        i7++;
                        String str3 = ((an5) obj3).e;
                        if (str3 != null) {
                            gu3 gu3Var = gu3.a;
                            ea8VarF = gu3.F(str3);
                        } else {
                            ea8VarF = null;
                        }
                        linkedHashMap.put(obj3, ea8VarF);
                    }
                    ArrayList arrayList4 = new ArrayList();
                    int size4 = arrayList.size();
                    int i8 = 0;
                    while (i8 < size4) {
                        Object obj4 = arrayList.get(i8);
                        i8++;
                        int i9 = size4;
                        if (linkedHashMap.get((an5) obj4) != null) {
                            arrayList4.add(obj4);
                        }
                        size4 = i9;
                    }
                    List listN2 = ql2.n1(arrayList4, new me(linkedHashMap, (byte) 4));
                    if (!z) {
                        listN2 = ql2.j1(listN2);
                    }
                    ArrayList arrayList5 = new ArrayList();
                    int size5 = arrayList.size();
                    int i10 = 0;
                    while (true) {
                        e4aVar = e4aVar6;
                        if (i10 >= size5) {
                            break;
                        }
                        Object obj5 = arrayList.get(i10);
                        i10++;
                        int i11 = size5;
                        if (linkedHashMap.get((an5) obj5) == null) {
                            arrayList5.add(obj5);
                        }
                        size5 = i11;
                        e4aVar6 = e4aVar;
                    }
                    objJ1 = ql2.f1(listN2, arrayList5);
                }
                objT8 = objJ1;
                uu5Var2.t0(objT8);
            } else {
                ck5Var = ck5Var2;
                e1gVar = e1gVar3;
                e4aVar = e4aVar6;
            }
            List list = (List) objT8;
            uu5Var2.f0(-1120359342, Boolean.valueOf(list.isEmpty()));
            byte b6 = 0;
            Object[] objArr3 = new Object[0];
            pq6 pq6Var = ml7.u;
            Object objT9 = uu5Var2.T();
            if (objT9 == jy1Var) {
                objT9 = new rm5(b6);
                uu5Var2.t0(objT9);
            }
            ml7 ml7Var = (ml7) bf3.Y(objArr3, pq6Var, (et5) objT9, uu5Var2, 384);
            uu5Var2.r(false);
            cz2 cz2VarN = ul8.N(766674508, new t34((Object) e4aVar, (Object) e4aVar2, (Object) e1gVar, (Object) ck5Var, (Object) um5Var, (Object) e4aVar3, (Object) e4aVarB, (byte) 3), uu5Var2);
            ea6 ea6VarQ = n86.q(uu5Var2);
            cz2 cz2VarN2 = ul8.N(1419463076, new yd3(et5Var, cz2VarN, e4aVarB), uu5Var2);
            sr9 sr9VarW = v76.w(ttf.d(pr9.q, 1.0f), ((pl8) uu5Var2.k(sl8.a)).a.n, qt.e);
            cz2 cz2VarN3 = ul8.N(771540810, new s14(list, ml7Var, strD0, gt5Var, e4aVarB, e4aVar2, e4aVar5), uu5Var2);
            byte b7 = 29;
            m26.b(ea6VarQ, ml7Var, cz2VarN2, sr9VarW, cz2VarN3, uu5Var2, 24960);
            pgb pgbVar = (pgb) e4aVar5.getValue();
            if (pgbVar == null) {
                uu5Var2.i0(-363634121);
                uu5Var2.r(false);
                fj3Var = fj3Var2;
            } else {
                uu5Var2.i0(-363634120);
                Object objT10 = uu5Var2.T();
                if (objT10 == jy1Var) {
                    objT10 = new l94(e4aVar5, b7);
                    uu5Var2.t0(objT10);
                }
                fj3Var = fj3Var2;
                q7b.f(pgbVar, (et5) objT10, fj3Var, gt5Var2, null, uu5Var2, ((i3 << 3) & 7168) | 48);
                uu5Var2.r(false);
            }
            tl8.b(fj3Var, uu5Var2, 0);
            if (((Boolean) e4aVar3.getValue()).booleanValue()) {
                uu5Var2.i0(-363306326);
                boolean z2 = !((vm5) e4aVarB.getValue()).c() || um5Var == um5.v;
                int iB = ((vm5) e4aVarB.getValue()).b();
                int iB2 = ((k0) ((vm5) e4aVarB.getValue()).a).b();
                boolean zI = uu5Var2.i(zm5Var3);
                Object objT11 = uu5Var2.T();
                if (zI || objT11 == jy1Var) {
                    objT11 = new or4(zm5Var3, (byte) 11);
                    uu5Var2.t0(objT11);
                }
                gt5 gt5Var3 = (gt5) objT11;
                boolean zI2 = uu5Var2.i(zm5Var3) | uu5Var2.e(um5Var.ordinal()) | uu5Var2.h(z);
                Object objT12 = uu5Var2.T();
                if (zI2 || objT12 == jy1Var) {
                    objT12 = new w10((Object) zm5Var3, (Serializable) um5Var, z, (byte) 5);
                    uu5Var2.t0(objT12);
                }
                et5 et5Var2 = (et5) objT12;
                Object objT13 = uu5Var2.T();
                if (objT13 == jy1Var) {
                    objT13 = new l94(e4aVar3, (byte) 25);
                    uu5Var2.t0(objT13);
                }
                m(um5Var, z, z2, iB, iB2, gt5Var3, et5Var2, (et5) objT13, uu5Var2, 12582912);
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-362843124);
                uu5Var2.r(false);
            }
            zm5Var2 = zm5Var3;
        } else {
            uu5Var2.b0();
            zm5Var2 = zm5Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj(et5Var, gt5Var, (Object) gt5Var2, (pzi) zm5Var2, i2, (byte) 29);
        }
    }

    public static final boolean l0(long j) {
        return (j & 2147483648L) != 0;
    }

    public static final void m(um5 um5Var, boolean z, boolean z2, int i2, int i3, gt5 gt5Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i4) {
        uu5Var.k0(447496430);
        int i5 = i4 | (uu5Var.e(um5Var.ordinal()) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.e(i2) ? 2048 : 1024) | (uu5Var.e(i3) ? 16384 : 8192) | (uu5Var.i(gt5Var) ? 131072 : 65536) | (uu5Var.i(et5Var) ? 1048576 : 524288);
        if (uu5Var.Y(i5 & 1, (4793491 & i5) != 4793490)) {
            qf2.a(et5Var2, null, null, 0L, null, null, null, ul8.N(723034485, new lm5(um5Var, gt5Var, z2, z, et5Var, i2, i3, (byte) 0), uu5Var), uu5Var, 12582918, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mm5(um5Var, z, z2, i2, i3, gt5Var, et5Var, et5Var2, i4);
        }
    }

    public static final int m0(long j) {
        return (int) ((j & 9223372032559808512L) >>> 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v27 */
    public static final void n(an5 an5Var, String str, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        boolean z;
        ?? r0;
        uu5 uu5Var3;
        uu5 uu5Var4 = uu5Var;
        uu5Var4.k0(358818359);
        int i3 = i2 | (uu5Var4.g(an5Var) ? 4 : 2) | (uu5Var4.g(str) ? 32 : 16) | (uu5Var4.i(et5Var) ? 256 : 128) | (uu5Var4.i(et5Var2) ? 2048 : 1024);
        if (uu5Var4.Y(i3 & 1, (i3 & 1171) != 1170)) {
            String str2 = an5Var.b;
            if (str2 == null) {
                str2 = str;
            }
            l76 l76Var = (l76) uu5Var4.k(x13.h);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var4.U);
            scb scbVarM = uu5Var4.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarF);
            u03.d.getClass();
            uu5Var4.m0();
            boolean z2 = uu5Var4.T;
            et5 et5Var3 = ci7.l0;
            if (z2) {
                uu5Var4.l(et5Var3);
            } else {
                uu5Var4.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var4, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var4, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var4, numValueOf);
            tl8.K(uu5Var4);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var4, sr9VarF0);
            sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.f(pr9Var, 1.0f));
            boolean zI = uu5Var4.i(l76Var) | ((i3 & 7168) == 2048);
            Object objT = uu5Var4.T();
            byte b2 = 5;
            if (zI || objT == a13.a) {
                objT = new vg0(l76Var, et5Var2, b2);
                uu5Var4.t0(objT);
            }
            sr9 sr9VarS = ayc.s(sr9VarH, false, null, null, null, (et5) objT, et5Var, 239);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var4, 0);
            int iHashCode2 = Long.hashCode(uu5Var4.U);
            scb scbVarM2 = uu5Var4.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var4, sr9VarS);
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(et5Var3);
            } else {
                uu5Var4.w0();
            }
            tl8.P(e00Var, uu5Var4, bo2VarA);
            tl8.P(e00Var2, uu5Var4, scbVarM2);
            tb2.x(iHashCode2, uu5Var4, e00Var3, uu5Var4);
            tl8.P(e00Var4, uu5Var4, sr9VarF1);
            sr9 sr9VarF2 = d26.f(0.667f, ttf.f(pr9Var, 1.0f), false);
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            egc egcVar = sl8.a;
            gjg.a(sr9VarF2, z3gVar, ((pl8) uu5Var4.k(egcVar)).a.r, 0L, 0.0f, 0.0f, null, ul8.N(-1086126080, new kj4((Object) an5Var, (Object) str2, (byte) 5), uu5Var4), uu5Var, 12582918, 120);
            t5h t5hVar = ((pl8) uu5Var.k(egcVar)).b.l;
            String str3 = str2;
            r4h.b(str3, leg.J0(pr9Var, 0.0f, 8.0f, 0.0f, 0.0f, 13), ((pl8) uu5Var.k(egcVar)).a.q, null, 0L, null, po5.y, 0L, null, null, 0L, 2, false, 2, 0, null, t5hVar, uu5Var, 1572864, 24960, 110520);
            uu5 uu5Var5 = uu5Var;
            String string = an5Var.d;
            if (string == null) {
                uu5Var5.i0(830091971);
                uu5Var5.r(false);
                r0 = 1;
                uu5Var3 = uu5Var5;
            } else {
                uu5Var5.i0(830091972);
                if (string.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    String strValueOf = String.valueOf(string.charAt(0));
                    strValueOf.getClass();
                    String upperCase = strValueOf.toUpperCase(Locale.ROOT);
                    upperCase.getClass();
                    sb.append((Object) upperCase);
                    z = true;
                    sb.append(string.substring(1));
                    string = sb.toString();
                } else {
                    z = true;
                }
                String str4 = string;
                t5h t5hVar2 = ((pl8) uu5Var5.k(egcVar)).b.o;
                long j = ((pl8) uu5Var5.k(egcVar)).a.s;
                r0 = z;
                r4h.b(str4, null, j, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar2, uu5Var, 0, 24960, 110586);
                uu5 uu5Var6 = uu5Var;
                uu5Var6.r(false);
                uu5Var3 = uu5Var6;
            }
            uu5Var3.r(r0);
            r9g.b(tl8.G(leg.J0(yn1.a.a(pr9Var, xe8.w), 0.0f, 0.0f, 6.0f, 0.0f, 11), 0.0f, -2.0f, r0), null, Integer.valueOf(an5Var.a), uu5Var3, 0, 2);
            uu5Var3.r(r0);
            uu5Var2 = uu5Var3;
        } else {
            uu5Var4.b0();
            uu5Var2 = uu5Var4;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((byte) 0, i2, (Object) an5Var, (Object) str, (Object) et5Var, (Object) et5Var2);
        }
    }

    public static void n0(JSONObject jSONObject, Parcel parcel) {
        jSONObject.getClass();
        parcel.writeString(jSONObject.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [int] */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22, types: [int] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [int] */
    /*  JADX ERROR: JadxRuntimeException in pass: CodeShrinkVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type int to ?? for r10v2 ??
        	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
        	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
        	at jadx.core.dex.instructions.args.InsnArg.wrapInstruction(InsnArg.java:139)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.inline(CodeShrinkVisitor.java:212)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkBlock(CodeShrinkVisitor.java:73)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.shrinkMethod(CodeShrinkVisitor.java:48)
        	at jadx.core.dex.visitors.shrink.CodeShrinkVisitor.visit(CodeShrinkVisitor.java:39)
        */
    public static final void o(defpackage.et5 r50, defpackage.gt5 r51, defpackage.gt5 r52, defpackage.wt5 r53, defpackage.vt5 r54, defpackage.xt5 r55, defpackage.gt5 r56, defpackage.zs5 r57, defpackage.uu5 r58, int r59) {
        /*
            Method dump skipped, instruction units count: 840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq4.o(et5, gt5, gt5, wt5, vt5, xt5, gt5, zs5, uu5, int):void");
    }

    public static final void p(v2 v2Var, gt5 gt5Var, uu5 uu5Var, int i2) {
        uu5Var.k0(1294434781);
        int i3 = i2 | (uu5Var.g(v2Var) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16);
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            sr9 sr9VarF = ttf.f(pr9.q, 1.0f);
            boolean z = ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new xw5(v2Var, gt5Var, b2);
                uu5Var.t0(objT);
            }
            gk7.d(sr9VarF, null, null, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 24582, 0, 1006);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yw5(v2Var, gt5Var, i2);
        }
    }

    public static final void q(zw5 zw5Var, gt5 gt5Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i2) {
        uu5Var.k0(330155820);
        int i3 = i2 | (uu5Var.i(zw5Var) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            Object[] objArr = new Object[0];
            pq6 pq6Var = fp7.w;
            boolean zE = uu5Var.e(0) | uu5Var.e(0);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zE || objT == jy1Var) {
                objT = new rm5((byte) 24);
                uu5Var.t0(objT);
            }
            fp7 fp7Var = (fp7) bf3.Y(objArr, pq6Var, (et5) objT, uu5Var, 0);
            v76.h(fp7Var, new Object[0], null, et5Var, uu5Var, 48);
            n4g n4gVar = new n4g();
            sr9 sr9VarD = ttf.d(pr9.q, 1.0f);
            ee0 ee0Var = new ee0(8.0f, true, new ds());
            boolean zI = uu5Var.i(zw5Var) | ((i3 & 112) == 32) | ((i3 & 7168) == 2048);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == jy1Var) {
                objT2 = new sm4((Object) zw5Var, (Object) gt5Var, (Object) et5Var2, (byte) 6);
                uu5Var.t0(objT2);
            }
            uh7.g(n4gVar, sr9VarD, fp7Var, null, 8.0f, ee0Var, null, false, null, (gt5) objT2, uu5Var, 1769520);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5((byte) 2, i2, (Object) zw5Var, (Object) gt5Var, (Object) et5Var, (Object) et5Var2);
        }
    }

    public static final void r(String str, et5 et5Var, uu5 uu5Var, int i2, int i3) {
        et5 et5Var2;
        int i4;
        et5 et5Var3;
        et5 et5Var4;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1589150044);
        int i5 = i2 | (uu5Var2.g(str) ? 4 : 2);
        int i6 = i3 & 2;
        if (i6 != 0) {
            i4 = i5 | 48;
            et5Var2 = et5Var;
        } else {
            et5Var2 = et5Var;
            i4 = i5 | (uu5Var2.i(et5Var2) ? 32 : 16);
        }
        int i7 = i4;
        if (uu5Var2.Y(i7 & 1, (i7 & 19) != 18)) {
            et5 et5Var5 = i6 != 0 ? null : et5Var2;
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9.q);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, i7 & 14, 0, 131066);
            uu5Var2 = uu5Var;
            if (et5Var5 != null) {
                uu5Var2.i0(254937098);
                et5Var4 = et5Var5;
                rpe.y(et5Var4, null, false, null, null, null, lyb.u, uu5Var2, ((i7 >> 3) & 14) | 805306368, 510);
                uu5Var2.r(false);
            } else {
                et5Var4 = et5Var5;
                uu5Var2.i0(255027432);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            et5Var3 = et5Var4;
        } else {
            uu5Var2.b0();
            et5Var3 = et5Var2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ww5(str, et5Var3, i2, i3, (byte) 0);
        }
    }

    public static final void s(et5 et5Var, gt5 gt5Var, cx5 cx5Var, uu5 uu5Var, int i2) {
        int i3;
        cx5 cx5Var2;
        cx5 cx5Var3;
        int i4;
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(-1002433706);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.i(et5Var) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        int i5 = i3 | (uu5Var.i(gt5Var) ? 32 : 16) | 128;
        if (uu5Var.Y(i5 & 1, (i5 & 147) != 146)) {
            uu5Var.d0();
            if ((i2 & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                cx5Var3 = (cx5) d26.R(r1d.a(cx5.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
                i4 = i5 & (-897);
            } else {
                uu5Var.b0();
                i4 = i5 & (-897);
                cx5Var3 = cx5Var;
            }
            int i6 = i4;
            uu5Var.s();
            cx5Var2 = cx5Var3;
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(762531311, new qa0(cx5Var3, zsk.B(cx5Var3.d, uu5Var), gt5Var, false, (byte) 11), uu5Var), uu5Var, (i6 & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
            cx5Var2 = cx5Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zs0(et5Var, gt5Var, cx5Var2, i2);
        }
    }

    public static final void t(uw5 uw5Var, et5 et5Var, uu5 uu5Var, int i2) {
        int i3;
        uu5Var.k0(-1693197169);
        int i4 = (uu5Var.i(uw5Var) ? 4 : 2) | i2 | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i4 & 1, (i4 & 19) != 18)) {
            int i5 = uw5Var.c;
            float f2 = (i5 <= 0 || (i3 = uw5Var.d) <= 0) ? 1.0f : i5 / i3;
            String strD0 = ual.d0(R.string.gif_label, uu5Var);
            String str = uw5Var.b;
            String str2 = uw5Var.f;
            qgl.a(str, xcg.X0(str2) ? strD0 : str2, ayc.q(v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, d26.f(f2, ttf.f(pr9.q, 1.0f), false)), qf2.g(((pl8) uu5Var.k(sl8.a)).a.G, uu5Var), qt.e), false, null, null, et5Var, 15), s73.a, uu5Var, 1572864, 1976);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kj4(uw5Var, et5Var, i2, (byte) 6);
        }
    }

    public static final void u(ued uedVar, String str, uu5 uu5Var, int i2) {
        ued uedVar2;
        uu5 uu5Var2;
        str.getClass();
        uu5Var.k0(-166034923);
        int i3 = (uu5Var.g(uedVar) ? 4 : 2) | i2 | (uu5Var.g(str) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            boolean z = (i3 & 112) == 32;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                z30 z30Var = new z30(16);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                new bf6(str, (byte) 3).j(z30Var);
                efd efdVar = new efd(z30Var.j(), jk8.c0(linkedHashMap));
                uu5Var.t0(efdVar);
                objT = efdVar;
            }
            uedVar2 = uedVar;
            uu5Var2 = uu5Var;
            h7e.D(uedVar2, (efd) objT, null, null, false, 0, 0, uu5Var2, i3 & 14, 62);
        } else {
            uedVar2 = uedVar;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kj4(uedVar2, str, i2, (byte) 8);
        }
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r12v9 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    public static final void v(java.lang.String r40, float r41, defpackage.et5 r42, defpackage.et5 r43, defpackage.sr9 r44, defpackage.uu5 r45, int r46) {
        /*
            Method dump skipped, instruction units count: 1149
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.gq4.v(java.lang.String, float, et5, et5, sr9, uu5, int):void");
    }

    public static final void w(final String str, final List list, final Integer num, final Integer num2, final int i2, final int i3, final ut5 ut5Var, uu5 uu5Var, final int i4) {
        str.getClass();
        list.getClass();
        ut5Var.getClass();
        uu5Var.k0(1125419636);
        int i5 = i4 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(list) ? 32 : 16) | (uu5Var.g(num) ? 256 : 128) | (uu5Var.g(num2) ? 2048 : 1024);
        if ((i4 & 196608) == 0) {
            i5 |= uu5Var.e(i3) ? 131072 : 65536;
        }
        int i6 = i5 | (uu5Var.i(ut5Var) ? 1048576 : 524288);
        if (uu5Var.Y(i6 & 1, (599187 & i6) != 599186)) {
            uu5Var.i0(-803481913);
            final ArrayList arrayList = new ArrayList(rl2.t0(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                vxf vxfVar = (vxf) it.next();
                arrayList.add(new fqc(vxfVar.c, vxfVar.d, g0(q6e.E(vxfVar.a), vxfVar.b, uu5Var, 0)));
            }
            uu5Var.r(false);
            in4.c((i6 & 14) | 384, ul8.N(449774548, new ut5() { // from class: vc5
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    String str2;
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    byte b2 = 2;
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        final Integer num3 = num;
                        boolean zG = uu5Var2.g(num3);
                        final Integer num4 = num2;
                        boolean zG2 = zG | uu5Var2.g(num4);
                        final List list2 = list;
                        boolean zI = zG2 | uu5Var2.i(list2);
                        final ArrayList arrayList2 = arrayList;
                        boolean zI2 = zI | uu5Var2.i(arrayList2);
                        final short s = i2;
                        boolean zE = zI2 | uu5Var2.e(s);
                        final int i7 = i3;
                        boolean zE2 = zE | uu5Var2.e(i7);
                        Object objT = uu5Var2.T();
                        jy1 jy1Var = a13.a;
                        if (zE2 || objT == jy1Var) {
                            gt5 gt5Var = new gt5() { // from class: xc5
                                @Override // defpackage.gt5
                                public final Object j(Object obj3) {
                                    fqc fqcVar = (fqc) obj3;
                                    fqcVar.getClass();
                                    List list3 = zwf.a;
                                    return Boolean.valueOf(zwf.b(num3, num4, (vxf) list2.get(arrayList2.indexOf(fqcVar)), s, i7));
                                }
                            };
                            uu5Var2.t0(gt5Var);
                            objT = gt5Var;
                        }
                        gt5 gt5Var2 = (gt5) objT;
                        if (num3 == null) {
                            if (num4 == null) {
                                str2 = null;
                            } else {
                                str2 = "≤" + num4;
                            }
                        } else if (num4 != null) {
                            str2 = num3 + "–" + num4;
                        } else {
                            str2 = num3 + "+";
                        }
                        ut5 ut5Var2 = ut5Var;
                        boolean zG3 = uu5Var2.g(ut5Var2);
                        Object objT2 = uu5Var2.T();
                        if (zG3 || objT2 == jy1Var) {
                            objT2 = new hg4(ut5Var2, b2);
                            uu5Var2.t0(objT2);
                        }
                        in4.n(arrayList2, gt5Var2, str2, (gt5) objT2, null, uu5Var2, 0);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, null, str);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: wc5
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    gq4.w(str, list, num, num2, i2, i3, ut5Var, (uu5) obj, nal.K(i4 | 1));
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0094  */
    /* JADX WARN: Code duplicated, block: B:36:0x0099  */
    /* JADX WARN: Code duplicated, block: B:39:0x009d  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ae A[LOOP:0: B:42:0x00ac->B:43:0x00ae, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e9  */
    public static final void x(final String str, final int i2, final int i3, final Integer num, final Integer num2, final ut5 ut5Var, uu5 uu5Var, final int i4) {
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        float f2;
        ArrayList arrayList;
        int i5;
        int i6;
        int i7;
        boolean z;
        Object objT;
        str.getClass();
        ut5Var.getClass();
        uu5Var.k0(544052650);
        int i8 = i4 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(num) ? 2048 : 1024) | (uu5Var.g(num2) ? 16384 : 8192) | (uu5Var.i(ut5Var) ? 131072 : 65536);
        if (uu5Var.Y(i8 & 1, (74899 & i8) != 74898)) {
            String strD0 = ual.d0(R.string.filter_preset_any, uu5Var);
            if (num == null) {
                if (num2 != null) {
                    iIntValue = i2;
                }
                ti2 ti2Var = new ti2(i2, i3);
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = i2;
                }
                float f3 = iIntValue2;
                if (num2 != null) {
                    iIntValue3 = num2.intValue();
                } else {
                    iIntValue3 = i3;
                }
                f2 = iIntValue3;
                arrayList = new ArrayList(5);
                i6 = 0;
                for (i5 = 5; i6 < i5; i5 = 5) {
                    arrayList.add(String.valueOf(ul8.Q((((double) ((i3 - i2) * i6)) / 4.0d) + ((double) i2))));
                    i6++;
                    f2 = f2;
                    i8 = i8;
                }
                i7 = i8;
                float f4 = f2;
                if ((i7 & 458752) == 131072) {
                    z = true;
                } else {
                    z = false;
                }
                objT = uu5Var.T();
                if (z || objT == a13.a) {
                    objT = new ut5() { // from class: sc5
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            float fFloatValue = ((Float) obj).floatValue();
                            float fFloatValue2 = ((Float) obj2).floatValue();
                            float f5 = i2;
                            z3g z3gVar = in4.a;
                            ut5Var.p(fFloatValue == f5 ? null : Integer.valueOf(ul8.R(fFloatValue)), fFloatValue2 != ((float) i3) ? Integer.valueOf(ul8.R(fFloatValue2)) : null);
                            return woi.a;
                        }
                    };
                    uu5Var.t0(objT);
                }
                in4.j(str, strD0, ti2Var, f3, f4, arrayList, (ut5) objT, null, uu5Var, i7 & 14);
            } else {
                iIntValue = num.intValue();
            }
            strD0 = iIntValue + "–" + (num2 != null ? num2.intValue() : i3);
            ti2 ti2Var2 = new ti2(i2, i3);
            if (num != null) {
                iIntValue2 = num.intValue();
            } else {
                iIntValue2 = i2;
            }
            float f5 = iIntValue2;
            if (num2 != null) {
                iIntValue3 = num2.intValue();
            } else {
                iIntValue3 = i3;
            }
            f2 = iIntValue3;
            arrayList = new ArrayList(5);
            i6 = 0;
            while (i6 < i5) {
                arrayList.add(String.valueOf(ul8.Q((((double) ((i3 - i2) * i6)) / 4.0d) + ((double) i2))));
                i6++;
                f2 = f2;
                i8 = i8;
            }
            i7 = i8;
            float f6 = f2;
            if ((i7 & 458752) == 131072) {
                z = true;
            } else {
                z = false;
            }
            objT = uu5Var.T();
            if (z) {
                objT = new ut5() { // from class: sc5
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        float fFloatValue = ((Float) obj).floatValue();
                        float fFloatValue2 = ((Float) obj2).floatValue();
                        float f7 = i2;
                        z3g z3gVar = in4.a;
                        ut5Var.p(fFloatValue == f7 ? null : Integer.valueOf(ul8.R(fFloatValue)), fFloatValue2 != ((float) i3) ? Integer.valueOf(ul8.R(fFloatValue2)) : null);
                        return woi.a;
                    }
                };
                uu5Var.t0(objT);
            } else {
                objT = new ut5() { // from class: sc5
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        float fFloatValue = ((Float) obj).floatValue();
                        float fFloatValue2 = ((Float) obj2).floatValue();
                        float f7 = i2;
                        z3g z3gVar = in4.a;
                        ut5Var.p(fFloatValue == f7 ? null : Integer.valueOf(ul8.R(fFloatValue)), fFloatValue2 != ((float) i3) ? Integer.valueOf(ul8.R(fFloatValue2)) : null);
                        return woi.a;
                    }
                };
                uu5Var.t0(objT);
            }
            in4.j(str, strD0, ti2Var2, f5, f6, arrayList, (ut5) objT, null, uu5Var, i7 & 14);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, i2, i3, num, num2, ut5Var, i4) { // from class: tc5
                public final /* synthetic */ String q;
                public final /* synthetic */ short t;
                public final /* synthetic */ int u;
                public final /* synthetic */ Integer v;
                public final /* synthetic */ Integer w;
                public final /* synthetic */ ut5 x;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(433);
                    gq4.x(this.q, this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void y(zwh zwhVar, boolean z, Double d2, et5 et5Var, ut5 ut5Var, gt5 gt5Var, uu5 uu5Var, int i2) {
        int i3;
        uu5Var.k0(-563479447);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.i(zwhVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.g(d2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.i(et5Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var.i(ut5Var) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 131072 : 65536;
        }
        byte b2 = 1;
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            String strE0 = ual.e0(R.string.rate_episode_number, new Object[]{Integer.valueOf(zwhVar.b)}, uu5Var);
            uu5Var.i0(-337857019);
            String str = zwhVar.d;
            et5 et5Var2 = null;
            if (((a3g) uu5Var.k(zc8.a)).a && !z) {
                str = null;
            }
            uu5Var.r(false);
            int i4 = i3 & 7168;
            boolean zI = ((57344 & i3) == 16384) | uu5Var.i(zwhVar) | (i4 == 2048);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zI || objT == jy1Var) {
                objT = new sm4(ut5Var, zwhVar, et5Var, b2);
                uu5Var.t0(objT);
            }
            gt5 gt5Var2 = (gt5) objT;
            if (d2 != null) {
                uu5Var.i0(-1883269303);
                boolean zI2 = ((458752 & i3) == 131072) | uu5Var.i(zwhVar) | (i4 == 2048);
                Object objT2 = uu5Var.T();
                if (zI2 || objT2 == jy1Var) {
                    objT2 = new u01((Object) gt5Var, (Object) zwhVar, (Object) et5Var, (byte) 17);
                    uu5Var.t0(objT2);
                }
                et5Var2 = (et5) objT2;
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1883154851);
                uu5Var.r(false);
            }
            ktc.c(strE0, str, d2, et5Var, gt5Var2, et5Var2, 0L, 0L, uu5Var, i3 & 8064, 192);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qf1((Object) zwhVar, z, (Object) d2, (Object) et5Var, (qt5) ut5Var, (Object) gt5Var, i2, (byte) 4);
        }
    }

    public static final void z(qx3 qx3Var, v2 v2Var, int i2, uu5 uu5Var, int i3) {
        int i4;
        uu5Var.k0(-51344615);
        if ((i3 & 6) == 0) {
            i4 = (uu5Var.g(qx3Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        byte b2 = 16;
        if ((i3 & 48) == 0) {
            i4 |= uu5Var.i(v2Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= uu5Var.e(i2) ? 256 : 128;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            Integer numValueOf = Integer.valueOf(i2);
            boolean zI = ((i4 & 896) == 256) | uu5Var.i(v2Var);
            int i5 = i4 & 14;
            boolean z = zI | (i5 == 4);
            Object objT = uu5Var.T();
            ja3 ja3Var = null;
            jy1 jy1Var = a13.a;
            if (z || objT == jy1Var) {
                objT = new p12(i2, v2Var, qx3Var, (ja3) null);
                uu5Var.t0(objT);
            }
            jn4.h((ut5) objT, uu5Var, numValueOf);
            Integer numValueOf2 = Integer.valueOf(v2Var.b());
            boolean zI2 = uu5Var.i(v2Var) | (i5 == 4);
            Object objT2 = uu5Var.T();
            if (zI2 || objT2 == jy1Var) {
                objT2 = new n93(b2, ja3Var, v2Var, qx3Var);
                uu5Var.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var, numValueOf2);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a20((Object) qx3Var, (Object) v2Var, i2, i3, (byte) 2);
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                if (this instanceof eq4) {
                    return "Endian.Big";
                }
                if (this instanceof fq4) {
                    return "Endian.Little";
                }
                qp3.c();
                return null;
            default:
                return super.toString();
        }
    }
}
