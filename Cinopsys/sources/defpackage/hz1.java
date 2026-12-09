package defpackage;

import android.content.Context;
import android.graphics.Matrix;
import android.os.Build;
import android.text.InputFilter;
import android.util.Log;
import android.view.inputmethod.CursorAnchorInfo;
import android.widget.EdgeEffect;
import com.cinopsys.movieshows.R;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public abstract class hz1 {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;

    public static final void A(float f, int i, hod hodVar) {
        hod hodVar2;
        float fZ = k2g.z(k2g.I(f, 3.1f, 0.9f, 1.2f));
        float f2 = 1.5f * fZ;
        float fV = k2g.V(f, 1, 4) * (f2 + 2.2f);
        float fU = (f2 + 2.6f) * k2g.U(f, 0.22f, 1);
        float fU2 = k2g.U(f, 0.44f, 1) * 2.2f;
        float f3 = (33.0f * fZ) + 8.0f;
        float f4 = (3.5f * fZ) + 5.5f;
        float f5 = 80.0f - (30.0f * fZ);
        float fD = b3.d(f, 0.8f, 80.0f - (fZ * 5.0f), 2, 4);
        float f6 = (-5.0f) * fZ;
        float fSqrt = (float) Math.sqrt(f3 * f4);
        byte b2 = 2;
        hod.i(hodVar, -15068136, -15001824, 2.0f, null, new p30(fV, fU, fU2, (byte) 22), 24);
        byte b3 = 8;
        hod.x(hodVar, -11778992, 1.1f, 0.8f, null, new c22(fV, fU, b3), 8);
        hodVar.r();
        hodVar.n(f6, f5, fD);
        hodVar.s(f3, f4, f5, fD);
        float f7 = 3.4f / fSqrt;
        hod.x(hodVar, dbg.f0(0.45f, -1460932, -15001824), f7, 0.0f, null, new c22(f5, fD, (byte) 9), 12);
        float f8 = 1.8f / fSqrt;
        hod.x(hodVar, -5728, f8, 0.0f, null, new c22(f5, fD, (byte) 10), 12);
        hodVar.m();
        mt0 mt0Var = hodVar.a;
        M0(45.0f, mt0Var.b, hodVar);
        hod.i(hodVar, mt0Var.b, -15001824, 2.0f, null, new f22((byte) 4), 24);
        hod.i(hodVar, -3661778, -15001824, 1.8f, null, new f22((byte) 5), 24);
        hod.x(hodVar, -1460932, 2.6f, 0.0f, null, new f22((byte) 6), 12);
        hodVar.r();
        float fH = k2g.H(f);
        hodVar.n(b3.b(fH, 2.3f, 1.0f, 2.0f * fZ), 50.0f, 71.0f);
        hodVar.y(fH * 0.9f * 1.0f, (-0.6f) * fZ);
        K0(hodVar, 45.0f, 0, -1.5f, false, 2);
        hod.i(hodVar, -15068136, -15001824, 2.0f, null, new e22(fV, (byte) 4), 24);
        hod.x(hodVar, -11778992, 1.2f, 0.9f, null, new f22((byte) 7), 8);
        hod.i(hodVar, -1460932, -15001824, 1.4f, null, new f22(b3), 24);
        hod.i(hodVar, -3661778, -15001824, 0.9f, null, new f22(b2), 24);
        float fMax = Math.max(k2g.I(f, 1.2f, 0.25f, 0.5f), k2g.I(f, 3.2f, 0.25f, 0.7f));
        hodVar.t(50.0f, 26.0f, (fMax * 5.0f) + 1.2f, fMax, -1);
        I0(hodVar, 45.0f, i, f, -15068136, 0.2f, 96);
        if (i == 1 || i == 9) {
            hodVar2 = hodVar;
        } else {
            hod.x(hodVar, -15001824, 1.1f, 0.0f, null, new f22((byte) 3), 12);
            hodVar2 = hodVar;
        }
        L0(hodVar2, 45.0f, 26.0f, i, f);
        hodVar2.m();
        float f9 = (12.0f * fZ) + 15.0f;
        hodVar.d(f5, fD, f9, f9, -8054, cg5.a(fZ, 0.55f, 1.0f, (k2g.V(f, 2, 4) * 0.35f) + 0.45f), hodVar.h(f5, fD, f9, 1.0f, -8054));
        hodVar.r();
        hodVar.n(f6, f5, fD);
        hodVar.s(f3, f4, f5, fD);
        hod.x(hodVar, dbg.f0(0.45f, -1460932, -15001824), f7, 0.0f, null, new c22(f5, fD, (byte) 6), 12);
        hod.x(hodVar, -5728, f8, 0.0f, null, new c22(f5, fD, (byte) 7), 12);
        hodVar.m();
        float fE0 = E0(f6);
        int i2 = 0;
        int i3 = 5;
        while (i2 < i3) {
            double dC = ((i2 / 5.0f) + k2g.C(f, b2, 4)) * 6.2831855f;
            float fCos = ((float) Math.cos(dC)) * f3;
            float fSin = ((float) Math.sin(dC)) * f4;
            double d2 = fE0;
            hodVar.t(((((float) Math.cos(d2)) * fCos) + f5) - (((float) Math.sin(d2)) * fSin), (((float) Math.cos(d2)) * fSin) + (fCos * ((float) Math.sin(d2))) + fD, (fZ * 1.6f) + 1.6f, lra.D(fZ, 0.65f, 0.35f, ((float) Math.sin(dC)) > 0.0f ? 1.0f : 0.25f), -1);
            i2++;
            i3 = 5;
            b2 = 2;
        }
    }

    public static final void A0(float f, int i, hod hodVar) {
        float fI = k2g.I(f, 3.9f, 0.6f, 1.5f);
        mt0 mt0Var = hodVar.a;
        int i2 = mt0Var.b;
        boolean z = mt0Var.e;
        hod.x(hodVar, z ? -3614992 : -10851702, 1.0f, z ? 0.6f : 0.55f, null, new n30(f, fI, (byte) 15), 8);
        float fV = (k2g.V(f, 4, 4) * 0.7f * fI) + (2.6f * fI) + (k2g.U(f, 0.2f, 1) * 0.8f);
        hod.i(hodVar, -14936295, -15001824, 2.0f, null, new e22(fV, (byte) 8), 24);
        N0(46.0f, -14868954, -15724265, hodVar);
        hod.i(hodVar, -855830, -15001824, 1.4f, null, new f22((byte) 17), 24);
        hod.i(hodVar, -15855852, -15001824, 1.0f, null, new e22((k2g.U(f, 0.3f, 4) * 0.8f * fI) + (3.2f * fI), (byte) 15), 24);
        hod.x(hodVar, -12960694, 1.4f, 0.0f, null, new g22((byte) 4), 12);
        M0(46.0f, mt0Var.b, hodVar);
        hodVar.r();
        float fH = k2g.H(f);
        hodVar.n(b3.b(fH, 2.3f, 1.0f, 0.0f), 50.0f, 72.0f);
        hodVar.y(fH * 0.9f * 1.0f, 0.0f);
        K0(hodVar, 46.0f, 0, 1.5f, false, 2);
        int iF0 = dbg.f0(0.12f, -14936295, i2);
        hod.g(hodVar, iF0, 0.92f, null, new g22((byte) 13), 4);
        hod.g(hodVar, iF0, 0.92f, null, new g22((byte) 20), 4);
        hod.i(hodVar, -14936295, -15001824, 1.8f, null, new x12(fV, (byte) 18), 24);
        hod.x(hodVar, -11910072, 1.0f, 0.0f, null, new a22((byte) 12), 12);
        I0(hodVar, 46.0f, i, f, -14936295, 0.8f, 96);
        L0(hodVar, 46.0f, 26.0f, i, f);
        hodVar.m();
        float fS = k2g.S(f, 1.5f, 2.5f);
        float fB = 80.0f - (B(fS) * 30.0f);
        hodVar.r();
        hodVar.s((float) Math.cos(fS * 6.2831855f * 3.0f), 1.0f, 79.0f, fB);
        hod.i(hodVar, -1460932, -15001824, 1.3f, hodVar.j(75.0f, fB - 4.0f, 83.0f, 4.0f + fB, Float.valueOf(0.0f), -5728, Float.valueOf(1.0f), -1460932), new x12(fB, (byte) 22), 8);
        hod.x(hodVar, dbg.f0(0.4f, -1460932, -15001824), 0.8f, 0.0f, null, new e22(fB, (byte) 2), 12);
        hodVar.m();
        float fI2 = k2g.I(f, 2.5f, 0.06f, 0.4f);
        hodVar.t(82.0f, 77.0f, fI2 * 4.5f, fI2, -1);
        float fI3 = k2g.I(f, 1.5f, 0.12f, 0.25f);
        hod.i(hodVar, -14868954, -15001824, 1.6f, null, new e22(hodVar, fI3, (byte) 3), 24);
        hod.i(hodVar, -855830, -15001824, 1.2f, null, new e22(hodVar, fI3, (byte) 5), 24);
        Z(hodVar, 79.0f, 88.0f - (fI3 * 1.5f), i2);
    }

    public static final float B(float f) {
        float fSin = (float) Math.sin(zsk.t(f, 0.0f, 1.0f) * 3.1415927f);
        if (fSin < 0.0f) {
            return 0.0f;
        }
        return fSin;
    }

    public static final void B0(float f, int i, hod hodVar) {
        byte b2;
        float f2;
        int i2 = 1;
        float fL = k2g.L(f, 1, 4);
        float f3 = 50.0f;
        float fCos = (((float) Math.cos(fL)) * 37.0f) + 50.0f;
        float fSin = (((float) Math.sin(fL * 2.0f)) * 10.0f) + 26.0f;
        O0(48.0f, -1450565, hodVar);
        hod.i(hodVar, -10863324, -15001824, 1.6f, null, new f22((byte) 9), 24);
        hod hodVar2 = hodVar;
        hod.x(hodVar2, dbg.f0(0.3f, -1450565, -15001824), 1.0f, 0.0f, null, new f22((byte) 10), 12);
        M0(48.0f, -6504646, hodVar2);
        hodVar2.r();
        float fH = k2g.H(f);
        float f4 = 0.0f;
        hodVar2.n(b3.b(fH, 2.3f, 1.0f, 0.0f), 50.0f, 74.0f);
        hodVar2.y(fH * 0.9f * 1.0f, 0.0f);
        int[] iArr = {-1, 1};
        int i3 = 0;
        while (true) {
            b2 = 6;
            f2 = f3;
            if (i3 >= 2) {
                break;
            }
            int i4 = iArr[i3];
            float fMax = i4 == i2 ? Math.max(k2g.I(f, f4, 0.5f, 0.5f), k2g.I(f, 6.0f, 0.5f, 0.5f)) : k2g.I(f, 3.0f, 0.5f, 0.5f);
            hodVar2.r();
            float f5 = i4;
            hodVar2.n(((k2g.V(f, 9, 4) * 11.0f * fMax) + (k2g.U(f, i4 == i2 ? 0.25f : f4, 2) * 7.0f)) * f5, (23.0f * f5) + f2, 44.0f);
            hod.i(hodVar2, -6504646, -15001824, 1.8f, null, new ss(i4, b2), 24);
            hodVar2.r();
            hodVar2.n(45.0f * f5, (33.5f * f5) + f2, 34.2f);
            hod.i(hodVar2, -6504646, -15001824, 1.8f, null, new ss(i4, (byte) 7), 24);
            hodVar2 = hodVar;
            hod.g(hodVar2, dbg.f0(0.6f, -6504646, -15001824), 0.0f, null, new ss(i4, (byte) 8), 6);
            hodVar2.m();
            hodVar2.m();
            i3++;
            f3 = f2;
            f4 = f4;
            i2 = 1;
        }
        hod hodVar3 = hodVar2;
        J0(48.0f, 4.0f, -6504646, hodVar3, false);
        int iF0 = dbg.f0(0.3f, -6504646, -15001824);
        float fH2 = k2g.H(f);
        u6e.t0(hodVar3, 49.5f, 7.5f, 3.0f, i, f, fH2, 192);
        F0(43.5f, 8.0f, f, 7.0f, 3.0f, 0.6f, i, dbg.f0(0.55f, -6504646, -15001824), hodVar);
        hod.g(hodVar, iF0, 0.5f, null, new e22(fH2, b2), 4);
        hod.x(hodVar, iF0, 1.3f, 0.0f, null, new e22(fH2, (byte) 7), 12);
        u6e.d0((fH2 * 0.5f) + f2, 64.5f, 6.0f, f, i, -15001824, hodVar);
        hod hodVar4 = hodVar;
        L0(hodVar4, 48.0f, 26.0f, i, f);
        hodVar4.m();
        int i5 = 1;
        while (i5 < 4) {
            float f6 = i5;
            float f7 = fL - (0.16f * f6);
            hod.b(hodVar4, (((float) Math.cos(f7)) * 37.0f) + f2, (((float) Math.sin(f7 * 2.0f)) * 10.0f) + 26.0f, 0.7f - (0.12f * f6), -15001824, 0.5f - (f6 * 0.13f), null, 32);
            i5++;
            hodVar4 = hodVar;
        }
        float fD = b3.d(f, 0.5f, 0.5f, 23, 4);
        hod.g(hodVar, -1, (0.35f * fD) + 0.55f, null, new p30(fCos, fSin, fD, (byte) 23), 4);
        hod.g(hodVar, -15001824, 0.0f, null, new c22(fCos, fSin, (byte) 11), 6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void C(float f, int i, hod hodVar) {
        float fV = k2g.V(f, 0, 6) * 0.8f;
        byte b2 = 2;
        float fD = b3.d(f, 0.5f, 0.5f, 2, 4);
        float fI = k2g.I(f, 3.0f, 1.1f, 0.3f);
        hodVar.r();
        hodVar.y(0.0f, fV - (0.8f * fI));
        O0(46.0f, -4775890, hodVar);
        hod.i(hodVar, -1527238, -15001824, 1.4f, null, new f22((byte) 24), 24);
        hod.i(hodVar, -1527238, -15001824, 1.4f, null, new f22((byte) 25), 24);
        float f2 = (9.0f * fI) + 13.0f;
        float f3 = fD * 0.4f;
        float f4 = fI * 0.4f;
        float f5 = f3 + 0.35f + f4;
        hodVar.d(50.0f, 88.0f, f2, f2, -4196609, f5 > 1.0f ? 1.0f : f5, hodVar.h(50.0f, 88.0f, f2, 1.0f, -4196609));
        hod.i(hodVar, -7564384, -15001824, 1.6f, null, new f22((byte) 26), 24);
        byte b3 = 1;
        hod.b(hodVar, 50.0f, 88.0f, 4.4f, -4196609, 0.0f, hodVar.l(50.0f, 88.0f, 4.4f, Float.valueOf(0.0f), -1, Float.valueOf(0.6f), -4196609, Float.valueOf(1.0f), -10495760), 16);
        float f6 = f3 + 0.6f + f4;
        hod.b(hodVar, 50.0f, 88.0f, (1.6f * fI) + 2.0f, -1, f6 > 1.0f ? 1.0f : f6, null, 32);
        hod.i(hodVar, -11907238, -15001824, 1.4f, null, new f22(hodVar), 24);
        hod.x(hodVar, -14012874, 1.0f, 0.0f, null, new f22((byte) 28), 12);
        hodVar.r();
        float fH = k2g.H(f);
        hodVar.n(b3.b(fH, 2.3f, 1.0f, 0.0f), 50.0f, 72.0f);
        hodVar.y(fH * 0.9f * 1.0f, 0.0f);
        J0(46.0f, 1.0f, -4775890, hodVar, false);
        hod.i(hodVar, -1527238, -15001824, 1.8f, null, new f22((byte) 29), 24);
        hod.g(hodVar, dbg.f0(0.2f, -1527238, -14018744), 0.0f, null, new g22((byte) (null == true ? 1 : 0)), 6);
        hod.x(hodVar, dbg.f0(0.45f, -1527238, -15001824), 1.0f, 0.0f, null, new g22(b3), 12);
        hod.x(hodVar, -3904, 1.4f, 0.7f, null, new g22(b2), 8);
        float f7 = (fI * 3.0f) + 6.0f;
        float f8 = (fI * 0.5f) + (fD * 0.25f) + 0.25f;
        if (f8 > 1.0f) {
            f8 = 1.0f;
        }
        hodVar.d(50.0f, 47.0f, 20.0f, f7, -4196609, f8, hodVar.h(50.0f, 47.0f, 20.0f, 1.0f, -4196609));
        z0(47.0f, f, 9.5f, i, dbg.f0((fI * 0.6f) + 0.4f, -4196609, -1), hodVar);
        L0(hodVar, 46.0f, 26.0f, i, f);
        hodVar.m();
        for (int i2 = 0; i2 < 2; i2++) {
            float f9 = i2 * 0.22f;
            float fS = k2g.S(f, f9 + 3.0f, f9 + 3.9f);
            float f10 = 1.0f - fS;
            hod.x(hodVar, -4196609, (2.2f * f10) + 0.2f, f10 * (fS > 0.0f ? 0.95f : 0.0f), null, new e22((k2g.z(fS) * 46.0f) + 6.0f, (byte) 16), 8);
        }
        hodVar.m();
    }

    public static final void C0(float f, int i, hod hodVar) {
        byte b2;
        hod hodVar2 = hodVar;
        mt0 mt0Var = hodVar2.a;
        boolean z = mt0Var.e;
        int i2 = z ? -12783494 : -15425462;
        float fI = k2g.I(f, 3.0f, 0.9f, 0.9f);
        float fSin = (((float) Math.sin(((f % 6.0f) * 6.2831855f) / 6.0f)) * 0.88f) + f;
        byte b3 = 8;
        float[] fArr = {5.0f, 15.0f, 25.0f, 75.0f, 85.0f, 95.0f, 35.0f, 65.0f};
        int i3 = 0;
        while (true) {
            b2 = 3;
            if (i3 >= 8) {
                break;
            }
            hod.x(hodVar2, i2, (0.6f * fI) + 1.8f, z ? 0.75f : 0.7f, null, new z02(fSin, i3, fArr[i3], b2), 8);
            i3++;
            hodVar2 = hodVar;
        }
        int i4 = 0;
        while (i4 < 2) {
            float f2 = i4 * 0.4f;
            float fS = k2g.S(f, 2.5f + f2, f2 + 3.7f);
            hod.x(hodVar, i2, lra.c(1.0f, fS, 1.4f, 0.3f), B(fS) * 0.8f, null, new e22((k2g.z(fS) * 34.0f) + 24.0f, (byte) 17), 8);
            i4++;
            b2 = b2;
        }
        byte b4 = b2;
        N0(46.0f, -15395302, -16053490, hodVar);
        M0(46.0f, mt0Var.b, hodVar);
        int i5 = i2;
        hod.i(hodVar, -13881800, -10854802, 1.2f, null, new g22(b4), 24);
        hod.x(hodVar, -10854802, 1.2f, 0.0f, null, new g22((byte) 5), 12);
        hodVar.r();
        float fH = k2g.H(f);
        hodVar.n(b3.b(fH, 2.3f, 1.0f, (-4.0f) * fI), 50.0f, 72.0f);
        hodVar.y(fH * 0.9f * 1.0f, (-0.8f) * fI);
        K0(hodVar, 46.0f, 0, 1.5f, false, 10);
        int i6 = 6;
        hod.i(hodVar, -15330278, -15001824, 2.0f, null, new g22((byte) 6), 24);
        hod.x(hodVar, -11908518, 1.1f, 0.0f, null, new g22((byte) 7), 12);
        float fH2 = k2g.H(f);
        byte b5 = b4;
        F0(41.5f, 9.5f, f, 5.0f, 2.4f, 0.4f, i, -15330278, hodVar);
        hod.x(hodVar, dbg.f0(0.55f, mt0Var.b, -10868176), 1.3f, 0.0f, null, new g22(b3), 12);
        u6e.d0((fH2 * 0.6f) + 50.0f, 61.0f, 3.4f, f, i, -15001824, hodVar);
        int[] iArr = {-1, 1};
        int i7 = 0;
        while (i7 < 2) {
            float f3 = (iArr[i7] * 9.5f) + 50.0f;
            Float fValueOf = Float.valueOf(0.0f);
            Integer numValueOf = Integer.valueOf(dbg.f0(fI * 0.5f, -14796246, i5));
            Float fValueOf2 = Float.valueOf(0.5f);
            Float fValueOf3 = Float.valueOf(1.0f);
            Number[] numberArr = new Number[i6];
            numberArr[0] = fValueOf;
            numberArr[1] = numValueOf;
            numberArr[2] = fValueOf2;
            numberArr[b5] = -16316406;
            numberArr[4] = fValueOf3;
            numberArr[5] = -16316406;
            hod.i(hodVar, -16316406, -15001824, 1.2f, hodVar.j(f3 - 5.0f, 46.0f, f3 + 5.0f, 52.0f, numberArr), new e22(f3, (byte) 18), 8);
            i7++;
            b5 = 3;
            i6 = 6;
        }
        hod.x(hodVar, -15001824, 1.2f, 0.0f, null, new g22((byte) 9), 12);
        float fB = k2g.B(f, 0.1f, 1);
        int[] iArr2 = {-1, 1};
        int i8 = 0;
        while (i8 < 2) {
            float f4 = (8.0f * fB) + (((iArr2[i8] * 9.5f) + 50.0f) - 4.0f);
            float fB2 = B(fB) * 0.8f;
            e22 e22Var = new e22(f4, (byte) 19);
            int i9 = i5;
            hod.x(hodVar, i9, 1.0f, fB2, null, e22Var, 8);
            i8++;
            i5 = i9;
        }
        L0(hodVar, 46.0f, 26.0f, i, f);
        hodVar.m();
    }

    public static final void D(float f, int i, hod hodVar) {
        int iG0 = g0(hodVar.a);
        final byte b2 = 1;
        final float fU = k2g.U(f, 0.15f, 1) * 2.2f;
        byte b3 = 2;
        final float fU2 = k2g.U(f, 0.4f, 2) * 1.0f;
        hodVar.r();
        final byte b4 = 0;
        byte b5 = 6;
        hodVar.n(k2g.V(f, 0, 6) * 1.2f, 50.0f, 100.0f);
        hod.i(hodVar, -14212817, dbg.d0(-14212817), 1.6f, null, new r22(fU, fU2, (byte) 11), 24);
        dbg.C(50.0f, -678980, hodVar);
        hod.x(hodVar, -1, 0.7f, 0.55f, null, new b32(b2), 8);
        hod.i(hodVar, -2320, dbg.d0(-678980), 1.2f, null, new b32(b3), 24);
        byte b6 = 3;
        hod.x(hodVar, dbg.d0(-678980), 1.2f, 0.0f, null, new b32((byte) 3), 12);
        float[] fArr = {11.0f, 54.0f, 12.0f, 28.0f, 30.0f, 7.5f, 72.0f, 30.0f, 7.5f, 89.0f, 54.0f, 12.0f};
        int i2 = 0;
        while (i2 < b3) {
            int iF0 = i2 == 0 ? iG0 : dbg.f0(0.6f, iG0, -1);
            Float fValueOf = Float.valueOf(0.0f);
            Integer numValueOf = Integer.valueOf(dbg.B(iF0, 0.95f));
            Float fValueOf2 = Float.valueOf(0.6f);
            byte b7 = b6;
            Integer numValueOf2 = Integer.valueOf(dbg.B(iF0, 0.8f));
            Float fValueOf3 = Float.valueOf(1.0f);
            byte b8 = b3;
            Integer numValueOf3 = Integer.valueOf(dbg.B(iF0, 0.1f));
            Number[] numberArr = new Number[6];
            numberArr[0] = fValueOf;
            numberArr[1] = numValueOf;
            numberArr[b8] = fValueOf2;
            numberArr[b7] = numValueOf2;
            numberArr[4] = fValueOf3;
            numberArr[5] = numValueOf3;
            int i3 = i2;
            hod.g(hodVar, iF0, 0.0f, hodVar.j(50.0f, 106.0f, 50.0f, (i2 * 18.0f) + 50.0f, numberArr), new q30(fArr, i3, f), 2);
            i2 = i3 + 1;
            b6 = b7;
            b3 = b8;
        }
        final byte b9 = b3;
        final byte b10 = b6;
        dbg.H(hodVar, 50.0f);
        dbg.F(hodVar, 50.0f, i, f, -1286248, -14016464, false, false, null, 416);
        hod.i(hodVar, -7552422, dbg.d0(-7552422), 1.3f, null, new b32(hodVar, (byte) 4), 24);
        hod.g(hodVar, dbg.I(-7552422), 0.0f, null, new b32(b5), 6);
        hod.g(hodVar, -2888028, 0.0f, null, new b32(hodVar, (byte) 7), 6);
        byte b11 = 8;
        hod.x(hodVar, -8767962, 1.0f, 0.0f, null, new b32(b11), 12);
        float[] fArr2 = {27.0f, 36.0f, 31.0f, 48.0f, 32.5f, 64.0f, 33.0f, 78.0f, 31.5f, 86.0f, 28.5f, 93.0f, 26.0f, 86.5f, 21.5f, 78.0f, 19.0f, 62.0f, 19.0f, 46.0f, 21.0f, 38.0f};
        float[] fArr3 = new float[22];
        for (int i4 = 0; i4 < 22; i4++) {
            fArr3[i4] = i4 % 2 == 0 ? 100.0f - fArr2[i4] : fArr2[i4];
        }
        final float[][] fArr4 = {fArr2, fArr3};
        hod.g(hodVar, -14212817, 0.0f, null, new gt5() { // from class: f32
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b12 = b4;
                woi woiVar = woi.a;
                int i5 = 0;
                float f2 = fU2;
                float f3 = fU;
                float[][] fArr5 = fArr4;
                god godVar = (god) obj;
                switch (b12) {
                    case 0:
                        godVar.getClass();
                        int length = fArr5.length;
                        while (i5 < length) {
                            hz1.s0(godVar, hz1.E(f3, f2, fArr5[i5]));
                            i5++;
                        }
                        break;
                    case 1:
                        godVar.getClass();
                        int length2 = fArr5.length;
                        while (i5 < length2) {
                            hz1.s0(godVar, hz1.E(f3, f2, hz1.O(-50.0f, 72.0f, 150.0f, 150.0f, fArr5[i5])));
                            i5++;
                        }
                        break;
                    case 2:
                        godVar.getClass();
                        int length3 = fArr5.length;
                        while (i5 < length3) {
                            hz1.s0(godVar, hz1.E(f3, f2, hz1.O(-50.0f, 79.0f, 150.0f, 150.0f, fArr5[i5])));
                            i5++;
                        }
                        break;
                    default:
                        godVar.getClass();
                        int length4 = fArr5.length;
                        while (i5 < length4) {
                            hz1.s0(godVar, hz1.E(f3, f2, fArr5[i5]));
                            i5++;
                        }
                        break;
                }
                return woiVar;
            }
        }, 6);
        hod.g(hodVar, -4634577, 0.0f, null, new gt5() { // from class: f32
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b12 = b2;
                woi woiVar = woi.a;
                int i5 = 0;
                float f2 = fU2;
                float f3 = fU;
                float[][] fArr5 = fArr4;
                god godVar = (god) obj;
                switch (b12) {
                    case 0:
                        godVar.getClass();
                        int length = fArr5.length;
                        while (i5 < length) {
                            hz1.s0(godVar, hz1.E(f3, f2, fArr5[i5]));
                            i5++;
                        }
                        break;
                    case 1:
                        godVar.getClass();
                        int length2 = fArr5.length;
                        while (i5 < length2) {
                            hz1.s0(godVar, hz1.E(f3, f2, hz1.O(-50.0f, 72.0f, 150.0f, 150.0f, fArr5[i5])));
                            i5++;
                        }
                        break;
                    case 2:
                        godVar.getClass();
                        int length3 = fArr5.length;
                        while (i5 < length3) {
                            hz1.s0(godVar, hz1.E(f3, f2, hz1.O(-50.0f, 79.0f, 150.0f, 150.0f, fArr5[i5])));
                            i5++;
                        }
                        break;
                    default:
                        godVar.getClass();
                        int length4 = fArr5.length;
                        while (i5 < length4) {
                            hz1.s0(godVar, hz1.E(f3, f2, fArr5[i5]));
                            i5++;
                        }
                        break;
                }
                return woiVar;
            }
        }, 6);
        hod.g(hodVar, -882630, 0.0f, null, new gt5() { // from class: f32
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b12 = b9;
                woi woiVar = woi.a;
                int i5 = 0;
                float f2 = fU2;
                float f3 = fU;
                float[][] fArr5 = fArr4;
                god godVar = (god) obj;
                switch (b12) {
                    case 0:
                        godVar.getClass();
                        int length = fArr5.length;
                        while (i5 < length) {
                            hz1.s0(godVar, hz1.E(f3, f2, fArr5[i5]));
                            i5++;
                        }
                        break;
                    case 1:
                        godVar.getClass();
                        int length2 = fArr5.length;
                        while (i5 < length2) {
                            hz1.s0(godVar, hz1.E(f3, f2, hz1.O(-50.0f, 72.0f, 150.0f, 150.0f, fArr5[i5])));
                            i5++;
                        }
                        break;
                    case 2:
                        godVar.getClass();
                        int length3 = fArr5.length;
                        while (i5 < length3) {
                            hz1.s0(godVar, hz1.E(f3, f2, hz1.O(-50.0f, 79.0f, 150.0f, 150.0f, fArr5[i5])));
                            i5++;
                        }
                        break;
                    default:
                        godVar.getClass();
                        int length4 = fArr5.length;
                        while (i5 < length4) {
                            hz1.s0(godVar, hz1.E(f3, f2, fArr5[i5]));
                            i5++;
                        }
                        break;
                }
                return woiVar;
            }
        }, 6);
        hod.x(hodVar, dbg.d0(-14212817), 1.6f, 0.0f, null, new gt5() { // from class: f32
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b12 = b10;
                woi woiVar = woi.a;
                int i5 = 0;
                float f2 = fU2;
                float f3 = fU;
                float[][] fArr5 = fArr4;
                god godVar = (god) obj;
                switch (b12) {
                    case 0:
                        godVar.getClass();
                        int length = fArr5.length;
                        while (i5 < length) {
                            hz1.s0(godVar, hz1.E(f3, f2, fArr5[i5]));
                            i5++;
                        }
                        break;
                    case 1:
                        godVar.getClass();
                        int length2 = fArr5.length;
                        while (i5 < length2) {
                            hz1.s0(godVar, hz1.E(f3, f2, hz1.O(-50.0f, 72.0f, 150.0f, 150.0f, fArr5[i5])));
                            i5++;
                        }
                        break;
                    case 2:
                        godVar.getClass();
                        int length3 = fArr5.length;
                        while (i5 < length3) {
                            hz1.s0(godVar, hz1.E(f3, f2, hz1.O(-50.0f, 79.0f, 150.0f, 150.0f, fArr5[i5])));
                            i5++;
                        }
                        break;
                    default:
                        godVar.getClass();
                        int length4 = fArr5.length;
                        while (i5 < length4) {
                            hz1.s0(godVar, hz1.E(f3, f2, fArr5[i5]));
                            i5++;
                        }
                        break;
                }
                return woiVar;
            }
        }, 12);
        N(40.0f, 0.86f, -14212817, 96, hodVar, new float[]{21.0f, 48.0f, 20.0f, 32.0f, 29.0f, 20.0f, 50.0f, 15.0f, 71.0f, 20.0f, 80.0f, 32.0f, 79.0f, 48.0f, 73.0f, 39.0f, 68.0f, 47.0f, 64.0f, 38.0f, 58.5f, 46.0f, 55.0f, 37.0f, 50.0f, 45.0f, 45.0f, 37.0f, 41.5f, 46.0f, 36.0f, 38.0f, 32.0f, 47.0f, 27.0f, 39.0f});
        dbg.Z(50.0f, 46.0f, 28.0f, 214.0f, 304.0f, 0.9f, -10594699, 5, hodVar);
        hod.i(hodVar, -1021286, dbg.d0(-1021286), 1.3f, null, new x22(k2g.U(f, 0.2f, 2) * 2.0f, b11), 24);
        hod.g(hodVar, dbg.I(-1021286), 0.0f, null, new b32(b4), 6);
        hodVar.m();
        hod.i(hodVar, -14374, -2991482, 0.7f, null, new m30(f, hodVar, (byte) 10), 24);
        u6e.c0(hodVar, 50.0f, 26.0f, i, f);
    }

    public static final /* synthetic */ ccd D0(jmi jmiVar) {
        String strP;
        jmiVar.getClass();
        eo5 eo5Var = jmiVar.f;
        Integer num = jmiVar.e;
        String str = jmiVar.d;
        String str2 = jmiVar.c;
        String str3 = jmiVar.a;
        String str4 = jmiVar.b;
        if (str4 == null || xcg.X0(str4)) {
            strP = lra.p("Font URL is empty for ", str3, ". Cannot download font. Please try to re-upload your font in the RevenueCat dashboard.");
        } else if (str2 == null || xcg.X0(str2)) {
            strP = lra.p("Font hash is empty for ", str3, ". Cannot validate downloaded font. Please try to re-upload your font in the RevenueCat dashboard.");
        } else if (str == null || xcg.X0(str)) {
            strP = lra.p("Font family is empty for ", str3, ". Cannot download font. Please try to re-upload your font in the RevenueCat dashboard.");
        } else if (num == null) {
            strP = lra.p("Font weight is null for ", str3, ". Cannot download font. Please try to re-upload your font in the RevenueCat dashboard.");
        } else {
            strP = eo5Var == null ? lra.p("Font style is null for ", str3, ". Cannot download font. Please try to re-upload your font in the RevenueCat dashboard.") : null;
        }
        if (strP != null) {
            return new zbd(strP);
        }
        str4.getClass();
        str2.getClass();
        str.getClass();
        num.getClass();
        int iIntValue = num.intValue();
        eo5Var.getClass();
        return new bcd(new ye4(str4, str2, str, iIntValue, eo5Var));
    }

    public static final float[] E(float f, float f2, float[] fArr) {
        float f3;
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i = 0; i < length; i++) {
            if (i % 2 == 1) {
                f3 = fArr[i];
            } else {
                float f4 = (fArr[i + 1] - 50.0f) / 50.0f;
                if (f4 < 0.0f) {
                    f4 = 0.0f;
                }
                f3 = (((f2 * f4) + f) * f4 * 1.6f) + fArr[i];
            }
            fArr2[i] = f3;
        }
        return fArr2;
    }

    public static final float E0(float f) {
        return (f * 3.1415927f) / 180.0f;
    }

    public static final void F(float f, int i, hod hodVar) {
        mt0 mt0Var = hodVar.a;
        int iG0 = g0(mt0Var);
        hod.b(hodVar, 50.0f, 48.0f, 46.0f, iG0, 0.0f, hodVar.h(50.0f, 48.0f, 46.0f, b3.d(f, 0.1f, 0.45f, 2, 4), dbg.f0(0.25f, iG0, -1)), 16);
        int i2 = 0;
        while (true) {
            byte b2 = 7;
            if (i2 >= 2) {
                break;
            }
            float fB = k2g.B(f, i2 * 0.5f, 2);
            hod.x(hodVar, dbg.f0(0.3f, iG0, -1), 1.8f - fB, ((float) Math.sin(3.1415927f * fB)) * 0.75f, null, new x22(fB, b2), 8);
            i2++;
        }
        G(f, 0.5f, -12743681, hodVar, false);
        G(f, 0.0f, -50354, hodVar, false);
        hodVar.r();
        hodVar.n(k2g.V(f, 0, 6) * 1.2f, 50.0f, 100.0f);
        dbg.C(50.0f, -14538425, hodVar);
        dbg.G(hodVar, new float[]{50.0f, 20.0f, 74.0f, 26.0f, 82.0f, 46.0f, 78.0f, 60.0f, 22.0f, 60.0f, 18.0f, 46.0f, 26.0f, 26.0f}, -4274466, 0.0f, 4);
        dbg.H(hodVar, 50.0f);
        b32 b32Var = new b32((byte) 17);
        hod.g(hodVar, -14538425, 0.0f, null, b32Var, 6);
        hod.g(hodVar, dbg.I(-14538425), 0.0f, null, new b32((byte) 21), 6);
        char c2 = 7;
        hod.x(hodVar, dbg.d0(-14538425), 1.5f, 0.0f, null, b32Var, 12);
        hod.x(hodVar, dbg.d0(-14538425), 1.0f, 0.0f, null, new b32((byte) 22), 12);
        float fH = k2g.H(f);
        byte b3 = 9;
        char c3 = '\b';
        if (i != 7 && i != 8) {
            int[] iArr = {-1, 1};
            int i3 = 0;
            while (i3 < 2) {
                float f2 = (iArr[i3] * 15.5f) + 50.0f;
                char c4 = c2;
                byte b4 = b3;
                hod.e(hodVar, f2, 62.5f, 4.6f, 2.4f, -33123, 0.45f, null, 64);
                hod.x(hodVar, dbg.f0(0.4f, -33123, -1750963), 0.7f, 0.8f, null, new x22(f2, b4), 8);
                i3++;
                b3 = b4;
                c2 = c4;
                c3 = c3;
            }
        }
        char c5 = c3;
        char c6 = c2;
        byte b5 = b3;
        dbg.D(41.4f, f, i, -3550744, hodVar);
        float f3 = fH * 0.5f;
        hodVar.k(52.0f + f3, 62.4f, 51.0f + f3, 63.6f, 0.9f, 0.8f, dbg.X(mt0Var));
        u6e.d0((fH * 0.6f) + 50.0f, 67.4f, 3.2f, f, i, dbg.X(mt0Var), hodVar);
        float fZ = k2g.z(k2g.M(k2g.C(f, 0, 6), 0.62f, 0.26f) * 1.6f);
        hod.g(hodVar, -1, 0.0f, null, new b32((byte) 23), 6);
        hod.i(hodVar, -13392129, -15773756, 0.8f, null, new b32((byte) 24), 24);
        hod.g(hodVar, -6298369, 0.0f, null, new b32((byte) 25), 6);
        hod.e(hodVar, 38.5f, 55.6f, 1.6f, 2.6f, -15773756, 0.0f, null, 96);
        hod.g(hodVar, -1, 0.0f, null, new b32((byte) 26), 6);
        hod.g(hodVar, -1446408, 0.0f, null, new z22((byte) 28), 6);
        float fV = k2g.V(f, 2, 4) * 1.3f;
        float fU = k2g.U(f, 0.35f, 2) * 1.3f;
        float f4 = 37.0f + fV;
        float f5 = 19.0f + fU;
        float f6 = 7.0f + fV;
        float f7 = 3.0f + fU;
        float f8 = 2.0f - fV;
        float f9 = 6.0f + fU;
        float f10 = 17.0f - fV;
        float f11 = 37.0f + fU;
        float[] fArr = new float[52];
        fArr[0] = 21.0f;
        fArr[1] = 51.0f;
        fArr[2] = 13.0f;
        fArr[3] = f4;
        fArr[4] = 21.0f;
        fArr[5] = 33.0f;
        fArr[6] = 14.0f;
        fArr[c6] = f5;
        fArr[c5] = 27.0f;
        fArr[b5] = 22.0f;
        fArr[10] = 25.0f;
        fArr[11] = f6;
        fArr[12] = 36.0f;
        fArr[13] = 16.0f;
        fArr[14] = 42.0f;
        fArr[15] = f7;
        fArr[16] = 48.0f;
        fArr[17] = 15.0f;
        fArr[18] = 57.0f;
        fArr[19] = f8;
        fArr[20] = 60.0f;
        fArr[21] = 15.0f;
        fArr[22] = 72.0f;
        fArr[23] = f9;
        fArr[24] = 70.0f;
        fArr[25] = 20.0f;
        fArr[26] = 85.0f;
        fArr[27] = f10;
        fArr[28] = 78.0f;
        fArr[29] = 32.0f;
        fArr[30] = 88.0f;
        fArr[31] = f11;
        fArr[32] = 79.0f;
        fArr[33] = 51.0f;
        fArr[34] = 75.0f;
        fArr[35] = 42.0f;
        fArr[36] = 68.0f;
        fArr[37] = 36.5f;
        fArr[38] = 61.0f;
        fArr[39] = 39.0f;
        fArr[40] = 55.0f;
        fArr[41] = 35.0f;
        fArr[42] = 49.0f;
        fArr[43] = 38.0f;
        fArr[44] = 43.0f;
        fArr[45] = 35.0f;
        fArr[46] = 37.0f;
        fArr[47] = 38.5f;
        fArr[48] = 31.0f;
        fArr[49] = 36.0f;
        fArr[50] = 26.0f;
        fArr[51] = 43.0f;
        M(hodVar, fArr, -460289, 44.0f, 0.88f, -4274466, -12959648);
        hod.x(hodVar, -4274466, 1.0f, 0.0f, null, new z22((byte) 29), 12);
        dbg.Z(50.0f, 46.0f, 30.0f, 218.0f, 292.0f, 0.9f, -2496001, 5, hodVar);
        hodVar.r();
        hodVar.n(19.0f * fZ, 82.0f, 53.0f);
        hod.i(hodVar, -15000537, -16316660, 1.3f, null, new b32((byte) 5), 24);
        hod.g(hodVar, -12894635, 0.0f, null, new b32((byte) 11), 6);
        hodVar.m();
        hodVar.d(38.5f, 54.0f, 10.0f, 10.0f, -8398593, fZ, hodVar.h(38.5f, 54.0f, 10.0f, 0.8f, -6297857));
        hodVar.m();
        G(f, 0.5f, -12743681, hodVar, true);
        G(f, 0.0f, -50354, hodVar, true);
        u6e.c0(hodVar, 50.0f, 26.0f, i, f);
    }

    public static final void F0(final float f, float f2, float f3, final float f4, float f5, final float f6, int i, int i2, hod hodVar) {
        k3b k3bVar;
        k3b k3bVar2;
        Float fValueOf = Float.valueOf(0.0f);
        final float fD = i == 3 ? b3.d(f3, 0.3f, -2.0f, 2, 4) : 0.0f;
        int[] iArr = {-1, 1};
        for (int i3 = 0; i3 < 2; i3++) {
            final int i4 = iArr[i3];
            final float f7 = 50.0f + (i4 * f2);
            if (i != 5) {
                if (i == 7) {
                    k3bVar2 = new k3b(Float.valueOf(-1.8f), Float.valueOf(1.0f));
                } else if (i != 8) {
                    k3bVar = new k3b(fValueOf, fValueOf);
                } else {
                    k3bVar2 = new k3b(Float.valueOf(2.4f), Float.valueOf(-1.4f));
                }
                k3bVar = k3bVar2;
            } else if (i4 == 1) {
                k3bVar2 = new k3b(Float.valueOf(-1.6f), Float.valueOf(-0.8f));
                k3bVar = k3bVar2;
            } else {
                k3bVar = new k3b(fValueOf, fValueOf);
            }
            final float fFloatValue = ((Number) k3bVar.q).floatValue();
            final float fFloatValue2 = ((Number) k3bVar.t).floatValue();
            hod.x(hodVar, i2, f5, 0.0f, null, new gt5() { // from class: d22
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    god godVar = (god) obj;
                    godVar.getClass();
                    float f8 = i4 * f4 * 0.5f;
                    float f9 = f7;
                    float f10 = f;
                    float f11 = fFloatValue + f10;
                    float f12 = f6;
                    float f13 = fD;
                    godVar.e(f9 - f8, f11 + f12 + f13);
                    godVar.d(f9 + f8, ((f10 + fFloatValue2) - (f12 * 0.5f)) + f13);
                    return woi.a;
                }
            }, 12);
        }
    }

    public static final void G(float f, float f2, int i, hod hodVar, boolean z) {
        double dK = k2g.K(f, f2, 1);
        float fSin = (float) Math.sin(dK);
        float fCos = 50.0f + (((float) Math.cos(dK)) * 38.0f);
        float f3 = (13.0f * fSin) + 64.0f;
        float f4 = (1.6f * fSin) + 5.4f;
        float fZ = z ? k2g.z((fSin + 0.1f) / 0.4f) : 1.0f;
        float f5 = f4 * 2.6f;
        hodVar.d(fCos, f3, f5, f5, i, fZ, hodVar.h(fCos, f3, f5, 0.7f, dbg.f0(0.2f, i, -1)));
        float f6 = 0.35f * f4;
        hodVar.d(fCos, f3, f4, f4, i, fZ, hodVar.l(fCos - f6, f3 - f6, 1.3f * f4, Float.valueOf(0.0f), -1, Float.valueOf(0.3f), Integer.valueOf(dbg.f0(0.45f, i, -1)), Float.valueOf(0.7f), Integer.valueOf(i), Float.valueOf(1.0f), Integer.valueOf(dbg.f0(0.45f, i, -14018744))));
    }

    public static final void H(float f, int i, hod hodVar) {
        float fI = k2g.I(f, 2.2f, 0.34f, 0.1f);
        float fR = k2g.R(f, 2.22f, 2.5f) * (1.0f - k2g.z(k2g.S(f, 2.8f, 3.6f)));
        float f2 = (13.0f * fI) - (24.0f * fR);
        float fI2 = k2g.I(f, 2.5700002f, 0.2f, 1.6f);
        float fD = lra.D(fI2, 1.6f, 0.8f, k2g.V(f, 2, 4));
        O0(46.0f, -14474452, hodVar);
        mt0 mt0Var = hodVar.a;
        hod.i(hodVar, -1, -15001824, 1.2f, null, new a22((byte) 18), 24);
        byte b2 = 24;
        hod.i(hodVar, -8512468, -15001824, 1.6f, null, new n30(fI2, fD, b2), 24);
        hod.x(hodVar, -1857478, 2.0f, 0.0f, null, new n30(fI2, fD, (byte) 25), 12);
        byte b3 = 23;
        hod.i(hodVar, -8512468, -15001824, 1.6f, null, new a22(b3), 24);
        hod.i(hodVar, -8512468, -15001824, 1.6f, null, new x12(fD, b3), 24);
        hod.x(hodVar, -1857478, 2.4f, 0.0f, null, new x12(fD, b2), 12);
        hod.x(hodVar, -1857478, 2.0f, 0.0f, null, new a22(b2), 12);
        M0(46.0f, mt0Var.b, hodVar);
        float f3 = (1.5f * fI) + (fR * (-3.0f));
        hodVar.r();
        float fH = k2g.H(f);
        hodVar.n(b3.b(fH, 2.3f, 1.0f, f3), 50.0f, 72.0f);
        hodVar.y(fH * 0.9f * 1.0f, 0.0f);
        K0(hodVar, 46.0f, 0, 0.0f, false, 14);
        float fC = b3.c(f, 0.1f, 0.3f, fI2 * 0.9f, 2);
        hod.i(hodVar, -14869986, -15001824, 2.0f, null, new x12(fC, (byte) 25), 24);
        byte b4 = 26;
        hod.x(hodVar, -11909552, 1.2f, 0.9f, null, new x12(fC, b4), 8);
        hod.x(hodVar, -4046514, 1.2f, 0.0f, null, new a22(b4), 12);
        I0(hodVar, 46.0f, i, f, -14869986, 0.0f, 112);
        float fI3 = k2g.I(f, 2.48f, 0.08f, 0.7f);
        hod.g(hodVar, dbg.f0(fI3, -1, -5720), 0.14f + (fI3 * 0.5f), null, new a22((byte) 19), 4);
        byte b5 = 20;
        hod.x(hodVar, -14015456, 1.5f, 0.0f, null, new a22(b5), 12);
        byte b6 = 21;
        float f4 = 0.0f;
        hod.x(hodVar, -1, 1.0f, 0.6f, null, new a22(b6), 8);
        L0(hodVar, 46.0f, 26.0f, i, f);
        hodVar.m();
        double dE0 = E0(f2);
        float fCos = ((((float) Math.cos(dE0)) * 10.0f) + 80.0f) - (((float) Math.sin(dE0)) * (-32.0f));
        float fCos2 = ((-32.0f) * ((float) Math.cos(dE0))) + (((float) Math.sin(dE0)) * 10.0f) + 90.0f;
        float fI4 = k2g.I(f, 2.42f, 0.5f, 0.5f);
        float f5 = (7.0f * fI4) + 9.0f;
        float fD2 = b3.d(f, 0.35f, 0.55f, 2, 4) + (fI4 * 0.4f);
        hodVar.d(fCos, fCos2, f5, f5, -2872, fD2 > 1.0f ? 1.0f : fD2, hodVar.h(fCos, fCos2, f5, 1.0f, -2872));
        float fS = k2g.S(f, 2.42f, 3.1200001f);
        float f6 = 1.0f - fS;
        hod.x(hodVar, -2872, (f6 * 1.8f) + 0.2f, f6 * (fS > 0.0f ? 1.0f : 0.0f), null, new p30(fCos, fCos2, fS, b5), 8);
        hod.x(hodVar, -1, 1.2f, B(fS) * 0.9f, null, new p30(fS, fCos, fCos2, b6), 8);
        hod.x(hodVar, -15001824, 3.2f, 0.0f, null, new n30(fCos, fCos2, b6), 12);
        hod.x(hodVar, -8760782, 1.8f, 0.0f, null, new n30(fCos, fCos2, b3), 12);
        hod.b(hodVar, fCos, fCos2, (fI4 * 1.2f) + 1.8f, -1, 0.0f, null, 48);
        int i2 = 0;
        for (int i3 = 0; i3 < 2; i3++) {
            float f7 = i3;
            float fB = k2g.B(f, f7 * 0.5f, 2);
            hodVar.t((f7 * 6.0f) + ((fCos - 3.0f) - (8.0f * fB)), (fCos2 - 2.0f) - (fB * 10.0f), cg5.a(fB, 0.5f, 1.0f, 1.8f), B(fB), h0(mt0Var));
        }
        float fS2 = k2g.S(f, 2.42f, 3.92f);
        while (i2 < 9) {
            float f8 = i2;
            float f9 = f4;
            float fT = zsk.t((1.35f * fS2) - (0.045f * f8), f9, 1.0f);
            float fE0 = E0((-28.0f) - (k2g.z(fT) * 138.0f));
            float fSin = (((float) Math.sin(b3.b(fT, 3.1415927f, 3.0f, f8))) * 3.0f) + 40.0f;
            double d2 = fE0;
            int i4 = i2 % 3;
            hodVar.t((((float) Math.cos(d2)) * fSin) + 52.0f, (((float) Math.sin(d2)) * fSin) + 64.0f, (3.4f - (f8 * 0.3f)) * ((B(fT) * 0.4f) + 0.6f), (1.0f - (f8 / 11.0f)) * B(fT), i4 == 0 ? -1 : i4 == 1 ? -1857478 : h0(mt0Var));
            i2++;
            f4 = f9;
        }
        hod.i(hodVar, -14474452, -15001824, 1.6f, null, new a22(hodVar, (byte) 22), 24);
        Z(hodVar, 79.0f, 90.0f, mt0Var.b);
    }

    public static final void H0(god godVar, float f, float f2) {
        float f3 = f - 27.0f;
        godVar.e(50.0f, f3);
        float f4 = f - 18.0f;
        float f5 = f - 3.0f;
        godVar.b(65.0f, f3, 75.0f, f4, 75.5f, f5);
        float f6 = f + 8.0f;
        float f7 = f + 17.0f;
        float f8 = f2 * 0.5f;
        float f9 = f + 22.0f;
        godVar.b(76.0f, f6, f2 + 72.0f, f7, f8 + 64.0f, f9);
        float f10 = 26.0f + f;
        godVar.h(57.0f, f10, 50.0f, f10);
        godVar.h(43.0f, f10, 36.0f - f8, f9);
        godVar.b(28.0f - f2, f7, 24.0f, f6, 24.5f, f5);
        godVar.b(25.0f, f4, 35.0f, f3, 50.0f, f3);
        godVar.m();
    }

    public static final CursorAnchorInfo I(CursorAnchorInfo.Builder builder, c4h c4hVar, ana anaVar, u4h u4hVar, Matrix matrix, b1d b1dVar, b1d b1dVar2, boolean z, boolean z2, boolean z3, boolean z4) {
        int iG;
        int iF;
        builder.reset();
        builder.setMatrix(matrix);
        long j = c4hVar.b;
        h5h h5hVar = c4hVar.c;
        int iG2 = h5h.g(j);
        builder.setSelectionRange(iG2, h5h.f(c4hVar.b));
        xad xadVar = xad.t;
        if (z && iG2 >= 0) {
            int iG3 = anaVar.g(iG2);
            b1d b1dVarC = u4hVar.c(iG3);
            float fT = zsk.t(b1dVarC.a, 0.0f, (int) (u4hVar.c >> 32));
            boolean zS = S(b1dVar, fT, b1dVarC.b);
            boolean zS2 = S(b1dVar, fT, b1dVarC.d);
            boolean z5 = u4hVar.a(iG3) == xadVar;
            int i = (zS || zS2) ? 1 : 0;
            if (!zS || !zS2) {
                i |= 2;
            }
            if (z5) {
                i |= 4;
            }
            float f = b1dVarC.b;
            float f2 = b1dVarC.d;
            builder.setInsertionMarkerLocation(fT, f, f2, f2, i);
        }
        if (z2) {
            if (h5hVar != null) {
                iG = h5h.g(h5hVar.a);
                iF = h5h.f(h5hVar.a);
            } else {
                iG = -1;
                iF = -1;
            }
            if (iG >= 0 && iG < iF) {
                builder.setComposingText(iG, c4hVar.a.t.subSequence(iG, iF));
                int iG4 = anaVar.g(iG);
                int iG5 = anaVar.g(iF);
                float[] fArr = new float[(iG5 - iG4) << 2];
                u4hVar.b.a(ual.c(iG4, iG5), fArr);
                while (iG < iF) {
                    int iG6 = anaVar.g(iG);
                    int i2 = (iG6 - iG4) << 2;
                    float f3 = fArr[i2];
                    float f4 = fArr[i2 + 1];
                    float f5 = fArr[i2 + 2];
                    float f6 = fArr[i2 + 3];
                    int i3 = (b1dVar.a < f5 ? 1 : 0) & (f3 < b1dVar.c ? 1 : 0) & (b1dVar.b < f6 ? 1 : 0) & (f4 < b1dVar.d ? 1 : 0);
                    if (!S(b1dVar, f3, f4) || !S(b1dVar, f5, f6)) {
                        i3 |= 2;
                    }
                    if (u4hVar.a(iG6) == xadVar) {
                        i3 |= 4;
                    }
                    builder.addCharacterBounds(iG, f3, f4, f5, f6, i3);
                    iG++;
                }
            }
        }
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 33 && z3) {
            x4.i(builder, b1dVar2);
        }
        if (i4 >= 34 && z4) {
            o4.a(builder, u4hVar, b1dVar);
        }
        return builder.build();
    }

    public static void I0(hod hodVar, float f, int i, float f2, int i2, float f3, int i3) {
        float f4 = (i3 & 16) != 0 ? 0.0f : f3;
        boolean z = (i3 & 32) != 0;
        float fH = k2g.H(f2);
        u6e.t0(hodVar, f + 3.0f, 9.5f, 3.6f, i, f2, fH, 192);
        F0(f - 4.0f, 9.5f, f2, 5.0f, 2.4f, f4, i, i2, hodVar);
        hod.x(hodVar, dbg.f0(0.55f, hodVar.a.b, -10868176), 1.3f, 0.0f, null, new c22(fH, f, (byte) 2), 12);
        if (z) {
            u6e.d0((fH * 0.6f) + 50.0f, f + 15.0f, 3.6f, f2, i, -15001824, hodVar);
        }
    }

    public static final void J(float f, int i, hod hodVar) {
        byte b2;
        byte b3;
        hod hodVar2 = hodVar;
        float fI = k2g.I(f, 3.1f, 0.35f, 1.1f);
        mt0 mt0Var = hodVar2.a;
        boolean z = mt0Var.e;
        int i2 = z ? -2234625 : -1;
        byte b4 = 0;
        int i3 = 0;
        while (true) {
            b2 = 3;
            b3 = 1;
            if (i3 >= 3) {
                break;
            }
            float fB = k2g.B(f, i3 / 3.0f, 1);
            hod.g(hodVar2, i2, z ? 0.35f : 0.7f, null, new n30(new float[]{14.0f, 86.0f, 30.0f}[i3], (fB * 140.0f) - 20.0f, (byte) 22), 4);
            i3++;
            hodVar2 = hodVar;
        }
        hod.x(hodVar, i2, 1.2f, fI * (z ? 0.6f : 0.85f), null, new e22(f, b3), 8);
        float fV = (k2g.V(f, 0, 6) * 1.2f) - (2.2f * fI);
        hodVar.r();
        hodVar.y(0.0f, fV);
        float f2 = (2.5f * fI) + 2.0f;
        float fV2 = (k2g.V(f, 2, 4) * f2) - (3.0f * fI);
        float fU = (k2g.U(f, 0.25f, 2) * f2) + (2.0f * fI);
        hod.i(hodVar, -2677187, -15001824, 2.0f, null, new c22(fV2, fU, b2), 24);
        hod.g(hodVar, dbg.f0(0.3f, -2677187, -14018744), 0.0f, null, new c22(fV2, fU, (byte) 4), 6);
        hod.x(hodVar, dbg.f0(0.4f, -2677187, -14018744), 1.2f, 0.8f, null, new c22(fU, fV2, (byte) 5), 8);
        O0(46.0f, -14462776, hodVar);
        hod.i(hodVar, -2677187, -15001824, 1.6f, null, new a22((byte) 28), 24);
        hod.i(hodVar, -2677187, -15001824, 1.6f, null, new a22((byte) 29), 24);
        M0(46.0f, mt0Var.b, hodVar);
        hod.i(hodVar, -14462776, -15001824, 1.6f, null, new f22(b4), 24);
        hodVar.r();
        float fH = k2g.H(f);
        hodVar.n(b3.b(fH, 2.3f, 1.0f, (-2.5f) * fI), 50.0f, 72.0f);
        hodVar.y(fH * 0.9f * 1.0f, 0.0f);
        K0(hodVar, 46.0f, 0, 2.5f, false, 10);
        hod.x(hodVar, dbg.f0(0.45f, mt0Var.b, -10868176), 1.0f, 0.0f, null, new f22(b3), 12);
        hod.i(hodVar, -14933968, -15001824, 2.0f, null, new y02(new float[]{24.0f, 47.0f, 22.5f, 33.0f, 28.0f, 21.0f, 40.0f, 14.5f, 56.0f, 14.0f, 70.0f, 19.5f, 77.0f, 32.0f, 76.0f, 47.0f, 73.0f, 37.0f, 68.0f, 29.0f, 58.0f, 26.0f, 48.0f, 26.5f, 38.0f, 28.5f, 31.0f, 33.0f, 27.0f, 40.0f}, (byte) 14), 24);
        hod.x(hodVar, -11905928, 1.1f, 0.0f, null, new a22((byte) 25), 12);
        hod.x(hodVar, -9800032, 1.8f, 0.7f, null, new a22((byte) 27), 8);
        hod.g(hodVar, -14933968, 0.0f, null, new e22((fI * 1.4f) + (k2g.U(f, 0.1f, 2) * 0.5f), b4), 6);
        I0(hodVar, 46.0f, i, f, -14933968, 0.4f, 96);
        L0(hodVar, 46.0f, 26.0f, i, f);
        hodVar.m();
        hodVar.m();
    }

    public static final void J0(float f, float f2, int i, hod hodVar, boolean z) {
        hodVar.getClass();
        int iF0 = dbg.f0(0.18f, i, -7718326);
        byte b2 = 0;
        byte b3 = 1;
        if (z) {
            int[] iArr = {-1, 1};
            for (int i2 = 0; i2 < 2; i2++) {
                int i3 = iArr[i2];
                hod.i(hodVar, i, -15001824, 1.6f, null, new r30(i3, f, (byte) 8), 24);
                hod.g(hodVar, iF0, 0.0f, null, new r30(i3, f, (byte) 9), 6);
            }
        }
        hod.g(hodVar, i, 0.0f, null, new n30(f, f2, (byte) 29), 6);
        hod.g(hodVar, iF0, 0.8f, null, new c22(f, f2, b2), 4);
        hod.x(hodVar, -15001824, 2.0f, 0.0f, null, new c22(f, f2, b3), 12);
    }

    public static final void K(float f, int i, hod hodVar) {
        byte b2;
        mt0 mt0Var = hodVar.a;
        int iG0 = g0(mt0Var);
        byte b3 = 4;
        hod.b(hodVar, 50.0f, 46.0f, 46.0f, iG0, 0.0f, hodVar.h(50.0f, 46.0f, 46.0f, b3.d(f, 0.08f, 0.3f, 2, 4), dbg.f0(0.3f, iG0, -1)), 16);
        hodVar.r();
        char c2 = 6;
        hodVar.n(k2g.V(f, 0, 6) * 1.0f, 50.0f, 100.0f);
        b32 b32Var = new b32((byte) 13);
        hod.g(hodVar, -2300946, 0.0f, null, b32Var, 6);
        hod.g(hodVar, -7102026, 0.0f, null, new b32((byte) 14), 6);
        hod.x(hodVar, -14143424, 1.3f, 0.0f, null, b32Var, 12);
        int i2 = 1;
        int[] iArr = {-1, 1};
        int i3 = 0;
        while (true) {
            float f2 = 0.0f;
            if (i3 >= 2) {
                break;
            }
            int i4 = iArr[i3];
            if (i4 >= 0) {
                f2 = 0.5f;
            }
            float fB = k2g.B(f, f2, i2);
            float fSin = (float) Math.sin(3.1415927f * fB);
            float f3 = fSin * fSin;
            float f4 = (fB * 0.24f) + 0.74f;
            float fL = L(i4, (90.0f * f4) + 2.5f);
            float f5 = 80.0f - (f4 * 59.0f);
            int i5 = iG0;
            hodVar.d(fL, f5, 8.0f, 8.0f, i5, f3, hodVar.h(fL, f5, 8.0f, 0.95f, dbg.f0(0.35f, iG0, -1)));
            hodVar.t(fL, f5, 5.4f, f3, -1);
            i3++;
            i2 = i2;
            iG0 = i5;
            c2 = c2;
        }
        int i6 = i2;
        char c3 = c2;
        hod.i(hodVar, dbg.I(-13673408), dbg.d0(-13673408), 1.4f, null, new b32((byte) 15), 24);
        dbg.C(50.0f, -8498379, hodVar);
        hod.g(hodVar, -724244, 0.0f, null, new b32((byte) 16), 6);
        int[] iArr2 = {-1, i6};
        ArrayList arrayList = new ArrayList(2);
        int i7 = 0;
        while (true) {
            b2 = 3;
            if (i7 >= 2) {
                break;
            }
            int i8 = iArr2[i7];
            float fU = k2g.U(f, i8 < 0 ? 0.0f : 0.35f, 2) * 3.8f;
            float f6 = 11.0f - (0.4f * fU);
            float f7 = 6.0f - fU;
            float fU2 = (k2g.U(f, i8 < 0 ? 0.2f : 0.6f, 3) * 2.0f) + 106.0f;
            float[] fArr = new float[16];
            fArr[0] = 41.0f;
            fArr[i6] = 76.0f;
            fArr[2] = 27.0f;
            fArr[3] = 78.0f;
            fArr[4] = 17.0f;
            fArr[5] = 85.0f;
            fArr[c3] = f6;
            fArr[7] = 95.0f;
            fArr[8] = f7;
            fArr[9] = fU2;
            fArr[10] = 37.0f;
            fArr[11] = 106.0f;
            fArr[12] = 39.0f;
            fArr[13] = 92.0f;
            fArr[14] = 42.0f;
            fArr[15] = 82.0f;
            float[] fArr2 = new float[16];
            for (int i9 = 0; i9 < 16; i9++) {
                fArr2[i9] = (i9 % 2 != 0 || i8 <= 0) ? fArr[i9] : 100.0f - fArr[i9];
            }
            arrayList.add(fArr2);
            i7++;
        }
        hod.g(hodVar, -13673408, 0.0f, null, new nu(arrayList, b2), 6);
        hod.g(hodVar, dbg.I(-13673408), 0.0f, null, new nu(arrayList, b3), 6);
        hod.x(hodVar, dbg.d0(-13673408), 1.6f, 0.0f, null, new nu(arrayList, (byte) 5), 12);
        b32 b32Var2 = new b32((byte) 18);
        hod.g(hodVar, -460814, 0.0f, null, b32Var2, 6);
        hod.g(hodVar, -3551784, 0.0f, null, new b32((byte) 19), 6);
        hod.x(hodVar, -11775904, 1.3f, 0.0f, null, b32Var2, 12);
        dbg.G(hodVar, new float[]{50.0f, 19.0f, 74.0f, 25.0f, 79.0f, 41.0f, 75.0f, 48.0f, 25.0f, 48.0f, 21.0f, 41.0f, 26.0f, 25.0f}, dbg.I(-14540501), 0.0f, 12);
        dbg.H(hodVar, 50.0f);
        hod.g(hodVar, dbg.f0(0.55f, mt0Var.b, -14014928), 0.0f, null, new b32((byte) 20), 6);
        int[] iArr3 = {-1, 1};
        ArrayList arrayList2 = new ArrayList();
        for (int i10 = 0; i10 < 2; i10++) {
            int i11 = iArr3[i10];
            if (i != 1 && i != 9 && (i != 2 || i11 != 1)) {
                arrayList2.add(Integer.valueOf(i11));
            }
        }
        dbg.F(hodVar, 50.0f, i, f, -8549732, -14803674, false, false, new nu(arrayList2, (byte) 2), 224);
        N(36.0f, 0.86f, -14540501, 32, hodVar, new float[]{21.0f, 48.0f, 20.0f, 33.0f, 27.0f, 22.0f, 38.0f, 16.0f, 50.0f, 14.5f, 62.0f, 16.0f, 73.0f, 22.0f, 80.0f, 33.0f, 79.0f, 48.0f, 75.0f, 42.0f, 74.5f, 51.0f, 69.5f, 43.0f, 65.5f, 49.0f, 62.0f, 41.0f, 57.0f, 47.0f, 54.5f, 36.0f, 51.5f, 26.0f, 48.5f, 26.0f, 45.5f, 36.0f, 43.0f, 47.0f, 38.0f, 41.0f, 34.5f, 49.0f, 30.5f, 43.0f, 25.5f, 51.0f, 25.0f, 42.0f});
        dbg.Z(50.0f, 44.0f, 27.0f, 212.0f, 300.0f, 0.9f, -10788744, 5, hodVar);
        hodVar.m();
        u6e.c0(hodVar, 50.0f, 26.0f, i, f);
    }

    public static void K0(hod hodVar, float f, int i, float f2, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = hodVar.a.b;
        }
        if ((i2 & 4) != 0) {
            f2 = 0.0f;
        }
        if ((i2 & 8) != 0) {
            z = true;
        }
        J0(f, f2, i, hodVar, z);
    }

    public static final float L(int i, float f) {
        return i > 0 ? 100.0f - f : f;
    }

    public static final void L0(hod hodVar, float f, float f2, int i, float f3) {
        hodVar.getClass();
        if (i == 4 || i == 6) {
            u6e.c0(hodVar, f, f2, i, f3);
        }
    }

    public static final void M(hod hodVar, float[] fArr, int i, float f, float f2, int i2, int i3) {
        hod.g(hodVar, i2, 0.0f, null, new y02(fArr, (byte) 21), 6);
        int length = fArr.length;
        float[] fArr2 = new float[length];
        for (int i4 = 0; i4 < length; i4++) {
            fArr2[i4] = (i4 % 2 == 0 ? ((fArr[i4] - 46.0f) * f2) + 46.0f : ((fArr[i4] - f) * f2) + f) - 0.6f;
        }
        hod.g(hodVar, i, 0.0f, null, new y02(fArr2, (byte) 22), 6);
        hod.x(hodVar, i3, 1.6f, 0.0f, null, new y02(fArr, (byte) 23), 12);
    }

    public static final void M0(float f, int i, hod hodVar) {
        hodVar.getClass();
        hod.i(hodVar, i, -15001824, 1.6f, null, new m30(hodVar, f, (byte) 5), 24);
        hod.g(hodVar, dbg.f0(0.22f, i, -7718326), 0.0f, null, new x12(f, (byte) 27), 6);
    }

    public static /* synthetic */ void N(float f, float f2, int i, int i2, hod hodVar, float[] fArr) {
        M(hodVar, fArr, i, f, f2, dbg.I(i), (i2 & 64) != 0 ? dbg.d0(i) : -15987952);
    }

    public static final void N0(float f, int i, int i2, hod hodVar) {
        hodVar.getClass();
        hod.i(hodVar, i, -15001824, 2.0f, null, new x12(f, (byte) 28), 24);
        hod.g(hodVar, i2, 0.0f, null, new x12(f, (byte) 29), 6);
    }

    public static final float[] O(float f, float f2, float f3, float f4, float[] fArr) {
        Float fValueOf = Float.valueOf(f);
        Boolean bool = Boolean.TRUE;
        iji ijiVar = new iji(0, fValueOf, bool);
        Float fValueOf2 = Float.valueOf(f3);
        Boolean bool2 = Boolean.FALSE;
        for (iji ijiVar2 : bn1.O(ijiVar, new iji(0, fValueOf2, bool2), new iji(1, Float.valueOf(f2), bool), new iji(1, Float.valueOf(f4), bool2))) {
            int iIntValue = ((Number) ijiVar2.q).intValue();
            float fFloatValue = ((Number) ijiVar2.t).floatValue();
            boolean zBooleanValue = ((Boolean) ijiVar2.u).booleanValue();
            ArrayList arrayList = new ArrayList();
            int length = fArr.length / 2;
            int i = 0;
            while (i < length) {
                int i2 = i + 1;
                int i3 = i2 % length;
                int i4 = (i << 1) + iIntValue;
                boolean z = !zBooleanValue ? fArr[i4] > fFloatValue : fArr[i4] < fFloatValue;
                if (z) {
                    int i5 = i << 1;
                    arrayList.add(Float.valueOf(fArr[i5]));
                    arrayList.add(Float.valueOf(fArr[i5 + 1]));
                }
                int i6 = (i3 << 1) + iIntValue;
                if (z != (!zBooleanValue ? fArr[i6] > fFloatValue : fArr[i6] < fFloatValue)) {
                    int i7 = i << 1;
                    int i8 = i7 + iIntValue;
                    int i9 = i3 << 1;
                    float f5 = (fFloatValue - fArr[i8]) / (fArr[i9 + iIntValue] - fArr[i8]);
                    arrayList.add(Float.valueOf(((fArr[i9] - fArr[i7]) * f5) + fArr[i7]));
                    int i10 = i7 + 1;
                    arrayList.add(Float.valueOf(((fArr[i9 + 1] - fArr[i10]) * f5) + fArr[i10]));
                }
                i = i2;
            }
            fArr = ql2.v1(arrayList);
            if (fArr.length == 0) {
                break;
            }
        }
        return fArr;
    }

    public static /* synthetic */ void O0(float f, int i, hod hodVar) {
        N0(f, i, dbg.f0(0.25f, i, -14018744), hodVar);
    }

    public static final void P(float f, int i, hod hodVar) {
        byte b2;
        byte b3;
        hod hodVar2;
        float fMax = Math.max(k2g.I(f, 1.5f, 0.25f, 0.9f), k2g.I(f, 4.6f, 0.25f, 0.8f));
        float fV = k2g.V(f, 15, 4) * fMax;
        hodVar.r();
        hodVar.y(0.0f, 0.8f * fV);
        O0(45.0f, -9749860, hodVar);
        hod.i(hodVar, -12740018, -15001824, 1.4f, null, new f22((byte) 11), 24);
        hod.i(hodVar, -1011668, -15001824, 1.2f, null, new f22((byte) 15), 24);
        hod.x(hodVar, dbg.f0(0.5f, -9749860, -15001824), 1.4f, 0.0f, null, new f22((byte) 16), 12);
        hodVar.m();
        M0(45.0f, -921882, hodVar);
        float fV2 = ((fV * 1.4f) + (k2g.V(f, 6, 4) * 0.5f)) - (1.4f * fMax);
        hodVar.r();
        float fH = k2g.H(f);
        hodVar.n(b3.b(fH, 2.3f, 1.0f, (-5.0f) * fMax), 50.0f, 71.0f);
        hodVar.y(fH * 0.9f * 1.0f, fV2);
        K0(hodVar, 45.0f, -921882, -1.0f, false, 8);
        byte b4 = 14;
        hod.i(hodVar, -11751350, -15001824, 2.0f, null, new e22(fV, b4), 24);
        hod.x(hodVar, dbg.f0(0.45f, -11751350, -15001824), 1.2f, 0.0f, null, new f22((byte) 18), 12);
        hod.x(hodVar, -4656992, 1.4f, 0.7f, null, new f22((byte) 19), 8);
        hod.g(hodVar, -12963760, 0.3f, null, new f22((byte) 20), 4);
        byte b5 = 11;
        u6e.t0(hodVar, 48.0f, 9.5f, 3.5f, i, f, 0.0f, 224);
        F0(40.0f - (1.2f * fMax), 9.5f, f, 7.0f, 1.6f, -0.8f, i, -13669836, hodVar);
        hod.x(hodVar, dbg.f0(0.4f, -921882, -10868176), 1.2f, 0.0f, null, new f22((byte) 21), 12);
        float f2 = fMax * 3.2f;
        if (i == 3) {
            b2 = 12;
            b3 = 13;
            hodVar2 = hodVar;
            hod.i(hodVar2, -10874848, -2613190, 1.8f, null, new f22((byte) 22), 24);
        } else if (i == 4) {
            b2 = 12;
            b3 = 13;
            hodVar2 = hodVar;
            hod.x(hodVar2, -2613190, 2.4f, 0.0f, null, new f22(b2), 12);
        } else if (i == 7 || i == 8) {
            b2 = 12;
            b3 = 13;
            hodVar2 = hodVar;
            hod.x(hodVar2, -2613190, 2.4f, 0.0f, null, new f22((byte) 23), 12);
        } else {
            e22 e22Var = new e22(f2, (byte) 9);
            b3 = 13;
            b2 = 12;
            hodVar2 = hodVar;
            hod.i(hodVar2, -10874848, -2613190, 2.0f, null, e22Var, 24);
            hod.g(hodVar2, -1, 0.0f, null, new f22(b3), 6);
            hod.x(hodVar2, -2613190, 1.4f, 0.0f, null, new f22(b4), 12);
        }
        L0(hodVar2, 45.0f, 26.0f, i, f);
        hodVar2.m();
        float fS = k2g.S(f, 2.7f, 3.7f);
        float fB = B(fS);
        float f3 = 80.0f - (40.0f * fB);
        hodVar2.r();
        hodVar2.n((fB * 50.0f) - 14.0f, 84.0f, f3);
        hodVar2.s((float) Math.cos((k2g.z(fS) * 6.2831855f * 2.0f) + k2g.L(f, 1, 4)), 1.0f, 84.0f, f3);
        hod.i(hodVar2, -1, -15001824, 1.4f, null, new e22(hodVar2, f3, (byte) 10), 24);
        hod.g(hodVar, -2613190, 0.0f, null, new e22(f3, b5), 6);
        hodVar.m();
        float fI = k2g.I(f, 2.7f, 0.12f, 0.3f);
        hod.i(hodVar, -9749860, -15001824, 1.6f, null, new e22(hodVar, fI, b2), 24);
        hod.i(hodVar, -921882, -15001824, 1.4f, null, new e22(hodVar, fI, b3), 24);
    }

    public static final mx6 P0(vs9 vs9Var, ArrayList arrayList) {
        List listP = bn1.P(vs9Var != null ? new n9d(vs9Var.a, vs9Var.b, vs9Var.d, vs9Var.c, vs9Var.e, vs9Var.g, vs9Var.h, vs9Var.i, vs9Var.j, Integer.valueOf(vs9Var.f)) : null);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (!e77.i(((n9d) obj).a, vs9Var != null ? vs9Var.a : null)) {
                arrayList2.add(obj);
            }
        }
        return ayc.h0(ql2.f1(listP, arrayList2));
    }

    public static final void Q(god godVar, float[] fArr, float f) {
        int length = fArr.length / 2;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            int i3 = i << 1;
            float f2 = fArr[i3];
            float f3 = fArr[i3 + 1];
            int i4 = (((i + length) - 1) % length) << 1;
            float f4 = f2 - fArr[i4];
            float f5 = f3 - fArr[i4 + 1];
            int i5 = (i2 % length) << 1;
            float f6 = fArr[i5] - f2;
            float f7 = fArr[i5 + 1] - f3;
            float fSqrt = (float) Math.sqrt((f5 * f5) + (f4 * f4));
            if (fSqrt < 0.001f) {
                fSqrt = 0.001f;
            }
            float fSqrt2 = (float) Math.sqrt((f7 * f7) + (f6 * f6));
            float f8 = fSqrt2 >= 0.001f ? fSqrt2 : 0.001f;
            float fMin = Math.min(f, fSqrt / 2.0f);
            float fMin2 = Math.min(f, f8 / 2.0f);
            if (i == 0) {
                godVar.e(b3.B(f4, fSqrt, fMin, f2), b3.B(f5, fSqrt, fMin, f3));
            } else {
                godVar.d(b3.B(f4, fSqrt, fMin, f2), b3.B(f5, fSqrt, fMin, f3));
            }
            godVar.h(f2, f3, ((f6 / f8) * fMin2) + f2, ((f7 / f8) * fMin2) + f3);
            i = i2;
        }
        godVar.m();
    }

    public static final c4h Q0(so2 so2Var) {
        return new c4h(4, ual.c(so2Var.b, so2Var.c), so2Var.a);
    }

    public static final int R(long j, long j2) {
        boolean zL0 = l0(j);
        if (zL0 != l0(j2)) {
            return zL0 ? -1 : 1;
        }
        int iSignum = (int) Math.signum(d0(j) - d0(j2));
        if (Math.min(d0(j), d0(j2)) < 0.0f || k0(j) == k0(j2)) {
            return iSignum;
        }
        return k0(j) ? -1 : 1;
    }

    public static final void R0(float f, int i, hod hodVar) {
        float f2;
        float f3;
        boolean z = hodVar.a.e;
        int i2 = z ? -1 : -12962744;
        hodVar.r();
        hodVar.n(k2g.V(f, 0, 6) * 3.0f, 4.0f, 4.0f);
        float f4 = z ? 0.55f : 0.4f;
        int i3 = i2;
        hod.x(hodVar, i3, 0.7f, f4, null, new a22((byte) 13), 8);
        hodVar.m();
        float fZ = k2g.z(k2g.S(f, 3.3f, 4.0f)) - k2g.z(k2g.S(f, 4.7f, 5.5f));
        float fV = (k2g.V(f, 3, 4) * 1.6f * fZ) + 85.0f;
        float f5 = (fZ * 30.0f) - 6.0f;
        hod.x(hodVar, i3, 0.6f, 0.7f, null, new n30(fV, f5, (byte) 18), 8);
        byte b2 = 19;
        hod.x(hodVar, i3, 0.7f, 0.0f, null, new p30(f, fV, f5, b2), 12);
        hod.g(hodVar, i3, 0.0f, null, new n30(fV, f5, b2), 6);
        O0(46.0f, -14333528, hodVar);
        hod.i(hodVar, -2741709, -15001824, 1.6f, null, new a22((byte) 14), 24);
        hod.x(hodVar, -12972524, 0.8f, 0.75f, null, new a22((byte) 15), 8);
        hod.i(hodVar, -2741709, -15001824, 1.4f, null, new a22(hodVar, (byte) 16), 24);
        float fI = k2g.I(f, 2.5f, 0.1f, 0.9f);
        hodVar.r();
        hodVar.n((1.0f - fI) * k2g.U(f, 0.25f, 1) * 3.0f, 50.0f, 72.0f);
        hodVar.y(0.0f, (-1.2f) * fI);
        K0(hodVar, 46.0f, -2741709, 0.0f, false, 4);
        int i4 = 1;
        hod.x(hodVar, -12972524, 0.8f, 0.8f, null, new a22((byte) 17), 8);
        float fU = 1.0f - (k2g.u(f) * 0.85f);
        int[] iArr = {-1, 1};
        int i5 = 0;
        while (i5 < 2) {
            int i6 = iArr[i5];
            float f6 = (i6 * 11.5f) + 50.0f;
            byte b3 = 5;
            if (i == i4 || i == 9) {
                f2 = 0.38f;
            } else if (i == 2 && i6 == i4) {
                f2 = 0.2f;
            } else if (i == 4) {
                f2 = 0.45f;
            } else if (i == 5) {
                f2 = 0.6f;
            } else {
                f2 = i == 8 ? 0.7f : 1.0f;
            }
            float f7 = (0.13f * fI) + (i == 3 ? 1.14f : 1.0f);
            if (i != 7) {
                f3 = i != 8 ? 0.0f : 14.0f;
            } else {
                f3 = -10.0f;
            }
            hodVar.r();
            hodVar.n((-i6) * f3, f6, 45.5f);
            hodVar.s(f7, (((1.0f - f2) * fI) + f2) * f7 * fU, f6, 49.5f);
            hod.i(hodVar, -1, -15001824, 2.8f, null, new ss(i6, b3), 24);
            hodVar.m();
            i5++;
            i4 = 1;
        }
        L0(hodVar, 46.0f, 26.0f, i, f);
        hodVar.m();
        hod.x(hodVar, i3, 1.3f, fI * 0.95f, null, new n30(fI, f, (byte) 20), 8);
    }

    public static final boolean S(b1d b1dVar, float f, float f2) {
        float f3 = b1dVar.a;
        if (f > b1dVar.c || f3 > f) {
            return false;
        }
        return f2 <= b1dVar.d && b1dVar.b <= f2;
    }

    public static final x44 S0(x44 x44Var, z9h z9hVar, gt5 gt5Var) {
        x44Var.getClass();
        z9hVar.getClass();
        tdb tdbVar = x44Var.d;
        return x44.a(x44Var, false, null, null, tdbVar.i(z9hVar, gt5Var.j(jk8.R(z9hVar, tdbVar))), null, null, null, null, null, null, null, null, false, null, null, false, null, null, false, null, null, false, false, 0, false, null, 67108855);
    }

    public static EdgeEffect T(Context context) {
        return Build.VERSION.SDK_INT >= 31 ? zt.d(context) : new x26(context);
    }

    public static final void U(float f, int i, hod hodVar) {
        byte b2;
        float fV = k2g.V(f, 0, 6) * 16.0f;
        hodVar.r();
        hodVar.n(fV, 50.0f, 112.0f);
        float f2 = hodVar.a.e ? 0.5f : 0.6f;
        int i2 = 1;
        int i3 = 3;
        ht0 ht0VarJ = hodVar.j(50.0f, 112.0f, 50.0f, -10.0f, Float.valueOf(0.0f), Integer.valueOf(dbg.B(-3408, 0.0f)), Float.valueOf(0.4f), Integer.valueOf(dbg.B(-3408, 0.7f)), Float.valueOf(1.0f), Integer.valueOf(dbg.B(-3408, 0.15f)));
        god godVar = new god(hodVar);
        godVar.e(46.0f, 112.0f);
        godVar.d(24.0f, -10.0f);
        b3.u(godVar, 76.0f, -10.0f, 54.0f, 112.0f);
        hodVar.b.add(new du0(godVar.c(), -3408, 0.0f, f2, ht0VarJ));
        hodVar.m();
        float fMax = Math.max(k2g.I(f, 2.5f, 0.04f, 0.14f), k2g.I(f, 2.74f, 0.04f, 0.55f) * 0.85f);
        float f3 = 0.5f * fMax;
        hod.b(hodVar, 50.0f, 50.0f, 50.0f, -2693889, f3, null, 32);
        g22 g22Var = new g22((byte) 14);
        hod.x(hodVar, -2693889, 4.2f, fMax * 0.4f, null, g22Var, 8);
        hod.x(hodVar, -1, 1.5f, fMax, null, g22Var, 8);
        int i4 = 0;
        while (true) {
            b2 = 11;
            if (i4 >= i3) {
                break;
            }
            float f4 = i4;
            float f5 = f4 * 0.3f;
            float fS = k2g.S(f, 3.5f + f5, f5 + 5.4f);
            hod.g(hodVar, -15855852, B(fS) * 0.95f, null, new it0(106.0f - (116.0f * fS), ((6.5f * f4) + 17.0f) - (((float) Math.sin(fS * 3.1415927f)) * 9.0f), 3.0f - (f4 * 0.45f), k2g.U(f, f5, 11), (byte) 5), 4);
            i4++;
            i3 = 3;
        }
        float fI = k2g.I(f, 3.0f, 0.4f, 1.9f);
        float f6 = 1.5f;
        float f7 = (fI * 9.0f) + 1.5f;
        int[] iArr = {-1, 1};
        int i5 = 0;
        int i6 = 2;
        while (i5 < i6) {
            int i7 = iArr[i5];
            float fD = lra.D(fI, f6, 1.0f, k2g.U(f, i7 == i2 ? 0.3f : 0.0f, i6));
            hod.i(hodVar, -15131870, -15001824, 2.0f, null, new z02(i7, f7, fD, (byte) 4), 24);
            hod.x(hodVar, -12959924, 1.0f, 0.8f, null, new z02(i7, f7, fD, (byte) 5), 8);
            i5++;
            b2 = b2;
            i6 = i6;
            i2 = 1;
            f6 = 1.5f;
        }
        N0(47.0f, -14539474, -15395043, hodVar);
        hod.i(hodVar, -9670014, -15001824, 1.6f, null, new g22((byte) 15), 24);
        hod.g(hodVar, dbg.f0(0.2f, -9670014, -14018744), 0.0f, null, new g22((byte) 16), 6);
        hod.i(hodVar, -14539474, -15001824, 1.4f, null, new g22(hodVar), 24);
        hodVar.r();
        float fH = k2g.H(f);
        hodVar.n(b3.b(fH, 2.3f, 1.0f, 0.0f), 50.0f, 73.0f);
        hodVar.y(fH * 0.9f * 1.0f, f3);
        K0(hodVar, 47.0f, 0, 3.0f, false, 2);
        hod.i(hodVar, -14539474, -15001824, 2.0f, null, new g22((byte) 18), 24);
        hod.x(hodVar, -11906976, 1.6f, 0.9f, null, new g22((byte) 19), 8);
        hod.x(hodVar, -12959924, 1.0f, 0.8f, null, new g22((byte) 10), 8);
        hod.x(hodVar, -2693889, 1.5f, fMax * 0.95f, null, new g22(b2), 8);
        z0(47.5f, f, 10.5f, i, dbg.f0(fMax, -1, -2693889), hodVar);
        u6e.d0(50.0f, 63.5f, 3.8f, f, i, -15001824, hodVar);
        L0(hodVar, 47.0f, 26.0f, i, f);
        hodVar.m();
        hod.x(hodVar, -2693889, 1.4f, fMax * 0.8f, null, new g22((byte) 12), 8);
    }

    public static final void V(float f, int i, hod hodVar) {
        byte b2;
        Float fValueOf = Float.valueOf(1.0f);
        float fR = k2g.R(f, 4.25f, 4.55f) + (1.0f - k2g.z(k2g.S(f, 3.4f, 3.62f)));
        Float fValueOf2 = Float.valueOf(0.0f);
        float f2 = fR < 0.0f ? 0.0f : fR;
        float fI = k2g.I(f, 4.4f, 0.15f, 0.5f);
        byte b3 = 4;
        float f3 = fI * 0.5f;
        float f4 = (24.0f * f2) + 74.0f;
        float f5 = 104.0f - (98.0f * f2);
        hod.x(hodVar, -54726, (b3.d(f, 0.15f, 0.85f, 6, 4) + f3) * 7.0f, (f2 > 1.0f ? 1.0f : f2) * 0.35f, null, new c22(f4, f5, (byte) 12), 8);
        hod.x(hodVar, -54726, 3.6f, (f2 > 1.0f ? 1.0f : f2) * 0.95f, null, new n30(f4, f5, (byte) 16), 8);
        hod.x(hodVar, -6422, 1.4f, f2 > 1.0f ? 1.0f : f2, null, new n30(f4, f5, (byte) 17), 8);
        int i2 = -15395300;
        N0(46.0f, -15395300, -16053232, hodVar);
        hod.i(hodVar, -10854548, -15001824, 1.4f, null, new a22(hodVar, (byte) 2), 24);
        int i3 = 0;
        while (true) {
            b2 = 3;
            if (i3 >= 3) {
                break;
            }
            float f6 = i3;
            hod.q(hodVar, (f6 * 5.5f) + 42.5f, 85.0f, 4.0f, 2.6f, 0.6f, new int[]{-46518, -11870086, -11884289}[i3], (((k2g.U(f, f6 / 3.0f, 3) * 0.5f) + 0.5f) * 0.65f) + 0.35f, null, 128);
            i3++;
            b3 = b3;
            i2 = i2;
        }
        int i4 = i2;
        byte b4 = b3;
        hod.x(hodVar, -3551528, 0.8f, 0.0f, null, new a22(b2), 12);
        float fV = k2g.V(f, 2, b4) * (-0.9f);
        hodVar.r();
        float fH = k2g.H(f);
        hodVar.n(b3.b(fH, 2.3f, 0.78f, 0.0f), 50.0f, 74.0f);
        hodVar.y(fH * 0.9f * 0.78f, fV);
        a22 a22Var = new a22(b4);
        Float fValueOf3 = Float.valueOf(0.5f);
        Integer numValueOf = Integer.valueOf(i4);
        byte b5 = 6;
        Number[] numberArr = new Number[6];
        byte b6 = 0;
        numberArr[0] = fValueOf2;
        byte b7 = 1;
        numberArr[1] = -12960438;
        numberArr[2] = fValueOf3;
        numberArr[3] = numValueOf;
        numberArr[b4] = fValueOf;
        numberArr[5] = -16250868;
        int i5 = b4;
        hod.i(hodVar, i4, -15001824, 2.0f, hodVar.j(30.0f, 16.0f, 70.0f, 74.0f, numberArr), a22Var, 8);
        hod.x(hodVar, -7696224, 1.6f, 0.75f, null, new a22((byte) 5), 8);
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        float f7 = (f2 * 0.4f) + f3;
        hod.x(hodVar, -54726, 1.6f, f7 > 1.0f ? 1.0f : f7, null, new a22(b5), 8);
        byte b8 = 7;
        hod.i(hodVar, -12828596, -15001824, 1.6f, null, new a22(b8), 24);
        hod.x(hodVar, i4, 3.0f, 0.0f, null, new a22((byte) 8), 12);
        hod.x(hodVar, -7696224, 1.0f, 0.6f, null, new w12((byte) 29), 8);
        float fC = k2g.C(f, 0, 6);
        int[] iArr = {-1, 1};
        int i6 = 0;
        for (int i7 = 2; i6 < i7; i7 = 2) {
            int i8 = iArr[i6];
            float f8 = i8;
            byte b9 = b5;
            float[] fArr = new float[8];
            fArr[0] = (f8 * 3.0f) + 50.0f;
            fArr[1] = 40.5f;
            fArr[i7] = (17.0f * f8) + 50.0f;
            fArr[3] = 39.0f;
            fArr[i5] = (16.0f * f8) + 50.0f;
            fArr[5] = 48.5f;
            fArr[b9] = (6.0f * f8) + 50.0f;
            fArr[7] = 49.5f;
            int i9 = i5;
            Number[] numberArr2 = new Number[i9];
            numberArr2[0] = fValueOf2;
            numberArr2[1] = -14012866;
            numberArr2[i7] = fValueOf;
            numberArr2[3] = -16448248;
            int i10 = i6;
            hod.i(hodVar, -16119280, -15001824, 1.2f, hodVar.j(50.0f, 39.0f, 50.0f, 50.0f, numberArr2), new y02(fArr, (byte) 13), 8);
            hod.x(hodVar, -1, 1.2f, (B(fC) * 0.55f) + 0.25f, null, new r30((((10.0f * fC) + 5.0f) * f8) + 50.0f, i8, b8), 8);
            hod.x(hodVar, -54726, 1.1f, i8 == 1 ? 0.75f * fI : 0.0f, null, new ss(i8, b2), 8);
            i6 = i10 + 1;
            i5 = i9;
            b5 = b9;
        }
        hod.g(hodVar, -15855852, 0.0f, null, new a22(b6), 6);
        hod.x(hodVar, -3551528, 0.8f, 0.0f, null, new a22(b7), 12);
        L0(hodVar, 46.0f, 28.0f, i, f);
        hodVar.m();
    }

    public static int W(int i, int i2, String str, boolean z) {
        while (i < i2) {
            char cCharAt = str.charAt(i);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || ('0' <= cCharAt && cCharAt < ':') || (('a' <= cCharAt && cCharAt < '{') || (('A' <= cCharAt && cCharAt < '[') || cCharAt == ':'))) == (true ^ z)) {
                return i;
            }
            i++;
        }
        return i2;
    }

    public static final void X(float f, int i, final hod hodVar) {
        mt0 mt0Var = hodVar.a;
        int iG0 = g0(mt0Var);
        int iF0 = dbg.f0(0.55f, iG0, -1);
        int iF1 = dbg.f0(0.4f, iG0, -14018744);
        int iF2 = dbg.f0(0.6f, iG0, -15459526);
        int iF3 = dbg.f0(0.12f, -1, iG0);
        hod.b(hodVar, 50.0f, 50.0f, 46.0f, iG0, 0.0f, hodVar.h(50.0f, 50.0f, 46.0f, 0.35f, iF0), 16);
        hodVar.r();
        Float fValueOf = Float.valueOf(0.0f);
        final byte b2 = 0;
        hodVar.n(k2g.C(f, 0, 6) * 360.0f, 50.0f, 48.0f);
        Integer numValueOf = Integer.valueOf(iF1);
        Float fValueOf2 = Float.valueOf(0.78f);
        Integer numValueOf2 = Integer.valueOf(iG0);
        Float fValueOf3 = Float.valueOf(1.0f);
        final byte b3 = 1;
        hod.i(hodVar, iG0, iF2, 1.1f, hodVar.l(50.0f, 48.0f, 48.0f, fValueOf, numValueOf, fValueOf2, numValueOf2, fValueOf3, Integer.valueOf(iF0)), new b32((byte) 9), 8);
        hodVar.m();
        hodVar.r();
        hodVar.n(k2g.V(f, 0, 6) * 1.2f, 50.0f, 100.0f);
        dbg.C(50.0f, -14276556, hodVar);
        final float[][] fArr = {y0(-1), y0(1)};
        hod.g(hodVar, -13656983, 0.0f, null, new gt5() { // from class: c32
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b4 = b2;
                woi woiVar = woi.a;
                int i2 = 0;
                float[][] fArr2 = fArr;
                god godVar = (god) obj;
                switch (b4) {
                    case 0:
                        godVar.getClass();
                        while (i2 < 2) {
                            hz1.s0(godVar, fArr2[i2]);
                            i2++;
                        }
                        break;
                    case 1:
                        godVar.getClass();
                        for (int i3 = 0; i3 < 2; i3++) {
                            float[] fArr3 = fArr2[i3];
                            for (int i4 = 0; i4 < 5; i4++) {
                                for (int i5 = 0; i5 < 16; i5++) {
                                    if ((i4 + i5) % 2 != 1) {
                                        float f2 = (i5 * 6.2f) + 1.0f;
                                        float f3 = (i4 * 6.2f) + 76.0f;
                                        hz1.s0(godVar, hz1.O(f2, f3, f2 + 6.2f, 6.2f + f3, fArr3));
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        godVar.getClass();
                        while (i2 < 2) {
                            hz1.s0(godVar, fArr2[i2]);
                            i2++;
                        }
                        break;
                }
                return woiVar;
            }
        }, 6);
        hod.g(hodVar, -15263714, 0.0f, null, new gt5() { // from class: c32
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b4 = b3;
                woi woiVar = woi.a;
                int i2 = 0;
                float[][] fArr2 = fArr;
                god godVar = (god) obj;
                switch (b4) {
                    case 0:
                        godVar.getClass();
                        while (i2 < 2) {
                            hz1.s0(godVar, fArr2[i2]);
                            i2++;
                        }
                        break;
                    case 1:
                        godVar.getClass();
                        for (int i3 = 0; i3 < 2; i3++) {
                            float[] fArr3 = fArr2[i3];
                            for (int i4 = 0; i4 < 5; i4++) {
                                for (int i5 = 0; i5 < 16; i5++) {
                                    if ((i4 + i5) % 2 != 1) {
                                        float f2 = (i5 * 6.2f) + 1.0f;
                                        float f3 = (i4 * 6.2f) + 76.0f;
                                        hz1.s0(godVar, hz1.O(f2, f3, f2 + 6.2f, 6.2f + f3, fArr3));
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        godVar.getClass();
                        while (i2 < 2) {
                            hz1.s0(godVar, fArr2[i2]);
                            i2++;
                        }
                        break;
                }
                return woiVar;
            }
        }, 6);
        final byte b4 = 2;
        hod.x(hodVar, -15848930, 1.5f, 0.0f, null, new gt5() { // from class: c32
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b5 = b4;
                woi woiVar = woi.a;
                int i2 = 0;
                float[][] fArr2 = fArr;
                god godVar = (god) obj;
                switch (b5) {
                    case 0:
                        godVar.getClass();
                        while (i2 < 2) {
                            hz1.s0(godVar, fArr2[i2]);
                            i2++;
                        }
                        break;
                    case 1:
                        godVar.getClass();
                        for (int i3 = 0; i3 < 2; i3++) {
                            float[] fArr3 = fArr2[i3];
                            for (int i4 = 0; i4 < 5; i4++) {
                                for (int i5 = 0; i5 < 16; i5++) {
                                    if ((i4 + i5) % 2 != 1) {
                                        float f2 = (i5 * 6.2f) + 1.0f;
                                        float f3 = (i4 * 6.2f) + 76.0f;
                                        hz1.s0(godVar, hz1.O(f2, f3, f2 + 6.2f, 6.2f + f3, fArr3));
                                    }
                                }
                            }
                        }
                        break;
                    default:
                        godVar.getClass();
                        while (i2 < 2) {
                            hz1.s0(godVar, fArr2[i2]);
                            i2++;
                        }
                        break;
                }
                return woiVar;
            }
        }, 12);
        hod.g(hodVar, dbg.I(-10609627), 0.0f, null, new b32((byte) 10), 6);
        dbg.H(hodVar, 50.0f);
        int iF4 = dbg.f0(0.62f, mt0Var.b, -6674894);
        byte b5 = 12;
        hod.g(hodVar, iF4, 0.0f, null, new b32(b5), 6);
        dbg.F(hodVar, 50.0f, i, f, -4705730, -12972008, false, false, null, 480);
        float fU = k2g.U(f, 0.2f, 2) * 1.2f;
        byte b6 = 20;
        N(42.0f, 0.88f, -10609627, 96, hodVar, new float[]{21.0f, 55.0f, 13.0f, 43.0f + fU, 20.0f, 38.0f, 13.0f, 25.0f - fU, 26.0f, 25.0f, 24.0f, 12.0f + fU, 36.0f, 19.0f, 42.0f, 8.0f - fU, 50.0f, 17.0f, 60.0f, 8.0f + fU, 64.0f, 19.0f, 76.0f, 13.0f - fU, 74.0f, 26.0f, 87.0f, 27.0f + fU, 79.0f, 39.0f, 87.0f, 45.0f - fU, 79.0f, 55.0f, 76.0f, 45.0f, 73.0f, 35.0f, 66.0f, 32.5f, 59.0f, 34.0f, 56.5f, 45.0f, 53.0f, 37.0f, 47.5f, 47.0f, 44.0f, 38.0f, 38.0f, 46.0f, 34.0f, 38.0f, 28.0f, 49.0f, 26.0f, 42.0f});
        dbg.Z(50.0f, 44.0f, 29.0f, 214.0f, 300.0f, 0.95f, -4700097, 5, hodVar);
        float[] fArr2 = {-1.0f, 1.0f};
        final ArrayList arrayList = new ArrayList(2);
        for (int i2 = 0; i2 < 2; i2++) {
            float f2 = fArr2[i2];
            arrayList.add(new iji(Float.valueOf((24.6f * f2) + 50.0f), Float.valueOf(59.0f), Float.valueOf(k2g.U(f, (f2 * 0.1f) + 0.25f, 2) * 13.0f)));
        }
        hod.i(hodVar, -1812, -10864070, 0.7f, null, new gt5() { // from class: d32
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b7 = b2;
                woi woiVar = woi.a;
                int i3 = 0;
                hod hodVar2 = hodVar;
                ArrayList arrayList2 = arrayList;
                switch (b7) {
                    case 0:
                        god godVar = (god) obj;
                        godVar.getClass();
                        int size = arrayList2.size();
                        while (i3 < size) {
                            Object obj2 = arrayList2.get(i3);
                            i3++;
                            iji ijiVar = (iji) obj2;
                            float fFloatValue = ((Number) ijiVar.q).floatValue();
                            float fFloatValue2 = ((Number) ijiVar.t).floatValue();
                            float fFloatValue3 = ((Number) ijiVar.u).floatValue();
                            hodVar2.r();
                            hodVar2.n(fFloatValue3, fFloatValue, fFloatValue2);
                            hod.o(godVar, fFloatValue - 2.3f, fFloatValue2 + 1.6f, 4.6f, 8.4f, 0.6f);
                            hodVar2.m();
                        }
                        break;
                    default:
                        god godVar2 = (god) obj;
                        godVar2.getClass();
                        int size2 = arrayList2.size();
                        while (i3 < size2) {
                            Object obj3 = arrayList2.get(i3);
                            i3++;
                            iji ijiVar2 = (iji) obj3;
                            float fFloatValue4 = ((Number) ijiVar2.q).floatValue();
                            float fFloatValue5 = ((Number) ijiVar2.t).floatValue();
                            float fFloatValue6 = ((Number) ijiVar2.u).floatValue();
                            hodVar2.r();
                            hodVar2.n(fFloatValue6, fFloatValue4, fFloatValue5);
                            godVar2.f(fFloatValue4, fFloatValue5 + 4.4f, 1.5f, 1.5f);
                            hodVar2.m();
                        }
                        break;
                }
                return woiVar;
            }
        }, 24);
        final byte b7 = 1;
        hod.g(hodVar, -2080705, 0.0f, null, new gt5() { // from class: d32
            @Override // defpackage.gt5
            public final Object j(Object obj) {
                byte b8 = b7;
                woi woiVar = woi.a;
                int i3 = 0;
                hod hodVar2 = hodVar;
                ArrayList arrayList2 = arrayList;
                switch (b8) {
                    case 0:
                        god godVar = (god) obj;
                        godVar.getClass();
                        int size = arrayList2.size();
                        while (i3 < size) {
                            Object obj2 = arrayList2.get(i3);
                            i3++;
                            iji ijiVar = (iji) obj2;
                            float fFloatValue = ((Number) ijiVar.q).floatValue();
                            float fFloatValue2 = ((Number) ijiVar.t).floatValue();
                            float fFloatValue3 = ((Number) ijiVar.u).floatValue();
                            hodVar2.r();
                            hodVar2.n(fFloatValue3, fFloatValue, fFloatValue2);
                            hod.o(godVar, fFloatValue - 2.3f, fFloatValue2 + 1.6f, 4.6f, 8.4f, 0.6f);
                            hodVar2.m();
                        }
                        break;
                    default:
                        god godVar2 = (god) obj;
                        godVar2.getClass();
                        int size2 = arrayList2.size();
                        while (i3 < size2) {
                            Object obj3 = arrayList2.get(i3);
                            i3++;
                            iji ijiVar2 = (iji) obj3;
                            float fFloatValue4 = ((Number) ijiVar2.q).floatValue();
                            float fFloatValue5 = ((Number) ijiVar2.t).floatValue();
                            float fFloatValue6 = ((Number) ijiVar2.u).floatValue();
                            hodVar2.r();
                            hodVar2.n(fFloatValue6, fFloatValue4, fFloatValue5);
                            godVar2.f(fFloatValue4, fFloatValue5 + 4.4f, 1.5f, 1.5f);
                            hodVar2.m();
                        }
                        break;
                }
                return woiVar;
            }
        }, 6);
        hodVar.m();
        float fV = (k2g.V(f, 2, 4) * 0.14f) + 1.0f;
        float fU2 = k2g.U(f, 0.3f, 2) * 8.0f;
        hod.i(hodVar, iG0, iF2, 1.3f, hodVar.j(6.0f, 30.0f, 30.0f, 92.0f, fValueOf, Integer.valueOf(iF0), Float.valueOf(0.45f), Integer.valueOf(iG0), fValueOf3, Integer.valueOf(iF1)), new r22(fU2, fV, b5), 8);
        float fC = k2g.C(f, 2, 4);
        float f3 = (fC * 100.0f) + 118.0f;
        double d2 = f3 * 0.017453292f;
        hod.x(hodVar, iF3, 1.5f, ((float) Math.sin(fC * 3.1415927f)) * 0.9f, null, new z12(new float[]{(((float) Math.cos(d2)) * 44.5f) + 53.0f, (((float) Math.sin(d2)) * 44.5f) + 52.0f}, f3, (byte) 6), 8);
        double d3 = (fU2 + 234.0f) * 0.017453292f;
        hod.g(hodVar, iF3, 0.0f, null, new y02(new float[]{(((float) Math.cos(d3)) * 44.0f) + 53.0f, (((float) Math.sin(d3)) * 44.0f) + 52.0f}, b6), 6);
        u6e.c0(hodVar, 50.0f, 26.0f, i, f);
    }

    public static final so2 Y(c4h c4hVar) {
        String str = c4hVar.a.t;
        long j = c4hVar.b;
        return new so2(h5h.g(j), h5h.f(j), str);
    }

    public static final void Z(hod hodVar, float f, float f2, int i) {
        hod.i(hodVar, i, -15001824, 1.6f, null, new n30(hodVar, f, f2), 24);
        hod.x(hodVar, dbg.f0(0.5f, i, -15001824), 1.0f, 0.0f, null, new n30(f, f2, (byte) 28), 12);
    }

    public static final void a(sr9 sr9Var, fje fjeVar, xy1 xy1Var, zy1 zy1Var, cz2 cz2Var, uu5 uu5Var, int i) {
        zy1 zy1Var2;
        int i2;
        zy1 zy1Var3;
        uu5Var.k0(1359693790);
        int i3 = i | (uu5Var.g(sr9Var) ? 4 : 2) | (uu5Var.g(fjeVar) ? 32 : 16) | (uu5Var.g(xy1Var) ? 256 : 128) | 25600;
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                i2 = i3 & (-7169);
                zy1Var3 = new zy1();
            } else {
                uu5Var.b0();
                i2 = i3 & (-7169);
                zy1Var3 = zy1Var;
            }
            uu5Var.s();
            long j = xy1Var.a;
            long j2 = xy1Var.b;
            zy1Var3.getClass();
            uu5Var.i0(-1763481333);
            uu5Var.i0(167726411);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tl8.B(new cf4(0.0f));
                uu5Var.t0(objT);
            }
            uu5Var.r(false);
            uu5Var.r(false);
            gjg.a(sr9Var, fjeVar, j, j2, 0.0f, ((cf4) ((e4a) objT).getValue()).q, null, ul8.N(-97109725, new gm(cz2Var, (byte) 7), uu5Var), uu5Var, (i2 & 14) | 12582912 | (i2 & 112) | 1572864, 16);
            zy1Var2 = zy1Var3;
        } else {
            uu5Var.b0();
            zy1Var2 = zy1Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0((Object) sr9Var, (Object) fjeVar, (Object) xy1Var, (Object) zy1Var2, (Object) cz2Var, i, (byte) 1);
        }
    }

    public static final String a0(long j) {
        long j2 = j / 1000;
        long j3 = j2 / 3600;
        long j4 = (j2 % 3600) / 60;
        long j5 = j2 % 60;
        if (j3 <= 0) {
            return j4 + ":" + xcg.d1(2, String.valueOf(j5));
        }
        return j3 + ":" + xcg.d1(2, String.valueOf(j4)) + ":" + xcg.d1(2, String.valueOf(j5));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:37:0x006d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0087  */
    /* JADX WARN: Code duplicated, block: B:50:0x0098  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:60:? A[RETURN, SYNTHETIC] */
    public static final void b(ze zeVar, et5 et5Var, et5 et5Var2, boolean z, sr9 sr9Var, uu5 uu5Var, int i, int i2) {
        Object obj;
        Object obj2;
        sr9 sr9Var2;
        int i3;
        byte b2;
        byte b3;
        boolean z2;
        f0d f0dVarW;
        sr9 sr9Var3;
        boolean z3;
        Object objT;
        jy1 jy1Var;
        Object objT2;
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-2024842180);
        int i4 = (uu5Var.i(zeVar) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            obj = et5Var;
            i4 |= uu5Var.i(obj) ? 32 : 16;
        } else {
            obj = et5Var;
        }
        if ((i & 384) == 0) {
            obj2 = et5Var2;
            i4 |= uu5Var.i(obj2) ? 256 : 128;
        } else {
            obj2 = et5Var2;
        }
        int i5 = i2 & 16;
        if (i5 == 0) {
            if ((i & 24576) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var.g(sr9Var2) ? 16384 : 8192;
            }
            i3 = i4;
            b2 = 0;
            b3 = 1;
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i3 & 1, z2)) {
                if (i5 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var2;
                }
                if (zeVar != null || ze.c(zeVar)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                tji tjiVarO0 = ayc.o0(300, 0, null, 6);
                objT = uu5Var.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = new v52(b2);
                    uu5Var.t0(objT);
                }
                wr4 wr4VarN = qr4.n(tjiVarO0, (gt5) objT);
                tji tjiVarO1 = ayc.o0(300, 0, null, 6);
                objT2 = uu5Var.T();
                if (objT2 == jy1Var) {
                    objT2 = new v52(b3);
                    uu5Var.t0(objT2);
                }
                sr9 sr9Var4 = sr9Var3;
                ul8.d(z3, sr9Var4, wr4VarN, qr4.q(tjiVarO1, (gt5) objT2), null, ul8.N(-1403530988, new w52((Object) zeVar, obj, obj2, z, (byte) 0), uu5Var), uu5Var, ((i3 >> 9) & 112) | 196608, 16);
                sr9Var2 = sr9Var4;
            } else {
                uu5Var.b0();
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new x52(zeVar, et5Var, et5Var2, z, sr9Var2, i, i2);
            }
        }
        i4 |= 24576;
        sr9Var2 = sr9Var;
        i3 = i4;
        b2 = 0;
        b3 = 1;
        if ((i3 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var.Y(i3 & 1, z2)) {
            if (i5 != 0) {
                sr9Var3 = pr9.q;
            } else {
                sr9Var3 = sr9Var2;
            }
            if (zeVar != null) {
                z3 = false;
            } else {
                z3 = false;
            }
            tji tjiVarO2 = ayc.o0(300, 0, null, 6);
            objT = uu5Var.T();
            jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new v52(b2);
                uu5Var.t0(objT);
            }
            wr4 wr4VarN2 = qr4.n(tjiVarO2, (gt5) objT);
            tji tjiVarO3 = ayc.o0(300, 0, null, 6);
            objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new v52(b3);
                uu5Var.t0(objT2);
            }
            sr9 sr9Var5 = sr9Var3;
            ul8.d(z3, sr9Var5, wr4VarN2, qr4.q(tjiVarO3, (gt5) objT2), null, ul8.N(-1403530988, new w52((Object) zeVar, obj, obj2, z, (byte) 0), uu5Var), uu5Var, ((i3 >> 9) & 112) | 196608, 16);
            sr9Var2 = sr9Var5;
        } else {
            uu5Var.b0();
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x52(zeVar, et5Var, et5Var2, z, sr9Var2, i, i2);
        }
    }

    public static final jw6 b0() {
        jw6 jw6Var = c;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Delete", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(6.0f, 19.0f);
        q6bVarI.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarI.g(8.0f);
        q6bVarI.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVarI.n(7.0f);
        q6bVarI.f(6.0f);
        q6bVarI.o(12.0f);
        q6bVarI.c();
        q6bVarI.j(19.0f, 4.0f);
        q6bVarI.g(-3.5f);
        q6bVarI.i(-1.0f, -1.0f);
        q6bVarI.g(-5.0f);
        q6bVarI.i(-1.0f, 1.0f);
        q6bVarI.f(5.0f);
        q6bVarI.o(2.0f);
        q6bVarI.g(14.0f);
        q6bVarI.n(4.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        c = jw6VarB;
        return jw6VarB;
    }

    public static final void c(ze zeVar, et5 et5Var, et5 et5Var2, boolean z, uu5 uu5Var, int i) {
        za7 za7Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1082456512);
        int i2 = i | (uu5Var2.i(zeVar) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | (uu5Var2.i(et5Var2) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024);
        byte b2 = 0;
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                gu3 gu3Var = gu3.a;
                d4b d4bVar = new d4b(gu3.A());
                uu5Var2.t0(d4bVar);
                objT = d4bVar;
            }
            d4b d4bVar2 = (d4b) objT;
            Object objT2 = uu5Var2.T();
            ja3 ja3Var = null;
            if (objT2 == jy1Var) {
                objT2 = new z52(d4bVar2, ja3Var, b2);
                uu5Var2.t0(objT2);
            }
            jn4.h((ut5) objT2, uu5Var2, woi.a);
            long jH = d4bVar2.h();
            long j = zeVar.h;
            long j2 = zeVar.g;
            long j3 = j - j2;
            float fT = j3 <= 0 ? 1.0f : zsk.t((jH - j2) / j3, 0.0f, 1.0f);
            String strP = zeVar.d;
            long jH2 = d4bVar2.h() - j2;
            long jH3 = zeVar.h - d4bVar2.h();
            long j4 = jH3 < 0 ? 0L : jH3;
            zz zzVarB = b00.b(fT, ayc.o0(500, 0, null, 6), "checkInProgress", null, uu5Var2, 3120, 20);
            Integer num = zeVar.k;
            Integer num2 = zeVar.l;
            if (zeVar.b() && num != null && num2 != null) {
                String strX = lt4.x(num.intValue(), num2.intValue());
                if (!xcg.K0(strP, strX, true)) {
                    strP = lra.p(strX, " · ", strP);
                }
            }
            wh9 wh9Var = e77.i(zeVar.c, "movie") ? wh9.t : wh9.u;
            String str = zeVar.d() ? zeVar.b : zeVar.j;
            String strP2 = e77.P(wh9Var, zeVar.m, zeVar.f, str, uu5Var, 0);
            String strR = e77.R(wh9Var, zeVar.m, zeVar.e, str, uu5Var, 0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarQ = ayc.q(ttf.h(b3.h(12.0f, 12.0f, 12.0f, 12.0f, leg.G0(ttf.f(pr9Var, 1.0f), 16.0f, 8.0f)), 88.0f), false, null, null, et5Var, 15);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarQ);
            u03.d.getClass();
            uu5Var.m0();
            boolean z2 = uu5Var.T;
            za7 za7Var2 = ci7.l0;
            if (z2) {
                uu5Var.l(za7Var2);
            } else {
                uu5Var.w0();
            }
            e00 e00Var = akd.y;
            tl8.P(e00Var, uu5Var, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            String str2 = strP2 == null ? strR : strP2;
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            jy1 jy1Var2 = s73.a;
            qgl.a(str2, null, sr9VarD, jy1Var2, uu5Var, 1573296, 1976);
            tn1.a(0, uu5Var, v76.w(ttf.d(pr9Var, 1.0f), wl2.c(0.85f, akd.n(uu5Var).H), qt.e));
            sr9 sr9VarF1 = leg.F0(ttf.d(pr9Var, 1.0f), 12.0f);
            qg1 qg1Var = xe8.E;
            ce0 ce0Var = jn4.a;
            xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var, 48);
            String str3 = strP;
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, sr9VarF1);
            uu5Var.m0();
            if (uu5Var.T) {
                za7Var = za7Var2;
                uu5Var.l(za7Var);
            } else {
                za7Var = za7Var2;
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            za7 za7Var3 = za7Var;
            qgl.a(strR, null, b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.q(pr9Var, 44.0f, 64.0f)), jy1Var2, uu5Var, 1572912, 1976);
            ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(4.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var3);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            byte b3 = 1;
            xhd xhdVarA2 = uhd.a(new ee0(6.0f, true, new ds()), qg1Var, uu5Var, 54);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF4 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var3);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF4);
            t(0, uu5Var);
            r4h.b(ual.d0(R.string.profile_now_watching, uu5Var), null, ((hc2) uu5Var.k(p6h.g)).i, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).o, uu5Var, 1572864, 0, 131002);
            uu5Var.r(true);
            r4h.b(str3, null, akd.n(uu5Var).q, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).k, uu5Var, 1572864, 24960, 110522);
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA3 = uhd.a(ce0Var, qg1Var, uu5Var, 48);
            int iHashCode5 = Long.hashCode(uu5Var.U);
            scb scbVarM5 = uu5Var.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var, sr9VarF);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var3);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA3);
            tl8.P(e00Var2, uu5Var, scbVarM5);
            tb2.x(iHashCode5, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF5);
            r4h.b(a0(jH2), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).o, uu5Var, 0, 0, 131066);
            boolean zG = uu5Var.g(zzVarB);
            Object objT3 = uu5Var.T();
            if (zG || objT3 == jy1Var) {
                objT3 = new e6(zzVarB, b3);
                uu5Var.t0(objT3);
            }
            et5 et5Var3 = (et5) objT3;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            r4c.c(et5Var3, dtk.g(ttf.h(leg.H0(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 8.0f, 0.0f, 2), 3.0f), khd.b(1.5f)), akd.n(uu5Var).a, wl2.c(0.2f, akd.n(uu5Var).q), 0, 0.0f, null, uu5Var, 0, 112);
            r4h.b("-".concat(a0(j4)), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).o, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
            if (z) {
                b3.r(4.0f, -1216346953, uu5Var2, uu5Var2, pr9Var);
                ick.g(et5Var2, ttf.p(pr9Var, 40.0f), false, null, null, null, wpa.n, uu5Var, ((i2 >> 6) & 14) | 1572912, 60);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-1215823208);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) zeVar, (Object) et5Var, (Object) et5Var2, z, i, (byte) 7);
        }
    }

    public static final jw6 c0() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Description", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(8.0f, 16.0f);
        q6bVar.g(8.0f);
        q6bVar.o(2.0f);
        tb2.y(q6bVar, 8.0f, 18.0f, 8.0f, 12.0f);
        q6bVar.g(8.0f);
        q6bVar.o(2.0f);
        q6bVar.h(8.0f, 14.0f);
        q6bVar.c();
        q6bVar.j(14.0f, 2.0f);
        q6bVar.h(6.0f, 2.0f);
        q6bVar.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVar.o(16.0f);
        q6bVar.e(0.0f, 1.1f, 0.89f, 2.0f, 1.99f, 2.0f);
        q6bVar.h(18.0f, 22.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.h(20.0f, 8.0f);
        q6bVar.i(-6.0f, -6.0f);
        q6bVar.c();
        q6bVar.j(18.0f, 20.0f);
        q6bVar.h(6.0f, 20.0f);
        q6bVar.h(6.0f, 4.0f);
        q6bVar.g(7.0f);
        q6bVar.o(5.0f);
        q6bVar.g(5.0f);
        q6bVar.o(11.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static final void d(boolean z, sr9 sr9Var, boolean z2, w82 w82Var, uu5 uu5Var, int i, int i2) {
        int i3;
        uu5 uu5Var2;
        w82 w82Var2;
        boolean z3;
        sr9 sr9Var2;
        int i4;
        uu5Var.k0(-1406741137);
        int i5 = (uu5Var.h(z) ? 4 : 2) | i;
        int i6 = i5 | 384;
        int i7 = i2 & 8;
        if (i7 != 0) {
            i3 = i5 | 3456;
        } else {
            i3 = (uu5Var.h(z2) ? 2048 : 1024) | i6;
        }
        int i8 = i3 | 204800;
        if (uu5Var.Y(i8 & 1, (74899 & i8) != 74898)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                if (i7 != 0) {
                    z2 = true;
                }
                w82Var = g.j(uu5Var);
                i4 = i8 & (-57345);
                sr9Var = pr9.q;
            } else {
                uu5Var.b0();
                i4 = i8 & (-57345);
            }
            sr9 sr9Var3 = sr9Var;
            boolean z4 = z2;
            w82 w82Var3 = w82Var;
            uu5Var.s();
            uu5Var2 = uu5Var;
            e(sr9Var3, z4, z ? poh.q : poh.t, w82Var3, null, uu5Var2, ((i4 >> 6) & 112) | 12804102);
            sr9Var2 = sr9Var3;
            z3 = z4;
            w82Var2 = w82Var3;
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            w82Var2 = w82Var;
            z3 = z2;
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x82(z, sr9Var2, z3, w82Var2, i, i2);
        }
    }

    public static final float d0(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final void e(sr9 sr9Var, boolean z, poh pohVar, w82 w82Var, y82 y82Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        int i2;
        long j;
        uu5Var.k0(587995643);
        if ((i & 6) == 0) {
            sr9Var2 = sr9Var;
            i2 = (uu5Var.g(sr9Var2) ? 4 : 2) | i;
        } else {
            sr9Var2 = sr9Var;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.e(pohVar.ordinal()) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(w82Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= (32768 & i) == 0 ? uu5Var.g(null) : uu5Var.i(null) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= (262144 & i) == 0 ? uu5Var.g(null) : uu5Var.i(null) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.i(y82Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= uu5Var.g(null) ? 8388608 : 4194304;
        }
        if (uu5Var.Y(i2 & 1, (4793491 & i2) != 4793490)) {
            w82Var.getClass();
            long j2 = 0;
            long j3 = pohVar == poh.t ? 0L : w82Var.a;
            if (z) {
                int iOrdinal = pohVar.ordinal();
                if (iOrdinal == 0) {
                    j2 = w82Var.b;
                } else if (iOrdinal != 1) {
                    if (iOrdinal != 2) {
                        qp3.c();
                        return;
                    }
                    j2 = w82Var.b;
                }
            } else {
                int iOrdinal2 = pohVar.ordinal();
                if (iOrdinal2 == 0) {
                    j2 = w82Var.c;
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        qp3.c();
                        return;
                    }
                    j2 = w82Var.d;
                }
            }
            if (z) {
                int iOrdinal3 = pohVar.ordinal();
                if (iOrdinal3 == 0) {
                    j = w82Var.e;
                } else if (iOrdinal3 != 1) {
                    if (iOrdinal3 != 2) {
                        qp3.c();
                        return;
                    }
                    j = w82Var.e;
                } else {
                    j = w82Var.f;
                }
            } else {
                int iOrdinal4 = pohVar.ordinal();
                if (iOrdinal4 == 0) {
                    j = w82Var.g;
                } else if (iOrdinal4 == 1) {
                    j = w82Var.h;
                } else {
                    if (iOrdinal4 != 2) {
                        qp3.c();
                        return;
                    }
                    j = w82Var.i;
                }
            }
            int i3 = i2 << 9;
            long j4 = j2;
            long j5 = j3;
            f(z, pohVar, sr9Var2, j5, j4, j, rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u), y82Var, uu5Var, ((i2 >> 3) & 126) | ((i2 << 6) & 896) | 16777216 | (29360128 & i3) | 134217728 | (i3 & 234881024), (i2 >> 15) & 1008);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new z82(sr9Var, z, pohVar, w82Var, y82Var, i);
        }
    }

    public static float e0(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return zt.l(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0209  */
    /* JADX WARN: Code duplicated, block: B:144:0x0229  */
    /* JADX WARN: Code duplicated, block: B:146:0x022c  */
    /* JADX WARN: Code duplicated, block: B:150:0x0233  */
    /* JADX WARN: Code duplicated, block: B:152:0x0237  */
    /* JADX WARN: Code duplicated, block: B:156:0x024d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0283  */
    /* JADX WARN: Code duplicated, block: B:166:0x029c  */
    /* JADX WARN: Code duplicated, block: B:170:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:172:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:173:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:181:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:190:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:193:0x0310 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:195:0x0315  */
    /* JADX WARN: Code duplicated, block: B:198:0x0333  */
    /* JADX WARN: Code duplicated, block: B:204:0x033e  */
    /* JADX WARN: Code duplicated, block: B:207:0x0353 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:208:0x0355  */
    /* JADX WARN: Code duplicated, block: B:211:0x0375  */
    /* JADX WARN: Code duplicated, block: B:214:0x037d  */
    /* JADX WARN: Code duplicated, block: B:216:0x0383  */
    /* JADX WARN: Code duplicated, block: B:219:0x039c  */
    /* JADX WARN: Code duplicated, block: B:222:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:224:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:227:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:229:0x0415  */
    /* JADX WARN: Code duplicated, block: B:232:0x0474  */
    /* JADX WARN: Code duplicated, block: B:237:0x0481  */
    /* JADX WARN: Code duplicated, block: B:240:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:247:0x04b5  */
    /* JADX WARN: Code duplicated, block: B:249:0x04b9  */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x01ec, code lost:
    
        if (r10 == 2) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x022d, code lost:
    
        if (r0 != 2) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:200:0x0336, code lost:
    
        if (r9 == r15) goto L201;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(final boolean r44, final defpackage.poh r45, final defpackage.sr9 r46, final long r47, long r49, long r51, final long r53, final defpackage.y82 r55, defpackage.uu5 r56, final int r57, final int r58) {
        /*
            Method dump skipped, instruction units count: 1276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hz1.f(boolean, poh, sr9, long, long, long, long, y82, uu5, int, int):void");
    }

    public static final void g(sm1 sm1Var, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sm1 sm1Var2;
        sm1Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(-343851705);
        int i2 = i | (uu5Var.e(sm1Var.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var.k(zk4Var)).a.q;
            long jE = dn2.e(14, uu5Var);
            long jE2 = dn2.e(31, uu5Var);
            long jE3 = dn2.e(18, uu5Var);
            long jE4 = dn2.e(18, uu5Var);
            long jC = wl2.c(0.38f, jE3);
            long jC2 = wl2.c(0.38f, jE4);
            cn2 cn2Var = ((pl8) uu5Var.k(zk4Var)).a;
            b7a b7aVar = cn2Var.l0;
            if (b7aVar == null) {
                b7aVar = new b7a(dn2.d(cn2Var, 14), dn2.d(cn2Var, 30), dn2.d(cn2Var, 31), dn2.d(cn2Var, 18), dn2.d(cn2Var, 18), wl2.c(0.38f, dn2.d(cn2Var, 18)), wl2.c(0.38f, dn2.d(cn2Var, 18)));
                cn2Var.l0 = b7aVar;
            }
            if (jE == 16) {
                jE = b7aVar.a;
            }
            long j2 = jE;
            long j3 = j != 16 ? j : b7aVar.b;
            long j4 = jE2 != 16 ? jE2 : b7aVar.c;
            if (jE3 == 16) {
                jE3 = b7aVar.d;
            }
            long j5 = jE3;
            if (jE4 == 16) {
                jE4 = b7aVar.e;
            }
            sm1Var2 = sm1Var;
            k2a.d(ttf.t(sr9Var, 80.0f), 0L, 0L, null, ul8.N(-136329041, new qa0((byte) 6, gt5Var, (Object) sm1Var2, (Object) new b7a(j2, j3, j4, j5, jE4, jC != 16 ? jC : b7aVar.f, jC2 != 16 ? jC2 : b7aVar.g)), uu5Var), uu5Var, 196608);
        } else {
            sm1Var2 = sm1Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(sm1Var2, gt5Var, sr9Var, i, (byte) 26);
        }
    }

    public static final int g0(mt0 mt0Var) {
        int i = mt0Var.a;
        return dbg.e0(i) < 0.15f ? dbg.f0(0.45f, i, -1) : i;
    }

    public static final void h(boolean z, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        uu5Var.k0(-166938903);
        if ((i & 6) == 0) {
            i2 = (uu5Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | 48;
        if ((i & 384) == 0) {
            i3 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            wr4 wr4VarA = qr4.f(null, 0.0f, 3).a(qr4.d(null, 13));
            h15 h15VarA = qr4.g(null, 0.0f, 3).a(qr4.m(null, 13));
            int i4 = (i3 & 14) | 3456 | (i3 & 112) | ((i3 << 9) & 458752);
            pr9 pr9Var = pr9.q;
            ul8.d(z, pr9Var, wr4VarA, h15VarA, null, cz2Var, uu5Var, i4, 16);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vj2(z, sr9Var2, cz2Var, i, (byte) 0);
        }
    }

    public static final int h0(mt0 mt0Var) {
        int i = mt0Var.a;
        if (dbg.e0(i) < 0.2f) {
            return dbg.f0(0.65f, i, -3879681);
        }
        return dbg.e0(i) > 0.8f ? dbg.f0(0.55f, i, -11559696) : i;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0071  */
    /* JADX WARN: Code duplicated, block: B:46:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:54:0x008d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x0098  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x009f  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:68:0x00af  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00bf A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:77:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:79:0x0101  */
    /* JADX WARN: Code duplicated, block: B:82:0x010c  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void i(final euh euhVar, final boolean z, sr9 sr9Var, float f, float f2, uu5 uu5Var, final int i, final int i2) {
        int i3;
        final sr9 sr9Var2;
        int i4;
        float f3;
        int i5;
        int i6;
        float f4;
        int i7;
        int i8;
        boolean z2;
        final float f5;
        final float f6;
        f0d f0dVarW;
        sr9 sr9Var3;
        final float f7;
        final float f8;
        Integer num;
        int iIntValue;
        float f9;
        euhVar.getClass();
        uu5Var.k0(-1666416135);
        if ((i & 6) == 0) {
            i3 = (uu5Var.i(euhVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.h(z) ? 32 : 16;
        }
        int i9 = i2 & 4;
        if (i9 == 0) {
            if ((i & 384) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 3072) == 0) {
                    f3 = f;
                    if (uu5Var.d(f3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 16;
                if (i6 != 0) {
                    if ((i & 24576) == 0) {
                        f4 = f2;
                        if (uu5Var.d(f4)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i3 |= i7;
                    }
                    i8 = i3;
                    if ((i8 & 9363) != 9362) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (uu5Var.Y(i8 & 1, z2)) {
                        if (i9 != 0) {
                            sr9Var3 = pr9.q;
                        } else {
                            sr9Var3 = sr9Var2;
                        }
                        if (i4 != 0) {
                            f7 = 260.0f;
                        } else {
                            f7 = f3;
                        }
                        if (i6 != 0) {
                            f8 = 220.0f;
                        } else {
                            f8 = f4;
                        }
                        num = euhVar.b;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Integer num2 = euhVar.c;
                        int iIntValue2 = num2 != null ? num2.intValue() : 0;
                        if (iIntValue > 0 || iIntValue2 <= 0) {
                            f9 = 1.0f;
                        } else {
                            f9 = iIntValue / iIntValue2;
                        }
                        final float f10 = f9;
                        final z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                        final gt5 gt5Var = (gt5) uu5Var.k(op2.c);
                        float f11 = f8;
                        s6e.l(z, dtk.g(sr9Var3, z3gVar), euhVar.a, true, ul8.N(-1732999556, new ut5() { // from class: zo2
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                uu5 uu5Var2 = (uu5) obj;
                                int iIntValue3 = ((Integer) obj2).intValue();
                                if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                    hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                                    euh euhVar2 = euhVar;
                                    hv6Var.c = euhVar2.a;
                                    kv6 kv6VarA = hv6Var.a();
                                    String strD0 = ual.d0(R.string.gif_label, uu5Var2);
                                    sr9 sr9VarW = v76.w(dtk.g(d26.f(f10, ttf.s(pr9.q, 0.0f, 0.0f, f7, f8, 3), false), z3gVar), wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.r), qt.e);
                                    Object objT = uu5Var2.T();
                                    jy1 jy1Var = a13.a;
                                    if (objT == jy1Var) {
                                        objT = tb2.h(uu5Var2);
                                    }
                                    c3a c3aVar = (c3a) objT;
                                    gt5 gt5Var2 = gt5Var;
                                    boolean zG = uu5Var2.g(gt5Var2) | uu5Var2.i(euhVar2);
                                    Object objT2 = uu5Var2.T();
                                    if (zG || objT2 == jy1Var) {
                                        objT2 = new m12(gt5Var2, euhVar2, (byte) 4);
                                        uu5Var2.t0(objT2);
                                    }
                                    qgl.a(kv6VarA, strD0, ayc.p(sr9VarW, c3aVar, null, false, null, null, (et5) objT2, 28), s73.a, uu5Var2, 1572864, 1976);
                                } else {
                                    uu5Var2.b0();
                                }
                                return woi.a;
                            }
                        }, uu5Var), uu5Var, ((i8 >> 3) & 14) | 27648, 0);
                        sr9Var2 = sr9Var3;
                        f5 = f7;
                        f6 = f11;
                    } else {
                        uu5Var.b0();
                        f5 = f3;
                        f6 = f4;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: ap2
                            @Override // defpackage.ut5
                            public final Object p(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                hz1.i(euhVar, z, sr9Var2, f5, f6, (uu5) obj, nal.K(i | 1), i2);
                                return woi.a;
                            }
                        };
                    }
                }
                i3 |= 24576;
                f4 = f2;
                i8 = i3;
                if ((i8 & 9363) != 9362) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (uu5Var.Y(i8 & 1, z2)) {
                    if (i9 != 0) {
                        sr9Var3 = pr9.q;
                    } else {
                        sr9Var3 = sr9Var2;
                    }
                    if (i4 != 0) {
                        f7 = 260.0f;
                    } else {
                        f7 = f3;
                    }
                    if (i6 != 0) {
                        f8 = 220.0f;
                    } else {
                        f8 = f4;
                    }
                    num = euhVar.b;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Integer num3 = euhVar.c;
                    if (num3 != null) {
                    }
                    if (iIntValue > 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = 1.0f;
                    }
                    final float f12 = f9;
                    final z3g z3gVar2 = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                    final gt5 gt5Var2 = (gt5) uu5Var.k(op2.c);
                    float f13 = f8;
                    s6e.l(z, dtk.g(sr9Var3, z3gVar2), euhVar.a, true, ul8.N(-1732999556, new ut5() { // from class: zo2
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            uu5 uu5Var2 = (uu5) obj;
                            int iIntValue3 = ((Integer) obj2).intValue();
                            if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                                euh euhVar2 = euhVar;
                                hv6Var.c = euhVar2.a;
                                kv6 kv6VarA = hv6Var.a();
                                String strD0 = ual.d0(R.string.gif_label, uu5Var2);
                                sr9 sr9VarW = v76.w(dtk.g(d26.f(f12, ttf.s(pr9.q, 0.0f, 0.0f, f7, f8, 3), false), z3gVar2), wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.r), qt.e);
                                Object objT = uu5Var2.T();
                                jy1 jy1Var = a13.a;
                                if (objT == jy1Var) {
                                    objT = tb2.h(uu5Var2);
                                }
                                c3a c3aVar = (c3a) objT;
                                gt5 gt5Var3 = gt5Var2;
                                boolean zG = uu5Var2.g(gt5Var3) | uu5Var2.i(euhVar2);
                                Object objT2 = uu5Var2.T();
                                if (zG || objT2 == jy1Var) {
                                    objT2 = new m12(gt5Var3, euhVar2, (byte) 4);
                                    uu5Var2.t0(objT2);
                                }
                                qgl.a(kv6VarA, strD0, ayc.p(sr9VarW, c3aVar, null, false, null, null, (et5) objT2, 28), s73.a, uu5Var2, 1572864, 1976);
                            } else {
                                uu5Var2.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var), uu5Var, ((i8 >> 3) & 14) | 27648, 0);
                    sr9Var2 = sr9Var3;
                    f5 = f7;
                    f6 = f13;
                } else {
                    uu5Var.b0();
                    f5 = f3;
                    f6 = f4;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: ap2
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            hz1.i(euhVar, z, sr9Var2, f5, f6, (uu5) obj, nal.K(i | 1), i2);
                            return woi.a;
                        }
                    };
                }
            }
            i3 |= 3072;
            f3 = f;
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    f4 = f2;
                    if (uu5Var.d(f4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i3;
                if ((i8 & 9363) != 9362) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (uu5Var.Y(i8 & 1, z2)) {
                    if (i9 != 0) {
                        sr9Var3 = pr9.q;
                    } else {
                        sr9Var3 = sr9Var2;
                    }
                    if (i4 != 0) {
                        f7 = 260.0f;
                    } else {
                        f7 = f3;
                    }
                    if (i6 != 0) {
                        f8 = 220.0f;
                    } else {
                        f8 = f4;
                    }
                    num = euhVar.b;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Integer num4 = euhVar.c;
                    if (num4 != null) {
                    }
                    if (iIntValue > 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = 1.0f;
                    }
                    final float f14 = f9;
                    final z3g z3gVar3 = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                    final gt5 gt5Var3 = (gt5) uu5Var.k(op2.c);
                    float f15 = f8;
                    s6e.l(z, dtk.g(sr9Var3, z3gVar3), euhVar.a, true, ul8.N(-1732999556, new ut5() { // from class: zo2
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            uu5 uu5Var2 = (uu5) obj;
                            int iIntValue3 = ((Integer) obj2).intValue();
                            if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                                euh euhVar2 = euhVar;
                                hv6Var.c = euhVar2.a;
                                kv6 kv6VarA = hv6Var.a();
                                String strD0 = ual.d0(R.string.gif_label, uu5Var2);
                                sr9 sr9VarW = v76.w(dtk.g(d26.f(f14, ttf.s(pr9.q, 0.0f, 0.0f, f7, f8, 3), false), z3gVar3), wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.r), qt.e);
                                Object objT = uu5Var2.T();
                                jy1 jy1Var = a13.a;
                                if (objT == jy1Var) {
                                    objT = tb2.h(uu5Var2);
                                }
                                c3a c3aVar = (c3a) objT;
                                gt5 gt5Var4 = gt5Var3;
                                boolean zG = uu5Var2.g(gt5Var4) | uu5Var2.i(euhVar2);
                                Object objT2 = uu5Var2.T();
                                if (zG || objT2 == jy1Var) {
                                    objT2 = new m12(gt5Var4, euhVar2, (byte) 4);
                                    uu5Var2.t0(objT2);
                                }
                                qgl.a(kv6VarA, strD0, ayc.p(sr9VarW, c3aVar, null, false, null, null, (et5) objT2, 28), s73.a, uu5Var2, 1572864, 1976);
                            } else {
                                uu5Var2.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var), uu5Var, ((i8 >> 3) & 14) | 27648, 0);
                    sr9Var2 = sr9Var3;
                    f5 = f7;
                    f6 = f15;
                } else {
                    uu5Var.b0();
                    f5 = f3;
                    f6 = f4;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: ap2
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            hz1.i(euhVar, z, sr9Var2, f5, f6, (uu5) obj, nal.K(i | 1), i2);
                            return woi.a;
                        }
                    };
                }
            }
            i3 |= 24576;
            f4 = f2;
            i8 = i3;
            if ((i8 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i8 & 1, z2)) {
                if (i9 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var2;
                }
                if (i4 != 0) {
                    f7 = 260.0f;
                } else {
                    f7 = f3;
                }
                if (i6 != 0) {
                    f8 = 220.0f;
                } else {
                    f8 = f4;
                }
                num = euhVar.b;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num5 = euhVar.c;
                if (num5 != null) {
                }
                if (iIntValue > 0) {
                    f9 = 1.0f;
                } else {
                    f9 = 1.0f;
                }
                final float f16 = f9;
                final z3g z3gVar4 = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                final gt5 gt5Var4 = (gt5) uu5Var.k(op2.c);
                float f17 = f8;
                s6e.l(z, dtk.g(sr9Var3, z3gVar4), euhVar.a, true, ul8.N(-1732999556, new ut5() { // from class: zo2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        uu5 uu5Var2 = (uu5) obj;
                        int iIntValue3 = ((Integer) obj2).intValue();
                        if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                            hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                            euh euhVar2 = euhVar;
                            hv6Var.c = euhVar2.a;
                            kv6 kv6VarA = hv6Var.a();
                            String strD0 = ual.d0(R.string.gif_label, uu5Var2);
                            sr9 sr9VarW = v76.w(dtk.g(d26.f(f16, ttf.s(pr9.q, 0.0f, 0.0f, f7, f8, 3), false), z3gVar4), wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.r), qt.e);
                            Object objT = uu5Var2.T();
                            jy1 jy1Var = a13.a;
                            if (objT == jy1Var) {
                                objT = tb2.h(uu5Var2);
                            }
                            c3a c3aVar = (c3a) objT;
                            gt5 gt5Var5 = gt5Var4;
                            boolean zG = uu5Var2.g(gt5Var5) | uu5Var2.i(euhVar2);
                            Object objT2 = uu5Var2.T();
                            if (zG || objT2 == jy1Var) {
                                objT2 = new m12(gt5Var5, euhVar2, (byte) 4);
                                uu5Var2.t0(objT2);
                            }
                            qgl.a(kv6VarA, strD0, ayc.p(sr9VarW, c3aVar, null, false, null, null, (et5) objT2, 28), s73.a, uu5Var2, 1572864, 1976);
                        } else {
                            uu5Var2.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, ((i8 >> 3) & 14) | 27648, 0);
                sr9Var2 = sr9Var3;
                f5 = f7;
                f6 = f17;
            } else {
                uu5Var.b0();
                f5 = f3;
                f6 = f4;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: ap2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        hz1.i(euhVar, z, sr9Var2, f5, f6, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 384;
        sr9Var2 = sr9Var;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 3072) == 0) {
                f3 = f;
                if (uu5Var.d(f3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            i6 = i2 & 16;
            if (i6 != 0) {
                if ((i & 24576) == 0) {
                    f4 = f2;
                    if (uu5Var.d(f4)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i3 |= i7;
                }
                i8 = i3;
                if ((i8 & 9363) != 9362) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (uu5Var.Y(i8 & 1, z2)) {
                    if (i9 != 0) {
                        sr9Var3 = pr9.q;
                    } else {
                        sr9Var3 = sr9Var2;
                    }
                    if (i4 != 0) {
                        f7 = 260.0f;
                    } else {
                        f7 = f3;
                    }
                    if (i6 != 0) {
                        f8 = 220.0f;
                    } else {
                        f8 = f4;
                    }
                    num = euhVar.b;
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Integer num6 = euhVar.c;
                    if (num6 != null) {
                    }
                    if (iIntValue > 0) {
                        f9 = 1.0f;
                    } else {
                        f9 = 1.0f;
                    }
                    final float f18 = f9;
                    final z3g z3gVar5 = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                    final gt5 gt5Var5 = (gt5) uu5Var.k(op2.c);
                    float f19 = f8;
                    s6e.l(z, dtk.g(sr9Var3, z3gVar5), euhVar.a, true, ul8.N(-1732999556, new ut5() { // from class: zo2
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            uu5 uu5Var2 = (uu5) obj;
                            int iIntValue3 = ((Integer) obj2).intValue();
                            if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                                euh euhVar2 = euhVar;
                                hv6Var.c = euhVar2.a;
                                kv6 kv6VarA = hv6Var.a();
                                String strD0 = ual.d0(R.string.gif_label, uu5Var2);
                                sr9 sr9VarW = v76.w(dtk.g(d26.f(f18, ttf.s(pr9.q, 0.0f, 0.0f, f7, f8, 3), false), z3gVar5), wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.r), qt.e);
                                Object objT = uu5Var2.T();
                                jy1 jy1Var = a13.a;
                                if (objT == jy1Var) {
                                    objT = tb2.h(uu5Var2);
                                }
                                c3a c3aVar = (c3a) objT;
                                gt5 gt5Var6 = gt5Var5;
                                boolean zG = uu5Var2.g(gt5Var6) | uu5Var2.i(euhVar2);
                                Object objT2 = uu5Var2.T();
                                if (zG || objT2 == jy1Var) {
                                    objT2 = new m12(gt5Var6, euhVar2, (byte) 4);
                                    uu5Var2.t0(objT2);
                                }
                                qgl.a(kv6VarA, strD0, ayc.p(sr9VarW, c3aVar, null, false, null, null, (et5) objT2, 28), s73.a, uu5Var2, 1572864, 1976);
                            } else {
                                uu5Var2.b0();
                            }
                            return woi.a;
                        }
                    }, uu5Var), uu5Var, ((i8 >> 3) & 14) | 27648, 0);
                    sr9Var2 = sr9Var3;
                    f5 = f7;
                    f6 = f19;
                } else {
                    uu5Var.b0();
                    f5 = f3;
                    f6 = f4;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: ap2
                        @Override // defpackage.ut5
                        public final Object p(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            hz1.i(euhVar, z, sr9Var2, f5, f6, (uu5) obj, nal.K(i | 1), i2);
                            return woi.a;
                        }
                    };
                }
            }
            i3 |= 24576;
            f4 = f2;
            i8 = i3;
            if ((i8 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i8 & 1, z2)) {
                if (i9 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var2;
                }
                if (i4 != 0) {
                    f7 = 260.0f;
                } else {
                    f7 = f3;
                }
                if (i6 != 0) {
                    f8 = 220.0f;
                } else {
                    f8 = f4;
                }
                num = euhVar.b;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num7 = euhVar.c;
                if (num7 != null) {
                }
                if (iIntValue > 0) {
                    f9 = 1.0f;
                } else {
                    f9 = 1.0f;
                }
                final float f110 = f9;
                final z3g z3gVar6 = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                final gt5 gt5Var6 = (gt5) uu5Var.k(op2.c);
                float f111 = f8;
                s6e.l(z, dtk.g(sr9Var3, z3gVar6), euhVar.a, true, ul8.N(-1732999556, new ut5() { // from class: zo2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        uu5 uu5Var2 = (uu5) obj;
                        int iIntValue3 = ((Integer) obj2).intValue();
                        if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                            hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                            euh euhVar2 = euhVar;
                            hv6Var.c = euhVar2.a;
                            kv6 kv6VarA = hv6Var.a();
                            String strD0 = ual.d0(R.string.gif_label, uu5Var2);
                            sr9 sr9VarW = v76.w(dtk.g(d26.f(f110, ttf.s(pr9.q, 0.0f, 0.0f, f7, f8, 3), false), z3gVar6), wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.r), qt.e);
                            Object objT = uu5Var2.T();
                            jy1 jy1Var = a13.a;
                            if (objT == jy1Var) {
                                objT = tb2.h(uu5Var2);
                            }
                            c3a c3aVar = (c3a) objT;
                            gt5 gt5Var7 = gt5Var6;
                            boolean zG = uu5Var2.g(gt5Var7) | uu5Var2.i(euhVar2);
                            Object objT2 = uu5Var2.T();
                            if (zG || objT2 == jy1Var) {
                                objT2 = new m12(gt5Var7, euhVar2, (byte) 4);
                                uu5Var2.t0(objT2);
                            }
                            qgl.a(kv6VarA, strD0, ayc.p(sr9VarW, c3aVar, null, false, null, null, (et5) objT2, 28), s73.a, uu5Var2, 1572864, 1976);
                        } else {
                            uu5Var2.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, ((i8 >> 3) & 14) | 27648, 0);
                sr9Var2 = sr9Var3;
                f5 = f7;
                f6 = f111;
            } else {
                uu5Var.b0();
                f5 = f3;
                f6 = f4;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: ap2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        hz1.i(euhVar, z, sr9Var2, f5, f6, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 3072;
        f3 = f;
        i6 = i2 & 16;
        if (i6 != 0) {
            if ((i & 24576) == 0) {
                f4 = f2;
                if (uu5Var.d(f4)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i3 |= i7;
            }
            i8 = i3;
            if ((i8 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i8 & 1, z2)) {
                if (i9 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var2;
                }
                if (i4 != 0) {
                    f7 = 260.0f;
                } else {
                    f7 = f3;
                }
                if (i6 != 0) {
                    f8 = 220.0f;
                } else {
                    f8 = f4;
                }
                num = euhVar.b;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Integer num8 = euhVar.c;
                if (num8 != null) {
                }
                if (iIntValue > 0) {
                    f9 = 1.0f;
                } else {
                    f9 = 1.0f;
                }
                final float f112 = f9;
                final z3g z3gVar7 = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
                final gt5 gt5Var7 = (gt5) uu5Var.k(op2.c);
                float f113 = f8;
                s6e.l(z, dtk.g(sr9Var3, z3gVar7), euhVar.a, true, ul8.N(-1732999556, new ut5() { // from class: zo2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        uu5 uu5Var2 = (uu5) obj;
                        int iIntValue3 = ((Integer) obj2).intValue();
                        if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                            hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                            euh euhVar2 = euhVar;
                            hv6Var.c = euhVar2.a;
                            kv6 kv6VarA = hv6Var.a();
                            String strD0 = ual.d0(R.string.gif_label, uu5Var2);
                            sr9 sr9VarW = v76.w(dtk.g(d26.f(f112, ttf.s(pr9.q, 0.0f, 0.0f, f7, f8, 3), false), z3gVar7), wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.r), qt.e);
                            Object objT = uu5Var2.T();
                            jy1 jy1Var = a13.a;
                            if (objT == jy1Var) {
                                objT = tb2.h(uu5Var2);
                            }
                            c3a c3aVar = (c3a) objT;
                            gt5 gt5Var8 = gt5Var7;
                            boolean zG = uu5Var2.g(gt5Var8) | uu5Var2.i(euhVar2);
                            Object objT2 = uu5Var2.T();
                            if (zG || objT2 == jy1Var) {
                                objT2 = new m12(gt5Var8, euhVar2, (byte) 4);
                                uu5Var2.t0(objT2);
                            }
                            qgl.a(kv6VarA, strD0, ayc.p(sr9VarW, c3aVar, null, false, null, null, (et5) objT2, 28), s73.a, uu5Var2, 1572864, 1976);
                        } else {
                            uu5Var2.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var, ((i8 >> 3) & 14) | 27648, 0);
                sr9Var2 = sr9Var3;
                f5 = f7;
                f6 = f113;
            } else {
                uu5Var.b0();
                f5 = f3;
                f6 = f4;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: ap2
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        hz1.i(euhVar, z, sr9Var2, f5, f6, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 24576;
        f4 = f2;
        i8 = i3;
        if ((i8 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var.Y(i8 & 1, z2)) {
            if (i9 != 0) {
                sr9Var3 = pr9.q;
            } else {
                sr9Var3 = sr9Var2;
            }
            if (i4 != 0) {
                f7 = 260.0f;
            } else {
                f7 = f3;
            }
            if (i6 != 0) {
                f8 = 220.0f;
            } else {
                f8 = f4;
            }
            num = euhVar.b;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            Integer num9 = euhVar.c;
            if (num9 != null) {
            }
            if (iIntValue > 0) {
                f9 = 1.0f;
            } else {
                f9 = 1.0f;
            }
            final float f114 = f9;
            final z3g z3gVar8 = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            final gt5 gt5Var8 = (gt5) uu5Var.k(op2.c);
            float f115 = f8;
            s6e.l(z, dtk.g(sr9Var3, z3gVar8), euhVar.a, true, ul8.N(-1732999556, new ut5() { // from class: zo2
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    uu5 uu5Var2 = (uu5) obj;
                    int iIntValue3 = ((Integer) obj2).intValue();
                    if (uu5Var2.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                        hv6 hv6Var = new hv6((Context) uu5Var2.k(st.b));
                        euh euhVar2 = euhVar;
                        hv6Var.c = euhVar2.a;
                        kv6 kv6VarA = hv6Var.a();
                        String strD0 = ual.d0(R.string.gif_label, uu5Var2);
                        sr9 sr9VarW = v76.w(dtk.g(d26.f(f114, ttf.s(pr9.q, 0.0f, 0.0f, f7, f8, 3), false), z3gVar8), wl2.c(0.5f, ((pl8) uu5Var2.k(sl8.a)).a.r), qt.e);
                        Object objT = uu5Var2.T();
                        jy1 jy1Var = a13.a;
                        if (objT == jy1Var) {
                            objT = tb2.h(uu5Var2);
                        }
                        c3a c3aVar = (c3a) objT;
                        gt5 gt5Var9 = gt5Var8;
                        boolean zG = uu5Var2.g(gt5Var9) | uu5Var2.i(euhVar2);
                        Object objT2 = uu5Var2.T();
                        if (zG || objT2 == jy1Var) {
                            objT2 = new m12(gt5Var9, euhVar2, (byte) 4);
                            uu5Var2.t0(objT2);
                        }
                        qgl.a(kv6VarA, strD0, ayc.p(sr9VarW, c3aVar, null, false, null, null, (et5) objT2, 28), s73.a, uu5Var2, 1572864, 1976);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, ((i8 >> 3) & 14) | 27648, 0);
            sr9Var2 = sr9Var3;
            f5 = f7;
            f6 = f115;
        } else {
            uu5Var.b0();
            f5 = f3;
            f6 = f4;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: ap2
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    hz1.i(euhVar, z, sr9Var2, f5, f6, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final StackTraceElement i0(bd1 bd1Var) {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        yu3 yu3Var = (yu3) bd1Var.getClass().getAnnotation(yu3.class);
        String str = null;
        if (yu3Var == null || yu3Var.v() < 1) {
            return null;
        }
        try {
            Field declaredField = bd1Var.getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(bd1Var);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? yu3Var.l()[iIntValue] : -1;
        w1 w1Var = dok.F0;
        w1 w1Var2 = dok.G0;
        if (w1Var2 == null) {
            try {
                w1 w1Var3 = new w1((Object) Class.class.getDeclaredMethod("getModule", null), (Object) bd1Var.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), (Object) bd1Var.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null), (byte) 15);
                dok.G0 = w1Var3;
                w1Var2 = w1Var3;
            } catch (Exception unused2) {
                dok.G0 = w1Var;
                w1Var2 = w1Var;
            }
        }
        if (w1Var2 != w1Var && (method = (Method) w1Var2.t) != null && (objInvoke = method.invoke(bd1Var.getClass(), null)) != null && (method2 = (Method) w1Var2.u) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = (Method) w1Var2.v;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strC = yu3Var.c();
        } else {
            strC = str + '/' + yu3Var.c();
        }
        return new StackTraceElement(strC, yu3Var.m(), yu3Var.f(), i);
    }

    public static final void j(z2h z2hVar, cz2 cz2Var, uu5 uu5Var, int i) {
        sr9 sr9VarO0;
        uu5Var.k0(1533506138);
        byte b2 = 2;
        int i2 = (uu5Var.i(z2hVar) ? 4 : 2) | i;
        byte b3 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var.i0(-885604480);
            if (z2hVar.i()) {
                ja3 ja3Var = null;
                sr9VarO0 = u6e.o0(k2g.Q(new s2h(z2hVar, ja3Var, b3)), z2hVar.x, new ha5(z2hVar, ja3Var, b2), new t2h(z2hVar, ja3Var, b3), new db3(z2hVar, b2));
            } else {
                sr9VarO0 = pr9.q;
            }
            n7b.u(sr9VarO0, cz2Var, uu5Var, 48);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ev2(z2hVar, cz2Var, i, b3);
        }
    }

    public static final void j0(yb3 yb3Var, Throwable th) {
        Throwable runtimeException;
        Iterator it = cc3.a.iterator();
        while (it.hasNext()) {
            try {
                ((bc3) it.next()).w(yb3Var, th);
            } catch (Throwable th2) {
                if (th == th2) {
                    runtimeException = th;
                } else {
                    runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                    gq4.G(runtimeException, th);
                }
                Thread threadCurrentThread = Thread.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, runtimeException);
            }
        }
        try {
            gq4.G(th, new c64(yb3Var));
        } catch (Throwable unused) {
        }
        Thread threadCurrentThread2 = Thread.currentThread();
        try {
            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
        } catch (Throwable unused2) {
        }
    }

    public static final void k(s3h s3hVar, boolean z, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9VarQ;
        uu5Var.k0(-1442752422);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? uu5Var.g(s3hVar) : uu5Var.i(s3hVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 256 : 128;
        }
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            uu5Var.i0(-1299459355);
            if (z) {
                uu5Var.i0(-1299415211);
                boolean z2 = (i2 & 14) == 4 || ((i2 & 8) != 0 && uu5Var.i(s3hVar));
                Object objT = uu5Var.T();
                if (z2 || objT == a13.a) {
                    objT = new k62(s3hVar, null, b2);
                    uu5Var.t0(objT);
                }
                sr9VarQ = k2g.Q((ut5) objT);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1298836224);
                uu5Var.r(false);
                sr9VarQ = pr9.q;
            }
            n7b.u(sr9VarQ, cz2Var, uu5Var, (i2 >> 3) & 112);
            uu5Var.r(false);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new fv2(s3hVar, z, cz2Var, i, (byte) 0);
        }
    }

    public static final boolean k0(long j) {
        return (j & 2) != 0;
    }

    public static final void l(dtg dtgVar, wv0 wv0Var, boolean z, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        dtgVar.getClass();
        wv0Var.getClass();
        uu5Var.k0(-1326724428);
        int i2 = i | (uu5Var.g(dtgVar) ? 4 : 2) | (uu5Var.e(wv0Var.ordinal()) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | 3072;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            dtg dtgVar2 = ((dtgVar instanceof ctg) || (dtgVar instanceof btg)) ? dtgVar : null;
            boolean z2 = dtgVar2 != null;
            wr4 wr4VarA = qr4.f(null, 0.0f, 3).a(qr4.d(null, 15));
            h15 h15VarA = qr4.g(null, 0.0f, 3).a(qr4.m(null, 15));
            pr9 pr9Var = pr9.q;
            ul8.d(z2, null, wr4VarA, h15VarA, null, ul8.N(-1642331428, new w52((Object) dtgVar2, (Object) pr9Var, (Object) wv0Var, z, (byte) 1), uu5Var), uu5Var, 200064, 18);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) dtgVar, (Object) wv0Var, z, (Object) sr9Var2, i, (byte) 10);
        }
    }

    public static final boolean l0(long j) {
        return (j & 1) != 0;
    }

    public static final void m(String str, ev6 ev6Var, et5 et5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1718727211);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.i(ev6Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            float fC = v8k.c(uu5Var) / n7b.Y(uu5Var);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = b3.h(16.0f, 16.0f, 16.0f, 16.0f, d26.f(fC, ttf.f(pr9Var, 1.0f), false));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarW = v76.w(sr9VarH, ((pl8) uu5Var.k(zk4Var)).a.r, qt.e);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarW);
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
            yn1 yn1Var = yn1.a;
            if (str != null) {
                uu5Var.i0(-37404418);
                dr4.l(str, ev6Var, null, yn1Var.b(pr9Var), null, uu5Var, (i2 & 14) | 384 | (i2 & 112), 16);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-37272761);
                uu5Var.r(false);
            }
            gjg.c(et5Var, leg.F0(yn1Var.a(pr9Var, xe8.C), 12.0f), false, khd.a, wl2.c(0.92f, ((pl8) uu5Var.k(zk4Var)).a.H), 0L, 0.0f, 0.0f, null, null, f81.C, uu5Var, 6, 996);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(str, ev6Var, et5Var, i, (byte) 9);
        }
    }

    public static void m0(EdgeEffect edgeEffect, int i) {
        if (Build.VERSION.SDK_INT >= 31) {
            edgeEffect.onAbsorb(i);
        } else if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(i);
        }
    }

    public static final void n(dw6 dw6Var, et5 et5Var, gt5 gt5Var, uu5 uu5Var, int i) {
        int i2;
        dw6Var.getClass();
        et5Var.getClass();
        gt5Var.getClass();
        uu5Var.k0(-938989956);
        byte b2 = 2;
        int i3 = i | (uu5Var.e(dw6Var.ordinal()) ? 4 : 2) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new k23((byte) 13);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48);
            boolean zG = uu5Var.g((String) e4aVar.getValue());
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                ri3 ri3Var = ri3.a;
                String str = (String) e4aVar.getValue();
                str.getClass();
                objT2 = Boolean.valueOf(ri3.b.e(xcg.y1(str).toString()));
                uu5Var.t0(objT2);
            }
            boolean zBooleanValue = ((Boolean) objT2).booleanValue();
            int iOrdinal = dw6Var.ordinal();
            if (iOrdinal == 0) {
                i2 = R.string.custom_url_dialog_title_poster;
            } else {
                if (iOrdinal != 1) {
                    qp3.c();
                    return;
                }
                i2 = R.string.custom_url_dialog_title_backdrop;
            }
            cs4.t(et5Var, ul8.N(-712082318, new el3(gt5Var, e4aVar, zBooleanValue), uu5Var), null, ul8.N(691786868, new a6(et5Var, (byte) 11), uu5Var), ul8.N(2095656054, new tk(i2, b2), uu5Var), ul8.N(-1497376649, new el3(zBooleanValue, gt5Var, e4aVar), uu5Var), null, (ea6) uu5Var.k(n86.d), uu5Var, 1772598, 148);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(dw6Var, et5Var, gt5Var, false, i, (byte) 2);
        }
    }

    public static float n0(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return zt.t(edgeEffect, f, f2);
        }
        edgeEffect.onPull(f, f2);
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void o(final b41 b41Var, et5 et5Var, uu5 uu5Var, int i) {
        byte b2;
        uu5 uu5Var2;
        e4a e4aVar;
        boolean z;
        int i2;
        int i3;
        int i4;
        Object obj;
        int i5;
        uu5 uu5Var3;
        Object obj2;
        e4a e4aVar2;
        final byte b3;
        boolean z2;
        uu5 uu5Var4;
        e4a e4aVar3;
        int i6;
        boolean z3;
        uu5 uu5Var5;
        int i7;
        boolean z4;
        uu5 uu5Var6;
        int i8;
        boolean z5;
        b41 b41Var2 = b41Var;
        Integer numValueOf = Integer.valueOf(R.string.backups_drive_open_sync);
        b41Var2.getClass();
        et5Var.getClass();
        uu5Var.k0(-747174359);
        int i9 = i | (uu5Var.i(b41Var2) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16);
        byte b4 = 18;
        if (uu5Var.Y(i9 & 1, (i9 & 19) != 18)) {
            Context context = (Context) uu5Var.k(st.b);
            e4a e4aVarB = zsk.B(b41Var2.d, uu5Var);
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            byte b5 = 5;
            Object obj3 = a13.a;
            Object obj4 = objT;
            if (objT == obj3) {
                Object ee4Var = new ee4(b5);
                uu5Var.t0(ee4Var);
                obj4 = ee4Var;
            }
            e4a e4aVar4 = (e4a) bf3.W(objArr, (et5) obj4, uu5Var, 48);
            ng ngVar = new ng("application/gzip");
            boolean zG = uu5Var.g(e4aVar4) | uu5Var.i(b41Var2);
            Object objT2 = uu5Var.T();
            Object obj5 = objT2;
            if (zG || objT2 == obj3) {
                Object zh1Var = new zh1(e4aVar4, b41Var2, b4);
                uu5Var.t0(zh1Var);
                obj5 = zh1Var;
            }
            ti8 ti8VarA0 = qgl.a0(ngVar, (gt5) obj5, uu5Var);
            boolean zI = uu5Var.i(b41Var2);
            Object objT3 = uu5Var.T();
            ja3 ja3Var = null;
            Object obj6 = objT3;
            if (zI || objT3 == obj3) {
                Object tf1Var = new tf1(b41Var2, ja3Var, (byte) 7);
                uu5Var.t0(tf1Var);
                obj6 = tf1Var;
            }
            jn4.h((ut5) obj6, uu5Var, woi.a);
            tj4 tj4Var = ((uj4) e4aVarB.getValue()).h;
            boolean zE = uu5Var.e(tj4Var == null ? -1 : tj4Var.ordinal()) | uu5Var.i(context) | uu5Var.i(b41Var2);
            Object objT4 = uu5Var.T();
            if (zE || objT4 == obj3) {
                e4aVar = e4aVar4;
                Object iw1Var = new iw1(tj4Var, context, b41Var2, ja3Var, (byte) 3);
                context = context;
                b41Var2 = b41Var2;
                uu5Var.t0(iw1Var);
                objT4 = iw1Var;
            } else {
                e4aVar = e4aVar4;
            }
            jn4.h((ut5) objT4, uu5Var, tj4Var);
            boolean z6 = ((uj4) e4aVarB.getValue()).f;
            pr9 pr9Var = pr9.q;
            if (z6 || ((uj4) e4aVarB.getValue()).g) {
                uu5Var.i0(1745765398);
                z = false;
                i2 = 4;
                i3 = 1;
                i4 = 5;
                obj = obj3;
                i5 = 2;
                r4c.d(leg.J0(ttf.f(pr9Var, 1.0f), 0.0f, 0.0f, 0.0f, 12.0f, 7), 0L, 0L, 0, 0.0f, uu5Var, 6, 30);
                uu5Var3 = uu5Var;
                uu5Var3.r(false);
            } else {
                uu5Var.i0(1745860537);
                uu5Var.r(false);
                uu5Var3 = uu5Var;
                i2 = 4;
                i3 = 1;
                z = false;
                i4 = 5;
                obj = obj3;
                i5 = 2;
            }
            int iOrdinal = ((uj4) e4aVarB.getValue()).a.ordinal();
            if (iOrdinal == 0) {
                i = i;
                boolean z7 = i3;
                boolean z8 = z;
                uu5 uu5Var7 = uu5Var3;
                obj2 = obj;
                uu5Var7.i0(-774963795);
                sr9 sr9VarF0 = leg.F0(ttf.f(pr9Var, 1.0f), 48.0f);
                wa9 wa9VarC = tn1.c(xe8.y, z8);
                int iHashCode = Long.hashCode(uu5Var7.U);
                scb scbVarM = uu5Var7.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var7, sr9VarF0);
                u03.d.getClass();
                uu5Var7.m0();
                if (uu5Var7.T) {
                    uu5Var7.l(ci7.l0);
                } else {
                    uu5Var7.w0();
                }
                tl8.P(akd.y, uu5Var7, wa9VarC);
                tl8.P(akd.x, uu5Var7, scbVarM);
                tl8.P(akd.z, uu5Var7, Integer.valueOf(iHashCode));
                tl8.K(uu5Var7);
                tl8.P(akd.w, uu5Var7, sr9VarF1);
                e4aVar2 = e4aVarB;
                b41Var = b41Var;
                r4c.a(null, 0L, 0.0f, 0L, 0, 0.0f, uu5Var7, 0, 63);
                uu5Var7.r(z7);
                uu5Var7.r(z8);
                uu5Var4 = uu5Var7;
                z2 = z8;
                b3 = z7;
            } else if (iOrdinal != i3) {
                if (iOrdinal != i5) {
                    if (iOrdinal == 3) {
                        i = i;
                        i7 = i3;
                        boolean z9 = z;
                        uu5 uu5Var8 = uu5Var3;
                        obj2 = obj;
                        uu5Var8.i0(-774955109);
                        p(R.string.backups_drive_not_connected, true, numValueOf, et5Var, uu5Var8, ((i9 << 6) & 7168) | 48, 0);
                        uu5Var8.r(z9);
                        uu5Var6 = uu5Var8;
                        z4 = z9;
                    } else if (iOrdinal == i2) {
                        i = i;
                        i7 = i3;
                        boolean z10 = z;
                        uu5 uu5Var9 = uu5Var3;
                        obj2 = obj;
                        uu5Var9.i0(-774947107);
                        p(R.string.backups_drive_needs_reconnect, true, numValueOf, et5Var, uu5Var9, ((i9 << 6) & 7168) | 48, 0);
                        uu5Var9.r(z10);
                        uu5Var6 = uu5Var9;
                        z4 = z10;
                    } else {
                        if (iOrdinal != i4) {
                            throw q8k.g(-774963020, uu5Var3, z);
                        }
                        uu5Var3.i0(-774939291);
                        Integer numValueOf2 = Integer.valueOf(R.string.retry);
                        boolean zI2 = uu5Var3.i(b41Var2);
                        Object objT5 = uu5Var3.T();
                        obj2 = obj;
                        if (zI2 || objT5 == obj2) {
                            i8 = i3;
                            z5 = z;
                            Object yhVar = new yh(0, b41Var2, b41.class, "refresh", "refresh()V", 0, (byte) 17);
                            uu5Var3.t0(yhVar);
                            objT5 = yhVar;
                        } else {
                            i8 = i3;
                            z5 = z;
                        }
                        uu5 uu5Var10 = uu5Var3;
                        p(R.string.backups_drive_load_error, true, numValueOf2, (et5) ((fu5) objT5), uu5Var10, 48, 0);
                        uu5Var10.r(z5);
                        uu5Var6 = uu5Var10;
                        z4 = z5;
                        i7 = i8;
                    }
                    uu5Var5 = uu5Var6;
                    z3 = z4;
                    i6 = i7;
                } else {
                    i = i;
                    i6 = i3;
                    boolean z11 = z;
                    uu5 uu5Var11 = uu5Var3;
                    obj2 = obj;
                    uu5Var11.i0(-774958583);
                    p(R.string.backups_drive_empty, false, null, null, uu5Var11, 48, 12);
                    uu5 uu5Var12 = uu5Var11;
                    uu5Var12.r(z11);
                    uu5Var5 = uu5Var12;
                    z3 = z11;
                }
                e4aVar2 = e4aVarB;
                uu5Var4 = uu5Var5;
                z2 = z3;
                b3 = i6;
            } else {
                i = i;
                b3 = i3;
                boolean z12 = z;
                uu5 uu5Var13 = uu5Var3;
                obj2 = obj;
                uu5Var13.i0(-774930755);
                hoe.j(null, ul8.N(1416507734, new tg0(e4aVarB, b41Var, context, e4aVar, ti8VarA0), uu5Var13), uu5Var13, 48);
                uu5Var13.r(z12);
                b41Var = b41Var;
                e4aVar2 = e4aVarB;
                uu5Var4 = uu5Var13;
                z2 = z12;
            }
            if (((uj4) e4aVar2.getValue()).c == null) {
                uu5Var4.i0(1748600750);
                uu5Var4.r(z2);
                e4aVar3 = e4aVar2;
            } else {
                uu5Var4.i0(1748600751);
                boolean zI3 = uu5Var4.i(b41Var);
                Object objT6 = uu5Var4.T();
                if (zI3 || objT6 == obj2) {
                    Object yhVar2 = new yh(0, b41Var, b41.class, "dismiss", "dismiss()V", 0, (byte) 18);
                    uu5Var4.t0(yhVar2);
                    objT6 = yhVar2;
                }
                final byte b6 = z2 ? (byte) 1 : (byte) 0;
                e4aVar3 = e4aVar2;
                cs4.t((et5) ((fu5) objT6), ul8.N(1382044396, new ut5() { // from class: jj4
                    @Override // defpackage.ut5
                    public final Object p(Object obj7, Object obj8) {
                        byte b7 = b6;
                        woi woiVar = woi.a;
                        jy1 jy1Var = a13.a;
                        switch (b7) {
                            case 0:
                                uu5 uu5Var14 = (uu5) obj7;
                                int iIntValue = ((Integer) obj8).intValue();
                                if (!uu5Var14.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    uu5Var14.b0();
                                } else {
                                    b41 b41Var3 = b41Var;
                                    boolean zI4 = uu5Var14.i(b41Var3);
                                    Object objT7 = uu5Var14.T();
                                    if (zI4 || objT7 == jy1Var) {
                                        yh yhVar3 = new yh(0, b41Var3, b41.class, "confirmRestore", "confirmRestore()V", 0, (byte) 19);
                                        uu5Var14.t0(yhVar3);
                                        objT7 = yhVar3;
                                    }
                                    rpe.y((et5) ((fu5) objT7), null, false, null, null, null, ihk.m, uu5Var14, 805306368, 510);
                                }
                                break;
                            case 1:
                                uu5 uu5Var15 = (uu5) obj7;
                                int iIntValue2 = ((Integer) obj8).intValue();
                                if (!uu5Var15.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    uu5Var15.b0();
                                } else {
                                    b41 b41Var4 = b41Var;
                                    boolean zI5 = uu5Var15.i(b41Var4);
                                    Object objT8 = uu5Var15.T();
                                    if (zI5 || objT8 == jy1Var) {
                                        yh yhVar4 = new yh(0, b41Var4, b41.class, "dismiss", "dismiss()V", 0, (byte) 20);
                                        uu5Var15.t0(yhVar4);
                                        objT8 = yhVar4;
                                    }
                                    rpe.y((et5) ((fu5) objT8), null, false, null, null, null, ihk.n, uu5Var15, 805306368, 510);
                                }
                                break;
                            case 2:
                                uu5 uu5Var16 = (uu5) obj7;
                                int iIntValue3 = ((Integer) obj8).intValue();
                                if (!uu5Var16.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                    uu5Var16.b0();
                                } else {
                                    b41 b41Var5 = b41Var;
                                    boolean zI6 = uu5Var16.i(b41Var5);
                                    Object objT9 = uu5Var16.T();
                                    if (zI6 || objT9 == jy1Var) {
                                        yh yhVar5 = new yh(0, b41Var5, b41.class, "confirmDelete", "confirmDelete()V", 0, (byte) 22);
                                        uu5Var16.t0(yhVar5);
                                        objT9 = yhVar5;
                                    }
                                    rpe.y((et5) ((fu5) objT9), null, false, null, null, null, ihk.p, uu5Var16, 805306368, 510);
                                }
                                break;
                            default:
                                uu5 uu5Var17 = (uu5) obj7;
                                int iIntValue4 = ((Integer) obj8).intValue();
                                if (!uu5Var17.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                    uu5Var17.b0();
                                } else {
                                    b41 b41Var6 = b41Var;
                                    boolean zI7 = uu5Var17.i(b41Var6);
                                    Object objT10 = uu5Var17.T();
                                    if (zI7 || objT10 == jy1Var) {
                                        yh yhVar6 = new yh(0, b41Var6, b41.class, "dismiss", "dismiss()V", 0, (byte) 23);
                                        uu5Var17.t0(yhVar6);
                                        objT10 = yhVar6;
                                    }
                                    rpe.y((et5) ((fu5) objT10), null, false, null, null, null, ihk.q, uu5Var17, 805306368, 510);
                                }
                                break;
                        }
                        return woiVar;
                    }
                }, uu5Var4), null, ul8.N(-691976406, new ut5() { // from class: jj4
                    @Override // defpackage.ut5
                    public final Object p(Object obj7, Object obj8) {
                        byte b7 = b3;
                        woi woiVar = woi.a;
                        jy1 jy1Var = a13.a;
                        switch (b7) {
                            case 0:
                                uu5 uu5Var14 = (uu5) obj7;
                                int iIntValue = ((Integer) obj8).intValue();
                                if (!uu5Var14.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    uu5Var14.b0();
                                } else {
                                    b41 b41Var3 = b41Var;
                                    boolean zI4 = uu5Var14.i(b41Var3);
                                    Object objT7 = uu5Var14.T();
                                    if (zI4 || objT7 == jy1Var) {
                                        yh yhVar3 = new yh(0, b41Var3, b41.class, "confirmRestore", "confirmRestore()V", 0, (byte) 19);
                                        uu5Var14.t0(yhVar3);
                                        objT7 = yhVar3;
                                    }
                                    rpe.y((et5) ((fu5) objT7), null, false, null, null, null, ihk.m, uu5Var14, 805306368, 510);
                                }
                                break;
                            case 1:
                                uu5 uu5Var15 = (uu5) obj7;
                                int iIntValue2 = ((Integer) obj8).intValue();
                                if (!uu5Var15.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    uu5Var15.b0();
                                } else {
                                    b41 b41Var4 = b41Var;
                                    boolean zI5 = uu5Var15.i(b41Var4);
                                    Object objT8 = uu5Var15.T();
                                    if (zI5 || objT8 == jy1Var) {
                                        yh yhVar4 = new yh(0, b41Var4, b41.class, "dismiss", "dismiss()V", 0, (byte) 20);
                                        uu5Var15.t0(yhVar4);
                                        objT8 = yhVar4;
                                    }
                                    rpe.y((et5) ((fu5) objT8), null, false, null, null, null, ihk.n, uu5Var15, 805306368, 510);
                                }
                                break;
                            case 2:
                                uu5 uu5Var16 = (uu5) obj7;
                                int iIntValue3 = ((Integer) obj8).intValue();
                                if (!uu5Var16.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                    uu5Var16.b0();
                                } else {
                                    b41 b41Var5 = b41Var;
                                    boolean zI6 = uu5Var16.i(b41Var5);
                                    Object objT9 = uu5Var16.T();
                                    if (zI6 || objT9 == jy1Var) {
                                        yh yhVar5 = new yh(0, b41Var5, b41.class, "confirmDelete", "confirmDelete()V", 0, (byte) 22);
                                        uu5Var16.t0(yhVar5);
                                        objT9 = yhVar5;
                                    }
                                    rpe.y((et5) ((fu5) objT9), null, false, null, null, null, ihk.p, uu5Var16, 805306368, 510);
                                }
                                break;
                            default:
                                uu5 uu5Var17 = (uu5) obj7;
                                int iIntValue4 = ((Integer) obj8).intValue();
                                if (!uu5Var17.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                    uu5Var17.b0();
                                } else {
                                    b41 b41Var6 = b41Var;
                                    boolean zI7 = uu5Var17.i(b41Var6);
                                    Object objT10 = uu5Var17.T();
                                    if (zI7 || objT10 == jy1Var) {
                                        yh yhVar6 = new yh(0, b41Var6, b41.class, "dismiss", "dismiss()V", 0, (byte) 23);
                                        uu5Var17.t0(yhVar6);
                                        objT10 = yhVar6;
                                    }
                                    rpe.y((et5) ((fu5) objT10), null, false, null, null, null, ihk.q, uu5Var17, 805306368, 510);
                                }
                                break;
                        }
                        return woiVar;
                    }
                }, uu5Var4), ihk.o, ul8.N(491959687, new bd2((Object) b41Var, (Object) e4aVar3, (byte) 29), uu5Var4), null, null, uu5Var4, 1772592, 404);
                uu5Var4.r(z2);
            }
            if (((uj4) e4aVar3.getValue()).e == null) {
                uu5Var4.i0(1749485893);
                uu5Var4.r(z2);
                uu5Var2 = uu5Var4;
                b2 = z2;
            } else {
                uu5Var4.i0(1749485894);
                boolean zI4 = uu5Var4.i(b41Var);
                Object objT7 = uu5Var4.T();
                if (zI4 || objT7 == obj2) {
                    Object yhVar3 = new yh(0, b41Var, b41.class, "dismiss", "dismiss()V", 0, (byte) 21);
                    uu5Var4.t0(yhVar3);
                    objT7 = yhVar3;
                }
                final byte b7 = 2;
                final byte b8 = 3;
                cs4.t((et5) ((fu5) objT7), ul8.N(1563777645, new ut5() { // from class: jj4
                    @Override // defpackage.ut5
                    public final Object p(Object obj7, Object obj8) {
                        byte b9 = b7;
                        woi woiVar = woi.a;
                        jy1 jy1Var = a13.a;
                        switch (b9) {
                            case 0:
                                uu5 uu5Var14 = (uu5) obj7;
                                int iIntValue = ((Integer) obj8).intValue();
                                if (!uu5Var14.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    uu5Var14.b0();
                                } else {
                                    b41 b41Var3 = b41Var;
                                    boolean zI5 = uu5Var14.i(b41Var3);
                                    Object objT8 = uu5Var14.T();
                                    if (zI5 || objT8 == jy1Var) {
                                        yh yhVar4 = new yh(0, b41Var3, b41.class, "confirmRestore", "confirmRestore()V", 0, (byte) 19);
                                        uu5Var14.t0(yhVar4);
                                        objT8 = yhVar4;
                                    }
                                    rpe.y((et5) ((fu5) objT8), null, false, null, null, null, ihk.m, uu5Var14, 805306368, 510);
                                }
                                break;
                            case 1:
                                uu5 uu5Var15 = (uu5) obj7;
                                int iIntValue2 = ((Integer) obj8).intValue();
                                if (!uu5Var15.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    uu5Var15.b0();
                                } else {
                                    b41 b41Var4 = b41Var;
                                    boolean zI6 = uu5Var15.i(b41Var4);
                                    Object objT9 = uu5Var15.T();
                                    if (zI6 || objT9 == jy1Var) {
                                        yh yhVar5 = new yh(0, b41Var4, b41.class, "dismiss", "dismiss()V", 0, (byte) 20);
                                        uu5Var15.t0(yhVar5);
                                        objT9 = yhVar5;
                                    }
                                    rpe.y((et5) ((fu5) objT9), null, false, null, null, null, ihk.n, uu5Var15, 805306368, 510);
                                }
                                break;
                            case 2:
                                uu5 uu5Var16 = (uu5) obj7;
                                int iIntValue3 = ((Integer) obj8).intValue();
                                if (!uu5Var16.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                    uu5Var16.b0();
                                } else {
                                    b41 b41Var5 = b41Var;
                                    boolean zI7 = uu5Var16.i(b41Var5);
                                    Object objT10 = uu5Var16.T();
                                    if (zI7 || objT10 == jy1Var) {
                                        yh yhVar6 = new yh(0, b41Var5, b41.class, "confirmDelete", "confirmDelete()V", 0, (byte) 22);
                                        uu5Var16.t0(yhVar6);
                                        objT10 = yhVar6;
                                    }
                                    rpe.y((et5) ((fu5) objT10), null, false, null, null, null, ihk.p, uu5Var16, 805306368, 510);
                                }
                                break;
                            default:
                                uu5 uu5Var17 = (uu5) obj7;
                                int iIntValue4 = ((Integer) obj8).intValue();
                                if (!uu5Var17.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                    uu5Var17.b0();
                                } else {
                                    b41 b41Var6 = b41Var;
                                    boolean zI8 = uu5Var17.i(b41Var6);
                                    Object objT11 = uu5Var17.T();
                                    if (zI8 || objT11 == jy1Var) {
                                        yh yhVar7 = new yh(0, b41Var6, b41.class, "dismiss", "dismiss()V", 0, (byte) 23);
                                        uu5Var17.t0(yhVar7);
                                        objT11 = yhVar7;
                                    }
                                    rpe.y((et5) ((fu5) objT11), null, false, null, null, null, ihk.q, uu5Var17, 805306368, 510);
                                }
                                break;
                        }
                        return woiVar;
                    }
                }, uu5Var4), null, ul8.N(-510243157, new ut5() { // from class: jj4
                    @Override // defpackage.ut5
                    public final Object p(Object obj7, Object obj8) {
                        byte b9 = b8;
                        woi woiVar = woi.a;
                        jy1 jy1Var = a13.a;
                        switch (b9) {
                            case 0:
                                uu5 uu5Var14 = (uu5) obj7;
                                int iIntValue = ((Integer) obj8).intValue();
                                if (!uu5Var14.Y(iIntValue & 1, (iIntValue & 3) != 2)) {
                                    uu5Var14.b0();
                                } else {
                                    b41 b41Var3 = b41Var;
                                    boolean zI5 = uu5Var14.i(b41Var3);
                                    Object objT8 = uu5Var14.T();
                                    if (zI5 || objT8 == jy1Var) {
                                        yh yhVar4 = new yh(0, b41Var3, b41.class, "confirmRestore", "confirmRestore()V", 0, (byte) 19);
                                        uu5Var14.t0(yhVar4);
                                        objT8 = yhVar4;
                                    }
                                    rpe.y((et5) ((fu5) objT8), null, false, null, null, null, ihk.m, uu5Var14, 805306368, 510);
                                }
                                break;
                            case 1:
                                uu5 uu5Var15 = (uu5) obj7;
                                int iIntValue2 = ((Integer) obj8).intValue();
                                if (!uu5Var15.Y(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                                    uu5Var15.b0();
                                } else {
                                    b41 b41Var4 = b41Var;
                                    boolean zI6 = uu5Var15.i(b41Var4);
                                    Object objT9 = uu5Var15.T();
                                    if (zI6 || objT9 == jy1Var) {
                                        yh yhVar5 = new yh(0, b41Var4, b41.class, "dismiss", "dismiss()V", 0, (byte) 20);
                                        uu5Var15.t0(yhVar5);
                                        objT9 = yhVar5;
                                    }
                                    rpe.y((et5) ((fu5) objT9), null, false, null, null, null, ihk.n, uu5Var15, 805306368, 510);
                                }
                                break;
                            case 2:
                                uu5 uu5Var16 = (uu5) obj7;
                                int iIntValue3 = ((Integer) obj8).intValue();
                                if (!uu5Var16.Y(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                                    uu5Var16.b0();
                                } else {
                                    b41 b41Var5 = b41Var;
                                    boolean zI7 = uu5Var16.i(b41Var5);
                                    Object objT10 = uu5Var16.T();
                                    if (zI7 || objT10 == jy1Var) {
                                        yh yhVar6 = new yh(0, b41Var5, b41.class, "confirmDelete", "confirmDelete()V", 0, (byte) 22);
                                        uu5Var16.t0(yhVar6);
                                        objT10 = yhVar6;
                                    }
                                    rpe.y((et5) ((fu5) objT10), null, false, null, null, null, ihk.p, uu5Var16, 805306368, 510);
                                }
                                break;
                            default:
                                uu5 uu5Var17 = (uu5) obj7;
                                int iIntValue4 = ((Integer) obj8).intValue();
                                if (!uu5Var17.Y(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                                    uu5Var17.b0();
                                } else {
                                    b41 b41Var6 = b41Var;
                                    boolean zI8 = uu5Var17.i(b41Var6);
                                    Object objT11 = uu5Var17.T();
                                    if (zI8 || objT11 == jy1Var) {
                                        yh yhVar7 = new yh(0, b41Var6, b41.class, "dismiss", "dismiss()V", 0, (byte) 23);
                                        uu5Var17.t0(yhVar7);
                                        objT11 = yhVar7;
                                    }
                                    rpe.y((et5) ((fu5) objT11), null, false, null, null, null, ihk.q, uu5Var17, 805306368, 510);
                                }
                                break;
                        }
                        return woiVar;
                    }
                }, uu5Var4), ihk.r, ihk.s, null, null, uu5Var4, 1772592, 404);
                uu5 uu5Var14 = uu5Var4;
                uu5Var14.r(z2);
                uu5Var2 = uu5Var14;
                b2 = z2;
            }
        } else {
            i = i;
            b41Var = b41Var2;
            uu5 uu5Var15 = uu5Var;
            b2 = 0;
            uu5Var15.b0();
            uu5Var2 = uu5Var15;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kj4(b41Var, et5Var, i, b2);
        }
    }

    public static void o0(EdgeEffect edgeEffect, float f) {
        if (!(edgeEffect instanceof x26)) {
            edgeEffect.onRelease();
            return;
        }
        x26 x26Var = (x26) edgeEffect;
        float f2 = x26Var.b + f;
        x26Var.b = f2;
        if (Math.abs(f2) > x26Var.a) {
            x26Var.onRelease();
        }
    }

    public static final void p(int i, boolean z, Integer num, et5 et5Var, uu5 uu5Var, int i2, int i3) {
        Integer num2;
        int i4;
        et5 et5Var2;
        int i5;
        et5 et5Var3;
        et5 et5Var4;
        et5 et5Var5;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1127333993);
        int i6 = i2 | (uu5Var2.e(i) ? 4 : 2);
        int i7 = i3 & 4;
        if (i7 != 0) {
            i4 = i6 | 384;
            num2 = num;
        } else {
            num2 = num;
            i4 = i6 | (uu5Var2.g(num2) ? 256 : 128);
        }
        int i8 = i3 & 8;
        if (i8 != 0) {
            i5 = i4 | 3072;
            et5Var2 = et5Var;
        } else {
            et5Var2 = et5Var;
            i5 = i4 | (uu5Var2.i(et5Var2) ? 2048 : 1024);
        }
        if (uu5Var2.Y(i5 & 1, (i5 & 1171) != 1170)) {
            Integer num3 = i7 != 0 ? null : num2;
            if (i8 != 0) {
                Object objT = uu5Var2.T();
                if (objT == a13.a) {
                    objT = new ee4((byte) 6);
                    uu5Var2.t0(objT);
                }
                et5Var4 = (et5) objT;
            } else {
                et5Var4 = et5Var2;
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 16.0f, 32.0f);
            bo2 bo2VarA = zn2.a(jn4.e, xe8.H, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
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
            sr9 sr9VarH = b3.h(20.0f, 20.0f, 20.0f, 20.0f, ttf.p(pr9Var, 64.0f));
            zk4 zk4Var = sl8.a;
            Integer num4 = num3;
            sr9 sr9VarW = v76.w(sr9VarH, wl2.c(0.05f, ((pl8) uu5Var2.k(zk4Var)).a.q), qt.e);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarW);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, wa9VarC);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            rs6.a(z ? jz1.C() : ez1.v(), null, ttf.p(pr9Var, 30.0f), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var, 432, 0);
            b3.t(uu5Var, true, pr9Var, 16.0f, uu5Var);
            int i9 = i5;
            r4h.b(ual.d0(i, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            if (num4 != null) {
                uu5Var2.i0(606767323);
                ayc.k(uu5Var2, ttf.h(pr9Var, 8.0f));
                et5Var5 = et5Var4;
                rpe.y(et5Var5, null, false, null, null, null, ul8.N(1223882121, new t6((Object) num4, (byte) 11), uu5Var2), uu5Var2, ((i9 >> 9) & 14) | 805306368, 510);
                uu5Var2.r(false);
            } else {
                et5Var5 = et5Var4;
                uu5Var2.i0(606896097);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            num2 = num4;
            et5Var3 = et5Var5;
        } else {
            uu5Var2.b0();
            et5Var3 = et5Var2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ij4(i, z, num2, et5Var3, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:12:0x0062  */
    public static List p0(br6 br6Var, pa6 pa6Var) {
        List listUnmodifiableList;
        oa3 oa3Var;
        oa3 oa3Var2;
        String strSubstring;
        br6Var.getClass();
        pa6Var.getClass();
        List listD = pa6Var.d("Set-Cookie");
        int size = listD.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            String str = (String) listD.get(i);
            str.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            char c2 = ';';
            int iG = mhk.g(str, ';', 0, 0, 6);
            char c3 = '=';
            int iG2 = mhk.g(str, '=', 0, iG, 2);
            if (iG2 != iG) {
                int iJ = mhk.j(0, iG2, str);
                String strSubstring2 = str.substring(iJ, mhk.k(iJ, iG2, str));
                if (strSubstring2.length() != 0 && mhk.i(strSubstring2) == -1) {
                    int iJ2 = mhk.j(iG2 + 1, iG, str);
                    String strSubstring3 = str.substring(iJ2, mhk.k(iJ2, iG, str));
                    if (mhk.i(strSubstring3) == -1) {
                        int i2 = iG + 1;
                        int length = str.length();
                        long j = 253402300799999L;
                        boolean z = false;
                        boolean z2 = false;
                        boolean z3 = false;
                        long jQ0 = 253402300799999L;
                        String str2 = null;
                        String strSubstring4 = null;
                        long j2 = -1;
                        boolean z4 = true;
                        String str3 = null;
                        while (true) {
                            if (i2 >= length) {
                                if (j2 == Long.MIN_VALUE) {
                                    j = Long.MIN_VALUE;
                                } else if (j2 != -1) {
                                    long j3 = jCurrentTimeMillis + (j2 <= 9223372036854775L ? j2 * 1000 : Long.MAX_VALUE);
                                    if (j3 >= jCurrentTimeMillis && j3 <= 253402300799999L) {
                                        j = j3;
                                    }
                                } else {
                                    j = jQ0;
                                }
                                String str4 = br6Var.d;
                                if (str2 != null) {
                                    if (!e77.i(str4, str2) && (!edg.w0(str4, str2, false) || str4.charAt((str4.length() - str2.length()) - 1) != '.' || jhk.a.e(str4))) {
                                        oa3Var2 = null;
                                    }
                                    oa3Var = oa3Var2;
                                    break;
                                }
                                str2 = str4;
                                if (str4.length() == str2.length() || vgc.d.a(str2) != null) {
                                    if (strSubstring4 == null || !edg.E0(strSubstring4, "/", false)) {
                                        String strB = br6Var.b();
                                        int iZ0 = xcg.Z0(strB, '/', 0, 6);
                                        strSubstring4 = iZ0 != 0 ? strB.substring(0, iZ0) : "/";
                                    }
                                    oa3Var2 = new oa3(strSubstring2, strSubstring3, j, str2, strSubstring4, z3, z, z2, z4, str3);
                                } else {
                                    oa3Var2 = null;
                                }
                                oa3Var = oa3Var2;
                                break;
                            }
                            int iF = mhk.f(str, c2, i2, length);
                            int iF2 = mhk.f(str, c3, i2, iF);
                            int iJ3 = mhk.j(i2, iF2, str);
                            String strSubstring5 = str.substring(iJ3, mhk.k(iJ3, iF2, str));
                            if (iF2 < iF) {
                                int iJ4 = mhk.j(iF2 + 1, iF, str);
                                strSubstring = str.substring(iJ4, mhk.k(iJ4, iF, str));
                            } else {
                                strSubstring = "";
                            }
                            if (strSubstring5.equalsIgnoreCase("expires")) {
                                try {
                                    jQ0 = q0(strSubstring.length(), strSubstring);
                                    z2 = true;
                                } catch (NumberFormatException | IllegalArgumentException unused) {
                                }
                            } else if (strSubstring5.equalsIgnoreCase("max-age")) {
                                try {
                                    j2 = Long.parseLong(strSubstring);
                                    if (j2 <= 0) {
                                        j2 = Long.MIN_VALUE;
                                    }
                                } catch (NumberFormatException e) {
                                    Pattern patternCompile = Pattern.compile("-?\\d+");
                                    patternCompile.getClass();
                                    if (!patternCompile.matcher(strSubstring).matches()) {
                                        throw e;
                                    }
                                    j2 = edg.E0(strSubstring, "-", false) ? Long.MIN_VALUE : Long.MAX_VALUE;
                                }
                                z2 = true;
                            } else if (strSubstring5.equalsIgnoreCase("domain")) {
                                if (edg.w0(strSubstring, ".", false)) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                String strB2 = jhk.b(xcg.f1(strSubstring, "."));
                                if (strB2 == null) {
                                    throw new IllegalArgumentException();
                                }
                                str2 = strB2;
                                z4 = false;
                            } else if (strSubstring5.equalsIgnoreCase("path")) {
                                strSubstring4 = strSubstring;
                            } else if (strSubstring5.equalsIgnoreCase("secure")) {
                                z3 = true;
                            } else if (strSubstring5.equalsIgnoreCase("httponly")) {
                                z = true;
                            } else if (strSubstring5.equalsIgnoreCase("samesite")) {
                                str3 = strSubstring;
                            }
                            i2 = iF + 1;
                            c2 = ';';
                            c3 = '=';
                        }
                    } else {
                        oa3Var = null;
                    }
                } else {
                    oa3Var = null;
                }
            } else {
                oa3Var = null;
            }
            if (oa3Var != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(oa3Var);
            }
        }
        if (arrayList != null) {
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
            listUnmodifiableList.getClass();
        } else {
            listUnmodifiableList = null;
        }
        return listUnmodifiableList == null ? mp4.q : listUnmodifiableList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(final z9e z9eVar, final String str, final String str2, final String str3, final String str4, final boolean z, final String str5, final bu0 bu0Var, final ev6 ev6Var, qd3 qd3Var, final boolean z2, final et5 et5Var, final vt5 vt5Var, final et5 et5Var2, final et5 et5Var3, final ut5 ut5Var, final gt5 gt5Var, final et5 et5Var4, final gt5 gt5Var2, gt5 gt5Var3, final et5 et5Var5, final et5 et5Var6, gt5 gt5Var4, gt5 gt5Var5, gt5 gt5Var6, et5 et5Var7, final gt5 gt5Var7, final rg5 rg5Var, final boolean z3, final bu0 bu0Var2, uu5 uu5Var, final int i) {
        gt5 gt5Var8;
        gt5 gt5Var9;
        et5 et5Var8;
        gt5 gt5Var10;
        gt5 gt5Var11;
        uu5 uu5Var2;
        byte b2;
        rg5 rg5Var2;
        Object obj;
        byte b3;
        int i2;
        byte b4;
        uu5 uu5Var3;
        boolean z4;
        int i3;
        int i4;
        et5 et5Var9;
        int i5;
        boolean z5;
        uu5 uu5Var4;
        byte b5;
        uu5 uu5Var5;
        e4a e4aVar;
        e4a e4aVar2;
        final qd3 qd3Var2 = qd3Var;
        qub qubVar = qd3Var2.d;
        str2.getClass();
        str3.getClass();
        ev6Var.getClass();
        et5Var.getClass();
        vt5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        ut5Var.getClass();
        gt5Var.getClass();
        et5Var4.getClass();
        gt5Var2.getClass();
        gt5Var3.getClass();
        et5Var5.getClass();
        et5Var6.getClass();
        gt5Var4.getClass();
        gt5Var5.getClass();
        gt5Var6.getClass();
        et5Var7.getClass();
        gt5Var7.getClass();
        uu5Var.k0(-1602859439);
        int i6 = i | (uu5Var.g(z9eVar) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.g(str3) ? 2048 : 1024) | (uu5Var.g(str4) ? 16384 : 8192) | (uu5Var.h(z) ? 131072 : 65536) | (uu5Var.g(str5) ? 1048576 : 524288) | (uu5Var.i(bu0Var) ? 8388608 : 4194304) | (uu5Var.i(ev6Var) ? 67108864 : 33554432) | (uu5Var.i(qd3Var2) ? 536870912 : 268435456);
        int i7 = (uu5Var.h(z2) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.i(vt5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024) | (uu5Var.i(et5Var3) ? 16384 : 8192) | (uu5Var.i(ut5Var) ? 131072 : 65536) | (uu5Var.i(gt5Var) ? 1048576 : 524288) | (uu5Var.i(et5Var4) ? 8388608 : 4194304) | (uu5Var.i(gt5Var2) ? 67108864 : 33554432) | (uu5Var.i(gt5Var3) ? 536870912 : 268435456);
        int i8 = (uu5Var.i(et5Var5) ? (char) 4 : (char) 2) | (uu5Var.i(et5Var6) ? ' ' : (char) 16) | (uu5Var.i(gt5Var4) ? (char) 256 : (char) 128) | (uu5Var.i(gt5Var5) ? (char) 2048 : (char) 1024) | (uu5Var.i(gt5Var6) ? (char) 16384 : (char) 8192) | (uu5Var.i(et5Var7) ? (char) 0 : (char) 0) | (uu5Var.i(gt5Var7) ? (char) 0 : (char) 0) | (uu5Var.g(rg5Var) ? (char) 0 : (char) 0) | (uu5Var.h(z3) ? (char) 0 : (char) 0) | (uu5Var.i(bu0Var2) ? (char) 0 : (char) 0);
        if (uu5Var.Y(i6 & 1, ((i6 & 306783379) == 306783378 && (i7 & 306783379) == 306783378 && (i8 & 306783379) == 306783378) ? false : true)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            boolean z6 = z9eVar == null;
            Object[] objArr = {str};
            boolean z7 = (i6 & 112) == 32;
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (z7 || objT == obj2) {
                b2 = 0;
                objT = new om4(str, b2);
                uu5Var.t0(objT);
            } else {
                b2 = 0;
            }
            e4a e4aVar3 = (e4a) bf3.W(objArr, (et5) objT, uu5Var, b2);
            Object[] objArr2 = {str2};
            boolean z8 = (i6 & 896) == 256;
            Object objT2 = uu5Var.T();
            if (z8 || objT2 == obj2) {
                objT2 = new om4(str2, (byte) 1);
                uu5Var.t0(objT2);
            }
            e4a e4aVar4 = (e4a) bf3.W(objArr2, (et5) objT2, uu5Var, 0);
            Object[] objArr3 = {str3};
            boolean z9 = (i6 & 7168) == 2048;
            Object objT3 = uu5Var.T();
            if (z9 || objT3 == obj2) {
                objT3 = new om4(str3, (byte) 2);
                uu5Var.t0(objT3);
            }
            e4a e4aVar5 = (e4a) bf3.W(objArr3, (et5) objT3, uu5Var, 0);
            uu5Var.i0(1545417034);
            String string = xcg.y1((String) e4aVar3.getValue()).toString();
            if (string.length() == 0) {
                string = ual.d0(R.string.profile_default_name, uu5Var);
            }
            uu5Var.r(false);
            Object objT4 = uu5Var.T();
            bw6 bw6Var = bw6.q;
            ja3 ja3Var = null;
            if (objT4 == obj2) {
                objT4 = tl8.B(z3 ? bw6Var : null);
                uu5Var.t0(objT4);
            }
            final e4a e4aVar6 = (e4a) objT4;
            Object objT5 = uu5Var.T();
            if (objT5 == obj2) {
                objT5 = tl8.B(null);
                uu5Var.t0(objT5);
            }
            final e4a e4aVar7 = (e4a) objT5;
            Object objT6 = uu5Var.T();
            if (objT6 == obj2) {
                objT6 = tl8.B(Boolean.valueOf(bu0Var2 != null));
                uu5Var.t0(objT6);
            }
            final e4a e4aVar8 = (e4a) objT6;
            Object objT7 = uu5Var.T();
            if (objT7 == obj2) {
                objT7 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT7);
            }
            final e4a e4aVar9 = (e4a) objT7;
            Object objT8 = uu5Var.T();
            if (objT8 == obj2) {
                objT8 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT8);
            }
            final e4a e4aVar10 = (e4a) objT8;
            Object objT9 = uu5Var.T();
            if (objT9 == obj2) {
                objT9 = tl8.B(null);
                uu5Var.t0(objT9);
            }
            final e4a e4aVar11 = (e4a) objT9;
            Object objT10 = uu5Var.T();
            if (objT10 == obj2) {
                objT10 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT10);
            }
            final e4a e4aVar12 = (e4a) objT10;
            boolean z10 = (((i8 & 29360128) ^ 12582912) > 8388608 && uu5Var.i(rg5Var)) || (i8 & 12582912) == 8388608;
            Object objT11 = uu5Var.T();
            if (z10 || objT11 == obj2) {
                objT11 = new xg3(rg5Var, e4aVar11, e4aVar12, ja3Var, (byte) 5);
                rg5Var2 = rg5Var;
                uu5Var.t0(objT11);
            } else {
                rg5Var2 = rg5Var;
            }
            jn4.h((ut5) objT11, uu5Var, rg5Var2);
            cz2 cz2Var = f81.B;
            cz2 cz2VarN = ul8.N(686811990, new ag(z6, vt5Var, e4aVar3, e4aVar4, e4aVar5, et5Var), uu5Var);
            uf0 uf0Var = new uf0(qd3Var2, z9eVar, z6, e4aVar6, str4, string, ev6Var, str, e4aVar3, str2, e4aVar4, e4aVar5);
            qd3Var2 = qd3Var2;
            in4.f(et5Var, cz2Var, cz2VarN, null, null, ul8.N(346266147, uf0Var, uu5Var), uu5Var, ((i7 >> 3) & 14) | 197040, 24);
            final bw6 bw6Var2 = (bw6) e4aVar6.getValue();
            if (bw6Var2 == null) {
                uu5Var.i0(667537961);
                uu5Var.r(false);
                obj = obj2;
                i2 = i7;
                e4aVar8 = e4aVar8;
                e4aVar7 = e4aVar7;
                b4 = 4;
            } else {
                uu5Var.i0(667537962);
                pw7 pw7VarW = bn1.w();
                pw7VarW.add(xv6.a);
                if (bw6Var2 == bw6Var) {
                    pw7VarW.add(sv6.a);
                }
                pw7VarW.add(tv6.a);
                qv6 qv6Var = qv6.a;
                if (bw6Var2 == bw6Var && str5 != null) {
                    pw7VarW.add(qv6Var);
                }
                if (bw6Var2 == bw6.t) {
                    pw7VarW.add(uv6.a);
                    pw7VarW.add(new rv6(qubVar));
                    String str6 = qd3Var2.b;
                    if (str6 != null) {
                        pw7VarW.add(new wv6(str6));
                    }
                    if (qd3Var2.e) {
                        pw7VarW.add(qv6Var);
                    }
                }
                if (bw6Var2 == bw6Var ? z : qd3Var2.c) {
                    pw7VarW.add(vv6.a);
                }
                pw7 pw7VarN = bn1.n(pw7VarW);
                Object objT12 = uu5Var.T();
                obj = obj2;
                if (objT12 == obj) {
                    b3 = 1;
                    objT12 = new l94(e4aVar6, b3);
                    uu5Var.t0(objT12);
                } else {
                    b3 = 1;
                }
                et5 et5Var10 = (et5) objT12;
                i2 = i7;
                b4 = 4;
                int i9 = (uu5Var.e(bw6Var2.ordinal()) ? 1 : 0) | ((i2 & 7168) == 2048 ? b3 : (byte) 0) | ((i2 & 57344) == 16384 ? b3 : (byte) 0) | ((i8 & 14) == 4 ? b3 : (byte) 0) | ((i2 & 29360128) == 8388608 ? 1 : 0) | ((i8 & 112) == 32 ? 1 : 0);
                Object objT13 = uu5Var.T();
                if (i9 != 0 || objT13 == obj) {
                    objT13 = new gt5() { // from class: pm4
                        @Override // defpackage.gt5
                        public final Object j(Object obj3) {
                            yv6 yv6Var = (yv6) obj3;
                            yv6Var.getClass();
                            e4aVar6.setValue(null);
                            boolean zEquals = yv6Var.equals(xv6.a);
                            bw6 bw6Var3 = bw6.q;
                            bw6 bw6Var4 = bw6Var2;
                            if (zEquals) {
                                (bw6Var4 == bw6Var3 ? et5Var2 : et5Var3).b();
                            } else if (yv6Var.equals(sv6.a)) {
                                e4aVar8.setValue(Boolean.TRUE);
                            } else if (yv6Var.equals(tv6.a)) {
                                e4aVar7.setValue(bw6Var4);
                            } else if (yv6Var.equals(qv6.a)) {
                                e4aVar12.setValue(Boolean.FALSE);
                                e4aVar11.setValue(bw6Var4);
                            } else if (yv6Var.equals(uv6.a)) {
                                e4aVar9.setValue(Boolean.TRUE);
                            } else if (yv6Var instanceof rv6) {
                                e4aVar10.setValue(Boolean.TRUE);
                            } else if (yv6Var instanceof wv6) {
                                et5Var5.b();
                            } else {
                                if (!yv6Var.equals(vv6.a)) {
                                    qp3.c();
                                    return null;
                                }
                                (bw6Var4 == bw6Var3 ? et5Var4 : et5Var6).b();
                            }
                            return woi.a;
                        }
                    };
                    uu5Var.t0(objT13);
                }
                cs4.u(bw6Var2, pw7VarN, et5Var10, (gt5) objT13, uu5Var, 384);
                uu5Var.r(false);
            }
            if (((Boolean) e4aVar8.getValue()).booleanValue()) {
                uu5Var.i0(669057737);
                bu0 bu0Var3 = bu0Var2 == null ? bu0Var : bu0Var2;
                Object objT14 = uu5Var.T();
                if (objT14 == obj) {
                    objT14 = new l94(e4aVar8, (byte) 2);
                    uu5Var.t0(objT14);
                }
                et5 et5Var11 = (et5) objT14;
                boolean z11 = (i2 & 458752) == 131072;
                Object objT15 = uu5Var.T();
                if (z11 || objT15 == obj) {
                    objT15 = new qm4(ut5Var, e4aVar8, (byte) 0);
                    uu5Var.t0(objT15);
                }
                ut5 ut5Var2 = (ut5) objT15;
                boolean z12 = (i8 & 3670016) == 1048576;
                Object objT16 = uu5Var.T();
                if (z12 || objT16 == obj) {
                    objT16 = new fp2(gt5Var7, e4aVar8, b4);
                    uu5Var.t0(objT16);
                }
                i3 = 131072;
                au0.c(z2, bu0Var3, et5Var11, ut5Var2, (gt5) objT16, uu5Var, (i2 & 14) | 384);
                uu5Var3 = uu5Var;
                z4 = false;
                uu5Var3.r(false);
            } else {
                uu5Var3 = uu5Var;
                z4 = false;
                i3 = 131072;
                uu5Var3.i0(669495953);
                uu5Var3.r(false);
            }
            bw6 bw6Var3 = (bw6) e4aVar7.getValue();
            if (bw6Var3 == null) {
                uu5Var3.i0(669519202);
                uu5Var3.r(z4);
            } else {
                uu5Var3.i0(669519203);
                Object objT17 = uu5Var3.T();
                if (objT17 == obj) {
                    objT17 = new l94(e4aVar7, (byte) 3);
                    uu5Var3.t0(objT17);
                }
                et5 et5Var12 = (et5) objT17;
                boolean zE = uu5Var3.e(bw6Var3.ordinal()) | ((i2 & 3670016) == 1048576) | ((234881024 & i2) == 67108864);
                Object objT18 = uu5Var3.T();
                if (zE || objT18 == obj) {
                    i4 = 6;
                    e4a e4aVar13 = e4aVar7;
                    et5Var9 = et5Var12;
                    Object mfVar = new mf((byte) 10, gt5Var, (Object) bw6Var3, (Object) gt5Var2, (Object) e4aVar13);
                    uu5Var3.t0(mfVar);
                    objT18 = mfVar;
                } else {
                    i4 = 6;
                    et5Var9 = et5Var12;
                }
                gq4.s(et5Var9, (gt5) objT18, null, uu5Var3, i4);
                z4 = false;
                uu5Var3.r(false);
            }
            bw6 bw6Var4 = (bw6) e4aVar11.getValue();
            if (bw6Var4 == null) {
                uu5Var3.i0(669819592);
                uu5Var3.r(z4);
                gt5Var8 = gt5Var5;
                gt5Var9 = gt5Var6;
                et5Var8 = et5Var7;
                uu5Var5 = uu5Var3;
                i5 = i8;
            } else {
                uu5Var3.i0(669819593);
                String str7 = bw6Var4 == bw6Var ? str5 : qd3Var2.a;
                if (str7 != null) {
                    uu5Var3.i0(197595155);
                    ev6 ev6Var2 = bw6Var4 == bw6Var ? ev6Var : qd3Var2.f;
                    boolean z13 = (i8 & 458752) == i3;
                    Object objT19 = uu5Var3.T();
                    if (z13 || objT19 == obj) {
                        et5Var8 = et5Var7;
                        objT19 = new u01((byte) 14, e4aVar12, (Object) et5Var8, (Object) e4aVar11);
                        uu5Var3.t0(objT19);
                    } else {
                        et5Var8 = et5Var7;
                    }
                    et5 et5Var13 = (et5) objT19;
                    i5 = i8;
                    boolean zE2 = uu5Var3.e(bw6Var4.ordinal()) | ((i5 & 7168) == 2048) | ((i5 & 57344) == 16384);
                    Object objT20 = uu5Var3.T();
                    if (zE2 || objT20 == obj) {
                        gt5Var8 = gt5Var5;
                        gt5Var9 = gt5Var6;
                        b5 = 0;
                        objT20 = new sm4(bw6Var4, gt5Var8, gt5Var9, b5);
                        uu5Var3.t0(objT20);
                    } else {
                        gt5Var8 = gt5Var5;
                        gt5Var9 = gt5Var6;
                        b5 = 0;
                    }
                    boolean z14 = b5;
                    rib.a(str7, bw6Var4, ev6Var2, et5Var13, (gt5) objT20, uu5Var, 0);
                    uu5 uu5Var6 = uu5Var;
                    uu5Var6.r(z14);
                    uu5Var4 = uu5Var6;
                    z5 = z14;
                } else {
                    gt5Var8 = gt5Var5;
                    gt5Var9 = gt5Var6;
                    et5Var8 = et5Var7;
                    uu5 uu5Var7 = uu5Var3;
                    i5 = i8;
                    z5 = false;
                    uu5Var7.i0(198209234);
                    uu5Var7.r(false);
                    uu5Var4 = uu5Var7;
                }
                uu5Var4.r(z5);
                uu5Var5 = uu5Var4;
            }
            if (((Boolean) e4aVar10.getValue()).booleanValue()) {
                uu5Var5.i0(670597538);
                Object objT21 = uu5Var5.T();
                if (objT21 == obj) {
                    e4aVar2 = e4aVar10;
                    objT21 = new l94(e4aVar2, (byte) 8);
                    uu5Var5.t0(objT21);
                } else {
                    e4aVar2 = e4aVar10;
                }
                et5 et5Var14 = (et5) objT21;
                boolean z15 = (i5 & 896) == 256;
                Object objT22 = uu5Var5.T();
                if (z15 || objT22 == obj) {
                    gt5Var11 = gt5Var4;
                    objT22 = new fp2(gt5Var11, e4aVar2, (byte) 5);
                    uu5Var5.t0(objT22);
                } else {
                    gt5Var11 = gt5Var4;
                }
                hoe.g(qubVar, et5Var14, (gt5) objT22, uu5Var5, 48);
                uu5Var5.r(false);
            } else {
                gt5Var11 = gt5Var4;
                uu5Var5.i0(670827217);
                uu5Var5.r(false);
            }
            if (((Boolean) e4aVar9.getValue()).booleanValue()) {
                uu5Var5.i0(670857442);
                String str8 = qd3Var2.g;
                Object objT23 = uu5Var5.T();
                if (objT23 == obj) {
                    e4aVar = e4aVar9;
                    objT23 = new l94(e4aVar, (byte) 9);
                    uu5Var5.t0(objT23);
                } else {
                    e4aVar = e4aVar9;
                }
                et5 et5Var15 = (et5) objT23;
                boolean z16 = (i2 & 1879048192) == 536870912;
                Object objT24 = uu5Var5.T();
                if (z16 || objT24 == obj) {
                    gt5Var10 = gt5Var3;
                    objT24 = new fp2(gt5Var10, e4aVar, (byte) 6);
                    uu5Var5.t0(objT24);
                } else {
                    gt5Var10 = gt5Var3;
                }
                yy1.m(str8, et5Var15, (gt5) objT24, null, uu5Var5, 48);
                uu5Var5.r(false);
                uu5Var2 = uu5Var5;
            } else {
                gt5Var10 = gt5Var3;
                uu5Var5.i0(671087121);
                uu5Var5.r(false);
                uu5Var2 = uu5Var5;
            }
        } else {
            gt5Var8 = gt5Var5;
            gt5Var9 = gt5Var6;
            et5Var8 = et5Var7;
            gt5Var10 = gt5Var3;
            gt5Var11 = gt5Var4;
            uu5 uu5Var8 = uu5Var;
            uu5Var8.b0();
            uu5Var2 = uu5Var8;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final gt5 gt5Var12 = gt5Var11;
            final gt5 gt5Var13 = gt5Var10;
            final et5 et5Var16 = et5Var8;
            final gt5 gt5Var14 = gt5Var8;
            final gt5 gt5Var15 = gt5Var9;
            f0dVarW.d = new ut5(str, str2, str3, str4, z, str5, bu0Var, ev6Var, qd3Var2, z2, et5Var, vt5Var, et5Var2, et5Var3, ut5Var, gt5Var, et5Var4, gt5Var2, gt5Var13, et5Var5, et5Var6, gt5Var12, gt5Var14, gt5Var15, et5Var16, gt5Var7, rg5Var, z3, bu0Var2, i) { // from class: tm4
                public final /* synthetic */ ev6 A;
                public final /* synthetic */ qd3 B;
                public final /* synthetic */ boolean C;
                public final /* synthetic */ et5 D;
                public final /* synthetic */ vt5 E;
                public final /* synthetic */ et5 F;
                public final /* synthetic */ et5 G;
                public final /* synthetic */ ut5 H;
                public final /* synthetic */ gt5 I;
                public final /* synthetic */ et5 J;
                public final /* synthetic */ gt5 K;
                public final /* synthetic */ gt5 L;
                public final /* synthetic */ et5 M;
                public final /* synthetic */ et5 N;
                public final /* synthetic */ gt5 O;
                public final /* synthetic */ gt5 P;
                public final /* synthetic */ gt5 Q;
                public final /* synthetic */ et5 R;
                public final /* synthetic */ gt5 S;
                public final /* synthetic */ rg5 T;
                public final /* synthetic */ boolean U;
                public final /* synthetic */ bu0 V;
                public final /* synthetic */ String t;
                public final /* synthetic */ String u;
                public final /* synthetic */ String v;
                public final /* synthetic */ String w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ String y;
                public final /* synthetic */ bu0 z;

                @Override // defpackage.ut5
                public final Object p(Object obj3, Object obj4) {
                    ((Integer) obj4).getClass();
                    int iK = nal.K(1073741825);
                    hz1.q(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, this.S, this.T, this.U, this.V, (uu5) obj3, iK);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x009a  */
    public static long q0(int i, String str) {
        int iW = W(0, i, str, false);
        Matcher matcher = oa3.n.matcher(str);
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int iU0 = -1;
        int i5 = -1;
        int i6 = -1;
        while (iW < i) {
            int iW2 = W(iW + 1, i, str, true);
            matcher.region(iW, iW2);
            if (i3 == -1 && matcher.usePattern(oa3.n).matches()) {
                String strGroup = matcher.group(1);
                strGroup.getClass();
                i3 = Integer.parseInt(strGroup);
                String strGroup2 = matcher.group(2);
                strGroup2.getClass();
                i5 = Integer.parseInt(strGroup2);
                String strGroup3 = matcher.group(3);
                strGroup3.getClass();
                i6 = Integer.parseInt(strGroup3);
            } else if (i4 == -1 && matcher.usePattern(oa3.m).matches()) {
                String strGroup4 = matcher.group(1);
                strGroup4.getClass();
                i4 = Integer.parseInt(strGroup4);
            } else if (iU0 == -1) {
                Pattern pattern = oa3.l;
                if (matcher.usePattern(pattern).matches()) {
                    String strGroup5 = matcher.group(1);
                    strGroup5.getClass();
                    Locale locale = Locale.US;
                    locale.getClass();
                    String lowerCase = strGroup5.toLowerCase(locale);
                    lowerCase.getClass();
                    String strPattern = pattern.pattern();
                    strPattern.getClass();
                    iU0 = xcg.U0(strPattern, lowerCase, 0, false, 6) / 4;
                } else if (i2 != -1 && matcher.usePattern(oa3.k).matches()) {
                    String strGroup6 = matcher.group(1);
                    strGroup6.getClass();
                    i2 = Integer.parseInt(strGroup6);
                }
            } else if (i2 != -1) {
            }
            iW = W(iW2 + 1, i, str, false);
        }
        if (70 <= i2 && i2 < 100) {
            i2 += 1900;
        }
        if (i2 >= 0 && i2 < 70) {
            i2 += 2000;
        }
        if (i2 < 1601) {
            ds.i("Failed requirement.");
            return 0L;
        }
        if (iU0 == -1) {
            ds.i("Failed requirement.");
            return 0L;
        }
        if (1 > i4 || i4 >= 32) {
            ds.i("Failed requirement.");
            return 0L;
        }
        if (i3 < 0 || i3 >= 24) {
            ds.i("Failed requirement.");
            return 0L;
        }
        if (i5 < 0 || i5 >= 60) {
            ds.i("Failed requirement.");
            return 0L;
        }
        if (i6 < 0 || i6 >= 60) {
            ds.i("Failed requirement.");
            return 0L;
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(ohk.a);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i2);
        gregorianCalendar.set(2, iU0 - 1);
        gregorianCalendar.set(5, i4);
        gregorianCalendar.set(11, i3);
        gregorianCalendar.set(12, i5);
        gregorianCalendar.set(13, i6);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public static final void r(String str, String str2, ev6 ev6Var, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-2094930042);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.i(ev6Var) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarP = ttf.p(pr9Var, 88.0f);
            rg1 rg1Var = xe8.u;
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarP);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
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
            sr9 sr9VarP2 = ttf.p(pr9Var, 88.0f);
            jhd jhdVar = khd.a;
            sr9 sr9VarQ = ayc.q(dtk.g(sr9VarP2, jhdVar), false, null, new hgd(0), et5Var, 11);
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarQ);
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
            v76.d(str, null, ayc.o0(250, 0, null, 6), "avatarSwap", ul8.N(1736102096, new nb(str2, ev6Var, (byte) 21), uu5Var2), uu5Var2, (i2 & 14) | 28032, 2);
            uu5Var2.r(true);
            zk4 zk4Var = sl8.a;
            gjg.c(et5Var, ttf.p(yn1.a.a(pr9Var, xe8.C), 26.0f), false, jhdVar, ((pl8) uu5Var2.k(zk4Var)).a.c, 0L, 0.0f, 0.0f, h8e.c(2.0f, ((pl8) uu5Var2.k(zk4Var)).a.I), null, f81.D, uu5Var2, 6, 740);
            uu5Var2 = uu5Var2;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new aj((byte) 21, i, (Object) str, (Object) str2, (Object) ev6Var, (Object) et5Var);
        }
    }

    public static final dab r0(x44 x44Var) {
        return b9g.a(x44Var.x, b9g.c(x44Var.c().b != null, x44Var.c().c != null), x44Var.w);
    }

    public static final void s(z9e z9eVar, uu5 uu5Var, int i) {
        z9e z9eVar2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1412724354);
        int i2 = i | (uu5Var2.g(z9eVar) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            lsi lsiVar = (lsi) uu5Var2.k(x13.o);
            sr9 sr9VarH = b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.f(pr9.q, 1.0f));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarI0 = leg.I0(16.0f, 12.0f, 8.0f, 4.0f, v76.w(sr9VarH, ((pl8) uu5Var2.k(zk4Var)).a.G, qt.e));
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarI0);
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
            r4h.b(ual.e0(R.string.edit_profile_managed_by, new Object[]{z9eVar.a}, uu5Var2), null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            boolean zI = uu5Var2.i(lsiVar) | ((i2 & 14) == 4);
            Object objT = uu5Var2.T();
            if (zI || objT == a13.a) {
                z9eVar2 = z9eVar;
                objT = new m12(lsiVar, z9eVar2, (byte) 18);
                uu5Var2.t0(objT);
            } else {
                z9eVar2 = z9eVar;
            }
            rpe.y((et5) objT, new tk6(xe8.I), false, null, null, null, ul8.N(2022211951, new t6((Object) z9eVar2, (byte) 13), uu5Var2), uu5Var2, 805306368, 508);
            uu5Var2.r(true);
        } else {
            z9eVar2 = z9eVar;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f6(z9eVar2, i, (byte) 26);
        }
    }

    public static final void s0(god godVar, float[] fArr) {
        if (fArr.length < 6) {
            return;
        }
        godVar.e(fArr[0], fArr[1]);
        s47 s47VarY = zsk.Y(zsk.b0(2, fArr.length), 2);
        int i = s47VarY.q;
        int i2 = s47VarY.t;
        int i3 = s47VarY.u;
        if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
            while (true) {
                godVar.d(fArr[i], fArr[i + 1]);
                if (i == i2) {
                    break;
                } else {
                    i += i3;
                }
            }
        }
        godVar.m();
    }

    public static final void t(int i, uu5 uu5Var) {
        uu5 uu5Var2;
        uu5Var.k0(-2035202726);
        if (uu5Var.Y(i & 1, i != 0)) {
            uu5Var2 = uu5Var;
            c30 c30VarC = et9.c(3, 800, 0L, false, uu5Var2, 54, 12);
            long j = ((pl8) uu5Var2.k(sl8.a)).a.w;
            sr9 sr9VarP = ttf.p(pr9.q, 8.0f);
            boolean zF = uu5Var2.f(j) | uu5Var2.g(c30VarC);
            Object objT = uu5Var2.T();
            if (zF || objT == a13.a) {
                objT = new y52(j, c30VarC);
                uu5Var2.t0(objT);
            }
            tn1.a(0, uu5Var2, bv3.r(sr9VarP, (gt5) objT));
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nz(i, (byte) 20);
        }
    }

    public static final void t0(god godVar, float f, float f2, float f3, float f4, float f5, float f6) {
        float[] fArr = new float[36];
        for (int i = 0; i < 9; i++) {
            float f7 = i / 8.0f;
            float fD = lra.D(f7, 0.75f, 0.25f, ((float) Math.sin(lra.D(f7, 0.8f, 0.12f, 3.1415927f))) * f6);
            int i2 = i << 1;
            double D = lra.D(f5, f7, f4, 0.017453292f);
            float f8 = f3 + fD;
            fArr[i2] = (((float) Math.cos(D)) * f8) + f;
            fArr[i2 + 1] = (((float) Math.sin(D)) * f8) + f2;
            int i3 = (17 - i) << 1;
            float f9 = f3 - (fD * 0.6f);
            fArr[i3] = (((float) Math.cos(D)) * f9) + f;
            fArr[i3 + 1] = (((float) Math.sin(D)) * f9) + f2;
        }
        godVar.i(fArr, true, 0.8f);
    }

    public static final void u(btg btgVar, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        uu5 uu5Var2 = uu5Var;
        int i3 = btgVar.a;
        uu5Var2.k0(182380532);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var2.i(btgVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.g(sr9Var) ? 32 : 16;
        }
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            sr9 sr9VarF0 = leg.F0(v76.w(b3.h(16.0f, 16.0f, 16.0f, 16.0f, leg.G0(ttf.f(sr9Var, 1.0f), 16.0f, 8.0f)), wl2.c(0.5f, akd.n(uu5Var2).c), qt.e), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z) {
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
            jw6 jw6VarJ = cs4.J();
            pr9 pr9Var = pr9.q;
            rs6.a(jw6VarJ, null, ttf.p(pr9Var, 32.0f), akd.n(uu5Var2).a, uu5Var2, 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var2, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, xj7VarH);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            r4h.b(ual.d0(R.string.sync_refresh_finished_title, uu5Var2), null, akd.n(uu5Var2).q, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).h, uu5Var, 1572864, 0, 131002);
            int i4 = btgVar.b;
            r4h.b(ual.e0(R.string.sync_refresh_finished_partial, new Object[]{Integer.valueOf(i3), Integer.valueOf(i3 + i4), Integer.valueOf(i4)}, uu5Var), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40((Object) btgVar, (Object) sr9Var, i, (byte) 6);
        }
    }

    public static final void u0(god godVar, float[] fArr, float f) {
        int length = fArr.length / 2;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            int i3 = i << 1;
            float f2 = fArr[i3];
            float f3 = fArr[i3 + 1];
            int i4 = (((i + length) - 1) % length) << 1;
            float f4 = f2 - fArr[i4];
            float f5 = f3 - fArr[i4 + 1];
            int i5 = (i2 % length) << 1;
            float f6 = fArr[i5] - f2;
            float f7 = fArr[i5 + 1] - f3;
            float fSqrt = (float) Math.sqrt((f5 * f5) + (f4 * f4));
            if (fSqrt < 0.001f) {
                fSqrt = 0.001f;
            }
            float fSqrt2 = (float) Math.sqrt((f7 * f7) + (f6 * f6));
            float f8 = fSqrt2 >= 0.001f ? fSqrt2 : 0.001f;
            float fMin = Math.min(f, fSqrt / 2.0f);
            float fMin2 = Math.min(f, f8 / 2.0f);
            if (i == 0) {
                godVar.e(b3.B(f4, fSqrt, fMin, f2), b3.B(f5, fSqrt, fMin, f3));
            } else {
                godVar.d(b3.B(f4, fSqrt, fMin, f2), b3.B(f5, fSqrt, fMin, f3));
            }
            godVar.h(f2, f3, ((f6 / f8) * fMin2) + f2, ((f7 / f8) * fMin2) + f3);
            i = i2;
        }
        godVar.m();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005d  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x006a  */
    /* JADX WARN: Code duplicated, block: B:36:0x006d  */
    /* JADX WARN: Code duplicated, block: B:39:0x008e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0094  */
    /* JADX WARN: Code duplicated, block: B:42:0x0109  */
    /* JADX WARN: Code duplicated, block: B:45:0x0113  */
    /* JADX WARN: Code duplicated, block: B:47:? A[RETURN, SYNTHETIC] */
    public static final void v(euh euhVar, et5 et5Var, sr9 sr9Var, float f, uu5 uu5Var, int i, int i2) {
        float f2;
        boolean z;
        float f3;
        f0d f0dVarW;
        float f4;
        uu5 uu5Var2 = uu5Var;
        euhVar.getClass();
        et5Var.getClass();
        uu5Var2.k0(575415194);
        int i3 = (uu5Var2.i(euhVar) ? 4 : 2) | i | (uu5Var2.i(et5Var) ? 32 : 16);
        if ((i & 384) == 0) {
            i3 |= uu5Var2.g(sr9Var) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                f2 = f;
                i3 |= uu5Var2.d(f2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i3 & 1, z)) {
                if (i4 != 0) {
                    f4 = 96.0f;
                } else {
                    f4 = f2;
                }
                wa9 wa9VarC = tn1.c(xe8.u, false);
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
                tl8.P(akd.y, uu5Var2, wa9VarC);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                float f5 = f4;
                i(euhVar, false, null, 180.0f, f5, uu5Var2, (i3 & 14) | 3120 | ((i3 << 3) & 57344), 4);
                ick.g(et5Var, ttf.p(leg.F0(yn1.a.a(pr9.q, xe8.w), 4.0f), 24.0f), false, bki.H(wl2.c(0.6f, -72057594037927936L), uu5Var2, 12), null, null, lyb.i, uu5Var, ((i3 >> 3) & 14) | 1572864, 52);
                uu5Var2 = uu5Var;
                uu5Var2.r(true);
                f3 = f5;
            } else {
                uu5Var2.b0();
                f3 = f2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new yo2(euhVar, et5Var, sr9Var, f3, i, i2);
            }
        }
        i3 |= 3072;
        f2 = f;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i3 & 1, z)) {
            if (i4 != 0) {
                f4 = 96.0f;
            } else {
                f4 = f2;
            }
            wa9 wa9VarC2 = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9Var);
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
            float f6 = f4;
            i(euhVar, false, null, 180.0f, f6, uu5Var2, (i3 & 14) | 3120 | ((i3 << 3) & 57344), 4);
            ick.g(et5Var, ttf.p(leg.F0(yn1.a.a(pr9.q, xe8.w), 4.0f), 24.0f), false, bki.H(wl2.c(0.6f, -72057594037927936L), uu5Var2, 12), null, null, lyb.i, uu5Var, ((i3 >> 3) & 14) | 1572864, 52);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            f3 = f6;
        } else {
            uu5Var2.b0();
            f3 = f2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yo2(euhVar, et5Var, sr9Var, f3, i, i2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    public static final void w(ctg ctgVar, wv0 wv0Var, boolean z, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        wv0 wv0Var2;
        Object obj;
        uu5 uu5Var2;
        long jC;
        long j;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        ?? r3;
        et5 et5Var;
        pr9 pr9Var;
        long j2;
        uu5 uu5Var3;
        float f;
        String strL;
        int iX;
        String strD0;
        uu5 uu5Var4;
        uu5 uu5Var5;
        uu5 uu5Var6;
        uu5 uu5Var7 = uu5Var;
        uu5Var7.k0(429679576);
        if ((i & 6) == 0) {
            i2 = (uu5Var7.i(ctgVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var7.e(wv0Var.ordinal()) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var7.h(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var7.g(sr9Var) ? 2048 : 1024;
        }
        if (uu5Var7.Y(i2 & 1, (i2 & 1171) != 1170)) {
            kqc kqcVar = ctgVar.g;
            cng cngVar = ctgVar.a;
            int i3 = ctgVar.e;
            boolean z2 = kqcVar != null && kqcVar.b > 0;
            if (z2) {
                uu5Var7.i0(1582024753);
                uu5Var7.r(false);
                j = -7229288952627200L;
                jC = wl2.c(0.15f, -7229288952627200L);
                uu5Var7.i0(1582204677);
            } else {
                uu5Var7.i0(1582087869);
                egc egcVar = sl8.a;
                jC = wl2.c(0.5f, ((pl8) uu5Var7.k(egcVar)).a.c);
                uu5Var7.r(false);
                uu5Var7.i0(1582247705);
                j = ((pl8) uu5Var7.k(egcVar)).a.a;
            }
            uu5Var7.r(false);
            sr9 sr9VarF0 = leg.F0(v76.w(b3.h(16.0f, 16.0f, 16.0f, 16.0f, leg.G0(ttf.f(sr9Var, 1.0f), 16.0f, 8.0f)), jC, qt.e), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var7, 48);
            int iHashCode = Long.hashCode(uu5Var7.U);
            scb scbVarM = uu5Var7.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var7, sr9VarF0);
            u03.d.getClass();
            uu5Var7.m0();
            boolean z3 = uu5Var7.T;
            et5 et5Var2 = ci7.l0;
            if (z3) {
                uu5Var7.l(et5Var2);
            } else {
                uu5Var7.w0();
            }
            e00 e00Var4 = akd.y;
            tl8.P(e00Var4, uu5Var7, xhdVarA);
            e00 e00Var5 = akd.x;
            tl8.P(e00Var5, uu5Var7, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var6 = akd.z;
            tl8.P(e00Var6, uu5Var7, numValueOf);
            tl8.K(uu5Var7);
            e00 e00Var7 = akd.w;
            tl8.P(e00Var7, uu5Var7, sr9VarF1);
            pr9 pr9Var2 = pr9.q;
            sr9 sr9VarP = ttf.p(pr9Var2, 32.0f);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var7.U);
            scb scbVarM2 = uu5Var7.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var7, sr9VarP);
            uu5Var7.m0();
            if (uu5Var7.T) {
                uu5Var7.l(et5Var2);
            } else {
                uu5Var7.w0();
            }
            tl8.P(e00Var4, uu5Var7, wa9VarC);
            tl8.P(e00Var5, uu5Var7, scbVarM2);
            tb2.x(iHashCode2, uu5Var7, e00Var6, uu5Var7);
            tl8.P(e00Var7, uu5Var7, sr9VarF2);
            if (z2) {
                uu5Var7.i0(503285662);
                long j3 = j;
                e00Var = e00Var5;
                e00Var2 = e00Var7;
                rs6.b(ck7.O(R.drawable.ic_hourglass, 0, uu5Var7), null, ttf.p(pr9Var2, 24.0f), j3, uu5Var7, 56);
                uu5Var7.r(false);
                j2 = j3;
                pr9Var = pr9Var2;
                r3 = 0;
                e00Var3 = e00Var6;
                et5Var = et5Var2;
                uu5Var3 = uu5Var7;
            } else {
                e00Var = e00Var5;
                e00Var2 = e00Var7;
                uu5Var7.i0(503582115);
                e00Var3 = e00Var6;
                r3 = 0;
                et5Var = et5Var2;
                pr9Var = pr9Var2;
                r4c.a(ttf.p(pr9Var2, 28.0f), j, 3.0f, 0L, 0, 0.0f, uu5Var, 390, 56);
                j2 = j;
                uu5 uu5Var8 = uu5Var;
                uu5Var8.r(false);
                uu5Var3 = uu5Var8;
            }
            uu5Var3.r(true);
            ayc.k(uu5Var3, ttf.t(pr9Var, 16.0f));
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var3, r3);
            int iHashCode3 = Long.hashCode(uu5Var3.U);
            scb scbVarM3 = uu5Var3.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var3, xj7Var);
            uu5Var3.m0();
            if (uu5Var3.T) {
                uu5Var3.l(et5Var);
            } else {
                uu5Var3.w0();
            }
            tl8.P(e00Var4, uu5Var3, bo2VarA);
            tl8.P(e00Var, uu5Var3, scbVarM3);
            tb2.x(iHashCode3, uu5Var3, e00Var3, uu5Var3);
            tl8.P(e00Var2, uu5Var3, sr9VarF3);
            if (z2) {
                uu5Var3.i0(-449486013);
                f = 1.0f;
                r4h.b(ual.d0(R.string.sync_rate_limited_title, uu5Var3), null, akd.n(uu5Var3).q, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).h, uu5Var, 1572864, 0, 131002);
                long j4 = kqcVar.b;
                r4h.b(ual.V(R.plurals.rate_limited_seconds_plural, (int) j4, new Object[]{Long.valueOf(j4)}, uu5Var), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).l, uu5Var, 0, 24960, 110586);
                uu5 uu5Var9 = uu5Var;
                uu5Var9.r(r3);
                obj = ctgVar;
                wv0Var2 = wv0Var;
                uu5Var5 = uu5Var9;
            } else {
                f = 1.0f;
                uu5Var3.i0(-448602885);
                if (z) {
                    uu5Var3.i0(-448486201);
                    wv0Var2 = wv0Var;
                    strL = ual.e0(R.string.syncing_with_backend, new Object[]{e77.n(wv0Var2, uu5Var3)}, uu5Var3);
                    uu5Var3.r(r3);
                } else {
                    wv0Var2 = wv0Var;
                    strL = cg5.l(uu5Var3, -448357210, R.string.syncing_library_local, uu5Var3, r3);
                }
                r4h.b(strL, null, akd.n(uu5Var3).q, null, 0L, null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var3).h, uu5Var, 1572864, 0, 131002);
                String strD1 = ual.d0(e77.x(r17), uu5Var);
                Integer numValueOf2 = Integer.valueOf(cngVar.q);
                cng.t.getClass();
                r4h.b(cg5.m(ual.e0(R.string.sync_step_progress, new Object[]{numValueOf2, Integer.valueOf(cng.u)}, uu5Var), " – ", strD1), null, akd.n(uu5Var).s, null, 0L, null, po5.y, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).l, uu5Var, 1572864, 24960, 110522);
                uu5 uu5Var10 = uu5Var;
                nlg nlgVar = ctgVar.b;
                if (nlgVar == null) {
                    uu5Var10.i0(-447377704);
                    uu5Var10.r(r3);
                    strD0 = null;
                } else {
                    uu5Var10.i0(-447377703);
                    if (nlgVar instanceof llg) {
                        rmg rmgVar = ((llg) nlgVar).q;
                        rmgVar.getClass();
                        switch (rmgVar.ordinal()) {
                            case 0:
                                iX = R.string.sync_op_add_watchlist;
                                break;
                            case 1:
                                iX = R.string.sync_op_remove_watchlist;
                                break;
                            case 2:
                                iX = R.string.sync_op_add_history;
                                break;
                            case 3:
                            case 4:
                                iX = R.string.sync_op_remove_history;
                                break;
                            case 5:
                                iX = R.string.sync_op_add_rating;
                                break;
                            case 6:
                                iX = R.string.sync_op_remove_rating;
                                break;
                            case 7:
                            case 9:
                                iX = R.string.sync_op_like_comment;
                                break;
                            case 8:
                            case 10:
                                iX = R.string.sync_op_unlike_comment;
                                break;
                            case 11:
                                iX = R.string.sync_op_create_list;
                                break;
                            case 12:
                                iX = R.string.sync_op_update_list;
                                break;
                            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                iX = R.string.sync_op_delete_list;
                                break;
                            case 14:
                                iX = R.string.sync_op_add_list_item;
                                break;
                            case 15:
                                iX = R.string.sync_op_remove_list_item;
                                break;
                            case 16:
                                iX = R.string.sync_op_reorder_list;
                                break;
                            case 17:
                                iX = R.string.sync_op_add_hidden;
                                break;
                            case 18:
                                iX = R.string.sync_op_remove_hidden;
                                break;
                            case 19:
                                iX = R.string.sync_op_add_note;
                                break;
                            case 20:
                                iX = R.string.sync_op_update_note;
                                break;
                            case 21:
                                iX = R.string.sync_op_delete_note;
                                break;
                            case 22:
                                iX = R.string.sync_op_like_list;
                                break;
                            case 23:
                                iX = R.string.sync_op_unlike_list;
                                break;
                            case 24:
                                iX = R.string.sync_op_follow_list;
                                break;
                            case 25:
                                iX = R.string.sync_op_unfollow_list;
                                break;
                            case 26:
                                iX = R.string.sync_op_add_collection;
                                break;
                            case 27:
                                iX = R.string.sync_op_remove_collection;
                                break;
                            case 28:
                                iX = R.string.sync_op_add_favourite;
                                break;
                            case 29:
                                iX = R.string.sync_op_remove_favourite;
                                break;
                            case 30:
                                iX = R.string.sync_op_reorder_favourites;
                                break;
                            case 31:
                                iX = R.string.sync_op_create_smart_list;
                                break;
                            case 32:
                                iX = R.string.sync_op_update_smart_list;
                                break;
                            case 33:
                                iX = R.string.sync_op_delete_smart_list;
                                break;
                            case 34:
                                iX = R.string.sync_op_create_saved_filter;
                                break;
                            case 35:
                                iX = R.string.sync_op_update_saved_filter;
                                break;
                            case 36:
                                iX = R.string.sync_op_delete_saved_filter;
                                break;
                            case 37:
                                iX = R.string.sync_op_scrobble_stop;
                                break;
                            case 38:
                                iX = R.string.sync_op_untrack_show;
                                break;
                            default:
                                qp3.c();
                                return;
                        }
                    } else if (nlgVar instanceof mlg) {
                        iX = e77.x(cng.v);
                    } else if (nlgVar == klg.q) {
                        iX = R.string.sync_category_shows;
                    } else if (nlgVar == klg.t) {
                        iX = R.string.sync_category_movies;
                    } else if (nlgVar == klg.u) {
                        iX = R.string.sync_category_lists;
                    } else if (nlgVar == klg.v) {
                        iX = R.string.watchlist;
                    } else if (nlgVar == klg.w) {
                        iX = R.string.ratings;
                    } else {
                        if (nlgVar != klg.x) {
                            qp3.c();
                            return;
                        }
                        iX = R.string.notes;
                    }
                    strD0 = ual.d0(iX, uu5Var10);
                    uu5Var10.r(r3);
                }
                if (strD0 == null) {
                    strD0 = ctgVar.c;
                }
                if (strD0 != null || r19 > 0) {
                    uu5Var10.i0(-447221401);
                    String strE0 = ual.e0(R.string.sync_items_progress, new Object[]{Integer.valueOf(ctgVar.d), Integer.valueOf((int) r19)}, uu5Var10);
                    StringBuilder sb = new StringBuilder();
                    if (strD0 != null) {
                        sb.append(strD0);
                    }
                    if (r19 > 0) {
                        if (strD0 != null) {
                            sb.append(" · ");
                        }
                        sb.append(strE0);
                    }
                    String str = ctgVar.f;
                    if (str != null) {
                        sb.append(" – ".concat(str));
                    }
                    obj = ctgVar;
                    r4h.b(sb.toString(), null, wl2.c(0.8f, akd.n(uu5Var10).s), null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var10).l, uu5Var, 0, 24960, 110586);
                    uu5 uu5Var11 = uu5Var;
                    uu5Var11.r(r3);
                    uu5Var4 = uu5Var11;
                } else {
                    uu5Var10.i0(-446240220);
                    uu5Var10.r(r3);
                    obj = ctgVar;
                    uu5Var4 = uu5Var10;
                }
                uu5Var4.r(r3);
                uu5Var5 = uu5Var4;
            }
            ayc.k(uu5Var5, ttf.h(pr9Var, 8.0f));
            if (i3 <= 0 || z2) {
                uu5Var5.i0(-445690342);
                r4c.d(dtk.g(ttf.f(pr9Var, f), khd.b(4.0f)), j2, wl2.c(0.2f, akd.n(uu5Var5).s), 0, 0.0f, uu5Var, 0, 24);
                uu5 uu5Var12 = uu5Var;
                uu5Var12.r(r3);
                uu5Var6 = uu5Var12;
            } else {
                uu5Var5.i0(-446105370);
                boolean zI = uu5Var5.i(obj);
                Object objT = uu5Var5.T();
                if (zI || objT == a13.a) {
                    objT = new qi(obj, (byte) 20);
                    uu5Var5.t0(objT);
                }
                uu5 uu5Var13 = uu5Var5;
                r4c.c((et5) objT, dtk.g(ttf.f(pr9Var, f), khd.b(4.0f)), j2, wl2.c(0.2f, akd.n(uu5Var5).s), 0, 0.0f, null, uu5Var13, 0, 112);
                uu5 uu5Var14 = uu5Var13;
                uu5Var14.r(r3);
                uu5Var6 = uu5Var14;
            }
            uu5Var6.r(true);
            uu5Var6.r(true);
            uu5Var2 = uu5Var6;
        } else {
            wv0Var2 = wv0Var;
            obj = ctgVar;
            uu5Var7.b0();
            uu5Var2 = uu5Var7;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new sg2(obj, (Object) wv0Var2, z, (Object) sr9Var, i, (byte) 1);
        }
    }

    public static final void x(poh pohVar, sr9 sr9Var, boolean z, w82 w82Var, uu5 uu5Var, int i) {
        int i2;
        sr9 sr9Var2;
        uu5 uu5Var2;
        poh pohVar2;
        w82 w82Var2;
        boolean z2;
        int i3;
        uu5Var.k0(-1608358065);
        if ((i & 6) == 0) {
            i2 = (uu5Var.e(pohVar.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(null) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        int i4 = i2 | 3072;
        if ((i & 24576) == 0) {
            i4 = i2 | 11264;
        }
        int i5 = i4 | 196608;
        boolean z3 = true;
        if (uu5Var.Y(i5 & 1, (74899 & i5) != 74898)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                w82Var = g.j(uu5Var);
                i3 = i5 & (-57345);
            } else {
                uu5Var.b0();
                i3 = i5 & (-57345);
                z3 = z;
            }
            w82 w82Var3 = w82Var;
            uu5Var.s();
            int i6 = i3 >> 6;
            int i7 = (i6 & 14) | 221184 | (i6 & 112);
            int i8 = i3 << 6;
            sr9Var2 = sr9Var;
            uu5Var2 = uu5Var;
            e(sr9Var2, z3, pohVar, w82Var3, null, uu5Var2, i7 | (i8 & 896) | ((i3 << 15) & 3670016) | (i8 & 29360128));
            pohVar2 = pohVar;
            z2 = z3;
            w82Var2 = w82Var3;
        } else {
            sr9Var2 = sr9Var;
            uu5Var2 = uu5Var;
            pohVar2 = pohVar;
            uu5Var2.b0();
            w82Var2 = w82Var;
            z2 = z;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new z82(pohVar2, sr9Var2, z2, w82Var2, i);
        }
    }

    public static final boolean x0(long j, long j2, float f, float f2) {
        float fD = rma.d(j);
        if (fD != 0.0f) {
            return fD > f * 0.25f || ((Float.intBitsToFloat((int) (j & 4294967295L)) * Float.intBitsToFloat((int) (j2 & 4294967295L))) + (Float.intBitsToFloat((int) (j >> 32)) * Float.intBitsToFloat((int) (j2 >> 32)))) / fD > f2;
        }
        return false;
    }

    public static float y(EdgeEffect edgeEffect, float f, float f2, w04 w04Var) {
        float f3 = vl4.a;
        double dB = w04Var.b() * 386.0878f * 160.0f * 0.84f;
        double dAbs = Math.abs(f) * 0.35f;
        double d2 = ((double) vl4.a) * dB;
        if (((float) (Math.exp((vl4.b / vl4.c) * Math.log(dAbs / d2)) * d2)) > e0(edgeEffect) * f2) {
            return 0.0f;
        }
        m0(edgeEffect, ul8.R(f));
        return f;
    }

    public static float[] y0(int i) {
        float fFloatValue;
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < 9; i2++) {
            float f = i2 / 8.0f;
            float f2 = 1.0f - f;
            float f3 = f2 * f2 * f2;
            float f4 = 3.0f * f2;
            float f5 = f2 * f4 * f;
            float f6 = f4 * f * f;
            float f7 = f * f * f;
            arrayList.add(Float.valueOf((40.0f * f7) + (22.0f * f6) + (12.0f * f5) + (f3 * 12.0f)));
            float f8 = 78.0f * f7;
            arrayList.add(Float.valueOf(f8 + (80.0f * f6) + (f5 * 90.0f) + (f3 * 106.0f)));
        }
        arrayList.add(Float.valueOf(43.5f));
        arrayList.add(Float.valueOf(106.0f));
        int size = arrayList.size();
        float[] fArr = new float[size];
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 % 2 != 0 || i <= 0) {
                Object obj = arrayList.get(i3);
                obj.getClass();
                fFloatValue = ((Number) obj).floatValue();
            } else {
                Object obj2 = arrayList.get(i3);
                obj2.getClass();
                fFloatValue = 100.0f - ((Number) obj2).floatValue();
            }
            fArr[i3] = fFloatValue;
        }
        return fArr;
    }

    public static void z(Context context, Throwable th) {
        try {
            ual.p(context);
        } catch (Exception e) {
            Log.e("CrashUtils", "Error adding exception to DropBox!", e);
        }
    }

    public static final void z0(final float f, float f2, float f3, int i, int i2, hod hodVar) {
        final float f4;
        float fU = 1.0f - (k2g.u(f2) * 0.9f);
        int[] iArr = {-1, 1};
        for (int i3 = 0; i3 < 2; i3++) {
            final int i4 = iArr[i3];
            final float f5 = (i4 * f3) + 50.0f;
            if (i == 1 || i == 9 || (i == 2 && i4 == 1)) {
                hod.x(hodVar, i2, 2.2f, 0.0f, null, new n30(f5, f, (byte) 26), 12);
            } else {
                float f6 = 0.2f;
                if (i != 3) {
                    if (i != 5) {
                        f6 = i != 7 ? i != 8 ? 1.6f : 3.4f : -1.6f;
                    } else if (i4 != 1) {
                        f6 = 2.0f;
                    }
                }
                if (i == 3) {
                    f4 = 4.6f;
                } else if (i != 4) {
                    f4 = i != 5 ? 3.2f : 2.2f;
                } else {
                    f4 = 1.4f;
                }
                hodVar.r();
                hodVar.s(1.0f, fU, f5, f);
                final float f7 = f6;
                hod.g(hodVar, i2, 0.0f, null, new gt5() { // from class: b22
                    @Override // defpackage.gt5
                    public final Object j(Object obj) {
                        god godVar = (god) obj;
                        godVar.getClass();
                        float f8 = i4;
                        float f9 = f5;
                        float f10 = f9 - (5.0f * f8);
                        float f11 = f4;
                        float f12 = f;
                        float f13 = f12 - (f11 * 0.5f);
                        float f14 = f7 * 0.5f;
                        float f15 = f13 + f14;
                        godVar.e(f10, f15);
                        godVar.d((5.8f * f8) + f9, f13 - f14);
                        godVar.h((f8 * 1.5f) + f9, (f11 * 1.1f) + f12, f10, f15);
                        godVar.m();
                        return woi.a;
                    }
                }, 6);
                hodVar.m();
            }
        }
    }

    public abstract InputFilter[] f0(InputFilter[] inputFilterArr);

    public abstract void v0(boolean z);

    public abstract void w0(boolean z);
}
