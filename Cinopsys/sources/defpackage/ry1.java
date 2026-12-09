package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ry1 {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;
    public static jw6 g;
    public static jw6 h;

    public static final void A(float f2, float f3, float f4, float f5, float[] fArr) {
        float f6 = f3 + 0.01f;
        float f7 = f3 - 0.01f;
        float f8 = ((f6 * 124.0f) - 12.0f) - ((f7 * 124.0f) - 12.0f);
        float fZ = z(f2, f6) - z(f2, f7);
        float fSqrt = (float) Math.sqrt((fZ * fZ) + (f8 * f8));
        float f9 = fZ / fSqrt;
        float f10 = f8 / fSqrt;
        fArr[0] = (f10 * f5) + (((124.0f * f3) - 12.0f) - (f9 * f4));
        fArr[1] = (f9 * f5) + (f10 * f4) + z(f2, f3);
    }

    public static final float[] B(float f2, float f3, float f4, float f5) {
        float[] fArr = new float[18];
        for (int i = 0; i < 9; i++) {
            float f6 = i;
            float f7 = (7.75f * f6) + 19.0f;
            boolean z = i % 2 == 0;
            float fU = k2g.U(f2, (f6 * 0.12f) + f5, 2);
            int i2 = i << 1;
            fArr[i2] = (1.2f * fU) + f7;
            fArr[i2 + 1] = (fU * 2.4f) + (z ? 83.0f : 77.0f) + f4;
        }
        float[] fArr2 = new float[36];
        float[] fArr3 = {50.0f, 18.0f, 66.0f, 21.0f, 76.0f, 32.0f, 79.0f, 48.0f, 80.0f, 66.0f};
        int i3 = 0;
        for (int i4 = 0; i4 < 5; i4++) {
            int i5 = i3 + 1;
            int i6 = i4 << 1;
            fArr2[i3] = lra.c(fArr3[i6], 50.0f, f3, 50.0f);
            i3 += 2;
            fArr2[i5] = lra.c(fArr3[i6 + 1], 50.0f, f3, 50.0f);
        }
        for (int i7 = 8; -1 < i7; i7--) {
            int i8 = i3 + 1;
            int i9 = i7 << 1;
            fArr2[i3] = lra.c(fArr[i9], 50.0f, f3, 50.0f);
            i3 += 2;
            fArr2[i8] = fArr[i9 + 1];
        }
        for (int i10 = 4; i10 > 0; i10--) {
            int i11 = i3 + 1;
            int i12 = i10 << 1;
            fArr2[i3] = 50.0f - ((fArr3[i12] - 50.0f) * f3);
            i3 += 2;
            fArr2[i11] = lra.c(fArr3[i12 + 1], 50.0f, f3, 50.0f);
        }
        return fArr2;
    }

    public static boolean C() {
        return !tbh.a.get();
    }

    public static final String D(String str) {
        str.getClass();
        return "\u2068" + str + "\u2069";
    }

    public static final void E(float f2, int i, hod hodVar) {
        Float fValueOf = Float.valueOf(0.4f);
        Float fValueOf2 = Float.valueOf(0.0f);
        float fC = k2g.C(f2, 2, 4);
        float fZ = k2g.z(fC / 0.7f);
        Float fValueOf3 = Float.valueOf(1.0f);
        float fZ2 = (1.0f - k2g.z((fC - 0.74f) / 0.1f)) * fZ;
        float fM = k2g.M(fC, 0.9f, 0.2f);
        mt0 mt0Var = hodVar.a;
        int i2 = mt0Var.g;
        int i3 = mt0Var.i;
        int iF0 = dbg.f0(0.2f, -24786, i3);
        int i4 = mt0Var.a;
        Float fValueOf4 = Float.valueOf(0.5f);
        int iF1 = dbg.f0(0.5f, i4, -14018744);
        int iF2 = dbg.f0(0.45f, i4, -3114);
        int iF3 = dbg.f0(0.28f, i4, -3114);
        boolean z = i == 1 || i == 6 || i == 3;
        hodVar.r();
        hodVar.y(0.0f, fZ2 * (-2.6f));
        hodVar.s((0.03f * fM) + 1.0f, 1.0f - (0.04f * fM), 50.0f, 104.0f);
        hodVar.r();
        hodVar.n(k2g.V(f2, 0, 6) * 2.4f, 50.0f, 74.0f);
        float fB = (k2g.B(f2, 0.5f, 2) * 12.0f) - 2.0f;
        double d2 = (((fB * 19.5f) + 192.0f) * 3.1415927f) / 180.0f;
        int i5 = 6;
        float fCos = (((float) Math.cos(d2)) * 32.0f) + 50.0f;
        float fSin = (((float) Math.sin(d2)) * 32.0f) + 48.0f;
        float f3 = fB;
        int i6 = 3;
        hod hodVar2 = hodVar;
        hod.b(hodVar2, fCos, fSin, 19.0f, iF0, 0.0f, hodVar.h(fCos, fSin, 19.0f, k2g.M(fB, 4.0f, 12.0f) * 0.8f, iF0), 16);
        int i7 = iF0;
        int i8 = 0;
        while (i8 < 9) {
            float f4 = i8;
            float f5 = (f4 * 19.5f) + 192.0f;
            double d3 = (f5 * 3.1415927f) / 180.0f;
            float fCos2 = (((float) Math.cos(d3)) * 20.0f) + 50.0f;
            float fSin2 = (((float) Math.sin(d3)) * 20.0f) + 48.0f;
            float fAbs = (19.0f - (Math.abs(i8 - 4) * 1.3f)) - ((i8 % 2) * 2.5f);
            float f6 = 0.36f * fAbs;
            float fM2 = k2g.M(f4, f3, 3.4f);
            int i9 = i6;
            int iF4 = dbg.f0(fM2 * 0.4f, dbg.f0((0.65f * fM2) + 0.35f, iF1, i7), -1);
            hodVar2.r();
            hodVar2.n(f5 + 90.0f, fCos2, fSin2);
            float f7 = 6.0f + fSin2;
            float f8 = 1.05f * f6;
            float f9 = fSin2 - (0.35f * fAbs);
            float f10 = fSin2 - fAbs;
            float f11 = f3;
            float[] fArr = new float[10];
            fArr[0] = fCos2 - f6;
            fArr[1] = f7;
            fArr[2] = fCos2 - f8;
            fArr[i9] = f9;
            fArr[4] = fCos2;
            fArr[5] = f10;
            fArr[i5] = f8 + fCos2;
            fArr[7] = f9;
            fArr[8] = fCos2 + f6;
            fArr[9] = f7;
            Integer numValueOf = Integer.valueOf(iF1);
            Integer numValueOf2 = Integer.valueOf(iF1);
            Integer numValueOf3 = Integer.valueOf(iF4);
            Number[] numberArr = new Number[i5];
            numberArr[0] = fValueOf2;
            numberArr[1] = numValueOf;
            numberArr[2] = fValueOf;
            numberArr[i9] = numValueOf2;
            numberArr[4] = fValueOf3;
            numberArr[5] = numValueOf3;
            ht0 ht0VarJ = hodVar2.j(fCos2, f7, fCos2, f10, numberArr);
            hodVar2 = hodVar;
            hod.p(hodVar2, fArr, 2.0f, iF4, 0.0f, ht0VarJ, 8);
            hodVar.m();
            i8++;
            i6 = i9;
            f3 = f11;
            i5 = 6;
        }
        int i10 = i6;
        int i11 = mt0Var.a;
        Integer numValueOf4 = Integer.valueOf(i3);
        Integer numValueOf5 = Integer.valueOf(i4);
        Integer numValueOf6 = Integer.valueOf(i2);
        Number[] numberArr2 = new Number[6];
        numberArr2[0] = fValueOf2;
        numberArr2[1] = numValueOf4;
        numberArr2[2] = fValueOf;
        numberArr2[i10] = numValueOf5;
        numberArr2[4] = fValueOf3;
        numberArr2[5] = numValueOf6;
        hod.g(hodVar, i11, 0.0f, hodVar.j(30.0f, 60.0f, 72.0f, 104.0f, numberArr2), new i22((byte) 16), 2);
        hod.g(hodVar, iF2, 0.0f, hod.C(70.0f, 104.0f, dbg.f0(0.3f, iF2, -1), dbg.f0(0.18f, iF2, -14018744), hodVar), new i22((byte) 22), 2);
        byte b2 = 23;
        hod hodVar3 = hodVar;
        hod.x(hodVar3, dbg.f0(0.35f, iF2, -14018744), 1.1f, 0.55f, null, new i22((byte) 23), 8);
        int i12 = 4;
        float fV = k2g.V(f2, i10, 4);
        int[] iArr = {-1, 1};
        int i13 = 0;
        for (int i14 = 2; i13 < i14; i14 = 2) {
            float f12 = iArr[i13];
            float f13 = (f12 * 20.0f) + 50.0f;
            hodVar3.r();
            hodVar3.n(f12 * (z ? (10.0f * fV) + 30.0f : (fV * 4.0f) + 12.0f), f13, 80.0f);
            hod.e(hodVar3, f13, 87.0f, 4.6f, 7.5f, dbg.f0(0.12f, i4, -14018744), 0.0f, null, 96);
            hodVar3 = hodVar;
            hod.g(hodVar3, -3114, 0.0f, null, new e22(f13, b2), 6);
            hodVar.m();
            i13++;
            i12 = i12;
            iF1 = iF1;
            i7 = i7;
        }
        int i15 = i12;
        int i16 = i7;
        int i17 = iF1;
        hod.e(hodVar, 50.0f, 67.0f, 20.0f, 5.0f, -14018744, 0.28f, null, 64);
        byte b3 = 24;
        int i18 = mt0Var.a;
        Integer numValueOf7 = Integer.valueOf(i3);
        Float fValueOf5 = Float.valueOf(0.45f);
        Integer numValueOf8 = Integer.valueOf(i4);
        Integer numValueOf9 = Integer.valueOf(i2);
        Number[] numberArr3 = new Number[6];
        numberArr3[0] = fValueOf2;
        numberArr3[1] = numValueOf7;
        numberArr3[2] = fValueOf5;
        numberArr3[3] = numValueOf8;
        numberArr3[i15] = fValueOf3;
        numberArr3[5] = numValueOf9;
        hod.a(hodVar, new float[]{50.0f, 23.0f, 67.0f, 26.0f, 75.0f, 38.0f, 77.0f, 52.0f, 72.0f, 64.0f, 60.0f, 70.0f, 50.0f, 71.0f, 40.0f, 70.0f, 28.0f, 64.0f, 23.0f, 52.0f, 25.0f, 38.0f, 33.0f, 26.0f}, i18, 0.0f, hodVar.l(40.0f, 34.0f, 46.0f, numberArr3), 20);
        hod.x(hodVar, mt0Var.i, 1.6f, 0.55f, null, new i22((byte) 24), 8);
        hod.e(hodVar, 39.0f, 31.0f, 8.0f, 4.0f, -1, 0.22f, null, 64);
        hod.g(hodVar, i17, 0.45f, null, new i22((byte) 26), 4);
        hod.e(hodVar, 50.0f, 60.0f, 16.0f, 8.5f, iF3, 0.0f, null, 96);
        hod.g(hodVar, dbg.f0(0.6f, i4, -14018744), 0.7f, null, new i22((byte) 27), 4);
        u6e.A(55.0f, 17.0f, 3.4f, f2, i, hodVar);
        float f14 = 0.5f;
        u6e.Z(hodVar, 45.0f, 10.0f, 4.8f, i, f2, 0, 192);
        u6e.d0(50.0f, 59.5f, 5.2f, f2, i, dbg.e0(iF3) < 0.36f ? -3114 : -14412257, hodVar);
        hod.g(hodVar, -1, 0.0f, null, new i22((byte) 28), 6);
        hod hodVar4 = hodVar;
        u6e.c0(hodVar4, 47.0f, 25.0f, i, f2);
        if (z) {
            int i19 = 0;
            while (i19 < 2) {
                float fB2 = k2g.B(f2, (i19 * f14) + 0.25f, 2);
                hod.x(hodVar, mt0Var.e ? i16 : -1, 2.2f - fB2, ((float) Math.sin(fB2 * 3.1415927f)) * 0.9f, null, new e22((fB2 * 12.0f) + 27.0f, b3), 8);
                hodVar4 = hodVar;
                i19++;
                f14 = 0.5f;
            }
        }
        hodVar4.m();
        hodVar4.m();
        float fV2 = k2g.V(f2, 24, i15) * fM;
        hodVar4.r();
        hodVar4.n(fV2 * 3.0f, 21.0f, 104.0f);
        hod.x(hodVar, dbg.f0(0.3f, -7695418, -14018744), 1.1f, 0.0f, null, new i22((byte) 29), 12);
        hod.b(hodVar, 21.0f, 64.5f, 1.3f, -1750963, b3.d(f2, 0.5f, 0.5f, 3, i15), null, 32);
        Integer numValueOf10 = Integer.valueOf(dbg.f0(0.35f, -7695418, -1));
        Integer numValueOf11 = Integer.valueOf(dbg.f0(0.35f, -7695418, -14018744));
        Number[] numberArr4 = new Number[6];
        numberArr4[0] = fValueOf2;
        numberArr4[1] = numValueOf10;
        numberArr4[2] = fValueOf4;
        numberArr4[3] = -7695418;
        numberArr4[i15] = fValueOf3;
        numberArr4[5] = numValueOf11;
        hod.g(hodVar, -7695418, 0.0f, hodVar.j(14.0f, 0.0f, 28.0f, 0.0f, numberArr4), new i22((byte) 17), 2);
        hod.g(hodVar, -10386, 0.9f, null, new i22((byte) 18), 4);
        hodVar.m();
        hodVar.r();
        hodVar.n((-fV2) * 3.0f, 79.0f, 104.0f);
        Integer numValueOf12 = Integer.valueOf(dbg.f0(0.35f, -4679998, -1));
        Integer numValueOf13 = Integer.valueOf(dbg.f0(0.35f, -4679998, -14018744));
        Number[] numberArr5 = new Number[6];
        numberArr5[0] = fValueOf2;
        numberArr5[1] = numValueOf12;
        numberArr5[2] = fValueOf4;
        numberArr5[3] = -4679998;
        numberArr5[i15] = fValueOf3;
        numberArr5[5] = numValueOf13;
        hod.g(hodVar, -4679998, 0.0f, hodVar.j(72.0f, 0.0f, 87.0f, 0.0f, numberArr5), new i22((byte) 19), 2);
        hod.g(hodVar, -10386, 0.9f, null, new i22((byte) 20), 4);
        hodVar.m();
        hod.g(hodVar, -1, fM * 0.6f, null, new i22((byte) 21), 4);
    }

    public static final void F(float f2, int i, hod hodVar) {
        int i2;
        float f3;
        int i3;
        float f4 = f2;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        mt0 mt0Var = hodVar.a;
        int i4 = mt0Var.h;
        int i5 = mt0Var.g;
        int i6 = mt0Var.a;
        int i7 = mt0Var.i;
        int i8 = x(mt0Var) ? -14020 : -2609078;
        int i9 = 2;
        float[][] fArr = new float[2][];
        int i10 = 0;
        while (true) {
            i2 = 4;
            f3 = 0.5f;
            if (i10 >= i9) {
                break;
            }
            double dK = k2g.K(f4, (i10 * 0.5f) + 0.04f, 1);
            int i11 = i9;
            float[][] fArr2 = fArr;
            float fAtan2 = (((float) Math.atan2(((float) Math.sin(dK)) * 40.0f, (((float) Math.cos(dK)) * 31.0f) + 26.0f)) * 180.0f) / 3.1415927f;
            float fCos = (((float) Math.cos(dK)) * 40.0f) + 50.0f;
            float fSin = (((float) Math.sin(dK)) * 31.0f) + 47.0f;
            float fSin2 = (float) Math.sin(dK);
            float[] fArr3 = new float[4];
            fArr3[0] = fCos;
            fArr3[1] = fSin;
            fArr3[i11] = fSin2;
            fArr3[3] = fAtan2;
            fArr2[i10] = fArr3;
            i10++;
            fValueOf2 = fValueOf2;
            fValueOf = fValueOf;
            fArr = fArr2;
            i9 = i11;
        }
        int i12 = i9;
        float[][] fArr4 = fArr;
        Float f5 = fValueOf;
        Float f6 = fValueOf2;
        int i13 = 0;
        while (true) {
            i3 = i12;
            if (i13 >= i3) {
                break;
            }
            float[] fArr5 = fArr4[i13];
            float[][] fArr6 = fArr4;
            int i14 = i6;
            float f7 = f4;
            N(hodVar, fArr5[0], fArr5[1], lra.D(fArr5[i3], 0.15f, 1.0f, 3.8f), f7, i13 * 0.37f, -7348225, -11574288, 0.0f, fArr5[3], 128);
            i13++;
            f4 = f7;
            i7 = i7;
            i2 = i2;
            i6 = i14;
            i4 = i4;
            i5 = i5;
            fArr4 = fArr6;
            i12 = i3;
        }
        int i15 = i5;
        float f8 = f4;
        int i16 = i7;
        int i17 = i2;
        float[][] fArr7 = fArr4;
        int i18 = i4;
        int i19 = i6;
        float fV = k2g.V(f8, i3, i17) * 0.7f;
        hodVar.r();
        hodVar.n(k2g.V(f8, 0, 6) * 1.4f, 50.0f, 100.0f);
        t(hodVar, 46.0f, 90.0f, b3.c(f8, 0.1f, 4.0f, -60.0f, 1), 46.0f, 12.5f, (-9.0f) - (k2g.U(f8, 0.3f, 1) * 4.0f));
        t(hodVar, 48.0f, 88.0f, b3.d(f8, 6.0f, -25.0f, 1, i17), 60.0f, 14.0f, (-14.0f) - (k2g.U(f8, 0.2f, 1) * 5.0f));
        float f9 = 0.4f;
        t(hodVar, 52.0f, 88.0f, b3.c(f8, 0.4f, 6.0f, 25.0f, 1), 60.0f, 14.0f, b3.c(f8, 0.6f, 5.0f, 14.0f, 1));
        hodVar.s(0.9f, 0.9f, 50.0f, 84.0f);
        int i20 = mt0Var.a;
        Integer numValueOf = Integer.valueOf(i16);
        Float fValueOf3 = Float.valueOf(0.5f);
        Integer numValueOf2 = Integer.valueOf(i19);
        Integer numValueOf3 = Integer.valueOf(i15);
        Number[] numberArr = new Number[6];
        numberArr[0] = f6;
        numberArr[1] = numValueOf;
        numberArr[i3] = fValueOf3;
        numberArr[3] = numValueOf2;
        numberArr[i17] = f5;
        numberArr[5] = numValueOf3;
        hod.g(hodVar, i20, 0.0f, hodVar.j(36.0f, 66.0f, 64.0f, 100.0f, numberArr), new h32((byte) 13), 2);
        int i21 = -2330;
        hod.p(hodVar, new float[]{39.0f, 70.0f, 61.0f, 70.0f, 61.0f, 79.0f, 56.0f, 85.0f, 53.5f, 81.0f, 50.0f, 88.0f, 46.5f, 81.0f, 44.0f, 85.0f, 39.0f, 79.0f}, 2.5f, dbg.f0(0.35f, -2330, i16), 0.0f, null, 24);
        hod hodVar2 = hodVar;
        hod.e(hodVar2, 50.0f, 71.0f, 19.0f, 6.0f, -14018744, 0.0f, hodVar.h(50.0f, 71.0f, 19.0f, 0.35f, -14018744), 32);
        hodVar2.r();
        hodVar2.y(0.0f, fV);
        int i22 = -1;
        int i23 = 1;
        int[] iArr = {-1, 1};
        int i24 = 0;
        while (i24 < i3) {
            int i25 = iArr[i24];
            float fN = i25 == i23 ? n(f8, 2.7f, f3) * 10.0f : n(f8, 5.4f, f9) * (-7.0f);
            hodVar2.r();
            float f10 = i25;
            float f11 = (16.0f * f10) + 50.0f;
            hodVar2.n((fN * f10) + (k2g.U(f8, 0.2f, 1) * f10 * 2.0f), f11, 32.0f);
            float f12 = (8.0f * f10) + f11;
            int i26 = i22;
            float[] fArr8 = new float[6];
            fArr8[0] = f11 - (f10 * 10.0f);
            fArr8[1] = 27.0f;
            fArr8[i3] = (9.0f * f10) + f11;
            fArr8[3] = 40.0f;
            fArr8[i17] = f12;
            fArr8[5] = 5.0f;
            int i27 = mt0Var.a;
            Integer numValueOf4 = Integer.valueOf(i18);
            Float fValueOf4 = Float.valueOf(0.28f);
            Integer numValueOf5 = Integer.valueOf(i15);
            Float fValueOf5 = Float.valueOf(0.55f);
            Integer numValueOf6 = Integer.valueOf(i19);
            Integer numValueOf7 = Integer.valueOf(i16);
            Number[] numberArr2 = new Number[8];
            numberArr2[0] = f6;
            numberArr2[1] = numValueOf4;
            numberArr2[i3] = fValueOf4;
            numberArr2[3] = numValueOf5;
            numberArr2[i17] = fValueOf5;
            numberArr2[5] = numValueOf6;
            numberArr2[6] = f5;
            numberArr2[7] = numValueOf7;
            f3 = 0.5f;
            hod.p(hodVar, fArr8, 3.0f, i27, 0.0f, hodVar2.j(f12, 5.0f, f11, 34.0f, numberArr2), 8);
            float f13 = f11 - (f10 * 6.5f);
            float f14 = (f10 * 5.5f) + f11;
            float f15 = (f10 * 6.6f) + f11;
            float[] fArr9 = new float[6];
            fArr9[0] = f13;
            fArr9[1] = 30.0f;
            fArr9[i3] = f14;
            fArr9[3] = 37.0f;
            fArr9[i17] = f15;
            fArr9[5] = 12.5f;
            hod.p(hodVar, fArr9, 2.5f, dbg.f0(0.3f, i18, -14018744), 0.0f, null, 24);
            float[] fArr10 = new float[10];
            fArr10[0] = f14;
            fArr10[1] = 38.0f;
            fArr10[i3] = (f10 * 3.5f) + f11;
            fArr10[3] = 28.0f;
            fArr10[i17] = (f10 * 1.0f) + f11;
            fArr10[5] = 35.0f;
            fArr10[6] = f11 - (f10 * 2.0f);
            fArr10[7] = 26.0f;
            fArr10[8] = f11 - (f10 * 6.0f);
            fArr10[9] = 33.0f;
            hodVar2 = hodVar;
            int i28 = i21;
            hod.p(hodVar2, fArr10, 1.2f, i28, 0.95f, null, 16);
            hodVar2.m();
            i24++;
            i21 = i28;
            i22 = i26;
            i23 = 1;
            f9 = 0.4f;
        }
        int i29 = i22;
        int i30 = i21;
        int i31 = mt0Var.a;
        Integer numValueOf8 = Integer.valueOf(i16);
        Float fValueOf6 = Float.valueOf(0.45f);
        Integer numValueOf9 = Integer.valueOf(i19);
        Integer numValueOf10 = Integer.valueOf(i15);
        Number[] numberArr3 = new Number[6];
        numberArr3[0] = f6;
        numberArr3[1] = numValueOf8;
        numberArr3[i3] = fValueOf6;
        numberArr3[3] = numValueOf9;
        numberArr3[i17] = f5;
        numberArr3[5] = numValueOf10;
        hod.a(hodVar2, new float[]{50.0f, 25.0f, 66.0f, 27.0f, 76.0f, 37.0f, 78.0f, 50.0f, 72.0f, 63.0f, 60.0f, 70.0f, 50.0f, 72.0f, 40.0f, 70.0f, 28.0f, 63.0f, 22.0f, 50.0f, 24.0f, 37.0f, 34.0f, 27.0f}, i31, 0.0f, hodVar2.l(40.0f, 34.0f, 46.0f, numberArr3), 20);
        Integer numValueOf11 = Integer.valueOf(i29);
        Float fValueOf7 = Float.valueOf(0.6f);
        Integer numValueOf12 = Integer.valueOf(i30);
        Integer numValueOf13 = Integer.valueOf(dbg.f0(0.55f, i30, i16));
        Number[] numberArr4 = new Number[6];
        numberArr4[0] = f6;
        numberArr4[1] = numValueOf11;
        numberArr4[i3] = fValueOf7;
        numberArr4[3] = numValueOf12;
        numberArr4[i17] = f5;
        numberArr4[5] = numValueOf13;
        hod.p(hodVar2, new float[]{29.0f, 52.0f, 40.0f, 54.0f, 50.0f, 52.5f, 60.0f, 54.0f, 71.0f, 52.0f, 79.0f, 56.0f, 74.0f, 59.0f, 82.0f, 64.0f, 71.0f, 65.5f, 63.0f, 71.0f, 50.0f, 73.0f, 37.0f, 71.0f, 29.0f, 65.5f, 18.0f, 64.0f, 26.0f, 59.0f, 21.0f, 56.0f}, 3.2f, i30, 0.0f, hodVar2.l(42.0f, 56.0f, 30.0f, numberArr4), 8);
        hod.g(hodVar, i8, 0.0f, null, new h32((byte) 14), 6);
        hod.g(hodVar, dbg.f0(0.25f, -14412257, i18), 0.0f, null, new h32((byte) 15), 6);
        hod.b(hodVar, 48.9f, 54.4f, 0.8f, -1, 0.75f, null, 32);
        u6e.A(60.0f, 16.0f, 3.2f, f8, i, hodVar);
        u6e.Z(hodVar, 45.0f, 10.5f, 5.2f, i, f2, 0, 192);
        u6e.d0(50.0f, 60.5f, 3.6f, f2, i, -14412257, hodVar);
        hod hodVar3 = hodVar;
        u6e.c0(hodVar3, 48.0f, 24.0f, i, f2);
        hodVar3.m();
        hodVar3.m();
        int i32 = 0;
        while (i32 < i3) {
            float[] fArr11 = fArr7[i32];
            float f16 = fArr11[0];
            float f17 = fArr11[1];
            float f18 = fArr11[i3];
            N(hodVar3, f16, f17, lra.D(f18, 0.15f, 1.0f, 3.8f), f2, i32 * 0.37f, -7348225, -11574288, k2g.z((f18 - 0.05f) / 0.3f), fArr11[3], 256);
            i32++;
            hodVar3 = hodVar;
        }
    }

    public static final void G(float f2, int i, hod hodVar) {
        Float fValueOf = Float.valueOf(0.6f);
        float f3 = 0.5f;
        Float fValueOf2 = Float.valueOf(0.5f);
        Float fValueOf3 = Float.valueOf(1.0f);
        Float fValueOf4 = Float.valueOf(0.0f);
        mt0 mt0Var = hodVar.a;
        int i2 = mt0Var.g;
        int i3 = mt0Var.a;
        int i4 = mt0Var.i;
        int i5 = x(mt0Var) ? -12628028 : -1950898;
        hodVar.r();
        hodVar.s((k2g.V(f2, 2, 4) * 0.012f) + 1.0f, 1.0f - (k2g.V(f2, 2, 4) * 0.012f), 50.0f, 100.0f);
        int i6 = i5;
        hod.x(hodVar, mt0Var.a, 7.0f, 0.0f, hodVar.j(70.0f, 96.0f, 88.0f, 50.0f, fValueOf4, Integer.valueOf(i2), fValueOf, Integer.valueOf(i3), fValueOf3, Integer.valueOf(i4)), new r22(k2g.U(f2, 0.1f, 1), n(f2, 4.1f, 0.6f), (byte) 14), 4);
        hod.e(hodVar, 50.0f, 90.0f, 31.0f, 26.0f, mt0Var.a, 0.0f, hodVar.l(40.0f, 76.0f, 40.0f, fValueOf4, Integer.valueOf(i4), fValueOf2, Integer.valueOf(i3), fValueOf3, Integer.valueOf(i2)), 32);
        hod.e(hodVar, 50.0f, 94.0f, 17.0f, 16.0f, -2844, 0.0f, hodVar.l(46.0f, 86.0f, 20.0f, fValueOf4, -1, fValueOf, -2844, fValueOf3, Integer.valueOf(dbg.f0(0.5f, -2844, i4))), 32);
        hodVar.r();
        hodVar.n((k2g.U(f2, 0.3f, 1) * 2.0f) - 14.0f, 64.0f, 86.0f);
        hod.p(hodVar, new float[]{55.0f, 80.0f, 75.0f, 80.0f, 75.0f, 84.0f, 73.2f, 86.0f, 75.0f, 88.0f, 75.0f, 92.0f, 55.0f, 92.0f, 55.0f, 88.0f, 56.8f, 86.0f, 55.0f, 84.0f}, 1.2f, -14020, 0.0f, hodVar.j(55.0f, 80.0f, 75.0f, 92.0f, fValueOf4, -8054, fValueOf3, -3569134), 8);
        hod.v(hodVar, 65.0f, 86.0f, 3.2f, -4889315, 0.0f, null, 224);
        hodVar.m();
        hod.e(hodVar, 58.0f, 90.0f, 6.5f, 5.5f, mt0Var.a, 0.0f, hodVar.l(56.0f, 88.0f, 8.0f, fValueOf4, Integer.valueOf(i4), fValueOf3, Integer.valueOf(i3)), 32);
        hod hodVar2 = hodVar;
        hod.x(hodVar2, mt0Var.h, 0.8f, 0.6f, null, new h32((byte) 18), 8);
        hodVar2.r();
        hodVar2.n(k2g.U(f2, 0.25f, 1) * 2.5f, 50.0f, 74.0f);
        hod.g(hodVar2, i6, 0.0f, hod.C(66.0f, 76.0f, dbg.f0(0.2f, i6, -1), dbg.f0(0.35f, i6, -14018744), hodVar2), new h32((byte) 19), 2);
        int i7 = -1;
        int[] iArr = {-1, 1};
        int i8 = 0;
        while (i8 < 2) {
            int i9 = iArr[i8];
            float fN = i9 == i7 ? n(f2, 3.3f, 0.45f) * (-14.0f) : 0.0f;
            hodVar2.r();
            float f4 = i9;
            float f5 = 50.0f + (17.0f * f4);
            hodVar2.n((k2g.U(f2, 0.5f, 1) * f4 * 1.5f) + fN, f5, 32.0f);
            float f6 = (8.0f * f4) + f5;
            hod.p(hodVar, new float[]{f5 - (f4 * 9.0f), 26.0f, (10.0f * f4) + f5, 40.0f, f6, 9.0f}, 4.0f, mt0Var.a, 0.0f, hodVar2.j(f6, 9.0f, f5, 36.0f, fValueOf4, Integer.valueOf(i2), fValueOf2, Integer.valueOf(i3), fValueOf3, Integer.valueOf(i4)), 8);
            float f7 = f5 - (f4 * 5.0f);
            float f8 = (f4 * 6.5f) + f5;
            hodVar2 = hodVar;
            hod.p(hodVar2, new float[]{f7, 29.0f, f8, 37.0f, f8, 15.0f}, 3.0f, dbg.f0(0.25f, -25163, mt0Var.h), 0.0f, null, 24);
            hodVar2.m();
            i8++;
            i7 = -1;
        }
        hod.a(hodVar2, new float[]{50.0f, 24.0f, 68.0f, 26.0f, 78.0f, 37.0f, 81.0f, 51.0f, 75.0f, 63.0f, 62.0f, 70.0f, 50.0f, 71.5f, 38.0f, 70.0f, 25.0f, 63.0f, 19.0f, 51.0f, 22.0f, 37.0f, 32.0f, 26.0f}, mt0Var.a, 0.0f, hodVar2.l(40.0f, 36.0f, 46.0f, fValueOf4, Integer.valueOf(i4), Float.valueOf(0.45f), Integer.valueOf(i3), fValueOf3, Integer.valueOf(i2)), 20);
        hod hodVar3 = hodVar;
        hod.g(hodVar3, mt0Var.h, 0.55f, null, new h32((byte) 20), 4);
        float f9 = 57.0f;
        hod.g(hodVar3, -2844, 0.0f, hodVar3.l(47.0f, 57.0f, 12.0f, fValueOf4, -1, fValueOf3, -2844), new h32((byte) 21), 2);
        int[] iArr2 = {-1, 1};
        int i10 = 0;
        while (i10 < 2) {
            int i11 = iArr2[i10];
            hodVar3.r();
            float f10 = i11;
            hodVar3.n(((n(f2, 1.1f, 0.4f) * 6.0f) + (k2g.U(f2, i11 == 1 ? 0.2f : 0.0f, 3) * 2.0f)) * f10, (f10 * 10.0f) + 50.0f, 58.0f);
            hod.x(hodVar3, mt0Var.l, 0.75f, 0.5f, null, new ss(i11, (byte) 12), 8);
            hodVar.m();
            i10++;
            hodVar3 = hodVar;
            f9 = 57.0f;
            f3 = f3;
        }
        float f11 = f3;
        u6e.A(58.0f, 18.0f, 3.2f, f2, i, hodVar);
        hod.g(hodVar, -25163, 0.0f, hod.C(54.0f, f9, dbg.f0(0.4f, -25163, -1), dbg.f0(0.3f, -25163, -4897173), hodVar), new h32((byte) 22), 2);
        u6e.Z(hodVar, 46.0f, 11.0f, 5.6f, i, f2, 0, 192);
        u6e.d0(50.0f, 59.6f, 3.2f, f2, i, -14412257, hodVar);
        u6e.c0(hodVar, 48.0f, 25.0f, i, f2);
        hodVar.r();
        hodVar.n(k2g.V(f2, 2, 4) * 14.0f, 50.0f, 73.0f);
        hod.b(hodVar, 50.0f, 78.0f, 4.8f, -14020, 0.0f, hodVar.l(48.4f, 76.4f, 6.0f, fValueOf4, -2360, fValueOf2, -14020, fValueOf3, -3569134), 16);
        hod.x(hodVar, -3569134, 0.8f, 0.8f, null, new h32((byte) 23), 8);
        hod.g(hodVar, -10864110, 0.0f, null, new h32((byte) 24), 6);
        hodVar.t(48.0f, 75.6f, 2.6f, (n(f2, 4.5f, 0.7f) * 0.65f) + (n(f2, 1.5f, 0.7f) * 0.65f) + 0.35f, -1);
        hodVar.m();
        hodVar.m();
        hodVar.r();
        hodVar.n(k2g.U(f2, 0.05f, 3) * 3.0f, 30.0f, 84.0f);
        hod.x(hodVar, mt0Var.a, 12.0f, 0.0f, hodVar.j(24.0f, 50.0f, 32.0f, 84.0f, fValueOf4, Integer.valueOf(i4), fValueOf3, Integer.valueOf(i3)), new h32((byte) 25), 4);
        hodVar.r();
        float fU = (k2g.U(f2, 0.25f, 3) * f11) + f11;
        hodVar.n((20.0f * fU) - 8.0f, 21.0f, 56.0f);
        hodVar.s(1.0f, 1.0f - (fU * 0.16f), 21.0f, 56.0f);
        hod.g(hodVar, mt0Var.a, 0.0f, hodVar.l(16.0f, 42.0f, 13.0f, fValueOf4, Integer.valueOf(i4), fValueOf, Integer.valueOf(i3), fValueOf3, Integer.valueOf(i2)), new h32((byte) 16), 2);
        hod.g(hodVar, -25163, 0.0f, null, new h32((byte) 17), 6);
        hodVar.m();
        hodVar.m();
        hodVar.m();
    }

    public static final void H(float f2, int i, hod hodVar) {
        int i2;
        Float fValueOf = Float.valueOf(0.45f);
        mt0 mt0Var = hodVar.a;
        int i3 = mt0Var.i;
        int iF0 = dbg.f0(0.25f, mt0Var.h, -14018744);
        Float fValueOf2 = Float.valueOf(0.0f);
        int i4 = 1;
        N(hodVar, 12.0f, b3.d(f2, 3.5f, 66.0f, 1, 4), 3.6f, f2, 0.0f, -4616961, -9819175, 0.0f, k2g.V(f2, 2, 4) * 10.0f, 384);
        N(hodVar, 19.0f, b3.c(f2, 0.4f, 3.5f, 25.0f, 1), 3.0f, f2, 0.5f, -4616961, -9819175, 0.0f, k2g.U(f2, 0.3f, 2) * 10.0f, 384);
        hodVar.r();
        hodVar.n(k2g.V(f2, 0, 6) * 1.4f, 50.0f, 100.0f);
        float fV = k2g.V(f2, 2, 4) * 9.0f;
        int i5 = 2;
        int i6 = 4;
        hodVar.d(87.0f, 61.0f, 17.0f, 17.0f, -15253, b3.d(f2, 0.25f, 0.75f, 3, 4), hodVar.h(87.0f, 61.0f, 17.0f, 0.7f, -15253));
        int i7 = mt0Var.g;
        Integer numValueOf = Integer.valueOf(dbg.f0(0.5f, iF0, i7));
        Float fValueOf3 = Float.valueOf(1.0f);
        hod.p(hodVar, new float[]{50.0f, 13.0f, 60.0f, 20.0f, 74.0f, 13.0f, 74.0f, 26.0f, 89.0f, 27.0f, 81.0f, 39.0f, 92.0f, 47.0f, 81.0f, 53.0f, 86.0f, 66.0f, 72.0f, 64.0f, 28.0f, 64.0f, 14.0f, 66.0f, 19.0f, 53.0f, 8.0f, 47.0f, 19.0f, 39.0f, 11.0f, 27.0f, 26.0f, 26.0f, 26.0f, 13.0f, 40.0f, 20.0f}, 1.6f, iF0, 0.0f, hodVar.j(30.0f, 14.0f, 70.0f, 66.0f, fValueOf2, numValueOf, fValueOf3, Integer.valueOf(dbg.f0(0.35f, iF0, -14018744))), 8);
        hodVar.k(72.0f, 100.0f, 87.0f, 48.0f, 2.0f, 1.0f, -9745874);
        int i8 = mt0Var.a;
        hod.g(hodVar, i8, 0.0f, hodVar.j(50.0f, 74.0f, 50.0f, 104.0f, fValueOf2, Integer.valueOf(i8), fValueOf3, Integer.valueOf(i7)), new h32((byte) 5), 2);
        hod.g(hodVar, -19154, 0.0f, hodVar.j(30.0f, 74.0f, 70.0f, 104.0f, fValueOf2, -11413, Float.valueOf(0.6f), -19154, fValueOf3, -2525156), new h32((byte) 6), 2);
        hod.g(hodVar, -13426642, 0.9f, null, new h32((byte) 7), 4);
        int[] iArr = {-1, 1};
        int i9 = 0;
        while (true) {
            i2 = mt0Var.a;
            if (i9 >= i5) {
                break;
            }
            float f3 = iArr[i9];
            int i10 = i4;
            float f4 = (22.0f * f3) + 50.0f;
            float f5 = (35.0f * f3) + 50.0f;
            float f6 = (24.0f * f3) + 50.0f;
            float[] fArr = new float[6];
            fArr[0] = f4;
            fArr[i10] = 48.0f;
            fArr[2] = f5;
            fArr[3] = 41.0f;
            fArr[i6] = f6;
            fArr[5] = 60.0f;
            Integer numValueOf2 = Integer.valueOf(i3);
            Integer numValueOf3 = Integer.valueOf(i7);
            Number[] numberArr = new Number[i6];
            numberArr[0] = fValueOf2;
            numberArr[i10] = numValueOf2;
            numberArr[2] = fValueOf3;
            numberArr[3] = numValueOf3;
            int i11 = i9;
            int i12 = i6;
            hod.p(hodVar, fArr, 2.0f, i2, 0.0f, hodVar.j(f5, 41.0f, f4, 56.0f, numberArr), 8);
            float[] fArr2 = new float[6];
            fArr2[0] = f6;
            fArr2[i10] = 49.5f;
            fArr2[2] = (31.5f * f3) + 50.0f;
            fArr2[3] = 44.5f;
            fArr2[i12] = (f3 * 25.0f) + 50.0f;
            fArr2[5] = 56.5f;
            hod.p(hodVar, fArr2, 1.5f, dbg.f0(0.3f, i7, -33123), 0.8f, null, 16);
            i9 = i11 + 1;
            i4 = i10;
            i6 = i12;
            i5 = 2;
        }
        int i13 = i6;
        int i14 = i4;
        Integer numValueOf4 = Integer.valueOf(i3);
        Integer numValueOf5 = Integer.valueOf(mt0Var.a);
        Integer numValueOf6 = Integer.valueOf(i7);
        Number[] numberArr2 = new Number[6];
        numberArr2[0] = fValueOf2;
        numberArr2[i14] = numValueOf4;
        numberArr2[2] = fValueOf;
        numberArr2[3] = numValueOf5;
        numberArr2[i13] = fValueOf3;
        numberArr2[5] = numValueOf6;
        hod.a(hodVar, new float[]{50.0f, 26.0f, 67.0f, 29.0f, 75.0f, 41.0f, 76.0f, 54.0f, 71.0f, 66.0f, 60.0f, 73.0f, 50.0f, 75.0f, 40.0f, 73.0f, 29.0f, 66.0f, 24.0f, 54.0f, 25.0f, 41.0f, 33.0f, 29.0f}, i2, 0.0f, hodVar.l(41.0f, 40.0f, 42.0f, numberArr2), 20);
        u6e.A(61.0f, 15.0f, 3.2f, f2, i, hodVar);
        u6e.z(41.0f, 10.5f, 5.0f, f2, i, iF0, hodVar);
        u6e.Z(hodVar, 50.0f, 10.5f, 5.2f, i, f2, 0, 192);
        u6e.d0(50.0f, 62.0f, 3.8f, f2, i, -14412257, hodVar);
        hod.g(hodVar, -1, 0.0f, null, new h32((byte) 8), 6);
        u6e.c0(hodVar, 50.0f, 24.0f, i, f2);
        Integer numValueOf7 = Integer.valueOf(dbg.f0(0.35f, iF0, i3));
        Float fValueOf4 = Float.valueOf(0.5f);
        Integer numValueOf8 = Integer.valueOf(iF0);
        Integer numValueOf9 = Integer.valueOf(dbg.f0(0.3f, iF0, -14018744));
        Number[] numberArr3 = new Number[6];
        numberArr3[0] = fValueOf2;
        numberArr3[i14] = numValueOf7;
        numberArr3[2] = fValueOf4;
        numberArr3[3] = numValueOf8;
        numberArr3[i13] = fValueOf3;
        numberArr3[5] = numValueOf9;
        hod.p(hodVar, new float[]{23.0f, 46.0f, 22.0f, 34.0f, 30.0f, 24.0f, 42.0f, 19.0f, 55.0f, 18.0f, 68.0f, 22.0f, 77.0f, 31.0f, 78.0f, 46.0f, 72.0f, 37.0f, 66.0f, 40.0f, 61.0f, 32.0f, 55.0f, 38.0f, 49.0f, 31.0f, 43.0f, 38.0f, 38.0f, 31.0f, 33.0f, 39.0f, 28.0f, 36.0f}, 1.4f, iF0, 0.0f, hodVar.j(30.0f, 18.0f, 60.0f, 42.0f, numberArr3), 8);
        hod.x(hodVar, dbg.f0(0.45f, iF0, -1), 1.4f, 0.55f, null, new h32((byte) 9), 8);
        int[] iArr2 = {-1, i14};
        for (int i15 = 0; i15 < 2; i15++) {
            int i16 = iArr2[i15];
            float f7 = i16;
            float f8 = (13.0f * f7) + 50.0f;
            Float fValueOf5 = Float.valueOf(0.4f);
            Number[] numberArr4 = new Number[6];
            numberArr4[0] = fValueOf2;
            numberArr4[1] = -1;
            numberArr4[2] = fValueOf5;
            numberArr4[3] = -3114;
            numberArr4[i13] = fValueOf3;
            numberArr4[5] = -2512793;
            hod.g(hodVar, -3114, 0.0f, hodVar.j((f7 * 8.0f) + f8, 4.0f, f8, 27.0f, numberArr4), new r30(f8, i16, (byte) 10), 2);
        }
        hod.x(hodVar, -3631782, 0.9f, 0.6f, null, new h32((byte) 10), 8);
        hodVar.r();
        hodVar.n(fV, 87.0f, 48.0f);
        hodVar.k(87.0f, 48.0f, 87.0f, 52.0f, 1.0f, 1.0f, -13426642);
        Integer numValueOf10 = Integer.valueOf(dbg.f0(0.45f, -1750963, -14018744));
        Number[] numberArr5 = new Number[6];
        numberArr5[0] = fValueOf2;
        numberArr5[1] = -6496;
        numberArr5[2] = fValueOf;
        numberArr5[3] = -1750963;
        numberArr5[i13] = fValueOf3;
        numberArr5[5] = numValueOf10;
        hod.e(hodVar, 87.0f, 61.0f, 7.0f, 9.0f, -1750963, 0.0f, hodVar.l(85.5f, 60.0f, 10.0f, numberArr5), 32);
        hod.x(hodVar, dbg.f0(0.5f, -1750963, -14018744), 0.7f, 0.6f, null, new h32((byte) 11), 8);
        hod.g(hodVar, -13426642, 0.0f, null, new h32(hodVar, (byte) 12), 6);
        hodVar.k(87.0f, 71.5f, b3.c(f2, 0.2f, 0.8f, 87.0f, 2), 75.5f, 1.2f, 1.0f, -19154);
        hodVar.m();
        hodVar.m();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String I(String str, uu5 uu5Var) {
        str.getClass();
        switch (str.hashCode()) {
            case -2103260160:
                if (str.equals("comment_error_comments_closed")) {
                    return cg5.l(uu5Var, 1039253845, R.string.comment_error_comments_closed, uu5Var, false);
                }
                break;
            case -1728868654:
                if (str.equals("comment_error_english_only")) {
                    return cg5.l(uu5Var, 1039226162, R.string.comment_error_english_only, uu5Var, false);
                }
                break;
            case -1337356823:
                if (str.equals("comment_error_reply_failed")) {
                    return cg5.l(uu5Var, 1039234418, R.string.comment_error_reply_failed, uu5Var, false);
                }
                break;
            case -1265183504:
                if (str.equals("comment_error_validation")) {
                    return cg5.l(uu5Var, 1039228912, R.string.comment_error_validation, uu5Var, false);
                }
                break;
            case -1179079217:
                if (str.equals("comment_error_delete_conflict")) {
                    return cg5.l(uu5Var, 1039243093, R.string.comment_error_delete_conflict, uu5Var, false);
                }
                break;
            case -1050195209:
                if (str.equals("error_network")) {
                    return cg5.l(uu5Var, 1039262149, R.string.error_network, uu5Var, false);
                }
                break;
            case -917732417:
                if (str.equals("comment_error_not_found")) {
                    return cg5.l(uu5Var, 1039220879, R.string.comment_error_not_found, uu5Var, false);
                }
                break;
            case -830430293:
                if (str.equals("comment_error_unauthorized")) {
                    return cg5.l(uu5Var, 1039218162, R.string.comment_error_unauthorized, uu5Var, false);
                }
                break;
            case -397813340:
                if (str.equals("comment_error_no_tmdb_match")) {
                    return cg5.l(uu5Var, 1039259731, R.string.comment_error_no_tmdb_match, uu5Var, false);
                }
                break;
            case 270373259:
                if (str.equals("comment_error_no_trakt_match")) {
                    return cg5.l(uu5Var, 1039256820, R.string.comment_error_no_trakt_match, uu5Var, false);
                }
                break;
            case 352148636:
                if (str.equals("comment_min_words")) {
                    return cg5.l(uu5Var, 1039215625, R.string.comment_min_words, uu5Var, false);
                }
                break;
            case 518955164:
                if (str.equals("comment_error_update_failed")) {
                    return cg5.l(uu5Var, 1039237267, R.string.comment_error_update_failed, uu5Var, false);
                }
                break;
            case 648123742:
                if (str.equals("comment_error_read_only")) {
                    return cg5.l(uu5Var, 1039251023, R.string.comment_error_read_only, uu5Var, false);
                }
                break;
            case 833103006:
                if (str.equals("comment_error_unsupported")) {
                    return cg5.l(uu5Var, 1039248337, R.string.comment_error_unsupported, uu5Var, false);
                }
                break;
            case 1081411365:
                if (str.equals("comment_error_post_failed")) {
                    return cg5.l(uu5Var, 1039231633, R.string.comment_error_post_failed, uu5Var, false);
                }
                break;
            case 1118266042:
                if (str.equals("error_failed_load_replies")) {
                    return cg5.l(uu5Var, 1039264529, R.string.error_failed_load_replies, uu5Var, false);
                }
                break;
            case 1708753825:
                if (str.equals("comment_error_quota")) {
                    return cg5.l(uu5Var, 1039245771, R.string.comment_error_quota, uu5Var, false);
                }
                break;
            case 1810133370:
                if (str.equals("comment_error_delete_failed")) {
                    return cg5.l(uu5Var, 1039240147, R.string.comment_error_delete_failed, uu5Var, false);
                }
                break;
            case 1832086025:
                if (str.equals("comment_error_conflict")) {
                    return cg5.l(uu5Var, 1039223470, R.string.comment_error_conflict, uu5Var, false);
                }
                break;
        }
        uu5Var.i0(1039266503);
        uu5Var.r(false);
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x058a  */
    public static final void J(float f2, int i, hod hodVar) {
        byte b2;
        int i2;
        int i3;
        int i4;
        mt0 mt0Var = hodVar.a;
        int i5 = mt0Var.a;
        Float fValueOf = Float.valueOf(0.0f);
        int i6 = mt0Var.i;
        Integer numValueOf = Integer.valueOf(i6);
        Float fValueOf2 = Float.valueOf(0.45f);
        int i7 = mt0Var.a;
        Integer numValueOf2 = Integer.valueOf(i7);
        Float fValueOf3 = Float.valueOf(1.0f);
        int i8 = mt0Var.g;
        int i9 = 2;
        hod.g(hodVar, i5, 0.0f, hodVar.j(26.0f, 70.0f, 74.0f, 104.0f, fValueOf, numValueOf, fValueOf2, numValueOf2, fValueOf3, Integer.valueOf(i8)), new i22((byte) 15), 2);
        hod.g(hodVar, -2893594, 0.0f, null, new i22((byte) 25), 6);
        hod.q(hodVar, 36.5f, 79.0f, 27.0f, 19.0f, 6.0f, -2893594, 0.0f, hod.C(79.0f, 98.0f, -2893594, -8550749, hodVar), 64);
        int i10 = -2893594;
        hod.q(hodVar, 39.0f, 81.5f, 22.0f, 14.0f, 4.5f, -15591629, 0.0f, hod.C(81.5f, 95.5f, -15591629, -14011293, hodVar), 64);
        float fMax = (Math.max(k2g.M(k2g.C(f2, 2, 4), 0.1f, 0.2f), k2g.M(k2g.C(f2, 2, 4), 0.3f, 0.2f)) * 0.45f) + 0.55f;
        hod.b(hodVar, 50.0f, 88.5f, 8.0f, -36978, 0.0f, hodVar.h(50.0f, 88.5f, 8.0f, fMax * 0.6f, -36978), 16);
        hod.g(hodVar, -36978, (fMax * 0.5f) + 0.5f, null, new k22((byte) 4), 4);
        hod.q(hodVar, 42.0f, 64.0f, 16.0f, 10.0f, 3.0f, -8550749, 0.0f, hod.C(64.0f, 74.0f, -8550749, dbg.f0(0.4f, -8550749, -14018744), hodVar), 64);
        hod.x(hodVar, -2893594, 1.2f, 0.7f, null, new k22((byte) 6), 8);
        hodVar.r();
        float fV = k2g.V(f2, 0, 6) * 3.5f;
        hodVar.y(0.0f, k2g.U(f2, 0.25f, 2) * 0.7f);
        hodVar.n(fV, 50.0f, 68.0f);
        hod.e(hodVar, 50.0f, 72.5f, 21.0f, 3.5f, -14018744, 0.3f, null, 64);
        hodVar.r();
        hodVar.n(k2g.U(f2, -0.15f, 1) * 9.0f, 50.0f, 20.0f);
        hod.x(hodVar, -8550749, 1.6f, 0.0f, null, new k22((byte) 7), 12);
        float fD = lra.D((float) Math.cos(k2g.L(f2, 3, 4)), 0.5f, 0.5f, 0.5f);
        hod hodVar2 = hodVar;
        hod.b(hodVar2, 50.0f, 7.5f, 9.0f, -36978, 0.0f, hodVar.h(50.0f, 7.5f, 9.0f, fD + 0.25f, -36978), 16);
        int i11 = -1;
        hod.b(hodVar2, 50.0f, 7.5f, 3.2f, -36978, 0.0f, hodVar2.l(48.8f, 6.3f, 3.6f, fValueOf, Integer.valueOf(dbg.f0(fD + 0.4f, -36978, -1)), fValueOf3, -36978), 16);
        hodVar2.m();
        int[] iArr = {-1, 1};
        int i12 = 0;
        while (i12 < i9) {
            int i13 = iArr[i12];
            float f3 = i13;
            float f4 = (28.5f * f3) + 50.0f;
            Integer numValueOf3 = Integer.valueOf(i11);
            Float fValueOf4 = Float.valueOf(0.5f);
            Integer numValueOf4 = Integer.valueOf(i10);
            int i14 = i9;
            Number[] numberArr = new Number[6];
            numberArr[0] = fValueOf;
            numberArr[1] = numValueOf3;
            numberArr[i14] = fValueOf4;
            numberArr[3] = numValueOf4;
            numberArr[4] = fValueOf3;
            numberArr[5] = -8550749;
            int i15 = i12;
            hod.b(hodVar2, f4, 46.0f, 6.4f, i10, 0.0f, hodVar2.l(f4 - 2.0f, 44.0f, 8.0f, numberArr), 16);
            hodVar2 = hodVar;
            hod.b(hodVar2, f4, 46.0f, 4.2f, -15591629, 0.0f, null, 48);
            hodVar2.r();
            hodVar2.n(k2g.C(f2, i13 < 0 ? 1 : i14, 4) * 360.0f * f3, f4, 46.0f);
            hod.x(hodVar2, -7670529, 1.4f, 0.0f, null, new l22(f4, (byte) 3), 12);
            hodVar2.m();
            i12 = i15 + 1;
            i9 = i14;
            i11 = -1;
            i10 = -2893594;
        }
        int i16 = i9;
        int i17 = mt0Var.a;
        Integer numValueOf5 = Integer.valueOf(i6);
        Float fValueOf5 = Float.valueOf(0.42f);
        Integer numValueOf6 = Integer.valueOf(i7);
        Integer numValueOf7 = Integer.valueOf(i8);
        Number[] numberArr2 = new Number[6];
        numberArr2[0] = fValueOf;
        numberArr2[1] = numValueOf5;
        numberArr2[i16] = fValueOf5;
        numberArr2[3] = numValueOf6;
        numberArr2[4] = fValueOf3;
        numberArr2[5] = numValueOf7;
        hod.g(hodVar2, i17, 0.0f, hodVar2.l(38.0f, 28.0f, 50.0f, numberArr2), new k22((byte) 8), 2);
        hod.x(hodVar, mt0Var.i, 1.4f, 0.6f, null, new k22((byte) 9), 8);
        hodVar.r();
        hodVar.n(-28.0f, 36.0f, 27.0f);
        int i18 = 3;
        hod.e(hodVar, 36.0f, 27.0f, 6.5f, 3.0f, -1, 0.55f, null, 64);
        hodVar.m();
        float fB = k2g.B(f2, 0.5f, 1);
        hod.x(hodVar, -1, 3.4f, ((float) Math.sin(fB * 3.1415927f)) * 0.7f, null, new l22((((210.0f * fB) + 165.0f) * 3.1415927f) / 180.0f, (byte) 4), 8);
        hod.q(hodVar, 26.5f, 32.0f, 47.0f, 30.0f, 13.5f, -2893594, 0.0f, hod.C(32.0f, 62.0f, -2893594, -8550749, hodVar), 64);
        hod.q(hodVar, 28.5f, 34.0f, 43.0f, 26.0f, 11.5f, -15591629, 0.0f, hod.C(34.0f, 60.0f, -15591629, -14011293, hodVar), 64);
        Integer numValueOf8 = Integer.valueOf(dbg.B(-7670529, b3.d(f2, 0.06f, 0.3f, 4, 4)));
        Integer numValueOf9 = Integer.valueOf(dbg.B(-7670529, 0.0f));
        Number[] numberArr3 = new Number[4];
        numberArr3[0] = fValueOf;
        numberArr3[1] = numValueOf8;
        numberArr3[i16] = fValueOf3;
        numberArr3[3] = numValueOf9;
        hod.e(hodVar, 50.0f, 47.0f, 20.0f, 12.0f, -7670529, 0.0f, hodVar.l(50.0f, 46.0f, 20.0f, numberArr3), 32);
        int i19 = -7670529;
        float f5 = 1.0f;
        float fU = 1.0f - (k2g.u(f2) * 0.9f);
        float fH = k2g.H(f2) * 1.8f;
        int i20 = 4;
        int i21 = 1;
        int i22 = i16;
        int i23 = 9;
        u6e.A(52.0f, 14.5f, 2.4f, f2, i, hodVar);
        final int i24 = i;
        hod hodVar3 = hodVar;
        int i25 = -1;
        int[] iArr2 = {-1, 1};
        int i26 = 0;
        while (i26 < i22) {
            final int i27 = iArr2[i26];
            final float f6 = (i27 * 9.2f) + 50.0f + fH;
            if (i24 == i21 || i24 == i23 || (i24 == i22 && i27 == i21)) {
                i24 = i24;
                i25 = i25;
                i2 = i26;
                i3 = i19;
                hod.x(hodVar, i3, 2.2f, 0.0f, null, new e22(f6, (byte) 29), 12);
            } else {
                hodVar3.r();
                i2 = i26;
                hodVar3.s(f5, fU, f6, 44.5f);
                switch (i24) {
                    case 3:
                        int i28 = i19;
                        hod.x(hodVar, i28, 1.7f, 0.0f, null, new l22(f6, (byte) 0), 12);
                        i4 = i28;
                        hod.b(hodVar, f6, 44.5f, 1.4719999f, i4, 0.0f, null, 48);
                        i3 = i4;
                        break;
                    case 4:
                        i25 = i25;
                        i2 = i2;
                        i19 = i19;
                        hod.q(hodVar, f6 - 3.4499998f, 44.73f, 6.8999996f, 2.76f, 1.38f, i19, 0.0f, null, 192);
                        i3 = i19;
                        break;
                    case 5:
                    case 8:
                        i24 = i24;
                        i25 = i25;
                        i2 = i2;
                        i3 = i19;
                        hod.g(hodVar, i3, 0.0f, null, new gt5() { // from class: m22
                            @Override // defpackage.gt5
                            public final Object j(Object obj) {
                                god godVar = (god) obj;
                                godVar.getClass();
                                float f7 = i27 * 4.6f * 0.72f;
                                float f8 = f6;
                                float f9 = f8 + f7;
                                float f10 = f8 - f7;
                                float f11 = i24 == 8 ? 2.53f : 0.0f;
                                godVar.e(f9, 43.35f);
                                godVar.d(f10, f11 + 43.35f);
                                godVar.b(f10, 49.329998f, f9, 49.329998f, f9, 43.35f);
                                godVar.m();
                                return woi.a;
                            }
                        }, 6);
                        break;
                    case 6:
                        i4 = i19;
                        hod.v(hodVar, f6, 44.5f, ((k2g.V(f2, i18, i20) * 0.12f) + 0.98f) * 4.6f, i4, 0.0f, null, 208);
                        i3 = i4;
                        break;
                    case 7:
                        i24 = i24;
                        i25 = i25;
                        i2 = i2;
                        int i29 = i19;
                        hod.e(hodVar, b3.d(f2, 0.4f, f6, 6, i20), 44.96f, 1.9319999f, 2.76f, i29, 0.0f, null, 96);
                        i3 = i29;
                        break;
                    default:
                        i2 = i2;
                        i25 = -1;
                        hod.q(hodVar, f6 - 2.76f, 39.9f, 5.52f, 9.2f, 2.76f, i19, 0.0f, hod.C(39.9f, 49.1f, dbg.f0(0.6f, i19, i25), i19, hodVar3), 64);
                        i3 = i19;
                        break;
                }
                hodVar.m();
            }
            i26 = i2 + 1;
            hodVar3 = hodVar;
            i19 = i3;
            i24 = i24;
            i25 = i25;
            i22 = 2;
            f5 = 1.0f;
            i23 = 9;
            i21 = 1;
            i20 = 4;
            i18 = 3;
        }
        int i30 = i24;
        int i31 = i19;
        float f7 = 53.5f;
        if (i30 != 0) {
            if (i30 != 1) {
                b2 = 2;
                if (i30 != 2) {
                    if (i30 == 3) {
                        hod.x(hodVar, i31, 1.5f, 0.0f, null, new c22(f7, f2, (byte) 21), 12);
                    } else if (i30 != 6) {
                        u6e.d0(50.0f, 53.5f, 4.4f, f2, i30, i31, hodVar);
                    } else {
                        hod.g(hodVar, i31, 0.0f, null, new l22(53.5f, (byte) 1), 6);
                    }
                }
            } else {
                hod.g(hodVar, i31, 0.0f, null, new l22(53.5f, (byte) 1), 6);
            }
            hod.g(hodVar, -1, 0.12f, null, new k22((byte) 10), 4);
            u6e.c0(hodVar, 44.0f, 27.0f, i30, f2);
            hodVar.m();
        }
        b2 = 2;
        hod.x(hodVar, i31, 1.7f, 0.0f, null, new l22(53.5f, b2), 12);
        hod.g(hodVar, -1, 0.12f, null, new k22((byte) 10), 4);
        u6e.c0(hodVar, 44.0f, 27.0f, i30, f2);
        hodVar.m();
    }

    public static final wh9 K(r48 r48Var) {
        int iOrdinal = r48Var.ordinal();
        if (iOrdinal == 0) {
            return wh9.t;
        }
        if (iOrdinal == 1) {
            return wh9.u;
        }
        if (iOrdinal == 2) {
            return wh9.v;
        }
        if (iOrdinal == 3) {
            return wh9.w;
        }
        if (iOrdinal == 4) {
            return wh9.z;
        }
        qp3.c();
        return null;
    }

    public static final void L(EditorInfo editorInfo, CharSequence charSequence, long j, ww6 ww6Var) {
        int i;
        int i2;
        boolean z;
        int i3 = ww6Var.e;
        int i4 = ww6Var.d;
        boolean z2 = ww6Var.a;
        if (i3 == 1) {
            i = !z2 ? 0 : 6;
        } else if (i3 == 0) {
            i = 1;
        } else if (i3 == 2) {
            i = 2;
        } else if (i3 == 6) {
            i = 5;
        } else if (i3 == 5) {
            i = 7;
        } else if (i3 == 3) {
            i = 3;
        } else if (i3 == 4) {
            i = 4;
        } else {
            if (i3 != 7) {
                ds.r("invalid ImeAction");
                return;
            }
        }
        editorInfo.imeOptions = i;
        pd8 pd8Var = ww6Var.f;
        if (e77.i(pd8Var, pd8.u)) {
            editorInfo.hintLocales = null;
        } else {
            ArrayList arrayList = new ArrayList(rl2.t0(pd8Var, 10));
            Iterator it = pd8Var.q.iterator();
            while (it.hasNext()) {
                arrayList.add(((kd8) it.next()).a);
            }
            Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
            editorInfo.hintLocales = new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length));
        }
        if (i4 == 1) {
            i2 = 1;
        } else if (i4 == 2) {
            editorInfo.imeOptions |= Integer.MIN_VALUE;
            i2 = 1;
        } else if (i4 == 3) {
            i2 = 2;
        } else if (i4 == 4) {
            i2 = 3;
        } else {
            i2 = 17;
            if (i4 != 5) {
                if (i4 == 6) {
                    i2 = 33;
                } else if (i4 == 7) {
                    i2 = 129;
                } else if (i4 == 8) {
                    i2 = 18;
                } else if (i4 == 9) {
                    i2 = 8194;
                } else if (i4 == 10) {
                    i2 = 145;
                } else if (i4 == 11) {
                    i2 = 113;
                } else if (i4 == 12) {
                    i2 = 97;
                } else if (i4 == 13) {
                    i2 = 49;
                } else if (i4 == 14) {
                    i2 = 65;
                } else if (i4 == 15) {
                    i2 = 81;
                } else if (i4 == 16) {
                    i2 = 177;
                } else if (i4 == 17) {
                    i2 = 193;
                } else if (i4 == 18) {
                    i2 = 4;
                } else {
                    i2 = 20;
                    if (i4 != 19) {
                        if (i4 == 20) {
                            i2 = 36;
                        } else if (i4 == 21) {
                            i2 = 4098;
                        } else if (i4 == 22) {
                            i2 = 12290;
                        } else if (i4 == 23) {
                            i2 = 8210;
                        } else if (i4 == 24) {
                            i2 = 4114;
                        } else {
                            if (i4 != 25) {
                                ds.r("Invalid Keyboard Type");
                                return;
                            }
                            i2 = 12306;
                        }
                    }
                }
            }
        }
        editorInfo.inputType = i2;
        if (!z2 && (i2 & 15) == 1) {
            i2 |= 131072;
            editorInfo.inputType = i2;
            if (ww6Var.e == 1) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if ((i2 & 15) == 1) {
            int i5 = ww6Var.b;
            if (i5 == 1) {
                i2 |= 4096;
                editorInfo.inputType = i2;
            } else if (i5 == 2) {
                i2 |= 8192;
                editorInfo.inputType = i2;
            } else if (i5 == 3) {
                i2 |= 16384;
                editorInfo.inputType = i2;
            }
            if (ww6Var.c) {
                i2 |= 32768;
                editorInfo.inputType = i2;
            }
            if (Build.VERSION.SDK_INT >= 37) {
                editorInfo.inputType = i2 | 2097152;
            }
        }
        int i6 = h5h.c;
        editorInfo.initialSelStart = (int) (j >> 32);
        editorInfo.initialSelEnd = (int) (j & 4294967295L);
        xm4.d(editorInfo, charSequence);
        editorInfo.imeOptions |= 33554432;
        if (mdg.a && i4 != 7 && i4 != 10 && i4 != 8 && i4 != 23 && i4 != 24 && i4 != 25) {
            if (Build.VERSION.SDK_INT >= 35) {
                wm4.c(editorInfo, true);
            }
            Bundle bundle = editorInfo.extras;
            if (bundle == null) {
                bundle = new Bundle();
                editorInfo.extras = bundle;
            }
            bundle.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
            o4.t(editorInfo);
            return;
        }
        if (Build.VERSION.SDK_INT >= 35) {
            z = false;
            wm4.c(editorInfo, false);
        } else {
            z = false;
        }
        Bundle bundle2 = editorInfo.extras;
        if (bundle2 == null) {
            bundle2 = new Bundle();
            editorInfo.extras = bundle2;
        }
        bundle2.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", z);
    }

    public static final b1d M(b1d b1dVar, b1d b1dVar2) {
        b1dVar.getClass();
        if (b1dVar2 == null) {
            return b1dVar;
        }
        b1d b1dVarI = b1dVar.i(b1dVar2);
        return b1dVarI.j() ? b1d.e : new b1d((float) Math.floor(b1dVarI.a), (float) Math.floor(b1dVarI.b), (float) Math.ceil(b1dVarI.c), (float) Math.ceil(b1dVarI.d));
    }

    public static void N(hod hodVar, float f2, float f3, float f4, float f5, float f6, int i, int i2, float f7, float f8, int i3) {
        hod hodVar2;
        float f9;
        int i4;
        char c2;
        float f10 = (i3 & 128) != 0 ? 1.0f : f7;
        boolean z = (i3 & 256) != 0;
        hodVar.r();
        float fU = k2g.U(f5, f6, 5);
        float fU2 = k2g.U(f5, f6 + 0.3f, 3);
        float fU3 = k2g.U(f5, f6 + 0.6f, 4);
        if (z) {
            float f11 = f3 - (f4 * 0.6f);
            float f12 = f4 * 3.2f;
            f9 = f2;
            c2 = 4;
            hodVar2 = hodVar;
            hodVar2.d(f9, f11, f12, f12, i, lra.D(fU, 0.15f, 0.85f, f10), hodVar.h(f9, f11, f12, 0.6f, i));
            i4 = i;
        } else {
            hodVar2 = hodVar;
            f9 = f2;
            i4 = i;
            c2 = 4;
        }
        hodVar2.n(f8, f9, f3);
        float f13 = (0.2f * f4) + f3;
        Float fValueOf = Float.valueOf(0.0f);
        Integer numValueOf = Integer.valueOf(dbg.f0(0.7f, i4, -1));
        Float fValueOf2 = Float.valueOf(0.38f);
        Integer numValueOf2 = Integer.valueOf(i4);
        Float fValueOf3 = Float.valueOf(1.0f);
        Integer numValueOf3 = Integer.valueOf(i2);
        Number[] numberArr = new Number[6];
        numberArr[0] = fValueOf;
        numberArr[1] = numValueOf;
        numberArr[2] = fValueOf2;
        numberArr[3] = numValueOf2;
        numberArr[c2] = fValueOf3;
        numberArr[5] = numValueOf3;
        hodVar.f(i4, f10, hodVar2.l(f9, f13, 3.6f * f4, numberArr), new jt0(((0.45f * fU) + 3.2f) * f4, fU3, f9, f4, f3, f4 * 0.6f * fU2, (byte) 2));
        hodVar.f(-1, f10 * 0.9f, null, new jt0(lra.D(fU, 0.3f, 1.6f, f4), -fU3, f2, 0.55f * f4, f13, f4 * 0.3f * fU2, (byte) 2));
        hodVar.m();
    }

    public static final void a(String str, String str2, String str3, et5 et5Var, et5 et5Var2, String str4, Integer num, uu5 uu5Var, int i, int i2) {
        et5 et5Var3;
        int i3;
        String str5;
        int i4;
        Integer num2;
        int i5;
        et5 et5Var4;
        String str6;
        Integer num3;
        boolean z;
        et5 et5Var5;
        str.getClass();
        uu5Var.k0(1536595438);
        int i6 = i | (uu5Var.g(str) ? 4 : 2);
        if ((i & 48) == 0) {
            i6 |= uu5Var.g(str2) ? 32 : 16;
        }
        int i7 = i6 | (uu5Var.g(str3) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        int i8 = i2 & 16;
        if (i8 != 0) {
            i3 = i7 | 24576;
            et5Var3 = et5Var2;
        } else {
            et5Var3 = et5Var2;
            i3 = i7 | (uu5Var.i(et5Var3) ? 16384 : 8192);
        }
        int i9 = i2 & 32;
        if (i9 != 0) {
            i4 = i3 | 196608;
            str5 = str4;
        } else {
            str5 = str4;
            i4 = i3 | (uu5Var.g(str5) ? 131072 : 65536);
        }
        int i10 = i2 & 64;
        if (i10 != 0) {
            i5 = i4 | 1572864;
            num2 = num;
        } else {
            num2 = num;
            i5 = i4 | (uu5Var.g(num2) ? 1048576 : 524288);
        }
        if (uu5Var.Y(i5 & 1, (599187 & i5) != 599186)) {
            et5 et5Var6 = i8 != 0 ? null : et5Var3;
            String str7 = i9 != 0 ? null : str5;
            Integer num4 = i10 != 0 ? null : num2;
            l76 l76Var = (l76) uu5Var.k(x13.h);
            pg1 pg1Var = xe8.H;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarT = ttf.t(pr9Var, 85.0f);
            bo2 bo2VarA = zn2.a(jn4.c, pg1Var, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarT);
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
            tl8.P(e00Var, uu5Var, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, wa9VarC);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            sr9 sr9VarP = ttf.p(pr9Var, 72.0f);
            jhd jhdVar = khd.a;
            sr9 sr9VarG = dtk.g(sr9VarP, jhdVar);
            boolean z3 = (et5Var == null && et5Var6 == null) ? false : true;
            jy1 jy1Var = a13.a;
            byte b2 = 3;
            if (et5Var6 == null) {
                uu5Var.i0(-35856365);
                z = false;
                uu5Var.r(false);
                et5Var5 = null;
            } else {
                uu5Var.i0(-35856364);
                boolean zI = uu5Var.i(l76Var) | uu5Var.g(et5Var6);
                Object objT = uu5Var.T();
                if (zI || objT == jy1Var) {
                    objT = new vg0(l76Var, et5Var6, (byte) 3);
                    uu5Var.t0(objT);
                }
                z = false;
                uu5Var.r(false);
                et5Var5 = (et5) objT;
            }
            boolean z4 = (i5 & 7168) == 2048 ? true : z;
            Object objT2 = uu5Var.T();
            if (z4 || objT2 == jy1Var) {
                objT2 = new ga(et5Var, (byte) 10);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarS = ayc.s(sr9VarG, z3, null, null, null, et5Var5, (et5) objT2, 238);
            zk4 zk4Var = sl8.a;
            int i11 = i5;
            et5 et5Var7 = et5Var6;
            gjg.a(sr9VarS, jhdVar, ((pl8) uu5Var.k(zk4Var)).a.r, 0L, 0.0f, 0.0f, null, ul8.N(-1796625993, new hz0(str3, str, b2), uu5Var), uu5Var, 12582912, 120);
            String str8 = str7;
            Integer num5 = num4;
            r9g.b(yn1.a.a(pr9Var, xe8.w), str8, num5, uu5Var, (i11 >> 12) & 1008, 0);
            b3.t(uu5Var, true, pr9Var, 8.0f, uu5Var);
            r4h.b(str, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.n, uu5Var, i11 & 14, 24960, 109562);
            uu5 uu5Var2 = uu5Var;
            if (str2 == null || str2.length() == 0) {
                uu5Var2.i0(-2129170070);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-2129481744);
                r4h.b(str2, null, wl2.c(0.6f, ((pl8) uu5Var2.k(zk4Var)).a.q), null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.o, uu5Var, (i11 >> 3) & 14, 24960, 109562);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            et5Var4 = et5Var7;
            str6 = str8;
            num3 = num5;
        } else {
            uu5Var.b0();
            et5Var4 = et5Var3;
            str6 = str5;
            num3 = num2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t14(str, str2, str3, et5Var, et5Var4, str6, num3, i, i2);
        }
    }

    public static final void b(int i, uu5 uu5Var) {
        uu5Var.k0(1242638909);
        if (uu5Var.Y(i & 1, i != 0)) {
            pg1 pg1Var = xe8.H;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarT = ttf.t(pr9Var, 85.0f);
            bo2 bo2VarA = zn2.a(jn4.c, pg1Var, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarT);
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
            sr9 sr9VarG = dtk.g(ttf.p(pr9Var, 72.0f), khd.a);
            zk4 zk4Var = sl8.a;
            long jC = wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var)).a.r);
            dl6 dl6Var = qt.e;
            tn1.a(0, uu5Var, v76.w(sr9VarG, jC, dl6Var));
            ayc.k(uu5Var, ttf.h(pr9Var, 8.0f));
            tn1.a(0, uu5Var, v76.w(dtk.g(ttf.h(ttf.t(pr9Var, 70.0f), 14.0f), khd.b(2.0f)), wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var)).a.r), dl6Var));
            ayc.k(uu5Var, ttf.h(pr9Var, 4.0f));
            tn1.a(0, uu5Var, v76.w(dtk.g(ttf.h(ttf.t(pr9Var, 50.0f), 12.0f), khd.b(2.0f)), wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var)).a.r), dl6Var));
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qj3(i, (byte) 2);
        }
    }

    public static final void c(String str, String str2, boolean z, et5 et5Var, et5 et5Var2, String str3, uu5 uu5Var, int i) {
        str.getClass();
        str2.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(1629710187);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(str2) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192) | (uu5Var.g(str3) ? 131072 : 65536);
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            boolean z2 = ((i2 & 896) == 256) | ((i2 & 57344) == 16384);
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new k20((byte) 2, et5Var2, z);
                uu5Var.t0(objT);
            }
            qf2.a((et5) objT, null, null, 0L, null, null, null, ul8.N(2144675012, new c62(str3, str, str2, et5Var2, z, et5Var), uu5Var), uu5Var, 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ag((Object) str, (Object) str2, z, et5Var, et5Var2, (Object) str3, i, (byte) 3);
        }
    }

    public static final void d(final String str, final float f2, final float f3, sr9 sr9Var, uu5 uu5Var, final int i) {
        final sr9 sr9Var2;
        uu5Var.k0(448818556);
        byte b2 = 2;
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.d(f2) ? 32 : 16) | 24576;
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            egc egcVar = sl8.a;
            long j = ((pl8) uu5Var.k(egcVar)).a.a;
            long jC = wl2.c(0.2f, ((pl8) uu5Var.k(egcVar)).a.s);
            zz zzVarB = b00.b(zsk.t(f2, 0.0f, 1.0f), ayc.o0(300, 0, null, 6), "progressAnimation", null, uu5Var, 3072, 20);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarP = ttf.p(pr9Var, f3);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarP);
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
            sr9 sr9VarD = ttf.d(pr9Var, 1.0f);
            boolean zF = uu5Var.f(jC);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zF || objT == obj) {
                objT = new xa(jC, b2);
                uu5Var.t0(objT);
            }
            bn1.a(sr9VarD, (gt5) objT, uu5Var, 6);
            sr9 sr9VarD2 = ttf.d(pr9Var, 1.0f);
            boolean zG = uu5Var.g(zzVarB) | uu5Var.f(j);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                objT2 = new e20(j, zzVarB, (byte) 1);
                uu5Var.t0(objT2);
            }
            bn1.a(sr9VarD2, (gt5) objT2, uu5Var, 6);
            hv6 hv6Var = new hv6((Context) uu5Var.k(st.b));
            hv6Var.c = str;
            qgl.a(hv6Var.a(), null, dtk.g(leg.F0(ttf.d(pr9Var, 1.0f), 5.0f), khd.a), s73.a, uu5Var, 1572912, 1976);
            uu5Var.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str, f2, f3, sr9Var2, i) { // from class: gg2
                public final /* synthetic */ String q;
                public final /* synthetic */ float t;
                public final /* synthetic */ float u;
                public final /* synthetic */ sr9 v;

                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(3457);
                    ry1.d(this.q, this.t, this.u, this.v, (uu5) obj2, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void e(v2 v2Var, br2 br2Var, wv0 wv0Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i) {
        v2Var.getClass();
        wv0Var.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(-1462390900);
        int i2 = i | (uu5Var.g(v2Var) ? 4 : 2) | (uu5Var.e(br2Var.ordinal()) ? 32 : 16) | (uu5Var.e(wv0Var.ordinal()) ? 256 : 128) | (uu5Var.i(gt5Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            qf2.a(et5Var, null, i53.J(6, 2, null, uu5Var), 0L, null, null, null, ul8.N(665725093, new ar2(v2Var, wv0Var, br2Var, gt5Var, (byte) 0), uu5Var), uu5Var, 12582918, 122);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0(v2Var, br2Var, wv0Var, gt5Var, et5Var, i);
        }
    }

    public static final void f(jw6 jw6Var, String str, boolean z, gt5 gt5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-332056855);
        int i2 = i | (uu5Var2.g(jw6Var) ? 4 : 2) | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128) | (uu5Var2.i(gt5Var) ? 2048 : 1024) | (uu5Var2.g(sr9Var) ? 16384 : 8192);
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            boolean z2 = ((i2 & 7168) == 2048) | ((i2 & 896) == 256);
            Object objT = uu5Var2.T();
            if (z2 || objT == a13.a) {
                objT = new sk((byte) 1, gt5Var, z);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarG0 = leg.G0(ayc.q(sr9VarF, false, null, null, (et5) objT, 15), 4.0f, 12.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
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
            jw6 jw6VarH0 = cz1.h0();
            zk4 zk4Var = sl8.a;
            rs6.a(jw6VarH0, null, ttf.p(sr9Var, 24.0f), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var2, 48, 0);
            ayc.k(uu5Var2, ttf.t(pr9Var, 16.0f));
            rs6.a(jw6Var, null, ttf.p(pr9Var, 24.0f), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var2, (i2 & 14) | 432, 0);
            ayc.k(uu5Var2, ttf.t(pr9Var, 16.0f));
            r4h.b(str, new xj7(1.0f, true), ((pl8) uu5Var2.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, (i2 >> 3) & 14, 0, 131064);
            uu5Var2 = uu5Var;
            ayc.k(uu5Var2, ttf.t(pr9Var, 8.0f));
            lt4.g(z, gt5Var, null, false, uu5Var2, (i2 >> 6) & 126, 12);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ob((Object) jw6Var, (Object) str, z, (qt5) gt5Var, sr9Var, i, (byte) 5);
        }
    }

    public static final void g(et5 et5Var, p93 p93Var, uu5 uu5Var, int i) {
        p93 p93Var2;
        p93 p93Var3;
        et5Var.getClass();
        uu5Var.k0(-298957489);
        int i2 = (uu5Var.i(et5Var) ? 4 : 2) | i | 16;
        byte b2 = 1;
        byte b3 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                p93Var3 = (p93) d26.R(r1d.a(p93.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var);
            } else {
                uu5Var.b0();
                p93Var3 = p93Var;
            }
            uu5Var.s();
            e4a e4aVarB = zsk.B(p93Var3.e, uu5Var);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (objT == obj) {
                objT = cg5.f(uu5Var);
            }
            cyf cyfVar = (cyf) objT;
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = jn4.B(uu5Var);
                uu5Var.t0(objT2);
            }
            hc3 hc3Var = (hc3) objT2;
            String strD0 = ual.d0(R.string.content_types_keep_one, uu5Var);
            do7 do7VarA = fo7.a(0, 3, uu5Var);
            et5 et5VarB = f8d.b(uu5Var);
            boolean zG = uu5Var.g(et5VarB) | uu5Var.i(p93Var3);
            Object objT3 = uu5Var.T();
            ja3 ja3Var = null;
            if (zG || objT3 == obj) {
                objT3 = new k93(et5VarB, p93Var3, ja3Var, b3);
                uu5Var.t0(objT3);
            }
            h9d h9dVarG0 = q7b.g0(do7VarA, null, (wt5) objT3, uu5Var, 14);
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            ea6 ea6VarQ = n86.q(uu5Var);
            p93 p93Var4 = p93Var3;
            p7b.s(null, ul8.N(-1788972781, new s9((Object) ea6VarQ, (Object) do7VarA, zBooleanValue, (Object) et5Var, (byte) 11), uu5Var), null, ul8.N(-1290415979, new tf0(cyfVar, b2), uu5Var), null, 0, ((pl8) uu5Var.k(sl8.a)).a.n, 0L, null, ul8.N(575230750, new f93(ea6VarQ, do7VarA, p93Var4, e4aVarB, h9dVarG0, hc3Var, strD0, cyfVar), uu5Var), uu5Var, 805309488, 437);
            p93Var2 = p93Var4;
        } else {
            uu5Var.b0();
            p93Var2 = p93Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bd2(et5Var, p93Var2, i, (byte) 21);
        }
    }

    public static final void h(fn3 fn3Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        long j;
        String strE0;
        long j2;
        int i2;
        uu5 uu5Var2 = uu5Var;
        fn3Var.getClass();
        int i3 = fn3Var.b;
        int i4 = fn3Var.a;
        dn3 dn3Var = fn3Var.d;
        uu5Var2.k0(1069180358);
        int i5 = i | (uu5Var2.i(fn3Var) ? 4 : 2) | 48;
        if (uu5Var2.Y(i5 & 1, (i5 & 19) != 18)) {
            int iOrdinal = dn3Var.ordinal();
            if (iOrdinal == 0) {
                uu5Var2.i0(985146701);
                j = akd.n(uu5Var2).a;
                uu5Var2.r(false);
            } else if (iOrdinal == 1) {
                uu5Var2.i0(985149070);
                j = akd.n(uu5Var2).j;
                uu5Var2.r(false);
            } else {
                if (iOrdinal != 2) {
                    throw q8k.g(985144101, uu5Var2, false);
                }
                uu5Var2.i0(985151659);
                j = akd.n(uu5Var2).w;
                uu5Var2.r(false);
            }
            long j3 = j;
            long j4 = fn3Var.c * 1000;
            gu3 gu3Var = gu3.a;
            String strK = gu3.k(j4 - gu3.A());
            Long lValueOf = Long.valueOf(j4);
            boolean zF = uu5Var2.f(j4);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zF || objT == jy1Var) {
                objT = new jz(j4, null);
                uu5Var2.t0(objT);
            }
            e4a e4aVarS = v76.S(strK, lValueOf, (ut5) objT, uu5Var2, 0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = leg.F0(ttf.f(pr9Var, 1.0f), 16.0f);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            pg1 pg1Var = xe8.G;
            bo2 bo2VarA = zn2.a(ee0Var, pg1Var, uu5Var2, 0);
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
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            rs6.a(ez1.w(), null, ttf.p(pr9Var, 20.0f), j3, uu5Var2, 48, 0);
            ayc.k(uu5Var2, ttf.p(pr9Var, 16.0f));
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            bo2 bo2VarA2 = zn2.a(jn4.c, pg1Var, uu5Var2, 0);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarF);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            ja3 ja3Var = null;
            r4h.b(ual.d0(R.string.settings_quota_title, uu5Var2), null, akd.n(uu5Var2).q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).j, uu5Var, 0, 0, 131066);
            r4h.b(ual.e0(R.string.settings_quota_used, new Object[]{Integer.valueOf(i4), Integer.valueOf(i3)}, uu5Var), null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var).l, uu5Var, 0, 0, 131066);
            uu5Var.r(true);
            uu5Var.r(true);
            float fT = i3 > 0 ? zsk.t(i4 / i3, 0.0f, 1.0f) : 0.0f;
            Object[] objArr = new Object[0];
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new k23((byte) 18);
                uu5Var.t0(objT2);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT2, uu5Var, 48);
            Object objT3 = uu5Var.T();
            if (objT3 == jy1Var) {
                objT3 = bf3.a(((Boolean) e4aVar.getValue()).booleanValue() ? fT : 0.0f);
                uu5Var.t0(objT3);
            }
            yz yzVar = (yz) objT3;
            Float fValueOf = Float.valueOf(fT);
            boolean zI = uu5Var.i(yzVar) | uu5Var.d(fT) | uu5Var.g(e4aVar);
            Object objT4 = uu5Var.T();
            if (zI || objT4 == jy1Var) {
                objT4 = new ya1(yzVar, fT, e4aVar, ja3Var, (byte) 1);
                uu5Var.t0(objT4);
            }
            jn4.h((ut5) objT4, uu5Var, fValueOf);
            boolean zI2 = uu5Var.i(yzVar);
            Object objT5 = uu5Var.T();
            if (zI2 || objT5 == jy1Var) {
                objT5 = new r9(yzVar, (byte) 7);
                uu5Var.t0(objT5);
            }
            r4c.c((et5) objT5, dtk.g(ttf.h(ttf.f(pr9Var, 1.0f), 6.0f), khd.b(3.0f)), j3, wl2.c(0.12f, akd.n(uu5Var).s), 1, 0.0f, null, uu5Var, 0, 96);
            int iOrdinal2 = dn3Var.ordinal();
            if (iOrdinal2 == 0) {
                uu5Var.i0(-216771096);
                strE0 = ual.e0(R.string.settings_quota_resets, new Object[]{(String) e4aVarS.getValue()}, uu5Var);
                uu5Var.r(false);
            } else if (iOrdinal2 == 1) {
                uu5Var.i0(-216767736);
                strE0 = ual.e0(R.string.settings_quota_resets, new Object[]{(String) e4aVarS.getValue()}, uu5Var);
                uu5Var.r(false);
            } else {
                if (iOrdinal2 != 2) {
                    throw q8k.g(-216773664, uu5Var, false);
                }
                uu5Var.i0(-216763541);
                strE0 = ual.e0(R.string.settings_quota_exhausted, new Object[]{(String) e4aVarS.getValue()}, uu5Var);
                uu5Var.r(false);
            }
            t5h t5hVar = akd.o(uu5Var).l;
            if (dn3Var == dn3.q) {
                uu5Var.i0(1870465672);
                long j5 = akd.n(uu5Var).s;
                uu5Var.r(false);
                j2 = j5;
            } else {
                uu5Var.i0(1870543916);
                uu5Var.r(false);
                j2 = j3;
            }
            r4h.b(strE0, null, j2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            en3 en3Var = fn3Var.e;
            if (en3Var == null) {
                uu5Var2.i0(1870630002);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1870630003);
                int iOrdinal3 = en3Var.ordinal();
                if (iOrdinal3 == 0) {
                    i2 = R.string.settings_mdblist_quota_tiers;
                } else {
                    if (iOrdinal3 != 1) {
                        qp3.c();
                        return;
                    }
                    i2 = R.string.settings_simkl_quota_tiers;
                }
                r4h.b(ual.d0(i2, uu5Var2), null, wl2.c(0.8f, akd.n(uu5Var2).s), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).l, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bd2(fn3Var, sr9Var2, i, (byte) 23);
        }
    }

    public static final void i(v2 v2Var, v2 v2Var2, v2 v2Var3, boolean z, sr9 sr9Var, List list, gt5 gt5Var, gt5 gt5Var2, et5 et5Var, gt5 gt5Var3, uu5 uu5Var, int i, int i2) {
        List list2;
        int i3;
        int i4;
        sr9 sr9Var2;
        gt5 gt5Var4;
        List list3;
        pr9 pr9Var;
        v2Var.getClass();
        v2Var2.getClass();
        v2Var3.getClass();
        uu5Var.k0(764566831);
        int i5 = i | (uu5Var.i(v2Var) ? 4 : 2) | (uu5Var.i(v2Var2) ? 32 : 16) | (uu5Var.i(v2Var3) ? 256 : 128) | (uu5Var.h(z) ? 2048 : 1024);
        int i6 = i5 | 24576;
        int i7 = i2 & 32;
        if (i7 != 0) {
            i3 = i5 | 221184;
            list2 = list;
        } else {
            list2 = list;
            i3 = i6 | (uu5Var.g(list2) ? 131072 : 65536);
        }
        int i8 = i3 | (uu5Var.i(gt5Var) ? 1048576 : 524288);
        int i9 = i2 & 128;
        if (i9 != 0) {
            i4 = i8 | 12582912;
        } else {
            i4 = i8 | (uu5Var.i(gt5Var2) ? 8388608 : 4194304);
        }
        int i10 = i4 | (uu5Var.i(et5Var) ? 67108864 : 33554432) | (uu5Var.i(gt5Var3) ? 536870912 : 268435456);
        byte b2 = 1;
        if (uu5Var.Y(i10 & 1, (306783379 & i10) != 306783378)) {
            if (i7 != 0) {
                list2 = mp4.q;
            }
            List list4 = list2;
            gt5 gt5Var5 = i9 != 0 ? null : gt5Var2;
            boolean z2 = (v2Var.isEmpty() && v2Var2.isEmpty() && v2Var3.isEmpty() && list4.isEmpty()) ? false : true;
            pr9 pr9Var2 = pr9.q;
            if (z || z2) {
                uu5Var.i0(999703308);
                pr9Var = pr9Var2;
                jz1.e("cast_crew", ual.d0(R.string.cast_and_crew, uu5Var), pr9Var, null, ul8.N(-315376960, new lx(b2, et5Var, z2), uu5Var), ul8.N(1818503479, new u14(z, v2Var, v2Var2, v2Var3, list4, gt5Var5, gt5Var, gt5Var3), uu5Var), uu5Var, 221574, 8);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1003215763);
                uu5Var.r(false);
                pr9Var = pr9Var2;
            }
            sr9Var2 = pr9Var;
            list3 = list4;
            gt5Var4 = gt5Var5;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            gt5Var4 = gt5Var2;
            list3 = list2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new v14(v2Var, v2Var2, v2Var3, z, sr9Var2, list3, gt5Var, gt5Var4, et5Var, gt5Var3, i, i2);
        }
    }

    public static final void j(final String str, final boolean z, final boolean z2, final gt5 gt5Var, final gt5 gt5Var2, et5 et5Var, final et5 et5Var2, sr9 sr9Var, boolean z3, boolean z4, uu5 uu5Var, int i, int i2) {
        int i3;
        et5 et5Var3;
        boolean z5;
        sr9 sr9Var2;
        boolean z6;
        str.getClass();
        gt5Var.getClass();
        gt5Var2.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-451395301);
        if ((i & 6) == 0) {
            i3 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= uu5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= uu5Var.h(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= uu5Var.i(gt5Var2) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            et5Var3 = et5Var;
            i3 |= uu5Var.i(et5Var3) ? 131072 : 65536;
        } else {
            et5Var3 = et5Var;
        }
        if ((1572864 & i) == 0) {
            i3 |= uu5Var.i(et5Var2) ? 1048576 : 524288;
        }
        int i4 = i3 | 12582912;
        if ((100663296 & i) == 0) {
            i4 |= uu5Var.h(z3) ? 67108864 : 33554432;
        }
        int i5 = i2 & 512;
        if (i5 != 0) {
            i4 |= 805306368;
            z5 = z4;
        } else {
            z5 = z4;
            if ((i & 805306368) == 0) {
                i4 |= uu5Var.h(z5) ? 536870912 : 268435456;
            }
        }
        if (uu5Var.Y(i4 & 1, (i4 & 306783379) != 306783378)) {
            boolean z7 = i5 != 0 ? true : z5;
            xqe xqeVarJ = i53.J(6, 2, null, uu5Var);
            final boolean z8 = (!xcg.X0(str) || z3) && !z2 && z7;
            boolean z9 = cf4.b((float) ((Configuration) uu5Var.k(st.a)).screenHeightDp, 500.0f) < 0;
            long j = ((pl8) uu5Var.k(sl8.a)).a.I;
            cz2 cz2Var = z9 ? null : pyk.w;
            int i6 = i4;
            boolean z10 = ((i4 & 896) == 256) | ((3670016 & i4) == 1048576);
            Object objT = uu5Var.T();
            if (z10 || objT == a13.a) {
                objT = new k20((byte) 6, et5Var2, z2);
                uu5Var.t0(objT);
            }
            et5 et5Var4 = (et5) objT;
            qj3 qj3Var = new qj3((byte) 5);
            final boolean z11 = z9;
            final et5 et5Var5 = et5Var3;
            pr9 pr9Var = pr9.q;
            qf2.a(et5Var4, pr9Var, xqeVarJ, j, null, cz2Var, qj3Var, ul8.N(93739636, new vt5() { // from class: hm4
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    za7 za7Var;
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue = ((Integer) obj3).intValue();
                    ((do2) obj).getClass();
                    if (uu5Var2.Y(iIntValue & 1, (iIntValue & 17) != 16)) {
                        pr9 pr9Var2 = pr9.q;
                        sr9 sr9VarJ0 = leg.J0(leg.H0(hoe.N(ttf.x(ttf.f(pr9Var2, 1.0f), 3)), 20.0f, 0.0f, 2), 0.0f, 0.0f, 0.0f, z11 ? 8.0f : 32.0f, 7);
                        be0 be0Var = jn4.c;
                        pg1 pg1Var = xe8.G;
                        bo2 bo2VarA = zn2.a(be0Var, pg1Var, uu5Var2, 0);
                        int iHashCode = Long.hashCode(uu5Var2.U);
                        scb scbVarM = uu5Var2.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarJ0);
                        u03.d.getClass();
                        uu5Var2.m0();
                        boolean z12 = uu5Var2.T;
                        za7 za7Var2 = ci7.l0;
                        if (z12) {
                            uu5Var2.l(za7Var2);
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
                        sr9 sr9VarF = ttf.f(pr9Var2, 1.0f);
                        qg1 qg1Var = xe8.E;
                        xhd xhdVarA = uhd.a(jn4.a, qg1Var, uu5Var2, 48);
                        int iHashCode2 = Long.hashCode(uu5Var2.U);
                        scb scbVarM2 = uu5Var2.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var2);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, xhdVarA);
                        tl8.P(e00Var2, uu5Var2, scbVarM2);
                        tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF1);
                        boolean z13 = z2;
                        boolean z14 = !z13;
                        rpe.y(et5Var2, null, z14, null, null, null, pyk.x, uu5Var2, 805306368, 506);
                        String strD0 = ual.d0(R.string.editing_comment, uu5Var2);
                        t5h t5hVar = akd.o(uu5Var2).h;
                        po5 po5Var = po5.z;
                        if (1.0f <= 0.0d) {
                            h17.a("invalid weight; must be greater than zero");
                        }
                        r4h.b(strD0, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0L, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var2, 1572864, 0, 131004);
                        rpe.y(et5Var5, null, z8, null, null, null, ul8.N(-272768602, new u10((byte) 5, z13), uu5Var2), uu5Var2, 805306368, 506);
                        uu5Var2.r(true);
                        sr9 sr9VarC0 = bf3.c0(b3.i(1.0f, ttf.f(pr9Var2, 1.0f), false), bf3.a0(uu5Var2), true);
                        bo2 bo2VarA2 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
                        int iHashCode3 = Long.hashCode(uu5Var2.U);
                        scb scbVarM3 = uu5Var2.m();
                        sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarC0);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            za7Var = za7Var2;
                            uu5Var2.l(za7Var);
                        } else {
                            za7Var = za7Var2;
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, bo2VarA2);
                        tl8.P(e00Var2, uu5Var2, scbVarM3);
                        tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF2);
                        ayc.k(uu5Var2, ttf.h(pr9Var2, 16.0f));
                        za7 za7Var3 = za7Var;
                        ez1.a(str, gt5Var, z14, null, ttf.i(pr9Var2, 120.0f, 240.0f), null, null, uu5Var2, 24576, 104);
                        sr9 sr9VarD = cg5.d(pr9Var2, 16.0f, uu5Var2, pr9Var2, 1.0f);
                        xhd xhdVarA2 = uhd.a(jn4.g, qg1Var, uu5Var2, 54);
                        int iHashCode4 = Long.hashCode(uu5Var2.U);
                        scb scbVarM4 = uu5Var2.m();
                        sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarD);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var3);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, xhdVarA2);
                        tl8.P(e00Var2, uu5Var2, scbVarM4);
                        tb2.x(iHashCode4, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF3);
                        if (1.0f <= 0.0d) {
                            h17.a("invalid weight; must be greater than zero");
                        }
                        xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
                        bo2 bo2VarA3 = zn2.a(be0Var, pg1Var, uu5Var2, 0);
                        int iHashCode5 = Long.hashCode(uu5Var2.U);
                        scb scbVarM5 = uu5Var2.m();
                        sr9 sr9VarF4 = v7h.f0(uu5Var2, xj7Var);
                        uu5Var2.m0();
                        if (uu5Var2.T) {
                            uu5Var2.l(za7Var3);
                        } else {
                            uu5Var2.w0();
                        }
                        tl8.P(e00Var, uu5Var2, bo2VarA3);
                        tl8.P(e00Var2, uu5Var2, scbVarM5);
                        tb2.x(iHashCode5, uu5Var2, e00Var3, uu5Var2);
                        tl8.P(e00Var4, uu5Var2, sr9VarF4);
                        r4h.b(ual.d0(R.string.contains_spoilers, uu5Var2), null, akd.n(uu5Var2).q, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).k, uu5Var2, 1572864, 0, 131002);
                        r4h.b(ual.d0(R.string.spoiler_description, uu5Var2), null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, akd.o(uu5Var2).l, uu5Var2, 0, 0, 131066);
                        uu5Var2.r(true);
                        ayc.k(uu5Var2, ttf.t(pr9Var2, 12.0f));
                        hoe.s(z, gt5Var2, null, z14, h7e.K(akd.n(uu5Var2).b, akd.n(uu5Var2).a, 0L, 0L, uu5Var2, 65532), uu5Var2, 0, 76);
                        lra.x(uu5Var2, true, true, true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var, ((i6 >> 18) & 112) | 12582912, 16);
            sr9Var2 = pr9Var;
            z6 = z7;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            z6 = z5;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new im4(str, z, z2, gt5Var, gt5Var2, et5Var, et5Var2, sr9Var2, z3, z6, i, i2);
        }
    }

    public static final void k(br2 br2Var, wv0 wv0Var, boolean z, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        int i2;
        String strD0;
        po5 po5Var;
        long j;
        uu5Var.k0(-309076933);
        int i3 = i | (uu5Var.e(br2Var.ordinal()) ? 4 : 2) | (uu5Var.e(wv0Var.ordinal()) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            zk4 zk4Var = sl8.a;
            sr9 sr9VarG0 = leg.G0(ttf.j(u6e.i0(v76.w(sr9VarF, qf2.g(((pl8) uu5Var.k(zk4Var)).a.G, uu5Var), qt.e), z, false, null, et5Var, 14), 56.0f, 0.0f, 2), 16.0f, 10.0f);
            qg1 qg1Var = xe8.E;
            ce0 ce0Var = jn4.a;
            xhd xhdVarA = uhd.a(ce0Var, qg1Var, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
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
            tl8.P(e00Var4, uu5Var, sr9VarF0);
            xhd xhdVarA2 = uhd.a(ce0Var, qg1Var, uu5Var, 48);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            br2Var.getClass();
            wv0Var.getClass();
            int iOrdinal = br2Var.ordinal();
            if (iOrdinal == 0) {
                i2 = e77.o(wv0Var).a;
            } else if (iOrdinal == 1) {
                i2 = e77.o(wv0.u).a;
            } else {
                if (iOrdinal != 2) {
                    qp3.c();
                    return;
                }
                i2 = R.drawable.ic_tmdb;
            }
            rs6.b(ck7.O(i2, 0, uu5Var), null, ttf.p(pr9Var, 22.0f), rn3.e(0.0f, 0.0f, 0.0f, 0.0f, in2.u), uu5Var, 3512);
            ayc.k(uu5Var, ttf.t(pr9Var, 14.0f));
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, pr9Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            int iOrdinal2 = br2Var.ordinal();
            if (iOrdinal2 == 0) {
                uu5Var.i0(1226447429);
                strD0 = ual.d0(e77.o(wv0Var).c, uu5Var);
                uu5Var.r(false);
            } else if (iOrdinal2 == 1) {
                uu5Var.i0(1226449867);
                strD0 = ual.d0(e77.o(wv0.u).c, uu5Var);
                uu5Var.r(false);
            } else {
                if (iOrdinal2 != 2) {
                    throw q8k.g(1226446116, uu5Var, false);
                }
                strD0 = cg5.l(uu5Var, 1226452438, R.string.tmdb, uu5Var, false);
            }
            t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.j;
            if (z) {
                po5Var = po5.z;
                uu5Var.i0(-777437707);
                j = ((hc2) uu5Var.k(p6h.g)).i;
                uu5Var.r(false);
            } else {
                po5Var = po5.x;
                uu5Var.i0(-777348458);
                j = ((pl8) uu5Var.k(zk4Var)).a.q;
                uu5Var.r(false);
            }
            r4h.b(strD0, null, j, null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, 0, 24960, 110522);
            r4h.b(ual.d0(br2Var == br2.q ? R.string.comment_source_writable : R.string.comment_source_read_only, uu5Var), null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 24960, 110586);
            uu5Var2 = uu5Var;
            lra.x(uu5Var2, true, true, true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) br2Var, (Object) wv0Var, z, (Object) et5Var, i, (byte) 8);
        }
    }

    public static final void l(float f2, int i, hod hodVar) {
        float f3;
        int i2;
        float f4;
        float f5;
        Float fValueOf = Float.valueOf(0.0f);
        float fV = k2g.V(f2, 2, 4) * 1.2f;
        mt0 mt0Var = hodVar.a;
        int i3 = mt0Var.a;
        int i4 = mt0Var.i;
        Integer numValueOf = Integer.valueOf(dbg.f0(0.25f, -12959630, -1));
        Float fValueOf2 = Float.valueOf(1.0f);
        hod.g(hodVar, -12959630, 0.0f, hodVar.j(30.0f, 76.0f, 70.0f, 104.0f, fValueOf, numValueOf, fValueOf2, Integer.valueOf(dbg.f0(0.4f, -12959630, -14018744))), new k22((byte) 0), 2);
        hod.x(hodVar, dbg.f0(0.45f, -12959630, -1), 1.3f, 0.6f, null, new k22((byte) 1), 8);
        hod.x(hodVar, -4590246, 1.3f, 0.75f, null, new k22((byte) 2), 8);
        hodVar.r();
        hodVar.y(-1.5f, (k2g.U(f2, 0.3f, 2) * 1.6f) - 1.0f);
        hodVar.s(1.08f, 1.08f, 84.0f, 25.0f);
        hodVar.n(k2g.U(f2, 0.3f, 1) * 6.0f, 84.0f, 25.0f);
        float fD = b3.d(f2, 0.25f, 0.55f, 3, 4);
        ht0 ht0VarJ = hodVar.j(84.0f, 26.0f, 84.0f, 60.0f, fValueOf, Integer.valueOf(dbg.B(-4590246, 0.85f)), fValueOf2, Integer.valueOf(dbg.B(-4590246, 0.0f)));
        god godVar = new god(hodVar);
        godVar.e(80.5f, 26.0f);
        godVar.d(87.5f, 26.0f);
        b3.u(godVar, 94.0f, 60.0f, 74.0f, 60.0f);
        int i5 = -4590246;
        hodVar.b.add(new du0(godVar.c(), -4590246, 0.0f, fD, ht0VarJ));
        Float fValueOf3 = Float.valueOf(0.5f);
        float fB = k2g.B(f2, 0.5f, 1);
        float f6 = 56.0f - (fB * 26.0f);
        hodVar.r();
        hodVar.n(360.0f * fB, 84.0f, f6);
        hod.a(hodVar, new float[]{80.6f, f6, 82.4f, f6 - 3.0f, 85.6f, f6 - 2.6f, 87.2f, f6 + 0.6f, 84.0f, f6 + 3.0f}, -3114, (float) Math.sin(fB * 3.1415927f), hodVar.l(82.6f, f6 - 1.4f, 4.6f, fValueOf, -1, fValueOf2, -865158), 16);
        hodVar.m();
        int i6 = -14018744;
        hod.e(hodVar, 84.0f, 21.5f, 4.6f, 4.0f, -8468225, 0.0f, hodVar.l(82.6f, 20.0f, 5.0f, fValueOf, -1, fValueOf3, -8468225, fValueOf2, -11894848), 32);
        hod.e(hodVar, 84.0f, 25.0f, 10.0f, 3.3f, -2893594, 0.0f, hod.C(21.7f, 28.3f, -1, -8550749, hodVar), 32);
        for (int i7 = 0; i7 < 3; i7++) {
            float f7 = i7;
            float fAbs = Math.abs((((k2g.C(f2, 3, 4) - (f7 / 3.0f)) + 1.5f) % 1.0f) - 0.5f);
            float f8 = (f7 * 5.5f) + 78.5f;
            float f9 = 1.0f - (fAbs / 0.25f);
            if (f9 < 0.0f) {
                f9 = 0.0f;
            }
            hod.b(hodVar, f8, 25.6f, 0.95f, -4590246, (f9 * 0.65f) + 0.35f, null, 32);
        }
        hodVar.m();
        hodVar.r();
        hodVar.y(0.0f, fV);
        hodVar.n(k2g.U(f2, 0.1f, 1) * 2.5f, 50.0f, 78.0f);
        hod.q(hodVar, 45.0f, 64.0f, 10.0f, 16.0f, 5.0f, mt0Var.g, 0.0f, null, 192);
        hod.g(hodVar, -2893594, 0.0f, hod.C(72.0f, 84.0f, -1, -8550749, hodVar), new k22((byte) 3), 2);
        hod.b(hodVar, 50.0f, 82.5f, 2.6f, -4590246, 0.0f, hodVar.l(49.0f, 81.5f, 3.0f, fValueOf, -1, fValueOf3, -4590246, fValueOf2, Integer.valueOf(dbg.f0(0.3f, -4590246, -14018744))), 16);
        float f10 = 0.2f;
        float f11 = 0.45f;
        float[] fArr = {b3.c(f2, -0.1f, 1.4f, 31.0f, 2), b3.c(f2, 0.15f, 1.6f, 8.5f, 2), b3.c(f2, 0.2f, 1.4f, 69.0f, 2), b3.c(f2, 0.45f, 1.6f, 8.5f, 2)};
        hod.x(hodVar, mt0Var.g, 1.6f, 0.0f, null, new y02(fArr, (byte) 17), 12);
        int i8 = 0;
        while (i8 < 2) {
            int i9 = i8 << 1;
            float f12 = fArr[i9];
            float f13 = fArr[i9 + 1];
            float fCos = (((float) Math.cos(k2g.K(f2, i8 * 0.5f, 3))) * 0.5f) + 0.5f;
            int i10 = i5;
            hod.b(hodVar, f12, f13, 7.0f, i10, 0.0f, hodVar.h(f12, f13, 7.0f, (fCos * f11) + 0.2f, i5), 16);
            hod.b(hodVar, f12, f13, 2.9f, -4590246, 0.0f, hodVar.l(f12 - 1.0f, f13 - 1.0f, 3.4f, fValueOf, Integer.valueOf(dbg.f0((fCos * 0.5f) + 0.35f, i10, -1)), fValueOf2, Integer.valueOf(dbg.f0(0.15f, i10, i6))), 16);
            i8++;
            i5 = -4590246;
            f11 = f11;
            i6 = -14018744;
        }
        float f14 = 0.35f;
        int iF0 = dbg.f0(0.35f, -8468225, i5);
        hod.b(hodVar, 50.0f, 44.0f, 34.0f, iF0, 0.0f, hodVar.h(50.0f, 44.0f, 34.0f, mt0Var.e ? 0.6f : 0.35f, iF0), 16);
        hod.a(hodVar, new float[]{50.0f, 18.0f, 65.8f, 20.5f, 74.6f, 32.0f, 75.1f, 46.0f, 69.1f, 59.0f, 59.3f, 68.5f, 50.0f, 71.5f, 40.7f, 68.5f, 30.9f, 59.0f, 24.9f, 46.0f, 25.4f, 32.0f, 34.2f, 20.5f}, mt0Var.a, 0.0f, hodVar.l(40.0f, 30.0f, 50.0f, fValueOf, Integer.valueOf(i4), Float.valueOf(0.42f), Integer.valueOf(i3), fValueOf2, Integer.valueOf(mt0Var.g)), 20);
        int i11 = i4;
        hod hodVar2 = hodVar;
        hod.x(hodVar2, dbg.f0(0.3f, i11, -1), 1.8f, 0.7f, null, new k22((byte) 5), 8);
        hodVar2.r();
        hodVar2.n(-30.0f, 37.0f, 27.0f);
        hod.e(hodVar2, 37.0f, 27.0f, 7.5f, 3.4f, -1, 0.5f, null, 64);
        hodVar2.m();
        float fU = 1.0f - (k2g.u(f2) * 0.92f);
        float fH = k2g.H(f2) * 1.4f;
        if (dbg.e0(i3) >= 0.3f) {
            i11 = mt0Var.h;
        }
        int i12 = i11;
        int[] iArr = {-1, 1};
        int i13 = 0;
        int i14 = 2;
        while (i13 < i14) {
            int i15 = iArr[i13];
            float f15 = i15;
            float f16 = (12.2f * f15) + 50.0f;
            hodVar2.r();
            hodVar2.n(f15 * (-16.0f), f16, 46.0f);
            if (i != 1) {
                f3 = f10;
                if (i != 9 && (i != 2 || i15 != 1)) {
                    float f17 = i != 4 ? (i == 5 || i == 8) ? 0.62f : 1.0f : 0.42f;
                    if (i == 3) {
                        f5 = 1.12f;
                    } else if (i != 6) {
                        f5 = i != 7 ? 1.0f : 0.86f;
                    } else {
                        f5 = 1.06f;
                    }
                    hodVar2.s(f5, f5 * fU * f17, f16, (5.9f * f5) + 46.0f);
                    byte b2 = 26;
                    hod.g(hodVar2, i12, 0.9f, null, new e22(f16, b2), 4);
                    i12 = i12;
                    i2 = 2;
                    hod.g(hodVar, -14412257, 0.0f, hodVar.j(f16, 40.1f, f16, 51.9f, fValueOf, -14412257, fValueOf3, -13885112, fValueOf2, Integer.valueOf(dbg.f0(f14, u6e.P(mt0Var), -13885112))), new e22(f16, (byte) 27), 2);
                    if (i == 6) {
                        i13 = i13;
                        hod.v(hodVar, f16 + fH, 45.6f, 4.425f * ((k2g.V(f2, 3, 4) * f3) + 0.9f), -1, 0.0f, null, 240);
                        f4 = fH;
                    } else {
                        i13 = i13;
                        f4 = fH;
                        hod.g(hodVar, -1, 0.0f, null, new p30(f16, f4, i == 7 ? 0.7f : 1.0f, b2), 6);
                    }
                }
                hodVar.m();
                hodVar2 = hodVar;
                fH = f4;
                f10 = f3;
                i14 = i2;
                i12 = i12;
                i13++;
                f14 = 0.35f;
            } else {
                f3 = f10;
            }
            i2 = 2;
            f4 = fH;
            hod.x(hodVar, mt0Var.l, 2.4f, 0.0f, null, new e22(f16, (byte) 25), 12);
            hodVar.m();
            hodVar2 = hodVar;
            fH = f4;
            f10 = f3;
            i14 = i2;
            i12 = i12;
            i13++;
            f14 = 0.35f;
        }
        int i16 = i12;
        if (i == 7 || i == 8) {
            hod.x(hodVar, i16, 1.8f, 0.0f, null, new e22(i == 8 ? 2.2f : -1.6f, (byte) 28), 12);
        }
        u6e.A(56.0f, 16.5f, 3.0f, f2, i, hodVar);
        u6e.d0(50.0f, 60.5f, 3.6f, f2, i, mt0Var.l, hodVar);
        u6e.c0(hodVar, 45.0f, 26.0f, i, f2);
        hodVar.m();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0406 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:101:0x041e A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x0428 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x0442 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x044c A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0466 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0472 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x047c A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x04a7 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:116:0x04af A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x04f5 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0532  */
    /* JADX WARN: Code duplicated, block: B:130:0x053d  */
    /* JADX WARN: Code duplicated, block: B:132:0x0547  */
    /* JADX WARN: Code duplicated, block: B:135:0x0564 A[LOOP:0: B:133:0x055e->B:135:0x0564, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:136:0x056e  */
    /* JADX WARN: Code duplicated, block: B:138:0x057c  */
    /* JADX WARN: Code duplicated, block: B:140:0x058c  */
    /* JADX WARN: Code duplicated, block: B:142:0x05e0  */
    /* JADX WARN: Code duplicated, block: B:145:0x05fa A[LOOP:1: B:143:0x05f4->B:145:0x05fa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:154:0x02e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x02df A[PHI: r16 r24 r25
      0x02df: PHI (r16v19 blc) = 
      (r16v5 blc)
      (r16v6 blc)
      (r16v7 blc)
      (r16v7 blc)
      (r16v8 blc)
      (r16v8 blc)
      (r16v9 blc)
      (r16v10 blc)
      (r16v11 blc)
      (r16v11 blc)
      (r16v12 blc)
      (r16v13 blc)
      (r16v14 blc)
      (r16v15 blc)
      (r16v15 blc)
      (r16v16 blc)
      (r16v16 blc)
      (r16v17 blc)
      (r16v18 blc)
      (r16v21 blc)
     binds: [B:68:0x02ca, B:66:0x02aa, B:64:0x0293, B:65:0x0295, B:61:0x026e, B:62:0x0270, B:58:0x024b, B:56:0x022a, B:54:0x0212, B:55:0x0214, B:51:0x01f0, B:49:0x01dd, B:47:0x01ca, B:44:0x01a4, B:45:0x01a6, B:41:0x017e, B:42:0x0180, B:39:0x015d, B:38:0x0145, B:35:0x0133] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r24v14 hqb) = 
      (r24v0 hqb)
      (r24v1 hqb)
      (r24v2 hqb)
      (r24v2 hqb)
      (r24v3 hqb)
      (r24v3 hqb)
      (r24v4 hqb)
      (r24v5 hqb)
      (r24v6 hqb)
      (r24v6 hqb)
      (r24v7 hqb)
      (r24v8 hqb)
      (r24v9 hqb)
      (r24v10 hqb)
      (r24v10 hqb)
      (r24v11 hqb)
      (r24v11 hqb)
      (r24v12 hqb)
      (r24v13 hqb)
      (r24v16 hqb)
     binds: [B:68:0x02ca, B:66:0x02aa, B:64:0x0293, B:65:0x0295, B:61:0x026e, B:62:0x0270, B:58:0x024b, B:56:0x022a, B:54:0x0212, B:55:0x0214, B:51:0x01f0, B:49:0x01dd, B:47:0x01ca, B:44:0x01a4, B:45:0x01a6, B:41:0x017e, B:42:0x0180, B:39:0x015d, B:38:0x0145, B:35:0x0133] A[DONT_GENERATE, DONT_INLINE]
      0x02df: PHI (r25v15 java.lang.String) = 
      (r25v1 java.lang.String)
      (r25v2 java.lang.String)
      (r25v3 java.lang.String)
      (r25v3 java.lang.String)
      (r25v4 java.lang.String)
      (r25v4 java.lang.String)
      (r25v5 java.lang.String)
      (r25v6 java.lang.String)
      (r25v7 java.lang.String)
      (r25v7 java.lang.String)
      (r25v8 java.lang.String)
      (r25v9 java.lang.String)
      (r25v10 java.lang.String)
      (r25v11 java.lang.String)
      (r25v11 java.lang.String)
      (r25v12 java.lang.String)
      (r25v12 java.lang.String)
      (r25v13 java.lang.String)
      (r25v14 java.lang.String)
      (r25v17 java.lang.String)
     binds: [B:68:0x02ca, B:66:0x02aa, B:64:0x0293, B:65:0x0295, B:61:0x026e, B:62:0x0270, B:58:0x024b, B:56:0x022a, B:54:0x0212, B:55:0x0214, B:51:0x01f0, B:49:0x01dd, B:47:0x01ca, B:44:0x01a4, B:45:0x01a6, B:41:0x017e, B:42:0x0180, B:39:0x015d, B:38:0x0145, B:35:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:73:0x02e6 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x02f7 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x02fd A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x030a A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0314 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x032f A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x033c A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0346 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0361 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x036b A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0386 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0390 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x03a8 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x03b2 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x03ca A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x03d4 A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:97:0x03ef A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x03fc A[Catch: all -> 0x0604, TryCatch #0 {, blocks: (B:71:0x02e0, B:73:0x02e6, B:74:0x02f4, B:75:0x02f7, B:76:0x02fc, B:77:0x02fd, B:78:0x030a, B:80:0x0314, B:81:0x032f, B:82:0x033c, B:84:0x0346, B:85:0x0361, B:87:0x036b, B:88:0x0386, B:90:0x0390, B:111:0x0492, B:91:0x03a8, B:93:0x03b2, B:94:0x03ca, B:96:0x03d4, B:97:0x03ef, B:98:0x03fc, B:100:0x0406, B:101:0x041e, B:103:0x0428, B:104:0x0442, B:106:0x044c, B:107:0x0466, B:108:0x0472, B:110:0x047c, B:112:0x0495, B:114:0x04a7, B:116:0x04af, B:118:0x04b7, B:120:0x04c0, B:122:0x04ca, B:123:0x04ee, B:125:0x04f9, B:124:0x04f5), top: B:154:0x02e0 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x0406, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x0428, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x044c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:110:0x047c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:80:0x0314, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:84:0x0346, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:87:0x036b, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:90:0x0390, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:93:0x03b2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:96:0x03d4, please report this as an issue */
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
    public static Object m(ojc ojcVar, px pxVar, ldd lddVar) {
        ojd ojdVar;
        String str;
        blc blcVar;
        hqb hqbVar;
        String strL;
        String str2;
        blc blcVar2;
        vic vicVar;
        String strF;
        ujc ujcVar;
        Iterator it;
        o1d o1dVar;
        se8 se8Var;
        ujc ujcVar2;
        Iterator it2;
        String strA;
        qe8 qe8Var;
        skc skcVar;
        se8 se8Var2;
        String str3;
        String str4;
        se8 se8Var3;
        se8 se8Var4;
        se8 se8Var5;
        se8 se8Var6;
        se8 se8Var7;
        se8 se8Var8;
        se8 se8Var9;
        se8 se8Var10;
        se8 se8Var11;
        r46 r46Var;
        s46 s46Var = s46.WITHOUT_PRORATION;
        ojd ojdVar2 = new ojd(ayc.J(lddVar), jc3.t);
        qc3 qc3Var = new qc3(ojdVar2, (byte) 0);
        qc3 qc3Var2 = new qc3(ojdVar2, (byte) 1);
        pjc pjcVar = ojcVar.a;
        Activity activity = ax.u;
        if (activity == null) {
            ds.r("There's no current Activity.");
            return null;
        }
        gi giVar = new gi(activity, pxVar.a);
        if (s46Var != null) {
            int i = t46.a[s46Var.ordinal()];
            if (i == 1) {
                r46Var = r46.WITHOUT_PRORATION;
            } else if (i == 2) {
                r46Var = r46.WITH_TIME_PRORATION;
            } else if (i == 3) {
                r46Var = r46.CHARGE_PRORATED_PRICE;
            } else if (i == 4) {
                r46Var = r46.CHARGE_FULL_PRICE;
            } else if (i == 5) {
                r46Var = r46.DEFERRED;
            } else {
                qp3.c();
                r46Var = null;
            }
            r46Var.getClass();
            giVar.d = tag.a(r46Var);
        }
        fjc fjcVar = new fjc(giVar);
        s78 s78Var = new s78(new om5(qc3Var2, (byte) 21), new om5(qc3Var, (byte) 20));
        vkc vkcVar = pjcVar.q;
        vkcVar.Q.getClass();
        new bcd(woi.a);
        String str5 = fjcVar.c;
        if (str5 != null) {
            Activity activityA = fjcVar.a();
            blc blcVarC = fjcVar.c();
            hqb hqbVarB = fjcVar.b();
            rag ragVar = fjcVar.d;
            Boolean boolD = fjcVar.d();
            ojdVar = ojdVar2;
            vkcVar.r(blcVarC.a(), blcVarC.b());
            vkcVar.D.getClass();
            Date date = new Date();
            vic qkcVar = s78Var;
            if (vkcVar.C != null) {
                qkcVar = new qkc(vkcVar, blcVarC, date, s78Var);
            }
            ntb ntbVarB = blcVarC.b();
            ntb ntbVar = ntb.SUBS;
            if (ntbVarB != ntbVar) {
                ujc ujcVar3 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                ayc.w(ujcVar3);
                vkcVar.d(qkcVar, ujcVar3);
            } else {
                qe8 qe8Var2 = qe8.PURCHASE;
                vic vicVar2 = qkcVar;
                es5 es5Var = new es5(qe8Var2, blcVarC, hqbVarB, str5, ragVar);
                int[] iArr = ye8.a;
                switch (iArr[qe8Var2.ordinal()]) {
                    case 1:
                        str = "[Purchases] - ";
                        blcVar = blcVarC;
                        hqbVar = hqbVarB;
                        se8 se8Var12 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var12) > 0) {
                            synchronized (vkcVar) {
                                if (!vkcVar.y.k) {
                                    qe8Var = qe8.WARNING;
                                    skcVar = new skc(qe8Var, (byte) 5);
                                    switch (iArr[qe8Var.ordinal()]) {
                                        case 1:
                                            se8Var2 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var2) <= 0) {
                                                str3 = "[Purchases] - " + se8Var2.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 2:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 3:
                                            se8Var3 = se8.WARN;
                                            if (m23.a.compareTo(se8Var3) <= 0) {
                                                Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 4:
                                            se8Var4 = se8.INFO;
                                            if (m23.a.compareTo(se8Var4) <= 0) {
                                                Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 5:
                                            se8Var5 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var5) <= 0) {
                                                str3 = "[Purchases] - " + se8Var5.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 6:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 7:
                                            se8Var6 = se8.INFO;
                                            if (m23.a.compareTo(se8Var6) <= 0) {
                                                Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 8:
                                            se8Var7 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var7) <= 0) {
                                                str3 = "[Purchases] - " + se8Var7.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 9:
                                            se8Var8 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var8) <= 0) {
                                                str3 = "[Purchases] - " + se8Var8.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 10:
                                            se8Var9 = se8.WARN;
                                            if (m23.a.compareTo(se8Var9) <= 0) {
                                                Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 11:
                                            se8Var10 = se8.WARN;
                                            if (m23.a.compareTo(se8Var10) <= 0) {
                                                Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 12:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                            se8Var11 = se8.WARN;
                                            if (m23.a.compareTo(se8Var11) <= 0) {
                                                Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 14:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        default:
                                            throw new wv2();
                                    }
                                }
                                if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                    blcVar2 = blcVar;
                                    vicVar = vicVar2;
                                    strF = null;
                                } else {
                                    if (e77.i(ragVar, rag.x)) {
                                        strA = blcVar.a();
                                    } else {
                                        strA = blcVar.a();
                                    }
                                    vic vicVar3 = vicVar2;
                                    Map mapSingletonMap = Collections.singletonMap(strA, new pkc(vicVar3));
                                    mapSingletonMap.getClass();
                                    vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap), false, 29));
                                    blcVar2 = blcVar;
                                    vkcVar.l(blcVar2);
                                    strF = vkcVar.w.f();
                                    vicVar = vicVar3;
                                }
                                if (strF != null) {
                                    ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                    ayc.w(ujcVar);
                                    it = vkcVar.g().iterator();
                                    while (it.hasNext()) {
                                        vkcVar.d((vic) it.next(), ujcVar);
                                    }
                                } else if (blcVar2.b() != ntbVar) {
                                    o1dVar = new o1d();
                                    o1dVar.q = str5;
                                    if (xcg.K0(str5, ":", false)) {
                                        o1dVar.q = xcg.u1(str5, ":");
                                        se8Var = se8.WARN;
                                        if (m23.a.compareTo(se8Var) <= 0) {
                                            String strL2 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                            StringBuilder sbU = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                            sbU.append((String) o1dVar.q);
                                            sbU.append('.');
                                            Log.w(strL2, sbU.toString());
                                        }
                                    }
                                    vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                                } else {
                                    ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                    ayc.w(ujcVar2);
                                    vkcVar.h();
                                    it2 = vkcVar.g().iterator();
                                    while (it2.hasNext()) {
                                        vkcVar.d((vic) it2.next(), ujcVar2);
                                    }
                                }
                            }
                        } else {
                            strL = bjb.l(se8Var12, new StringBuilder("[Purchases] - "));
                            str2 = (String) es5Var.b();
                            Log.d(strL, str2);
                            synchronized (vkcVar) {
                                if (!vkcVar.y.k) {
                                    qe8Var = qe8.WARNING;
                                    skcVar = new skc(qe8Var, (byte) 5);
                                    switch (iArr[qe8Var.ordinal()]) {
                                        case 1:
                                            se8Var2 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var2) <= 0) {
                                                str3 = "[Purchases] - " + se8Var2.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 2:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 3:
                                            se8Var3 = se8.WARN;
                                            if (m23.a.compareTo(se8Var3) <= 0) {
                                                Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 4:
                                            se8Var4 = se8.INFO;
                                            if (m23.a.compareTo(se8Var4) <= 0) {
                                                Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 5:
                                            se8Var5 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var5) <= 0) {
                                                str3 = "[Purchases] - " + se8Var5.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 6:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 7:
                                            se8Var6 = se8.INFO;
                                            if (m23.a.compareTo(se8Var6) <= 0) {
                                                Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 8:
                                            se8Var7 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var7) <= 0) {
                                                str3 = "[Purchases] - " + se8Var7.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 9:
                                            se8Var8 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var8) <= 0) {
                                                str3 = "[Purchases] - " + se8Var8.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 10:
                                            se8Var9 = se8.WARN;
                                            if (m23.a.compareTo(se8Var9) <= 0) {
                                                Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 11:
                                            se8Var10 = se8.WARN;
                                            if (m23.a.compareTo(se8Var10) <= 0) {
                                                Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 12:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                            se8Var11 = se8.WARN;
                                            if (m23.a.compareTo(se8Var11) <= 0) {
                                                Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 14:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        default:
                                            throw new wv2();
                                    }
                                }
                                if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                    if (e77.i(ragVar, rag.x) || vkcVar.y.c != kag.PLAY_STORE) {
                                        strA = blcVar.a();
                                    } else {
                                        if (xcg.K0(str5, ":", false)) {
                                            se8 se8Var13 = se8.WARN;
                                            if (m23.a.compareTo(se8Var13) <= 0) {
                                                Log.w(str + se8Var13.name(), String.format("Passing a basePlanId in oldProductId (%s) during a DEFERRED product change is not recommended. The basePlanId will be stripped automatically.", Arrays.copyOf(new Object[]{str5}, 1)));
                                            }
                                        }
                                        strA = xcg.u1(str5, ":");
                                    }
                                    vic vicVar4 = vicVar2;
                                    Map mapSingletonMap2 = Collections.singletonMap(strA, new pkc(vicVar4));
                                    mapSingletonMap2.getClass();
                                    vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap2), false, 29));
                                    blcVar2 = blcVar;
                                    vkcVar.l(blcVar2);
                                    strF = vkcVar.w.f();
                                    vicVar = vicVar4;
                                } else {
                                    blcVar2 = blcVar;
                                    vicVar = vicVar2;
                                    strF = null;
                                }
                            }
                            if (strF != null) {
                                ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                ayc.w(ujcVar);
                                it = vkcVar.g().iterator();
                                while (it.hasNext()) {
                                    vkcVar.d((vic) it.next(), ujcVar);
                                }
                            } else if (blcVar2.b() != ntbVar) {
                                o1dVar = new o1d();
                                o1dVar.q = str5;
                                if (xcg.K0(str5, ":", false)) {
                                    o1dVar.q = xcg.u1(str5, ":");
                                    se8Var = se8.WARN;
                                    if (m23.a.compareTo(se8Var) <= 0) {
                                        String strL3 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                        StringBuilder sbU2 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                        sbU2.append((String) o1dVar.q);
                                        sbU2.append('.');
                                        Log.w(strL3, sbU2.toString());
                                    }
                                }
                                vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                            } else {
                                ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                ayc.w(ujcVar2);
                                vkcVar.h();
                                it2 = vkcVar.g().iterator();
                                while (it2.hasNext()) {
                                    vkcVar.d((vic) it2.next(), ujcVar2);
                                }
                            }
                        }
                        break;
                    case 2:
                        str = "[Purchases] - ";
                        blcVar = blcVarC;
                        hqbVar = hqbVarB;
                        Log.e("[Purchases] - ERROR", (String) es5Var.b());
                        synchronized (vkcVar) {
                            if (!vkcVar.y.k) {
                                qe8Var = qe8.WARNING;
                                skcVar = new skc(qe8Var, (byte) 5);
                                switch (iArr[qe8Var.ordinal()]) {
                                    case 1:
                                        se8Var2 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var2) <= 0) {
                                            str3 = "[Purchases] - " + se8Var2.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 3:
                                        se8Var3 = se8.WARN;
                                        if (m23.a.compareTo(se8Var3) <= 0) {
                                            Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var4 = se8.INFO;
                                        if (m23.a.compareTo(se8Var4) <= 0) {
                                            Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var5 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var5) <= 0) {
                                            str3 = "[Purchases] - " + se8Var5.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 7:
                                        se8Var6 = se8.INFO;
                                        if (m23.a.compareTo(se8Var6) <= 0) {
                                            Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var7 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var7) <= 0) {
                                            str3 = "[Purchases] - " + se8Var7.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var8 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var8) <= 0) {
                                            str3 = "[Purchases] - " + se8Var8.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var9 = se8.WARN;
                                        if (m23.a.compareTo(se8Var9) <= 0) {
                                            Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var10 = se8.WARN;
                                        if (m23.a.compareTo(se8Var10) <= 0) {
                                            Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var11 = se8.WARN;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                            if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                if (e77.i(ragVar, rag.x)) {
                                    strA = blcVar.a();
                                } else {
                                    strA = blcVar.a();
                                }
                                vic vicVar5 = vicVar2;
                                Map mapSingletonMap3 = Collections.singletonMap(strA, new pkc(vicVar5));
                                mapSingletonMap3.getClass();
                                vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap3), false, 29));
                                blcVar2 = blcVar;
                                vkcVar.l(blcVar2);
                                strF = vkcVar.w.f();
                                vicVar = vicVar5;
                            } else {
                                blcVar2 = blcVar;
                                vicVar = vicVar2;
                                strF = null;
                            }
                            if (strF != null) {
                                ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                ayc.w(ujcVar);
                                it = vkcVar.g().iterator();
                                while (it.hasNext()) {
                                    vkcVar.d((vic) it.next(), ujcVar);
                                }
                            } else if (blcVar2.b() != ntbVar) {
                                o1dVar = new o1d();
                                o1dVar.q = str5;
                                if (xcg.K0(str5, ":", false)) {
                                    o1dVar.q = xcg.u1(str5, ":");
                                    se8Var = se8.WARN;
                                    if (m23.a.compareTo(se8Var) <= 0) {
                                        String strL4 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                        StringBuilder sbU3 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                        sbU3.append((String) o1dVar.q);
                                        sbU3.append('.');
                                        Log.w(strL4, sbU3.toString());
                                    }
                                }
                                vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                            } else {
                                ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                ayc.w(ujcVar2);
                                vkcVar.h();
                                it2 = vkcVar.g().iterator();
                                while (it2.hasNext()) {
                                    vkcVar.d((vic) it2.next(), ujcVar2);
                                }
                            }
                            break;
                        }
                        break;
                    case 3:
                        str = "[Purchases] - ";
                        blcVar = blcVarC;
                        hqbVar = hqbVarB;
                        se8 se8Var14 = se8.WARN;
                        if (m23.a.compareTo(se8Var14) <= 0) {
                            Log.w(bjb.l(se8Var14, new StringBuilder("[Purchases] - ")), (String) es5Var.b());
                        }
                        synchronized (vkcVar) {
                            if (!vkcVar.y.k) {
                                qe8Var = qe8.WARNING;
                                skcVar = new skc(qe8Var, (byte) 5);
                                switch (iArr[qe8Var.ordinal()]) {
                                    case 1:
                                        se8Var2 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var2) <= 0) {
                                            str3 = "[Purchases] - " + se8Var2.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 3:
                                        se8Var3 = se8.WARN;
                                        if (m23.a.compareTo(se8Var3) <= 0) {
                                            Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var4 = se8.INFO;
                                        if (m23.a.compareTo(se8Var4) <= 0) {
                                            Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var5 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var5) <= 0) {
                                            str3 = "[Purchases] - " + se8Var5.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 7:
                                        se8Var6 = se8.INFO;
                                        if (m23.a.compareTo(se8Var6) <= 0) {
                                            Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var7 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var7) <= 0) {
                                            str3 = "[Purchases] - " + se8Var7.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var8 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var8) <= 0) {
                                            str3 = "[Purchases] - " + se8Var8.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var9 = se8.WARN;
                                        if (m23.a.compareTo(se8Var9) <= 0) {
                                            Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var10 = se8.WARN;
                                        if (m23.a.compareTo(se8Var10) <= 0) {
                                            Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var11 = se8.WARN;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                            if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                if (e77.i(ragVar, rag.x)) {
                                    strA = blcVar.a();
                                } else {
                                    strA = blcVar.a();
                                }
                                vic vicVar6 = vicVar2;
                                Map mapSingletonMap4 = Collections.singletonMap(strA, new pkc(vicVar6));
                                mapSingletonMap4.getClass();
                                vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap4), false, 29));
                                blcVar2 = blcVar;
                                vkcVar.l(blcVar2);
                                strF = vkcVar.w.f();
                                vicVar = vicVar6;
                            } else {
                                blcVar2 = blcVar;
                                vicVar = vicVar2;
                                strF = null;
                            }
                            if (strF != null) {
                                ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                ayc.w(ujcVar);
                                it = vkcVar.g().iterator();
                                while (it.hasNext()) {
                                    vkcVar.d((vic) it.next(), ujcVar);
                                }
                            } else if (blcVar2.b() != ntbVar) {
                                o1dVar = new o1d();
                                o1dVar.q = str5;
                                if (xcg.K0(str5, ":", false)) {
                                    o1dVar.q = xcg.u1(str5, ":");
                                    se8Var = se8.WARN;
                                    if (m23.a.compareTo(se8Var) <= 0) {
                                        String strL5 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                        StringBuilder sbU4 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                        sbU4.append((String) o1dVar.q);
                                        sbU4.append('.');
                                        Log.w(strL5, sbU4.toString());
                                    }
                                }
                                vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                            } else {
                                ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                ayc.w(ujcVar2);
                                vkcVar.h();
                                it2 = vkcVar.g().iterator();
                                while (it2.hasNext()) {
                                    vkcVar.d((vic) it2.next(), ujcVar2);
                                }
                            }
                            break;
                        }
                        break;
                    case 4:
                        str = "[Purchases] - ";
                        blcVar = blcVarC;
                        hqbVar = hqbVarB;
                        se8 se8Var15 = se8.INFO;
                        if (m23.a.compareTo(se8Var15) <= 0) {
                            Log.i(bjb.l(se8Var15, new StringBuilder("[Purchases] - ")), (String) es5Var.b());
                        }
                        synchronized (vkcVar) {
                            if (!vkcVar.y.k) {
                                qe8Var = qe8.WARNING;
                                skcVar = new skc(qe8Var, (byte) 5);
                                switch (iArr[qe8Var.ordinal()]) {
                                    case 1:
                                        se8Var2 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var2) <= 0) {
                                            str3 = "[Purchases] - " + se8Var2.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 3:
                                        se8Var3 = se8.WARN;
                                        if (m23.a.compareTo(se8Var3) <= 0) {
                                            Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var4 = se8.INFO;
                                        if (m23.a.compareTo(se8Var4) <= 0) {
                                            Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var5 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var5) <= 0) {
                                            str3 = "[Purchases] - " + se8Var5.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 7:
                                        se8Var6 = se8.INFO;
                                        if (m23.a.compareTo(se8Var6) <= 0) {
                                            Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var7 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var7) <= 0) {
                                            str3 = "[Purchases] - " + se8Var7.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var8 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var8) <= 0) {
                                            str3 = "[Purchases] - " + se8Var8.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var9 = se8.WARN;
                                        if (m23.a.compareTo(se8Var9) <= 0) {
                                            Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var10 = se8.WARN;
                                        if (m23.a.compareTo(se8Var10) <= 0) {
                                            Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var11 = se8.WARN;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                            if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                if (e77.i(ragVar, rag.x)) {
                                    strA = blcVar.a();
                                } else {
                                    strA = blcVar.a();
                                }
                                vic vicVar7 = vicVar2;
                                Map mapSingletonMap5 = Collections.singletonMap(strA, new pkc(vicVar7));
                                mapSingletonMap5.getClass();
                                vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap5), false, 29));
                                blcVar2 = blcVar;
                                vkcVar.l(blcVar2);
                                strF = vkcVar.w.f();
                                vicVar = vicVar7;
                            } else {
                                blcVar2 = blcVar;
                                vicVar = vicVar2;
                                strF = null;
                            }
                            if (strF != null) {
                                ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                ayc.w(ujcVar);
                                it = vkcVar.g().iterator();
                                while (it.hasNext()) {
                                    vkcVar.d((vic) it.next(), ujcVar);
                                }
                            } else if (blcVar2.b() != ntbVar) {
                                o1dVar = new o1d();
                                o1dVar.q = str5;
                                if (xcg.K0(str5, ":", false)) {
                                    o1dVar.q = xcg.u1(str5, ":");
                                    se8Var = se8.WARN;
                                    if (m23.a.compareTo(se8Var) <= 0) {
                                        String strL6 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                        StringBuilder sbU5 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                        sbU5.append((String) o1dVar.q);
                                        sbU5.append('.');
                                        Log.w(strL6, sbU5.toString());
                                    }
                                }
                                vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                            } else {
                                ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                ayc.w(ujcVar2);
                                vkcVar.h();
                                it2 = vkcVar.g().iterator();
                                while (it2.hasNext()) {
                                    vkcVar.d((vic) it2.next(), ujcVar2);
                                }
                            }
                            break;
                        }
                        break;
                    case 5:
                        str = "[Purchases] - ";
                        blcVar = blcVarC;
                        hqbVar = hqbVarB;
                        se8 se8Var16 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var16) > 0) {
                            synchronized (vkcVar) {
                                if (!vkcVar.y.k) {
                                    qe8Var = qe8.WARNING;
                                    skcVar = new skc(qe8Var, (byte) 5);
                                    switch (iArr[qe8Var.ordinal()]) {
                                        case 1:
                                            se8Var2 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var2) <= 0) {
                                                str3 = "[Purchases] - " + se8Var2.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 2:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 3:
                                            se8Var3 = se8.WARN;
                                            if (m23.a.compareTo(se8Var3) <= 0) {
                                                Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 4:
                                            se8Var4 = se8.INFO;
                                            if (m23.a.compareTo(se8Var4) <= 0) {
                                                Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 5:
                                            se8Var5 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var5) <= 0) {
                                                str3 = "[Purchases] - " + se8Var5.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 6:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 7:
                                            se8Var6 = se8.INFO;
                                            if (m23.a.compareTo(se8Var6) <= 0) {
                                                Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 8:
                                            se8Var7 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var7) <= 0) {
                                                str3 = "[Purchases] - " + se8Var7.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 9:
                                            se8Var8 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var8) <= 0) {
                                                str3 = "[Purchases] - " + se8Var8.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 10:
                                            se8Var9 = se8.WARN;
                                            if (m23.a.compareTo(se8Var9) <= 0) {
                                                Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 11:
                                            se8Var10 = se8.WARN;
                                            if (m23.a.compareTo(se8Var10) <= 0) {
                                                Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 12:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                            se8Var11 = se8.WARN;
                                            if (m23.a.compareTo(se8Var11) <= 0) {
                                                Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 14:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        default:
                                            throw new wv2();
                                    }
                                }
                                if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                    if (e77.i(ragVar, rag.x)) {
                                        strA = blcVar.a();
                                    } else {
                                        strA = blcVar.a();
                                    }
                                    vic vicVar8 = vicVar2;
                                    Map mapSingletonMap6 = Collections.singletonMap(strA, new pkc(vicVar8));
                                    mapSingletonMap6.getClass();
                                    vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap6), false, 29));
                                    blcVar2 = blcVar;
                                    vkcVar.l(blcVar2);
                                    strF = vkcVar.w.f();
                                    vicVar = vicVar8;
                                } else {
                                    blcVar2 = blcVar;
                                    vicVar = vicVar2;
                                    strF = null;
                                }
                                if (strF != null) {
                                    ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                    ayc.w(ujcVar);
                                    it = vkcVar.g().iterator();
                                    while (it.hasNext()) {
                                        vkcVar.d((vic) it.next(), ujcVar);
                                    }
                                } else if (blcVar2.b() != ntbVar) {
                                    o1dVar = new o1d();
                                    o1dVar.q = str5;
                                    if (xcg.K0(str5, ":", false)) {
                                        o1dVar.q = xcg.u1(str5, ":");
                                        se8Var = se8.WARN;
                                        if (m23.a.compareTo(se8Var) <= 0) {
                                            String strL7 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                            StringBuilder sbU6 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                            sbU6.append((String) o1dVar.q);
                                            sbU6.append('.');
                                            Log.w(strL7, sbU6.toString());
                                        }
                                    }
                                    vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                                } else {
                                    ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                    ayc.w(ujcVar2);
                                    vkcVar.h();
                                    it2 = vkcVar.g().iterator();
                                    while (it2.hasNext()) {
                                        vkcVar.d((vic) it2.next(), ujcVar2);
                                    }
                                }
                            }
                        } else {
                            strL = bjb.l(se8Var16, new StringBuilder("[Purchases] - "));
                            str2 = (String) es5Var.b();
                            Log.d(strL, str2);
                            synchronized (vkcVar) {
                                if (!vkcVar.y.k) {
                                    qe8Var = qe8.WARNING;
                                    skcVar = new skc(qe8Var, (byte) 5);
                                    switch (iArr[qe8Var.ordinal()]) {
                                        case 1:
                                            se8Var2 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var2) <= 0) {
                                                str3 = "[Purchases] - " + se8Var2.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 2:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 3:
                                            se8Var3 = se8.WARN;
                                            if (m23.a.compareTo(se8Var3) <= 0) {
                                                Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 4:
                                            se8Var4 = se8.INFO;
                                            if (m23.a.compareTo(se8Var4) <= 0) {
                                                Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 5:
                                            se8Var5 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var5) <= 0) {
                                                str3 = "[Purchases] - " + se8Var5.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 6:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 7:
                                            se8Var6 = se8.INFO;
                                            if (m23.a.compareTo(se8Var6) <= 0) {
                                                Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 8:
                                            se8Var7 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var7) <= 0) {
                                                str3 = "[Purchases] - " + se8Var7.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 9:
                                            se8Var8 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var8) <= 0) {
                                                str3 = "[Purchases] - " + se8Var8.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 10:
                                            se8Var9 = se8.WARN;
                                            if (m23.a.compareTo(se8Var9) <= 0) {
                                                Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 11:
                                            se8Var10 = se8.WARN;
                                            if (m23.a.compareTo(se8Var10) <= 0) {
                                                Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 12:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                            se8Var11 = se8.WARN;
                                            if (m23.a.compareTo(se8Var11) <= 0) {
                                                Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 14:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        default:
                                            throw new wv2();
                                    }
                                }
                                if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                    if (e77.i(ragVar, rag.x)) {
                                        strA = blcVar.a();
                                    } else {
                                        strA = blcVar.a();
                                    }
                                    vic vicVar9 = vicVar2;
                                    Map mapSingletonMap7 = Collections.singletonMap(strA, new pkc(vicVar9));
                                    mapSingletonMap7.getClass();
                                    vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap7), false, 29));
                                    blcVar2 = blcVar;
                                    vkcVar.l(blcVar2);
                                    strF = vkcVar.w.f();
                                    vicVar = vicVar9;
                                } else {
                                    blcVar2 = blcVar;
                                    vicVar = vicVar2;
                                    strF = null;
                                }
                                if (strF != null) {
                                    ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                    ayc.w(ujcVar);
                                    it = vkcVar.g().iterator();
                                    while (it.hasNext()) {
                                        vkcVar.d((vic) it.next(), ujcVar);
                                    }
                                } else if (blcVar2.b() != ntbVar) {
                                    o1dVar = new o1d();
                                    o1dVar.q = str5;
                                    if (xcg.K0(str5, ":", false)) {
                                        o1dVar.q = xcg.u1(str5, ":");
                                        se8Var = se8.WARN;
                                        if (m23.a.compareTo(se8Var) <= 0) {
                                            String strL8 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                            StringBuilder sbU7 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                            sbU7.append((String) o1dVar.q);
                                            sbU7.append('.');
                                            Log.w(strL8, sbU7.toString());
                                        }
                                    }
                                    vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                                } else {
                                    ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                    ayc.w(ujcVar2);
                                    vkcVar.h();
                                    it2 = vkcVar.g().iterator();
                                    while (it2.hasNext()) {
                                        vkcVar.d((vic) it2.next(), ujcVar2);
                                    }
                                }
                            }
                        }
                        break;
                    case 6:
                        str = "[Purchases] - ";
                        blcVar = blcVarC;
                        hqbVar = hqbVarB;
                        Log.e("[Purchases] - ERROR", (String) es5Var.b());
                        synchronized (vkcVar) {
                            if (!vkcVar.y.k) {
                                qe8Var = qe8.WARNING;
                                skcVar = new skc(qe8Var, (byte) 5);
                                switch (iArr[qe8Var.ordinal()]) {
                                    case 1:
                                        se8Var2 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var2) <= 0) {
                                            str3 = "[Purchases] - " + se8Var2.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 3:
                                        se8Var3 = se8.WARN;
                                        if (m23.a.compareTo(se8Var3) <= 0) {
                                            Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var4 = se8.INFO;
                                        if (m23.a.compareTo(se8Var4) <= 0) {
                                            Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var5 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var5) <= 0) {
                                            str3 = "[Purchases] - " + se8Var5.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 7:
                                        se8Var6 = se8.INFO;
                                        if (m23.a.compareTo(se8Var6) <= 0) {
                                            Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var7 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var7) <= 0) {
                                            str3 = "[Purchases] - " + se8Var7.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var8 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var8) <= 0) {
                                            str3 = "[Purchases] - " + se8Var8.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var9 = se8.WARN;
                                        if (m23.a.compareTo(se8Var9) <= 0) {
                                            Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var10 = se8.WARN;
                                        if (m23.a.compareTo(se8Var10) <= 0) {
                                            Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var11 = se8.WARN;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                            if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                if (e77.i(ragVar, rag.x)) {
                                    strA = blcVar.a();
                                } else {
                                    strA = blcVar.a();
                                }
                                vic vicVar10 = vicVar2;
                                Map mapSingletonMap8 = Collections.singletonMap(strA, new pkc(vicVar10));
                                mapSingletonMap8.getClass();
                                vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap8), false, 29));
                                blcVar2 = blcVar;
                                vkcVar.l(blcVar2);
                                strF = vkcVar.w.f();
                                vicVar = vicVar10;
                            } else {
                                blcVar2 = blcVar;
                                vicVar = vicVar2;
                                strF = null;
                            }
                            if (strF != null) {
                                ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                ayc.w(ujcVar);
                                it = vkcVar.g().iterator();
                                while (it.hasNext()) {
                                    vkcVar.d((vic) it.next(), ujcVar);
                                }
                            } else if (blcVar2.b() != ntbVar) {
                                o1dVar = new o1d();
                                o1dVar.q = str5;
                                if (xcg.K0(str5, ":", false)) {
                                    o1dVar.q = xcg.u1(str5, ":");
                                    se8Var = se8.WARN;
                                    if (m23.a.compareTo(se8Var) <= 0) {
                                        String strL9 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                        StringBuilder sbU8 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                        sbU8.append((String) o1dVar.q);
                                        sbU8.append('.');
                                        Log.w(strL9, sbU8.toString());
                                    }
                                }
                                vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                            } else {
                                ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                ayc.w(ujcVar2);
                                vkcVar.h();
                                it2 = vkcVar.g().iterator();
                                while (it2.hasNext()) {
                                    vkcVar.d((vic) it2.next(), ujcVar2);
                                }
                            }
                            break;
                        }
                        break;
                    case 7:
                        str = "[Purchases] - ";
                        blcVar = blcVarC;
                        hqbVar = hqbVarB;
                        se8 se8Var17 = se8.INFO;
                        if (m23.a.compareTo(se8Var17) <= 0) {
                            Log.i(bjb.l(se8Var17, new StringBuilder("[Purchases] - ")), (String) es5Var.b());
                        }
                        synchronized (vkcVar) {
                            if (!vkcVar.y.k) {
                                qe8Var = qe8.WARNING;
                                skcVar = new skc(qe8Var, (byte) 5);
                                switch (iArr[qe8Var.ordinal()]) {
                                    case 1:
                                        se8Var2 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var2) <= 0) {
                                            str3 = "[Purchases] - " + se8Var2.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 3:
                                        se8Var3 = se8.WARN;
                                        if (m23.a.compareTo(se8Var3) <= 0) {
                                            Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var4 = se8.INFO;
                                        if (m23.a.compareTo(se8Var4) <= 0) {
                                            Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var5 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var5) <= 0) {
                                            str3 = "[Purchases] - " + se8Var5.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 7:
                                        se8Var6 = se8.INFO;
                                        if (m23.a.compareTo(se8Var6) <= 0) {
                                            Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var7 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var7) <= 0) {
                                            str3 = "[Purchases] - " + se8Var7.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var8 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var8) <= 0) {
                                            str3 = "[Purchases] - " + se8Var8.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var9 = se8.WARN;
                                        if (m23.a.compareTo(se8Var9) <= 0) {
                                            Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var10 = se8.WARN;
                                        if (m23.a.compareTo(se8Var10) <= 0) {
                                            Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var11 = se8.WARN;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                            if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                if (e77.i(ragVar, rag.x)) {
                                    strA = blcVar.a();
                                } else {
                                    strA = blcVar.a();
                                }
                                vic vicVar11 = vicVar2;
                                Map mapSingletonMap9 = Collections.singletonMap(strA, new pkc(vicVar11));
                                mapSingletonMap9.getClass();
                                vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap9), false, 29));
                                blcVar2 = blcVar;
                                vkcVar.l(blcVar2);
                                strF = vkcVar.w.f();
                                vicVar = vicVar11;
                            } else {
                                blcVar2 = blcVar;
                                vicVar = vicVar2;
                                strF = null;
                            }
                            if (strF != null) {
                                ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                ayc.w(ujcVar);
                                it = vkcVar.g().iterator();
                                while (it.hasNext()) {
                                    vkcVar.d((vic) it.next(), ujcVar);
                                }
                            } else if (blcVar2.b() != ntbVar) {
                                o1dVar = new o1d();
                                o1dVar.q = str5;
                                if (xcg.K0(str5, ":", false)) {
                                    o1dVar.q = xcg.u1(str5, ":");
                                    se8Var = se8.WARN;
                                    if (m23.a.compareTo(se8Var) <= 0) {
                                        String strL10 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                        StringBuilder sbU9 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                        sbU9.append((String) o1dVar.q);
                                        sbU9.append('.');
                                        Log.w(strL10, sbU9.toString());
                                    }
                                }
                                vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                            } else {
                                ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                ayc.w(ujcVar2);
                                vkcVar.h();
                                it2 = vkcVar.g().iterator();
                                while (it2.hasNext()) {
                                    vkcVar.d((vic) it2.next(), ujcVar2);
                                }
                            }
                            break;
                        }
                        break;
                    case 8:
                        str = "[Purchases] - ";
                        blcVar = blcVarC;
                        hqbVar = hqbVarB;
                        se8 se8Var18 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var18) > 0) {
                            synchronized (vkcVar) {
                                if (!vkcVar.y.k) {
                                    qe8Var = qe8.WARNING;
                                    skcVar = new skc(qe8Var, (byte) 5);
                                    switch (iArr[qe8Var.ordinal()]) {
                                        case 1:
                                            se8Var2 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var2) <= 0) {
                                                str3 = "[Purchases] - " + se8Var2.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 2:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 3:
                                            se8Var3 = se8.WARN;
                                            if (m23.a.compareTo(se8Var3) <= 0) {
                                                Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 4:
                                            se8Var4 = se8.INFO;
                                            if (m23.a.compareTo(se8Var4) <= 0) {
                                                Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 5:
                                            se8Var5 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var5) <= 0) {
                                                str3 = "[Purchases] - " + se8Var5.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 6:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 7:
                                            se8Var6 = se8.INFO;
                                            if (m23.a.compareTo(se8Var6) <= 0) {
                                                Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 8:
                                            se8Var7 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var7) <= 0) {
                                                str3 = "[Purchases] - " + se8Var7.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 9:
                                            se8Var8 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var8) <= 0) {
                                                str3 = "[Purchases] - " + se8Var8.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 10:
                                            se8Var9 = se8.WARN;
                                            if (m23.a.compareTo(se8Var9) <= 0) {
                                                Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 11:
                                            se8Var10 = se8.WARN;
                                            if (m23.a.compareTo(se8Var10) <= 0) {
                                                Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 12:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                            se8Var11 = se8.WARN;
                                            if (m23.a.compareTo(se8Var11) <= 0) {
                                                Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 14:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        default:
                                            throw new wv2();
                                    }
                                }
                                if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                    if (e77.i(ragVar, rag.x)) {
                                        strA = blcVar.a();
                                    } else {
                                        strA = blcVar.a();
                                    }
                                    vic vicVar12 = vicVar2;
                                    Map mapSingletonMap10 = Collections.singletonMap(strA, new pkc(vicVar12));
                                    mapSingletonMap10.getClass();
                                    vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap10), false, 29));
                                    blcVar2 = blcVar;
                                    vkcVar.l(blcVar2);
                                    strF = vkcVar.w.f();
                                    vicVar = vicVar12;
                                } else {
                                    blcVar2 = blcVar;
                                    vicVar = vicVar2;
                                    strF = null;
                                }
                                if (strF != null) {
                                    ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                    ayc.w(ujcVar);
                                    it = vkcVar.g().iterator();
                                    while (it.hasNext()) {
                                        vkcVar.d((vic) it.next(), ujcVar);
                                    }
                                } else if (blcVar2.b() != ntbVar) {
                                    o1dVar = new o1d();
                                    o1dVar.q = str5;
                                    if (xcg.K0(str5, ":", false)) {
                                        o1dVar.q = xcg.u1(str5, ":");
                                        se8Var = se8.WARN;
                                        if (m23.a.compareTo(se8Var) <= 0) {
                                            String strL11 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                            StringBuilder sbU10 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                            sbU10.append((String) o1dVar.q);
                                            sbU10.append('.');
                                            Log.w(strL11, sbU10.toString());
                                        }
                                    }
                                    vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                                } else {
                                    ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                    ayc.w(ujcVar2);
                                    vkcVar.h();
                                    it2 = vkcVar.g().iterator();
                                    while (it2.hasNext()) {
                                        vkcVar.d((vic) it2.next(), ujcVar2);
                                    }
                                }
                            }
                        } else {
                            strL = bjb.l(se8Var18, new StringBuilder("[Purchases] - "));
                            str2 = (String) es5Var.b();
                            Log.d(strL, str2);
                            synchronized (vkcVar) {
                                if (!vkcVar.y.k) {
                                    qe8Var = qe8.WARNING;
                                    skcVar = new skc(qe8Var, (byte) 5);
                                    switch (iArr[qe8Var.ordinal()]) {
                                        case 1:
                                            se8Var2 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var2) <= 0) {
                                                str3 = "[Purchases] - " + se8Var2.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 2:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 3:
                                            se8Var3 = se8.WARN;
                                            if (m23.a.compareTo(se8Var3) <= 0) {
                                                Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 4:
                                            se8Var4 = se8.INFO;
                                            if (m23.a.compareTo(se8Var4) <= 0) {
                                                Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 5:
                                            se8Var5 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var5) <= 0) {
                                                str3 = "[Purchases] - " + se8Var5.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 6:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 7:
                                            se8Var6 = se8.INFO;
                                            if (m23.a.compareTo(se8Var6) <= 0) {
                                                Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 8:
                                            se8Var7 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var7) <= 0) {
                                                str3 = "[Purchases] - " + se8Var7.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 9:
                                            se8Var8 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var8) <= 0) {
                                                str3 = "[Purchases] - " + se8Var8.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 10:
                                            se8Var9 = se8.WARN;
                                            if (m23.a.compareTo(se8Var9) <= 0) {
                                                Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 11:
                                            se8Var10 = se8.WARN;
                                            if (m23.a.compareTo(se8Var10) <= 0) {
                                                Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 12:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                            se8Var11 = se8.WARN;
                                            if (m23.a.compareTo(se8Var11) <= 0) {
                                                Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 14:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        default:
                                            throw new wv2();
                                    }
                                }
                                if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                    if (e77.i(ragVar, rag.x)) {
                                        strA = blcVar.a();
                                    } else {
                                        strA = blcVar.a();
                                    }
                                    vic vicVar13 = vicVar2;
                                    Map mapSingletonMap11 = Collections.singletonMap(strA, new pkc(vicVar13));
                                    mapSingletonMap11.getClass();
                                    vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap11), false, 29));
                                    blcVar2 = blcVar;
                                    vkcVar.l(blcVar2);
                                    strF = vkcVar.w.f();
                                    vicVar = vicVar13;
                                } else {
                                    blcVar2 = blcVar;
                                    vicVar = vicVar2;
                                    strF = null;
                                }
                                if (strF != null) {
                                    ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                    ayc.w(ujcVar);
                                    it = vkcVar.g().iterator();
                                    while (it.hasNext()) {
                                        vkcVar.d((vic) it.next(), ujcVar);
                                    }
                                } else if (blcVar2.b() != ntbVar) {
                                    o1dVar = new o1d();
                                    o1dVar.q = str5;
                                    if (xcg.K0(str5, ":", false)) {
                                        o1dVar.q = xcg.u1(str5, ":");
                                        se8Var = se8.WARN;
                                        if (m23.a.compareTo(se8Var) <= 0) {
                                            String strL12 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                            StringBuilder sbU11 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                            sbU11.append((String) o1dVar.q);
                                            sbU11.append('.');
                                            Log.w(strL12, sbU11.toString());
                                        }
                                    }
                                    vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                                } else {
                                    ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                    ayc.w(ujcVar2);
                                    vkcVar.h();
                                    it2 = vkcVar.g().iterator();
                                    while (it2.hasNext()) {
                                        vkcVar.d((vic) it2.next(), ujcVar2);
                                    }
                                }
                            }
                        }
                        break;
                    case 9:
                        str = "[Purchases] - ";
                        blcVar = blcVarC;
                        hqbVar = hqbVarB;
                        se8 se8Var19 = se8.DEBUG;
                        if (m23.a.compareTo(se8Var19) > 0) {
                            synchronized (vkcVar) {
                                if (!vkcVar.y.k) {
                                    qe8Var = qe8.WARNING;
                                    skcVar = new skc(qe8Var, (byte) 5);
                                    switch (iArr[qe8Var.ordinal()]) {
                                        case 1:
                                            se8Var2 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var2) <= 0) {
                                                str3 = "[Purchases] - " + se8Var2.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 2:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 3:
                                            se8Var3 = se8.WARN;
                                            if (m23.a.compareTo(se8Var3) <= 0) {
                                                Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 4:
                                            se8Var4 = se8.INFO;
                                            if (m23.a.compareTo(se8Var4) <= 0) {
                                                Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 5:
                                            se8Var5 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var5) <= 0) {
                                                str3 = "[Purchases] - " + se8Var5.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 6:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 7:
                                            se8Var6 = se8.INFO;
                                            if (m23.a.compareTo(se8Var6) <= 0) {
                                                Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 8:
                                            se8Var7 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var7) <= 0) {
                                                str3 = "[Purchases] - " + se8Var7.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 9:
                                            se8Var8 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var8) <= 0) {
                                                str3 = "[Purchases] - " + se8Var8.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 10:
                                            se8Var9 = se8.WARN;
                                            if (m23.a.compareTo(se8Var9) <= 0) {
                                                Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 11:
                                            se8Var10 = se8.WARN;
                                            if (m23.a.compareTo(se8Var10) <= 0) {
                                                Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 12:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                            se8Var11 = se8.WARN;
                                            if (m23.a.compareTo(se8Var11) <= 0) {
                                                Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 14:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        default:
                                            throw new wv2();
                                    }
                                }
                                if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                    if (e77.i(ragVar, rag.x)) {
                                        strA = blcVar.a();
                                    } else {
                                        strA = blcVar.a();
                                    }
                                    vic vicVar14 = vicVar2;
                                    Map mapSingletonMap12 = Collections.singletonMap(strA, new pkc(vicVar14));
                                    mapSingletonMap12.getClass();
                                    vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap12), false, 29));
                                    blcVar2 = blcVar;
                                    vkcVar.l(blcVar2);
                                    strF = vkcVar.w.f();
                                    vicVar = vicVar14;
                                } else {
                                    blcVar2 = blcVar;
                                    vicVar = vicVar2;
                                    strF = null;
                                }
                                if (strF != null) {
                                    ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                    ayc.w(ujcVar);
                                    it = vkcVar.g().iterator();
                                    while (it.hasNext()) {
                                        vkcVar.d((vic) it.next(), ujcVar);
                                    }
                                } else if (blcVar2.b() != ntbVar) {
                                    o1dVar = new o1d();
                                    o1dVar.q = str5;
                                    if (xcg.K0(str5, ":", false)) {
                                        o1dVar.q = xcg.u1(str5, ":");
                                        se8Var = se8.WARN;
                                        if (m23.a.compareTo(se8Var) <= 0) {
                                            String strL13 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                            StringBuilder sbU12 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                            sbU12.append((String) o1dVar.q);
                                            sbU12.append('.');
                                            Log.w(strL13, sbU12.toString());
                                        }
                                    }
                                    vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                                } else {
                                    ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                    ayc.w(ujcVar2);
                                    vkcVar.h();
                                    it2 = vkcVar.g().iterator();
                                    while (it2.hasNext()) {
                                        vkcVar.d((vic) it2.next(), ujcVar2);
                                    }
                                }
                            }
                        } else {
                            strL = bjb.l(se8Var19, new StringBuilder("[Purchases] - "));
                            str2 = (String) es5Var.b();
                            Log.d(strL, str2);
                            synchronized (vkcVar) {
                                if (!vkcVar.y.k) {
                                    qe8Var = qe8.WARNING;
                                    skcVar = new skc(qe8Var, (byte) 5);
                                    switch (iArr[qe8Var.ordinal()]) {
                                        case 1:
                                            se8Var2 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var2) <= 0) {
                                                str3 = "[Purchases] - " + se8Var2.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 2:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 3:
                                            se8Var3 = se8.WARN;
                                            if (m23.a.compareTo(se8Var3) <= 0) {
                                                Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 4:
                                            se8Var4 = se8.INFO;
                                            if (m23.a.compareTo(se8Var4) <= 0) {
                                                Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 5:
                                            se8Var5 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var5) <= 0) {
                                                str3 = "[Purchases] - " + se8Var5.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 6:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case 7:
                                            se8Var6 = se8.INFO;
                                            if (m23.a.compareTo(se8Var6) <= 0) {
                                                Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 8:
                                            se8Var7 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var7) <= 0) {
                                                str3 = "[Purchases] - " + se8Var7.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 9:
                                            se8Var8 = se8.DEBUG;
                                            if (m23.a.compareTo(se8Var8) <= 0) {
                                                str3 = "[Purchases] - " + se8Var8.name();
                                                str4 = (String) skcVar.b();
                                                Log.d(str3, str4);
                                            }
                                            break;
                                        case 10:
                                            se8Var9 = se8.WARN;
                                            if (m23.a.compareTo(se8Var9) <= 0) {
                                                Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 11:
                                            se8Var10 = se8.WARN;
                                            if (m23.a.compareTo(se8Var10) <= 0) {
                                                Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 12:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                            se8Var11 = se8.WARN;
                                            if (m23.a.compareTo(se8Var11) <= 0) {
                                                Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                            }
                                            break;
                                        case 14:
                                            Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                            break;
                                        default:
                                            throw new wv2();
                                    }
                                }
                                if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                    if (e77.i(ragVar, rag.x)) {
                                        strA = blcVar.a();
                                    } else {
                                        strA = blcVar.a();
                                    }
                                    vic vicVar15 = vicVar2;
                                    Map mapSingletonMap13 = Collections.singletonMap(strA, new pkc(vicVar15));
                                    mapSingletonMap13.getClass();
                                    vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap13), false, 29));
                                    blcVar2 = blcVar;
                                    vkcVar.l(blcVar2);
                                    strF = vkcVar.w.f();
                                    vicVar = vicVar15;
                                } else {
                                    blcVar2 = blcVar;
                                    vicVar = vicVar2;
                                    strF = null;
                                }
                                if (strF != null) {
                                    ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                    ayc.w(ujcVar);
                                    it = vkcVar.g().iterator();
                                    while (it.hasNext()) {
                                        vkcVar.d((vic) it.next(), ujcVar);
                                    }
                                } else if (blcVar2.b() != ntbVar) {
                                    o1dVar = new o1d();
                                    o1dVar.q = str5;
                                    if (xcg.K0(str5, ":", false)) {
                                        o1dVar.q = xcg.u1(str5, ":");
                                        se8Var = se8.WARN;
                                        if (m23.a.compareTo(se8Var) <= 0) {
                                            String strL14 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                            StringBuilder sbU13 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                            sbU13.append((String) o1dVar.q);
                                            sbU13.append('.');
                                            Log.w(strL14, sbU13.toString());
                                        }
                                    }
                                    vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                                } else {
                                    ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                    ayc.w(ujcVar2);
                                    vkcVar.h();
                                    it2 = vkcVar.g().iterator();
                                    while (it2.hasNext()) {
                                        vkcVar.d((vic) it2.next(), ujcVar2);
                                    }
                                }
                            }
                        }
                        break;
                    case 10:
                        str = "[Purchases] - ";
                        blcVar = blcVarC;
                        hqbVar = hqbVarB;
                        se8 se8Var20 = se8.WARN;
                        if (m23.a.compareTo(se8Var20) <= 0) {
                            Log.w(bjb.l(se8Var20, new StringBuilder("[Purchases] - ")), (String) es5Var.b());
                        }
                        synchronized (vkcVar) {
                            if (!vkcVar.y.k) {
                                qe8Var = qe8.WARNING;
                                skcVar = new skc(qe8Var, (byte) 5);
                                switch (iArr[qe8Var.ordinal()]) {
                                    case 1:
                                        se8Var2 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var2) <= 0) {
                                            str3 = "[Purchases] - " + se8Var2.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 3:
                                        se8Var3 = se8.WARN;
                                        if (m23.a.compareTo(se8Var3) <= 0) {
                                            Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var4 = se8.INFO;
                                        if (m23.a.compareTo(se8Var4) <= 0) {
                                            Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var5 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var5) <= 0) {
                                            str3 = "[Purchases] - " + se8Var5.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 7:
                                        se8Var6 = se8.INFO;
                                        if (m23.a.compareTo(se8Var6) <= 0) {
                                            Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var7 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var7) <= 0) {
                                            str3 = "[Purchases] - " + se8Var7.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var8 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var8) <= 0) {
                                            str3 = "[Purchases] - " + se8Var8.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var9 = se8.WARN;
                                        if (m23.a.compareTo(se8Var9) <= 0) {
                                            Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var10 = se8.WARN;
                                        if (m23.a.compareTo(se8Var10) <= 0) {
                                            Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var11 = se8.WARN;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                            if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                if (e77.i(ragVar, rag.x)) {
                                    strA = blcVar.a();
                                } else {
                                    strA = blcVar.a();
                                }
                                vic vicVar16 = vicVar2;
                                Map mapSingletonMap14 = Collections.singletonMap(strA, new pkc(vicVar16));
                                mapSingletonMap14.getClass();
                                vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap14), false, 29));
                                blcVar2 = blcVar;
                                vkcVar.l(blcVar2);
                                strF = vkcVar.w.f();
                                vicVar = vicVar16;
                            } else {
                                blcVar2 = blcVar;
                                vicVar = vicVar2;
                                strF = null;
                            }
                            if (strF != null) {
                                ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                ayc.w(ujcVar);
                                it = vkcVar.g().iterator();
                                while (it.hasNext()) {
                                    vkcVar.d((vic) it.next(), ujcVar);
                                }
                            } else if (blcVar2.b() != ntbVar) {
                                o1dVar = new o1d();
                                o1dVar.q = str5;
                                if (xcg.K0(str5, ":", false)) {
                                    o1dVar.q = xcg.u1(str5, ":");
                                    se8Var = se8.WARN;
                                    if (m23.a.compareTo(se8Var) <= 0) {
                                        String strL15 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                        StringBuilder sbU14 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                        sbU14.append((String) o1dVar.q);
                                        sbU14.append('.');
                                        Log.w(strL15, sbU14.toString());
                                    }
                                }
                                vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                            } else {
                                ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                ayc.w(ujcVar2);
                                vkcVar.h();
                                it2 = vkcVar.g().iterator();
                                while (it2.hasNext()) {
                                    vkcVar.d((vic) it2.next(), ujcVar2);
                                }
                            }
                            break;
                        }
                        break;
                    case 11:
                        str = "[Purchases] - ";
                        blcVar = blcVarC;
                        hqbVar = hqbVarB;
                        se8 se8Var21 = se8.WARN;
                        if (m23.a.compareTo(se8Var21) <= 0) {
                            Log.w(bjb.l(se8Var21, new StringBuilder("[Purchases] - ")), (String) es5Var.b());
                        }
                        synchronized (vkcVar) {
                            if (!vkcVar.y.k) {
                                qe8Var = qe8.WARNING;
                                skcVar = new skc(qe8Var, (byte) 5);
                                switch (iArr[qe8Var.ordinal()]) {
                                    case 1:
                                        se8Var2 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var2) <= 0) {
                                            str3 = "[Purchases] - " + se8Var2.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 3:
                                        se8Var3 = se8.WARN;
                                        if (m23.a.compareTo(se8Var3) <= 0) {
                                            Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var4 = se8.INFO;
                                        if (m23.a.compareTo(se8Var4) <= 0) {
                                            Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var5 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var5) <= 0) {
                                            str3 = "[Purchases] - " + se8Var5.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 7:
                                        se8Var6 = se8.INFO;
                                        if (m23.a.compareTo(se8Var6) <= 0) {
                                            Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var7 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var7) <= 0) {
                                            str3 = "[Purchases] - " + se8Var7.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var8 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var8) <= 0) {
                                            str3 = "[Purchases] - " + se8Var8.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var9 = se8.WARN;
                                        if (m23.a.compareTo(se8Var9) <= 0) {
                                            Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var10 = se8.WARN;
                                        if (m23.a.compareTo(se8Var10) <= 0) {
                                            Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var11 = se8.WARN;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                            if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                if (e77.i(ragVar, rag.x)) {
                                    strA = blcVar.a();
                                } else {
                                    strA = blcVar.a();
                                }
                                vic vicVar17 = vicVar2;
                                Map mapSingletonMap15 = Collections.singletonMap(strA, new pkc(vicVar17));
                                mapSingletonMap15.getClass();
                                vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap15), false, 29));
                                blcVar2 = blcVar;
                                vkcVar.l(blcVar2);
                                strF = vkcVar.w.f();
                                vicVar = vicVar17;
                            } else {
                                blcVar2 = blcVar;
                                vicVar = vicVar2;
                                strF = null;
                            }
                            if (strF != null) {
                                ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                ayc.w(ujcVar);
                                it = vkcVar.g().iterator();
                                while (it.hasNext()) {
                                    vkcVar.d((vic) it.next(), ujcVar);
                                }
                            } else if (blcVar2.b() != ntbVar) {
                                o1dVar = new o1d();
                                o1dVar.q = str5;
                                if (xcg.K0(str5, ":", false)) {
                                    o1dVar.q = xcg.u1(str5, ":");
                                    se8Var = se8.WARN;
                                    if (m23.a.compareTo(se8Var) <= 0) {
                                        String strL16 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                        StringBuilder sbU15 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                        sbU15.append((String) o1dVar.q);
                                        sbU15.append('.');
                                        Log.w(strL16, sbU15.toString());
                                    }
                                }
                                vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                            } else {
                                ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                ayc.w(ujcVar2);
                                vkcVar.h();
                                it2 = vkcVar.g().iterator();
                                while (it2.hasNext()) {
                                    vkcVar.d((vic) it2.next(), ujcVar2);
                                }
                            }
                            break;
                        }
                        break;
                    case 12:
                        str = "[Purchases] - ";
                        blcVar = blcVarC;
                        hqbVar = hqbVarB;
                        Log.e("[Purchases] - ERROR", (String) es5Var.b());
                        synchronized (vkcVar) {
                            if (!vkcVar.y.k) {
                                qe8Var = qe8.WARNING;
                                skcVar = new skc(qe8Var, (byte) 5);
                                switch (iArr[qe8Var.ordinal()]) {
                                    case 1:
                                        se8Var2 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var2) <= 0) {
                                            str3 = "[Purchases] - " + se8Var2.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 3:
                                        se8Var3 = se8.WARN;
                                        if (m23.a.compareTo(se8Var3) <= 0) {
                                            Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var4 = se8.INFO;
                                        if (m23.a.compareTo(se8Var4) <= 0) {
                                            Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var5 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var5) <= 0) {
                                            str3 = "[Purchases] - " + se8Var5.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 7:
                                        se8Var6 = se8.INFO;
                                        if (m23.a.compareTo(se8Var6) <= 0) {
                                            Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var7 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var7) <= 0) {
                                            str3 = "[Purchases] - " + se8Var7.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var8 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var8) <= 0) {
                                            str3 = "[Purchases] - " + se8Var8.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var9 = se8.WARN;
                                        if (m23.a.compareTo(se8Var9) <= 0) {
                                            Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var10 = se8.WARN;
                                        if (m23.a.compareTo(se8Var10) <= 0) {
                                            Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var11 = se8.WARN;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                            if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                if (e77.i(ragVar, rag.x)) {
                                    strA = blcVar.a();
                                } else {
                                    strA = blcVar.a();
                                }
                                vic vicVar18 = vicVar2;
                                Map mapSingletonMap16 = Collections.singletonMap(strA, new pkc(vicVar18));
                                mapSingletonMap16.getClass();
                                vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap16), false, 29));
                                blcVar2 = blcVar;
                                vkcVar.l(blcVar2);
                                strF = vkcVar.w.f();
                                vicVar = vicVar18;
                            } else {
                                blcVar2 = blcVar;
                                vicVar = vicVar2;
                                strF = null;
                            }
                            if (strF != null) {
                                ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                ayc.w(ujcVar);
                                it = vkcVar.g().iterator();
                                while (it.hasNext()) {
                                    vkcVar.d((vic) it.next(), ujcVar);
                                }
                            } else if (blcVar2.b() != ntbVar) {
                                o1dVar = new o1d();
                                o1dVar.q = str5;
                                if (xcg.K0(str5, ":", false)) {
                                    o1dVar.q = xcg.u1(str5, ":");
                                    se8Var = se8.WARN;
                                    if (m23.a.compareTo(se8Var) <= 0) {
                                        String strL17 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                        StringBuilder sbU16 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                        sbU16.append((String) o1dVar.q);
                                        sbU16.append('.');
                                        Log.w(strL17, sbU16.toString());
                                    }
                                }
                                vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                            } else {
                                ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                ayc.w(ujcVar2);
                                vkcVar.h();
                                it2 = vkcVar.g().iterator();
                                while (it2.hasNext()) {
                                    vkcVar.d((vic) it2.next(), ujcVar2);
                                }
                            }
                            break;
                        }
                        break;
                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                        blcVar = blcVarC;
                        hqbVar = hqbVarB;
                        se8 se8Var22 = se8.WARN;
                        if (m23.a.compareTo(se8Var22) <= 0) {
                            str = "[Purchases] - ";
                            Log.w(bjb.l(se8Var22, new StringBuilder("[Purchases] - ")), (String) es5Var.b());
                        } else {
                            str = "[Purchases] - ";
                        }
                        synchronized (vkcVar) {
                            if (!vkcVar.y.k) {
                                qe8Var = qe8.WARNING;
                                skcVar = new skc(qe8Var, (byte) 5);
                                switch (iArr[qe8Var.ordinal()]) {
                                    case 1:
                                        se8Var2 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var2) <= 0) {
                                            str3 = "[Purchases] - " + se8Var2.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 3:
                                        se8Var3 = se8.WARN;
                                        if (m23.a.compareTo(se8Var3) <= 0) {
                                            Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var4 = se8.INFO;
                                        if (m23.a.compareTo(se8Var4) <= 0) {
                                            Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var5 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var5) <= 0) {
                                            str3 = "[Purchases] - " + se8Var5.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 7:
                                        se8Var6 = se8.INFO;
                                        if (m23.a.compareTo(se8Var6) <= 0) {
                                            Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var7 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var7) <= 0) {
                                            str3 = "[Purchases] - " + se8Var7.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var8 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var8) <= 0) {
                                            str3 = "[Purchases] - " + se8Var8.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var9 = se8.WARN;
                                        if (m23.a.compareTo(se8Var9) <= 0) {
                                            Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var10 = se8.WARN;
                                        if (m23.a.compareTo(se8Var10) <= 0) {
                                            Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var11 = se8.WARN;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                            if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                if (e77.i(ragVar, rag.x)) {
                                    strA = blcVar.a();
                                } else {
                                    strA = blcVar.a();
                                }
                                vic vicVar19 = vicVar2;
                                Map mapSingletonMap17 = Collections.singletonMap(strA, new pkc(vicVar19));
                                mapSingletonMap17.getClass();
                                vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap17), false, 29));
                                blcVar2 = blcVar;
                                vkcVar.l(blcVar2);
                                strF = vkcVar.w.f();
                                vicVar = vicVar19;
                            } else {
                                blcVar2 = blcVar;
                                vicVar = vicVar2;
                                strF = null;
                            }
                            if (strF != null) {
                                ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                ayc.w(ujcVar);
                                it = vkcVar.g().iterator();
                                while (it.hasNext()) {
                                    vkcVar.d((vic) it.next(), ujcVar);
                                }
                            } else if (blcVar2.b() != ntbVar) {
                                o1dVar = new o1d();
                                o1dVar.q = str5;
                                if (xcg.K0(str5, ":", false)) {
                                    o1dVar.q = xcg.u1(str5, ":");
                                    se8Var = se8.WARN;
                                    if (m23.a.compareTo(se8Var) <= 0) {
                                        String strL18 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                        StringBuilder sbU17 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                        sbU17.append((String) o1dVar.q);
                                        sbU17.append('.');
                                        Log.w(strL18, sbU17.toString());
                                    }
                                }
                                vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                            } else {
                                ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                ayc.w(ujcVar2);
                                vkcVar.h();
                                it2 = vkcVar.g().iterator();
                                while (it2.hasNext()) {
                                    vkcVar.d((vic) it2.next(), ujcVar2);
                                }
                            }
                            break;
                        }
                        break;
                    case 14:
                        hqbVar = hqbVarB;
                        blcVar = blcVarC;
                        Log.e("[Purchases] - ERROR", (String) es5Var.b());
                        str = "[Purchases] - ";
                        synchronized (vkcVar) {
                            if (!vkcVar.y.k) {
                                qe8Var = qe8.WARNING;
                                skcVar = new skc(qe8Var, (byte) 5);
                                switch (iArr[qe8Var.ordinal()]) {
                                    case 1:
                                        se8Var2 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var2) <= 0) {
                                            str3 = "[Purchases] - " + se8Var2.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 2:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 3:
                                        se8Var3 = se8.WARN;
                                        if (m23.a.compareTo(se8Var3) <= 0) {
                                            Log.w("[Purchases] - " + se8Var3.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 4:
                                        se8Var4 = se8.INFO;
                                        if (m23.a.compareTo(se8Var4) <= 0) {
                                            Log.i("[Purchases] - " + se8Var4.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 5:
                                        se8Var5 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var5) <= 0) {
                                            str3 = "[Purchases] - " + se8Var5.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 6:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case 7:
                                        se8Var6 = se8.INFO;
                                        if (m23.a.compareTo(se8Var6) <= 0) {
                                            Log.i("[Purchases] - " + se8Var6.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 8:
                                        se8Var7 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var7) <= 0) {
                                            str3 = "[Purchases] - " + se8Var7.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 9:
                                        se8Var8 = se8.DEBUG;
                                        if (m23.a.compareTo(se8Var8) <= 0) {
                                            str3 = "[Purchases] - " + se8Var8.name();
                                            str4 = (String) skcVar.b();
                                            Log.d(str3, str4);
                                        }
                                        break;
                                    case 10:
                                        se8Var9 = se8.WARN;
                                        if (m23.a.compareTo(se8Var9) <= 0) {
                                            Log.w("[Purchases] - " + se8Var9.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 11:
                                        se8Var10 = se8.WARN;
                                        if (m23.a.compareTo(se8Var10) <= 0) {
                                            Log.w("[Purchases] - " + se8Var10.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 12:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                                        se8Var11 = se8.WARN;
                                        if (m23.a.compareTo(se8Var11) <= 0) {
                                            Log.w("[Purchases] - " + se8Var11.name(), (String) skcVar.b());
                                        }
                                        break;
                                    case 14:
                                        Log.e("[Purchases] - ERROR", (String) skcVar.b());
                                        break;
                                    default:
                                        throw new wv2();
                                }
                            }
                            if (vkcVar.M.a().a.containsKey(blcVar.a())) {
                                if (e77.i(ragVar, rag.x)) {
                                    strA = blcVar.a();
                                } else {
                                    strA = blcVar.a();
                                }
                                vic vicVar110 = vicVar2;
                                Map mapSingletonMap18 = Collections.singletonMap(strA, new pkc(vicVar110));
                                mapSingletonMap18.getClass();
                                vkcVar.m(ykc.a(vkcVar.M.a(), jk8.W(vkcVar.M.a().a, mapSingletonMap18), false, 29));
                                blcVar2 = blcVar;
                                vkcVar.l(blcVar2);
                                strF = vkcVar.w.f();
                                vicVar = vicVar110;
                            } else {
                                blcVar2 = blcVar;
                                vicVar = vicVar2;
                                strF = null;
                            }
                            if (strF != null) {
                                ujcVar = new ujc(wjc.OperationAlreadyInProgressError, null);
                                ayc.w(ujcVar);
                                it = vkcVar.g().iterator();
                                while (it.hasNext()) {
                                    vkcVar.d((vic) it.next(), ujcVar);
                                }
                            } else if (blcVar2.b() != ntbVar) {
                                o1dVar = new o1d();
                                o1dVar.q = str5;
                                if (xcg.K0(str5, ":", false)) {
                                    o1dVar.q = xcg.u1(str5, ":");
                                    se8Var = se8.WARN;
                                    if (m23.a.compareTo(se8Var) <= 0) {
                                        String strL19 = bjb.l(se8Var, new StringBuilder("[Purchases] - "));
                                        StringBuilder sbU18 = lra.u("Using incorrect oldProductId: ", str5, ". The productId should not contain the basePlanId. Using productId: ");
                                        sbU18.append((String) o1dVar.q);
                                        sbU18.append('.');
                                        Log.w(strL19, sbU18.toString());
                                    }
                                }
                                vkcVar.u.j(strF, ntbVar, (String) o1dVar.q, new gkc(vkcVar, activityA, strF, blcVar2, ragVar, hqbVar, boolD, o1dVar, (byte) 0), new xva(vkcVar, vicVar, (byte) 14));
                            } else {
                                ujcVar2 = new ujc(wjc.PurchaseNotAllowedError, "UpgradeInfo passed to purchase for non-sub product type. No upgrade will occur. Consider using non-upgrade purchase flows for this product.");
                                ayc.w(ujcVar2);
                                vkcVar.h();
                                it2 = vkcVar.g().iterator();
                                while (it2.hasNext()) {
                                    vkcVar.d((vic) it2.next(), ujcVar2);
                                }
                            }
                            break;
                        }
                        break;
                    default:
                        qp3.c();
                        return null;
                }
            }
        } else {
            ojdVar = ojdVar2;
            vkcVar.n(fjcVar.a(), fjcVar.c(), fjcVar.b(), fjcVar.d(), s78Var);
        }
        return ojdVar.b();
    }

    public static final float n(float f2, float f3, float f4) {
        return k2g.z(k2g.M(f2 % 6.0f, f3, f4));
    }

    public static int o(tah tahVar, tah tahVar2) {
        tahVar2.getClass();
        return uk4.c(tah.b(tahVar.q, tahVar2.q), 0L);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0058, code lost:
    
        if (r2 == 1.0d) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap p(android.graphics.drawable.Drawable r16, android.graphics.Bitmap.Config r17, defpackage.wsf r18, defpackage.vnd r19, defpackage.wsf r20, boolean r21) {
        /*
            r0 = r16
            r1 = r18
            r4 = r19
            r5 = r20
            boolean r2 = r0 instanceof android.graphics.drawable.BitmapDrawable
            r8 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r10 = 32
            if (r2 == 0) goto L5b
            r2 = r0
            android.graphics.drawable.BitmapDrawable r2 = (android.graphics.drawable.BitmapDrawable) r2
            android.graphics.Bitmap r11 = r2.getBitmap()
            android.graphics.Bitmap$Config r2 = r11.getConfig()
            if (r17 == 0) goto L29
            boolean r3 = defpackage.p37.i(r17)
            if (r3 != 0) goto L29
            r3 = r17
            goto L2b
        L29:
            android.graphics.Bitmap$Config r3 = android.graphics.Bitmap.Config.ARGB_8888
        L2b:
            if (r2 != r3) goto L5b
            if (r21 != 0) goto L5a
            int r2 = r11.getWidth()
            int r3 = r11.getHeight()
            long r2 = defpackage.qt.i(r2, r3, r1, r4, r5)
            long r6 = r2 >> r10
            int r6 = (int) r6
            long r2 = r2 & r8
            int r2 = (int) r2
            r5 = r2
            int r2 = r11.getWidth()
            int r3 = r11.getHeight()
            r7 = r6
            r6 = r4
            r4 = r7
            r7 = r20
            double r2 = defpackage.qt.j(r2, r3, r4, r5, r6, r7)
            r4 = r6
            r5 = r7
            r6 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            int r2 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r2 != 0) goto L5b
        L5a:
            return r11
        L5b:
            android.graphics.drawable.Drawable r6 = r0.mutate()
            int r0 = defpackage.ewi.b(r6)
            r2 = 512(0x200, float:7.17E-43)
            if (r0 > 0) goto L68
            r0 = r2
        L68:
            int r3 = defpackage.ewi.a(r6)
            if (r3 <= 0) goto L6f
            r2 = r3
        L6f:
            long r11 = defpackage.qt.i(r0, r2, r1, r4, r5)
            long r13 = r11 >> r10
            int r1 = (int) r13
            long r11 = r11 & r8
            int r3 = (int) r11
            r15 = r2
            r2 = r1
            r1 = r15
            double r2 = defpackage.qt.j(r0, r1, r2, r3, r4, r5)
            double r4 = (double) r0
            double r4 = r4 * r2
            int r0 = defpackage.ul8.Q(r4)
            double r4 = (double) r1
            double r2 = r2 * r4
            int r1 = defpackage.ul8.Q(r2)
            if (r17 == 0) goto L96
            boolean r2 = defpackage.p37.i(r17)
            if (r2 != 0) goto L96
            r2 = r17
            goto L98
        L96:
            android.graphics.Bitmap$Config r2 = android.graphics.Bitmap.Config.ARGB_8888
        L98:
            android.graphics.Bitmap r2 = android.graphics.Bitmap.createBitmap(r0, r1, r2)
            android.graphics.Rect r3 = r6.getBounds()
            int r4 = r3.left
            int r5 = r3.top
            int r7 = r3.right
            int r3 = r3.bottom
            r8 = 0
            r6.setBounds(r8, r8, r0, r1)
            android.graphics.Canvas r0 = new android.graphics.Canvas
            r0.<init>(r2)
            r6.draw(r0)
            r6.setBounds(r4, r5, r7, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ry1.p(android.graphics.drawable.Drawable, android.graphics.Bitmap$Config, wsf, vnd, wsf, boolean):android.graphics.Bitmap");
    }

    public static final sr9 q(int i, uu5 uu5Var, sr9 sr9Var, String str) {
        sr9Var.getClass();
        str.getClass();
        Context context = (Context) uu5Var.k(st.b);
        l76 l76Var = (l76) uu5Var.k(x13.h);
        String strD0 = ual.d0(R.string.cd_copy_to_clipboard, uu5Var);
        Object objT = uu5Var.T();
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = tb2.h(uu5Var);
        }
        c3a c3aVar = (c3a) objT;
        boolean zI = uu5Var.i(l76Var) | uu5Var.i(context) | ((((i & 112) ^ 48) > 32 && uu5Var.g(str)) || (i & 48) == 32);
        Object objT2 = uu5Var.T();
        byte b2 = 8;
        if (zI || objT2 == jy1Var) {
            objT2 = new u01(l76Var, context, str, b2);
            uu5Var.t0(objT2);
        }
        et5 et5Var = (et5) objT2;
        Object objT3 = uu5Var.T();
        if (objT3 == jy1Var) {
            objT3 = new k23(b2);
            uu5Var.t0(objT3);
        }
        return ayc.r(sr9Var, c3aVar, null, false, null, strD0, et5Var, (et5) objT3, 412);
    }

    public static final void r(ph4 ph4Var, p86 p86Var, float f2, b1d b1dVar) {
        c96 c96Var = p86Var.t;
        my1 my1VarH = ph4Var.E0().H();
        try {
            my1VarH.t(b1dVar, pg7.a(3, f2));
            try {
                float f3 = -Float.intBitsToFloat((int) (c96Var.v0 >> 32));
                float f4 = -Float.intBitsToFloat((int) (c96Var.v0 & 4294967295L));
                ((p26) ph4Var.E0().t).E(f3, f4);
                try {
                    p86Var.c(ph4Var);
                    ((p26) ph4Var.E0().t).E(-f3, -f4);
                    my1VarH.q();
                    pg7.b();
                } catch (Throwable th) {
                    ((p26) ph4Var.E0().t).E(-f3, -f4);
                    throw th;
                }
            } catch (Throwable th2) {
                my1VarH.q();
                throw th2;
            }
        } catch (Throwable th3) {
            pg7.b();
            throw th3;
        }
    }

    public static final boolean s(int i, int i2) {
        return i == i2;
    }

    public static final void t(hod hodVar, float f2, float f3, float f4, float f5, float f6, float f7) {
        hodVar.r();
        mt0 mt0Var = hodVar.a;
        int i = mt0Var.a;
        hodVar.n(f4, f2, f3);
        float[] fArr = {0.0f, 0.36f, 0.22f, 0.8f, 0.4f, 1.0f, 0.5f, 0.9f, 0.6f, 1.0f, 0.7f, 0.8f, 0.78f, 0.84f, 0.86f, 0.55f, 0.92f, 0.5f};
        float[] fArr2 = new float[38];
        for (int i2 = 0; i2 < 9; i2++) {
            int i3 = i2 << 1;
            float f8 = fArr[i3];
            float fB = b3.b(f7, f8, f8, f2);
            float f9 = f3 - (f8 * f5);
            int i4 = i3 + 1;
            fArr2[i3] = (fArr[i4] * f6) + fB;
            fArr2[i4] = f9;
            int i5 = (18 - i2) << 1;
            fArr2[i5] = fB - (fArr[i4] * f6);
            fArr2[i5 + 1] = f9;
        }
        fArr2[18] = (1.15f * f7) + f2;
        float f10 = f3 - f5;
        fArr2[19] = f10;
        hod.g(hodVar, mt0Var.a, 0.0f, hodVar.j(f2, f3, f7 + f2, f10, Float.valueOf(0.0f), Integer.valueOf(mt0Var.g), Float.valueOf(0.45f), Integer.valueOf(i), Float.valueOf(0.86f), Integer.valueOf(dbg.f0(0.5f, i, mt0Var.i)), Float.valueOf(0.97f), -2330), new y02(fArr2, (byte) 25), 2);
        hodVar.m();
    }

    public static final jw6 u() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Checklist", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(22.0f, 7.0f);
        q6bVar.g(-9.0f);
        q6bVar.o(2.0f);
        q6bVar.g(9.0f);
        q6bVar.n(7.0f);
        q6bVar.c();
        q6bVar.j(22.0f, 15.0f);
        q6bVar.g(-9.0f);
        q6bVar.o(2.0f);
        q6bVar.g(9.0f);
        q6bVar.n(15.0f);
        q6bVar.c();
        q6bVar.j(5.54f, 11.0f);
        q6bVar.h(2.0f, 7.46f);
        q6bVar.i(1.41f, -1.41f);
        q6bVar.i(2.12f, 2.12f);
        q6bVar.i(4.24f, -4.24f);
        bvc.t(q6bVar, 1.41f, 1.41f, 5.54f, 11.0f);
        q6bVar.j(5.54f, 19.0f);
        q6bVar.h(2.0f, 15.46f);
        q6bVar.i(1.41f, -1.41f);
        q6bVar.i(2.12f, 2.12f);
        q6bVar.i(4.24f, -4.24f);
        bvc.t(q6bVar, 1.41f, 1.41f, 5.54f, 19.0f);
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 v() {
        jw6 jw6Var = g;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.DoneAll", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(18.0f, 7.0f, -1.41f, -1.41f);
        q6bVarJ.i(-6.34f, 6.34f);
        bvc.t(q6bVarJ, 1.41f, 1.41f, 18.0f, 7.0f);
        q6bVarJ.j(22.24f, 5.59f);
        q6bVarJ.h(11.66f, 16.17f);
        q6bVarJ.h(7.48f, 12.0f);
        q6bVarJ.i(-1.41f, 1.41f);
        q6bVarJ.h(11.66f, 19.0f);
        tb2.B(q6bVarJ, 12.0f, -12.0f, -1.42f, -1.41f);
        q6bVarJ.j(0.41f, 13.41f);
        q6bVarJ.h(6.0f, 19.0f);
        q6bVarJ.i(1.41f, -1.41f);
        cg5.x(q6bVarJ, 1.83f, 12.0f, 0.41f, 13.41f);
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        g = jw6VarB;
        return jw6VarB;
    }

    public static final long w(hf4 hf4Var) {
        DragEvent dragEvent = hf4Var.a;
        float x = dragEvent.getX();
        float y = dragEvent.getY();
        return (((long) Float.floatToRawIntBits(x)) << 32) | (((long) Float.floatToRawIntBits(y)) & 4294967295L);
    }

    public static final boolean x(mt0 mt0Var) {
        int i = mt0Var.a;
        return ((i >> 16) & 255) > 200 && ((i >> 8) & 255) < 120;
    }

    public static final void y(float f2, int i, hod hodVar) {
        float fV = k2g.V(f2, 0, 6) * 3.0f;
        mt0 mt0Var = hodVar.a;
        int i2 = mt0Var.a;
        int iF0 = dbg.f0(0.55f, i2, -1);
        int iF1 = dbg.f0(0.9f, i2, -1);
        hod.e(hodVar, 50.0f, 93.0f, (0.9f * fV) + 17.0f, 3.4f, -14018744, (0.02f * fV) + 0.2f, null, 64);
        float[] fArr = new float[36];
        float[] fArr2 = new float[2];
        for (int i3 = 0; i3 < 9; i3++) {
            float f3 = i3 / 8.0f;
            A(f2, f3, 6.0f, 0.0f, fArr2);
            int i4 = i3 << 1;
            fArr[i4] = fArr2[0];
            fArr[i4 + 1] = fArr2[1];
            A(f2, f3, -6.0f, 0.0f, fArr2);
            int i5 = (17 - i3) << 1;
            fArr[i5] = fArr2[0];
            fArr[i5 + 1] = fArr2[1];
        }
        hod.g(hodVar, -14015437, 0.92f, null, new y02(fArr, (byte) 24), 4);
        hod.g(hodVar, -3114, 0.85f, null, new z12(f2, fArr2, (byte) 7), 4);
        hod.g(hodVar, iF0, 0.45f, null, new z12(f2, fArr2, (byte) 8), 4);
        hodVar.r();
        hodVar.y(0.0f, fV);
        hodVar.n(k2g.U(f2, 0.25f, 1) * 2.5f, 50.0f, 50.0f);
        hod.g(hodVar, mt0Var.a, 0.35f, null, new x22(f2, (byte) 12), 4);
        hod.g(hodVar, iF0, 0.7f, null, new x22(f2, (byte) 13), 4);
        hod.g(hodVar, iF1, 0.0f, null, new h32((byte) 26), 6);
        hodVar.r();
        hodVar.n((-34.0f) - (k2g.V(f2, 3, 4) * 26.0f), 74.0f, 52.0f);
        hod.g(hodVar, iF0, 0.0f, null, new h32((byte) 27), 6);
        hodVar.m();
        hod.g(hodVar, iF0, 0.0f, hodVar.j(36.0f, 20.0f, 60.0f, 88.0f, Float.valueOf(0.0f), Integer.valueOf(iF1), Float.valueOf(0.45f), Integer.valueOf(iF0), Float.valueOf(0.8f), Integer.valueOf(dbg.B(dbg.f0(0.6f, iF0, i2), 0.85f)), Float.valueOf(1.0f), Integer.valueOf(dbg.B(i2, 0.6f))), new x22(f2, (byte) 14), 2);
        hodVar.d(50.0f, 58.0f, 22.0f, 22.0f, -1, b3.d(f2, 0.15f, 0.55f, 2, 4), hodVar.h(50.0f, 58.0f, 22.0f, 0.8f, -1));
        hod.x(hodVar, -1, 2.2f, 0.6f, null, new h32((byte) 28), 8);
        byte b2 = 13;
        u6e.A(54.0f, 15.0f, 3.2f, f2, i, hodVar);
        u6e.Z(hodVar, 44.0f, 9.5f, 5.6f, i, f2, -14412257, 64);
        u6e.d0(50.0f, 55.0f, 3.8f, f2, i, -14412257, hodVar);
        u6e.c0(hodVar, 46.0f, 24.0f, i, f2);
        hodVar.m();
        for (int i6 = 0; i6 < 2; i6++) {
            hod.g(hodVar, -1, (((k2g.U(f2, i6 * 0.5f, 2) * 0.5f) + 0.5f) * 0.7f) + 0.25f, null, new ss(i6, b2), 4);
        }
    }

    public static final float z(float f2, float f3) {
        return (((float) Math.sin(((f3 * 6.2831855f) * 1.2f) - k2g.L(f2, 0, 6))) * 6.0f) + (86.0f - (62.0f * f3));
    }
}
