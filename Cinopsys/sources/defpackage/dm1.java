package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.util.TypedValue;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import com.cinopsys.movieshows.R;
import java.io.IOException;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public abstract class dm1 {
    public static final zk4 a = new zk4(new wg((byte) 18), (byte) 1);
    public static final float b = 8.0f;
    public static final float c = 48.0f;
    public static final float d = 24.0f;
    public static final float e = 64.0f;
    public static final float f = 80.0f;
    public static final float g = 32.0f;
    public static final float h = 24.0f;
    public static final float i = 420.0f;
    public static final float j = 10.0f;
    public static final float k = 28.0f;
    public static final float l = 2.0f;
    public static final float m = 32.0f;

    public static final void a(final sm1 sm1Var, final gt5 gt5Var, final em1 em1Var, final ea6 ea6Var, String str, String str2, boolean z, final gt5 gt5Var2, v2 v2Var, final sh9 sh9Var, ze zeVar, et5 et5Var, et5 et5Var2, et5 et5Var3, et5 et5Var4, et5 et5Var5, float f2, final sr9 sr9Var, uu5 uu5Var, final int i2, final int i3, final int i4) {
        String str3;
        int i5;
        String str4;
        int i6;
        boolean z2;
        int i7;
        v2 v2Var2;
        int i8;
        ze zeVar2;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        uu5 uu5Var2;
        final et5 et5Var6;
        final et5 et5Var7;
        final et5 et5Var8;
        final float f3;
        final ze zeVar3;
        final String str5;
        final String str6;
        final et5 et5Var9;
        final v2 v2Var3;
        final boolean z3;
        final et5 et5Var10;
        et5 et5Var11;
        et5 et5Var12;
        float fA;
        final et5 et5Var13;
        final et5 et5Var14;
        final et5 et5Var15;
        final boolean z4;
        final et5 et5Var16;
        final et5 et5Var17;
        Object obj;
        boolean z5;
        final e4a e4aVar;
        int i15;
        sm1Var.getClass();
        gt5Var.getClass();
        ea6Var.getClass();
        uu5Var.k0(-845696945);
        int i16 = (uu5Var.e(sm1Var.ordinal()) ? 4 : 2) | i2;
        if ((i2 & 48) == 0) {
            i16 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i16 |= uu5Var.g(em1Var) ? 256 : 128;
        }
        int i17 = i4 & 16;
        if (i17 != 0) {
            i5 = i16 | 24576;
            str3 = str;
        } else {
            str3 = str;
            i5 = i16 | (uu5Var.g(str3) ? 16384 : 8192);
        }
        int i18 = i4 & 32;
        if (i18 != 0) {
            i6 = i5 | 196608;
            str4 = str2;
        } else {
            str4 = str2;
            i6 = i5 | (uu5Var.g(str4) ? 131072 : 65536);
        }
        int i19 = i4 & 64;
        int i20 = 524288;
        if (i19 != 0) {
            i7 = i6 | 1572864;
            z2 = z;
        } else {
            z2 = z;
            i7 = i6 | (uu5Var.h(z2) ? 1048576 : 524288);
        }
        if ((i2 & 12582912) == 0) {
            i7 |= uu5Var.i(gt5Var2) ? 8388608 : 4194304;
        }
        int i21 = i4 & 256;
        if (i21 != 0) {
            i8 = i7 | 100663296;
            v2Var2 = v2Var;
        } else {
            v2Var2 = v2Var;
            i8 = i7 | (uu5Var.g(v2Var2) ? 67108864 : 33554432);
        }
        int i22 = i8 | (uu5Var.e(sh9Var == null ? -1 : sh9Var.ordinal()) ? 536870912 : 268435456);
        int i23 = i4 & 1024;
        if (i23 != 0) {
            i9 = i3 | 6;
            zeVar2 = zeVar;
        } else {
            zeVar2 = zeVar;
            i9 = i3 | (uu5Var.i(zeVar2) ? 4 : 2);
        }
        int i24 = i4 & 2048;
        if (i24 != 0) {
            i10 = i9 | 48;
        } else {
            i10 = i9 | (uu5Var.i(et5Var) ? 32 : 16);
        }
        int i25 = i10;
        int i26 = i4 & 4096;
        if (i26 != 0) {
            i11 = i25 | 384;
        } else {
            i11 = i25 | (uu5Var.i(et5Var2) ? 256 : 128);
        }
        int i27 = i4 & 8192;
        if (i27 != 0) {
            i12 = i11 | 3072;
        } else {
            i12 = i11 | (uu5Var.i(et5Var3) ? 2048 : 1024);
        }
        int i28 = i4 & 16384;
        if (i28 != 0) {
            i13 = i12 | 24576;
        } else {
            i13 = i12 | (uu5Var.i(et5Var4) ? 16384 : 8192);
        }
        int i29 = i4 & 32768;
        if (i29 != 0) {
            i14 = i13 | 196608;
        } else {
            i14 = i13 | (uu5Var.i(et5Var5) ? 131072 : 65536);
        }
        if ((i3 & 1572864) == 0) {
            if ((i4 & 65536) == 0 && uu5Var.d(f2)) {
                i20 = 1048576;
            }
            i14 |= i20;
        }
        int i30 = i14 | (uu5Var.g(sr9Var) ? 8388608 : 4194304);
        if (uu5Var.Y(i22 & 1, ((i22 & 306783379) == 306783378 && (i30 & 4793491) == 4793490) ? false : true)) {
            uu5Var.d0();
            int i31 = i2 & 1;
            jy1 jy1Var = a13.a;
            if (i31 == 0 || uu5Var.D()) {
                if (i17 != 0) {
                    str3 = null;
                }
                if (i18 != 0) {
                    str4 = null;
                }
                if (i19 != 0) {
                    z2 = false;
                }
                v2 v2VarW = i21 != 0 ? ayc.W(sh9.q, sh9.t) : v2Var2;
                if (i23 != 0) {
                    zeVar2 = null;
                }
                if (i24 != 0) {
                    Object objT = uu5Var.T();
                    if (objT == jy1Var) {
                        objT = new wg((byte) 16);
                        uu5Var.t0(objT);
                    }
                    et5Var11 = (et5) objT;
                } else {
                    et5Var11 = et5Var;
                }
                if (i26 != 0) {
                    Object objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = new wg((byte) 17);
                        uu5Var.t0(objT2);
                    }
                    et5Var12 = (et5) objT2;
                } else {
                    et5Var12 = et5Var2;
                }
                et5 et5Var18 = i27 != 0 ? null : et5Var3;
                et5 et5Var19 = i28 != 0 ? null : et5Var4;
                et5 et5Var20 = i29 != 0 ? null : et5Var5;
                if ((i4 & 65536) != 0) {
                    WeakHashMap weakHashMap = mak.w;
                    fA = nal.c(e9e.j(uu5Var).e, uu5Var).a();
                    i30 &= -3670017;
                } else {
                    fA = f2;
                }
                et5Var13 = et5Var11;
                et5Var14 = et5Var12;
                et5Var15 = et5Var18;
                z4 = z2;
                et5Var16 = et5Var19;
                et5Var17 = et5Var20;
                v2Var2 = v2VarW;
            } else {
                uu5Var.b0();
                if ((i4 & 65536) != 0) {
                    i30 &= -3670017;
                }
                et5Var13 = et5Var;
                et5Var14 = et5Var2;
                et5Var15 = et5Var3;
                et5Var16 = et5Var4;
                et5Var17 = et5Var5;
                fA = f2;
                z4 = z2;
            }
            uu5Var.s();
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = tl8.B(yhb.a);
                uu5Var.t0(objT3);
            }
            final e4a e4aVar2 = (e4a) objT3;
            Object objT4 = uu5Var.T();
            if (objT4 == jy1Var) {
                objT4 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT4);
            }
            final e4a e4aVar3 = (e4a) objT4;
            final ze zeVarM = tl8.M(zeVar2, uu5Var, i30 & 14);
            float f4 = fA;
            zz zzVarB = b00.b(((Boolean) em1Var.a.getValue()).booleanValue() ? 1.0f : 0.0f, ayc.e0(1.0f, 500.0f, null, 4), "navBarMinimize", null, uu5Var, 3120, 20);
            final boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            zk4 zk4Var = sl8.a;
            final long j2 = ((pl8) uu5Var.k(zk4Var)).a.p;
            final v2 v2Var4 = v2Var2;
            final long j3 = ((pl8) uu5Var.k(zk4Var)).a.B;
            final e4a e4aVarN = tl8.N(uu5Var.k(x13.h), uu5Var);
            final boolean z6 = uu5Var.k(x13.j) == eh7.t;
            boolean zG = uu5Var.g(e4aVarN);
            Object objT5 = uu5Var.T();
            if (zG || objT5 == jy1Var) {
                objT5 = new sl1(e4aVarN, (byte) 0);
                uu5Var.t0(objT5);
            }
            final et5 et5Var21 = (et5) objT5;
            final zz zzVarB2 = b00.b(((aib) e4aVar2.getValue()) instanceof zhb ? 1.0f : 0.0f, ayc.o0(100, 0, null, 6), "swipeProgress", null, uu5Var, 3120, 20);
            int iIndexOf = sm1.x.indexOf(sm1Var);
            if (iIndexOf < 0) {
                iIndexOf = 0;
            }
            Object objT6 = uu5Var.T();
            if (objT6 == jy1Var) {
                objT6 = bf3.a(iIndexOf);
                uu5Var.t0(objT6);
            }
            final yz yzVar = (yz) objT6;
            int i32 = iIndexOf;
            e4a e4aVarN2 = tl8.N(Boolean.valueOf(((aib) e4aVar2.getValue()) instanceof zhb), uu5Var);
            Object objT7 = uu5Var.T();
            if (objT7 == jy1Var) {
                objT7 = jn4.B(uu5Var);
                uu5Var.t0(objT7);
            }
            final hc3 hc3Var = (hc3) objT7;
            Object objT8 = uu5Var.T();
            if (objT8 == jy1Var) {
                objT8 = new c4b(-1);
                uu5Var.t0(objT8);
            }
            final c4b c4bVar = (c4b) objT8;
            Object objT9 = uu5Var.T();
            if (objT9 == jy1Var) {
                obj = new u97[1];
                uu5Var.t0(obj);
            } else {
                obj = objT9;
            }
            final u97[] u97VarArr = (u97[]) obj;
            Integer numValueOf = Integer.valueOf(i32);
            Object objT10 = uu5Var.T();
            if (objT10 == jy1Var) {
                objT10 = new tf1(c4bVar, null, (byte) 1);
                uu5Var.t0(objT10);
            }
            jn4.h((ut5) objT10, uu5Var, numValueOf);
            int iH = c4bVar.h() >= 0 ? c4bVar.h() : i32;
            Integer numValueOf2 = Integer.valueOf(iH);
            boolean zI = uu5Var.i(yzVar) | uu5Var.e(iH);
            Object objT11 = uu5Var.T();
            if (zI || objT11 == jy1Var) {
                objT11 = new hl0(yzVar, iH, null, (byte) 1);
                uu5Var.t0(objT11);
            }
            jn4.i(yzVar, numValueOf2, (ut5) objT11, uu5Var);
            boolean z7 = zeVar2 != 0;
            Boolean boolValueOf = Boolean.valueOf(z7);
            Boolean bool = (Boolean) e4aVarN2.getValue();
            bool.getClass();
            boolean zH = uu5Var.h(z7) | uu5Var.g(e4aVarN2);
            Object objT12 = uu5Var.T();
            if (zH || objT12 == jy1Var) {
                boolean z8 = z7;
                objT12 = new xl1(z8, e4aVarN2, e4aVar3, null, (byte) 0);
                z5 = z8;
                e4aVar = e4aVarN2;
                uu5Var.t0(objT12);
            } else {
                e4aVar = e4aVarN2;
                z5 = z7;
            }
            jn4.i(boolValueOf, bool, (ut5) objT12, uu5Var);
            tji tjiVarO0 = ayc.o0(300, 0, ol4.a, 2);
            final zz zzVarB3 = b00.b(z5 ? 1.0f : 0.0f, tjiVarO0, "checkInPresence", null, uu5Var, 3072, 20);
            final zz zzVarB4 = b00.b((z5 && !((Boolean) e4aVar.getValue()).booleanValue() && ((Boolean) e4aVar3.getValue()).booleanValue()) ? 1.0f : 0.0f, tjiVarO0, "checkInExpand", null, uu5Var, 3072, 20);
            Object objT13 = uu5Var.T();
            if (objT13 == jy1Var) {
                i15 = 2;
                objT13 = gzf.a(new bf0(em1Var, (byte) 2));
                uu5Var.t0(objT13);
            } else {
                i15 = 2;
            }
            final d5g d5gVar = (d5g) objT13;
            sr9 sr9VarJ0 = leg.J0(leg.H0(ttf.f(sr9Var, 1.0f), h, 0.0f, i15), 0.0f, 0.0f, 0.0f, f4 + 16.0f + 0.0f, 7);
            int i33 = (i22 & 896) ^ 384;
            boolean zG2 = uu5Var.g(zzVarB) | ((i33 > 256 && uu5Var.g(em1Var)) || (i22 & 384) == 256);
            Object objT14 = uu5Var.T();
            if (zG2 || objT14 == jy1Var) {
                objT14 = new ju0(em1Var, zzVarB, (byte) 3);
                uu5Var.t0(objT14);
            }
            sr9 sr9VarZ = ick.Z(sr9VarJ0, (gt5) objT14);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var, 48);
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
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            sr9 sr9VarH = ttf.h(ttf.f(ttf.v(pr9.q, 0.0f, i, 1), 1.0f - (((Number) zzVarB2.getValue()).floatValue() * 0.28f)), e);
            boolean z9 = (i33 > 256 && uu5Var.g(em1Var)) || (i22 & 384) == 256;
            Object objT15 = uu5Var.T();
            if (z9 || objT15 == jy1Var) {
                objT15 = new d2(em1Var, (byte) 4);
                uu5Var.t0(objT15);
            }
            final int i34 = iH;
            final String str7 = str3;
            final String str8 = str4;
            qt.a(ayc.S(sr9VarH, (gt5) objT15), null, ul8.N(2014632707, new vt5() { // from class: tl1
                /* JADX WARN: Code duplicated, block: B:100:0x04cf  */
                /* JADX WARN: Code duplicated, block: B:103:0x04eb  */
                /* JADX WARN: Code duplicated, block: B:105:0x04f5  */
                /* JADX WARN: Code duplicated, block: B:106:0x0504  */
                /* JADX WARN: Code duplicated, block: B:109:0x051b  */
                /* JADX WARN: Code duplicated, block: B:113:0x052f  */
                /* JADX WARN: Code duplicated, block: B:179:0x0591 A[SYNTHETIC] */
                /* JADX WARN: Code duplicated, block: B:74:0x037f  */
                /* JADX WARN: Code duplicated, block: B:77:0x03a5  */
                /* JADX WARN: Code duplicated, block: B:78:0x03c3  */
                /* JADX WARN: Code duplicated, block: B:81:0x03e8  */
                /* JADX WARN: Code duplicated, block: B:84:0x042d  */
                /* JADX WARN: Code duplicated, block: B:85:0x0431  */
                /* JADX WARN: Code duplicated, block: B:89:0x0451  */
                /* JADX WARN: Code duplicated, block: B:91:0x0459  */
                /* JADX WARN: Code duplicated, block: B:93:0x0465  */
                /* JADX WARN: Code duplicated, block: B:95:0x046a  */
                @Override // defpackage.vt5
                public final Object g(Object obj2, Object obj3, Object obj4) {
                    sh9 sh9Var2;
                    boolean z10;
                    v2<sh9> v2Var5;
                    boolean z11;
                    sr9 sr9VarD;
                    e00 e00Var;
                    jy1 jy1Var2;
                    za7 za7Var;
                    sh9 sh9Var3;
                    yn1 yn1Var;
                    qg1 qg1Var;
                    e00 e00Var2;
                    e00 e00Var3;
                    float f5;
                    rg1 rg1Var;
                    final zz zzVar;
                    pr9 pr9Var;
                    jy1 jy1Var3;
                    yn1 yn1Var2;
                    boolean z12;
                    boolean z13;
                    int i35;
                    jy1 jy1Var4;
                    tl1 tl1Var;
                    yz yzVar2;
                    boolean zI2;
                    Object objT16;
                    int i36;
                    long jC;
                    Object objT17;
                    final d4b d4bVar;
                    long jA;
                    qg1 qg1Var2;
                    ws4 ws4Var;
                    Iterator it;
                    int i37;
                    Object next;
                    int i38;
                    final sm1 sm1Var2;
                    ws4 ws4Var2;
                    boolean z14;
                    final et5 et5Var22;
                    final e4a e4aVar4;
                    final sm1 sm1Var3;
                    final u97[] u97VarArr2;
                    final gt5 gt5Var3;
                    final hc3 hc3Var2;
                    boolean zI3;
                    Object objT18;
                    final long j4;
                    et5 et5Var23;
                    et5 et5Var24;
                    et5 et5Var25;
                    boolean zG3;
                    Object objT19;
                    boolean z15;
                    e00 e00Var4 = akd.w;
                    e00 e00Var5 = akd.z;
                    e00 e00Var6 = akd.x;
                    e00 e00Var7 = akd.y;
                    ao1 ao1Var = (ao1) obj2;
                    uu5 uu5Var3 = (uu5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    ce0 ce0Var = jn4.a;
                    qg1 qg1Var3 = xe8.E;
                    float f6 = dm1.e;
                    rg1 rg1Var2 = xe8.x;
                    ao1Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var3.g(ao1Var) ? 4 : 2;
                    }
                    boolean z16 = true;
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        float fC = ao1Var.c();
                        float f7 = dm1.b;
                        float f8 = (fC - ((2.0f * f7) + 0.0f)) + 0.0f;
                        float f9 = e77.f;
                        zz zzVar2 = zzVarB4;
                        float fP = ayc.P(f9, f8, ((Number) zzVar2.getValue()).floatValue());
                        final zz zzVar3 = zzVarB3;
                        float fFloatValue = (((Number) zzVar3.getValue()).floatValue() * fP) + 0.0f;
                        float f10 = ((cf4) zsk.r(new cf4((f8 - ((((Number) zzVar3.getValue()).floatValue() * f9) + 0.0f)) + 0.0f), new cf4(0.0f))).q;
                        final float fFloatValue2 = ((1.0f - ((Number) zzVar3.getValue()).floatValue()) * ((-fFloatValue) + 0.0f)) + 0.0f;
                        float fFloatValue3 = ((Number) zzVar2.getValue()).floatValue() / 0.6f;
                        if (fFloatValue3 > 1.0f) {
                            fFloatValue3 = 1.0f;
                        }
                        final float f11 = (f10 * fFloatValue3) + 0.0f;
                        final float fB = ee6.b(1.0f, fFloatValue3, 0.4f, 0.0f, 1.0f);
                        v2 v2Var6 = v2Var4;
                        int iB = v2Var6.b();
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarD2 = ttf.d(pr9Var2, 1.0f);
                        float f12 = dm1.g;
                        sr9 sr9VarH0 = leg.H0(n86.k(dtk.g(sr9VarD2, khd.b(f12)), ea6Var, ((Boolean) d5gVar.getValue()).booleanValue(), f12, j2, j3, uu5Var3, 3072), f7, 0.0f, 2);
                        rg1 rg1Var3 = xe8.u;
                        wa9 wa9VarC = tn1.c(rg1Var3, false);
                        int iHashCode2 = Long.hashCode(uu5Var3.U);
                        scb scbVarM2 = uu5Var3.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarH0);
                        u03.d.getClass();
                        uu5Var3.m0();
                        boolean z17 = uu5Var3.T;
                        za7 za7Var2 = ci7.l0;
                        if (z17) {
                            uu5Var3.l(za7Var2);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var7, uu5Var3, wa9VarC);
                        tl8.P(e00Var6, uu5Var3, scbVarM2);
                        tb2.x(iHashCode2, uu5Var3, e00Var5, uu5Var3);
                        tl8.P(e00Var4, uu5Var3, sr9VarF1);
                        sr9 sr9VarD3 = ttf.d(pr9Var2, 1.0f);
                        wa9 wa9VarC2 = tn1.c(rg1Var3, false);
                        int iHashCode3 = Long.hashCode(uu5Var3.U);
                        scb scbVarM3 = uu5Var3.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarD3);
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(za7Var2);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var7, uu5Var3, wa9VarC2);
                        tl8.P(e00Var6, uu5Var3, scbVarM3);
                        tb2.x(iHashCode3, uu5Var3, e00Var5, uu5Var3);
                        tl8.P(e00Var4, uu5Var3, sr9VarF2);
                        e4a e4aVar5 = e4aVar2;
                        aib aibVar = (aib) e4aVar5.getValue();
                        zhb zhbVar = aibVar instanceof zhb ? (zhb) aibVar : null;
                        sh9 sh9Var4 = sh9Var;
                        if (zhbVar == null || (sh9Var2 = zhbVar.a) == null) {
                            sh9Var2 = sh9Var4;
                        }
                        rg1 rg1Var4 = xe8.z;
                        yn1 yn1Var3 = yn1.a;
                        sr9 sr9VarH2 = ttf.h(ttf.o(yn1Var3.a(pr9Var2, rg1Var4), f10), f6);
                        final boolean z18 = z6;
                        sh9 sh9Var5 = sh9Var2;
                        boolean zH2 = uu5Var3.h(z18) | uu5Var3.d(f11) | uu5Var3.d(fB);
                        Object objT20 = uu5Var3.T();
                        jy1 jy1Var5 = a13.a;
                        if (zH2 || objT20 == jy1Var5) {
                            objT20 = new gt5() { // from class: vl1
                                @Override // defpackage.gt5
                                public final Object j(Object obj5) {
                                    xcd xcdVar = (xcd) obj5;
                                    xcdVar.getClass();
                                    boolean z19 = z18;
                                    float f13 = f11;
                                    if (z19) {
                                        f13 = 0.0f + (-f13);
                                    }
                                    xcdVar.w(xcdVar.K.b() * f13);
                                    xcdVar.c(fB);
                                    return woi.a;
                                }
                            };
                            uu5Var3.t0(objT20);
                        }
                        sr9 sr9VarZ2 = ick.Z(sr9VarH2, (gt5) objT20);
                        gt5 gt5Var4 = gt5Var2;
                        if (gt5Var4 != null) {
                            uu5Var3.i0(118897059);
                            Object[] objArr = {v2Var6, sh9Var4, Boolean.valueOf(z18)};
                            z10 = z18;
                            boolean zE = uu5Var3.e(sh9Var4.ordinal()) | uu5Var3.g(v2Var6) | uu5Var3.h(z18) | uu5Var3.e(iB);
                            et5 et5Var26 = et5Var21;
                            boolean zG4 = zE | uu5Var3.g(et5Var26) | uu5Var3.g(gt5Var4);
                            Object objT21 = uu5Var3.T();
                            if (zG4 || objT21 == jy1Var5) {
                                v2Var5 = v2Var6;
                                objT21 = new am1(sh9Var4, gt5Var4, e4aVar5, v2Var5, z10, iB, et5Var26);
                                uu5Var3.t0(objT21);
                            } else {
                                v2Var5 = v2Var6;
                            }
                            sr9VarD = rjg.d(pr9Var2, objArr, (PointerInputEventHandler) objT21);
                            z11 = false;
                            uu5Var3.r(false);
                        } else {
                            z10 = z18;
                            v2Var5 = v2Var6;
                            z11 = false;
                            uu5Var3.i0(121342587);
                            uu5Var3.r(false);
                            sr9VarD = pr9Var2;
                        }
                        sr9 sr9VarK = sr9VarZ2.K(sr9VarD);
                        wa9 wa9VarC3 = tn1.c(rg1Var3, z11);
                        int iHashCode4 = Long.hashCode(uu5Var3.U);
                        scb scbVarM4 = uu5Var3.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var3, sr9VarK);
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(za7Var2);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var7, uu5Var3, wa9VarC3);
                        tl8.P(e00Var6, uu5Var3, scbVarM4);
                        tb2.x(iHashCode4, uu5Var3, e00Var5, uu5Var3);
                        tl8.P(e00Var4, uu5Var3, sr9VarF3);
                        zz zzVar4 = zzVarB2;
                        if (((Number) zzVar4.getValue()).floatValue() < 1.0f) {
                            uu5Var3.i0(1999224550);
                            float f13 = f6;
                            yn1 yn1Var4 = yn1Var3;
                            sr9 sr9VarA = yn1Var4.a(ttf.h(ttf.f(pr9Var2, 1.0f), f13), rg1Var2);
                            boolean zG5 = uu5Var3.g(zzVar4);
                            Object objT22 = uu5Var3.T();
                            if (zG5 || objT22 == jy1Var5) {
                                objT22 = new cb(zzVar4, (byte) 11);
                                uu5Var3.t0(objT22);
                            }
                            sr9 sr9VarZ3 = ick.Z(sr9VarA, (gt5) objT22);
                            wa9 wa9VarC4 = tn1.c(rg1Var3, false);
                            int iHashCode5 = Long.hashCode(uu5Var3.U);
                            scb scbVarM5 = uu5Var3.m();
                            sr9 sr9VarF4 = v7h.f0(uu5Var3, sr9VarZ3);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(za7Var2);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var7, uu5Var3, wa9VarC4);
                            tl8.P(e00Var6, uu5Var3, scbVarM5);
                            tb2.x(iHashCode5, uu5Var3, e00Var5, uu5Var3);
                            tl8.P(e00Var4, uu5Var3, sr9VarF4);
                            ws4 ws4Var3 = sm1.x;
                            int iB2 = ws4Var3.b();
                            sr9 sr9VarB = yn1Var4.b(pr9Var2);
                            boolean zD = uu5Var3.d(f10) | uu5Var3.e(iB2);
                            Object objT23 = uu5Var3.T();
                            if (zD) {
                                jy1Var4 = jy1Var5;
                            } else {
                                jy1Var4 = jy1Var5;
                                if (objT23 != jy1Var4) {
                                }
                                gt5 gt5Var5 = (gt5) objT23;
                                tl1Var = this;
                                yzVar2 = yzVar;
                                zI2 = uu5Var3.i(yzVar2);
                                objT16 = uu5Var3.T();
                                if (zI2 || objT16 == jy1Var4) {
                                    objT16 = new f6(yzVar2, (byte) 7);
                                    uu5Var3.t0(objT16);
                                }
                                sr9 sr9VarG = dtk.g(qt.J(sr9VarB, new nb(gt5Var5, (ut5) objT16, (byte) 12)), khd.b(dm1.d));
                                if (zBooleanValue) {
                                    uu5Var3.i0(698889932);
                                    jC = wl2.c(0.16f, ((pl8) uu5Var3.k(sl8.a)).a.q);
                                    i36 = 0;
                                    uu5Var3.r(false);
                                } else {
                                    i36 = 0;
                                    uu5Var3.i0(699059409);
                                    jC = ((pl8) uu5Var3.k(sl8.a)).a.a;
                                    uu5Var3.r(false);
                                }
                                tn1.a(i36, uu5Var3, v76.w(sr9VarG, jC, qt.e));
                                objT17 = uu5Var3.T();
                                if (objT17 == jy1Var4) {
                                    objT17 = new d4b(0L);
                                    uu5Var3.t0(objT17);
                                }
                                d4bVar = (d4b) objT17;
                                jA = ((fzi) uu5Var3.k(x13.p)).a();
                                sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
                                qg1Var2 = qg1Var3;
                                xhd xhdVarA = uhd.a(ce0Var, qg1Var2, uu5Var3, 48);
                                ws4Var = ws4Var3;
                                int iHashCode6 = Long.hashCode(uu5Var3.U);
                                scb scbVarM6 = uu5Var3.m();
                                sr9 sr9VarF5 = v7h.f0(uu5Var3, sr9VarF);
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    uu5Var3.l(za7Var2);
                                } else {
                                    uu5Var3.w0();
                                }
                                tl8.P(e00Var7, uu5Var3, xhdVarA);
                                tl8.P(e00Var6, uu5Var3, scbVarM6);
                                tb2.x(iHashCode6, uu5Var3, e00Var5, uu5Var3);
                                tl8.P(e00Var4, uu5Var3, sr9VarF5);
                                uu5Var3.i0(-239757996);
                                it = ws4Var.iterator();
                                i37 = 0;
                                while (it.hasNext()) {
                                    next = it.next();
                                    i38 = i37 + 1;
                                    if (i37 >= 0) {
                                        bn1.b0();
                                        throw null;
                                    }
                                    sm1Var2 = (sm1) next;
                                    ws4Var2 = ws4Var;
                                    if (ws4Var2.get(i34) == sm1Var2) {
                                        z14 = z16;
                                    } else {
                                        z14 = false;
                                    }
                                    Iterator it2 = it;
                                    boolean zE2 = uu5Var3.e(sm1Var2.ordinal());
                                    et5Var22 = et5Var17;
                                    boolean zG6 = zE2 | uu5Var3.g(et5Var22) | uu5Var3.f(jA);
                                    e4aVar4 = e4aVarN;
                                    boolean zG7 = zG6 | uu5Var3.g(e4aVar4);
                                    sm1Var3 = sm1Var;
                                    boolean zE3 = zG7 | uu5Var3.e(sm1Var3.ordinal());
                                    u97VarArr2 = u97VarArr;
                                    boolean zI4 = zE3 | uu5Var3.i(u97VarArr2);
                                    gt5Var3 = gt5Var;
                                    boolean zG8 = zI4 | uu5Var3.g(gt5Var3) | uu5Var3.e(i37);
                                    hc3Var2 = hc3Var;
                                    zI3 = zG8 | uu5Var3.i(hc3Var2);
                                    objT18 = uu5Var3.T();
                                    if (!zI3 || objT18 == jy1Var4) {
                                        final c4b c4bVar2 = c4bVar;
                                        final int i39 = i37;
                                        j4 = jA;
                                        objT18 = new et5() { // from class: ml1
                                            @Override // defpackage.et5
                                            public final Object b() {
                                                gu3 gu3Var = gu3.a;
                                                long jW = gu3.w();
                                                sm1 sm1Var4 = sm1Var2;
                                                et5 et5Var27 = et5Var22;
                                                d4b d4bVar2 = d4bVar;
                                                sm1 sm1Var5 = sm1.v;
                                                boolean z19 = sm1Var4 == sm1Var5 && et5Var27 != null && jW - d4bVar2.h() < j4;
                                                if (sm1Var4 == sm1Var5) {
                                                    if (z19) {
                                                        jW = 0;
                                                    }
                                                    d4bVar2.i(jW);
                                                }
                                                if (z19) {
                                                    ((l76) e4aVar4.getValue()).a(16);
                                                    et5Var27.b();
                                                } else {
                                                    sm1 sm1Var6 = sm1Var3;
                                                    u97[] u97VarArr3 = u97VarArr2;
                                                    gt5 gt5Var6 = gt5Var3;
                                                    c4b c4bVar3 = c4bVar2;
                                                    if (sm1Var4 == sm1Var6) {
                                                        u97 u97Var = u97VarArr3[0];
                                                        if (u97Var != null) {
                                                            u97Var.l(null);
                                                        }
                                                        c4bVar3.i(-1);
                                                        gt5Var6.j(sm1Var4);
                                                    } else {
                                                        u97 u97Var2 = u97VarArr3[0];
                                                        if (u97Var2 != null) {
                                                            u97Var2.l(null);
                                                        }
                                                        int i40 = i39;
                                                        c4bVar3.i(i40);
                                                        u97VarArr3[0] = i53.A(hc3Var2, null, null, new bm1(gt5Var6, sm1Var4, i40, c4bVar3, null, (byte) 0), 3);
                                                    }
                                                }
                                                return woi.a;
                                            }
                                        };
                                        uu5Var3.t0(objT18);
                                    } else {
                                        j4 = jA;
                                    }
                                    et5Var23 = (et5) objT18;
                                    if (sm1Var2 == sm1.v) {
                                        uu5Var3.i0(-1465656619);
                                        et5Var25 = et5Var16;
                                        if (et5Var25 == null) {
                                            uu5Var3.i0(-1465656620);
                                            z15 = false;
                                            uu5Var3.r(false);
                                            et5Var24 = null;
                                        } else {
                                            uu5Var3.i0(-1465656619);
                                            zG3 = uu5Var3.g(r59) | uu5Var3.g(et5Var25);
                                            objT19 = uu5Var3.T();
                                            if (zG3 || objT19 == jy1Var4) {
                                                objT19 = new pa0(et5Var25, e4aVar4, (byte) 4);
                                                uu5Var3.t0(objT19);
                                            }
                                            et5Var24 = (et5) objT19;
                                            z15 = false;
                                            uu5Var3.r(false);
                                        }
                                        uu5Var3.r(z15);
                                    } else {
                                        et5Var23 = et5Var23;
                                        uu5Var3.i0(-1465265585);
                                        uu5Var3.r(false);
                                        et5Var24 = null;
                                    }
                                    jy1 jy1Var6 = jy1Var4;
                                    qg1 qg1Var4 = qg1Var2;
                                    boolean z19 = z16;
                                    dm1.b(sm1Var2, z14, str7, str8, z4, et5Var23, et5Var24, new xj7(1.0f, z19), uu5Var3, 0);
                                    tl1Var = this;
                                    qg1Var2 = qg1Var4;
                                    z16 = z19;
                                    e00Var5 = e00Var5;
                                    e00Var6 = e00Var6;
                                    it = it2;
                                    ws4Var = ws4Var2;
                                    i37 = i38;
                                    jA = j4;
                                    za7Var2 = za7Var2;
                                    jy1Var4 = jy1Var6;
                                    yn1Var4 = yn1Var4;
                                    f13 = f13;
                                    e00Var4 = e00Var4;
                                    sh9Var5 = sh9Var5;
                                }
                                e00Var = e00Var6;
                                za7Var = za7Var2;
                                jy1Var2 = jy1Var4;
                                qg1Var = qg1Var2;
                                sh9Var3 = sh9Var5;
                                yn1Var = yn1Var4;
                                boolean z20 = z16;
                                e00Var2 = e00Var4;
                                e00Var3 = e00Var5;
                                f5 = f13;
                                rg1Var = rg1Var2;
                                uu5Var3.r(false);
                                uu5Var3.r(z20);
                                uu5Var3.r(z20);
                                uu5Var3.r(false);
                            }
                            objT23 = new r30(f10, iB2, (byte) 2);
                            uu5Var3.t0(objT23);
                            gt5 gt5Var6 = (gt5) objT23;
                            tl1Var = this;
                            yzVar2 = yzVar;
                            zI2 = uu5Var3.i(yzVar2);
                            objT16 = uu5Var3.T();
                            if (zI2) {
                                objT16 = new f6(yzVar2, (byte) 7);
                                uu5Var3.t0(objT16);
                            } else {
                                objT16 = new f6(yzVar2, (byte) 7);
                                uu5Var3.t0(objT16);
                            }
                            sr9 sr9VarG2 = dtk.g(qt.J(sr9VarB, new nb(gt5Var6, (ut5) objT16, (byte) 12)), khd.b(dm1.d));
                            if (zBooleanValue) {
                                uu5Var3.i0(698889932);
                                jC = wl2.c(0.16f, ((pl8) uu5Var3.k(sl8.a)).a.q);
                                i36 = 0;
                                uu5Var3.r(false);
                            } else {
                                i36 = 0;
                                uu5Var3.i0(699059409);
                                jC = ((pl8) uu5Var3.k(sl8.a)).a.a;
                                uu5Var3.r(false);
                            }
                            tn1.a(i36, uu5Var3, v76.w(sr9VarG2, jC, qt.e));
                            objT17 = uu5Var3.T();
                            if (objT17 == jy1Var4) {
                                objT17 = new d4b(0L);
                                uu5Var3.t0(objT17);
                            }
                            d4bVar = (d4b) objT17;
                            jA = ((fzi) uu5Var3.k(x13.p)).a();
                            sr9 sr9VarF6 = ttf.f(pr9Var2, 1.0f);
                            qg1Var2 = qg1Var3;
                            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var2, uu5Var3, 48);
                            ws4Var = ws4Var3;
                            int iHashCode7 = Long.hashCode(uu5Var3.U);
                            scb scbVarM7 = uu5Var3.m();
                            sr9 sr9VarF7 = v7h.f0(uu5Var3, sr9VarF6);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(za7Var2);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var7, uu5Var3, xhdVarA2);
                            tl8.P(e00Var6, uu5Var3, scbVarM7);
                            tb2.x(iHashCode7, uu5Var3, e00Var5, uu5Var3);
                            tl8.P(e00Var4, uu5Var3, sr9VarF7);
                            uu5Var3.i0(-239757996);
                            it = ws4Var.iterator();
                            i37 = 0;
                            while (it.hasNext()) {
                                next = it.next();
                                i38 = i37 + 1;
                                if (i37 >= 0) {
                                    bn1.b0();
                                    throw null;
                                }
                                sm1Var2 = (sm1) next;
                                ws4Var2 = ws4Var;
                                if (ws4Var2.get(i34) == sm1Var2) {
                                    z14 = z16;
                                } else {
                                    z14 = false;
                                }
                                Iterator it3 = it;
                                boolean zE4 = uu5Var3.e(sm1Var2.ordinal());
                                et5Var22 = et5Var17;
                                boolean zG9 = zE4 | uu5Var3.g(et5Var22) | uu5Var3.f(jA);
                                e4aVar4 = e4aVarN;
                                boolean zG10 = zG9 | uu5Var3.g(e4aVar4);
                                sm1Var3 = sm1Var;
                                boolean zE5 = zG10 | uu5Var3.e(sm1Var3.ordinal());
                                u97VarArr2 = u97VarArr;
                                boolean zI5 = zE5 | uu5Var3.i(u97VarArr2);
                                gt5Var3 = gt5Var;
                                boolean zG11 = zI5 | uu5Var3.g(gt5Var3) | uu5Var3.e(i37);
                                hc3Var2 = hc3Var;
                                zI3 = zG11 | uu5Var3.i(hc3Var2);
                                objT18 = uu5Var3.T();
                                if (zI3) {
                                    final c4b c4bVar3 = c4bVar;
                                    final int i310 = i37;
                                    j4 = jA;
                                    objT18 = new et5() { // from class: ml1
                                        @Override // defpackage.et5
                                        public final Object b() {
                                            gu3 gu3Var = gu3.a;
                                            long jW = gu3.w();
                                            sm1 sm1Var4 = sm1Var2;
                                            et5 et5Var27 = et5Var22;
                                            d4b d4bVar2 = d4bVar;
                                            sm1 sm1Var5 = sm1.v;
                                            boolean z110 = sm1Var4 == sm1Var5 && et5Var27 != null && jW - d4bVar2.h() < j4;
                                            if (sm1Var4 == sm1Var5) {
                                                if (z110) {
                                                    jW = 0;
                                                }
                                                d4bVar2.i(jW);
                                            }
                                            if (z110) {
                                                ((l76) e4aVar4.getValue()).a(16);
                                                et5Var27.b();
                                            } else {
                                                sm1 sm1Var6 = sm1Var3;
                                                u97[] u97VarArr3 = u97VarArr2;
                                                gt5 gt5Var7 = gt5Var3;
                                                c4b c4bVar4 = c4bVar3;
                                                if (sm1Var4 == sm1Var6) {
                                                    u97 u97Var = u97VarArr3[0];
                                                    if (u97Var != null) {
                                                        u97Var.l(null);
                                                    }
                                                    c4bVar4.i(-1);
                                                    gt5Var7.j(sm1Var4);
                                                } else {
                                                    u97 u97Var2 = u97VarArr3[0];
                                                    if (u97Var2 != null) {
                                                        u97Var2.l(null);
                                                    }
                                                    int i40 = i310;
                                                    c4bVar4.i(i40);
                                                    u97VarArr3[0] = i53.A(hc3Var2, null, null, new bm1(gt5Var7, sm1Var4, i40, c4bVar4, null, (byte) 0), 3);
                                                }
                                            }
                                            return woi.a;
                                        }
                                    };
                                    uu5Var3.t0(objT18);
                                } else {
                                    final c4b c4bVar4 = c4bVar;
                                    final int i311 = i37;
                                    j4 = jA;
                                    objT18 = new et5() { // from class: ml1
                                        @Override // defpackage.et5
                                        public final Object b() {
                                            gu3 gu3Var = gu3.a;
                                            long jW = gu3.w();
                                            sm1 sm1Var4 = sm1Var2;
                                            et5 et5Var27 = et5Var22;
                                            d4b d4bVar2 = d4bVar;
                                            sm1 sm1Var5 = sm1.v;
                                            boolean z110 = sm1Var4 == sm1Var5 && et5Var27 != null && jW - d4bVar2.h() < j4;
                                            if (sm1Var4 == sm1Var5) {
                                                if (z110) {
                                                    jW = 0;
                                                }
                                                d4bVar2.i(jW);
                                            }
                                            if (z110) {
                                                ((l76) e4aVar4.getValue()).a(16);
                                                et5Var27.b();
                                            } else {
                                                sm1 sm1Var6 = sm1Var3;
                                                u97[] u97VarArr3 = u97VarArr2;
                                                gt5 gt5Var7 = gt5Var3;
                                                c4b c4bVar5 = c4bVar4;
                                                if (sm1Var4 == sm1Var6) {
                                                    u97 u97Var = u97VarArr3[0];
                                                    if (u97Var != null) {
                                                        u97Var.l(null);
                                                    }
                                                    c4bVar5.i(-1);
                                                    gt5Var7.j(sm1Var4);
                                                } else {
                                                    u97 u97Var2 = u97VarArr3[0];
                                                    if (u97Var2 != null) {
                                                        u97Var2.l(null);
                                                    }
                                                    int i40 = i311;
                                                    c4bVar5.i(i40);
                                                    u97VarArr3[0] = i53.A(hc3Var2, null, null, new bm1(gt5Var7, sm1Var4, i40, c4bVar5, null, (byte) 0), 3);
                                                }
                                            }
                                            return woi.a;
                                        }
                                    };
                                    uu5Var3.t0(objT18);
                                }
                                et5Var23 = (et5) objT18;
                                if (sm1Var2 == sm1.v) {
                                    uu5Var3.i0(-1465656619);
                                    et5Var25 = et5Var16;
                                    if (et5Var25 == null) {
                                        uu5Var3.i0(-1465656620);
                                        z15 = false;
                                        uu5Var3.r(false);
                                        et5Var24 = null;
                                    } else {
                                        uu5Var3.i0(-1465656619);
                                        zG3 = uu5Var3.g(r59) | uu5Var3.g(et5Var25);
                                        objT19 = uu5Var3.T();
                                        if (zG3) {
                                            objT19 = new pa0(et5Var25, e4aVar4, (byte) 4);
                                            uu5Var3.t0(objT19);
                                        } else {
                                            objT19 = new pa0(et5Var25, e4aVar4, (byte) 4);
                                            uu5Var3.t0(objT19);
                                        }
                                        et5Var24 = (et5) objT19;
                                        z15 = false;
                                        uu5Var3.r(false);
                                    }
                                    uu5Var3.r(z15);
                                } else {
                                    et5Var23 = et5Var23;
                                    uu5Var3.i0(-1465265585);
                                    uu5Var3.r(false);
                                    et5Var24 = null;
                                }
                                jy1 jy1Var7 = jy1Var4;
                                qg1 qg1Var5 = qg1Var2;
                                boolean z110 = z16;
                                dm1.b(sm1Var2, z14, str7, str8, z4, et5Var23, et5Var24, new xj7(1.0f, z110), uu5Var3, 0);
                                tl1Var = this;
                                qg1Var2 = qg1Var5;
                                z16 = z110;
                                e00Var5 = e00Var5;
                                e00Var6 = e00Var6;
                                it = it3;
                                ws4Var = ws4Var2;
                                i37 = i38;
                                jA = j4;
                                za7Var2 = za7Var2;
                                jy1Var4 = jy1Var7;
                                yn1Var4 = yn1Var4;
                                f13 = f13;
                                e00Var4 = e00Var4;
                                sh9Var5 = sh9Var5;
                            }
                            e00Var = e00Var6;
                            za7Var = za7Var2;
                            jy1Var2 = jy1Var4;
                            qg1Var = qg1Var2;
                            sh9Var3 = sh9Var5;
                            yn1Var = yn1Var4;
                            boolean z21 = z16;
                            e00Var2 = e00Var4;
                            e00Var3 = e00Var5;
                            f5 = f13;
                            rg1Var = rg1Var2;
                            uu5Var3.r(false);
                            uu5Var3.r(z21);
                            uu5Var3.r(z21);
                            uu5Var3.r(false);
                        } else {
                            e00Var = e00Var6;
                            jy1Var2 = jy1Var5;
                            za7Var = za7Var2;
                            sh9Var3 = sh9Var5;
                            yn1Var = yn1Var3;
                            qg1Var = qg1Var3;
                            e00Var2 = e00Var4;
                            e00Var3 = e00Var5;
                            f5 = f6;
                            rg1Var = rg1Var2;
                            uu5Var3.i0(2004985745);
                            uu5Var3.r(false);
                        }
                        if (((Number) zzVar4.getValue()).floatValue() > 0.0f) {
                            uu5Var3.i0(2005074684);
                            pr9Var = pr9Var2;
                            yn1Var2 = yn1Var;
                            sr9 sr9VarA2 = yn1Var2.a(ttf.h(ttf.f(pr9Var, 1.0f), f5), rg1Var);
                            zzVar = zzVar4;
                            boolean zG12 = uu5Var3.g(zzVar);
                            Object objT24 = uu5Var3.T();
                            jy1Var3 = jy1Var2;
                            if (zG12 || objT24 == jy1Var3) {
                                objT24 = new cb(zzVar, (byte) 12);
                                uu5Var3.t0(objT24);
                            }
                            sr9 sr9VarZ4 = ick.Z(sr9VarA2, (gt5) objT24);
                            xhd xhdVarA3 = uhd.a(ce0Var, qg1Var, uu5Var3, 48);
                            int iHashCode8 = Long.hashCode(uu5Var3.U);
                            scb scbVarM8 = uu5Var3.m();
                            sr9 sr9VarF8 = v7h.f0(uu5Var3, sr9VarZ4);
                            u03.d.getClass();
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(za7Var);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var7, uu5Var3, xhdVarA3);
                            tl8.P(e00Var, uu5Var3, scbVarM8);
                            tb2.x(iHashCode8, uu5Var3, e00Var3, uu5Var3);
                            tl8.P(e00Var2, uu5Var3, sr9VarF8);
                            uu5Var3.i0(-1936207783);
                            for (sh9 sh9Var6 : v2Var5) {
                                int iOrdinal = sh9Var6.ordinal();
                                if (iOrdinal == 0) {
                                    i35 = R.string.home_tab_movies;
                                } else if (iOrdinal == 1) {
                                    i35 = R.string.home_tab_shows;
                                } else {
                                    if (iOrdinal != 2) {
                                        qp3.c();
                                        return null;
                                    }
                                    i35 = R.string.home_tab_anime;
                                }
                                String strD0 = ual.d0(i35, uu5Var3);
                                sh9 sh9Var7 = sh9Var3;
                                dm1.d(strD0, sh9Var7 == sh9Var6, ((Number) zzVar.getValue()).floatValue(), new xj7(1.0f, true), uu5Var3, 0);
                                sh9Var3 = sh9Var7;
                            }
                            z12 = true;
                            z13 = false;
                            lra.x(uu5Var3, false, true, false);
                        } else {
                            zzVar = zzVar4;
                            pr9Var = r0;
                            jy1Var3 = jy1Var2;
                            yn1Var2 = yn1Var;
                            z12 = true;
                            z13 = false;
                            uu5Var3.i0(2006048177);
                            uu5Var3.r(false);
                        }
                        uu5Var3.r(z12);
                        if (cf4.b(fFloatValue, 0.0f) > 0) {
                            uu5Var3.i0(-2074055529);
                            ze zeVar4 = zeVarM;
                            if (zeVar4 == null) {
                                uu5Var3.i0(128788042);
                                uu5Var3.r(z13);
                            } else {
                                uu5Var3.i0(128788043);
                                e4a e4aVar6 = e4aVar3;
                                boolean zBooleanValue2 = ((Boolean) e4aVar6.getValue()).booleanValue();
                                float fT = zsk.t((((Number) zzVar2.getValue()).floatValue() - 0.5f) / 0.5f, 0.0f, 1.0f);
                                e4a e4aVar7 = e4aVar;
                                boolean zG13 = uu5Var3.g(e4aVar7);
                                Object objT25 = uu5Var3.T();
                                if (zG13 || objT25 == jy1Var3) {
                                    objT25 = new nl1(e4aVar7, e4aVar6, (byte) 0);
                                    uu5Var3.t0(objT25);
                                }
                                et5 et5Var27 = (et5) objT25;
                                et5 et5Var28 = et5Var13;
                                boolean zG14 = uu5Var3.g(et5Var28);
                                Object objT26 = uu5Var3.T();
                                if (zG14 || objT26 == jy1Var3) {
                                    objT26 = new pa0(et5Var28, e4aVar6, (byte) 5);
                                    uu5Var3.t0(objT26);
                                }
                                et5 et5Var29 = (et5) objT26;
                                Object objT27 = uu5Var3.T();
                                if (objT27 == jy1Var3) {
                                    objT27 = new rd(e4aVar6, (byte) 17);
                                    uu5Var3.t0(objT27);
                                }
                                et5 et5Var30 = (et5) objT27;
                                sr9 sr9VarA3 = yn1Var2.a(pr9Var, rg1Var);
                                final boolean z22 = z10;
                                boolean zH3 = uu5Var3.h(z22) | uu5Var3.d(fFloatValue2) | uu5Var3.g(zzVar3) | uu5Var3.g(zzVar);
                                Object objT28 = uu5Var3.T();
                                if (zH3 || objT28 == jy1Var3) {
                                    objT28 = new gt5() { // from class: wl1
                                        @Override // defpackage.gt5
                                        public final Object j(Object obj5) {
                                            xcd xcdVar = (xcd) obj5;
                                            xcdVar.getClass();
                                            boolean z23 = z22;
                                            float f14 = fFloatValue2;
                                            if (z23) {
                                                f14 = 0.0f + (-f14);
                                            }
                                            xcdVar.w(xcdVar.K.b() * f14);
                                            xcdVar.c((1.0f - ((Number) zzVar.getValue()).floatValue()) * ((Number) zzVar3.getValue()).floatValue());
                                            return woi.a;
                                        }
                                    };
                                    uu5Var3.t0(objT28);
                                }
                                sr9 sr9VarH3 = dtk.h(ick.Z(sr9VarA3, (gt5) objT28));
                                sr9VarH3.getClass();
                                tl8.a(zeVar4, zBooleanValue2, fT, et5Var27, et5Var29, et5Var30, et5Var14, et5Var15, qt.J(sr9VarH3, new d72(f8, fFloatValue)), uu5Var3, 196608);
                                uu5Var3 = uu5Var3;
                                z13 = false;
                                uu5Var3.r(false);
                            }
                            uu5Var3.r(z13);
                        } else {
                            uu5Var3.i0(130654987);
                            uu5Var3.r(z13);
                        }
                        uu5Var3.r(true);
                        uu5Var3.r(true);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 3072, 6);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            f3 = f4;
            v2Var3 = v2Var4;
            str5 = str7;
            str6 = str8;
            z3 = z4;
            et5Var8 = et5Var17;
            et5Var7 = et5Var16;
            et5Var9 = et5Var13;
            et5Var6 = et5Var14;
            et5Var10 = et5Var15;
            zeVar3 = zeVar2;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            et5Var6 = et5Var2;
            et5Var7 = et5Var4;
            et5Var8 = et5Var5;
            f3 = f2;
            zeVar3 = zeVar2;
            str5 = str3;
            str6 = str4;
            et5Var9 = et5Var;
            v2Var3 = v2Var2;
            z3 = z2;
            et5Var10 = et5Var3;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ul1
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(i2 | 1);
                    int iK2 = nal.K(i3);
                    dm1.a(sm1Var, gt5Var, em1Var, ea6Var, str5, str6, z3, gt5Var2, v2Var3, sh9Var, zeVar3, et5Var9, et5Var6, et5Var10, et5Var7, et5Var8, f3, sr9Var, (uu5) obj2, iK, iK2, i4);
                    return woi.a;
                }
            };
        }
    }

    public static final void b(sm1 sm1Var, boolean z, String str, String str2, boolean z2, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i2) {
        boolean z3;
        long jC;
        boolean z4;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(2013821084);
        int i3 = i2 | (uu5Var2.e(sm1Var.ordinal()) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.g(str) ? 256 : 128) | (uu5Var2.g(str2) ? 2048 : 1024) | (uu5Var2.h(z2) ? 16384 : 8192) | (uu5Var2.i(et5Var) ? 131072 : 65536) | (uu5Var2.i(et5Var2) ? 1048576 : 524288) | (uu5Var2.g(sr9Var) ? 8388608 : 4194304);
        if (uu5Var2.Y(i3 & 1, (4793491 & i3) != 4793490)) {
            boolean zBooleanValue = ((Boolean) uu5Var2.k(n86.a)).booleanValue();
            if (z) {
                uu5Var2.i0(1641081495);
                if (zBooleanValue) {
                    uu5Var2.i0(1641102947);
                    jC = ((pl8) uu5Var2.k(sl8.a)).a.q;
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(1641175363);
                    jC = ((pl8) uu5Var2.k(sl8.a)).a.b;
                    uu5Var2.r(false);
                }
                uu5Var2.r(false);
            } else if (zBooleanValue) {
                uu5Var2.i0(1641272362);
                jC = wl2.c(0.85f, ((pl8) uu5Var2.k(sl8.a)).a.q);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1641461617);
                jC = wl2.c(0.7f, ((pl8) uu5Var2.k(sl8.a)).a.s);
                uu5Var2.r(false);
            }
            zz zzVarA = lsf.a(jC, ayc.o0(200, 0, null, 6), "navItemContent", uu5Var2, 384, 8);
            String strD0 = ual.d0(f(sm1Var), uu5Var2);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = bf3.a(1.0f);
                uu5Var2.t0(objT);
            }
            yz yzVar = (yz) objT;
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = jn4.B(uu5Var2);
                uu5Var2.t0(objT2);
            }
            hc3 hc3Var = (hc3) objT2;
            sr9 sr9VarH = ttf.h(sr9Var, e);
            int i4 = i3 & 112;
            boolean z5 = i4 == 32;
            Object objT3 = uu5Var2.T();
            if (z5 || objT3 == jy1Var) {
                objT3 = new q21((byte) 1, z);
                uu5Var2.t0(objT3);
            }
            sr9 sr9VarB = a8e.b(sr9VarH, false, (gt5) objT3);
            Object objT4 = uu5Var2.T();
            if (objT4 == jy1Var) {
                objT4 = tb2.h(uu5Var2);
            }
            c3a c3aVar = (c3a) objT4;
            boolean zI = (i4 == 32) | uu5Var2.i(hc3Var) | uu5Var2.i(yzVar) | ((i3 & 458752) == 131072);
            Object objT5 = uu5Var2.T();
            if (zI || objT5 == jy1Var) {
                objT5 = new r10(z, hc3Var, et5Var, yzVar);
                uu5Var2.t0(objT5);
            }
            uu5Var2 = uu5Var;
            sr9 sr9VarR = ayc.r(sr9VarB, c3aVar, null, false, null, null, et5Var2, (et5) objT5, 444);
            rg1 rg1Var = xe8.y;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarR);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z6 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z6) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            boolean zI2 = uu5Var2.i(yzVar);
            Object objT6 = uu5Var2.T();
            if (zI2 || objT6 == jy1Var) {
                objT6 = new gb0(yzVar, (byte) 3);
                uu5Var2.t0(objT6);
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarZ = ick.Z(pr9Var, (gt5) objT6);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarZ);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC2);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            if (sm1Var == sm1.v) {
                uu5Var2.i0(-2053156105);
                z4 = true;
                c(str, str2, ((wl2) zzVarA.getValue()).a, z, z2, strD0, uu5Var2, ((i3 >> 6) & 126) | ((i3 << 6) & 7168) | (i3 & 57344));
                z3 = z;
                uu5Var2 = uu5Var2;
                uu5Var2.r(false);
            } else {
                z3 = z;
                z4 = true;
                uu5Var2.i0(-2052791607);
                rs6.a(e(sm1Var, z3, uu5Var2), strD0, ttf.p(pr9Var, 28.0f), ((wl2) zzVarA.getValue()).a, uu5Var2, 384, 0);
                uu5Var2.r(false);
            }
            uu5Var2.r(z4);
            uu5Var2.r(z4);
        } else {
            z3 = z;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ol1(sm1Var, z3, str, str2, z2, et5Var, et5Var2, sr9Var, i2);
        }
    }

    public static final void c(final String str, final String str2, final long j2, final boolean z, final boolean z2, final String str3, uu5 uu5Var, final int i2) {
        int i3;
        long j3;
        long j4;
        boolean z3;
        boolean z4;
        long j5;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(276396278);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var2.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            j3 = j2;
            i3 |= uu5Var2.f(j3) ? 256 : 128;
        } else {
            j3 = j2;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var2.h(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var2.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= uu5Var2.g(str3) ? 131072 : 65536;
        }
        if (uu5Var2.Y(i3 & 1, (74899 & i3) != 74898)) {
            if (z) {
                uu5Var2.i0(-671142430);
                uu5Var2.r(false);
                j4 = j3;
            } else {
                uu5Var2.i0(-671141020);
                j4 = ((pl8) uu5Var2.k(sl8.a)).a.B;
                uu5Var2.r(false);
            }
            float f2 = m;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarP = ttf.p(pr9Var, f2);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarP);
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
            if (z2) {
                uu5Var2.i0(1921166798);
                sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
                if (z) {
                    uu5Var2.i0(1724546204);
                    z4 = false;
                    uu5Var2.r(false);
                    j5 = j2;
                } else {
                    z4 = false;
                    uu5Var2.i0(1724547607);
                    j5 = ((pl8) uu5Var2.k(sl8.a)).a.a;
                    uu5Var2.r(false);
                }
                z3 = z4;
                r4c.a(sr9VarD, j5, l, wl2.c(0.3f, j4), 0, 0.0f, uu5Var2, 390, 48);
                uu5Var2 = uu5Var2;
                uu5Var2.r(z3);
            } else {
                z3 = false;
                uu5Var2.i0(1921457330);
                uu5Var2.r(false);
            }
            float f3 = k;
            if (str != null) {
                uu5Var2.i0(1921513719);
                Context context = (Context) uu5Var2.k(st.b);
                boolean zG = ((i3 & 14) == 4 ? true : z3) | uu5Var2.g(context);
                Object objT = uu5Var2.T();
                if (zG || objT == a13.a) {
                    hv6 hv6Var = new hv6(context);
                    hv6Var.c = str;
                    objT = hv6Var.a();
                    uu5Var2.t0(objT);
                }
                kv6 kv6Var = (kv6) objT;
                sr9 sr9VarP2 = ttf.p(pr9Var, f3);
                jhd jhdVar = khd.a;
                qgl.a(kv6Var, str3, dtk.g(sr9VarP2, jhdVar).K(z2 ? pr9Var : ual.d(pr9Var, 1.0f, j4, jhdVar)), s73.a, uu5Var2, ((i3 >> 12) & 112) | 1572864, 1976);
                uu5Var2.r(z3);
            } else if (str2 != null) {
                uu5Var2.i0(1922317766);
                fcb.e((i3 >> 3) & 14, uu5Var2, ttf.p(pr9Var, f3).K(z2 ? pr9Var : ual.d(pr9Var, 1.0f, j4, khd.a)), str2);
                uu5Var2.r(z3);
            } else {
                uu5Var2.i0(1922755796);
                uu5 uu5Var3 = uu5Var2;
                rs6.a(fcb.E(), str3, ttf.p(pr9Var, f3), j2, uu5Var3, ((i3 >> 12) & 112) | 384 | ((i3 << 3) & 7168), 0);
                uu5Var2 = uu5Var3;
                uu5Var2.r(z3);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ql1
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    dm1.c(str, str2, j2, z, z2, str3, (uu5) obj, nal.K(i2 | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void d(String str, boolean z, float f2, sr9 sr9Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1891939330);
        int i3 = i2 | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.d(f2) ? 256 : 128) | (uu5Var2.g(sr9Var) ? 2048 : 1024);
        if (uu5Var2.Y(i3 & 1, (i3 & 1171) != 1170)) {
            zk4 zk4Var = sl8.a;
            long j2 = ((pl8) uu5Var2.k(zk4Var)).a.s;
            long jC = ((pl8) uu5Var2.k(zk4Var)).a.q;
            if (!z) {
                jC = wl2.c(0.5f, j2);
            }
            zz zzVarA = lsf.a(jC, ayc.o0(100, 0, null, 6), "swipeItemColor", uu5Var2, 432, 8);
            zz zzVarB = b00.b(z ? 1.0f + (0.1f * f2) : 1.0f, ayc.o0(100, 0, null, 6), "swipeItemScale", null, uu5Var, 3120, 20);
            sr9 sr9VarH = ttf.h(sr9Var, e);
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
            t5h t5hVarA = t5h.a(((pl8) uu5Var.k(zk4Var)).b.m, 0L, 0L, null, null, 0L, new wie(wl2.c(0.5f, -72057594037927936L), 1065353216L, 3.0f), 0L, null, null, 0, 16769023);
            long j3 = ((wl2) zzVarA.getValue()).a;
            boolean zG = uu5Var.g(zzVarB);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new cb(zzVarB, (byte) 13);
                uu5Var.t0(objT);
            }
            r4h.b(str, ick.Z(pr9.q, (gt5) objT), j3, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVarA, uu5Var, i3 & 14, 28032, 102392);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pl1(str, z, f2, sr9Var, i2);
        }
    }

    public static final jw6 e(sm1 sm1Var, boolean z, uu5 uu5Var) throws XmlPullParserException, IOException {
        sm1Var.getClass();
        int iOrdinal = sm1Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                uu5Var.i0(-345816529);
                uu5Var.r(false);
                return jn4.L();
            }
            if (iOrdinal == 2) {
                uu5Var.i0(-345814995);
                uu5Var.r(false);
                return e77.E();
            }
            if (iOrdinal != 3) {
                throw q8k.g(-345822045, uu5Var, false);
            }
            uu5Var.i0(-345813491);
            uu5Var.r(false);
            return fcb.E();
        }
        uu5Var.i0(-345820578);
        int i2 = z ? R.drawable.ic_nav_home_filled : R.drawable.ic_nav_home;
        Context context = (Context) uu5Var.k(st.b);
        Resources resources = (Resources) uu5Var.k(st.c);
        Resources.Theme theme = context.getTheme();
        boolean zE = uu5Var.e(i2) | uu5Var.g(resources) | uu5Var.g(theme) | uu5Var.g(resources.getConfiguration());
        Object objT = uu5Var.T();
        if (zE || objT == a13.a) {
            TypedValue typedValue = new TypedValue();
            resources.getValue(i2, typedValue, true);
            XmlResourceParser xml = resources.getXml(i2);
            for (int next = xml.next(); next != 2; next = xml.next()) {
                if (next == 1) {
                    throw new XmlPullParserException("No start tag found");
                }
            }
            objT = bf3.P(theme, resources, xml, typedValue.changingConfigurations).a;
            uu5Var.t0(objT);
        }
        jw6 jw6Var = (jw6) objT;
        uu5Var.r(false);
        return jw6Var;
    }

    public static final int f(sm1 sm1Var) {
        sm1Var.getClass();
        int iOrdinal = sm1Var.ordinal();
        if (iOrdinal == 0) {
            return R.string.tab_home;
        }
        if (iOrdinal == 1) {
            return R.string.progress;
        }
        if (iOrdinal == 2) {
            return R.string.search;
        }
        if (iOrdinal == 3) {
            return R.string.profile;
        }
        qp3.c();
        return 0;
    }
}
