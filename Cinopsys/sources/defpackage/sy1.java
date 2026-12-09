package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import com.cinopsys.movieshows.R;
import j$.util.Collection;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class sy1 {
    public static Method a;
    public static Method b;
    public static boolean c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;
    public static jw6 g;
    public static jw6 h;
    public static jw6 i;
    public static jw6 j;

    public static final void B(ot3 ot3Var, char c2) {
        ot3Var.getClass();
        ot3Var.a(String.valueOf(c2));
    }

    public static final uc2 C(a6a a6aVar, ze zeVar) {
        zeVar.getClass();
        if (zeVar.d()) {
            rh9.a(a6aVar, zeVar.b, wh9.t, zeVar.d, false, null, zeVar.e, zeVar.f, null, null, zeVar.i, null, null, null, null, null, zeVar.m, null, null, false, 228760);
            return new tx9(zeVar.b, null);
        }
        if (!zeVar.b()) {
            return null;
        }
        String str = zeVar.j;
        Integer num = zeVar.k;
        Integer num2 = zeVar.l;
        if (str == null || num == null || num2 == null) {
            return null;
        }
        return new exd(num.intValue(), zeVar.m, num2, str);
    }

    public static final void D(float f2, int i2, hod hodVar) {
        float f3;
        float f4;
        float f5 = 1.0f;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        mt0 mt0Var = hodVar.a;
        float f6 = f2 % 6.0f;
        if (2.9f <= f6 && f6 <= 3.1f) {
            f3 = f5;
        } else if (3.22f > f6 || f6 > 3.34f) {
            f3 = 0.0f;
        } else {
            f5 = 0.7f;
            f3 = f5;
        }
        if (2.9f > f6 || f6 > 3.1f) {
            f4 = (3.22f > f6 || f6 > 3.34f) ? 0.0f : -1.8f;
        } else {
            f4 = 2.6f;
        }
        float[] fArr = {33.0f, 28.0f, 36.0f, 15.0f, 50.0f, 7.0f, 62.0f, 5.0f, 77.0f, 10.0f, 74.0f, 18.0f, 86.0f, 26.0f, 88.0f, 40.0f, 86.0f, 57.0f, 81.0f, 68.0f, 77.0f, 54.0f, 72.0f, 43.0f, 67.0f, 48.0f, 61.0f, 38.0f, 53.0f, 45.0f, 47.0f, 36.0f, 40.0f, 42.0f, 37.0f, 35.0f};
        hodVar.r();
        hodVar.n(k2g.V(f2, 0, 6) * 1.2f, 50.0f, 100.0f);
        hodVar.y(f4, 0.0f);
        hodVar.r();
        hodVar.y(3.0f, 0.5f);
        hod.p(hodVar, fArr, 2.0f, -49464, f3 * 0.75f, null, 16);
        hodVar.m();
        u6e.B(50.0f, -14409412, -15724770, hodVar);
        byte b2 = 1;
        hod.g(hodVar, -14409412, 0.0f, hodVar.j(36.0f, 64.0f, 50.0f, 88.0f, fValueOf2, -11909520, fValueOf, -15330262), new ta1((byte) 24), 2);
        hodVar.w(-13897473, 1.2f, b3.d(f2, 0.25f, 0.75f, 3, 4), hodVar.j(30.0f, 0.0f, 70.0f, 0.0f, fValueOf2, -13897473, fValueOf, -49464), new ta1((byte) 25));
        u6e.E(hodVar, 50.0f);
        hod.g(hodVar, mt0Var.h, 0.6f, null, new ta1((byte) 26), 4);
        hod.x(hodVar, mt0Var.b, 0.9f, 0.7f, null, new ta1((byte) 27), 8);
        hod.p(hodVar, fArr, 2.0f, mt0Var.a, 0.0f, hodVar.j(36.0f, 10.0f, 70.0f, 50.0f, fValueOf2, Integer.valueOf(mt0Var.i), Float.valueOf(0.45f), Integer.valueOf(mt0Var.a), fValueOf, Integer.valueOf(mt0Var.g)), 8);
        hod.x(hodVar, -1, 1.6f, 0.5f, null, new ta1((byte) 28), 8);
        float f7 = f4;
        u6e.D(hodVar, 50.0f, i2, f2, 0, null, 440);
        hodVar.w(-13897473, 4.5f, b3.d(f2, 0.12f, 0.18f, 3, 4), hodVar.j(22.0f, 0.0f, 78.0f, 0.0f, fValueOf2, -13897473, fValueOf, -49464), new ta1((byte) 29));
        hodVar.f(-13897473, 0.4f, hodVar.j(24.0f, 0.0f, 76.0f, 0.0f, fValueOf2, -13897473, fValueOf, -49464), new x02((byte) 0));
        float fC = k2g.C(f2, 2, 4);
        float f8 = (10.0f * fC) + 46.0f;
        float fSin = (float) Math.sin(fC * 3.1415927f);
        if (fSin < 0.0f) {
            fSin = 0.0f;
        }
        hod.x(hodVar, -1, 1.0f, fSin * 0.85f, null, new gf(f8, (byte) 14), 8);
        hod.x(hodVar, -13897473, 1.4f, 0.0f, hodVar.j(22.0f, 0.0f, 78.0f, 0.0f, fValueOf2, -13897473, fValueOf, -49464), new x02(b2), 4);
        hod.x(hodVar, -13897473, 1.0f, 0.85f, null, new m30(f2, hodVar, b2), 8);
        hodVar.f(-13897473, f3 * 0.8f, hodVar.j(20.0f, 0.0f, 80.0f, 0.0f, fValueOf2, -13897473, fValueOf, -49464), new gf(hodVar, f7));
        u6e.c0(hodVar, 50.0f, 26.0f, i2, f2);
        hodVar.m();
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object E(zsg zsgVar, wv0 wv0Var, boolean z, la3 la3Var) {
        p04 p04Var;
        String str;
        boolean z2;
        String str2;
        if (la3Var instanceof p04) {
            p04Var = (p04) la3Var;
            int i2 = p04Var.A;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                p04Var.A = i2 - Integer.MIN_VALUE;
            } else {
                p04Var = new p04(la3Var);
            }
        } else {
            p04Var = new p04(la3Var);
        }
        Object objR = p04Var.z;
        int i3 = p04Var.A;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(objR);
            p04Var.v = zsgVar;
            p04Var.w = wv0Var;
            p04Var.y = z;
            p04Var.A = 1;
            objR = zsgVar.r(wv0Var, p04Var);
            if (objR != jc3Var) {
            }
            return jc3Var;
        }
        if (i3 == 1) {
            z = p04Var.y;
            wv0Var = p04Var.w;
            zsgVar = p04Var.v;
            d26.N(objR);
        } else {
            if (i3 != 2) {
                ds.r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z2 = p04Var.y;
            str2 = p04Var.x;
            d26.N(objR);
        }
        z = z2;
        str = str2;
        return Boolean.valueOf((z || str == null) ? false : true);
        str = (String) objR;
        if (!z && str == null) {
            gu3 gu3Var = gu3.a;
            String strB = gu3.B();
            p04Var.v = null;
            p04Var.w = null;
            p04Var.x = str;
            p04Var.y = z;
            p04Var.A = 2;
            if (zsgVar.a0(wv0Var, strB, p04Var) != jc3Var) {
                z2 = z;
                str2 = str;
                z = z2;
                str = str2;
            }
            return jc3Var;
        }
        return Boolean.valueOf((z || str == null) ? false : true);
    }

    public static final void F(float f2, int i2, hod hodVar) {
        float f3;
        Float fValueOf = Float.valueOf(0.5f);
        hodVar.r();
        Float fValueOf2 = Float.valueOf(0.0f);
        byte b2 = 6;
        hodVar.n(k2g.V(f2, 0, 6) * 1.1f, 50.0f, 100.0f);
        int iF0 = dbg.f0(0.35f, -3563418, -14018744);
        u6e.B(53.0f, -3563418, dbg.f0(0.35f, -3563418, -14018744), hodVar);
        byte b3 = 13;
        hod.g(hodVar, -790810, 0.0f, null, new n22(b3), 6);
        hod.g(hodVar, -7460034, 0.0f, hod.C(82.0f, 99.0f, -5096880, -10610133, hodVar), new k22(b3), 2);
        byte b4 = 14;
        mt0 mt0Var = hodVar.a;
        boolean z = mt0Var.e;
        hod.a(hodVar, new float[]{50.0f, 23.0f, 77.0f, 32.0f, 79.0f, 55.0f, 72.0f, 61.0f, 28.0f, 61.0f, 21.0f, 55.0f, 23.0f, 32.0f}, mt0Var.g, 0.0f, null, 28);
        u6e.E(hodVar, 53.0f);
        u6e.D(hodVar, 53.0f, i2, f2, 0, null, 312);
        int i3 = mt0Var.a;
        Integer numValueOf = Integer.valueOf(mt0Var.i);
        Float fValueOf3 = Float.valueOf(0.4f);
        Integer numValueOf2 = Integer.valueOf(mt0Var.a);
        Float fValueOf4 = Float.valueOf(1.0f);
        hod.p(hodVar, new float[]{21.0f, 59.0f, 22.0f, 37.0f, 78.0f, 37.0f, 79.0f, 59.0f, 74.0f, 49.0f, 68.0f, 43.0f, 60.0f, 47.0f, 52.0f, 41.0f, 42.0f, 45.0f, 33.0f, 42.0f, 27.0f, 51.0f}, 2.6f, i3, 0.0f, hodVar.j(36.0f, 37.0f, 58.0f, 59.0f, fValueOf2, numValueOf, fValueOf3, numValueOf2, fValueOf4, Integer.valueOf(mt0Var.g)), 8);
        int i4 = -1;
        int[] iArr = {-1, 1};
        int i5 = 0;
        while (i5 < 2) {
            int i6 = iArr[i5];
            hod.g(hodVar, -3563418, 0.0f, hodVar.j(G(i6, 33.0f), 0.0f, G(i6, 8.0f), 0.0f, fValueOf2, Integer.valueOf(dbg.f0(0.3f, -3563418, i4)), fValueOf, -3563418, fValueOf4, Integer.valueOf(iF0)), new ss(i6, (byte) 9), 2);
            i5++;
            i4 = -1;
        }
        int i7 = 1;
        int i8 = -1;
        hod.x(hodVar, -1, 1.0f, 0.45f, null, new k22(b4), 8);
        hodVar.r();
        hodVar.n(-6.0f, 50.0f, 33.0f);
        hod.g(hodVar, -10334102, 0.0f, hodVar.j(30.0f, 9.0f, 66.0f, 37.0f, fValueOf2, -6650208, Float.valueOf(0.45f), -10334102, fValueOf4, -13424580), new k22((byte) 15), 2);
        hod.g(hodVar, -14542296, 0.0f, null, new k22((byte) 16), 6);
        ht0 ht0VarC = hod.C(36.0f, 46.0f, -14018744, dbg.B(-14018744, 0.0f), hodVar);
        god godVar = new god(hodVar);
        godVar.e(22.0f, 36.0f);
        godVar.h(50.0f, 41.0f, 78.0f, 36.0f);
        godVar.d(78.0f, 43.0f);
        godVar.h(50.0f, 49.0f, 22.0f, 43.0f);
        godVar.m();
        hodVar.b.add(new du0(godVar.c(), -14018744, 0.0f, 0.3f, ht0VarC));
        hod.g(hodVar, -10334102, 0.0f, hodVar.j(14.0f, 27.0f, 86.0f, 43.0f, fValueOf2, -6650208, fValueOf3, -10334102, fValueOf4, -13424580), new k22((byte) 17), 2);
        hod.x(hodVar, -1, 1.3f, z ? 0.4f : 0.3f, null, new k22((byte) 18), 8);
        hodVar.m();
        hod.x(hodVar, -3563418, 9.0f, 0.0f, hodVar.j(64.0f, 0.0f, 76.0f, 0.0f, fValueOf2, Integer.valueOf(dbg.f0(0.15f, -3563418, -1)), fValueOf4, Integer.valueOf(iF0)), new k22((byte) 19), 4);
        hodVar.k(73.5f, 84.0f, 79.5f, 74.0f, 3.2f, 1.0f, -11915742);
        hod.b(hodVar, 72.6f, 86.4f, 3.8f, mt0Var.b, 0.0f, hodVar.l(71.4f, 85.0f, 5.0f, fValueOf2, Integer.valueOf(mt0Var.k), fValueOf4, Integer.valueOf(mt0Var.b)), 16);
        hodVar.d(82.0f, 67.0f, 8.6f, 8.6f, -8468225, 0.4f, hodVar.l(79.0f, 64.0f, 12.04f, fValueOf2, -721921, fValueOf4, -7355160));
        float fZ = k2g.z((k2g.C(f2, 0, 6) - 0.5f) / 0.3f);
        float fB = b3.b(fZ, 8.6f, 2.0f, -8.6f);
        float f4 = 73.96001f - (fB * fB);
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        float fSqrt = ((float) Math.sqrt(f4)) * 0.82f;
        float fSin = (float) Math.sin(fZ * 3.1415927f);
        float f5 = fSin >= 0.0f ? fSin : 0.0f;
        hodVar.r();
        hodVar.n(40.0f, 82.0f, 67.0f);
        hod.x(hodVar, -1, 3.0f, f5 * 0.95f, null, new c22(fB, fSqrt, (byte) 24), 8);
        hodVar.m();
        hod.x(hodVar, -1, 1.5f, 0.75f, null, new k22((byte) 11), 8);
        hod.x(hodVar, -14020, 2.6f, 0.0f, hodVar.j(73.4f, 58.4f, 90.6f, 75.6f, fValueOf2, -6237, fValueOf, -2054342, fValueOf4, -7447780), new k22((byte) 12), 4);
        hodVar.t(76.668f, 61.668f, 3.4f, f5, -1);
        if (z) {
            f3 = 0.16f;
            i8 = -7248;
        } else {
            f3 = 0.14f;
        }
        float f6 = f3;
        hod hodVar2 = hodVar;
        hodVar2.f(i8, f6, hodVar2.j(0.0f, 0.0f, 100.0f, 100.0f, fValueOf2, Integer.valueOf(i8), fValueOf4, Integer.valueOf(dbg.B(i8, 0.25f))), new l22(f2, b2));
        u6e.c0(hodVar2, 53.0f, 26.0f, i2, f2);
        hodVar2.m();
        int i9 = 0;
        while (i9 < 2) {
            float f7 = i9;
            int i10 = i7;
            float fU = (k2g.U(f2, f7 * 0.5f, i10) * 6.0f) + (i9 == 0 ? -20.0f : 22.0f) + 50.0f;
            float f8 = 93.0f - (f7 * 3.0f);
            ht0 ht0VarH = hodVar2.h(fU, f8, 26.0f, 0.9f, z ? -2567960 : -1);
            hodVar2 = hodVar;
            hodVar2.d(fU, f8, 26.0f, 7.0f, -1, 0.6f, ht0VarH);
            i9++;
            i7 = i10;
        }
    }

    public static final float G(int i2, float f2) {
        return (i2 * f2) + 50.0f;
    }

    public static final void H(float f2, int i2, hod hodVar) {
        Float fValueOf = Float.valueOf(0.0f);
        float fAbs = Math.abs(k2g.V(f2, 2, 4));
        hodVar.r();
        hodVar.y(0.0f, (-fAbs) * 1.6f);
        hodVar.n(k2g.V(f2, 0, 6) * 1.6f, 50.0f, 100.0f);
        u6e.B(52.0f, -3893924, dbg.f0(0.35f, -3893924, -14018744), hodVar);
        hod.g(hodVar, -593948, 0.0f, null, new k22((byte) 29), 6);
        hod.g(hodVar, dbg.f0(0.3f, -3893924, -14018744), 0.0f, null, new n22((byte) 1), 6);
        hod.q(hodVar, 60.0f, 86.0f, 11.0f, 7.5f, 1.4f, -13948872, 0.0f, null, 192);
        mt0 mt0Var = hodVar.a;
        hod.x(hodVar, -1, 0.6f, 0.55f, null, new n22((byte) 3), 8);
        hodVar.r();
        Float fValueOf2 = Float.valueOf(1.0f);
        hodVar.n(k2g.z(1.0f - (fAbs * 1.6f)) * (-24.0f), 60.2f, 85.4f);
        hod.q(hodVar, 60.0f, 82.6f, 11.0f, 2.8f, 0.8f, -1, 0.0f, null, 192);
        hod.g(hodVar, -13948872, 0.0f, null, new n22((byte) 4), 6);
        hodVar.m();
        hod.a(hodVar, new float[]{50.0f, 21.0f, 77.0f, 31.0f, 80.0f, 58.0f, 72.0f, 66.0f, 28.0f, 66.0f, 20.0f, 58.0f, 23.0f, 31.0f}, mt0Var.g, 0.0f, null, 28);
        u6e.E(hodVar, 52.0f);
        u6e.D(hodVar, 52.0f, i2, f2, 0, null, 312);
        float fU = k2g.U(f2, 0.2f, 2) * 1.2f;
        float[] fArr = {21.0f, 59.0f, 20.0f, 38.0f, 32.0f, 25.0f, 50.0f, 22.0f, 68.0f, 25.0f, 80.0f, 38.0f, 79.0f, 59.0f, 73.0f, 47.0f + fU, 68.0f, 50.0f, 64.0f, 40.0f, 57.0f, 47.0f - fU, 50.0f, 39.0f, 43.0f, 48.0f + fU, 37.0f, 40.0f, 31.0f, 50.0f, 27.0f, 44.0f - fU};
        int i3 = mt0Var.a;
        Integer numValueOf = Integer.valueOf(mt0Var.i);
        Float fValueOf3 = Float.valueOf(0.45f);
        hod.p(hodVar, fArr, 2.4f, i3, 0.0f, hodVar.j(36.0f, 22.0f, 60.0f, 56.0f, fValueOf, numValueOf, fValueOf3, Integer.valueOf(mt0Var.a), fValueOf2, Integer.valueOf(mt0Var.g)), 8);
        hodVar.r();
        hodVar.n(-7.0f, 52.0f, 26.0f);
        hod.a(hodVar, new float[]{24.0f, 30.0f, 29.0f, 19.0f, 46.0f, 12.5f, 66.0f, 15.0f, 81.0f, 24.0f, 84.0f, 32.0f, 72.0f, 32.5f, 52.0f, 30.5f, 34.0f, 32.5f}, -13751746, 0.0f, hodVar.l(40.0f, 16.0f, 40.0f, fValueOf, -10857356, Float.valueOf(0.5f), -13751746, fValueOf2, -15396065), 20);
        hod.x(hodVar, -1, 1.6f, 0.32f, null, new n22((byte) 5), 8);
        hod.x(hodVar, -13751746, 2.0f, 0.0f, null, new n22((byte) 6), 12);
        hod.g(hodVar, -15067356, 0.0f, hodVar.j(0.0f, 25.0f, 0.0f, 33.0f, fValueOf, -11911322, Float.valueOf(0.55f), -15067356, fValueOf2, -13687739), new n22(hodVar, (byte) 7), 2);
        hod.x(hodVar, -1, 1.1f, 0.7f, null, new n22((byte) 8), 8);
        hodVar.m();
        hod.x(hodVar, -3893924, 8.5f, 0.0f, hodVar.j(20.0f, 0.0f, 32.0f, 0.0f, fValueOf, Integer.valueOf(dbg.f0(0.15f, -3893924, -1)), fValueOf2, Integer.valueOf(dbg.f0(0.3f, -3893924, -14018744))), new n22((byte) 9), 4);
        hodVar.r();
        float f3 = (0.07f * fAbs) + 1.0f;
        hodVar.n(b3.c(f2, 0.25f, 3.0f, -30.0f, 2), 30.0f, 82.0f);
        hodVar.s(f3, f3, 30.0f, 82.0f);
        hod.g(hodVar, -659482, 0.0f, hodVar.j(20.0f, 0.0f, 40.0f, 0.0f, fValueOf, -1, fValueOf3, -659482, fValueOf2, -5002814), new n22((byte) 10), 2);
        hod.g(hodVar, -1750963, 0.0f, hodVar.j(21.0f, 0.0f, 39.0f, 0.0f, fValueOf, -1023382, fValueOf2, -4903099), new n22((byte) 0), 2);
        hod.e(hodVar, 30.0f, 54.0f, 10.4f, 3.0f, -1580820, 0.0f, null, 96);
        hod.e(hodVar, 30.0f, 54.3f, 8.6f, 2.0f, -12897456, 0.0f, hod.C(52.3f, 56.3f, -14475981, -10858888, hodVar), 32);
        hod.q(hodVar, 27.6f, 80.5f, 4.8f, 4.5f, 1.6f, -12897456, 0.0f, null, 192);
        hod.b(hodVar, 30.6f, 74.0f, 4.1f, mt0Var.b, 0.0f, hodVar.l(29.2f, 72.6f, 5.0f, fValueOf, Integer.valueOf(mt0Var.k), fValueOf2, Integer.valueOf(mt0Var.b)), 16);
        int i4 = mt0Var.e ? -14020 : -1750963;
        for (int i5 = 0; i5 < 3; i5++) {
            float fB = k2g.B(f2, i5 / 3.0f, 2);
            hod.x(hodVar, i4, 2.3f - fB, ((float) Math.sin(3.1415927f * fB)) * 0.9f, null, new l22(fB, (byte) 13), 8);
        }
        hodVar.m();
        u6e.c0(hodVar, 52.0f, 26.0f, i2, f2);
        hodVar.m();
    }

    public static void I(Canvas canvas, boolean z) {
        Method method;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            ry.l(canvas, z);
            return;
        }
        if (!c) {
            try {
                if (i2 == 28) {
                    Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, new Class[0].getClass());
                    a = (Method) declaredMethod.invoke(Canvas.class, "insertReorderBarrier", new Class[0]);
                    b = (Method) declaredMethod.invoke(Canvas.class, "insertInorderBarrier", new Class[0]);
                } else {
                    a = Canvas.class.getDeclaredMethod("insertReorderBarrier", null);
                    b = Canvas.class.getDeclaredMethod("insertInorderBarrier", null);
                }
                Method method2 = a;
                if (method2 != null) {
                    method2.setAccessible(true);
                }
                Method method3 = b;
                if (method3 != null) {
                    method3.setAccessible(true);
                }
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
            c = true;
        }
        if (z) {
            try {
                Method method4 = a;
                if (method4 != null) {
                    method4.invoke(canvas, null);
                }
            } catch (IllegalAccessException | InvocationTargetException unused2) {
                return;
            }
        }
        if (z || (method = b) == null) {
            return;
        }
        method.invoke(canvas, null);
    }

    public static final Integer J(zuf zufVar, l13 l13Var) {
        yuf yufVarM = zufVar.m();
        try {
            return K(yufVarM, l13Var, 0, yufVarM.c);
        } finally {
            yufVarM.c();
        }
    }

    public static final Integer K(yuf yufVar, l13 l13Var, int i2, int i3) {
        Integer numK;
        int[] iArr = yufVar.b;
        while (true) {
            if (i2 >= i3) {
                return null;
            }
            int i4 = iArr[(i2 * 5) + 3] + i2;
            if (yufVar.j(i2) && yufVar.i(i2) == 206 && e77.i(yufVar.p(iArr, i2), g13.e)) {
                Object objH = yufVar.h(i2, 0);
                x2d x2dVar = objH instanceof x2d ? (x2d) objH : null;
                w2d w2dVarA = x2dVar != null ? x2dVar.a() : null;
                ru5 ru5Var = w2dVarA instanceof ru5 ? (ru5) w2dVarA : null;
                if (ru5Var != null && ru5Var.q == l13Var) {
                    return Integer.valueOf(i2);
                }
            }
            if (yufVar.d(i2) && (numK = K(yufVar, l13Var, i2 + 1, i4)) != null) {
                return Integer.valueOf(numK.intValue());
            }
            i2 = i4;
        }
    }

    public static nj3 L(String str, String str2, Integer num, String str3, String str4, Double d2, String str5, String str6, Integer num2, String str7) {
        str.getClass();
        str2.getClass();
        return new nj3(r48.q, str, str2, num != null ? String.valueOf(num.intValue()) : null, str3, str4, d2, str5, str6, num2, str7, null, null, null, null, null, null, null, 260096);
    }

    public static nj3 M(Double d2, Integer num, Integer num2, Integer num3, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        str.getClass();
        str2.getClass();
        return new nj3(r48.t, str, str2, num != null ? String.valueOf(num.intValue()) : null, str3, str4, d2, str5, str6, num2, str7, num3, null, null, null, null, null, null, 258048);
    }

    public static final kg2 N(i9e i9eVar) {
        i9eVar.getClass();
        if (i9eVar instanceof j9e) {
            return N(((j9e) i9eVar).a);
        }
        return null;
    }

    public static final jw6 O() {
        jw6 jw6Var = e;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.ChatBubbleOutline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(20.0f, 2.0f, 4.0f, 2.0f);
        q6bVarE.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVarE.o(18.0f);
        q6bVarE.i(4.0f, -4.0f);
        q6bVarE.g(14.0f);
        q6bVarE.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVarE.h(22.0f, 4.0f);
        q6bVarE.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        lra.y(q6bVarE, 20.0f, 16.0f, 6.0f, 16.0f);
        q6bVarE.i(-2.0f, 2.0f);
        tb2.C(q6bVarE, 4.0f, 4.0f, 16.0f, 12.0f);
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        e = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 P() {
        jw6 jw6Var = f;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.CloudUpload", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(19.35f, 10.04f);
        q6bVarI.d(18.67f, 6.59f, 15.64f, 4.0f, 12.0f, 4.0f);
        q6bVarI.d(9.11f, 4.0f, 6.6f, 5.64f, 5.35f, 8.04f);
        q6bVarI.d(2.34f, 8.36f, 0.0f, 10.91f, 0.0f, 14.0f);
        q6bVarI.e(0.0f, 3.31f, 2.69f, 6.0f, 6.0f, 6.0f);
        q6bVarI.g(13.0f);
        q6bVarI.e(2.76f, 0.0f, 5.0f, -2.24f, 5.0f, -5.0f);
        q6bVarI.e(0.0f, -2.64f, -2.05f, -4.78f, -4.65f, -4.96f);
        q6bVarI.c();
        q6bVarI.j(19.0f, 18.0f);
        q6bVarI.f(6.0f);
        q6bVarI.e(-2.21f, 0.0f, -4.0f, -1.79f, -4.0f, -4.0f);
        q6bVarI.e(0.0f, -2.05f, 1.53f, -3.76f, 3.56f, -3.97f);
        q6bVarI.i(1.07f, -0.11f);
        q6bVarI.i(0.5f, -0.95f);
        q6bVarI.d(8.08f, 7.14f, 9.94f, 6.0f, 12.0f, 6.0f);
        q6bVarI.e(2.62f, 0.0f, 4.88f, 1.86f, 5.39f, 4.43f);
        q6bVarI.i(0.3f, 1.5f);
        q6bVarI.i(1.53f, 0.11f);
        q6bVarI.e(1.56f, 0.1f, 2.78f, 1.41f, 2.78f, 2.96f);
        q6bVarI.e(0.0f, 1.65f, -1.35f, 3.0f, -3.0f, 3.0f);
        q6bVarI.c();
        q6bVarI.j(8.0f, 13.0f);
        q6bVarI.g(2.55f);
        q6bVarI.o(3.0f);
        q6bVarI.g(2.9f);
        q6bVarI.o(-3.0f);
        q6bVarI.f(16.0f);
        q6bVarI.i(-4.0f, -4.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        f = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 Q() {
        jw6 jw6Var = h;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("AutoMirrored.Outlined.Comment", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(21.99f, 4.0f);
        q6bVarI.e(0.0f, -1.1f, -0.89f, -2.0f, -1.99f, -2.0f);
        q6bVarI.h(4.0f, 2.0f);
        q6bVarI.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVarI.o(12.0f);
        q6bVarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarI.g(14.0f);
        tb2.B(q6bVarI, 4.0f, 4.0f, -0.01f, -18.0f);
        q6bVarI.j(20.0f, 4.0f);
        q6bVarI.o(13.17f);
        q6bVarI.h(18.83f, 16.0f);
        q6bVarI.h(4.0f, 16.0f);
        q6bVarI.h(4.0f, 4.0f);
        q6bVarI.g(16.0f);
        q6bVarI.c();
        cg5.B(q6bVarI, 6.0f, 12.0f, 12.0f, 2.0f);
        tb2.y(q6bVarI, 6.0f, 14.0f, 6.0f, 9.0f);
        q6bVarI.g(12.0f);
        q6bVarI.o(2.0f);
        q6bVarI.h(6.0f, 11.0f);
        q6bVarI.c();
        cg5.B(q6bVarI, 6.0f, 6.0f, 12.0f, 2.0f);
        q6bVarI.h(6.0f, 8.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        h = jw6VarB;
        return jw6VarB;
    }

    public static final i9e R(bm2 bm2Var, i9e i9eVar) {
        bm2Var.getClass();
        i9eVar.getClass();
        kg2 kg2VarN = N(i9eVar);
        if (kg2VarN != null) {
        }
        return null;
    }

    public static final jw6 S() {
        jw6 jw6Var = i;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(14.06f, 9.02f, 0.92f, 0.92f);
        q6bVarJ.h(5.92f, 19.0f);
        q6bVarJ.h(5.0f, 19.0f);
        q6bVarJ.o(-0.92f);
        q6bVarJ.i(9.06f, -9.06f);
        q6bVarJ.j(17.66f, 3.0f);
        q6bVarJ.e(-0.25f, 0.0f, -0.51f, 0.1f, -0.7f, 0.29f);
        q6bVarJ.i(-1.83f, 1.83f);
        q6bVarJ.i(3.75f, 3.75f);
        q6bVarJ.i(1.83f, -1.83f);
        q6bVarJ.e(0.39f, -0.39f, 0.39f, -1.02f, 0.0f, -1.41f);
        q6bVarJ.i(-2.34f, -2.34f);
        q6bVarJ.e(-0.2f, -0.2f, -0.45f, -0.29f, -0.71f, -0.29f);
        lra.y(q6bVarJ, 14.06f, 6.19f, 3.0f, 17.25f);
        q6bVarJ.h(3.0f, 21.0f);
        q6bVarJ.g(3.75f);
        q6bVarJ.h(17.81f, 9.94f);
        q6bVarJ.i(-3.75f, -3.75f);
        q6bVarJ.c();
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        i = jw6VarB;
        return jw6VarB;
    }

    public static final void T(float f2, int i2, hod hodVar) {
        byte b2;
        hod hodVar2 = hodVar;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        mt0 mt0Var = hodVar2.a;
        int i3 = mt0Var.i;
        int i4 = 0;
        while (true) {
            b2 = 3;
            if (i4 >= 9) {
                break;
            }
            float f3 = i4;
            float f4 = (((22.5f * f3) - 180.0f) * 3.1415927f) / 180.0f;
            double d2 = f4;
            Float f5 = fValueOf;
            float fCos = (((float) Math.cos(d2)) * 30.0f) + 50.0f;
            float fSin = (((float) Math.sin(d2)) * 30.0f) + 58.0f;
            float fSin2 = (((((float) Math.sin((f3 * 1.9f) + k2g.L(f2, 3, 4))) * 0.5f) + 0.5f) * 6.0f) + 15.0f;
            hodVar2.r();
            hodVar2.n(((f4 * 180.0f) / 3.1415927f) + 90.0f, fCos, fSin);
            hod hodVar3 = hodVar2;
            hodVar3.f(-19912, 0.85f, hodVar3.j(fCos, 4.0f + fSin, fCos, fSin - fSin2, fValueOf2, Integer.valueOf(dbg.B(i3, 0.9f)), Float.valueOf(0.5f), Integer.valueOf(dbg.B(-19912, 0.8f)), f5, Integer.valueOf(dbg.B(-19912, 0.0f))), new p30(fCos, fSin, fSin2, (byte) 13));
            hodVar3.m();
            i4++;
            hodVar2 = hodVar3;
            fValueOf = f5;
        }
        Float f6 = fValueOf;
        byte b3 = 5;
        hod hodVar4 = hodVar;
        hod.b(hodVar4, 50.0f, 50.0f, 40.0f, -19912, 0.0f, hodVar4.h(50.0f, 50.0f, 42.0f, b3.d(f2, 0.1f, 0.35f, 3, 4), -19912), 16);
        hodVar4.r();
        hodVar4.n(k2g.V(f2, 0, 6) * 1.2f, 50.0f, 100.0f);
        u6e.B(50.0f, -14143150, dbg.f0(0.35f, -14143150, -14018744), hodVar4);
        int i5 = -1;
        hod.g(hodVar4, dbg.f0(0.12f, -14143150, -1), 0.0f, null, new x02((byte) 2), 6);
        int i6 = 0;
        while (i6 < 2) {
            float f7 = i6 * 7.0f;
            hod.b(hodVar4, 50.0f, 91.0f + f7, 1.6f, -14020, 0.0f, hodVar4.l(49.5f, 90.5f + f7, 1.8f, fValueOf2, Integer.valueOf(i5), f6, -14020), 16);
            i6++;
            hodVar4 = hodVar;
            i5 = -1;
        }
        hod.a(hodVar, new float[]{50.0f, 19.0f, 77.0f, 29.0f, 80.0f, 54.0f, 72.0f, 65.0f, 28.0f, 65.0f, 20.0f, 54.0f, 23.0f, 29.0f}, mt0Var.g, 0.0f, null, 28);
        u6e.E(hodVar, 50.0f);
        u6e.D(hodVar, 50.0f, i2, f2, 0, null, 440);
        hodVar.r();
        hodVar.n(-20.0f, 66.0f, 59.0f);
        hod.q(hodVar, 61.0f, 57.6f, 10.0f, 3.2f, 1.4f, -597048, 0.0f, null, 192);
        hod.q(hodVar, 64.4f, 54.2f, 3.2f, 10.0f, 1.4f, -597048, 0.0f, null, 192);
        hodVar.m();
        float fV = k2g.V(f2, 2, 4) * 1.6f;
        hod.p(hodVar, new float[]{20.0f, 54.0f, 13.0f, 35.0f + fV, 24.0f, 35.0f, 19.0f, 17.0f, 33.0f, 24.0f, 36.0f, 7.0f + fV, 47.0f, 21.0f, 58.0f, 5.0f - fV, 63.0f, 22.0f, 79.0f, 15.0f + fV, 76.0f, 34.0f, 88.0f, 36.0f - fV, 80.0f, 54.0f, 73.0f, 43.0f, 66.0f, 46.0f, 61.0f, 37.0f, 54.0f, 44.0f, 47.0f, 36.0f, 40.0f, 45.0f, 34.0f, 38.0f, 28.0f, 48.0f}, 2.2f, mt0Var.a, 0.0f, hodVar.j(40.0f, 6.0f, 58.0f, 52.0f, fValueOf2, Integer.valueOf(i3), Float.valueOf(0.45f), Integer.valueOf(mt0Var.a), f6, Integer.valueOf(mt0Var.g)), 8);
        hod.x(hodVar, -1, 1.8f, 0.5f, null, new x02(b2), 8);
        hod.g(hodVar, -1750963, 0.0f, hod.C(72.0f, 84.0f, dbg.f0(0.15f, -1750963, -1), dbg.f0(0.3f, -1750963, -14018744), hodVar), new x02(b3), 2);
        hod.g(hodVar, -1750963, 0.0f, hodVar.j(60.0f, 78.0f, 96.0f, 80.0f, fValueOf2, -1750963, f6, Integer.valueOf(dbg.f0(0.35f, -1750963, -14018744))), new n30(k2g.V(f2, 2, 4), k2g.U(f2, 0.3f, 2), (byte) 4), 2);
        hodVar.m();
        u6e.c0(hodVar, 50.0f, 26.0f, i2, f2);
    }

    public static final void V(float f2, int i2, hod hodVar) {
        int i3;
        int i4;
        byte b2;
        int i5;
        int i6;
        int i7;
        hod hodVar2 = hodVar;
        Float fValueOf = Float.valueOf(0.5f);
        Float fValueOf2 = Float.valueOf(0.4f);
        Float fValueOf3 = Float.valueOf(1.0f);
        mt0 mt0Var = hodVar2.a;
        int i8 = mt0Var.i;
        int i9 = mt0Var.a;
        hodVar2.r();
        Float fValueOf4 = Float.valueOf(0.0f);
        int i10 = 0;
        char c2 = 6;
        float f3 = 100.0f;
        hodVar2.n(k2g.V(f2, 0, 6) * 1.2f, 50.0f, 100.0f);
        int i11 = 2;
        float[] fArr = new float[2];
        float f4 = 50.0f;
        int i12 = 0;
        while (true) {
            i3 = 1;
            if (i12 >= 2) {
                break;
            }
            fArr[i12] = ((k2g.U(f2, i12 * 0.18f, 1) * 3.5f) + 2.0f) * ((i12 << 1) - 1);
            i12++;
            f3 = f3;
        }
        float f5 = f3;
        float[] fArr2 = new float[2];
        int i13 = 0;
        while (true) {
            i4 = i3;
            if (i13 >= 2) {
                break;
            }
            fArr2[i13] = k2g.U(f2, (i13 * 0.25f) + 0.1f, 2) * 2.2f;
            i13++;
            i3 = i4;
        }
        int i14 = 0;
        while (true) {
            b2 = 20;
            i5 = i8;
            if (i14 >= i11) {
                break;
            }
            int i15 = (i14 << 1) - 1;
            float[] fArr3 = new float[28];
            fArr3[i10] = 30.0f;
            fArr3[i4] = 19.0f;
            fArr3[i11] = 21.0f;
            fArr3[3] = 13.0f;
            fArr3[4] = 10.0f;
            fArr3[5] = 18.0f;
            fArr3[c2] = 4.0f;
            fArr3[7] = 33.0f;
            fArr3[8] = 5.0f;
            fArr3[9] = 52.0f;
            fArr3[10] = 9.0f;
            fArr3[11] = 70.0f;
            fArr3[12] = 7.0f;
            fArr3[13] = 86.0f;
            fArr3[14] = 13.0f;
            fArr3[15] = 99.0f;
            fArr3[16] = 16.0f;
            fArr3[17] = 87.0f;
            fArr3[18] = 17.0f;
            fArr3[19] = 71.0f;
            fArr3[20] = 14.0f;
            fArr3[21] = 53.0f;
            fArr3[22] = 15.0f;
            fArr3[23] = 37.0f;
            fArr3[24] = 21.0f;
            fArr3[25] = 27.0f;
            fArr3[26] = 29.0f;
            fArr3[27] = 27.0f;
            int iD = ul8.D(i10, 27, i11);
            if (iD >= 0) {
                while (true) {
                    float f6 = (fArr3[i10 + 1] - 25.0f) / 75.0f;
                    i7 = i11;
                    float f7 = f6 < 0.0f ? 0.0f : f6;
                    i6 = i14;
                    float fB = b3.b(fArr2[i6], f7, f7, fArr3[i10]);
                    fArr3[i10] = fB;
                    if (i15 > 0) {
                        fArr3[i10] = f5 - fB;
                    }
                    if (i10 != iD) {
                        i10 += 2;
                        i11 = i7;
                        i14 = i6;
                    }
                }
            } else {
                i6 = i14;
                i7 = i11;
            }
            float f8 = i15;
            float f9 = f4 - (25.0f * f8);
            hodVar2.r();
            hodVar2.n(fArr[i6], f9, 22.0f);
            int i16 = mt0Var.a;
            float f10 = (f8 * 6.0f) + f9;
            float f11 = (f8 * 14.0f) + f9;
            Integer numValueOf = Integer.valueOf(i5);
            Float fValueOf5 = Float.valueOf(0.3f);
            Integer numValueOf2 = Integer.valueOf(i9);
            Integer numValueOf3 = Integer.valueOf(mt0Var.h);
            Number[] numberArr = new Number[6];
            numberArr[i10] = fValueOf4;
            numberArr[i4] = numValueOf;
            numberArr[i7] = fValueOf5;
            numberArr[3] = numValueOf2;
            numberArr[4] = fValueOf3;
            numberArr[5] = numValueOf3;
            int i17 = i10;
            hod.g(hodVar, i16, 0.0f, hodVar.j(f10, 14.0f, f11, 96.0f, numberArr), new y02(fArr3, i17 == true ? (byte) 1 : (byte) 0), 2);
            hodVar.m();
            i10 = i17 == true ? 1 : 0;
            hodVar2 = hodVar;
            i9 = i9;
            i14 = i6 + 1;
            f4 = f4;
            i8 = i5;
            f5 = f5;
            c2 = 6;
            i11 = 2;
        }
        int i18 = i9;
        float f12 = f4;
        hod hodVar3 = hodVar2;
        int i19 = i10;
        hod.x(hodVar3, -1, 1.5f, 0.4f, null, new f5(hodVar3, fArr, fArr2, b2), 8);
        hod.a(hodVar, new float[]{50.0f, 19.0f, 76.0f, 28.0f, 80.0f, 52.0f, 76.0f, 70.0f, 24.0f, 70.0f, 20.0f, 52.0f, 24.0f, 28.0f}, mt0Var.g, 0.0f, null, 28);
        int iF0 = dbg.f0(0.08f, -1033, i18);
        u6e.B(50.0f, iF0, dbg.f0(0.38f, iF0, dbg.f0(0.3f, i18, -14018744)), hodVar);
        float fU = k2g.U(f2, 0.2f, 2) * 1.6f;
        Integer numValueOf4 = Integer.valueOf(dbg.f0(0.35f, -45173, -1));
        Integer numValueOf5 = Integer.valueOf(dbg.f0(0.4f, -45173, -14018744));
        int i20 = 6;
        Number[] numberArr2 = new Number[6];
        numberArr2[i19 == true ? 1 : 0] = fValueOf4;
        numberArr2[i4] = numValueOf4;
        numberArr2[2] = fValueOf;
        numberArr2[3] = -45173;
        numberArr2[4] = fValueOf3;
        numberArr2[5] = numValueOf5;
        hod.g(hodVar, -45173, 0.0f, hodVar.j(36.0f, 78.0f, 62.0f, 99.0f, numberArr2), new gf(fU, (byte) 17), 2);
        Number[] numberArr3 = new Number[6];
        numberArr3[i19 == true ? 1 : 0] = fValueOf4;
        numberArr3[i4] = -1;
        numberArr3[2] = fValueOf2;
        numberArr3[3] = -14020;
        numberArr3[4] = fValueOf3;
        numberArr3[5] = -2062817;
        hod.g(hodVar, -14020, 0.0f, hodVar.l(48.5f, 83.0f, 5.0f, numberArr3), new x02((byte) 17), 2);
        u6e.E(hodVar, 50.0f);
        int i21 = mt0Var.a;
        Integer numValueOf6 = Integer.valueOf(i5);
        Integer numValueOf7 = Integer.valueOf(i18);
        Integer numValueOf8 = Integer.valueOf(mt0Var.g);
        Number[] numberArr4 = new Number[6];
        numberArr4[i19 == true ? 1 : 0] = fValueOf4;
        numberArr4[i4] = numValueOf6;
        numberArr4[2] = fValueOf2;
        numberArr4[3] = numValueOf7;
        numberArr4[4] = fValueOf3;
        numberArr4[5] = numValueOf8;
        hod.g(hodVar, i21, 0.0f, hodVar.j(38.0f, 20.0f, 60.0f, 62.0f, numberArr4), new x02((byte) 18), 2);
        hod.x(hodVar, -1, 1.8f, 0.5f, null, new x02((byte) 19), 8);
        int i22 = 4;
        u6e.D(hodVar, 50.0f, i2, f2, 0, null, 440);
        hod hodVar4 = hodVar;
        float f13 = f2;
        int[] iArr = {-1, i4};
        int i23 = i19 == true ? 1 : 0;
        while (i23 < 2) {
            float f14 = iArr[i23];
            float f15 = f12 - (f14 * 25.0f);
            float fD = b3.d(f13, 6.0f, f14 * 12.0f, 2, i22);
            Float fValueOf6 = Float.valueOf(0.45f);
            Number[] numberArr5 = new Number[i20];
            numberArr5[i19 == true ? 1 : 0] = fValueOf4;
            numberArr5[i4] = -1;
            numberArr5[2] = fValueOf6;
            numberArr5[3] = -14020;
            numberArr5[i22] = fValueOf3;
            numberArr5[5] = -2062817;
            hod.v(hodVar, f15, 25.0f, 4.6f, -14020, fD, hodVar4.l(f15 - 1.2f, 23.5f, 5.5f, numberArr5), 48);
            hodVar4 = hodVar;
            i23 = (i23 == true ? 1 : 0) + 1;
            f13 = f13;
            i22 = 4;
            i20 = 6;
        }
        float f16 = f13;
        hodVar4.r();
        hodVar4.n((k2g.U(f16, 0.25f, i4) * 7.0f) - 8.0f, 76.0f, 86.0f);
        hodVar.k(76.0f, 86.0f, 81.0f, 55.0f, 2.6f, 1.0f, -1);
        float fM = k2g.M(k2g.C(f16, 2, 4), 0.5f, 0.5f);
        hod.b(hodVar, 81.5f, 50.0f, 12.0f, -14020, 0.0f, hodVar.h(81.5f, 50.0f, 12.0f, (fM * 0.4f) + 0.45f, -5722), 16);
        float fV = k2g.V(f16, i4, 4) * 10.0f;
        Number[] numberArr6 = new Number[6];
        numberArr6[i19 == true ? 1 : 0] = fValueOf4;
        numberArr6[i4] = -1;
        numberArr6[2] = fValueOf2;
        numberArr6[3] = -14020;
        numberArr6[4] = fValueOf3;
        numberArr6[5] = -2062817;
        hod.v(hodVar, 81.5f, 50.0f, 7.2f, -14020, fV, hodVar.l(79.5f, 47.5f, 8.0f, numberArr6), 48);
        hodVar.t(84.1f, 47.4f, (fM * 5.0f) + 2.0f, (fM * 0.7f) + 0.3f, -1);
        hod.e(hodVar, 77.0f, 94.0f, 7.0f, 5.0f, iF0, 0.0f, hod.C(89.0f, 99.0f, -1, dbg.f0(0.38f, iF0, dbg.f0(0.3f, i18, -14018744)), hodVar), 32);
        Number[] numberArr7 = new Number[6];
        numberArr7[i19 == true ? 1 : 0] = fValueOf4;
        numberArr7[i4] = -1;
        numberArr7[2] = fValueOf;
        numberArr7[3] = -725256;
        numberArr7[4] = fValueOf3;
        numberArr7[5] = -4608298;
        hod.e(hodVar, 76.0f, 87.0f, 4.8f, 4.2f, -1, 0.0f, hodVar.l(74.5f, 85.5f, 6.5f, numberArr7), 32);
        hodVar.m();
        hod.g(hodVar, -2821, 0.95f, null, new gf(f16, (byte) 19), 4);
        u6e.c0(hodVar, 50.0f, 26.0f, i2, f16);
        hodVar.m();
    }

    public static final void W(float f2, int i2, hod hodVar) {
        hodVar.r();
        Float fValueOf = Float.valueOf(0.0f);
        hodVar.n(k2g.V(f2, 0, 6) * 1.6f, 50.0f, 100.0f);
        hodVar.y(0.0f, k2g.U(f2, 0.1f, 2) * 0.8f);
        mt0 mt0Var = hodVar.a;
        Float fValueOf2 = Float.valueOf(0.45f);
        Float fValueOf3 = Float.valueOf(1.0f);
        byte b2 = 5;
        hod.a(hodVar, new float[]{50.0f, 10.0f, 74.0f, 16.0f, 84.0f, 36.0f, 84.0f, 56.0f, 78.0f, 68.0f, 22.0f, 68.0f, 16.0f, 56.0f, 16.0f, 36.0f, 26.0f, 16.0f}, -1775117, 0.0f, hodVar.l(38.0f, 20.0f, 58.0f, fValueOf, -1, fValueOf2, -1775117, fValueOf3, -8023376), 20);
        u6e.B(50.0f, -14012603, -15328985, hodVar);
        hod.g(hodVar, -1775117, 0.0f, hodVar.j(20.0f, 80.0f, 40.0f, 104.0f, fValueOf, -1, fValueOf3, -8023376), new x02((byte) 6), 2);
        hod.g(hodVar, -1775117, 0.0f, hod.C(67.0f, 85.0f, -1, -8023376, hodVar), new x02((byte) 10), 2);
        hod.x(hodVar, mt0Var.a, 4.5f, (b3.d(f2, 0.5f, 0.5f, 2, 4) * 0.25f) + 0.25f, null, new x02((byte) 11), 8);
        int i3 = mt0Var.a;
        hod.x(hodVar, dbg.f0(0.35f, i3, -1), 1.3f, 0.0f, null, new x02((byte) 12), 12);
        u6e.E(hodVar, 50.0f);
        int i4 = mt0Var.a;
        int i5 = mt0Var.i;
        hod.g(hodVar, i4, 0.0f, hod.C(34.0f, 47.0f, i5, mt0Var.g, hodVar), new x02((byte) 13), 2);
        u6e.D(hodVar, 50.0f, i2, f2, 0, null, 440);
        Float fValueOf4 = Float.valueOf(0.6f);
        hod.g(hodVar, -1775117, 0.0f, hodVar.j(30.0f, 24.0f, 60.0f, 40.0f, fValueOf, -1, fValueOf4, -1775117, fValueOf3, -8023376), new x02((byte) 14), 2);
        hod.g(hodVar, -15063992, 0.0f, hodVar.j(50.0f, 13.0f, 50.0f, 29.0f, fValueOf, -13283185, fValueOf4, -15327169, fValueOf3, -15920602), new x02((byte) 15), 2);
        byte b3 = 16;
        hod.x(hodVar, mt0Var.a, 1.7f, 0.0f, null, new x02(b3), 12);
        hod.x(hodVar, -9637121, 0.9f, 0.85f, null, new gf(k2g.z(k2g.M(k2g.C(f2, 2, 4), 0.55f, 0.5f) * 1.6f) * 9.0f, b3), 8);
        float fB = k2g.B(f2, 0.2f, 1);
        float f3 = (44.0f * fB) + 28.0f;
        float f4 = (f3 - 50.0f) / 25.0f;
        float fSin = (float) Math.sin(fB * 3.1415927f);
        if (fSin < 0.0f) {
            fSin = 0.0f;
        }
        hod.x(hodVar, -9637121, 1.6f, fSin, null, new n30(f3, f4, b2), 8);
        hod.x(hodVar, -1, 1.4f, 0.55f, null, new x02((byte) 7), 8);
        hod.g(hodVar, mt0Var.a, 0.0f, hodVar.j(50.0f, 28.0f, 50.0f, 62.0f, fValueOf, Integer.valueOf(i5), fValueOf2, Integer.valueOf(i3), fValueOf3, Integer.valueOf(mt0Var.h)), new x02((byte) 8), 2);
        float fM = k2g.M(k2g.C(f2, 3, 4), 0.3f, 0.4f);
        hod.b(hodVar, 21.5f, 54.0f, 5.0f, -10682467, 0.0f, hodVar.h(21.5f, 54.0f, 5.0f, (0.6f * fM) + 0.3f, -10682467), 16);
        hod.b(hodVar, 21.5f, 54.0f, 1.6f, dbg.f0((fM * 0.5f) + 0.3f, -10682467, -1), 0.0f, null, 48);
        hod.x(hodVar, -12959915, 1.6f, 0.0f, null, new x02((byte) 9), 12);
        hod.q(hodVar, 59.5f, 67.6f, 5.0f, 3.8f, 1.9f, -12959915, 0.0f, hod.C(67.6f, 71.4f, -9801072, -14276036, hodVar), 64);
        u6e.c0(hodVar, 50.0f, 26.0f, i2, f2);
        hodVar.m();
    }

    public static final List X(List list) {
        return ql2.n1(list, new s7(new pk5((byte) 28), (byte) 8));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0288  */
    /* JADX WARN: Code duplicated, block: B:20:0x028c  */
    public static final void Y(float f2, int i2, hod hodVar) {
        float f3;
        int iF0 = dbg.f0(0.4f, -2607542, -14018744);
        hodVar.r();
        Float fValueOf = Float.valueOf(0.0f);
        byte b2 = 0;
        hodVar.n(k2g.V(f2, 0, 6) * 1.4f, 50.0f, 100.0f);
        float fV = k2g.V(f2, 2, 4);
        float fU = k2g.U(f2, 0.3f, 2);
        mt0 mt0Var = hodVar.a;
        Integer numValueOf = Integer.valueOf(dbg.f0(0.12f, -2607542, -1));
        Float fValueOf2 = Float.valueOf(1.0f);
        hod.g(hodVar, -2607542, 0.0f, hodVar.j(58.0f, 80.0f, 112.0f, 66.0f, fValueOf, numValueOf, fValueOf2, Integer.valueOf(iF0)), new n30(fV, fU, (byte) 6), 2);
        Float fValueOf3 = Float.valueOf(0.5f);
        hod.a(hodVar, new float[]{50.0f, 28.0f, 77.0f, 35.0f, 85.0f, 56.0f, 82.0f, 76.0f, 66.0f, 84.0f, 34.0f, 84.0f, 18.0f, 76.0f, 15.0f, 56.0f, 23.0f, 35.0f}, -13288612, 0.0f, hodVar.j(30.0f, 30.0f, 70.0f, 84.0f, fValueOf, -10853744, fValueOf3, -13288612, fValueOf2, -15000013), 20);
        u6e.B(50.0f, -13288612, -15000013, hodVar);
        hod.g(hodVar, -10853744, 0.8f, null, new x02((byte) 20), 4);
        u6e.E(hodVar, 50.0f);
        float fU2 = k2g.U(f2, 0.15f, 2) * 1.4f;
        hod.p(hodVar, new float[]{24.0f, 36.0f, 15.0f, 27.0f + fU2, 28.0f, 24.0f, 31.0f, 9.0f + fU2, 40.0f, 18.0f, 52.0f, 3.0f - fU2, 54.0f, 16.0f, 71.0f, 8.0f + fU2, 65.0f, 21.0f, 86.0f, 19.0f - fU2, 74.0f, 29.0f, 90.0f, 33.0f + fU2, 76.0f, 37.0f}, 2.0f, mt0Var.a, 0.0f, hodVar.j(36.0f, 4.0f, 62.0f, 38.0f, fValueOf, Integer.valueOf(mt0Var.i), Float.valueOf(0.45f), Integer.valueOf(mt0Var.a), fValueOf2, Integer.valueOf(mt0Var.g)), 8);
        hod.x(hodVar, -1, 1.6f, 0.5f, null, new x02((byte) 21), 8);
        u6e.D(hodVar, 50.0f, i2, f2, 0, null, 392);
        hod.g(hodVar, -13288612, 0.0f, hodVar.j(40.0f, 60.0f, 60.0f, 82.0f, fValueOf, -10853744, Float.valueOf(0.55f), -13288612, fValueOf2, -15000013), new x02((byte) 22), 2);
        float fC = b3.c(f2, 0.4f, 0.5f, 71.0f, 2);
        if (i2 == 0) {
            f3 = 2.0f;
        } else if (i2 == 1) {
            f3 = 3.4f;
        } else if (i2 == 2) {
            f3 = 2.0f;
        } else if (i2 == 3) {
            f3 = -1.0f;
        } else if (i2 == 5) {
            f3 = 2.0f;
        } else if (i2 == 6) {
            f3 = 3.4f;
        } else if (i2 == 8) {
            f3 = -2.4f;
        } else if (i2 != 9) {
            f3 = 0.4f;
        } else {
            f3 = 3.4f;
        }
        hod.x(hodVar, -15000013, 1.3f, 0.75f, null, new z02(i2, fC, f3, b2), 8);
        hod.x(hodVar, -10853744, 1.6f, 0.55f, null, new x02((byte) 23), 8);
        hod.g(hodVar, -13288612, 0.0f, hodVar.j(20.0f, 34.0f, 40.0f, 80.0f, fValueOf, -10853744, Float.valueOf(0.6f), -13288612, fValueOf2, -15000013), new x02((byte) 24), 2);
        hod.g(hodVar, -2607542, 0.0f, hod.C(29.0f, 40.0f, dbg.f0(0.2f, -2607542, -1), iF0, hodVar), new n30(k2g.U(f2, 0.1f, 3), k2g.U(f2, 0.4f, 3), (byte) 7), 2);
        hodVar.r();
        float fU3 = (k2g.U(f2, 0.6f, 2) * 1.5f) + 78.0f;
        hodVar.n(k2g.C(f2, 3, 4) * 360.0f, 21.0f, fU3);
        hod.g(hodVar, -3550488, 0.0f, hodVar.l(18.0f, fU3 - 3.0f, 12.0f, fValueOf, -1, fValueOf3, -4668451, fValueOf2, -9536868), new m30(hodVar, fU3, (byte) 2), 2);
        hod.b(hodVar, 21.0f, fU3, 3.6f, -2607542, 0.0f, hodVar.l(20.0f, fU3 - 1.0f, 4.0f, fValueOf, Integer.valueOf(dbg.f0(0.4f, -2607542, -1)), fValueOf2, Integer.valueOf(iF0)), 16);
        hodVar.m();
        hod.g(hodVar, -10697621, 0.9f, null, new m30(f2, hodVar, (byte) 3), 4);
        u6e.c0(hodVar, 50.0f, 26.0f, i2, f2);
        hodVar.m();
    }

    public static final void Z(ot3 ot3Var, String str, gt5 gt5Var) {
        ot3Var.getClass();
        if (!(ot3Var instanceof t0)) {
            ds.r("impossible");
            return;
        }
        t0 t0Var = (t0) ot3Var;
        bki.h(1, gt5Var);
        vc0 vc0VarH = t0Var.h();
        t0 t0VarS = t0Var.s();
        gt5Var.j(t0VarS);
        vc0VarH.c(new vra(str, new b23(t0VarS.h().b)));
    }

    public static final void a(int i2, et5 et5Var, et5 et5Var2, uu5 uu5Var, boolean z) {
        uu5 uu5Var2;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(1656984385);
        int i3 = (uu5Var.h(z) ? 4 : 2) | i2 | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(et5Var2) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            uu5Var2 = uu5Var;
            sl8.a(null, gt9.a, null, null, ul8.N(-1509427282, new iz1(et5Var2, z, et5Var), uu5Var), uu5Var2, 24576, 13);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new iz1(z, et5Var, et5Var2, i2);
        }
    }

    public static final ni4 a0(List list) {
        Object obj;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (((ni4) obj2).f) {
                arrayList.add(obj2);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
        } while (!((ni4) obj).b.equals("cinopsys_backup.json.gz"));
        ni4 ni4Var = (ni4) obj;
        return ni4Var == null ? (ni4) ql2.M0(arrayList) : ni4Var;
    }

    public static final void b(String str, gt5 gt5Var, sr9 sr9Var, float f2, uu5 uu5Var, int i2, int i3) {
        int i4;
        uu5Var.k0(-760283924);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        int i5 = i3 & 8;
        if (i5 != 0) {
            i4 |= 3072;
        } else if ((i2 & 3072) == 0) {
            i4 |= uu5Var.d(f2) ? 2048 : 1024;
        }
        if (uu5Var.Y(i4 & 1, (i4 & 1171) != 1170)) {
            if (i5 != 0) {
                f2 = 36.0f;
            }
            if (str == null || str.length() == 0) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new g24(str, gt5Var, sr9Var, f2, i2, i3, (byte) 0);
                    return;
                }
                return;
            }
            hv6 hv6Var = new hv6((Context) uu5Var.k(st.b));
            hv6Var.c = str;
            qgl.a(hv6Var.a(), null, dtk.g(ick.Z(ttf.p(sr9Var, f2), gt5Var), khd.a), s73.a, uu5Var, 1572912, 1976);
        } else {
            uu5Var.b0();
        }
        float f3 = f2;
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new g24(str, gt5Var, sr9Var, f3, i2, i3, (byte) 1);
        }
    }

    public static final ni4 b0(List list) {
        Object next;
        Iterator it = X(list).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ni4) next).f);
        ni4 ni4Var = (ni4) next;
        return ni4Var == null ? a0(list) : ni4Var;
    }

    public static final void c(String str, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        String str2;
        int i3;
        uu5Var.k0(-1312465571);
        if ((i2 & 6) == 0) {
            str2 = str;
            i3 = (uu5Var.g(str2) ? 4 : 2) | i2;
        } else {
            str2 = str;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(null) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            r4h.b(str2, ick.Z(sr9Var, gt5Var), 0L, null, 0L, null, po5.A, 0L, null, null, 0L, 2, false, 1, 0, null, t5h.a(((pl8) uu5Var.k(sl8.a)).b.h, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16769023), uu5Var, (i3 & 14) | 1572864, 24960, 110524);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) str, (Object) gt5Var, (Object) sr9Var, i2, (byte) 10);
        }
    }

    public static final float c0(uu5 uu5Var) {
        float fB = ff4.b(((lp7) ((c9k) uu5Var.k(x13.q))).a());
        WeakHashMap weakHashMap = mak.w;
        return ((cf4) zsk.x(new cf4((((((fB * 9.0f) + 0.0f) / 16.0f) + 0.0f) - nal.c(e9e.j(uu5Var).f, uu5Var).d()) + 0.0f), new cf4(0.0f), new cf4(280.0f))).q;
    }

    public static final void d(et5 et5Var, final gt5 gt5Var, final t5h t5hVar, final Float f2, final long j2, final sr9 sr9Var, uu5 uu5Var, final int i2) {
        et5 et5Var2;
        int i3;
        t5h t5hVar2;
        b40 b40Var;
        int i4;
        uu5Var.k0(-547089200);
        if ((i2 & 6) == 0) {
            et5Var2 = et5Var;
            i3 = (uu5Var.i(et5Var2) ? 4 : 2) | i2;
        } else {
            et5Var2 = et5Var;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            t5hVar2 = t5hVar;
            i3 |= uu5Var.g(t5hVar2) ? 256 : 128;
        } else {
            t5hVar2 = t5hVar;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.g(f2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var.f(j2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 131072 : 65536;
        }
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            String str = (String) gt5Var.j(et5Var2.b());
            if (f2 != null) {
                float fFloatValue = f2.floatValue();
                str.getClass();
                z30 z30Var = new z30();
                f2g f2gVar = new f2g(j2, qt.M(fFloatValue, 8589934592L), po5.z, (fo5) null, (io5) null, (gn5) null, (String) null, qt.M(0.0f, 8589934592L), (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65400);
                for (int i5 = 0; i5 < str.length(); i5 = i4) {
                    boolean zIsDigit = Character.isDigit(str.charAt(i5));
                    i4 = i5 + 1;
                    while (i4 < str.length() && Character.isDigit(str.charAt(i4)) == zIsDigit) {
                        i4++;
                    }
                    if (zIsDigit) {
                        z30Var.b(i5, i4, str);
                    } else {
                        int length = i4 < str.length() ? xcg.z1(str.substring(i5, i4)).toString().length() + i5 : i4;
                        if (length > i5) {
                            int i6 = z30Var.i(f2gVar);
                            try {
                                z30Var.b(i5, length, str);
                                z30Var.g(i6);
                            } catch (Throwable th) {
                                z30Var.g(i6);
                                throw th;
                            }
                        }
                        z30Var.b(length, i4, str);
                    }
                }
                b40Var = z30Var.j();
            } else {
                b40Var = new b40(str);
            }
            r4h.c(b40Var, sr9Var, 0L, 0L, null, 0L, null, 0L, 3, false, 1, 0, null, null, t5hVar2, uu5Var, (i3 >> 12) & 112, ((i3 << 18) & 234881024) | 28032, 233468);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final et5 et5Var3 = et5Var2;
            f0dVarW.d = new ut5() { // from class: tc3
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    sy1.d(et5Var3, gt5Var, t5hVar, f2, j2, sr9Var, (uu5) obj, nal.K(i2 | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void d0(float f2, int i2, hod hodVar) {
        hodVar.r();
        Float fValueOf = Float.valueOf(0.0f);
        float fV = k2g.V(f2, 0, 6);
        Float fValueOf2 = Float.valueOf(1.0f);
        hodVar.n(fV * 1.0f, 50.0f, 100.0f);
        hodVar.r();
        hodVar.n(b3.c(f2, 0.3f, 2.5f, -9.0f, 1), 50.0f, 76.0f);
        byte b2 = 4;
        hod.e(hodVar, 50.0f, 42.0f, 44.0f, 38.0f, -2247062, 0.0f, hodVar.l(44.0f, 34.0f, 46.0f, fValueOf, -465232, Float.valueOf(0.55f), -2247062, fValueOf2, -6393036), 32);
        hod.x(hodVar, -7707600, 0.9f, 0.4f, null, new x02(b2), 8);
        hodVar.m();
        hodVar.r();
        hodVar.n(-27.0f, 26.0f, 78.0f);
        hod.q(hodVar, 23.6f, 44.0f, 4.8f, 33.0f, 2.2f, -15328446, 0.0f, hodVar.j(23.6f, 0.0f, 28.4f, 0.0f, fValueOf, -12761990, fValueOf2, -15723730), 64);
        hod.x(hodVar, -923953, 1.1f, 0.9f, null, new x02((byte) 26), 8);
        Float fValueOf3 = Float.valueOf(0.5f);
        hod.g(hodVar, -12963002, 0.0f, hodVar.j(18.0f, 76.0f, 34.0f, 81.0f, fValueOf, -4611478, fValueOf3, -9545158, fValueOf2, -13753036), new x02(hodVar), 2);
        float fT = zsk.t((k2g.C(f2, 0, 6) - 0.15f) / 0.4f, 0.0f, 1.0f);
        float f3 = 74.0f - (30.0f * fT);
        mt0 mt0Var = hodVar.a;
        int i3 = mt0Var.a;
        int i4 = mt0Var.i;
        int i5 = mt0Var.g;
        float fSin = (float) Math.sin(fT * 3.1415927f);
        if (fSin < 0.0f) {
            fSin = 0.0f;
        }
        byte b3 = 20;
        hod.x(hodVar, -1, 1.6f, fSin, null, new gf(f3, b3), 8);
        hodVar.m();
        u6e.B(50.0f, -13945482, -15328446, hodVar);
        byte b4 = 18;
        hod.g(hodVar, -725278, 0.0f, null, new ta1(b4), 6);
        hod.g(hodVar, -15328446, 0.0f, null, new ta1((byte) 19), 6);
        hod.g(hodVar, -6311681, 0.35f, null, new ta1(b3), 4);
        hod.x(hodVar, -4048321, 1.5f, 0.0f, null, new ta1((byte) 21), 12);
        u6e.E(hodVar, 50.0f);
        u6e.D(hodVar, 50.0f, i2, f2, 0, null, 440);
        hod.g(hodVar, mt0Var.a, 0.0f, hodVar.j(40.0f, 20.0f, 60.0f, 50.0f, fValueOf, Integer.valueOf(i4), Float.valueOf(0.45f), Integer.valueOf(i3), fValueOf2, Integer.valueOf(i5)), new ta1((byte) 22), 2);
        hod.x(hodVar, -1, 1.6f, 0.45f, null, new ta1((byte) 23), 8);
        float fD = b3.d(f2, 0.6f, k2g.U(f2, 0.1f, 1) * 2.0f, 3, 4);
        int i6 = mt0Var.a;
        hod.g(hodVar, i6, 0.0f, hodVar.j(56.0f, 34.0f, 62.0f, 54.0f, fValueOf, Integer.valueOf(i6), fValueOf2, Integer.valueOf(i5)), new gf(fD, (byte) 15), 2);
        hod.g(hodVar, mt0Var.a, 0.0f, hodVar.j(44.0f, 6.0f, 58.0f, 24.0f, fValueOf, Integer.valueOf(i4), fValueOf3, Integer.valueOf(i3), fValueOf2, Integer.valueOf(i5)), new gf(k2g.U(f2, 0.2f, 2) * 1.2f, b4), 2);
        hod.x(hodVar, -4048321, 2.0f, 0.0f, null, new x02((byte) 25), 12);
        hod.g(hodVar, -18481, 0.0f, hodVar.j(0.0f, 0.0f, 100.0f, 100.0f, fValueOf, -7188, fValueOf2, -28748), new m30(f2, hodVar, b2), 2);
        u6e.c0(hodVar, 50.0f, 26.0f, i2, f2);
        hodVar.m();
    }

    public static final void e(long j2, gt5 gt5Var, t5h t5hVar, sr9 sr9Var, float f2, long j3, boolean z, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        float f3;
        long j4;
        boolean zBooleanValue;
        char c2;
        Object obj;
        Object uc3Var;
        d5g d5gVar;
        Object obj2;
        int i3;
        int i4;
        gt5Var.getClass();
        uu5Var.k0(1823549754);
        int i5 = i2 | (uu5Var.f(j2) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(t5hVar) ? 256 : 128) | 224256 | (uu5Var.h(z) ? 1048576 : 524288) | 12582912;
        if (uu5Var.Y(i5 & 1, (4793491 & i5) != 4793490)) {
            long jE = rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u);
            if (z) {
                uu5Var.i0(84666753);
                zBooleanValue = ((Boolean) uu5Var.k(e37.a)).booleanValue();
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1670328435);
                uu5Var.r(false);
                zBooleanValue = true;
            }
            Object objT = uu5Var.T();
            Object obj3 = a13.a;
            Object obj4 = objT;
            if (objT == obj3) {
                Object objA = bf3.a(zBooleanValue ? 1.0f : 0.0f);
                uu5Var.t0(objA);
                obj4 = objA;
            }
            yz yzVar = (yz) obj4;
            Object objT2 = uu5Var.T();
            Object obj5 = objT2;
            if (objT2 == obj3) {
                Object d4bVar = new d4b(zBooleanValue ? j2 : 0L);
                uu5Var.t0(d4bVar);
                obj5 = d4bVar;
            }
            d4b d4bVar2 = (d4b) obj5;
            Object objT3 = uu5Var.T();
            Object obj6 = objT3;
            if (objT3 == obj3) {
                Object d4bVar3 = new d4b(j2);
                uu5Var.t0(d4bVar3);
                obj6 = d4bVar3;
            }
            d4b d4bVar4 = (d4b) obj6;
            Object objT4 = uu5Var.T();
            if (objT4 == obj3) {
                c2 = ' ';
                Object objA2 = gzf.a(new u01((Object) yzVar, (Object) d4bVar2, (Object) d4bVar4, (byte) 9));
                uu5Var.t0(objA2);
                obj = objA2;
            } else {
                c2 = ' ';
                obj = objT4;
            }
            d5g d5gVar2 = (d5g) obj;
            Long lValueOf = Long.valueOf(j2);
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            boolean zI = ((i5 & 14) == 4) | uu5Var.i(yzVar) | uu5Var.h(zBooleanValue);
            Object objT5 = uu5Var.T();
            if (zI || objT5 == obj3) {
                boolean z2 = zBooleanValue;
                d5gVar = d5gVar2;
                obj2 = obj3;
                i3 = 1;
                i4 = 0;
                uc3Var = new uc3(j2, d5gVar, yzVar, z2, d4bVar4, d4bVar2, null);
                uu5Var.t0(uc3Var);
            } else {
                d5gVar = d5gVar2;
                obj2 = obj3;
                uc3Var = objT5;
                i3 = 1;
                i4 = 0;
            }
            jn4.i(lValueOf, boolValueOf, (ut5) uc3Var, uu5Var);
            String str = (String) gt5Var.j(Long.valueOf(j2));
            c5h c5hVarS = zsk.S(i4, i3, uu5Var);
            int i6 = i5 & 896;
            int i7 = (uu5Var.g(str) ? 1 : 0) | (i6 == 256 ? i3 : i4) | (uu5Var.g(c5hVarS) ? 1 : 0);
            Object objT6 = uu5Var.T();
            Object obj7 = obj2;
            Object obj8 = objT6;
            if (i7 != 0 || objT6 == obj7) {
                Object objValueOf = Integer.valueOf((int) (c5h.b(c5hVarS, new b40(str), t5hVar, 0, false, 1, 0L, null, null, null, null, 4068).c >> c2));
                uu5Var.t0(objValueOf);
                obj8 = objValueOf;
            }
            int iIntValue = ((Number) obj8).intValue();
            Object objT7 = uu5Var.T();
            Object obj9 = objT7;
            if (objT7 == obj7) {
                Object taVar = new ta(d5gVar, (byte) 4);
                uu5Var.t0(taVar);
                obj9 = taVar;
            }
            et5 et5Var = (et5) obj9;
            float fH0 = ((w04) uu5Var.k(x13.e)).h0(iIntValue);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarT = ttf.t(pr9Var, fH0);
            boolean zG = uu5Var.g(str);
            Object objT8 = uu5Var.T();
            Object obj10 = objT8;
            if (zG || objT8 == obj7) {
                Object u6Var = new u6(str, (byte) 19);
                uu5Var.t0(u6Var);
                obj10 = u6Var;
            }
            d(et5Var, gt5Var, t5hVar, null, jE, a8e.a(sr9VarT, (gt5) obj10), uu5Var, (i5 & 112) | 6 | i6 | 24576);
            j4 = jE;
            sr9Var2 = pr9Var;
            f3 = 1.0f;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            f3 = f2;
            j4 = j3;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vf(j2, gt5Var, t5hVar, sr9Var2, f3, j4, z, i2);
        }
    }

    public static final long e0(float f2, float f3, long j2) {
        double d2 = (f3 * 3.1415927f) / 180.0f;
        return rma.i(j2, (((long) Float.floatToRawIntBits(((float) Math.cos(d2)) * f2)) << 32) | (((long) Float.floatToRawIntBits(f2 * ((float) Math.sin(d2)))) & 4294967295L));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v26 */
    public static final void f(String str, final float f2, final boolean z, final et5 et5Var, final long j2, final et5 et5Var2, final et5 et5Var3, final sr9 sr9Var, final String str2, final ea6 ea6Var, final et5 et5Var4, uu5 uu5Var, final int i2) {
        int i3;
        String str3;
        ea6 ea6Var2;
        ?? r3;
        long j3;
        ea6 ea6Var3;
        Object obj;
        long j4;
        pr9 pr9Var;
        uu5 uu5Var2;
        boolean z2;
        ?? r12;
        sr9 sr9VarW;
        uu5 uu5Var3;
        boolean z3;
        uu5 uu5Var4 = uu5Var;
        str.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        uu5Var4.k0(945082991);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var4.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var4.d(f2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var4.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var4.i(et5Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var4.f(j2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= uu5Var4.i(et5Var2) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= uu5Var4.i(et5Var3) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i3 |= uu5Var4.g(sr9Var) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i3 |= uu5Var4.g(str2) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i3 |= uu5Var4.g(ea6Var) ? 536870912 : 268435456;
        }
        int i4 = i3;
        int i5 = uu5Var4.i(et5Var4) ? 4 : 2;
        if (uu5Var4.Y(i4 & 1, ((i4 & 306783379) == 306783378 && (i5 & 3) == 2) ? false : true)) {
            WeakHashMap weakHashMap = mak.w;
            float fD = nal.c(e9e.j(uu5Var4).f, uu5Var4).d();
            if (ea6Var == null) {
                uu5Var4.i0(1457341007);
                uu5Var4.r(false);
                ea6Var2 = null;
            } else {
                uu5Var4.i0(1457341008);
                ea6Var2 = ((Boolean) uu5Var4.k(n86.a)).booleanValue() ? ea6Var : null;
                uu5Var4.r(false);
            }
            boolean z4 = ea6Var2 != null;
            zz zzVarB = b00.b((!z || z4) ? 0.0f : 1.0f, ayc.e0(0.85f, 400.0f, null, 4), "headerContentProgress", null, uu5Var4, 3120, 20);
            uu5 uu5Var5 = uu5Var4;
            float fT = z4 ? 1.0f : zsk.t(1.0f - (f2 / 0.6f), 0.0f, 1.0f);
            boolean zBooleanValue = ((Boolean) uu5Var5.k(eze.a)).booleanValue();
            egc egcVar = sl8.a;
            long j5 = ((pl8) uu5Var5.k(egcVar)).a.p;
            long jQ = ez1.Q(zBooleanValue ? j2 : j5, uu5Var5);
            boolean z5 = z4 && fT > 0.01f;
            Object objT = uu5Var5.T();
            boolean z6 = z5;
            Object obj2 = a13.a;
            if (objT == obj2) {
                objT = tb2.h(uu5Var5);
            }
            final c3a c3aVar = (c3a) objT;
            Object objT2 = uu5Var5.T();
            if (objT2 == obj2) {
                objT2 = tb2.h(uu5Var5);
            }
            final c3a c3aVar2 = (c3a) objT2;
            boolean z7 = f2 < 0.5f;
            if (z6 && z7) {
                uu5Var5.i0(1986719732);
                uu5Var5.r(false);
                r3 = 0;
                j3 = -4294967296L;
            } else {
                r3 = 0;
                uu5Var5.i0(1986720920);
                j3 = ((pl8) uu5Var5.k(egcVar)).a.q;
                uu5Var5.r(false);
            }
            final long j6 = j3;
            final c30 c30VarB0 = qgl.b0(c3aVar, z6 ? 1.1f : 1.0f, uu5Var5, 6, r3);
            final c30 c30VarB1 = qgl.b0(c3aVar2, z6 ? 1.1f : 1.0f, uu5Var5, 6, r3);
            sr9 sr9VarH = ttf.h(sr9Var, fD + 56.0f + 0.0f);
            wa9 wa9VarC = tn1.c(xe8.u, r3);
            int iHashCode = Long.hashCode(uu5Var5.U);
            scb scbVarM = uu5Var5.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var5, sr9VarH);
            u03.d.getClass();
            uu5Var5.m0();
            boolean z8 = uu5Var5.T;
            et5 et5Var5 = ci7.l0;
            if (z8) {
                uu5Var5.l(et5Var5);
            } else {
                uu5Var5.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var5, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var5, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var5, numValueOf);
            tl8.K(uu5Var5);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var5, sr9VarF0);
            if (z4) {
                uu5Var5.i0(-378424883);
                boolean z9 = (i4 & 112) == 32;
                Object objT3 = uu5Var5.T();
                if (z9 || objT3 == obj2) {
                    z3 = false;
                    objT3 = new h24(f2, (byte) 0);
                    uu5Var5.t0(objT3);
                } else {
                    z3 = false;
                }
                ea6 ea6Var4 = ea6Var2;
                obj = obj2;
                n86.e(j5, (et5) objT3, null, ea6Var4, 56.0f, uu5Var5, 24576, 4);
                j4 = j5;
                ea6Var3 = ea6Var4;
                uu5Var5 = uu5Var5;
                uu5Var5.r(z3);
            } else {
                ea6Var3 = ea6Var2;
                obj = obj2;
                j4 = j5;
                uu5Var5.i0(-378209619);
                uu5Var5.r(false);
            }
            float fB = z4 ? 0.0f : ee6.b(f2, 0.65f, 0.3f, 0.0f, 1.0f);
            boolean z10 = z6;
            pr9 pr9Var2 = pr9.q;
            if (fB > 0.01f) {
                uu5Var5.i0(-377911368);
                sr9 sr9VarB = yn1.a.b(pr9Var2);
                if (ea6Var != null) {
                    uu5Var5.i0(-377604096);
                    boolean z11 = g86.a;
                    mp7 mp7VarA = a86.a(new e86(((hc2) uu5Var5.k(p6h.g)).m, jQ, 1.0f));
                    boolean zD = uu5Var5.d(fB);
                    Object objT4 = uu5Var5.T();
                    if (zD || objT4 == obj) {
                        objT4 = new h24(fB, (byte) 1);
                        uu5Var5.t0(objT4);
                    }
                    uu5 uu5Var6 = uu5Var5;
                    sr9VarW = n86.g(pr9Var2, ea6Var, mp7VarA, (et5) objT4, 0L, uu5Var6, ((i4 >> 24) & 112) | 6, 56);
                    pr9Var = pr9Var2;
                    uu5 uu5Var7 = uu5Var6;
                    r12 = 0;
                    uu5Var7.r(false);
                    sr9VarB = sr9VarB;
                    uu5Var3 = uu5Var7;
                } else {
                    pr9Var = pr9Var2;
                    uu5 uu5Var8 = uu5Var5;
                    r12 = 0;
                    uu5Var8.i0(-377187239);
                    uu5Var8.r(false);
                    sr9VarW = v76.w(pr9Var, wl2.c(fB * 0.95f, jQ), qt.e);
                    uu5Var3 = uu5Var8;
                }
                tn1.a(r12, uu5Var3, sr9VarB.K(sr9VarW));
                uu5Var3.r(r12);
                uu5Var2 = uu5Var3;
            } else {
                pr9Var = pr9Var2;
                uu5 uu5Var9 = uu5Var5;
                z10 = z10;
                uu5Var9.i0(-377030131);
                uu5Var9.r(false);
                uu5Var2 = uu5Var9;
            }
            sr9 sr9VarH0 = leg.H0(leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, fD, 0.0f, 0.0f, 13), 8.0f, 0.0f, 2);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarH0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(et5Var5);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            final byte b2 = 1;
            uu5Var4 = uu5Var;
            pr9 pr9Var3 = pr9Var;
            final long j7 = j4;
            final float f3 = fT;
            final boolean z12 = z7;
            n86.a(48, ul8.N(1726337971, new ut5() { // from class: x14
                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    byte b3 = b2;
                    woi woiVar = woi.a;
                    jy1 jy1Var = a13.a;
                    pr9 pr9Var4 = pr9.q;
                    c30 c30Var = c30VarB0;
                    byte b4 = 2;
                    byte b5 = 1;
                    switch (b3) {
                        case 0:
                            uu5 uu5Var10 = (uu5) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            if (!uu5Var10.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                uu5Var10.b0();
                            } else {
                                jhd jhdVar = khd.a;
                                sr9 sr9VarP = ttf.p(pr9Var4, 48.0f);
                                boolean zG = uu5Var10.g(c30Var);
                                Object objT5 = uu5Var10.T();
                                if (zG || objT5 == jy1Var) {
                                    objT5 = new b24(c30Var, (byte) 1);
                                    uu5Var10.t0(objT5);
                                }
                                sr9 sr9VarZ = ick.Z(sr9VarP, (gt5) objT5);
                                dd5 dd5Var = n86.c;
                                ea6 ea6Var5 = ea6Var;
                                float f4 = f3;
                                gjg.c(et5Var2, n86.i(sr9VarZ, ea6Var5, f4, j7, dd5Var, z12, uu5Var10, 0, 0), false, jhdVar, 0L, j6, 0.0f, 0.0f, null, c3aVar, ul8.N(146107509, new pf0(f4, b4), uu5Var10), uu5Var10, 805330944, 452);
                            }
                            break;
                        default:
                            uu5 uu5Var11 = (uu5) obj3;
                            int iIntValue2 = ((Integer) obj4).intValue();
                            if (!uu5Var11.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                uu5Var11.b0();
                            } else {
                                jhd jhdVar2 = khd.a;
                                sr9 sr9VarP2 = ttf.p(pr9Var4, 48.0f);
                                boolean zG2 = uu5Var11.g(c30Var);
                                Object objT6 = uu5Var11.T();
                                if (zG2 || objT6 == jy1Var) {
                                    objT6 = new b24(c30Var, (byte) 0);
                                    uu5Var11.t0(objT6);
                                }
                                sr9 sr9VarZ2 = ick.Z(sr9VarP2, (gt5) objT6);
                                dd5 dd5Var2 = n86.c;
                                ea6 ea6Var6 = ea6Var;
                                float f5 = f3;
                                gjg.c(et5Var2, n86.i(sr9VarZ2, ea6Var6, f5, j7, dd5Var2, z12, uu5Var11, 0, 0), false, jhdVar2, 0L, j6, 0.0f, 0.0f, null, c3aVar, ul8.N(1275076606, new pf0(f5, b5), uu5Var11), uu5Var11, 805330944, 452);
                            }
                            break;
                    }
                    return woiVar;
                }
            }, uu5Var4), uu5Var4, z10);
            boolean zG = uu5Var4.g(zzVarB);
            Object objT5 = uu5Var4.T();
            byte b3 = 14;
            if (zG || objT5 == obj) {
                objT5 = new cb(zzVarB, b3);
                uu5Var4.t0(objT5);
            }
            gt5 gt5Var = (gt5) objT5;
            if (ea6Var3 != null) {
                uu5Var4.i0(-804111388);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                z2 = true;
                q(str, str2, et5Var, et5Var4, leg.H0(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 6.0f, 0.0f, 2), uu5Var4, (i4 & 14) | ((i4 >> 21) & 112) | ((i4 >> 3) & 896) | ((i5 << 9) & 7168));
                uu5Var4 = uu5Var4;
                uu5Var4.r(false);
                str3 = str;
            } else {
                z2 = true;
                uu5Var4.i0(-803748564);
                str3 = str;
                b(str2, gt5Var, leg.J0(pr9Var3, 8.0f, 0.0f, 0.0f, 0.0f, 14), 0.0f, uu5Var4, ((i4 >> 24) & 14) | 384, 8);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                c(str3, gt5Var, leg.H0(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 8.0f, 0.0f, 2), uu5Var4, i4 & 14);
                uu5Var4.r(false);
            }
            final byte b4 = 0;
            boolean z13 = z2;
            n86.a(48, ul8.N(16582378, new ut5() { // from class: x14
                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    byte b5 = b4;
                    woi woiVar = woi.a;
                    jy1 jy1Var = a13.a;
                    pr9 pr9Var4 = pr9.q;
                    c30 c30Var = c30VarB1;
                    byte b6 = 2;
                    byte b7 = 1;
                    switch (b5) {
                        case 0:
                            uu5 uu5Var10 = (uu5) obj3;
                            int iIntValue = ((Integer) obj4).intValue();
                            if (!uu5Var10.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                uu5Var10.b0();
                            } else {
                                jhd jhdVar = khd.a;
                                sr9 sr9VarP = ttf.p(pr9Var4, 48.0f);
                                boolean zG2 = uu5Var10.g(c30Var);
                                Object objT6 = uu5Var10.T();
                                if (zG2 || objT6 == jy1Var) {
                                    objT6 = new b24(c30Var, (byte) 1);
                                    uu5Var10.t0(objT6);
                                }
                                sr9 sr9VarZ = ick.Z(sr9VarP, (gt5) objT6);
                                dd5 dd5Var = n86.c;
                                ea6 ea6Var5 = ea6Var;
                                float f4 = f3;
                                gjg.c(et5Var3, n86.i(sr9VarZ, ea6Var5, f4, j7, dd5Var, z12, uu5Var10, 0, 0), false, jhdVar, 0L, j6, 0.0f, 0.0f, null, c3aVar2, ul8.N(146107509, new pf0(f4, b6), uu5Var10), uu5Var10, 805330944, 452);
                            }
                            break;
                        default:
                            uu5 uu5Var11 = (uu5) obj3;
                            int iIntValue2 = ((Integer) obj4).intValue();
                            if (!uu5Var11.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                uu5Var11.b0();
                            } else {
                                jhd jhdVar2 = khd.a;
                                sr9 sr9VarP2 = ttf.p(pr9Var4, 48.0f);
                                boolean zG3 = uu5Var11.g(c30Var);
                                Object objT7 = uu5Var11.T();
                                if (zG3 || objT7 == jy1Var) {
                                    objT7 = new b24(c30Var, (byte) 0);
                                    uu5Var11.t0(objT7);
                                }
                                sr9 sr9VarZ2 = ick.Z(sr9VarP2, (gt5) objT7);
                                dd5 dd5Var2 = n86.c;
                                ea6 ea6Var6 = ea6Var;
                                float f5 = f3;
                                gjg.c(et5Var3, n86.i(sr9VarZ2, ea6Var6, f5, j7, dd5Var2, z12, uu5Var11, 0, 0), false, jhdVar2, 0L, j6, 0.0f, 0.0f, null, c3aVar2, ul8.N(1275076606, new pf0(f5, b7), uu5Var11), uu5Var11, 805330944, 452);
                            }
                            break;
                    }
                    return woiVar;
                }
            }, uu5Var4), uu5Var4, z10);
            uu5Var4.r(z13);
            uu5Var4.r(z13);
        } else {
            str3 = str;
            uu5Var4.b0();
        }
        f0d f0dVarW = uu5Var4.w();
        if (f0dVarW != null) {
            final String str4 = str3;
            f0dVarW.d = new ut5() { // from class: y14
                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iK = nal.K(i2 | 1);
                    sy1.f(str4, f2, z, et5Var, j2, et5Var2, et5Var3, sr9Var, str2, ea6Var, et5Var4, (uu5) obj3, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void f0(ew ewVar, long j2, long j3) {
        ewVar.a.quadTo(Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), Float.intBitsToFloat((int) (j3 >> 32)), Float.intBitsToFloat((int) (j3 & 4294967295L)));
    }

    /* JADX WARN: Code duplicated, block: B:59:0x00af  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00db  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:77:0x0153  */
    /* JADX WARN: Code duplicated, block: B:80:0x015f  */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public static final void g(final String str, List list, String str2, et5 et5Var, sr9 sr9Var, final String str3, et5 et5Var2, boolean z, final cz2 cz2Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        List list2;
        String str4;
        et5 et5Var3;
        et5 et5Var4;
        int i5;
        boolean z2;
        boolean z3;
        sr9 sr9Var2;
        boolean z4;
        f0d f0dVarW;
        byte b2;
        jy1 jy1Var;
        final et5 et5Var5;
        final boolean z5;
        Object objT;
        Object objT2;
        str.getClass();
        uu5Var.k0(1038152594);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            list2 = list;
            i4 |= uu5Var.g(list2) ? 32 : 16;
        } else {
            list2 = list;
        }
        if ((i2 & 384) == 0) {
            str4 = str2;
            i4 |= uu5Var.g(str4) ? 256 : 128;
        } else {
            str4 = str2;
        }
        if ((i2 & 3072) == 0) {
            et5Var3 = et5Var;
            i4 |= uu5Var.i(et5Var3) ? 2048 : 1024;
        } else {
            et5Var3 = et5Var;
        }
        int i6 = i4 | 24576 | (uu5Var.g(str3) ? 131072 : 65536);
        int i7 = i3 & 64;
        if (i7 != 0) {
            i5 = i6 | 1572864;
            et5Var4 = et5Var2;
        } else {
            et5Var4 = et5Var2;
            i5 = i6 | (uu5Var.i(et5Var4) ? 1048576 : 524288);
        }
        int i8 = i3 & 128;
        if (i8 == 0) {
            if ((12582912 & i2) == 0) {
                z2 = z;
                i5 |= uu5Var.h(z2) ? 8388608 : 4194304;
            }
            if ((38347923 & i5) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i5 & 1, z3)) {
                b2 = 25;
                jy1Var = a13.a;
                if (i7 != 0) {
                    objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = new k23(b2);
                        uu5Var.t0(objT2);
                    }
                    et5Var5 = (et5) objT2;
                } else {
                    et5Var5 = et5Var4;
                }
                if (i8 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                objT = uu5Var.T();
                if (objT == jy1Var) {
                    objT = tl8.B(Boolean.FALSE);
                    uu5Var.t0(objT);
                }
                final e4a e4aVar = (e4a) objT;
                zk4 zk4Var = sl8.a;
                final long j2 = ((pl8) uu5Var.k(zk4Var)).a.G;
                final long j3 = ((pl8) uu5Var.k(zk4Var)).a.p;
                pr9 pr9Var = pr9.q;
                final List list3 = list2;
                final String str5 = str4;
                final et5 et5Var6 = et5Var3;
                gjg.a(qt.J(ttf.f(pr9Var, 1.0f), new zz2(b2)), c6e.S(24.0f), j3, 0L, 0.0f, 0.0f, null, ul8.N(-671663017, new ut5() { // from class: z14
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r7v15 */
                    /* JADX WARN: Type inference failed for: r7v16, types: [int] */
                    /* JADX WARN: Type inference failed for: r7v29 */
                    /* JADX WARN: Type inference fix 'apply assigned field type' failed
                    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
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
                        float f2;
                        boolean z6;
                        ?? r7;
                        uu5 uu5Var2;
                        boolean z7;
                        uu5 uu5Var3 = (uu5) obj;
                        int iIntValue = ((Integer) obj2).intValue();
                        if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                            be0 be0Var = jn4.c;
                            pg1 pg1Var = xe8.G;
                            bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                            int iHashCode = Long.hashCode(uu5Var3.U);
                            scb scbVarM = uu5Var3.m();
                            pr9 pr9Var2 = pr9.q;
                            sr9 sr9VarF0 = v7h.f0(uu5Var3, pr9Var2);
                            u03.d.getClass();
                            uu5Var3.m0();
                            boolean z8 = uu5Var3.T;
                            za7 za7Var = ci7.l0;
                            if (z8) {
                                uu5Var3.l(za7Var);
                            } else {
                                uu5Var3.w0();
                            }
                            e00 e00Var = akd.y;
                            tl8.P(e00Var, uu5Var3, bo2VarA);
                            e00 e00Var2 = akd.x;
                            tl8.P(e00Var2, uu5Var3, scbVarM);
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            e00 e00Var3 = akd.z;
                            tl8.P(e00Var3, uu5Var3, numValueOf);
                            tl8.K(uu5Var3);
                            e00 e00Var4 = akd.w;
                            tl8.P(e00Var4, uu5Var3, sr9VarF0);
                            sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
                            et5 et5Var7 = et5Var5;
                            boolean zG = uu5Var3.g(et5Var7);
                            long j4 = j2;
                            boolean zF = zG | uu5Var3.f(j4);
                            long j5 = j3;
                            boolean zF2 = zF | uu5Var3.f(j5);
                            Object objT3 = uu5Var3.T();
                            jy1 jy1Var2 = a13.a;
                            if (zF2 || objT3 == jy1Var2) {
                                objT3 = new rf(et5Var7, j4, j5, (byte) 2);
                                uu5Var3.t0(objT3);
                            }
                            sr9 sr9VarR = bv3.r(sr9VarF, (gt5) objT3);
                            rg1 rg1Var = xe8.u;
                            wa9 wa9VarC = tn1.c(rg1Var, false);
                            int iHashCode2 = Long.hashCode(uu5Var3.U);
                            scb scbVarM2 = uu5Var3.m();
                            sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarR);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(za7Var);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var, uu5Var3, wa9VarC);
                            tl8.P(e00Var2, uu5Var3, scbVarM2);
                            tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
                            tl8.P(e00Var4, uu5Var3, sr9VarF1);
                            sr9 sr9VarI0 = leg.I0(16.0f, 16.0f, 16.0f, 16.0f, pr9Var2);
                            bo2 bo2VarA2 = zn2.a(new ee0(8.0f, true, new ds()), pg1Var, uu5Var3, 0);
                            int iHashCode3 = Long.hashCode(uu5Var3.U);
                            scb scbVarM3 = uu5Var3.m();
                            sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarI0);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(za7Var);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var, uu5Var3, bo2VarA2);
                            tl8.P(e00Var2, uu5Var3, scbVarM3);
                            tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
                            tl8.P(e00Var4, uu5Var3, sr9VarF2);
                            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var3, 0);
                            int iHashCode4 = Long.hashCode(uu5Var3.U);
                            scb scbVarM4 = uu5Var3.m();
                            sr9 sr9VarF3 = v7h.f0(uu5Var3, pr9Var2);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(za7Var);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var, uu5Var3, xhdVarA);
                            tl8.P(e00Var2, uu5Var3, scbVarM4);
                            tb2.x(iHashCode4, uu5Var3, e00Var3, uu5Var3);
                            tl8.P(e00Var4, uu5Var3, sr9VarF3);
                            String str6 = str5;
                            boolean z9 = z5;
                            if ((str6 == null || str6.length() == 0) && !z9) {
                                f2 = 1.0f;
                                z6 = true;
                                r7 = 0;
                                uu5Var3.i0(-926584011);
                                uu5Var3.r(false);
                            } else {
                                uu5Var3.i0(-927724718);
                                sr9 sr9VarW = v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, fpe.b(d26.f(0.6666667f, ttf.t(pr9Var2, 96.0f), false), str3, new z3g(8.0f, 8.0f, 8.0f, 8.0f), uu5Var3)), ((pl8) uu5Var3.k(sl8.a)).a.r, qt.e);
                                wa9 wa9VarC2 = tn1.c(rg1Var, false);
                                int iHashCode5 = Long.hashCode(uu5Var3.U);
                                scb scbVarM5 = uu5Var3.m();
                                sr9 sr9VarF4 = v7h.f0(uu5Var3, sr9VarW);
                                uu5Var3.m0();
                                if (uu5Var3.T) {
                                    uu5Var3.l(za7Var);
                                } else {
                                    uu5Var3.w0();
                                }
                                tl8.P(e00Var, uu5Var3, wa9VarC2);
                                tl8.P(e00Var2, uu5Var3, scbVarM5);
                                tb2.x(iHashCode5, uu5Var3, e00Var3, uu5Var3);
                                tl8.P(e00Var4, uu5Var3, sr9VarF4);
                                if (str6 == null || str6.length() == 0) {
                                    z7 = false;
                                    f2 = 1.0f;
                                    uu5Var3.i0(1785332340);
                                    uu5Var3.r(false);
                                } else {
                                    uu5Var3.i0(1784877818);
                                    hv6 hv6Var = new hv6((Context) uu5Var3.k(st.b));
                                    hv6Var.c = str6;
                                    f2 = 1.0f;
                                    qgl.a(hv6Var.a(), null, ttf.d(pr9Var2, 1.0f), s73.a, uu5Var3, 1573296, 1976);
                                    z7 = false;
                                    uu5Var3.r(false);
                                }
                                z6 = true;
                                uu5Var3.r(true);
                                uu5Var3.r(z7);
                                r7 = z7;
                            }
                            byte b3 = 3;
                            sr9 sr9VarE = bv3.e(new xj7(f2, z6), null, 3);
                            bo2 bo2VarA3 = zn2.a(new ee0(8.0f, z6, new ds()), pg1Var, uu5Var3, r7);
                            int iHashCode6 = Long.hashCode(uu5Var3.U);
                            scb scbVarM6 = uu5Var3.m();
                            sr9 sr9VarF5 = v7h.f0(uu5Var3, sr9VarE);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(za7Var);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var, uu5Var3, bo2VarA3);
                            tl8.P(e00Var2, uu5Var3, scbVarM6);
                            tb2.x(iHashCode6, uu5Var3, e00Var3, uu5Var3);
                            tl8.P(e00Var4, uu5Var3, sr9VarF5);
                            e4a e4aVar2 = e4aVar;
                            if (z9) {
                                uu5Var3.i0(1071103551);
                                uu5Var3.r(false);
                                uu5Var2 = uu5Var3;
                            } else {
                                uu5Var3.i0(1070774889);
                                Object objT4 = uu5Var3.T();
                                if (objT4 == jy1Var2) {
                                    objT4 = new vj3(e4aVar2, b3);
                                    uu5Var3.t0(objT4);
                                }
                                sy1.m(str, list3, et5Var6, (gt5) objT4, null, uu5Var3, 3072);
                                uu5 uu5Var4 = uu5Var3;
                                uu5Var4.r(false);
                                uu5Var2 = uu5Var4;
                            }
                            Boolean bool = (Boolean) e4aVar2.getValue();
                            bool.getClass();
                            cz2Var.n(do2.a, bool, uu5Var2, 6);
                            uu5Var2.r(true);
                            uu5Var2.r(true);
                            uu5Var2.r(true);
                            uu5Var2.r(true);
                            uu5Var2.r(true);
                        } else {
                            uu5Var3.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, 12582912, 120);
                sr9Var2 = pr9Var;
                et5Var4 = et5Var5;
                z4 = z5;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                z4 = z2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new q20(str, list, str2, et5Var, sr9Var2, str3, et5Var4, z4, cz2Var, i2, i3);
            }
        }
        i5 |= 12582912;
        z2 = z;
        if ((38347923 & i5) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i5 & 1, z3)) {
            b2 = 25;
            jy1Var = a13.a;
            if (i7 != 0) {
                objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = new k23(b2);
                    uu5Var.t0(objT2);
                }
                et5Var5 = (et5) objT2;
            } else {
                et5Var5 = et5Var4;
            }
            if (i8 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            objT = uu5Var.T();
            if (objT == jy1Var) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            final e4a e4aVar2 = (e4a) objT;
            zk4 zk4Var2 = sl8.a;
            final long j4 = ((pl8) uu5Var.k(zk4Var2)).a.G;
            final long j5 = ((pl8) uu5Var.k(zk4Var2)).a.p;
            pr9 pr9Var2 = pr9.q;
            final List list4 = list2;
            final String str6 = str4;
            final et5 et5Var7 = et5Var3;
            gjg.a(qt.J(ttf.f(pr9Var2, 1.0f), new zz2(b2)), c6e.S(24.0f), j5, 0L, 0.0f, 0.0f, null, ul8.N(-671663017, new ut5() { // from class: z14
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r7v15 */
                /* JADX WARN: Type inference failed for: r7v16, types: [int] */
                /* JADX WARN: Type inference failed for: r7v29 */
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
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
                    float f2;
                    boolean z6;
                    ?? r7;
                    uu5 uu5Var2;
                    boolean z7;
                    uu5 uu5Var3 = (uu5) obj;
                    int iIntValue = ((Integer) obj2).intValue();
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                        be0 be0Var = jn4.c;
                        pg1 pg1Var = xe8.G;
                        bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var3, 0);
                        int iHashCode = Long.hashCode(uu5Var3.U);
                        scb scbVarM = uu5Var3.m();
                        pr9 pr9Var3 = pr9.q;
                        sr9 sr9VarF0 = v7h.f0(uu5Var3, pr9Var3);
                        u03.d.getClass();
                        uu5Var3.m0();
                        boolean z8 = uu5Var3.T;
                        za7 za7Var = ci7.l0;
                        if (z8) {
                            uu5Var3.l(za7Var);
                        } else {
                            uu5Var3.w0();
                        }
                        e00 e00Var = akd.y;
                        tl8.P(e00Var, uu5Var3, bo2VarA);
                        e00 e00Var2 = akd.x;
                        tl8.P(e00Var2, uu5Var3, scbVarM);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        e00 e00Var3 = akd.z;
                        tl8.P(e00Var3, uu5Var3, numValueOf);
                        tl8.K(uu5Var3);
                        e00 e00Var4 = akd.w;
                        tl8.P(e00Var4, uu5Var3, sr9VarF0);
                        sr9 sr9VarF = ttf.f(pr9Var3, 1.0f);
                        et5 et5Var8 = et5Var5;
                        boolean zG = uu5Var3.g(et5Var8);
                        long j6 = j4;
                        boolean zF = zG | uu5Var3.f(j6);
                        long j7 = j5;
                        boolean zF2 = zF | uu5Var3.f(j7);
                        Object objT3 = uu5Var3.T();
                        jy1 jy1Var2 = a13.a;
                        if (zF2 || objT3 == jy1Var2) {
                            objT3 = new rf(et5Var8, j6, j7, (byte) 2);
                            uu5Var3.t0(objT3);
                        }
                        sr9 sr9VarR = bv3.r(sr9VarF, (gt5) objT3);
                        rg1 rg1Var = xe8.u;
                        wa9 wa9VarC = tn1.c(rg1Var, false);
                        int iHashCode2 = Long.hashCode(uu5Var3.U);
                        scb scbVarM2 = uu5Var3.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var3, sr9VarR);
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(za7Var);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var, uu5Var3, wa9VarC);
                        tl8.P(e00Var2, uu5Var3, scbVarM2);
                        tb2.x(iHashCode2, uu5Var3, e00Var3, uu5Var3);
                        tl8.P(e00Var4, uu5Var3, sr9VarF1);
                        sr9 sr9VarI0 = leg.I0(16.0f, 16.0f, 16.0f, 16.0f, pr9Var3);
                        bo2 bo2VarA2 = zn2.a(new ee0(8.0f, true, new ds()), pg1Var, uu5Var3, 0);
                        int iHashCode3 = Long.hashCode(uu5Var3.U);
                        scb scbVarM3 = uu5Var3.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var3, sr9VarI0);
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(za7Var);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var, uu5Var3, bo2VarA2);
                        tl8.P(e00Var2, uu5Var3, scbVarM3);
                        tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
                        tl8.P(e00Var4, uu5Var3, sr9VarF2);
                        xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var3, 0);
                        int iHashCode4 = Long.hashCode(uu5Var3.U);
                        scb scbVarM4 = uu5Var3.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var3, pr9Var3);
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(za7Var);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var, uu5Var3, xhdVarA);
                        tl8.P(e00Var2, uu5Var3, scbVarM4);
                        tb2.x(iHashCode4, uu5Var3, e00Var3, uu5Var3);
                        tl8.P(e00Var4, uu5Var3, sr9VarF3);
                        String str7 = str6;
                        boolean z9 = z5;
                        if ((str7 == null || str7.length() == 0) && !z9) {
                            f2 = 1.0f;
                            z6 = true;
                            r7 = 0;
                            uu5Var3.i0(-926584011);
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(-927724718);
                            sr9 sr9VarW = v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, fpe.b(d26.f(0.6666667f, ttf.t(pr9Var3, 96.0f), false), str3, new z3g(8.0f, 8.0f, 8.0f, 8.0f), uu5Var3)), ((pl8) uu5Var3.k(sl8.a)).a.r, qt.e);
                            wa9 wa9VarC2 = tn1.c(rg1Var, false);
                            int iHashCode5 = Long.hashCode(uu5Var3.U);
                            scb scbVarM5 = uu5Var3.m();
                            sr9 sr9VarF4 = v7h.f0(uu5Var3, sr9VarW);
                            uu5Var3.m0();
                            if (uu5Var3.T) {
                                uu5Var3.l(za7Var);
                            } else {
                                uu5Var3.w0();
                            }
                            tl8.P(e00Var, uu5Var3, wa9VarC2);
                            tl8.P(e00Var2, uu5Var3, scbVarM5);
                            tb2.x(iHashCode5, uu5Var3, e00Var3, uu5Var3);
                            tl8.P(e00Var4, uu5Var3, sr9VarF4);
                            if (str7 == null || str7.length() == 0) {
                                z7 = false;
                                f2 = 1.0f;
                                uu5Var3.i0(1785332340);
                                uu5Var3.r(false);
                            } else {
                                uu5Var3.i0(1784877818);
                                hv6 hv6Var = new hv6((Context) uu5Var3.k(st.b));
                                hv6Var.c = str7;
                                f2 = 1.0f;
                                qgl.a(hv6Var.a(), null, ttf.d(pr9Var3, 1.0f), s73.a, uu5Var3, 1573296, 1976);
                                z7 = false;
                                uu5Var3.r(false);
                            }
                            z6 = true;
                            uu5Var3.r(true);
                            uu5Var3.r(z7);
                            r7 = z7;
                        }
                        byte b3 = 3;
                        sr9 sr9VarE = bv3.e(new xj7(f2, z6), null, 3);
                        bo2 bo2VarA3 = zn2.a(new ee0(8.0f, z6, new ds()), pg1Var, uu5Var3, r7);
                        int iHashCode6 = Long.hashCode(uu5Var3.U);
                        scb scbVarM6 = uu5Var3.m();
                        sr9 sr9VarF5 = v7h.f0(uu5Var3, sr9VarE);
                        uu5Var3.m0();
                        if (uu5Var3.T) {
                            uu5Var3.l(za7Var);
                        } else {
                            uu5Var3.w0();
                        }
                        tl8.P(e00Var, uu5Var3, bo2VarA3);
                        tl8.P(e00Var2, uu5Var3, scbVarM6);
                        tb2.x(iHashCode6, uu5Var3, e00Var3, uu5Var3);
                        tl8.P(e00Var4, uu5Var3, sr9VarF5);
                        e4a e4aVar3 = e4aVar2;
                        if (z9) {
                            uu5Var3.i0(1071103551);
                            uu5Var3.r(false);
                            uu5Var2 = uu5Var3;
                        } else {
                            uu5Var3.i0(1070774889);
                            Object objT4 = uu5Var3.T();
                            if (objT4 == jy1Var2) {
                                objT4 = new vj3(e4aVar3, b3);
                                uu5Var3.t0(objT4);
                            }
                            sy1.m(str, list4, et5Var7, (gt5) objT4, null, uu5Var3, 3072);
                            uu5 uu5Var4 = uu5Var3;
                            uu5Var4.r(false);
                            uu5Var2 = uu5Var4;
                        }
                        Boolean bool = (Boolean) e4aVar3.getValue();
                        bool.getClass();
                        cz2Var.n(do2.a, bool, uu5Var2, 6);
                        uu5Var2.r(true);
                        uu5Var2.r(true);
                        uu5Var2.r(true);
                        uu5Var2.r(true);
                        uu5Var2.r(true);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, 12582912, 120);
            sr9Var2 = pr9Var2;
            et5Var4 = et5Var5;
            z4 = z5;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            z4 = z2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new q20(str, list, str2, et5Var, sr9Var2, str3, et5Var4, z4, cz2Var, i2, i3);
        }
    }

    public static final Object g0(zsg zsgVar, wv0 wv0Var, boolean z, boolean z2, la3 la3Var) {
        Object objA0;
        return (z && z2 && (objA0 = zsgVar.a0(wv0Var, null, la3Var)) == jc3.q) ? objA0 : woi.a;
    }

    public static final void h(final float f2, final int i2, final int i3, uu5 uu5Var, sr9 sr9Var, final String str) {
        int i4;
        int i5;
        final sr9 sr9Var2;
        uu5Var.k0(-982949223);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i6 = i4 | (uu5Var.d(f2) ? 32 : 16);
        int i7 = i3 & 4;
        if (i7 != 0) {
            i5 = i6 | 384;
        } else {
            i5 = i6 | (uu5Var.g(sr9Var) ? 256 : 128);
        }
        if (uu5Var.Y(i5 & 1, (i5 & 147) != 146)) {
            pr9 pr9Var = pr9.q;
            sr9Var2 = i7 != 0 ? pr9Var : sr9Var;
            WeakHashMap weakHashMap = mak.w;
            sr9 sr9VarH = ttf.h(ttf.f(sr9Var2, 1.0f), nal.c(e9e.j(uu5Var).f, uu5Var).d() + f2 + 0.0f);
            wa9 wa9VarC = tn1.c(xe8.u, false);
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
            if (str == null || str.length() == 0) {
                uu5Var.i0(1706005091);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1705861902);
                l((i5 & 14) | 48, uu5Var, ttf.d(pr9Var, 1.0f), str);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: a24
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(i2 | 1);
                    sy1.h(f2, iK, i3, (uu5) obj, sr9Var2, str);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00d9  */
    public static final di2 h0(b40 b40Var) {
        byte b2;
        List list = b40Var.u;
        mp4 mp4Var = mp4.q;
        List list2 = list == null ? mp4Var : list;
        CharSequence charSequence = b40Var.t;
        if (!list2.isEmpty()) {
            SpannableString spannableString = new SpannableString(charSequence);
            ztk ztkVar = new ztk((byte) 19, false);
            ztkVar.t = Parcel.obtain();
            if (list == null) {
                list = mp4Var;
            }
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                a40 a40Var = (a40) list.get(i2);
                f2g f2gVar = (f2g) a40Var.a;
                int i3 = a40Var.b;
                int i4 = a40Var.c;
                ((Parcel) ztkVar.t).recycle();
                ztkVar.t = Parcel.obtain();
                e4h e4hVar = f2gVar.b;
                long j2 = f2gVar.m;
                long j3 = f2gVar.i;
                long j4 = f2gVar.c;
                List list3 = list;
                int i5 = size;
                long jB = e4hVar.b();
                ned nedVar = in2.u;
                int i6 = i2;
                if (!ili.a(jB, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar))) {
                    ztkVar.v((byte) 1);
                    ((Parcel) ztkVar.t).writeLong(f2gVar.b.b());
                }
                SpannableString spannableString2 = spannableString;
                if (!e6h.a(j4, qt.M(Float.NaN, 0L))) {
                    ztkVar.v((byte) 2);
                    ztkVar.x(j4);
                }
                po5 po5Var = f2gVar.d;
                if (po5Var != null) {
                    ztkVar.v((byte) 3);
                    ((Parcel) ztkVar.t).writeInt(po5Var.q);
                }
                fo5 fo5Var = f2gVar.e;
                if (fo5Var != null) {
                    int i7 = fo5Var.a;
                    ztkVar.v((byte) 4);
                    ztkVar.v((i7 == 0 || i7 != 1) ? (byte) 0 : (byte) 1);
                }
                io5 io5Var = f2gVar.f;
                if (io5Var != null) {
                    int i8 = io5Var.a;
                    ztkVar.v((byte) 5);
                    if (i8 == 0) {
                        b2 = 0;
                    } else if (i8 == 65535) {
                        b2 = 1;
                    } else if (i8 == 1) {
                        b2 = 2;
                    } else if (i8 == 2) {
                        b2 = 3;
                    } else {
                        b2 = 0;
                    }
                    ztkVar.v(b2);
                }
                String str = f2gVar.h;
                if (str != null) {
                    ztkVar.v((byte) 6);
                    ((Parcel) ztkVar.t).writeString(str);
                }
                if (!e6h.a(j3, qt.M(Float.NaN, 0L))) {
                    ztkVar.v((byte) 7);
                    ztkVar.x(j3);
                }
                ge1 ge1Var = f2gVar.j;
                if (ge1Var != null) {
                    float f2 = ge1Var.a;
                    ztkVar.v((byte) 8);
                    ztkVar.w(f2);
                }
                f4h f4hVar = f2gVar.k;
                if (f4hVar != null) {
                    ztkVar.v((byte) 9);
                    ztkVar.w(f4hVar.a);
                    ztkVar.w(f4hVar.b);
                }
                if (!ili.a(j2, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, nedVar))) {
                    ztkVar.v((byte) 10);
                    ((Parcel) ztkVar.t).writeLong(j2);
                }
                j0h j0hVar = f2gVar.n;
                if (j0hVar != null) {
                    ztkVar.v((byte) 11);
                    ((Parcel) ztkVar.t).writeInt(j0hVar.a);
                }
                wie wieVar = f2gVar.o;
                if (wieVar != null) {
                    ztkVar.v((byte) 12);
                    ((Parcel) ztkVar.t).writeLong(wieVar.a);
                    long j5 = wieVar.b;
                    ztkVar.w(Float.intBitsToFloat((int) (j5 >> 32)));
                    ztkVar.w(Float.intBitsToFloat((int) (j5 & 4294967295L)));
                    ztkVar.w(wieVar.c);
                }
                spannableString2.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) ztkVar.t).marshall(), 0)), i3, i4, 33);
                spannableString = spannableString2;
                size = i5;
                i2 = i6 + 1;
                list = list3;
            }
            charSequence = spannableString;
        }
        return new di2(ClipData.newPlainText("plain text", charSequence));
    }

    public static final void i(int i2, uu5 uu5Var, String str) {
        uu5Var.k0(549319650);
        int i3 = (uu5Var.g(str) ? 4 : 2) | i2;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            ere.c(ul8.N(1465848173, new yk(str, (byte) 14), uu5Var), uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yk(str, i2, (byte) 15);
        }
    }

    public static final List i0(List list) {
        Object acdVar;
        ArrayList arrayListW = tb2.w(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            gn3 gn3Var = (gn3) it.next();
            try {
                acdVar = ca8.b(ea8.Companion, gn3Var.a);
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            if (acdVar instanceof acd) {
                acdVar = null;
            }
            ea8 ea8Var = (ea8) acdVar;
            wu3 wu3Var = ea8Var != null ? new wu3(ea8Var, gn3Var.b, gn3Var.c, gn3Var.d, gn3Var.e) : null;
            if (wu3Var != null) {
                arrayListW.add(wu3Var);
            }
        }
        return ql2.n1(arrayListW, new pk5((byte) 22));
    }

    public static final void j(final mx6 mx6Var, final long j2, final String str, final String str2, final String str3, final sr9 sr9Var, final float f2, et5 et5Var, uu5 uu5Var, final int i2) {
        final et5 et5Var2;
        e00 e00Var;
        Object obj;
        et5 et5Var3;
        uu5 uu5Var2 = uu5Var;
        mx6Var.getClass();
        uu5Var2.k0(-1401524813);
        int i3 = i2 | (uu5Var2.g(mx6Var) ? 4 : 2) | (uu5Var2.f(j2) ? 32 : 16) | (uu5Var2.g(str) ? 256 : 128) | (uu5Var2.g(str2) ? 2048 : 1024) | (uu5Var2.g(str3) ? 16384 : 8192) | 12582912;
        byte b2 = 0;
        if (uu5Var2.Y(i3 & 1, (4793491 & i3) != 4793490)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new ee4(b2);
                uu5Var2.t0(objT);
            }
            final et5 et5Var4 = (et5) objT;
            Iterator<E> it = mx6Var.iterator();
            double d2 = 0.0d;
            while (it.hasNext()) {
                d2 += (double) ((he4) it.next()).a;
            }
            final float f3 = (float) d2;
            sr9 sr9VarF = d26.f(1.0f, sr9Var, false);
            boolean z = (57344 & i3) == 16384;
            Object objT2 = uu5Var2.T();
            if (z || objT2 == jy1Var) {
                objT2 = new u6(str3, (byte) 26);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarA = a8e.a(sr9VarF, (gt5) objT2);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarA);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z2 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z2) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00 e00Var2 = akd.y;
            tl8.P(e00Var2, uu5Var2, wa9VarC);
            e00 e00Var3 = akd.x;
            tl8.P(e00Var3, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var4 = akd.z;
            tl8.P(e00Var4, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var5 = akd.w;
            tl8.P(e00Var5, uu5Var2, sr9VarF0);
            yn1 yn1Var = yn1.a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarB = yn1Var.b(pr9Var);
            boolean zD = uu5Var2.d(f3) | ((i3 & 14) == 4) | ((i3 & 112) == 32);
            Object objT3 = uu5Var2.T();
            if (zD || objT3 == jy1Var) {
                e00Var = e00Var3;
                obj = new gt5() { // from class: fe4
                    @Override // defpackage.gt5
                    public final Object j(Object obj2) {
                        float f4;
                        int i4;
                        float f5;
                        ArrayList arrayList;
                        float f6;
                        fe4 fe4Var = this;
                        ph4 ph4Var = (ph4) obj2;
                        ph4Var.getClass();
                        float fY0 = ph4Var.y0(f2);
                        float f7 = 2.0f;
                        float f8 = fY0 / 2.0f;
                        char c2 = ' ';
                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) - fY0)) & 4294967295L) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - fY0)) << 32);
                        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L);
                        float f9 = f3;
                        woi woiVar = woi.a;
                        if (f9 > 0.0f) {
                            Collection collection = mx6Var;
                            if (!((k0) collection).isEmpty()) {
                                ArrayList arrayList2 = new ArrayList(rl2.t0(collection, 10));
                                Iterator it2 = collection.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(Float.valueOf(((he4) it2.next()).a));
                                    c2 = c2;
                                }
                                char c3 = c2;
                                ArrayList arrayList3 = new ArrayList(rl2.t0(arrayList2, 10));
                                int size = arrayList2.size();
                                int i5 = 0;
                                int i6 = 0;
                                while (i6 < size) {
                                    Object obj3 = arrayList2.get(i6);
                                    i6++;
                                    float fFloatValue = ((Number) obj3).floatValue();
                                    arrayList3.add(Float.valueOf(fFloatValue <= 0.0f ? 0.0f : (fFloatValue / f9) * 360.0f));
                                }
                                float f10 = 6.0f;
                                if (arrayList3.isEmpty()) {
                                    i4 = 0;
                                    f4 = 1.0E-4f;
                                } else {
                                    int size2 = arrayList3.size();
                                    int i7 = 0;
                                    int i8 = 0;
                                    f4 = 1.0E-4f;
                                    while (i7 < size2) {
                                        Object obj4 = arrayList3.get(i7);
                                        i7++;
                                        float fFloatValue2 = ((Number) obj4).floatValue();
                                        if (1.0E-4f <= fFloatValue2 && fFloatValue2 <= 6.0f && (i8 = i8 + 1) < 0) {
                                            bn1.a0();
                                            throw null;
                                        }
                                    }
                                    i4 = i8;
                                }
                                if (i4 == 0) {
                                    arrayList = arrayList3;
                                } else {
                                    float f11 = 360.0f - (i4 * 6.0f);
                                    ArrayList arrayList4 = new ArrayList();
                                    int size3 = arrayList3.size();
                                    int i9 = 0;
                                    while (true) {
                                        f5 = f10;
                                        if (i9 >= size3) {
                                            break;
                                        }
                                        Object obj5 = arrayList3.get(i9);
                                        i9++;
                                        if (((Number) obj5).floatValue() > f5) {
                                            arrayList4.add(obj5);
                                        }
                                        f10 = f5;
                                    }
                                    float fO1 = ql2.o1(arrayList4);
                                    if (fO1 < f4) {
                                        fO1 = f4;
                                    }
                                    ArrayList arrayList5 = new ArrayList(rl2.t0(arrayList3, 10));
                                    int size4 = arrayList3.size();
                                    int i10 = 0;
                                    while (i10 < size4) {
                                        Object obj6 = arrayList3.get(i10);
                                        i10++;
                                        float fFloatValue3 = ((Number) obj6).floatValue();
                                        if (f4 > fFloatValue3 || fFloatValue3 > f5) {
                                            f6 = fFloatValue3 <= 0.0f ? 0.0f : (fFloatValue3 / fO1) * f11;
                                        } else {
                                            f6 = f5;
                                        }
                                        arrayList5.add(Float.valueOf(f6));
                                    }
                                    arrayList = arrayList5;
                                }
                                float fB = ysf.b(ph4Var.i()) / 2.0f;
                                Iterator it3 = collection.iterator();
                                float fFloatValue4 = -90.0f;
                                while (true) {
                                    int i11 = i5;
                                    if (!it3.hasNext()) {
                                        return woiVar;
                                    }
                                    Object next = it3.next();
                                    i5 = i11 + 1;
                                    if (i11 < 0) {
                                        bn1.b0();
                                        throw 0;
                                    }
                                    he4 he4Var = (he4) next;
                                    float f12 = f7;
                                    float fFloatValue5 = ((Number) et5Var4.b()).floatValue() * ((Number) arrayList.get(i11)).floatValue();
                                    ph4 ph4Var2 = ph4Var;
                                    float f13 = fFloatValue4;
                                    if (((k0) collection).b() == 1) {
                                        ph4.V(ph4Var2, he4Var.b, f13, fFloatValue5, jFloatToRawIntBits2, jFloatToRawIntBits, 0.0f, new gdg(fY0, 0.0f, 0, 0, null, 30), 832);
                                        return woiVar;
                                    }
                                    float f14 = fY0;
                                    float fFloatValue6 = ((Number) arrayList.get(i11)).floatValue() / f12;
                                    if (3.0f <= fFloatValue6) {
                                        fFloatValue6 = 3.0f;
                                    }
                                    float f15 = fFloatValue6;
                                    long jW = qt.w(ph4Var2.i());
                                    float f16 = fB - f14;
                                    float f17 = (f15 / f12) + f13;
                                    float f18 = fFloatValue5 - f15;
                                    float f19 = f18 < 0.5f ? 0.5f : f18;
                                    Collection collection2 = collection;
                                    float fMin = Math.min(ph4Var2.y0(f12), Math.min((fB - f16) / f12, (((f19 * 3.1415927f) / 180.0f) * f16) / f12));
                                    float f20 = ((fMin / fB) * 180.0f) / 3.1415927f;
                                    float f21 = ((fMin / f16) * 180.0f) / 3.1415927f;
                                    float f22 = f17 + f19;
                                    ew ewVarA = hw.a();
                                    float f23 = fB - fMin;
                                    long jE0 = sy1.e0(f23, f17, jW);
                                    Iterator it4 = it3;
                                    ewVarA.j(Float.intBitsToFloat((int) (jE0 >> c3)), Float.intBitsToFloat((int) (jE0 & 4294967295L)));
                                    float f24 = f17 + f20;
                                    sy1.f0(ewVarA, sy1.e0(fB, f17, jW), sy1.e0(fB, f24, jW));
                                    ewVarA.e(qgl.f(fB, jW), f24, f19 - (2.0f * f20));
                                    sy1.f0(ewVarA, sy1.e0(fB, f22, jW), sy1.e0(f23, f22, jW));
                                    float f25 = f16 + fMin;
                                    long jE1 = sy1.e0(f25, f22, jW);
                                    ewVarA.i(Float.intBitsToFloat((int) (jE1 >> c3)), Float.intBitsToFloat((int) (jE1 & 4294967295L)));
                                    long jE2 = sy1.e0(f16, f22, jW);
                                    float f26 = f22 - f21;
                                    sy1.f0(ewVarA, jE2, sy1.e0(f16, f26, jW));
                                    ewVarA.e(qgl.f(f16, jW), f26, -(f19 - (2.0f * f21)));
                                    sy1.f0(ewVarA, sy1.e0(f16, f17, jW), sy1.e0(f25, f17, jW));
                                    ewVarA.f();
                                    ph4Var = ph4Var2;
                                    ph4.d1(ph4Var, ewVarA, he4Var.b, 0.0f, null, 60);
                                    fFloatValue4 = ((Number) arrayList.get(i11)).floatValue() + f13;
                                    fe4Var = this;
                                    fY0 = f14;
                                    f7 = 2.0f;
                                    collection = collection2;
                                    jFloatToRawIntBits2 = jFloatToRawIntBits2;
                                    it3 = it4;
                                    jFloatToRawIntBits = jFloatToRawIntBits;
                                }
                            }
                        }
                        ph4.V(ph4Var, j2, 0.0f, 360.0f, jFloatToRawIntBits2, jFloatToRawIntBits, 0.0f, new gdg(fY0, 0.0f, 0, 0, null, 30), 832);
                        return woiVar;
                    }
                };
                et5Var3 = et5Var4;
                uu5Var2.t0(obj);
            } else {
                obj = objT3;
                e00Var = e00Var3;
                et5Var3 = et5Var4;
            }
            bn1.a(sr9VarB, (gt5) obj, uu5Var2, 0);
            pg1 pg1Var = xe8.H;
            sr9 sr9VarF1 = leg.F0(pr9Var, f2 + 4.0f + 0.0f);
            bo2 bo2VarA = zn2.a(jn4.c, pg1Var, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF1);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var2, uu5Var2, bo2VarA);
            tl8.P(e00Var, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var4, uu5Var2);
            tl8.P(e00Var5, uu5Var2, sr9VarF2);
            zk4 zk4Var = sl8.a;
            boolean z3 = true;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 2, 0, null, t5h.a(((pl8) uu5Var2.k(zk4Var)).b.g, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777147), uu5Var2, (i3 >> 6) & 14, 24576, 113658);
            if (str2 == null) {
                uu5Var2.i0(1992444691);
                uu5Var2.r(false);
                uu5Var2 = uu5Var2;
            } else {
                uu5Var2.i0(1992444692);
                r4h.b(str2, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var, 0, 24576, 113658);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
                z3 = true;
            }
            uu5Var2.r(z3);
            uu5Var2.r(z3);
            et5Var2 = et5Var3;
        } else {
            uu5Var2.b0();
            et5Var2 = et5Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(j2, str, str2, str3, sr9Var, f2, et5Var2, i2) { // from class: ge4
                public final /* synthetic */ long t;
                public final /* synthetic */ String u;
                public final /* synthetic */ String v;
                public final /* synthetic */ String w;
                public final /* synthetic */ sr9 x;
                public final /* synthetic */ float y;
                public final /* synthetic */ et5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(1769473);
                    sy1.j(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, (uu5) obj2, iK);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [kyc, s03] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public static final ArrayList j0(yuf yufVar, int i2, Integer num) {
        ?? kycVar = new kyc(yufVar, (byte) 0);
        i2 = yufVar.q(i2);
        nu5 nu5VarA = yufVar.a(i2);
        while (i2 >= 0) {
            kycVar.h(yufVar.i(i2), yufVar.k(i2) ? yufVar.p(yufVar.b, i2) : a13.a, yufVar.a.q(i2), num);
            if (i2 >= 0) {
                nu5 nu5Var = nu5VarA;
                nu5VarA = yufVar.a(i2);
                i2 = yufVar.q(i2);
                num = nu5Var;
            } else {
                num = nu5VarA;
            }
        }
        return (ArrayList) kycVar.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [boolean, int] */
    public static final void k(lk4 lk4Var, et5 et5Var, et5 et5Var2, et5 et5Var3, sr9 sr9Var, wv0 wv0Var, uu5 uu5Var, int i2) {
        String strE0;
        String strE1;
        za7 za7Var;
        ?? r5;
        qg1 qg1Var;
        za7 za7Var2;
        uu5 uu5Var2;
        boolean z;
        uu5 uu5Var3;
        uu5 uu5Var4 = uu5Var;
        lk4Var.getClass();
        String str = lk4Var.i;
        int i3 = lk4Var.h;
        Integer num = lk4Var.d;
        String str2 = lk4Var.e;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var4.k0(-1996139900);
        int i4 = i2 | (uu5Var4.g(lk4Var) ? 4 : 2) | (uu5Var4.i(et5Var) ? 32 : 16) | (uu5Var4.i(et5Var2) ? 256 : 128) | (uu5Var4.i(et5Var3) ? 2048 : 1024) | (uu5Var4.g(sr9Var) ? 16384 : 8192) | (uu5Var4.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 131072 : 65536);
        if (uu5Var4.Y(i4 & 1, (i4 & 74899) != 74898)) {
            Context context = (Context) uu5Var4.k(st.b);
            fw0 fw0VarO = e77.O(wv0Var);
            boolean zG = uu5Var4.g(str2) | uu5Var4.g(num);
            Object objT = uu5Var4.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                StringBuilder sb = new StringBuilder();
                if (str2 != null) {
                    sb.append(str2);
                    if (num != null) {
                        sb.append(" • ");
                    }
                }
                if (num != null) {
                    sb.append(num.intValue());
                }
                String string = sb.toString();
                objT = string.length() == 0 ? null : string;
                uu5Var4.t0(objT);
            }
            String str3 = (String) objT;
            if (i3 == 0) {
                strE0 = cg5.l(uu5Var4, 1114131526, R.string.season_specials, uu5Var4, false);
            } else {
                uu5Var4.i0(1114193743);
                strE0 = ual.e0(R.string.season_number_label, new Object[]{Integer.valueOf(i3)}, uu5Var4);
                uu5Var4.r(false);
            }
            boolean zG2 = uu5Var4.g(str);
            Object objT2 = uu5Var4.T();
            if (zG2 || objT2 == jy1Var) {
                objT2 = cz1.u0(str);
                uu5Var4.t0(objT2);
            }
            String str4 = (String) objT2;
            if (str4 == null) {
                uu5Var4.i0(1114393382);
                uu5Var4.r(false);
                strE1 = null;
            } else {
                uu5Var4.i0(1114393383);
                strE1 = ual.e0(R.string.subtitle_hidden_on, new Object[]{str4}, uu5Var4);
                uu5Var4.r(false);
            }
            if (strE1 == null) {
                strE1 = cg5.l(uu5Var4, 1559970948, R.string.dropped, uu5Var4, false);
            } else {
                uu5Var4.i0(1559968499);
                uu5Var4.r(false);
            }
            String strR = e77.R(wh9.u, lk4Var.b, lk4Var.f, lk4Var.a, uu5Var4, 6);
            boolean zG3 = uu5Var4.g(strR);
            Object objT3 = uu5Var4.T();
            if (zG3 || objT3 == jy1Var) {
                if (strR != null) {
                    hv6 hv6Var = new hv6(context);
                    hv6Var.c = strR;
                    objT3 = hv6Var.a();
                } else {
                    objT3 = null;
                }
                uu5Var4.t0(objT3);
            }
            kv6 kv6Var = (kv6) objT3;
            k3b k3bVarD0 = qgl.d0(0, 1, uu5Var4);
            c3a c3aVar = (c3a) k3bVarD0.q;
            sr9 sr9Var2 = (sr9) k3bVarD0.t;
            kpe kpeVarA = fpe.a(lk4Var.a, null, uu5Var4, 0, 2);
            sr9 sr9VarK = ttf.f(sr9Var, 1.0f).K(sr9Var2);
            tz6 tz6Var = (tz6) uu5Var4.k(pz6.a);
            boolean zI = uu5Var4.i(kpeVarA) | ((i4 & 112) == 32);
            Object objT4 = uu5Var4.T();
            if (zI || objT4 == jy1Var) {
                objT4 = new mk4(kpeVarA, et5Var, (byte) 0);
                uu5Var4.t0(objT4);
            }
            sr9 sr9VarG0 = leg.G0(ayc.r(sr9VarK, c3aVar, tz6Var, false, null, null, et5Var3, (et5) objT4, 444), 16.0f, 10.0f);
            xhd xhdVarA = uhd.a(new ee0(14.0f, true, new ds()), xe8.D, uu5Var4, 6);
            int iHashCode = Long.hashCode(uu5Var4.U);
            scb scbVarM = uu5Var4.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarG0);
            u03.d.getClass();
            uu5Var4.m0();
            boolean z2 = uu5Var4.T;
            za7 za7Var3 = ci7.l0;
            if (z2) {
                uu5Var4.l(za7Var3);
            } else {
                uu5Var4.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var4, xhdVarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var4, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var4, numValueOf);
            tl8.K(uu5Var4);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var4, sr9VarF0);
            pr9 pr9Var = pr9.q;
            String str5 = strE1;
            sr9 sr9VarK2 = d26.f(0.6666667f, ttf.t(pr9Var, 80.0f), false).K(kpeVarA.a);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var4.U);
            scb scbVarM2 = uu5Var4.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var4, sr9VarK2);
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(za7Var3);
            } else {
                uu5Var4.w0();
            }
            tl8.P(e00Var, uu5Var4, wa9VarC);
            tl8.P(e00Var2, uu5Var4, scbVarM2);
            tb2.x(iHashCode2, uu5Var4, e00Var3, uu5Var4);
            tl8.P(e00Var4, uu5Var4, sr9VarF1);
            yn1 yn1Var = yn1.a;
            sr9 sr9VarW = v76.w(b3.h(8.0f, 8.0f, 8.0f, 8.0f, yn1Var.b(pr9Var)), akd.n(uu5Var4).r, qt.e);
            wa9 wa9VarC2 = tn1.c(xe8.y, false);
            int iHashCode3 = Long.hashCode(uu5Var4.U);
            scb scbVarM3 = uu5Var4.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var4, sr9VarW);
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(za7Var3);
            } else {
                uu5Var4.w0();
            }
            tl8.P(e00Var, uu5Var4, wa9VarC2);
            tl8.P(e00Var2, uu5Var4, scbVarM3);
            tb2.x(iHashCode3, uu5Var4, e00Var3, uu5Var4);
            tl8.P(e00Var4, uu5Var4, sr9VarF2);
            r4h.b(lk4Var.c, leg.F0(pr9Var, 8.0f), wl2.c(0.7f, akd.n(uu5Var4).s), null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 3, 0, null, akd.o(uu5Var4).o, uu5Var, 48, 24960, 109560);
            if (kv6Var != null) {
                uu5Var.i0(-989944097);
                qgl.a(kv6Var, lk4Var.c, b3.h(8.0f, 8.0f, 8.0f, 8.0f, yn1Var.b(pr9Var)), s73.a, uu5Var, 1572864, 1976);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-989560658);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            r9g.d(lk4Var.a, false, tl8.G(leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0.0f, -2.0f, 1), null, false, uu5Var, 48, 24);
            uu5 uu5Var5 = uu5Var;
            uu5Var5.r(true);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(6.0f, true, new ds()), xe8.G, uu5Var5, 6);
            int iHashCode4 = Long.hashCode(uu5Var5.U);
            scb scbVarM4 = uu5Var5.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var5, xj7Var);
            uu5Var5.m0();
            if (uu5Var5.T) {
                za7Var = za7Var3;
                uu5Var5.l(za7Var);
            } else {
                za7Var = za7Var3;
                uu5Var5.w0();
            }
            tl8.P(e00Var, uu5Var5, bo2VarA);
            tl8.P(e00Var2, uu5Var5, scbVarM4);
            tb2.x(iHashCode4, uu5Var5, e00Var3, uu5Var5);
            tl8.P(e00Var4, uu5Var5, sr9VarF3);
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xe8 xe8Var = jn4.g;
            qg1 qg1Var2 = xe8.E;
            xhd xhdVarA2 = uhd.a(xe8Var, qg1Var2, uu5Var5, 54);
            int iHashCode5 = Long.hashCode(uu5Var5.U);
            scb scbVarM5 = uu5Var5.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var5, sr9VarF);
            uu5Var5.m0();
            if (uu5Var5.T) {
                uu5Var5.l(za7Var);
            } else {
                uu5Var5.w0();
            }
            tl8.P(e00Var, uu5Var5, xhdVarA2);
            tl8.P(e00Var2, uu5Var5, scbVarM5);
            tb2.x(iHashCode5, uu5Var5, e00Var3, uu5Var5);
            tl8.P(e00Var4, uu5Var5, sr9VarF4);
            if (str3 == null) {
                uu5Var5.i0(-544182868);
                uu5Var5.r(false);
                qg1Var = qg1Var2;
                za7Var2 = za7Var;
                r5 = 0;
                uu5Var2 = uu5Var5;
            } else {
                uu5Var5.i0(-544182867);
                t5h t5hVar = akd.o(uu5Var5).n;
                long j2 = akd.n(uu5Var5).s;
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                r5 = 0;
                qg1Var = qg1Var2;
                za7Var2 = za7Var;
                r4h.b(str3, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, false), j2, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, 0, 24960, 110584);
                uu5 uu5Var6 = uu5Var;
                uu5Var6.r(false);
                uu5Var2 = uu5Var6;
            }
            Double d2 = lk4Var.l;
            if (d2 == null || d2.doubleValue() <= 0.0d) {
                d2 = null;
            }
            if (d2 == null) {
                uu5Var2.i0(-543680947);
                uu5Var2.r(r5);
                z = true;
                uu5Var3 = uu5Var2;
            } else {
                uu5Var2.i0(-543680946);
                double dDoubleValue = d2.doubleValue();
                xhd xhdVarA3 = uhd.a(new ee0(2.0f, true, new ds()), qg1Var, uu5Var2, 54);
                int iHashCode6 = Long.hashCode(uu5Var2.U);
                scb scbVarM6 = uu5Var2.m();
                sr9 sr9VarF5 = v7h.f0(uu5Var2, pr9Var);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var2);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, xhdVarA3);
                tl8.P(e00Var2, uu5Var2, scbVarM6);
                tb2.x(iHashCode6, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF5);
                rs6.b(ck7.O(fw0VarO.a, r5, uu5Var2), null, ttf.p(pr9Var, 14.0f), e77.G(fw0VarO, uu5Var2), uu5Var2, 56);
                r4h.b(String.format(Locale.US, "%.1f", Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1)), null, akd.n(uu5Var).s, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).n, uu5Var, 1572864, 0, 131002);
                uu5 uu5Var7 = uu5Var;
                z = true;
                uu5Var7.r(true);
                uu5Var7.r(r5);
                uu5Var3 = uu5Var7;
            }
            uu5Var3.r(z);
            r4h.b(lk4Var.c, null, akd.n(uu5Var3).o, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var3).h, uu5Var, 1572864, 24960, 110522);
            gjg.c(et5Var2, ttf.f(pr9Var, 1.0f), false, new z3g(8.0f, 8.0f, 8.0f, 8.0f), wl2.c(0.5f, akd.n(uu5Var).r), 0L, 0.0f, 0.0f, h8e.c(0.1f, wl2.c(0.25f, akd.n(uu5Var).s)), null, ul8.N(-426295895, new yk(strE0, (byte) 16), uu5Var), uu5Var, ((i4 >> 6) & 14) | 48, 740);
            r4h.b(str5, leg.J0(pr9Var, 0.0f, 2.0f, 0.0f, 0.0f, 13), akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).o, uu5Var, 48, 0, 131064);
            uu5Var4 = uu5Var;
            uu5Var4.r(true);
            uu5Var4.r(true);
        } else {
            uu5Var4.b0();
        }
        f0d f0dVarW = uu5Var4.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0((Object) lk4Var, (Object) et5Var, (Object) et5Var2, (Object) et5Var3, (Object) sr9Var, (Object) wv0Var, i2, (byte) 4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x019a  */
    /* JADX WARN: Code duplicated, block: B:23:0x01c4  */
    public static final void k0(float f2, int i2, hod hodVar) {
        char c2;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        mt0 mt0Var = hodVar.a;
        boolean z = mt0Var.e;
        hod.b(hodVar, 23.0f, 20.0f, 22.0f, -3132, 0.0f, hodVar.h(23.0f, 20.0f, 22.0f, z ? b3.d(f2, 0.12f, 0.55f, 0, 6) : 0.75f, -3132), 16);
        hod.b(hodVar, 23.0f, 20.0f, 11.5f, -596048, 0.0f, hodVar.l(19.0f, 16.0f, 15.0f, fValueOf2, -786, Float.valueOf(0.55f), -596048, fValueOf, -2507132), 16);
        hod.g(hodVar, -2572150, 0.55f, null, new k22((byte) 20), 4);
        hodVar.r();
        hodVar.n(k2g.V(f2, 0, 6) * 1.1f, 50.0f, 100.0f);
        float fV = k2g.V(f2, 2, 4) * 1.4f;
        float fU = 1.4f * k2g.U(f2, 0.3f, 2);
        byte b2 = 22;
        hod.g(hodVar, -14410706, 0.0f, hod.C(35.0f, 87.0f, -12766896, -14410706, hodVar), new c22(fV, fU, b2), 2);
        hod.g(hodVar, -3788987, 0.0f, hod.C(39.0f, 83.0f, -1554596, -9563096, hodVar), new c22(fV, fU, (byte) 23), 2);
        u6e.B(53.0f, -14410706, -15594216, hodVar);
        hod.g(hodVar, -790798, 0.0f, hod.C(80.0f, 99.0f, -1, -3160362, hodVar), new k22((byte) 25), 2);
        hod.x(hodVar, -3788987, 2.2f, 0.0f, null, new k22((byte) 26), 12);
        hod.a(hodVar, new float[]{50.0f, 23.0f, 75.0f, 31.0f, 79.0f, 55.0f, 74.0f, 65.0f, 26.0f, 65.0f, 21.0f, 55.0f, 25.0f, 31.0f}, mt0Var.g, 0.0f, null, 28);
        u6e.E(hodVar, 53.0f);
        u6e.D(hodVar, 53.0f, i2, f2, 0, null, 312);
        float fH = (k2g.H(f2) * 0.8f) + 50.0f;
        if (i2 == 0) {
            c2 = 5;
            hod.g(hodVar, -1, 0.0f, null, new l22(fH, (byte) 10), 6);
        } else {
            if (i2 == 1) {
                c2 = 5;
            } else if (i2 == 2) {
                c2 = 5;
                hod.g(hodVar, -1, 0.0f, null, new l22(fH, (byte) 10), 6);
            } else if (i2 == 5) {
                c2 = 5;
                hod.g(hodVar, -1, 0.0f, null, new l22(fH, (byte) 12), 6);
            } else if (i2 == 6) {
                c2 = 5;
            } else if (i2 != 9) {
                c2 = 5;
            } else {
                c2 = 5;
                hod.g(hodVar, -1, 0.0f, null, new l22(fH, (byte) 12), 6);
            }
            hod.g(hodVar, -1, 0.0f, null, new l22(fH, (byte) 11), 6);
        }
        int i3 = mt0Var.a;
        Integer numValueOf = Integer.valueOf(mt0Var.i);
        Float fValueOf3 = Float.valueOf(0.45f);
        Integer numValueOf2 = Integer.valueOf(mt0Var.a);
        Integer numValueOf3 = Integer.valueOf(mt0Var.g);
        Number[] numberArr = new Number[6];
        numberArr[0] = fValueOf2;
        numberArr[1] = numValueOf;
        numberArr[r14] = fValueOf3;
        numberArr[3] = numValueOf2;
        numberArr[4] = fValueOf;
        numberArr[c2] = numValueOf3;
        hod.g(hodVar, i3, 0.0f, hodVar.j(36.0f, 20.0f, 60.0f, 51.0f, numberArr), new k22((byte) 27), 2);
        hod.x(hodVar, mt0Var.h, 1.0f, 0.55f, null, new k22((byte) 28), 8);
        hod.x(hodVar, -1, 1.8f, 0.45f, null, new k22((byte) 21), 8);
        hodVar.r();
        hodVar.n(k2g.U(f2, 0.2f, 1) * 6.0f, 50.0f, 81.0f);
        hod.x(hodVar, -14020, 0.9f, 0.9f, null, new k22(b2), 8);
        Float fValueOf4 = Float.valueOf(0.5f);
        Number[] numberArr2 = new Number[6];
        numberArr2[0] = fValueOf2;
        numberArr2[1] = -3912;
        numberArr2[r14] = fValueOf4;
        numberArr2[3] = -14020;
        numberArr2[4] = fValueOf;
        numberArr2[c2] = -5212136;
        hod.b(hodVar, 50.0f, 93.5f, 4.4f, -14020, 0.0f, hodVar.l(48.6f, 92.0f, 5.4f, numberArr2), 16);
        hod.b(hodVar, 50.0f, 93.5f, 2.0f, -3788987, 0.0f, hodVar.l(49.4f, 92.8f, 2.4f, fValueOf2, -30054, fValueOf, -8777178), 16);
        hodVar.m();
        u6e.c0(hodVar, 53.0f, 26.0f, i2, f2);
        hodVar.m();
        double dC = (k2g.C(f2, 0, 6) * 6.2831855f) - 1.05f;
        float fCos = (((float) Math.cos(dC)) * 13.0f) + 26.0f;
        float fSin = (((float) Math.sin(dC)) * 6.5f) + 21.0f;
        float fSin2 = (((float) Math.sin(dC)) * 0.18f) + 1.0f;
        byte b3 = 8;
        float fV2 = k2g.V(f2, 8, 4);
        int i4 = z ? -11912349 : -13950410;
        hodVar.r();
        hodVar.y(fCos, fSin);
        hodVar.s(fSin2, fSin2, 0.0f, 0.0f);
        hodVar.n(((float) Math.cos(dC)) * 10.0f, 0.0f, 0.0f);
        int i5 = i4;
        hod.g(hodVar, i5, 0.0f, null, new l22(fV2, b3), 6);
        hod.g(hodVar, i5, 0.0f, null, new k22((byte) 23), 6);
        hod.g(hodVar, -14020, 0.0f, null, new k22((byte) 24), 6);
        hodVar.m();
    }

    public static final void l(int i2, uu5 uu5Var, sr9 sr9Var, String str) {
        int i3;
        str.getClass();
        uu5Var.k0(882277898);
        byte b2 = 2;
        if ((i2 & 6) == 0) {
            i3 = (uu5Var.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        byte b3 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tl8.B(null);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            hv6 hv6Var = new hv6((Context) uu5Var.k(st.b));
            hv6Var.c = str;
            hv6Var.i = (hj9) e4aVar.getValue();
            kv6 kv6VarA = hv6Var.a();
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new vj3(e4aVar, b2);
                uu5Var.t0(objT2);
            }
            qgl.b(kv6VarA, null, sr9Var, (gt5) objT2, null, s73.c, uu5Var, ((i3 << 3) & 896) | 817889328, 6, 31096);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c24(str, sr9Var, i2, b3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void m(String str, List list, et5 et5Var, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        uu5 uu5Var2;
        int i3;
        pr9 pr9Var;
        uu5 uu5Var3;
        byte b2;
        uu5 uu5Var4;
        uu5 uu5Var5 = uu5Var;
        uu5Var5.k0(1573257173);
        int i4 = i2 | (uu5Var5.g(str) ? 4 : 2) | (uu5Var5.g(list) ? 32 : 16) | (uu5Var5.i(et5Var) ? 256 : 128) | 24576;
        if (uu5Var5.Y(i4 & 1, (i4 & 9363) != 9362)) {
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var5, 0);
            int iHashCode = Long.hashCode(uu5Var5.U);
            scb scbVarM = uu5Var5.m();
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var5, pr9Var2);
            u03.d.getClass();
            uu5Var5.m0();
            boolean z = uu5Var5.T;
            et5 et5Var2 = ci7.l0;
            if (z) {
                uu5Var5.l(et5Var2);
            } else {
                uu5Var5.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var5, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var5, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var5, numValueOf);
            tl8.K(uu5Var5);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var5, sr9VarF0);
            if ((list == null || list.isEmpty()) && et5Var == null) {
                i3 = i4;
                pr9Var = pr9Var2;
                uu5Var5.i0(-1594389917);
                uu5Var5.r(false);
                uu5Var3 = uu5Var5;
            } else {
                uu5Var5.i0(-1595868896);
                sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
                xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var5, 48);
                int iHashCode2 = Long.hashCode(uu5Var5.U);
                scb scbVarM2 = uu5Var5.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var5, sr9VarF);
                uu5Var5.m0();
                if (uu5Var5.T) {
                    uu5Var5.l(et5Var2);
                } else {
                    uu5Var5.w0();
                }
                tl8.P(e00Var, uu5Var5, xhdVarA);
                tl8.P(e00Var2, uu5Var5, scbVarM2);
                tb2.x(iHashCode2, uu5Var5, e00Var3, uu5Var5);
                tl8.P(e00Var4, uu5Var5, sr9VarF1);
                List list2 = list == null ? mp4.q : list;
                Object objT = uu5Var5.T();
                if (objT == a13.a) {
                    b2 = 0;
                    objT = new d24(b2);
                    uu5Var5.t0(objT);
                } else {
                    b2 = 0;
                }
                String strR0 = ql2.R0(list2, " • ", null, null, (gt5) objT, 30);
                egc egcVar = sl8.a;
                boolean z2 = b2;
                i3 = i4;
                r4h.b(strR0, zr4.R(uu5Var5, new xj7(1.0f, true)), wl2.c(0.8f, ((pl8) uu5Var5.k(egcVar)).a.q), null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((pl8) uu5Var5.k(egcVar)).b.l, uu5Var, 0, 27648, 106488);
                if (et5Var != null) {
                    uu5Var.i0(-661659216);
                    pr9Var = pr9Var2;
                    uu5 uu5Var6 = uu5Var;
                    ick.g(et5Var, ttf.p(leg.J0(pr9Var2, 4.0f, 0.0f, 0.0f, 0.0f, 14), 28.0f), false, null, null, null, d77.z, uu5Var6, ((i3 >> 6) & 14) | 1572912, 60);
                    uu5Var6.r(z2);
                    uu5Var4 = uu5Var6;
                } else {
                    uu5 uu5Var7 = uu5Var;
                    pr9Var = pr9Var2;
                    uu5Var7.i0(-661057630);
                    uu5Var7.r(z2);
                    uu5Var4 = uu5Var7;
                }
                b3.t(uu5Var4, true, pr9Var, 4.0f, uu5Var4);
                uu5Var4.r(z2);
                uu5Var3 = uu5Var4;
            }
            egc egcVar2 = sl8.a;
            r4h.b(str, ry1.q(((i3 << 3) & 112) | 6, uu5Var3, ttf.f(pr9Var, 1.0f), str), ((pl8) uu5Var3.k(egcVar2)).a.q, new io0(qt.D(16), ((pl8) uu5Var3.k(egcVar2)).b.g.a.c, qt.D(2)), 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, gt5Var, t5h.a(((pl8) uu5Var3.k(egcVar2)).b.g, 0L, 0L, po5.A, null, 0L, null, qt.D(26), null, null, 0, 16646139), uu5Var, i3 & 14, 1597824, 45040);
            uu5 uu5Var8 = uu5Var;
            uu5Var8.r(true);
            sr9Var2 = pr9Var;
            uu5Var2 = uu5Var8;
        } else {
            uu5Var5.b0();
            sr9Var2 = sr9Var;
            uu5Var2 = uu5Var5;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0(str, list, et5Var, gt5Var, sr9Var2, i2);
        }
    }

    public static final void n(int i2, et5 et5Var, uu5 uu5Var, sr9 sr9Var, boolean z) {
        uu5 uu5Var2;
        long jC;
        long j2;
        int i3;
        tz6 tz6Var;
        et5Var.getClass();
        uu5Var.k0(-1551107113);
        int i4 = i2 | (uu5Var.i(et5Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128);
        byte b2 = 1;
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            boolean z2 = uu5Var.k(n86.d) != null;
            long jC2 = 0;
            if (z2) {
                uu5Var.i0(-260272414);
                uu5Var.r(false);
                j2 = 0;
            } else {
                if (z) {
                    uu5Var.i0(-260270966);
                    uu5Var.r(false);
                    jC = wl2.c(0.45f, -72057594037927936L);
                } else {
                    uu5Var.i0(-260268987);
                    jC = ((pl8) uu5Var.k(sl8.a)).a.r;
                    uu5Var.r(false);
                }
                j2 = jC;
            }
            long j3 = -4294967296L;
            if (z2) {
                uu5Var.i0(-260266782);
                uu5Var.r(false);
            } else if (z) {
                uu5Var.i0(-260265334);
                uu5Var.r(false);
                jC2 = wl2.c(0.55f, -4294967296L);
            } else {
                uu5Var.i0(-260263362);
                jC2 = ((pl8) uu5Var.k(sl8.a)).a.A;
                uu5Var.r(false);
            }
            long j4 = jC2;
            if (z) {
                uu5Var.i0(-260261668);
            } else {
                uu5Var.i0(-260260473);
                j3 = ((pl8) uu5Var.k(sl8.a)).a.s;
            }
            uu5Var.r(false);
            long j5 = j3;
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar = (c3a) objT;
            c30 c30VarB0 = qgl.b0(c3aVar, z2 ? 1.1f : 1.0f, uu5Var, 6, 0);
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = bf3.a(0.0f);
                uu5Var.t0(objT2);
            }
            yz yzVar = (yz) objT2;
            boolean zI = uu5Var.i(yzVar);
            Object objT3 = uu5Var.T();
            ja3 ja3Var = null;
            if (zI || objT3 == jy1Var) {
                objT3 = new om1(yzVar, ja3Var, b2);
                uu5Var.t0(objT3);
            }
            jn4.h((ut5) objT3, uu5Var, woi.a);
            sr9 sr9VarJ0 = leg.J0(sr9Var, 0.0f, 0.0f, 8.0f, 18.0f, 3);
            boolean zI2 = uu5Var.i(yzVar) | uu5Var.g(c30VarB0);
            Object objT4 = uu5Var.T();
            if (zI2 || objT4 == jy1Var) {
                objT4 = new zh1(yzVar, c30VarB0, (byte) 13);
                uu5Var.t0(objT4);
            }
            sr9 sr9VarZ = ick.Z(sr9VarJ0, (gt5) objT4);
            jhd jhdVar = khd.a;
            sr9 sr9VarG = dtk.g(sr9VarZ, jhdVar);
            if (z2) {
                uu5Var.i0(523224550);
                i3 = 0;
                uu5Var.r(false);
                tz6Var = null;
            } else {
                i3 = 0;
                uu5Var.i0(-260215618);
                tz6Var = (tz6) uu5Var.k(pz6.a);
                uu5Var.r(false);
            }
            sr9 sr9VarI0 = leg.I0(8.0f, 8.0f, 16.0f, 8.0f, ual.d(v76.w(n86.h(uu5Var, dtk.g(leg.H0(ayc.p(sr9VarG, c3aVar, tz6Var, false, null, new hgd(i3), et5Var, 12), 0.0f, 6.0f, 1), jhdVar)), j2, qt.e), 1.0f, j4, jhdVar));
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarI0);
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
            rs6.a(p7b.X(), null, ttf.p(pr9.q, 20.0f), j5, uu5Var, 432, 0);
            r4h.b(ual.d0(R.string.watch_trailer, uu5Var), null, j5, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((pl8) uu5Var.k(sl8.a)).b.m, uu5Var, 0, 24576, 114682);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new e24(et5Var, z, sr9Var, i2);
        }
    }

    public static final void o(String str, sr9 sr9Var, wl2 wl2Var, uu5 uu5Var, int i2, int i3) {
        wl2 wl2Var2;
        int i4;
        sr9 sr9Var2;
        long jG;
        long jC;
        uu5Var.k0(-1436846198);
        int i5 = i2 | (uu5Var.g(str) ? 4 : 2);
        int i6 = i5 | 48;
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 = i5 | 432;
            wl2Var2 = wl2Var;
        } else {
            wl2Var2 = wl2Var;
            i4 = i6 | (uu5Var.g(wl2Var2) ? 256 : 128);
        }
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            if (i7 != 0) {
                wl2Var2 = null;
            }
            zk4 zk4Var = sl8.a;
            boolean z = rn3.I(((pl8) uu5Var.k(zk4Var)).a.p) < 0.5f;
            if (wl2Var2 == null) {
                uu5Var.i0(-2124683919);
                jG = ((wl2) uu5Var.k(a73.a)).a;
                uu5Var.r(false);
            } else {
                long j2 = wl2Var2.a;
                if (z) {
                    uu5Var.i0(-2124682840);
                    uu5Var.r(false);
                    jG = rn3.G(j2, -4294967296L, 0.4f);
                } else {
                    uu5Var.i0(-2124681361);
                    uu5Var.r(false);
                    jG = j2;
                }
            }
            jhd jhdVarB = khd.b(6.0f);
            wl2 wl2Var3 = wl2Var2 != null ? new wl2(wl2.c(0.18f, wl2Var2.a)) : null;
            if (wl2Var3 == null) {
                uu5Var.i0(-2124675267);
                jC = wl2.c(0.1f, ((pl8) uu5Var.k(zk4Var)).a.q);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-2124677685);
                uu5Var.r(false);
                jC = wl2Var3.a;
            }
            long j3 = jC;
            cz2 cz2VarN = ul8.N(-543528881, new ak0((byte) 3, jG, str), uu5Var);
            sr9Var2 = pr9.q;
            gjg.a(sr9Var2, jhdVarB, j3, 0L, 0.0f, 0.0f, null, cz2VarN, uu5Var, 12582918, 120);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        wl2 wl2Var4 = wl2Var2;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zs0((byte) 4, i2, i3, str, sr9Var2, wl2Var4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0073  */
    /* JADX WARN: Code duplicated, block: B:46:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0084  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:55:0x0091  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:68:0x00af  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:78:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:81:0x010e  */
    /* JADX WARN: Code duplicated, block: B:83:0x011e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x0120  */
    /* JADX WARN: Code duplicated, block: B:86:0x0141  */
    /* JADX WARN: Code duplicated, block: B:89:0x015a  */
    /* JADX WARN: Code duplicated, block: B:90:0x015d  */
    /* JADX WARN: Code duplicated, block: B:92:0x018d  */
    /* JADX WARN: Code duplicated, block: B:95:0x019b  */
    /* JADX WARN: Code duplicated, block: B:97:? A[RETURN, SYNTHETIC] */
    public static final void p(int i2, int i3, et5 et5Var, uu5 uu5Var, sr9 sr9Var, String str, boolean z, boolean z2) {
        String str2;
        int i4;
        boolean z3;
        int i5;
        boolean z4;
        int i6;
        int i7;
        et5 et5Var2;
        int i8;
        boolean z5;
        sr9 sr9Var2;
        boolean z6;
        boolean z7;
        et5 et5Var3;
        f0d f0dVarW;
        pr9 pr9Var;
        sr9 sr9Var3;
        boolean z8;
        boolean z9;
        et5 et5Var4;
        long jC;
        jy1 jy1Var;
        sr9 sr9Var4;
        sr9 sr9VarP;
        int i9;
        boolean zF;
        Object objT;
        Object objT2;
        str.getClass();
        uu5Var.k0(614421465);
        byte b2 = 4;
        if ((i2 & 6) == 0) {
            str2 = str;
            i4 = (uu5Var.g(str2) ? 4 : 2) | i2;
        } else {
            str2 = str;
            i4 = i2;
        }
        int i10 = i3 & 2;
        if (i10 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        int i11 = i3 & 4;
        if (i11 == 0) {
            if ((i2 & 384) == 0) {
                z3 = z;
                i4 |= uu5Var.h(z3) ? 256 : 128;
            }
            i5 = i3 & 8;
            if (i5 != 0) {
                if ((i2 & 3072) == 0) {
                    z4 = z2;
                    if (uu5Var.h(z4)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = i3 & 16;
                if (i7 != 0) {
                    if ((i2 & 24576) == 0) {
                        et5Var2 = et5Var;
                        if (uu5Var.i(et5Var2)) {
                            i8 = 16384;
                        } else {
                            i8 = 8192;
                        }
                        i4 |= i8;
                    }
                    if ((i4 & 9363) != 9362) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    if (uu5Var.Y(i4 & 1, z5)) {
                        pr9Var = pr9.q;
                        if (i10 != 0) {
                            sr9Var3 = pr9Var;
                        } else {
                            sr9Var3 = sr9Var;
                        }
                        if (i11 != 0) {
                            z8 = false;
                        } else {
                            z8 = z3;
                        }
                        if (i5 != 0) {
                            z9 = false;
                        } else {
                            z9 = z4;
                        }
                        if (i7 != 0) {
                            et5Var4 = null;
                        } else {
                            et5Var4 = et5Var2;
                        }
                        zk4 zk4Var = sl8.a;
                        jC = wl2.c(0.7f, ((pl8) uu5Var.k(zk4Var)).a.q);
                        jy1Var = a13.a;
                        if (et5Var4 != null) {
                            uu5Var.i0(-920419322);
                            objT2 = uu5Var.T();
                            if (objT2 == jy1Var) {
                                objT2 = tb2.h(uu5Var);
                            }
                            sr9VarP = ayc.p(pr9Var, (c3a) objT2, null, false, null, null, et5Var4, 28);
                            sr9Var4 = pr9Var;
                            uu5Var.r(false);
                        } else {
                            sr9Var4 = pr9Var;
                            uu5Var.i0(-920193983);
                            uu5Var.r(false);
                            sr9VarP = sr9Var4;
                        }
                        sr9 sr9VarK = sr9Var3.K(sr9VarP);
                        if (z8) {
                            uu5Var.i0(-920086754);
                            zF = uu5Var.f(jC);
                            objT = uu5Var.T();
                            if (zF || objT == jy1Var) {
                                objT = new xa(jC, b2);
                                uu5Var.t0(objT);
                            }
                            sr9 sr9VarJ0 = leg.J0(bv3.t(sr9Var4, (gt5) objT), 0.0f, 0.0f, 0.0f, 2.0f, 7);
                            uu5Var.r(false);
                            sr9Var4 = sr9VarJ0;
                        } else {
                            uu5Var.i0(-919607711);
                            uu5Var.r(false);
                        }
                        sr9 sr9VarK2 = sr9VarK.K(sr9Var4);
                        t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.l;
                        if (z9) {
                            i9 = 1;
                        } else {
                            i9 = Integer.MAX_VALUE;
                        }
                        r4h.b(str2, sr9VarK2, jC, null, 0L, null, null, 0L, null, null, 0L, 0, !z9, i9, 0, null, t5hVar, uu5Var, i4 & 14, 0, 106488);
                        sr9Var2 = sr9Var3;
                        z6 = z8;
                        z7 = z9;
                        et5Var3 = et5Var4;
                    } else {
                        uu5Var.b0();
                        sr9Var2 = sr9Var;
                        z6 = z3;
                        z7 = z4;
                        et5Var3 = et5Var2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new f24(str, sr9Var2, z6, z7, et5Var3, i2, i3, (byte) 0);
                    }
                }
                i4 |= 24576;
                et5Var2 = et5Var;
                if ((i4 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (uu5Var.Y(i4 & 1, z5)) {
                    pr9Var = pr9.q;
                    if (i10 != 0) {
                        sr9Var3 = pr9Var;
                    } else {
                        sr9Var3 = sr9Var;
                    }
                    if (i11 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i5 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i7 != 0) {
                        et5Var4 = null;
                    } else {
                        et5Var4 = et5Var2;
                    }
                    zk4 zk4Var2 = sl8.a;
                    jC = wl2.c(0.7f, ((pl8) uu5Var.k(zk4Var2)).a.q);
                    jy1Var = a13.a;
                    if (et5Var4 != null) {
                        uu5Var.i0(-920419322);
                        objT2 = uu5Var.T();
                        if (objT2 == jy1Var) {
                            objT2 = tb2.h(uu5Var);
                        }
                        sr9VarP = ayc.p(pr9Var, (c3a) objT2, null, false, null, null, et5Var4, 28);
                        sr9Var4 = pr9Var;
                        uu5Var.r(false);
                    } else {
                        sr9Var4 = pr9Var;
                        uu5Var.i0(-920193983);
                        uu5Var.r(false);
                        sr9VarP = sr9Var4;
                    }
                    sr9 sr9VarK3 = sr9Var3.K(sr9VarP);
                    if (z8) {
                        uu5Var.i0(-920086754);
                        zF = uu5Var.f(jC);
                        objT = uu5Var.T();
                        if (zF) {
                            objT = new xa(jC, b2);
                            uu5Var.t0(objT);
                        } else {
                            objT = new xa(jC, b2);
                            uu5Var.t0(objT);
                        }
                        sr9 sr9VarJ1 = leg.J0(bv3.t(sr9Var4, (gt5) objT), 0.0f, 0.0f, 0.0f, 2.0f, 7);
                        uu5Var.r(false);
                        sr9Var4 = sr9VarJ1;
                    } else {
                        uu5Var.i0(-919607711);
                        uu5Var.r(false);
                    }
                    sr9 sr9VarK4 = sr9VarK3.K(sr9Var4);
                    t5h t5hVar2 = ((pl8) uu5Var.k(zk4Var2)).b.l;
                    if (z9) {
                        i9 = 1;
                    } else {
                        i9 = Integer.MAX_VALUE;
                    }
                    r4h.b(str2, sr9VarK4, jC, null, 0L, null, null, 0L, null, null, 0L, 0, !z9, i9, 0, null, t5hVar2, uu5Var, i4 & 14, 0, 106488);
                    sr9Var2 = sr9Var3;
                    z6 = z8;
                    z7 = z9;
                    et5Var3 = et5Var4;
                } else {
                    uu5Var.b0();
                    sr9Var2 = sr9Var;
                    z6 = z3;
                    z7 = z4;
                    et5Var3 = et5Var2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new f24(str, sr9Var2, z6, z7, et5Var3, i2, i3, (byte) 0);
                }
            }
            i4 |= 3072;
            z4 = z2;
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    et5Var2 = et5Var;
                    if (uu5Var.i(et5Var2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i4 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (uu5Var.Y(i4 & 1, z5)) {
                    pr9Var = pr9.q;
                    if (i10 != 0) {
                        sr9Var3 = pr9Var;
                    } else {
                        sr9Var3 = sr9Var;
                    }
                    if (i11 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i5 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i7 != 0) {
                        et5Var4 = null;
                    } else {
                        et5Var4 = et5Var2;
                    }
                    zk4 zk4Var3 = sl8.a;
                    jC = wl2.c(0.7f, ((pl8) uu5Var.k(zk4Var3)).a.q);
                    jy1Var = a13.a;
                    if (et5Var4 != null) {
                        uu5Var.i0(-920419322);
                        objT2 = uu5Var.T();
                        if (objT2 == jy1Var) {
                            objT2 = tb2.h(uu5Var);
                        }
                        sr9VarP = ayc.p(pr9Var, (c3a) objT2, null, false, null, null, et5Var4, 28);
                        sr9Var4 = pr9Var;
                        uu5Var.r(false);
                    } else {
                        sr9Var4 = pr9Var;
                        uu5Var.i0(-920193983);
                        uu5Var.r(false);
                        sr9VarP = sr9Var4;
                    }
                    sr9 sr9VarK5 = sr9Var3.K(sr9VarP);
                    if (z8) {
                        uu5Var.i0(-920086754);
                        zF = uu5Var.f(jC);
                        objT = uu5Var.T();
                        if (zF) {
                            objT = new xa(jC, b2);
                            uu5Var.t0(objT);
                        } else {
                            objT = new xa(jC, b2);
                            uu5Var.t0(objT);
                        }
                        sr9 sr9VarJ2 = leg.J0(bv3.t(sr9Var4, (gt5) objT), 0.0f, 0.0f, 0.0f, 2.0f, 7);
                        uu5Var.r(false);
                        sr9Var4 = sr9VarJ2;
                    } else {
                        uu5Var.i0(-919607711);
                        uu5Var.r(false);
                    }
                    sr9 sr9VarK6 = sr9VarK5.K(sr9Var4);
                    t5h t5hVar3 = ((pl8) uu5Var.k(zk4Var3)).b.l;
                    if (z9) {
                        i9 = 1;
                    } else {
                        i9 = Integer.MAX_VALUE;
                    }
                    r4h.b(str2, sr9VarK6, jC, null, 0L, null, null, 0L, null, null, 0L, 0, !z9, i9, 0, null, t5hVar3, uu5Var, i4 & 14, 0, 106488);
                    sr9Var2 = sr9Var3;
                    z6 = z8;
                    z7 = z9;
                    et5Var3 = et5Var4;
                } else {
                    uu5Var.b0();
                    sr9Var2 = sr9Var;
                    z6 = z3;
                    z7 = z4;
                    et5Var3 = et5Var2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new f24(str, sr9Var2, z6, z7, et5Var3, i2, i3, (byte) 0);
                }
            }
            i4 |= 24576;
            et5Var2 = et5Var;
            if ((i4 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (uu5Var.Y(i4 & 1, z5)) {
                pr9Var = pr9.q;
                if (i10 != 0) {
                    sr9Var3 = pr9Var;
                } else {
                    sr9Var3 = sr9Var;
                }
                if (i11 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i5 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i7 != 0) {
                    et5Var4 = null;
                } else {
                    et5Var4 = et5Var2;
                }
                zk4 zk4Var4 = sl8.a;
                jC = wl2.c(0.7f, ((pl8) uu5Var.k(zk4Var4)).a.q);
                jy1Var = a13.a;
                if (et5Var4 != null) {
                    uu5Var.i0(-920419322);
                    objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = tb2.h(uu5Var);
                    }
                    sr9VarP = ayc.p(pr9Var, (c3a) objT2, null, false, null, null, et5Var4, 28);
                    sr9Var4 = pr9Var;
                    uu5Var.r(false);
                } else {
                    sr9Var4 = pr9Var;
                    uu5Var.i0(-920193983);
                    uu5Var.r(false);
                    sr9VarP = sr9Var4;
                }
                sr9 sr9VarK7 = sr9Var3.K(sr9VarP);
                if (z8) {
                    uu5Var.i0(-920086754);
                    zF = uu5Var.f(jC);
                    objT = uu5Var.T();
                    if (zF) {
                        objT = new xa(jC, b2);
                        uu5Var.t0(objT);
                    } else {
                        objT = new xa(jC, b2);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarJ3 = leg.J0(bv3.t(sr9Var4, (gt5) objT), 0.0f, 0.0f, 0.0f, 2.0f, 7);
                    uu5Var.r(false);
                    sr9Var4 = sr9VarJ3;
                } else {
                    uu5Var.i0(-919607711);
                    uu5Var.r(false);
                }
                sr9 sr9VarK8 = sr9VarK7.K(sr9Var4);
                t5h t5hVar4 = ((pl8) uu5Var.k(zk4Var4)).b.l;
                if (z9) {
                    i9 = 1;
                } else {
                    i9 = Integer.MAX_VALUE;
                }
                r4h.b(str2, sr9VarK8, jC, null, 0L, null, null, 0L, null, null, 0L, 0, !z9, i9, 0, null, t5hVar4, uu5Var, i4 & 14, 0, 106488);
                sr9Var2 = sr9Var3;
                z6 = z8;
                z7 = z9;
                et5Var3 = et5Var4;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                z6 = z3;
                z7 = z4;
                et5Var3 = et5Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new f24(str, sr9Var2, z6, z7, et5Var3, i2, i3, (byte) 0);
            }
        }
        i4 |= 384;
        z3 = z;
        i5 = i3 & 8;
        if (i5 != 0) {
            if ((i2 & 3072) == 0) {
                z4 = z2;
                if (uu5Var.h(z4)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = i3 & 16;
            if (i7 != 0) {
                if ((i2 & 24576) == 0) {
                    et5Var2 = et5Var;
                    if (uu5Var.i(et5Var2)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i4 & 9363) != 9362) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (uu5Var.Y(i4 & 1, z5)) {
                    pr9Var = pr9.q;
                    if (i10 != 0) {
                        sr9Var3 = pr9Var;
                    } else {
                        sr9Var3 = sr9Var;
                    }
                    if (i11 != 0) {
                        z8 = false;
                    } else {
                        z8 = z3;
                    }
                    if (i5 != 0) {
                        z9 = false;
                    } else {
                        z9 = z4;
                    }
                    if (i7 != 0) {
                        et5Var4 = null;
                    } else {
                        et5Var4 = et5Var2;
                    }
                    zk4 zk4Var5 = sl8.a;
                    jC = wl2.c(0.7f, ((pl8) uu5Var.k(zk4Var5)).a.q);
                    jy1Var = a13.a;
                    if (et5Var4 != null) {
                        uu5Var.i0(-920419322);
                        objT2 = uu5Var.T();
                        if (objT2 == jy1Var) {
                            objT2 = tb2.h(uu5Var);
                        }
                        sr9VarP = ayc.p(pr9Var, (c3a) objT2, null, false, null, null, et5Var4, 28);
                        sr9Var4 = pr9Var;
                        uu5Var.r(false);
                    } else {
                        sr9Var4 = pr9Var;
                        uu5Var.i0(-920193983);
                        uu5Var.r(false);
                        sr9VarP = sr9Var4;
                    }
                    sr9 sr9VarK9 = sr9Var3.K(sr9VarP);
                    if (z8) {
                        uu5Var.i0(-920086754);
                        zF = uu5Var.f(jC);
                        objT = uu5Var.T();
                        if (zF) {
                            objT = new xa(jC, b2);
                            uu5Var.t0(objT);
                        } else {
                            objT = new xa(jC, b2);
                            uu5Var.t0(objT);
                        }
                        sr9 sr9VarJ4 = leg.J0(bv3.t(sr9Var4, (gt5) objT), 0.0f, 0.0f, 0.0f, 2.0f, 7);
                        uu5Var.r(false);
                        sr9Var4 = sr9VarJ4;
                    } else {
                        uu5Var.i0(-919607711);
                        uu5Var.r(false);
                    }
                    sr9 sr9VarK10 = sr9VarK9.K(sr9Var4);
                    t5h t5hVar5 = ((pl8) uu5Var.k(zk4Var5)).b.l;
                    if (z9) {
                        i9 = 1;
                    } else {
                        i9 = Integer.MAX_VALUE;
                    }
                    r4h.b(str2, sr9VarK10, jC, null, 0L, null, null, 0L, null, null, 0L, 0, !z9, i9, 0, null, t5hVar5, uu5Var, i4 & 14, 0, 106488);
                    sr9Var2 = sr9Var3;
                    z6 = z8;
                    z7 = z9;
                    et5Var3 = et5Var4;
                } else {
                    uu5Var.b0();
                    sr9Var2 = sr9Var;
                    z6 = z3;
                    z7 = z4;
                    et5Var3 = et5Var2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new f24(str, sr9Var2, z6, z7, et5Var3, i2, i3, (byte) 0);
                }
            }
            i4 |= 24576;
            et5Var2 = et5Var;
            if ((i4 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (uu5Var.Y(i4 & 1, z5)) {
                pr9Var = pr9.q;
                if (i10 != 0) {
                    sr9Var3 = pr9Var;
                } else {
                    sr9Var3 = sr9Var;
                }
                if (i11 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i5 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i7 != 0) {
                    et5Var4 = null;
                } else {
                    et5Var4 = et5Var2;
                }
                zk4 zk4Var6 = sl8.a;
                jC = wl2.c(0.7f, ((pl8) uu5Var.k(zk4Var6)).a.q);
                jy1Var = a13.a;
                if (et5Var4 != null) {
                    uu5Var.i0(-920419322);
                    objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = tb2.h(uu5Var);
                    }
                    sr9VarP = ayc.p(pr9Var, (c3a) objT2, null, false, null, null, et5Var4, 28);
                    sr9Var4 = pr9Var;
                    uu5Var.r(false);
                } else {
                    sr9Var4 = pr9Var;
                    uu5Var.i0(-920193983);
                    uu5Var.r(false);
                    sr9VarP = sr9Var4;
                }
                sr9 sr9VarK11 = sr9Var3.K(sr9VarP);
                if (z8) {
                    uu5Var.i0(-920086754);
                    zF = uu5Var.f(jC);
                    objT = uu5Var.T();
                    if (zF) {
                        objT = new xa(jC, b2);
                        uu5Var.t0(objT);
                    } else {
                        objT = new xa(jC, b2);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarJ5 = leg.J0(bv3.t(sr9Var4, (gt5) objT), 0.0f, 0.0f, 0.0f, 2.0f, 7);
                    uu5Var.r(false);
                    sr9Var4 = sr9VarJ5;
                } else {
                    uu5Var.i0(-919607711);
                    uu5Var.r(false);
                }
                sr9 sr9VarK12 = sr9VarK11.K(sr9Var4);
                t5h t5hVar6 = ((pl8) uu5Var.k(zk4Var6)).b.l;
                if (z9) {
                    i9 = 1;
                } else {
                    i9 = Integer.MAX_VALUE;
                }
                r4h.b(str2, sr9VarK12, jC, null, 0L, null, null, 0L, null, null, 0L, 0, !z9, i9, 0, null, t5hVar6, uu5Var, i4 & 14, 0, 106488);
                sr9Var2 = sr9Var3;
                z6 = z8;
                z7 = z9;
                et5Var3 = et5Var4;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                z6 = z3;
                z7 = z4;
                et5Var3 = et5Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new f24(str, sr9Var2, z6, z7, et5Var3, i2, i3, (byte) 0);
            }
        }
        i4 |= 3072;
        z4 = z2;
        i7 = i3 & 16;
        if (i7 != 0) {
            if ((i2 & 24576) == 0) {
                et5Var2 = et5Var;
                if (uu5Var.i(et5Var2)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i4 & 9363) != 9362) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (uu5Var.Y(i4 & 1, z5)) {
                pr9Var = pr9.q;
                if (i10 != 0) {
                    sr9Var3 = pr9Var;
                } else {
                    sr9Var3 = sr9Var;
                }
                if (i11 != 0) {
                    z8 = false;
                } else {
                    z8 = z3;
                }
                if (i5 != 0) {
                    z9 = false;
                } else {
                    z9 = z4;
                }
                if (i7 != 0) {
                    et5Var4 = null;
                } else {
                    et5Var4 = et5Var2;
                }
                zk4 zk4Var7 = sl8.a;
                jC = wl2.c(0.7f, ((pl8) uu5Var.k(zk4Var7)).a.q);
                jy1Var = a13.a;
                if (et5Var4 != null) {
                    uu5Var.i0(-920419322);
                    objT2 = uu5Var.T();
                    if (objT2 == jy1Var) {
                        objT2 = tb2.h(uu5Var);
                    }
                    sr9VarP = ayc.p(pr9Var, (c3a) objT2, null, false, null, null, et5Var4, 28);
                    sr9Var4 = pr9Var;
                    uu5Var.r(false);
                } else {
                    sr9Var4 = pr9Var;
                    uu5Var.i0(-920193983);
                    uu5Var.r(false);
                    sr9VarP = sr9Var4;
                }
                sr9 sr9VarK13 = sr9Var3.K(sr9VarP);
                if (z8) {
                    uu5Var.i0(-920086754);
                    zF = uu5Var.f(jC);
                    objT = uu5Var.T();
                    if (zF) {
                        objT = new xa(jC, b2);
                        uu5Var.t0(objT);
                    } else {
                        objT = new xa(jC, b2);
                        uu5Var.t0(objT);
                    }
                    sr9 sr9VarJ6 = leg.J0(bv3.t(sr9Var4, (gt5) objT), 0.0f, 0.0f, 0.0f, 2.0f, 7);
                    uu5Var.r(false);
                    sr9Var4 = sr9VarJ6;
                } else {
                    uu5Var.i0(-919607711);
                    uu5Var.r(false);
                }
                sr9 sr9VarK14 = sr9VarK13.K(sr9Var4);
                t5h t5hVar7 = ((pl8) uu5Var.k(zk4Var7)).b.l;
                if (z9) {
                    i9 = 1;
                } else {
                    i9 = Integer.MAX_VALUE;
                }
                r4h.b(str2, sr9VarK14, jC, null, 0L, null, null, 0L, null, null, 0L, 0, !z9, i9, 0, null, t5hVar7, uu5Var, i4 & 14, 0, 106488);
                sr9Var2 = sr9Var3;
                z6 = z8;
                z7 = z9;
                et5Var3 = et5Var4;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                z6 = z3;
                z7 = z4;
                et5Var3 = et5Var2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new f24(str, sr9Var2, z6, z7, et5Var3, i2, i3, (byte) 0);
            }
        }
        i4 |= 24576;
        et5Var2 = et5Var;
        if ((i4 & 9363) != 9362) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (uu5Var.Y(i4 & 1, z5)) {
            pr9Var = pr9.q;
            if (i10 != 0) {
                sr9Var3 = pr9Var;
            } else {
                sr9Var3 = sr9Var;
            }
            if (i11 != 0) {
                z8 = false;
            } else {
                z8 = z3;
            }
            if (i5 != 0) {
                z9 = false;
            } else {
                z9 = z4;
            }
            if (i7 != 0) {
                et5Var4 = null;
            } else {
                et5Var4 = et5Var2;
            }
            zk4 zk4Var8 = sl8.a;
            jC = wl2.c(0.7f, ((pl8) uu5Var.k(zk4Var8)).a.q);
            jy1Var = a13.a;
            if (et5Var4 != null) {
                uu5Var.i0(-920419322);
                objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = tb2.h(uu5Var);
                }
                sr9VarP = ayc.p(pr9Var, (c3a) objT2, null, false, null, null, et5Var4, 28);
                sr9Var4 = pr9Var;
                uu5Var.r(false);
            } else {
                sr9Var4 = pr9Var;
                uu5Var.i0(-920193983);
                uu5Var.r(false);
                sr9VarP = sr9Var4;
            }
            sr9 sr9VarK15 = sr9Var3.K(sr9VarP);
            if (z8) {
                uu5Var.i0(-920086754);
                zF = uu5Var.f(jC);
                objT = uu5Var.T();
                if (zF) {
                    objT = new xa(jC, b2);
                    uu5Var.t0(objT);
                } else {
                    objT = new xa(jC, b2);
                    uu5Var.t0(objT);
                }
                sr9 sr9VarJ7 = leg.J0(bv3.t(sr9Var4, (gt5) objT), 0.0f, 0.0f, 0.0f, 2.0f, 7);
                uu5Var.r(false);
                sr9Var4 = sr9VarJ7;
            } else {
                uu5Var.i0(-919607711);
                uu5Var.r(false);
            }
            sr9 sr9VarK16 = sr9VarK15.K(sr9Var4);
            t5h t5hVar8 = ((pl8) uu5Var.k(zk4Var8)).b.l;
            if (z9) {
                i9 = 1;
            } else {
                i9 = Integer.MAX_VALUE;
            }
            r4h.b(str2, sr9VarK16, jC, null, 0L, null, null, 0L, null, null, 0L, 0, !z9, i9, 0, null, t5hVar8, uu5Var, i4 & 14, 0, 106488);
            sr9Var2 = sr9Var3;
            z6 = z8;
            z7 = z9;
            et5Var3 = et5Var4;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            z6 = z3;
            z7 = z4;
            et5Var3 = et5Var2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f24(str, sr9Var2, z6, z7, et5Var3, i2, i3, (byte) 0);
        }
    }

    public static final void q(String str, String str2, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i2) {
        String str3;
        int i3;
        et5 et5Var3;
        int i4;
        sr9 sr9VarP;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var2.k0(-1684398948);
        if ((i2 & 6) == 0) {
            str3 = str;
            i3 = (uu5Var2.g(str3) ? 4 : 2) | i2;
        } else {
            str3 = str;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var2.g(str2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var2.i(et5Var) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            et5Var3 = et5Var2;
            i3 |= uu5Var2.i(et5Var3) ? 2048 : 1024;
        } else {
            et5Var3 = et5Var2;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var2.g(sr9Var) ? 16384 : 8192;
        }
        if (uu5Var2.Y(i3 & 1, (i3 & 9363) != 9362)) {
            e4a e4aVarN = tl8.N(et5Var, uu5Var2);
            Object objT = uu5Var2.T();
            byte b2 = 14;
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = gzf.a(new kt2(e4aVarN, b2));
                uu5Var2.t0(objT);
            }
            d5g d5gVar = (d5g) objT;
            boolean z = (i3 & 896) == 256;
            Object objT2 = uu5Var2.T();
            if (z || objT2 == jy1Var) {
                objT2 = new qf(et5Var, (byte) 19);
                uu5Var2.t0(objT2);
            }
            gt5 gt5Var = (gt5) objT2;
            String strD0 = ual.d0(R.string.cd_scroll_to_top, uu5Var2);
            sr9 sr9VarH = ttf.h(sr9Var, 48.0f);
            boolean zBooleanValue = ((Boolean) d5gVar.getValue()).booleanValue();
            pr9 pr9Var = pr9.q;
            if (zBooleanValue) {
                et5 et5Var4 = et5Var3;
                i4 = 14;
                sr9VarP = ayc.p(pr9Var, null, null, false, strD0, null, et5Var4, 20);
            } else {
                i4 = 14;
                sr9VarP = pr9Var;
            }
            sr9 sr9VarJ0 = leg.J0(sr9VarH.K(sr9VarP), 6.0f, 0.0f, 12.0f, 0.0f, 10);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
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
            b(str2, gt5Var, leg.J0(pr9Var, 0.0f, 0.0f, 8.0f, 0.0f, 11), 36.0f, uu5Var2, ((i3 >> 3) & i4) | 3456, 0);
            r4h.b(str3, ick.Z(new xj7(1.0f, true), gt5Var), 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(sl8.a)).b.i, uu5Var, (i3 & i4) | 1572864, 24960, 110524);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mz0((Object) str, (Object) str2, (Object) et5Var, (qt5) et5Var2, (Object) sr9Var, i2, (byte) 2);
        }
    }

    public static final void r(float f2, float f3, uu5 uu5Var, int i2) {
        uu5Var.k0(-789596667);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            fk2.s(4.0f, ttf.h(ttf.f(pr9.q, f2), f3), uu5Var, uu5Var, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fm1(f2, f3, i2);
        }
    }

    public static final String s(ntb ntbVar) {
        int i2 = n64.a[ntbVar.ordinal()];
        if (i2 == 1) {
            return "AUTO_RENEWABLE_SUBSCRIPTION";
        }
        if (i2 == 2) {
            return "NON_SUBSCRIPTION";
        }
        if (i2 == 3) {
            return "UNKNOWN";
        }
        qp3.c();
        return null;
    }

    public static final void u(ot3 ot3Var, gt5[] gt5VarArr, gt5 gt5Var) {
        ot3Var.getClass();
        if (!(ot3Var instanceof t0)) {
            ds.r("impossible");
            return;
        }
        t0 t0Var = (t0) ot3Var;
        gt5[] gt5VarArr2 = (gt5[]) Arrays.copyOf(gt5VarArr, gt5VarArr.length);
        bki.h(1, gt5Var);
        ArrayList arrayList = new ArrayList(gt5VarArr2.length);
        for (gt5 gt5Var2 : gt5VarArr2) {
            t0 t0VarS = t0Var.s();
            gt5Var2.j(t0VarS);
            arrayList.add(new b23(t0VarS.h().b));
        }
        t0 t0VarS2 = t0Var.s();
        gt5Var.j(t0VarS2);
        t0Var.h().c(new dn(new b23(t0VarS2.h().b), arrayList));
    }

    public static final void v(float f2, int i2, hod hodVar) {
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        mt0 mt0Var = hodVar.a;
        int i3 = mt0Var.g;
        int i4 = mt0Var.i;
        hod.g(hodVar, -1, mt0Var.e ? 0.9f : 0.8f, null, new l22(f2, (byte) 5), 4);
        float fC = b3.c(f2, 0.5f, 1.6f, 22.0f, 1);
        hodVar.r();
        hodVar.n((k2g.V(f2, 0, 6) * 4.0f) - 20.0f, 17.0f, fC);
        hodVar.s(1.0f, 0.32f, 17.0f, fC);
        hod.x(hodVar, -7512, 1.6f, 0.9f, null, new l22(fC, (byte) 7), 8);
        hodVar.m();
        hod.b(hodVar, 17.0f, fC, 6.5f, -28806, 0.0f, hodVar.l(14.6f, fC - 2.4f, 9.0f, fValueOf2, -11592, Float.valueOf(0.5f), -28806, fValueOf, -4897173), 16);
        hodVar.r();
        hodVar.n((k2g.V(f2, 0, 6) * 4.0f) - 20.0f, 17.0f, fC);
        hodVar.s(1.0f, 0.32f, 17.0f, fC);
        hod.x(hodVar, -7512, 1.6f, 0.9f, null, new l22(fC, (byte) 9), 8);
        hodVar.m();
        hodVar.r();
        hodVar.y(0.0f, k2g.V(f2, 0, 6) * 2.2f);
        hodVar.n(k2g.U(f2, 0.25f, 1) * 3.0f, 50.0f, 70.0f);
        u6e.B(50.0f, -854791, -5326641, hodVar);
        hod.b(hodVar, 37.0f, 88.0f, 5.6f, -14020, 0.0f, hodVar.l(35.5f, 86.5f, 6.5f, fValueOf2, -5720, fValueOf, -2713058), 16);
        hod.b(hodVar, 37.0f, 88.0f, 4.3f, mt0Var.a, 0.0f, hodVar.l(35.8f, 86.8f, 5.0f, fValueOf2, Integer.valueOf(i4), fValueOf, Integer.valueOf(i3)), 16);
        hod.v(hodVar, 37.0f, 88.2f, 2.5f, -1, 0.0f, null, 240);
        hod.q(hodVar, 56.0f, 85.0f, 11.0f, 7.0f, 2.0f, -2761752, 0.0f, hod.C(85.0f, 92.0f, -1775118, -4997678, hodVar), 64);
        hod.b(hodVar, 59.5f, 88.5f, 1.4f, -41107, (((k2g.V(f2, 3, 4) * 0.5f) + 0.5f) * 0.55f) + 0.45f, null, 32);
        hod.b(hodVar, 63.5f, 88.5f, 1.4f, -10690421, ((0.5f - (k2g.V(f2, 3, 4) * 0.5f)) * 0.55f) + 0.45f, null, 32);
        hod.e(hodVar, 50.0f, 80.0f, 24.5f, 6.8f, -3551010, 0.0f, hod.C(73.0f, 87.0f, -723205, -7497808, hodVar), 32);
        hod.x(hodVar, -1, 1.4f, 0.8f, null, new n22((byte) 2), 8);
        hod.a(hodVar, new float[]{50.0f, 20.0f, 76.0f, 29.0f, 79.0f, 52.0f, 74.0f, 68.0f, 26.0f, 68.0f, 21.0f, 52.0f, 24.0f, 29.0f}, mt0Var.g, 0.0f, null, 28);
        u6e.E(hodVar, 50.0f);
        u6e.D(hodVar, 50.0f, i2, f2, 0, null, 312);
        hod.p(hodVar, new float[]{22.0f, 60.0f, 21.0f, 38.0f, 31.0f, 24.0f, 50.0f, 19.0f, 69.0f, 24.0f, 79.0f, 38.0f, 78.0f, 60.0f, 73.0f, 47.0f, 67.0f, 41.0f, 58.0f, 43.0f, 52.0f, 35.0f, 45.0f, 41.0f, 36.0f, 39.0f, 29.0f, 48.0f}, 3.0f, mt0Var.a, 0.0f, hodVar.j(36.0f, 19.0f, 60.0f, 56.0f, fValueOf2, Integer.valueOf(i4), Float.valueOf(0.45f), Integer.valueOf(mt0Var.a), fValueOf, Integer.valueOf(i3)), 8);
        hod.x(hodVar, -1, 1.6f, 0.45f, null, new n22((byte) 11), 8);
        hod.b(hodVar, 50.0f, 47.0f, 32.5f, -8468225, 0.0f, hodVar.l(46.0f, 43.0f, 36.0f, fValueOf2, Integer.valueOf(dbg.B(-8468225, 0.0f)), Float.valueOf(0.62f), Integer.valueOf(dbg.B(-8468225, 0.06f)), fValueOf, Integer.valueOf(dbg.B(-6301953, 0.5f))), 16);
        ht0 ht0VarJ = hodVar.j(24.0f, 21.0f, 76.0f, 73.0f, fValueOf2, -1, fValueOf, Integer.valueOf(dbg.B(-6301953, 0.6f)));
        god godVar = new god(hodVar);
        godVar.f(50.0f, 47.0f, 32.5f, 32.5f);
        hodVar.b.add(new du0(godVar.c(), -1, hodVar.B() * 1.5f, 0.75f, ht0VarJ));
        hod.x(hodVar, -1, 3.4f, 0.85f, null, new n22((byte) 12), 8);
        hod.b(hodVar, 47.416782f, 19.119415f, 1.6f, -1, 0.85f, null, 32);
        float fU = k2g.U(f2, 0.1f, 1);
        hod.x(hodVar, -1, 4.6f, 0.32f, null, new l22(fU, (byte) 14), 8);
        hod.x(hodVar, -1, 1.6f, 0.5f, null, new l22(fU, (byte) 15), 8);
        u6e.c0(hodVar, 50.0f, 26.0f, i2, f2);
        hodVar.m();
    }

    public static final jzc w(uab uabVar) {
        return new jzc(uabVar);
    }

    public static final List x(yuf yufVar) {
        boolean z = yufVar.f;
        int[] iArr = yufVar.b;
        if (z || yufVar.c == 0) {
            return mp4.q;
        }
        kyc kycVar = new kyc(yufVar, (byte) 0);
        int iQ = yufVar.i;
        Object objValueOf = Integer.valueOf(yufVar.l - bvf.d(iArr, iQ));
        while (iQ >= 0) {
            kycVar.h(yufVar.i(iQ), yufVar.k(iQ) ? yufVar.p(iArr, iQ) : a13.a, yufVar.a.q(iQ), objValueOf);
            objValueOf = yufVar.a(iQ);
            iQ = yufVar.q(iQ);
        }
        return (ArrayList) kycVar.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [kyc, s03] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v3, types: [nu5] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.Integer] */
    public static final List y(cvf cvfVar, Integer num, int i2, Integer num2) {
        int iG;
        int iS;
        p3a p3aVar;
        if (cvfVar.w || cvfVar.p() == 0) {
            return mp4.q;
        }
        ?? kycVar = new kyc(cvfVar, (byte) 1);
        if (num2 != null) {
            iG = num2.intValue();
        } else {
            iG = cvfVar.v;
            if (iG < 0) {
                iG = cvfVar.G(cvfVar.b, i2);
            }
        }
        if (num == 0) {
            int iP = cvfVar.i - cvfVar.P(cvfVar.b, cvfVar.r(i2));
            a3a a3aVar = cvfVar.s;
            num = Integer.valueOf(iP + ((a3aVar == null || (p3aVar = (p3a) a3aVar.b(i2)) == null) ? 0 : p3aVar.b));
        }
        int iR = cvfVar.r(i2) * 5;
        int[] iArr = cvfVar.b;
        if (iR < iArr.length) {
            iS = cvfVar.s(i2);
        } else {
            int iG2 = iG >= 0 ? cvfVar.G(iArr, iG) : iG;
            iS = cvfVar.s(iG);
            int i3 = iG;
            iG = iG2;
            i2 = i3;
        }
        while (i2 >= 0) {
            kycVar.h(iS, (cvfVar.b[(cvfVar.r(i2) * 5) + 1] & 536870912) != 0 ? cvfVar.t(i2) : a13.a, cvfVar.Q(i2), num);
            num = cvfVar.b(i2);
            if (iG >= 0) {
                int iG3 = cvfVar.G(cvfVar.b, iG);
                iS = cvfVar.s(iG);
                int i4 = iG;
                iG = iG3;
                i2 = i4;
            } else {
                i2 = iG;
            }
        }
        return (ArrayList) kycVar.a;
    }

    public static List z(cvf cvfVar) {
        return y(cvfVar, null, cvfVar.t, null);
    }

    public Integer A(lib libVar) {
        return null;
    }

    public final boolean U() {
        return this instanceof eh3;
    }

    public abstract int t(int i2, int i3, eh7 eh7Var, lib libVar, int i4);
}
