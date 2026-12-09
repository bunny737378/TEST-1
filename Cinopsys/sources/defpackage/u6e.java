package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.graphics.DashPathEffect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.StrictMode;
import android.text.TextPaint;
import androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver;
import com.cinopsys.movieshows.R;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u6e {
    public static final gf4 a = new gf4();
    public static final wpc b = new wpc(0, 0, (byte) 7);
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;

    public static final void A(float f2, float f3, float f4, float f5, int i, hod hodVar) {
        hodVar.getClass();
        if (i == 7 || i == 8) {
            return;
        }
        float f6 = (i == 1 || i == 6 || i == 9) ? 0.85f : 0.6f;
        int[] iArr = {-1, 1};
        for (int i2 = 0; i2 < 2; i2++) {
            float f7 = (iArr[i2] * f3) + 50.0f;
            float f8 = f4 * 1.3f;
            hodVar.d(f7, f2, f8, 0.8f * f4, -33123, b3.c(f5, 0.25f, 0.1f, f6, 1), hodVar.h(f7, f2, f8, 1.0f, -33123));
            if (i == 9) {
                for (int i3 = 0; i3 < 3; i3++) {
                    float fB = b3.b(i3 - 1, f4, 0.42f, f7);
                    float f9 = 0.12f * f4;
                    float f10 = 0.35f * f4;
                    hodVar.k(fB - f9, f2 + f10, fB + f9, f2 - f10, f4 * 0.16f, 1.0f, -33123);
                }
            }
        }
    }

    public static final void B(float f2, int i, int i2, hod hodVar) {
        hod.g(hodVar, i, 0.0f, hodVar.j(50.0f, f2 + 26.0f, 50.0f, 104.0f, Float.valueOf(0.0f), Integer.valueOf(i), Float.valueOf(1.0f), Integer.valueOf(i2)), new gf(f2, (byte) 9), 2);
        mt0 mt0Var = hodVar.a;
        hod.q(hodVar, 43.0f, f2 + 14.0f, 14.0f, 16.0f, 5.0f, mt0Var.j, 0.0f, null, 192);
        hod.g(hodVar, dbg.f0(0.25f, mt0Var.j, -14018744), 0.6f, null, new gf(f2, (byte) 10), 4);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x0121  */
    /* JADX WARN: Code duplicated, block: B:51:0x0124  */
    /* JADX WARN: Code duplicated, block: B:52:0x0127  */
    /* JADX WARN: Code duplicated, block: B:54:0x012d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0131  */
    /* JADX WARN: Code duplicated, block: B:58:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:60:0x020f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0257  */
    /* JADX WARN: Code duplicated, block: B:64:0x028a  */
    public static void D(hod hodVar, float f2, int i, float f3, int i2, g22 g22Var, int i3) {
        float f4;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        hod hodVar2 = hodVar;
        int i9 = (i3 & 8) != 0 ? hodVar2.a.h : i2;
        int i10 = 1;
        boolean z = (i3 & 16) != 0;
        boolean z2 = (i3 & 32) != 0;
        boolean z3 = (i3 & 128) == 0;
        gt5 p60Var = (i3 & 256) != 0 ? new p60((byte) 16) : g22Var;
        hodVar2.getClass();
        mt0 mt0Var = hodVar2.a;
        float fH = k2g.H(f3);
        int i11 = 8;
        if (z3) {
            if (i != 7 && i != 8) {
                int[] iArr = {-1, 1};
                int i12 = 0;
                for (int i13 = 2; i12 < i13; i13 = i13) {
                    float f12 = (iArr[i12] * 15.5f) + 50.0f;
                    float f13 = f2 + 10.5f;
                    ht0 ht0VarH = hodVar2.h(f12, f13, 4.6f, 1.0f, -33123);
                    hodVar2 = hodVar;
                    hodVar2.d(f12, f13, 4.6f, 2.9f, -33123, 0.42f, ht0VarH);
                    i12++;
                }
            }
            t0(hodVar, f2 + 3.0f, 10.5f, 4.4f, i, f3, fH, 192);
            p60Var.j(hodVar);
            z(f2 - 4.5f, 10.5f, 6.4f, f3, i, i9, hodVar);
            f4 = 0.8f;
        } else {
            int i14 = 2;
            A(f2 + 11.0f, 15.0f, 3.4f, f3, i, hodVar);
            int i15 = i;
            hod hodVar3 = hodVar;
            float f14 = f2 + 3.0f;
            float fU = 1.0f - (k2g.u(f3) * 0.92f);
            int[] iArr2 = {-1, 1};
            int i16 = 0;
            while (i16 < i14) {
                int i17 = iArr2[i16];
                float f15 = i17;
                float f16 = (11.6f * f15) + 50.0f;
                byte b2 = 3;
                if (i15 == i10 || i15 == 9 || (i15 == i14 && i17 == i10)) {
                    i4 = i16;
                    i5 = i11;
                    i6 = i14;
                    i7 = i10;
                    i8 = i15;
                    f5 = f14;
                    hod.x(hodVar, -14412257, 2.556f, 0.0f, null, new n30(f16, f5, b2), 12);
                    float f17 = f15 * 7.1f;
                    hodVar3 = hodVar;
                    hodVar3.k((f17 * 0.8f) + f16, 0.355f + f5, (f17 * 1.05f) + f16, f5 - 1.775f, 1.5619999f, 1.0f, -14412257);
                } else {
                    i7 = i10;
                    if (i15 != 4) {
                        if (i15 == 5 || i15 == i11) {
                            f6 = 0.62f;
                        } else {
                            f6 = 1.0f;
                        }
                        if (i15 != 3) {
                            f7 = 1.12f;
                        } else if (i15 != 6) {
                            if (i15 != 7) {
                                f8 = 1.0f;
                            } else {
                                f7 = 0.94f;
                            }
                            float f18 = 0.22f * fH * 7.1f;
                            hodVar3.r();
                            hodVar3.s(1.0f, fU * f6, f16, (6.0350003f * f8) + f14);
                            f9 = f14;
                            i4 = i16;
                            i5 = 8;
                            i6 = 2;
                            i8 = i;
                            hod.e(hodVar3, f16, f9, 5.68f * f8, 7.1f * f8, -1, 0.0f, null, 96);
                            int iF0 = dbg.f0(0.55f, P(mt0Var), -14018744);
                            int iP = P(mt0Var);
                            int iF1 = dbg.f0(0.55f, P(mt0Var), -2074);
                            f10 = f16 + f18;
                            float f19 = f9 - 7.1f;
                            float f20 = f9 + 7.1f;
                            Float fValueOf = Float.valueOf(0.0f);
                            Integer numValueOf = Integer.valueOf(iF0);
                            Float fValueOf2 = Float.valueOf(0.55f);
                            Integer numValueOf2 = Integer.valueOf(iP);
                            Float fValueOf3 = Float.valueOf(1.0f);
                            Integer numValueOf3 = Integer.valueOf(iF1);
                            Number[] numberArr = new Number[6];
                            numberArr[0] = fValueOf;
                            numberArr[i7] = numValueOf;
                            numberArr[2] = fValueOf2;
                            numberArr[3] = numValueOf2;
                            numberArr[4] = fValueOf3;
                            numberArr[5] = numValueOf3;
                            hod.e(hodVar, f10, 0.56799996f + f9, 4.828f * f8, 6.39f * f8, iP, 0.0f, hodVar.j(f16, f19, f16, f20, numberArr), 32);
                            f11 = 0.852f + f9;
                            if (i8 == 7) {
                                hod.e(hodVar, f10, f11, 1.5619999f, 2.13f, dbg.f0(0.8f, P(mt0Var), -14018744), 0.0f, null, 96);
                            } else {
                                hod.e(hodVar, f10, f11, 2.414f * f8, 3.266f * f8, dbg.f0(0.82f, P(mt0Var), -14018744), 0.0f, null, 96);
                            }
                            float f21 = f8;
                            hod.x(hodVar, iF1, 0.71f, 0.7f, null, new it0(f16, f18, f9, f21, (byte) 1), 8);
                            if (i8 == 6) {
                                float fD = b3.d(f3, 0.25f, 0.85f, 3, 4);
                                hod.v(hodVar, f10 - 0.852f, f9 - 0.355f, 3.55f * fD, -1, 0.0f, null, 240);
                                hodVar.t(2.2719998f + f10, f9 + 3.55f, 1.42f * fD, 1.0f, -1);
                            } else {
                                hod.b(hodVar, f10 - 2.13f, f9 - 2.2719998f, 1.917f, -1, 0.0f, null, 48);
                                hod.b(hodVar, 1.846f + f10, 2.9819999f + f9, 0.852f, -1, 0.9f, null, 32);
                            }
                            hod.g(hodVar, -14412257, 0.0f, null, new o30(f16, i17, f9, f21, (byte) 3), 6);
                            f5 = f9;
                            hodVar3 = hodVar;
                            hod.x(hodVar3, -14412257, 0.71f, 0.55f, null, new o30(f16, i17, f9, f21, (byte) 4), 8);
                            hodVar.m();
                        } else {
                            f7 = 1.08f;
                        }
                        f8 = f7;
                        float f110 = 0.22f * fH * 7.1f;
                        hodVar3.r();
                        hodVar3.s(1.0f, fU * f6, f16, (6.0350003f * f8) + f14);
                        f9 = f14;
                        i4 = i16;
                        i5 = 8;
                        i6 = 2;
                        i8 = i;
                        hod.e(hodVar3, f16, f9, 5.68f * f8, 7.1f * f8, -1, 0.0f, null, 96);
                        int iF2 = dbg.f0(0.55f, P(mt0Var), -14018744);
                        int iP2 = P(mt0Var);
                        int iF3 = dbg.f0(0.55f, P(mt0Var), -2074);
                        f10 = f16 + f110;
                        float f111 = f9 - 7.1f;
                        float f22 = f9 + 7.1f;
                        Float fValueOf4 = Float.valueOf(0.0f);
                        Integer numValueOf4 = Integer.valueOf(iF2);
                        Float fValueOf5 = Float.valueOf(0.55f);
                        Integer numValueOf5 = Integer.valueOf(iP2);
                        Float fValueOf6 = Float.valueOf(1.0f);
                        Integer numValueOf6 = Integer.valueOf(iF3);
                        Number[] numberArr2 = new Number[6];
                        numberArr2[0] = fValueOf4;
                        numberArr2[i7] = numValueOf4;
                        numberArr2[2] = fValueOf5;
                        numberArr2[3] = numValueOf5;
                        numberArr2[4] = fValueOf6;
                        numberArr2[5] = numValueOf6;
                        hod.e(hodVar, f10, 0.56799996f + f9, 4.828f * f8, 6.39f * f8, iP2, 0.0f, hodVar.j(f16, f111, f16, f22, numberArr2), 32);
                        f11 = 0.852f + f9;
                        if (i8 == 7) {
                            hod.e(hodVar, f10, f11, 1.5619999f, 2.13f, dbg.f0(0.8f, P(mt0Var), -14018744), 0.0f, null, 96);
                        } else {
                            hod.e(hodVar, f10, f11, 2.414f * f8, 3.266f * f8, dbg.f0(0.82f, P(mt0Var), -14018744), 0.0f, null, 96);
                        }
                        float f23 = f8;
                        hod.x(hodVar, iF3, 0.71f, 0.7f, null, new it0(f16, f110, f9, f23, (byte) 1), 8);
                        if (i8 == 6) {
                            float fD2 = b3.d(f3, 0.25f, 0.85f, 3, 4);
                            hod.v(hodVar, f10 - 0.852f, f9 - 0.355f, 3.55f * fD2, -1, 0.0f, null, 240);
                            hodVar.t(2.2719998f + f10, f9 + 3.55f, 1.42f * fD2, 1.0f, -1);
                        } else {
                            hod.b(hodVar, f10 - 2.13f, f9 - 2.2719998f, 1.917f, -1, 0.0f, null, 48);
                            hod.b(hodVar, 1.846f + f10, 2.9819999f + f9, 0.852f, -1, 0.9f, null, 32);
                        }
                        hod.g(hodVar, -14412257, 0.0f, null, new o30(f16, i17, f9, f23, (byte) 3), 6);
                        f5 = f9;
                        hodVar3 = hodVar;
                        hod.x(hodVar3, -14412257, 0.71f, 0.55f, null, new o30(f16, i17, f9, f23, (byte) 4), 8);
                        hodVar.m();
                    } else {
                        f6 = 0.42f;
                    }
                    if (i15 != 3) {
                        f7 = 1.12f;
                    } else if (i15 != 6) {
                        if (i15 != 7) {
                            f8 = 1.0f;
                        } else {
                            f7 = 0.94f;
                        }
                        float f112 = 0.22f * fH * 7.1f;
                        hodVar3.r();
                        hodVar3.s(1.0f, fU * f6, f16, (6.0350003f * f8) + f14);
                        f9 = f14;
                        i4 = i16;
                        i5 = 8;
                        i6 = 2;
                        i8 = i;
                        hod.e(hodVar3, f16, f9, 5.68f * f8, 7.1f * f8, -1, 0.0f, null, 96);
                        int iF4 = dbg.f0(0.55f, P(mt0Var), -14018744);
                        int iP3 = P(mt0Var);
                        int iF5 = dbg.f0(0.55f, P(mt0Var), -2074);
                        f10 = f16 + f112;
                        float f113 = f9 - 7.1f;
                        float f24 = f9 + 7.1f;
                        Float fValueOf7 = Float.valueOf(0.0f);
                        Integer numValueOf7 = Integer.valueOf(iF4);
                        Float fValueOf8 = Float.valueOf(0.55f);
                        Integer numValueOf8 = Integer.valueOf(iP3);
                        Float fValueOf9 = Float.valueOf(1.0f);
                        Integer numValueOf9 = Integer.valueOf(iF5);
                        Number[] numberArr3 = new Number[6];
                        numberArr3[0] = fValueOf7;
                        numberArr3[i7] = numValueOf7;
                        numberArr3[2] = fValueOf8;
                        numberArr3[3] = numValueOf8;
                        numberArr3[4] = fValueOf9;
                        numberArr3[5] = numValueOf9;
                        hod.e(hodVar, f10, 0.56799996f + f9, 4.828f * f8, 6.39f * f8, iP3, 0.0f, hodVar.j(f16, f113, f16, f24, numberArr3), 32);
                        f11 = 0.852f + f9;
                        if (i8 == 7) {
                            hod.e(hodVar, f10, f11, 1.5619999f, 2.13f, dbg.f0(0.8f, P(mt0Var), -14018744), 0.0f, null, 96);
                        } else {
                            hod.e(hodVar, f10, f11, 2.414f * f8, 3.266f * f8, dbg.f0(0.82f, P(mt0Var), -14018744), 0.0f, null, 96);
                        }
                        float f25 = f8;
                        hod.x(hodVar, iF5, 0.71f, 0.7f, null, new it0(f16, f112, f9, f25, (byte) 1), 8);
                        if (i8 == 6) {
                            float fD3 = b3.d(f3, 0.25f, 0.85f, 3, 4);
                            hod.v(hodVar, f10 - 0.852f, f9 - 0.355f, 3.55f * fD3, -1, 0.0f, null, 240);
                            hodVar.t(2.2719998f + f10, f9 + 3.55f, 1.42f * fD3, 1.0f, -1);
                        } else {
                            hod.b(hodVar, f10 - 2.13f, f9 - 2.2719998f, 1.917f, -1, 0.0f, null, 48);
                            hod.b(hodVar, 1.846f + f10, 2.9819999f + f9, 0.852f, -1, 0.9f, null, 32);
                        }
                        hod.g(hodVar, -14412257, 0.0f, null, new o30(f16, i17, f9, f25, (byte) 3), 6);
                        f5 = f9;
                        hodVar3 = hodVar;
                        hod.x(hodVar3, -14412257, 0.71f, 0.55f, null, new o30(f16, i17, f9, f25, (byte) 4), 8);
                        hodVar.m();
                    } else {
                        f7 = 1.08f;
                    }
                    f8 = f7;
                    float f114 = 0.22f * fH * 7.1f;
                    hodVar3.r();
                    hodVar3.s(1.0f, fU * f6, f16, (6.0350003f * f8) + f14);
                    f9 = f14;
                    i4 = i16;
                    i5 = 8;
                    i6 = 2;
                    i8 = i;
                    hod.e(hodVar3, f16, f9, 5.68f * f8, 7.1f * f8, -1, 0.0f, null, 96);
                    int iF6 = dbg.f0(0.55f, P(mt0Var), -14018744);
                    int iP4 = P(mt0Var);
                    int iF7 = dbg.f0(0.55f, P(mt0Var), -2074);
                    f10 = f16 + f114;
                    float f115 = f9 - 7.1f;
                    float f26 = f9 + 7.1f;
                    Float fValueOf10 = Float.valueOf(0.0f);
                    Integer numValueOf10 = Integer.valueOf(iF6);
                    Float fValueOf11 = Float.valueOf(0.55f);
                    Integer numValueOf11 = Integer.valueOf(iP4);
                    Float fValueOf12 = Float.valueOf(1.0f);
                    Integer numValueOf12 = Integer.valueOf(iF7);
                    Number[] numberArr4 = new Number[6];
                    numberArr4[0] = fValueOf10;
                    numberArr4[i7] = numValueOf10;
                    numberArr4[2] = fValueOf11;
                    numberArr4[3] = numValueOf11;
                    numberArr4[4] = fValueOf12;
                    numberArr4[5] = numValueOf12;
                    hod.e(hodVar, f10, 0.56799996f + f9, 4.828f * f8, 6.39f * f8, iP4, 0.0f, hodVar.j(f16, f115, f16, f26, numberArr4), 32);
                    f11 = 0.852f + f9;
                    if (i8 == 7) {
                        hod.e(hodVar, f10, f11, 1.5619999f, 2.13f, dbg.f0(0.8f, P(mt0Var), -14018744), 0.0f, null, 96);
                    } else {
                        hod.e(hodVar, f10, f11, 2.414f * f8, 3.266f * f8, dbg.f0(0.82f, P(mt0Var), -14018744), 0.0f, null, 96);
                    }
                    float f27 = f8;
                    hod.x(hodVar, iF7, 0.71f, 0.7f, null, new it0(f16, f114, f9, f27, (byte) 1), 8);
                    if (i8 == 6) {
                        float fD4 = b3.d(f3, 0.25f, 0.85f, 3, 4);
                        hod.v(hodVar, f10 - 0.852f, f9 - 0.355f, 3.55f * fD4, -1, 0.0f, null, 240);
                        hodVar.t(2.2719998f + f10, f9 + 3.55f, 1.42f * fD4, 1.0f, -1);
                    } else {
                        hod.b(hodVar, f10 - 2.13f, f9 - 2.2719998f, 1.917f, -1, 0.0f, null, 48);
                        hod.b(hodVar, 1.846f + f10, 2.9819999f + f9, 0.852f, -1, 0.9f, null, 32);
                    }
                    hod.g(hodVar, -14412257, 0.0f, null, new o30(f16, i17, f9, f27, (byte) 3), 6);
                    f5 = f9;
                    hodVar3 = hodVar;
                    hod.x(hodVar3, -14412257, 0.71f, 0.55f, null, new o30(f16, i17, f9, f27, (byte) 4), 8);
                    hodVar.m();
                }
                i16 = i4 + 1;
                f14 = f5;
                i15 = i8;
                i10 = i7;
                i11 = i5;
                i14 = i6;
            }
            f4 = 0.8f;
            p60Var.j(hodVar3);
            z(f2 - 7.8f, 11.6f, 5.6f, f3, i15, i9, hodVar);
        }
        if (z) {
            float f28 = 0.6f * fH;
            hodVar.k(50.6f + f28, f2 + 10.0f, 49.6f + f28, f2 + 11.2f, 1.3f, 0.9f, mt0Var.j);
        }
        if (z2) {
            d0((fH * f4) + 50.0f, f2 + 15.0f, 3.9f, f3, i, -14412257, hodVar);
        }
    }

    public static final void E(hod hodVar, float f2) {
        hod hodVar2 = hodVar;
        hodVar2.getClass();
        mt0 mt0Var = hodVar2.a;
        int[] iArr = {-1, 1};
        int i = 0;
        while (true) {
            int i2 = mt0Var.b;
            if (i >= 2) {
                float f3 = f2 - 20.0f;
                float f4 = f2 - 2.0f;
                float f5 = f2 + 13.0f;
                float f6 = f2 + 23.0f;
                hod.a(hodVar2, new float[]{50.0f, f2 - 27.0f, 72.0f, f3, 77.0f, f4, 73.0f, f5, 61.0f, f6, 50.0f, f2 + 25.5f, 39.0f, f6, 27.0f, f5, 23.0f, f4, 28.0f, f3}, i2, 0.0f, hodVar2.l(41.0f, f2 - 9.0f, 44.0f, Float.valueOf(0.0f), Integer.valueOf(mt0Var.k), Float.valueOf(0.45f), Integer.valueOf(mt0Var.b), Float.valueOf(1.0f), Integer.valueOf(mt0Var.j)), 20);
                return;
            }
            float f7 = iArr[i];
            hod.e(hodVar2, (25.5f * f7) + 50.0f, f2 + 4.0f, 4.4f, 6.0f, i2, 0.0f, null, 96);
            hodVar2 = hodVar;
            hod.e(hodVar2, (f7 * 25.9f) + 50.0f, f2 + 4.4f, 2.1f, 3.2f, mt0Var.j, 0.6f, null, 64);
            i++;
        }
    }

    public static float F(float f2) {
        return zsk.t(f2, 0.0f, 1.0f);
    }

    public static boolean H(Object[] objArr, a85 a85Var) {
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            if (dtk.i(objArr[i], a85Var)) {
                if (i >= 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final Uri I(xgi xgiVar, int i, ue ueVar, String str) {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("glance-action");
        builder.path(ueVar.name());
        builder.appendQueryParameter("appWidgetId", String.valueOf(xgiVar.b));
        builder.appendQueryParameter("viewId", String.valueOf(i));
        builder.appendQueryParameter("viewSize", ff4.c(xgiVar.j));
        builder.appendQueryParameter("extraData", str);
        if (xgiVar.f) {
            builder.appendQueryParameter("lazyCollection", String.valueOf(xgiVar.k));
            builder.appendQueryParameter("lazeViewItem", String.valueOf(-1));
        }
        return builder.build();
    }

    public static final agi K(vbd vbdVar, b40 b40Var) {
        vbdVar.getClass();
        int length = b40Var.t.length();
        int length2 = b40Var.t.length();
        int iMin = Math.min(length, 100);
        for (int i = 0; i < iMin; i++) {
            r0(i, length2, i);
        }
        r0(length, length2, length);
        int iMin2 = Math.min(length2, 100);
        for (int i2 = 0; i2 < iMin2; i2++) {
            s0(i2, length, i2);
        }
        s0(length2, length, length2);
        return new agi(b40Var, new wpc(b40Var.t.length(), b40Var.t.length(), (byte) 7));
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0016  */
    public static final String L(Context context, String str) {
        Object qlVar;
        String lowerCase;
        yk4 yk4Var = yk4.MINUTES;
        vl vlVar = vl.a;
        ul ulVar = ul.a;
        ll llVar = ll.a;
        context.getClass();
        if (str != null) {
            gu3 gu3Var = gu3.a;
            o37 o37VarE = gu3.E(str);
            if (o37VarE == null) {
                qlVar = null;
            } else {
                vah vahVarJ = gu3.J();
                ea8 ea8VarA = rn3.b0(o37VarE, vahVarJ).a();
                o37 o37VarE2 = q37.a.e();
                ea8 ea8VarA2 = rn3.b0(o37VarE2, vahVarJ).a();
                int i = 0;
                int i2 = 1;
                int i3 = 3;
                ea8 ea8VarC = ia8.c(ea8VarA2, new zq3(i, i, i2, i3));
                ea8 ea8VarA3 = tl8.A(ea8VarA2, new zq3(i, i, i2, i3));
                int year = ea8VarA2.q.getYear();
                if (ea8VarA.equals(ea8VarA2)) {
                    if (o37VarE.compareTo(o37VarE2) > 0) {
                        long jI = uk4.i(o37VarE.c(o37VarE2), yk4Var);
                        if (0 > jI || jI >= 60) {
                            if (gu3.c) {
                                lowerCase = gu3.j(o37VarE, "HH:mm");
                            } else {
                                lowerCase = gu3.j(o37VarE, "h:mm a").toLowerCase(Locale.ROOT);
                                lowerCase.getClass();
                            }
                            qlVar = new tl(lowerCase);
                        } else {
                            qlVar = new sl((int) jI);
                        }
                    } else {
                        long jI2 = uk4.i(o37VarE2.c(o37VarE), yk4Var);
                        long jI3 = uk4.i(o37VarE2.c(o37VarE), yk4.HOURS);
                        if (jI2 < 60) {
                            qlVar = new ol((int) jI2);
                        } else {
                            qlVar = jI3 == 1 ? llVar : new nl((int) jI3);
                        }
                    }
                } else if (ea8VarA.equals(ea8VarC)) {
                    qlVar = ulVar;
                } else if (ea8VarA.equals(ea8VarA3)) {
                    qlVar = vlVar;
                } else {
                    long jA = ia8.a(ea8VarA2, ea8VarA);
                    if (jA < 0) {
                        long j = -jA;
                        if (j <= 7) {
                            qlVar = new ml((int) j);
                        } else {
                            qlVar = ea8VarA.q.getYear() == year ? new pl(gu3.h(ea8VarA, gu3.H())) : new pl(gu3.h(ea8VarA, gu3.v()));
                        }
                    } else if (jA <= 7) {
                        qlVar = new rl((int) jA);
                    } else {
                        qlVar = ea8VarA.q.getYear() == year ? new ql(gu3.h(ea8VarA, gu3.H())) : new ql(gu3.h(ea8VarA, gu3.v()));
                    }
                }
            }
        } else {
            qlVar = null;
        }
        if (qlVar == null) {
            return null;
        }
        if (qlVar instanceof sl) {
            return context.getString(R.string.air_in_minutes, Integer.valueOf(((sl) qlVar).a));
        }
        if (qlVar instanceof tl) {
            return context.getString(R.string.air_today_at, ((tl) qlVar).a);
        }
        if (qlVar instanceof ol) {
            return context.getString(R.string.aired_minutes_ago, Integer.valueOf(((ol) qlVar).a));
        }
        if (qlVar.equals(llVar)) {
            return context.getString(R.string.aired_1_hour_ago);
        }
        if (qlVar instanceof nl) {
            return context.getString(R.string.aired_hours_ago, Integer.valueOf(((nl) qlVar).a));
        }
        if (qlVar.equals(ulVar)) {
            return context.getString(R.string.air_tomorrow);
        }
        if (qlVar.equals(vlVar)) {
            return context.getString(R.string.aired_yesterday);
        }
        if (qlVar instanceof ml) {
            return context.getString(R.string.aired_days_ago, Integer.valueOf(((ml) qlVar).a));
        }
        if (qlVar instanceof pl) {
            return context.getString(R.string.aired_on_date, ((pl) qlVar).a);
        }
        if (qlVar instanceof rl) {
            return context.getString(R.string.air_in_days, Integer.valueOf(((rl) qlVar).a));
        }
        if (qlVar instanceof ql) {
            return context.getString(R.string.airs_on_date, ((ql) qlVar).a);
        }
        qp3.c();
        return null;
    }

    public static final jw6 M() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.ArrowOutward", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarJ = b3.j(6.0f, 6.0f, 0.0f, 2.0f);
        q6bVarJ.i(8.59f, 0.0f);
        q6bVarJ.i(-9.59f, 9.59f);
        q6bVarJ.i(1.41f, 1.41f);
        q6bVarJ.i(9.59f, -9.59f);
        q6bVarJ.i(0.0f, 8.59f);
        tb2.B(q6bVarJ, 2.0f, 0.0f, 0.0f, -12.0f);
        iw6.a(iw6Var, q6bVarJ.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static final Intent N(mc mcVar, xgi xgiVar, int i, p60 p60Var) {
        if (mcVar instanceof s4g) {
            s4g s4gVar = (s4g) mcVar;
            Intent intentR = R(s4gVar, s4gVar.b);
            if (intentR.getData() == null) {
                intentR.setData(I(xgiVar, i, ue.t, String.valueOf(intentR.getFlags())));
            }
            return intentR;
        }
        if (mcVar instanceof mid) {
            int i2 = ActionCallbackBroadcastReceiver.a;
            mid midVar = (mid) mcVar;
            return y(h8e.u(xgiVar, midVar.a, midVar.b), xgiVar, i);
        }
        if (!(mcVar instanceof rf7)) {
            qp3.i("Cannot create fill-in Intent for action type: ", mcVar);
            return null;
        }
        ComponentName componentName = xgiVar.n;
        if (componentName != null) {
            return y(new Intent().setComponent(componentName).setAction("ACTION_TRIGGER_LAMBDA").putExtra("EXTRA_ACTION_KEY", (String) null).putExtra("EXTRA_APPWIDGET_ID", xgiVar.b), xgiVar, i);
        }
        ds.i("In order to use LambdaAction, actionBroadcastReceiver must be provided");
        return null;
    }

    public static r4 O() {
        r4 r4Var = r4.e;
        if (r4Var != null) {
            return r4Var;
        }
        r4 r4Var2 = new r4((byte) 0);
        r4.e = r4Var2;
        return r4Var2;
    }

    public static final int P(mt0 mt0Var) {
        mt0Var.getClass();
        int i = mt0Var.a;
        if (dbg.e0(i) > 0.72f) {
            return -10519041;
        }
        if (dbg.e0(i) < 0.12f) {
            return -9807688;
        }
        return i;
    }

    public static final PendingIntent Q(mc mcVar, xgi xgiVar, int i, p60 p60Var) {
        Context context = xgiVar.a;
        boolean z = mcVar instanceof s4g;
        ue ueVar = ue.t;
        if (z) {
            s4g s4gVar = (s4g) mcVar;
            Intent intentR = R(s4gVar, s4gVar.b);
            if (intentR.getData() == null) {
                intentR.setData(I(xgiVar, i, ueVar, String.valueOf(intentR.getFlags())));
            }
            return PendingIntent.getActivity(context, 0, intentR, 201326592, null);
        }
        if (mcVar instanceof mid) {
            int i2 = ActionCallbackBroadcastReceiver.a;
            mid midVar = (mid) mcVar;
            Intent intentU = h8e.u(xgiVar, midVar.a, midVar.b);
            intentU.setData(I(xgiVar, i, ueVar, ""));
            return PendingIntent.getBroadcast(context, 0, intentU, 201326592);
        }
        if (!(mcVar instanceof rf7)) {
            qp3.i("Cannot create PendingIntent for action type: ", mcVar);
            return null;
        }
        ComponentName componentName = xgiVar.n;
        if (componentName == null) {
            ds.i("In order to use LambdaAction, actionBroadcastReceiver must be provided");
            return null;
        }
        Intent intentPutExtra = new Intent().setComponent(componentName).setAction("ACTION_TRIGGER_LAMBDA").putExtra("EXTRA_ACTION_KEY", (String) null).putExtra("EXTRA_APPWIDGET_ID", xgiVar.b);
        intentPutExtra.setData(I(xgiVar, i, ueVar, null));
        return PendingIntent.getBroadcast(context, 0, intentPutExtra, 201326592);
    }

    public static final Intent R(s4g s4gVar, v2a v2aVar) {
        if (!(s4gVar instanceof s4g)) {
            qp3.i("Action type not defined in app widget package: ", s4gVar);
            return null;
        }
        Intent intent = s4gVar.a;
        Map mapUnmodifiableMap = Collections.unmodifiableMap(v2aVar.a);
        ArrayList arrayList = new ArrayList(mapUnmodifiableMap.size());
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            ne neVar = (ne) entry.getKey();
            arrayList.add(new k3b(neVar.a, entry.getValue()));
        }
        k3b[] k3bVarArr = (k3b[]) arrayList.toArray(new k3b[0]);
        intent.putExtras(jn4.v((k3b[]) Arrays.copyOf(k3bVarArr, k3bVarArr.length)));
        return intent;
    }

    public static final long T(ep1 ep1Var, byte b2, long j, long j2) {
        p5e p5eVar;
        ep1Var.getClass();
        long jMin = Math.min(j2, ep1Var.u);
        qgl.s(ep1Var.u, j, jMin);
        long j3 = -1;
        if (j == jMin || (p5eVar = ep1Var.q) == null) {
            return -1L;
        }
        long jB = ep1Var.u;
        if (jB - j < j) {
            p5e p5eVar2 = ep1Var.t;
            while (p5eVar2 != null && jB > j) {
                jB -= (long) (p5eVar2.c - p5eVar2.b);
                if (jB <= j) {
                    break;
                }
                p5eVar2 = p5eVar2.g;
            }
            if (jB == -1) {
                return -1L;
            }
            while (jMin > jB) {
                p5eVar2.getClass();
                long j4 = j3;
                int iS = tl8.s(p5eVar2, b2, (int) Math.max(j - jB, 0L), (int) Math.min(p5eVar2.b(), jMin - jB));
                if (iS != -1) {
                    return jB + ((long) iS);
                }
                jB += (long) p5eVar2.b();
                p5eVar2 = p5eVar2.f;
                if (p5eVar2 == null || jB >= jMin) {
                    return j4;
                }
                j3 = j4;
            }
        } else {
            long jB2 = 0;
            while (p5eVar != null) {
                long j5 = ((long) (p5eVar.c - p5eVar.b)) + jB2;
                if (j5 > j) {
                    break;
                }
                p5eVar = p5eVar.f;
                jB2 = j5;
            }
            if (jB2 == -1) {
                return -1L;
            }
            while (jMin > jB2) {
                p5eVar.getClass();
                int iS2 = tl8.s(p5eVar, b2, (int) Math.max(j - jB2, 0L), (int) Math.min(p5eVar.b(), jMin - jB2));
                if (iS2 != -1) {
                    return jB2 + ((long) iS2);
                }
                jB2 += (long) p5eVar.b();
                p5eVar = p5eVar.f;
                if (p5eVar == null || jB2 >= jMin) {
                    return -1L;
                }
            }
        }
        ds.r("Check failed.");
        return 0L;
    }

    public static final void W(Activity activity, Intent intent) {
        Parcelable parcelableExtra = intent.getParcelableExtra("ACTION_INTENT");
        if (parcelableExtra == null) {
            ds.i("List adapter activity trampoline invoked without specifying target intent.");
            return;
        }
        Intent intent2 = (Intent) parcelableExtra;
        if (intent.hasExtra("android.widget.extra.CHECKED")) {
            intent2.putExtra("android.widget.extra.CHECKED", intent.getBooleanExtra("android.widget.extra.CHECKED", false));
        }
        String stringExtra = intent.getStringExtra("ACTION_TYPE");
        if (stringExtra == null) {
            ds.i("List adapter activity trampoline invoked without trampoline type");
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("ACTIVITY_OPTIONS");
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(Build.VERSION.SDK_INT >= 31 ? zt.v(new StrictMode.VmPolicy.Builder(vmPolicy)).build() : new StrictMode.VmPolicy.Builder().build());
        int iOrdinal = ue.valueOf(stringExtra).ordinal();
        if (iOrdinal == 0) {
            activity.startActivity(intent2, bundleExtra);
        } else if (iOrdinal == 1) {
            activity.sendBroadcast(intent2);
        } else if (iOrdinal == 2) {
            activity.startService(intent2);
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                qp3.c();
                return;
            }
            activity.sendBroadcast(intent2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            bs.T(activity, intent2);
        } else {
            activity.startService(intent2);
        }
        StrictMode.setVmPolicy(vmPolicy);
        activity.finish();
    }

    public static jb1 X(float f2, float f3, float f4, float f5, boolean z) {
        float f6 = f3 - f4;
        float f7 = f6 - 32.0f;
        float fMin = Math.min(232.0f, (float) Math.floor((0.62f * f2) + 0.5f));
        if (fMin + 18.0f + f5 > f7) {
            fMin = Math.max(140.0f, (f7 - 18.0f) - f5);
        }
        float f8 = fMin;
        float f9 = f8 + 18.0f + f5;
        boolean z2 = f9 <= f7 + 1.0f;
        float fMax = Math.max(20.0f, (f6 - f9) / 2.0f);
        float fMax2 = Math.max(52.0f, Math.min(236.0f, f6 - 240.0f));
        float f10 = fMax2 - 8.0f;
        float f11 = f10 - 60.0f;
        float fMin2 = f11 < 36.0f ? 0.0f : Math.min(f11, 168.0f);
        return new jb1(f2, f3, f8, (f8 / 2.0f) + fMax, fMax + f8 + 18.0f, f6, fMax2, f10 - (fMin2 / 2.0f), Math.min(fMin2, f8) / f8, z && !z2);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0097  */
    /* JADX WARN: Code duplicated, block: B:37:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:39:0x014e  */
    /* JADX WARN: Code duplicated, block: B:40:0x0179  */
    public static final void Y(hod hodVar, float f2, float f3, float f4, int i, float f5, float f6, int i2) {
        int i3;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        int i4;
        float f12;
        float f13;
        Float fValueOf = Float.valueOf(0.0f);
        float f14 = 1.0f;
        Float fValueOf2 = Float.valueOf(1.0f);
        float fU = 1.0f - (k2g.u(f5) * 0.92f);
        int i5 = 1;
        boolean z = i2 != -14412257;
        int[] iArr = {-1, 1};
        int i6 = 0;
        while (i6 < 2) {
            int i7 = iArr[i6];
            float f15 = (i7 * f3) + 50.0f;
            if (i == i5 || i == 9 || (i == 2 && i7 == i5)) {
                i6 = i6;
                i3 = i5;
                hod.x(hodVar, i2, f4 * 0.42f, 0.0f, null, new p30(f15, f4, f2, (byte) 11), 12);
            } else {
                if (i != 4) {
                    f7 = (i == 5 || i == 8) ? 0.6f : f14;
                } else {
                    f7 = 0.4f;
                }
                float f16 = f7;
                if (i != 3) {
                    if (i != 6) {
                        f9 = i != 7 ? f14 : 0.8f;
                    } else {
                        f8 = 1.12f;
                    }
                    f10 = f6 * f4 * 0.18f;
                    hodVar.r();
                    f11 = f4 * f9;
                    hodVar.s(f14, fU * f16, f15, f2 - (f11 * 0.9f));
                    if (z) {
                        i3 = 1;
                        i4 = 3;
                        hod.e(hodVar, f15, f2, 0.82f * f4 * f9, f11, -3114, 0.0f, null, 96);
                        hod.e(hodVar, f15 + f10, (0.15f * f4) + f2, 0.5f * f4 * f9, 0.66f * f4 * f9, -14412257, 0.0f, hodVar.j(f15, f2 - f4, f15, f2 + f4, fValueOf, -14412257, fValueOf2, -11912594), 32);
                        f13 = f2;
                        f12 = f15;
                    } else {
                        i4 = 3;
                        i3 = 1;
                        f12 = f15;
                        hod.e(hodVar, f15 + f10, f2, f4 * 0.8f * f9, f11, -14412257, 0.0f, hodVar.j(f15, f2 - f4, f15, f2 + f4, fValueOf, -14412257, Float.valueOf(0.7f), -14412257, fValueOf2, -10859898), 32);
                        f13 = f2;
                    }
                    if (i == 6) {
                        hod.v(hodVar, f12 + f10, f13 - (0.05f * f4), ((k2g.V(f5, i4, 4) * 0.2f) + 0.9f) * 0.48f * f4, -1, 0.0f, null, 240);
                    } else {
                        float f17 = f12 + f10;
                        hod.b(hodVar, f17 - (0.28f * f4), f13 - (0.35f * f4), f4 * 0.3f, -1, 0.0f, null, 48);
                        hod.b(hodVar, (0.25f * f4) + f17, (0.38f * f4) + f13, f4 * 0.13f, -1, 0.85f, null, 32);
                    }
                    hodVar.m();
                } else {
                    f8 = 1.2f;
                }
                f9 = f8;
                f10 = f6 * f4 * 0.18f;
                hodVar.r();
                f11 = f4 * f9;
                hodVar.s(f14, fU * f16, f15, f2 - (f11 * 0.9f));
                if (z) {
                    i3 = 1;
                    i4 = 3;
                    hod.e(hodVar, f15, f2, 0.82f * f4 * f9, f11, -3114, 0.0f, null, 96);
                    hod.e(hodVar, f15 + f10, (0.15f * f4) + f2, 0.5f * f4 * f9, 0.66f * f4 * f9, -14412257, 0.0f, hodVar.j(f15, f2 - f4, f15, f2 + f4, fValueOf, -14412257, fValueOf2, -11912594), 32);
                    f13 = f2;
                    f12 = f15;
                } else {
                    i4 = 3;
                    i3 = 1;
                    f12 = f15;
                    hod.e(hodVar, f15 + f10, f2, f4 * 0.8f * f9, f11, -14412257, 0.0f, hodVar.j(f15, f2 - f4, f15, f2 + f4, fValueOf, -14412257, Float.valueOf(0.7f), -14412257, fValueOf2, -10859898), 32);
                    f13 = f2;
                }
                if (i == 6) {
                    hod.v(hodVar, f12 + f10, f13 - (0.05f * f4), ((k2g.V(f5, i4, 4) * 0.2f) + 0.9f) * 0.48f * f4, -1, 0.0f, null, 240);
                } else {
                    float f18 = f12 + f10;
                    hod.b(hodVar, f18 - (0.28f * f4), f13 - (0.35f * f4), f4 * 0.3f, -1, 0.0f, null, 48);
                    hod.b(hodVar, (0.25f * f4) + f18, (0.38f * f4) + f13, f4 * 0.13f, -1, 0.85f, null, 32);
                }
                hodVar.m();
            }
            i6++;
            i5 = i3;
            f14 = 1.0f;
        }
    }

    public static void Z(hod hodVar, float f2, float f3, float f4, int i, float f5, int i2, int i3) {
        Y(hodVar, f2, f3, f4, i, f5, k2g.H(f5), (i3 & 128) != 0 ? hodVar.a.l : i2);
    }

    public static final void a(wv0 wv0Var, String str, et5 et5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-1274879762);
        int i2 = (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | i | (uu5Var.g(str) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            int i3 = i2 >> 3;
            p(str, et5Var, ttf.f(pr9.q, 1.0f), new wl2(c6e.T(new ykg(wv0Var))), -4294967296L, uu5Var, (i3 & 14) | 24960 | (i3 & 112), 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(wv0Var, str, et5Var, i, (byte) 13);
        }
    }

    public static final void a0(float f2, float f3, float f4, int i, int i2, hod hodVar) {
        A((0.32f * f3) + f2, f3 * 0.82f, f3 * 0.17f, f4, i, hodVar);
        Z(hodVar, f2 - (0.12f * f3), f3 * 0.42f, f3 * 0.2f, i, f4, i2, 64);
        d0(50.0f, (0.26f * f3) + f2, f3 * 0.24f, f4, i, i2, hodVar);
        c0(hodVar, f2, f3, i, f4);
    }

    public static final void b(cqc cqcVar, boolean z, et5 et5Var, et5 et5Var2, nb1 nb1Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        String strC;
        boolean z2;
        et5 et5Var3;
        cqcVar.getClass();
        boolean z3 = cqcVar.c;
        et5Var.getClass();
        et5Var2.getClass();
        nb1Var.getClass();
        uu5Var.k0(1748526608);
        int i2 = i | (uu5Var.g(cqcVar) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024) | (uu5Var.g(nb1Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            String strD0 = ual.d0(R.string.achievements_title, uu5Var);
            jw6 jw6VarB = qqh.f;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.WorkspacePremium", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVarE = cg5.e(9.68f, 13.69f, 12.0f, 11.93f);
                q6bVarE.i(2.31f, 1.76f);
                q6bVarE.i(-0.88f, -2.85f);
                q6bVarE.h(15.75f, 9.0f);
                q6bVarE.g(-2.84f);
                q6bVarE.h(12.0f, 6.19f);
                q6bVarE.h(11.09f, 9.0f);
                q6bVarE.f(8.25f);
                bvc.t(q6bVarE, 2.31f, 1.84f, 9.68f, 13.69f);
                q6bVarE.j(20.0f, 10.0f);
                q6bVarE.e(0.0f, -4.42f, -3.58f, -8.0f, -8.0f, -8.0f);
                q6bVarE.m(-8.0f, 3.58f, -8.0f, 8.0f);
                q6bVarE.e(0.0f, 2.03f, 0.76f, 3.87f, 2.0f, 5.28f);
                q6bVarE.n(23.0f);
                q6bVarE.i(6.0f, -2.0f);
                q6bVarE.i(6.0f, 2.0f);
                q6bVarE.o(-7.72f);
                q6bVarE.d(19.24f, 13.87f, 20.0f, 12.03f, 20.0f, 10.0f);
                q6bVarE.c();
                q6bVarE.j(12.0f, 4.0f);
                q6bVarE.e(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
                q6bVarE.m(-2.69f, 6.0f, -6.0f, 6.0f);
                q6bVarE.m(-6.0f, -2.69f, -6.0f, -6.0f);
                q6bVarE.l(8.69f, 4.0f, 12.0f, 4.0f);
                q6bVarE.c();
                q6bVarE.j(12.0f, 19.0f);
                q6bVarE.i(-4.0f, 1.02f);
                q6bVarE.o(-3.1f);
                q6bVarE.d(9.18f, 17.6f, 10.54f, 18.0f, 12.0f, 18.0f);
                q6bVarE.m(2.82f, -0.4f, 4.0f, -1.08f);
                q6bVarE.o(3.1f);
                q6bVarE.h(12.0f, 19.0f);
                q6bVarE.c();
                iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                qqh.f = jw6VarB;
            }
            jw6 jw6Var = jw6VarB;
            if (z3) {
                uu5Var.i0(1001868974);
                strC = z6.c(cqcVar.a, g9.a, null, z6.n(uu5Var));
                uu5Var.r(false);
                z2 = false;
                et5Var3 = et5Var2;
            } else {
                uu5Var.i0(993232781);
                uu5Var.r(false);
                strC = null;
                z2 = false;
                et5Var3 = null;
            }
            boolean z4 = z2;
            x0e.b(strD0, null, jw6Var, strC, et5Var3, null, null, Boolean.valueOf(z), et5Var, 0.0f, uu5Var, (i2 << 21) & 2113929216, 0, 1250);
            uu5Var2 = uu5Var;
            if (z3) {
                uu5Var2.i0(993510728);
                hz1.h(z, null, ul8.N(-2129856070, new nb(cqcVar, nb1Var, z4 ? (byte) 1 : (byte) 0), uu5Var2), uu5Var2, ((i2 >> 3) & 14) | 384);
                uu5Var2.r(z4);
            } else {
                uu5Var2.i0(994412146);
                uu5Var2.r(z4);
            }
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ob((byte) 0, i, (Object) cqcVar, (Object) et5Var, (Object) et5Var2, (Object) nb1Var, z);
        }
    }

    public static float b0(float f2, float f3, float f4) {
        return lra.c(f3, f2, f4, f2);
    }

    public static final void c(wv0 wv0Var, iz0 iz0Var, et5 et5Var, et5 et5Var2, et5 et5Var3, uu5 uu5Var, int i) {
        iz0 iz0Var2;
        String strE0;
        String strL;
        wv0Var.getClass();
        et5Var.getClass();
        et5Var3.getClass();
        uu5Var.k0(474834113);
        int i2 = (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | i | (uu5Var.e(iz0Var.ordinal()) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(et5Var3) ? 16384 : 8192;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            int i3 = i2 & 14;
            String strN = e77.n(wv0Var, uu5Var);
            int iOrdinal = iz0Var.ordinal();
            if (iOrdinal == 0) {
                uu5Var.i0(1049057914);
                strE0 = ual.e0(R.string.backend_sheet_signin_title, new Object[]{strN}, uu5Var);
                uu5Var.r(false);
            } else if (iOrdinal == 1) {
                uu5Var.i0(1049060989);
                strE0 = ual.e0(R.string.backend_sheet_reconnect_title, new Object[]{strN}, uu5Var);
                uu5Var.r(false);
            } else {
                if (iOrdinal != 2) {
                    throw q8k.g(1049056559, uu5Var, false);
                }
                uu5Var.i0(1049064055);
                strE0 = ual.e0(R.string.backend_sheet_use_title, new Object[]{strN}, uu5Var);
                uu5Var.r(false);
            }
            int iOrdinal2 = iz0Var.ordinal();
            if (iOrdinal2 == 0) {
                strL = cg5.l(uu5Var, 1049068083, R.string.backend_sheet_signin_body, uu5Var, false);
            } else if (iOrdinal2 == 1) {
                strL = cg5.l(uu5Var, 1049070934, R.string.backend_sheet_reconnect_body, uu5Var, false);
            } else {
                if (iOrdinal2 != 2) {
                    throw q8k.g(1049066714, uu5Var, false);
                }
                strL = cg5.l(uu5Var, 1049073776, R.string.backend_sheet_use_body, uu5Var, false);
            }
            iz0Var2 = iz0Var;
            int i4 = i3 | 24576 | ((i2 >> 3) & 7168);
            q(wv0Var, strE0, strL, et5Var3, ul8.N(898336130, new kz0((Object) wv0Var, (Object) ual.d0(iz0Var2 == iz0.t ? R.string.session_expired_reconnect : R.string.backend_sign_in, uu5Var), (Object) et5Var, (Object) et5Var2, (Object) et5Var3, (byte) 0), uu5Var), uu5Var, i4);
        } else {
            iz0Var2 = iz0Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lz0((Object) wv0Var, (Object) iz0Var2, (Object) et5Var, (qt5) et5Var2, (Object) et5Var3, i, (byte) 0);
        }
    }

    public static final void c0(hod hodVar, float f2, float f3, int i, float f4) {
        hod hodVar2 = hodVar;
        hodVar2.getClass();
        mt0 mt0Var = hodVar2.a;
        float f5 = 50.0f;
        int i2 = 2;
        int i3 = 1;
        if (i == 4) {
            int i4 = 2;
            int i5 = 1;
            int i6 = 0;
            while (i6 < i4) {
                float fB = k2g.B(f4, i6 * 0.5f, i5);
                float f6 = fB * f3;
                float f7 = (f6 * 0.4f) + (f3 * 0.8f) + 50.0f;
                float f8 = (f2 - (f3 * 0.5f)) - (f6 * 0.9f);
                float fD = lra.D(fB, 0.1f, 0.14f, f3);
                int i7 = i6;
                hod.x(hodVar, mt0Var.e ? -3114 : -14412257, 0.35f * fD, ((float) Math.sin(fB * 3.1415927f)) * 0.85f, null, new p30(f7, fD, f8, (byte) 10), 8);
                i6 = i7 + 1;
                i4 = 2;
                i5 = 1;
            }
            return;
        }
        float f9 = 0.08f;
        if (i == 6) {
            int i8 = 1;
            int i9 = 0;
            while (i9 < 3) {
                float f10 = i9;
                float fSin = (((float) Math.sin((2.1f * f10) + k2g.L(f4, 2, 4))) * 0.5f) + 0.5f;
                hodVar.t(b3.b(i9 - 1, f3, 0.1f, ((i9 == i8 ? -1.05f : 1.0f) * f3) + f5), f2 - ((0.75f - (f10 * 0.25f)) * f3), lra.D(fSin, 0.08f, 0.1f, f3), (fSin * 0.4f) + 0.6f, -14020);
                i9++;
                i8 = i8;
                f5 = f5;
            }
            return;
        }
        if (i == 7) {
            float f11 = 50.0f + (f3 * 0.95f);
            float fC = (f2 - (f3 * 0.6f)) + (k2g.C(f4, 2, 4) * f3 * 0.25f);
            float f12 = f3 * 0.22f;
            hodVar.f(-8468225, 0.95f, hodVar.j(f11 - f12, fC - f12, f11 + f12, fC + f12, Float.valueOf(0.0f), -2231297, Float.valueOf(1.0f), -8468225), new p30(f11, fC, f12, (byte) 9));
            float f13 = f12 * 0.2f;
            hod.b(hodVar, f11 - (0.3f * f12), fC + f13, f13, -1, 0.9f, null, 32);
            return;
        }
        if (i == 8) {
            final float f14 = (f3 * 0.8f) + 50.0f;
            final float f15 = f2 - (f3 * 0.85f);
            final float fAbs = f3 * 0.2f * ((Math.abs(k2g.V(f4, 3, 4)) * 0.15f) + 1.0f);
            int[] iArr = {-1, 1};
            int i10 = 0;
            while (i10 < i2) {
                final int i11 = iArr[i10];
                int[] iArr2 = {-1, i3};
                int i12 = 0;
                while (i12 < i2) {
                    final int i13 = iArr2[i12];
                    hod.x(hodVar2, -1750963, f3 * f9, 0.0f, null, new gt5() { // from class: kt0
                        @Override // defpackage.gt5
                        public final Object j(Object obj) {
                            god godVar = (god) obj;
                            godVar.getClass();
                            float f16 = i11;
                            float f17 = fAbs;
                            float f18 = f16 * f17;
                            float f19 = f14;
                            float f20 = (f18 * 0.25f) + f19;
                            float f21 = i13 * f17;
                            float f22 = f15;
                            godVar.e(f20, (f21 * 1.15f) + f22);
                            float f23 = (f21 * 0.25f) + f22;
                            godVar.h(f20, f23, (f18 * 1.15f) + f19, f23);
                            return woi.a;
                        }
                    }, 12);
                    i12++;
                    hodVar2 = hodVar;
                    f9 = f9;
                    i2 = i2;
                    i3 = i3;
                }
                i10++;
                hodVar2 = hodVar;
            }
        }
    }

    public static final void d(jqh jqhVar, cz2 cz2Var, lqh lqhVar, sr9 sr9Var, boolean z, cz2 cz2Var2, uu5 uu5Var, int i) {
        jqh jqhVar2;
        int i2;
        e4a e4aVar;
        boolean z2;
        lqh lqhVar2 = lqhVar;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1221877520);
        if ((i & 6) == 0) {
            jqhVar2 = jqhVar;
            i2 = (uu5Var2.g(jqhVar2) ? 4 : 2) | i;
        } else {
            jqhVar2 = jqhVar;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var2.i(cz2Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? uu5Var2.g(lqhVar2) : uu5Var2.i(lqhVar2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var2.g(sr9Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var2.i(null) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i2 |= uu5Var2.h(false) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var2.h(z) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= uu5Var2.h(false) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= uu5Var2.i(cz2Var2) ? 67108864 : 33554432;
        }
        int i3 = i2;
        if (uu5Var2.Y(i3 & 1, (38347923 & i3) != 38347922)) {
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = jn4.B(uu5Var2);
                uu5Var2.t0(objT);
            }
            hc3 hc3Var = (hc3) objT;
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var2.t0(objT2);
            }
            e4a e4aVar2 = (e4a) objT2;
            uu5Var2.i0(-1104742522);
            uu5Var2.r(false);
            wa9 wa9VarC = tn1.c(xe8.u, false);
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
            tl8.P(akd.y, uu5Var2, wa9VarC);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            if (lqhVar2.b()) {
                uu5Var2.i0(-1891243071);
                v(jqhVar2, lqhVar2, hc3Var, false, e4aVar2, cz2Var, uu5Var2, (i3 & 14) | 196608 | ((i3 >> 3) & 112) | ((i3 >> 6) & 896) | ((i3 << 15) & 3670016));
                e4aVar = e4aVar2;
                uu5Var2 = uu5Var2;
                z2 = false;
                uu5Var2.r(false);
            } else {
                e4aVar = e4aVar2;
                z2 = false;
                uu5Var2.i0(-1890863476);
                uu5Var2.r(false);
            }
            lqhVar2 = lqhVar;
            w(z, lqhVar2, e4aVar, sr9Var, cz2Var2, uu5Var2, ((i3 >> 18) & 14) | 384 | ((i3 >> 3) & 112) | ((i3 >> 12) & 7168) | ((i3 << 3) & 57344) | ((i3 >> 9) & 458752));
            uu5Var2.r(true);
            boolean z3 = ((i3 & 896) == 256 || ((i3 & 512) != 0 && uu5Var2.i(lqhVar2))) ? true : z2;
            Object objT3 = uu5Var2.T();
            if (z3 || objT3 == jy1Var) {
                objT3 = new j0((Object) lqhVar2, (byte) 12);
                uu5Var2.t0(objT3);
            }
            jn4.c(lqhVar2, (gt5) objT3, uu5Var2);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qf1(jqhVar, cz2Var, lqhVar2, sr9Var, z, cz2Var2, i);
        }
    }

    public static final void d0(float f2, float f3, float f4, float f5, int i, int i2, hod hodVar) {
        hodVar.getClass();
        byte b2 = 4;
        switch (i) {
            case 1:
            case 6:
                float fD = b3.d(f5, 0.08f, 1.0f, 4, 4);
                hod.g(hodVar, dbg.f0(0.5f, i2, -9756877), 0.0f, null, new it0(f2, f4, f3, fD, (byte) 2), 6);
                hod.e(hodVar, f2, b3.b(f4, 0.78f, fD, f3), f4 * 0.5f, f4 * 0.26f, -34166, 0.0f, null, 96);
                break;
            case 2:
            default:
                hod.g(hodVar, dbg.f0(0.5f, i2, -9756877), 0.0f, null, new p30(f2, f4, f3, (byte) 7), 6);
                break;
            case 3:
                hod.e(hodVar, f2, (0.35f * f4) + f3, 0.42f * f4, f4 * 0.55f * b3.d(f5, 0.12f, 1.0f, 2, 4), dbg.f0(0.5f, i2, -9756877), 0.0f, null, 96);
                break;
            case 4:
                hod.x(hodVar, i2, f4 * 0.24f, 0.0f, null, new p30(f2, f4, f3, (byte) 12), 12);
                break;
            case 5:
                hod.x(hodVar, i2, f4 * 0.26f, 0.0f, null, new p30(f2, f4, f3, b2), 12);
                break;
            case 7:
                hod.x(hodVar, i2, f4 * 0.24f, 0.0f, null, new it0(f5, f4, f2, f3, (byte) 0), 12);
                break;
            case 8:
                hod.x(hodVar, i2, f4 * 0.26f, 0.0f, null, new p30(f2, f4, f3, (byte) 5), 12);
                break;
            case 9:
                hod.x(hodVar, i2, f4 * 0.24f, 0.0f, null, new p30(f2, f4, f3, (byte) 6), 12);
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:171:0x0530  */
    public static final void e(ev1 ev1Var, final gt5 gt5Var, gt5 gt5Var2, final gt5 gt5Var3, final sr9 sr9Var, boolean z, final wv0 wv0Var, final boolean z2, uu5 uu5Var, final int i, final int i2) {
        boolean z3;
        int i3;
        ev1 ev1Var2;
        gt5 gt5Var4;
        final boolean z4;
        String str;
        boolean z5;
        kpe kpeVar;
        int i4;
        vw1 vw1Var;
        boolean z6;
        String strL;
        String strM;
        String str2;
        o37 o37VarE;
        boolean z7;
        boolean z8;
        uu5 uu5Var2 = uu5Var;
        String str3 = ev1Var.m;
        String str4 = ev1Var.n;
        vw1 vw1Var2 = ev1Var.q;
        gt5Var.getClass();
        gt5Var2.getClass();
        gt5Var3.getClass();
        uu5Var2.k0(-161284311);
        int i5 = i | (uu5Var2.g(ev1Var) ? 4 : 2) | (uu5Var2.i(gt5Var) ? 32 : 16) | (uu5Var2.i(gt5Var2) ? 256 : 128) | (uu5Var2.i(gt5Var3) ? 2048 : 1024) | (uu5Var2.g(sr9Var) ? 16384 : 8192);
        int i6 = i2 & 32;
        if (i6 != 0) {
            i3 = i5 | 196608;
            z3 = z;
        } else {
            z3 = z;
            i3 = i5 | (uu5Var2.h(z3) ? 131072 : 65536);
        }
        int i7 = i3 | (uu5Var2.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 1048576 : 524288);
        byte b2 = 0;
        if (uu5Var2.Y(i7 & 1, (4793491 & i7) != 4793490)) {
            boolean z9 = i6 != 0 ? false : z3;
            a6a a6aVar = (a6a) uu5Var2.k(rh9.a);
            Context context = (Context) uu5Var2.k(st.b);
            String strR = e77.R(wh9.u, ev1Var.b, ev1Var.f, ev1Var.a, uu5Var2, 6);
            boolean zG = uu5Var2.g(strR);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                if (strR != null) {
                    hv6 hv6Var = new hv6(context);
                    hv6Var.c = strR;
                    objT = hv6Var.a();
                } else {
                    objT = null;
                }
                uu5Var2.t0(objT);
            }
            kv6 kv6Var = (kv6) objT;
            kpe kpeVarA = fpe.a(ev1Var.a, null, uu5Var2, 0, 2);
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            int i8 = i7 & 14;
            boolean z10 = ((i7 & 7168) == 2048) | (i8 == 4);
            Object objT2 = uu5Var2.T();
            if (z10 || objT2 == jy1Var) {
                objT2 = new fv1(gt5Var3, ev1Var, b2);
                uu5Var2.t0(objT2);
            }
            et5 et5Var = (et5) objT2;
            boolean zI = uu5Var2.i(kpeVarA) | uu5Var2.i(a6aVar) | (i8 == 4) | ((i7 & 112) == 32);
            Object objT3 = uu5Var2.T();
            if (zI || objT3 == jy1Var) {
                str = str3;
                z5 = true;
                gv1 gv1Var = new gv1(kpeVarA, a6aVar, ev1Var, z2, gt5Var, (byte) 0);
                kpeVar = kpeVarA;
                uu5Var2.t0(gv1Var);
                objT3 = gv1Var;
            } else {
                str = str3;
                kpeVar = kpeVarA;
                z5 = true;
            }
            sr9 sr9VarG0 = leg.G0(ayc.s(sr9VarF, false, null, null, null, et5Var, (et5) objT3, 239), 16.0f, 10.0f);
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(new ee0(14.0f, z5, new ds()), qg1Var, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z11 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z11) {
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
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF2 = d26.f(0.6666667f, ttf.t(pr9Var, 80.0f).K(kpeVar.a), false);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF2);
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
            String str5 = ev1Var.c;
            yn1 yn1Var = yn1.a;
            sr9 sr9VarH = b3.h(8.0f, 8.0f, 8.0f, 8.0f, yn1Var.b(pr9Var));
            zk4 zk4Var = sl8.a;
            ev1Var2 = ev1Var;
            qgl.a(kv6Var, str5, v76.w(sr9VarH, ((pl8) uu5Var2.k(zk4Var)).a.r, qt.e), s73.a, uu5Var2, 1572864, 1976);
            r9g.d(ev1Var2.a, false, tl8.G(leg.J0(yn1Var.a(pr9Var, xe8.w), 0.0f, 0.0f, 4.0f, 0.0f, 11), 0.0f, -2.0f, 1), null, false, uu5Var, 48, 24);
            uu5Var.r(true);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.e, xe8.G, uu5Var, 6);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM3);
            tb2.x(iHashCode3, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF3);
            sr9 sr9VarF4 = ttf.f(pr9Var, 1.0f);
            xhd xhdVarA2 = uhd.a(new ee0(8.0f, true, new ds()), qg1Var, uu5Var, 54);
            int iHashCode4 = Long.hashCode(uu5Var.U);
            scb scbVarM4 = uu5Var.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var, sr9VarF4);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, xhdVarA2);
            tl8.P(e00Var2, uu5Var, scbVarM4);
            tb2.x(iHashCode4, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF5);
            String str6 = ev1Var2.c;
            t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.h;
            po5 po5Var = po5.z;
            long j = ((pl8) uu5Var.k(zk4Var)).a.q;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            r4h.b(str6, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), j, null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, 1572864, 24960, 110520);
            uu5 uu5Var3 = uu5Var;
            if (((a3g) uu5Var3.k(zc8.a)).d) {
                i4 = i7;
                uu5Var3.i0(-953356133);
                uu5Var3.r(false);
            } else {
                uu5Var3.i0(-1416231475);
                Double d2 = ev1Var2.o;
                if (d2 == null) {
                    uu5Var3.i0(-953502764);
                    z8 = false;
                    uu5Var3.r(false);
                    i4 = i7;
                } else {
                    uu5Var3.i0(-953502763);
                    double dDoubleValue = d2.doubleValue();
                    i4 = i7;
                    fcb.t(dDoubleValue, wv0Var, null, 0.0f, 0.0f, uu5Var, (i4 >> 15) & 112);
                    uu5Var3 = uu5Var;
                    z8 = false;
                    uu5Var3.r(false);
                }
                uu5Var3.r(z8);
            }
            b3.t(uu5Var3, true, pr9Var, 4.0f, uu5Var3);
            String strX = lt4.x(ev1Var2.i, ev1Var2.j);
            String str7 = ev1Var2.k;
            String str8 = ev1Var2.x;
            boolean z12 = ((i4 & 896) == 256) | (i8 == 4);
            Object objT4 = uu5Var3.T();
            if (z12 || objT4 == jy1Var) {
                gt5Var4 = gt5Var2;
                objT4 = new fv1(gt5Var4, ev1Var2, (byte) 1);
                uu5Var3.t0(objT4);
            } else {
                gt5Var4 = gt5Var2;
            }
            boolean z13 = z9;
            i(strX, str7, (et5) objT4, z13, null, str8, uu5Var, (i4 >> 6) & 7168);
            z4 = z13;
            ayc.k(uu5Var, ttf.h(pr9Var, 4.0f));
            if (vw1Var2 == null) {
                uu5Var.i0(1648152130);
                uu5Var.r(false);
                vw1Var = vw1Var2;
                strM = null;
            } else {
                uu5Var.i0(1648152131);
                vw1Var = vw1Var2;
                int iOrdinal = vw1Var.a.ordinal();
                if (iOrdinal == 0) {
                    z6 = false;
                    strL = cg5.l(uu5Var, -65539077, R.string.today, uu5Var, false);
                } else if (iOrdinal == 1) {
                    z6 = false;
                    strL = cg5.l(uu5Var, -65536258, R.string.tomorrow, uu5Var, false);
                } else if (iOrdinal == 2) {
                    z6 = false;
                    strL = cg5.l(uu5Var, -65533313, R.string.yesterday, uu5Var, false);
                } else {
                    if (iOrdinal != 3) {
                        throw q8k.g(-65540979, uu5Var, false);
                    }
                    uu5Var.i0(-65529589);
                    int i9 = vw1Var.b;
                    strL = ual.V(R.plurals.in_days_plural, i9, new Object[]{Integer.valueOf(i9)}, uu5Var);
                    z6 = false;
                    uu5Var.r(false);
                }
                uu5Var.r(z6);
                strM = strL;
            }
            if (vw1Var == null) {
                uu5Var.i0(1438677011);
                uu5Var.r(false);
                str2 = r16;
            } else {
                boolean z14 = vw1Var.c;
                if (!z14) {
                    uu5Var.i0(1648753903);
                    String strC0 = cz1.c0(str);
                    if (strC0 == null || strM == null) {
                        z7 = false;
                        uu5Var.i0(1648992634);
                        uu5Var.r(false);
                        if (strM == null) {
                            strM = str4;
                        }
                    } else {
                        uu5Var.i0(1648875981);
                        strM = ual.e0(R.string.relative_date_at_time, new Object[]{strM, strC0}, uu5Var);
                        z7 = false;
                        uu5Var.r(false);
                    }
                    uu5Var.r(z7);
                } else if (z14) {
                    uu5Var.i0(1649116913);
                    uu5Var.r(false);
                    String strJ = (str == null || (o37VarE = gu3.E(str)) == null) ? null : gu3.j(o37VarE, gu3.f("MMMEEEd", "EEE, MMM d"));
                    if (strJ == null) {
                        strJ = r16;
                    }
                    strM = cg5.m(strM, " · ", strJ);
                } else {
                    uu5Var.i0(1438677011);
                    uu5Var.r(false);
                    str2 = r16;
                }
                str2 = strM;
            }
            r4h.b(str2, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, vw1Var != null ? po5.y : null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, 0, 24960, 110522);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            ev1Var2 = ev1Var;
            gt5Var4 = gt5Var2;
            uu5Var2.b0();
            z4 = z3;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final gt5 gt5Var5 = gt5Var4;
            final ev1 ev1Var3 = ev1Var2;
            f0dVarW.d = new ut5(gt5Var, gt5Var5, gt5Var3, sr9Var, z4, wv0Var, z2, i, i2) { // from class: hv1
                public final /* synthetic */ byte A;
                public final /* synthetic */ gt5 t;
                public final /* synthetic */ gt5 u;
                public final /* synthetic */ gt5 v;
                public final /* synthetic */ sr9 w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ wv0 y;
                public final /* synthetic */ boolean z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.A = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(12582913);
                    u6e.e(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, (uu5) obj, iK, this.A);
                    return woi.a;
                }
            };
        }
    }

    public static final float e0(p96 p96Var) {
        p96Var.getClass();
        if (p96Var.equals(m96.b)) {
            p96.a.getClass();
            return e0(n96.b);
        }
        if (p96Var instanceof o96) {
            return (float) Math.sqrt(0.625d);
        }
        qp3.c();
        return 0.0f;
    }

    public static final void f(wv0 wv0Var, boolean z, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(1733105706);
        int i2 = (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | i | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            int i3 = i2 & 14;
            String strN = e77.n(wv0Var, uu5Var);
            uu5Var.i0(-932717812);
            StringBuilder sb = new StringBuilder();
            sb.append(ual.e0(z ? R.string.backend_copy_consent_short : R.string.backend_copy_consent_body, new Object[]{strN}, uu5Var));
            if (wv0Var == wv0.w) {
                uu5Var.i0(116188718);
                sb.append(" ");
                sb.append(ual.d0(R.string.backend_copy_consent_mdblist, uu5Var));
            } else {
                uu5Var.i0(-693058415);
            }
            uu5Var.r(false);
            String string = sb.toString();
            uu5Var.r(false);
            q(wv0Var, ual.e0(R.string.backend_copy_consent_title, new Object[]{strN}, uu5Var), string, et5Var2, ul8.N(-1119628855, new ra0(et5Var2, et5Var, b2), uu5Var), uu5Var, i3 | 27648);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) wv0Var, z, (Object) et5Var, (Object) et5Var2, i, (byte) 2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x0022  */
    public static final int f0(d6e d6eVar, int i) {
        int i2;
        int[] iArr = d6eVar.x;
        int i3 = i + 1;
        int length = d6eVar.w.length - 1;
        int i4 = 0;
        while (i4 <= length) {
            i2 = (i4 + length) >>> 1;
            int i5 = iArr[i2];
            if (i5 < i3) {
                i4 = i2 + 1;
            } else {
                if (i5 <= i3) {
                    if (i2 >= 0) {
                        return i2;
                    }
                    return ~i2;
                }
                length = i2 - 1;
            }
        }
        i2 = (-i4) - 1;
        if (i2 >= 0) {
            return i2;
        }
        return ~i2;
    }

    public static final void g(final cna cnaVar, final sr9 sr9Var, long j, uu5 uu5Var, final int i, final int i2) {
        uu5Var.k0(1776202187);
        int i3 = (uu5Var.g(cnaVar) ? 4 : 2) | i | (uu5Var.g(sr9Var) ? 32 : 16) | (((i2 & 4) == 0 && uu5Var.f(j)) ? 256 : 128);
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            } else if ((i2 & 4) != 0) {
                i3 &= -897;
                j = 9205357640488583168L;
            }
            uu5Var.s();
            int i4 = i3 & 14;
            boolean z = i4 == 4;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new j0((Object) cnaVar, (byte) 8);
                uu5Var.t0(objT);
            }
            k2g.m(cnaVar, xe8.v, ul8.N(-1653527038, new eu(j, a8e.b(sr9Var, false, (gt5) objT), b2), uu5Var), uu5Var, i4 | 432);
        } else {
            uu5Var.b0();
        }
        final long j2 = j;
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(sr9Var, j2, i, i2) { // from class: fu
                public final /* synthetic */ sr9 t;
                public final /* synthetic */ long u;
                public final /* synthetic */ byte v;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.v = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    u6e.g(this.q, this.t, this.u, (uu5) obj, iK, this.v);
                    return woi.a;
                }
            };
        }
    }

    public static final sr9 g0(sr9 sr9Var, boolean z, c3a c3aVar, fgd fgdVar, boolean z2, hgd hgdVar, et5 et5Var) {
        sr9 sr9VarK;
        if (fgdVar != null) {
            sr9VarK = new r6e(z, c3aVar, fgdVar, false, z2, hgdVar, et5Var);
        } else if (fgdVar == null) {
            sr9VarK = new r6e(z, c3aVar, null, false, z2, hgdVar, et5Var);
        } else {
            pr9 pr9Var = pr9.q;
            sr9VarK = c3aVar != null ? pz6.a(pr9Var, c3aVar, fgdVar).K(new r6e(z, c3aVar, null, false, z2, hgdVar, et5Var)) : v7h.O(pr9Var, new t6e(fgdVar, z, z2, hgdVar, et5Var, (byte) 0));
        }
        return sr9Var.K(sr9VarK);
    }

    public static final void h(int i, int i2, uu5 uu5Var, sr9 sr9Var) {
        int i3;
        uu5Var.k0(694251107);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else {
            i3 = (uu5Var.g(sr9Var) ? 4 : 2) | i;
        }
        byte b2 = 0;
        byte b3 = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 3) != 2)) {
            if (i4 != 0) {
                sr9Var = pr9.q;
            }
            ayc.k(uu5Var, bv3.s(ttf.q(sr9Var, 20.710678f, 25.0f), new xa(((j5h) uu5Var.k(k5h.a)).a, b3)));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gu(b2, i, i2, sr9Var);
        }
    }

    public static /* synthetic */ sr9 h0(sr9 sr9Var, boolean z, c3a c3aVar, fgd fgdVar, boolean z2, hgd hgdVar, et5 et5Var, int i) {
        if ((i & 8) != 0) {
            z2 = true;
        }
        boolean z3 = z2;
        if ((i & 16) != 0) {
            hgdVar = null;
        }
        return g0(sr9Var, z, c3aVar, fgdVar, z3, hgdVar, et5Var);
    }

    public static final void i(String str, String str2, et5 et5Var, boolean z, sr9 sr9Var, String str3, uu5 uu5Var, int i) {
        int i2;
        et5 et5Var2;
        sr9 sr9Var2;
        uu5Var.k0(-318172968);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            et5Var2 = et5Var;
            i2 |= uu5Var.i(et5Var2) ? 256 : 128;
        } else {
            et5Var2 = et5Var;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(z) ? 2048 : 1024;
        }
        int i3 = i2 | 24576;
        if ((196608 & i) == 0) {
            i3 |= uu5Var.g(str3) ? 131072 : 65536;
        }
        if (uu5Var.Y(i3 & 1, (74899 & i3) != 74898)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            z3g z3gVar = new z3g(8.0f, 8.0f, 8.0f, 8.0f);
            zk4 zk4Var = sl8.a;
            int i4 = (i3 >> 6) & 14;
            sr9Var2 = pr9Var;
            gjg.c(et5Var2, sr9VarF, !z, z3gVar, wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var)).a.r), 0L, 0.0f, 0.0f, h8e.c(0.1f, wl2.c(0.25f, ((pl8) uu5Var.k(zk4Var)).a.s)), null, ul8.N(-2123142621, new iv1(str3, str, str2, z), uu5Var), uu5Var, i4, 736);
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qf1(str, str2, et5Var, z, sr9Var2, str3, i);
        }
    }

    public static sr9 i0(sr9 sr9Var, boolean z, boolean z2, hgd hgdVar, et5 et5Var, int i) {
        if ((i & 2) != 0) {
            z2 = true;
        }
        boolean z3 = z2;
        if ((i & 4) != 0) {
            hgdVar = null;
        }
        return sr9Var.K(new r6e(z, null, null, true, z3, hgdVar, et5Var));
    }

    public static final void j(jw6 jw6Var, boolean z, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        byte b2;
        jw6 jw6Var2 = jw6Var;
        jw6Var2.getClass();
        uu5Var.k0(1333718425);
        int i2 = i | (uu5Var.g(jw6Var2) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var.k(zk4Var)).a.a;
            c30 c30VarC = et9.c(2, 5600, 0L, z, uu5Var, ((i2 << 6) & 7168) | 54, 4);
            uu5Var2 = uu5Var;
            zz zzVarB = b00.b(z ? 1.0f : 0.0f, new tji(460, 60, nl4.g), "heroEnter", null, uu5Var2, 3072, 20);
            rg1 rg1Var = xe8.y;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH = ttf.h(pr9Var, 72.0f);
            wa9 wa9VarC = tn1.c(rg1Var, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH);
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
            tl8.P(e00Var, uu5Var2, wa9VarC);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            sr9 sr9VarP = ttf.p(pr9Var, 104.0f);
            boolean zG = uu5Var2.g(c30VarC) | uu5Var2.g(zzVarB);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = new z(c30VarC, zzVarB, (byte) 16);
                uu5Var2.t0(objT);
            }
            tn1.a(0, uu5Var2, v76.v(ick.Z(sr9VarP, (gt5) objT), new xpc(bn1.O(new wl2(wl2.c(0.9f, j)), new wl2(0L)), null, 9205357640488583168L, Float.POSITIVE_INFINITY), khd.a, 4));
            sr9 sr9VarP2 = ttf.p(pr9Var, 56.0f);
            boolean zG2 = uu5Var2.g(zzVarB);
            Object objT2 = uu5Var2.T();
            if (zG2 || objT2 == jy1Var) {
                objT2 = new cb(zzVarB, (byte) 3);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarW = v76.w(ick.Z(sr9VarP2, (gt5) objT2), ((pl8) uu5Var2.k(zk4Var)).a.r, new z3g(18.0f, 18.0f, 18.0f, 18.0f));
            wa9 wa9VarC2 = tn1.c(rg1Var, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarW);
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
            jw6Var2 = jw6Var;
            rs6.a(jw6Var2, null, ttf.p(pr9Var, 28.0f), j, uu5Var2, (i2 & 14) | 432, 0);
            b2 = 1;
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            b2 = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uh(jw6Var2, z, i, b2);
        }
    }

    public static final void j0(TextPaint textPaint, float f2) {
        if (Float.isNaN(f2)) {
            return;
        }
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        textPaint.setAlpha(Math.round(f2 * 255.0f));
    }

    public static final void k(final wv0 wv0Var, final int i, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, uu5 uu5Var, final int i2) {
        f0d f0dVarW;
        ut5 ut5Var;
        wv0Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        uu5Var.k0(370717819);
        int i3 = i2 | (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | (uu5Var.e(i) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024) | (uu5Var.i(et5Var3) ? 16384 : 8192);
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            int i4 = i3 & 14;
            String strN = e77.n(wv0Var, uu5Var);
            if (((Boolean) e4aVar.getValue()).booleanValue()) {
                uu5Var.i0(1693931677);
                q(wv0Var, ual.d0(R.string.library_hold_remove_title, uu5Var), ual.e0(R.string.library_hold_remove_body, new Object[]{strN}, uu5Var), et5Var3, ul8.N(-164792011, new c6((Object) et5Var2, (Object) e4aVar, (byte) 7), uu5Var), uu5Var, i4 | 24576 | ((i3 >> 3) & 7168));
                uu5Var.r(false);
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5(wv0Var, i, et5Var, et5Var2, et5Var3, i2, b2) { // from class: nz0
                    public final /* synthetic */ byte q;
                    public final /* synthetic */ wv0 t;
                    public final /* synthetic */ int u;
                    public final /* synthetic */ et5 v;
                    public final /* synthetic */ et5 w;
                    public final /* synthetic */ et5 x;

                    {
                        this.q = b2;
                    }

                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = this.q;
                        woi woiVar = woi.a;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).getClass();
                                int iK = nal.K(1);
                                u6e.k(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).getClass();
                                int iK2 = nal.K(1);
                                u6e.k(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                uu5Var.i0(1694863847);
                uu5Var.r(false);
                String strE0 = ual.e0(R.string.library_hold_title, new Object[]{strN}, uu5Var);
                String str = NumberFormat.getInstance().format(Integer.valueOf(i));
                str.getClass();
                q(wv0Var, strE0, ual.e0(R.string.library_hold_body, new Object[]{str}, uu5Var), et5Var3, ul8.N(-1554036262, new aj(wv0Var, et5Var, et5Var3, e4aVar), uu5Var), uu5Var, i4 | 24576 | ((i3 >> 3) & 7168));
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var = new ut5(wv0Var, i, et5Var, et5Var2, et5Var3, i2, b3) { // from class: nz0
                public final /* synthetic */ byte q;
                public final /* synthetic */ wv0 t;
                public final /* synthetic */ int u;
                public final /* synthetic */ et5 v;
                public final /* synthetic */ et5 w;
                public final /* synthetic */ et5 x;

                {
                    this.q = b3;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = this.q;
                    woi woiVar = woi.a;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).getClass();
                            int iK = nal.K(1);
                            u6e.k(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).getClass();
                            int iK2 = nal.K(1);
                            u6e.k(this.t, this.u, this.v, this.w, this.x, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static final void l(String str, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        String str2;
        int i2;
        uu5 uu5Var2;
        uu5Var.k0(234193334);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (uu5Var.g(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            sr9 sr9VarH = b3.h(24.0f, 24.0f, 24.0f, 24.0f, ttf.j(sr9Var, 48.0f, 0.0f, 2));
            zk4 zk4Var = sl8.a;
            sr9 sr9VarQ = ayc.q(v76.w(sr9VarH, ((pl8) uu5Var.k(zk4Var)).a.r, qt.e), false, null, new hgd(0), et5Var, 11);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarQ);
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
            t5h t5hVar = ((pl8) uu5Var.k(zk4Var)).b.m;
            String str3 = str2;
            r4h.b(str3, leg.G0(pr9.q, 12.0f, 14.0f), ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, po5.y, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, (i2 & 14) | 1572912, 0, 131000);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lu((Object) str, et5Var, sr9Var, i, (byte) 3);
        }
    }

    public static final void m(int i, int i2, et5 et5Var, uu5 uu5Var, sr9 sr9Var, String str, boolean z) {
        int i3;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        et5Var.getClass();
        uu5Var2.k0(-1311102734);
        if ((i2 & 6) == 0) {
            i3 = (uu5Var2.g(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var2.i(et5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var2.h(z) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= uu5Var2.e(i) ? 16384 : 8192;
        }
        int i4 = i3;
        if (uu5Var2.Y(i4 & 1, (i4 & 9363) != 9362)) {
            zk4 zk4Var = sl8.a;
            long j = ((pl8) uu5Var2.k(zk4Var)).a.a;
            long j2 = ((pl8) uu5Var2.k(zk4Var)).a.b;
            zz zzVarB = b00.b(z ? 1.0f : 0.0f, new tji(900, i, ol4.a), "shine", null, uu5Var2, 3072, 20);
            sr9 sr9VarV = v76.v(b3.h(24.0f, 24.0f, 24.0f, 24.0f, ttf.j(sr9Var, 48.0f, 0.0f, 2)), new fv7(bn1.O(new wl2(rn3.G(j, -4294967296L, 0.12f)), new wl2(j), new wl2(rn3.G(j, -72057594037927936L, 0.1f))), null, 0L, 9187343241974906880L), null, 6);
            boolean zG = uu5Var.g(zzVarB);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new cb(zzVarB, (byte) 4);
                uu5Var.t0(objT);
            }
            sr9 sr9VarQ = ayc.q(bv3.t(sr9VarV, (gt5) objT), false, null, new hgd(0), et5Var, 11);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarQ);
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
            r4h.b(str, leg.G0(pr9.q, 12.0f, 14.0f), j2, null, 0L, null, po5.A, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.m, uu5Var, (i4 & 14) | 1572912, 0, 131000);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c50(i, i2, et5Var, sr9Var, str, z);
        }
    }

    public static final long m0(float f2, long j) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j >> 32)) - f2);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j & 4294967295L)) - f2);
        return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
    }

    public static final void n(qb1 qb1Var, nb1 nb1Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        byte b2;
        uu5Var.k0(1928954494);
        int i2 = i | (uu5Var.g(qb1Var) ? 4 : 2) | (uu5Var.g(nb1Var) ? 32 : 16);
        byte b3 = 0;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            int i3 = i2 & 14;
            int i4 = z6.c;
            qb1Var.getClass();
            z8h z8hVar = qb1Var.c;
            String strD = z6.d(qb1Var, z6.n(uu5Var));
            boolean z = z8hVar == z8h.q;
            boolean z2 = ((i2 & 112) == 32) | (i3 == 4);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (z2 || objT == jy1Var) {
                objT = new pb(nb1Var, qb1Var, b3);
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) objT;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarQ = ayc.q(dtk.g(ttf.t(pr9Var, 72.0f), khd.b(10.0f)), false, null, null, et5Var, 15);
            boolean zG = uu5Var.g(strD) | uu5Var.g(et5Var);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new qb(b3, et5Var, strD);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarH0 = leg.H0(a8e.a(sr9VarQ, (gt5) objT2), 0.0f, 2.0f, 1);
            bo2 bo2VarA = zn2.a(new ee0(6.0f, true, new ds()), xe8.H, uu5Var, 54);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarH0);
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
            z6.a(qb1Var, 56.0f, hb1.g(pr9Var, nb1Var, qb1Var), uu5Var, i3, 0);
            String strD0 = ual.d0(z8hVar == z8h.u ? R.string.achievement_hidden : z6.k(qb1Var.a), uu5Var);
            t5h t5hVar = ((pl8) uu5Var.k(sl8.a)).b.n;
            long j = ((hc2) uu5Var.k(p6h.g)).f;
            sr9 sr9VarK = z ? pr9Var : h8e.k(pr9Var, 0.5f);
            b2 = 0;
            r4h.b(strD0, sr9VarK, j, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 2, 0, null, t5hVar, uu5Var, 0, 24960, 109560);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            b2 = 0;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rb(qb1Var, nb1Var, i, b2);
        }
    }

    public static final sr9 n0(sr9 sr9Var, boolean z, boolean z2, et5 et5Var) {
        if (!z || !mdg.a) {
            return sr9Var;
        }
        if (z2) {
            sr9Var = sr9Var.K(new ndg(a));
        }
        return sr9Var.K(new jdg(et5Var));
    }

    /* JADX WARN: Code duplicated, block: B:46:0x009b  */
    /* JADX WARN: Code duplicated, block: B:47:0x009d  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00af  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:62:0x011b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0127  */
    /* JADX WARN: Code duplicated, block: B:67:0x012d  */
    /* JADX WARN: Code duplicated, block: B:71:0x013e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0148  */
    /* JADX WARN: Code duplicated, block: B:76:0x0162  */
    /* JADX WARN: Code duplicated, block: B:79:0x016b  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static final void o(final String str, final et5 et5Var, final String str2, final et5 et5Var2, final boolean z, sr9 sr9Var, int i, uu5 uu5Var, final int i2, final int i3) {
        sr9 sr9Var2;
        int i4;
        int i5;
        boolean z2;
        f0d f0dVarW;
        sr9 sr9Var3;
        int i6;
        float f2;
        float f3;
        str.getClass();
        et5Var.getClass();
        str2.getClass();
        et5Var2.getClass();
        uu5Var.k0(-1850722566);
        int i7 = (uu5Var.g(str) ? 4 : 2) | i2 | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024);
        if ((i2 & 24576) == 0) {
            i7 |= uu5Var.h(z) ? 16384 : 8192;
        }
        int i8 = i3 & 32;
        if (i8 != 0) {
            i4 = i7 | 196608;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i4 = i7 | (uu5Var.g(sr9Var2) ? 131072 : 65536);
        }
        int i9 = i3 & 64;
        if (i9 == 0) {
            if ((1572864 & i2) == 0) {
                i5 = i;
                i4 |= uu5Var.e(i5) ? 1048576 : 524288;
            }
            if ((599187 & i4) != 599186) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i4 & 1, z2)) {
                if (i8 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var2;
                }
                if (i9 != 0) {
                    i6 = 1700;
                } else {
                    i6 = i5;
                }
                sr9 sr9VarF = ttf.f(sr9Var3, 1.0f);
                xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 6);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarF);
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
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                if (1.0f > Float.MAX_VALUE) {
                    f2 = Float.MAX_VALUE;
                } else {
                    f2 = 1.0f;
                }
                l(str, et5Var, new xj7(f2, true), uu5Var, i4 & 126);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                f3 = 1.0f;
                if (1.0f > Float.MAX_VALUE) {
                    f3 = Float.MAX_VALUE;
                }
                m(i6, (i4 >> 6) & 58366, et5Var2, uu5Var, new xj7(f3, true), str2, z);
                uu5Var.r(true);
                i5 = i6;
                sr9Var2 = sr9Var3;
            } else {
                uu5Var.b0();
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                final sr9 sr9Var4 = sr9Var2;
                final int i10 = i5;
                f0dVarW.d = new ut5() { // from class: b50
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        u6e.o(str, et5Var, str2, et5Var2, z, sr9Var4, i10, (uu5) obj, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 1572864;
        i5 = i;
        if ((599187 & i4) != 599186) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var.Y(i4 & 1, z2)) {
            if (i8 != 0) {
                sr9Var3 = pr9.q;
            } else {
                sr9Var3 = sr9Var2;
            }
            if (i9 != 0) {
                i6 = 1700;
            } else {
                i6 = i5;
            }
            sr9 sr9VarF2 = ttf.f(sr9Var3, 1.0f);
            xhd xhdVarA2 = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF2);
            u03.d.getClass();
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(ci7.l0);
            } else {
                uu5Var.w0();
            }
            tl8.P(akd.y, uu5Var, xhdVarA2);
            tl8.P(akd.x, uu5Var, scbVarM2);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF1);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            if (1.0f > Float.MAX_VALUE) {
                f2 = Float.MAX_VALUE;
            } else {
                f2 = 1.0f;
            }
            l(str, et5Var, new xj7(f2, true), uu5Var, i4 & 126);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            f3 = 1.0f;
            if (1.0f > Float.MAX_VALUE) {
                f3 = Float.MAX_VALUE;
            }
            m(i6, (i4 >> 6) & 58366, et5Var2, uu5Var, new xj7(f3, true), str2, z);
            uu5Var.r(true);
            i5 = i6;
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final sr9 sr9Var5 = sr9Var2;
            final int i11 = i5;
            f0dVarW.d = new ut5() { // from class: b50
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    u6e.o(str, et5Var, str2, et5Var2, z, sr9Var5, i11, (uu5) obj, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    public static final sr9 o0(sr9 sr9Var, wph wphVar, ha5 ha5Var, t2h t2hVar, db3 db3Var) {
        return sr9Var.K(new h0h(wphVar, ha5Var, t2hVar, db3Var));
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e6  */
    public static final void p(final String str, final et5 et5Var, final sr9 sr9Var, wl2 wl2Var, long j, uu5 uu5Var, final int i, final int i2) {
        wl2 wl2Var2;
        int i3;
        long j2;
        final wl2 wl2Var3;
        final long j3;
        int i4;
        wl2 wl2Var4;
        long j4;
        long jG;
        uu5Var.k0(328848242);
        int i5 = (uu5Var.g(str) ? 4 : 2) | i;
        if ((i & 48) == 0) {
            i5 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i5 |= uu5Var.g(sr9Var) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 != 0) {
            i3 = i5 | 3072;
            wl2Var2 = wl2Var;
        } else {
            wl2Var2 = wl2Var;
            i3 = i5 | (uu5Var.g(wl2Var2) ? 2048 : 1024);
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                j2 = j;
                int i7 = uu5Var.f(j2) ? 16384 : 8192;
                i3 |= i7;
            } else {
                j2 = j;
            }
            i3 |= i7;
        } else {
            j2 = j;
        }
        if (uu5Var.Y(i3 & 1, (i3 & 9363) != 9362)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                wl2 wl2Var5 = i6 != 0 ? null : wl2Var2;
                if ((i2 & 16) != 0) {
                    j4 = ((pl8) uu5Var.k(sl8.a)).a.q;
                    i4 = i3 & (-57345);
                    wl2Var4 = wl2Var5;
                } else {
                    i4 = i3;
                    wl2Var4 = wl2Var5;
                }
                uu5Var.s();
                sr9 sr9VarJ = ttf.j(sr9Var, 48.0f, 0.0f, 2);
                z3g z3gVar = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
                s1b s1bVar = qr1.a;
                if (wl2Var4 == null) {
                    uu5Var.i0(-1804405243);
                    jG = qf2.g(((pl8) uu5Var.k(sl8.a)).a.r, uu5Var);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-1804405646);
                    uu5Var.r(false);
                    jG = wl2Var4.a;
                }
                rpe.j(et5Var, sr9VarJ, false, z3gVar, qr1.b(jG, j4, 0L, 0L, uu5Var, 12), null, null, null, null, ul8.N(900921730, new nb(wl2Var4, str, (byte) 5), uu5Var), uu5Var, ((i4 >> 3) & 14) | 805306368, 484);
                wl2Var3 = wl2Var4;
                j3 = j4;
            } else {
                uu5Var.b0();
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
                i4 = i3;
                wl2Var4 = wl2Var2;
            }
            j4 = j2;
            uu5Var.s();
            sr9 sr9VarJ2 = ttf.j(sr9Var, 48.0f, 0.0f, 2);
            z3g z3gVar2 = new z3g(24.0f, 24.0f, 24.0f, 24.0f);
            s1b s1bVar2 = qr1.a;
            if (wl2Var4 == null) {
                uu5Var.i0(-1804405243);
                jG = qf2.g(((pl8) uu5Var.k(sl8.a)).a.r, uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1804405646);
                uu5Var.r(false);
                jG = wl2Var4.a;
            }
            rpe.j(et5Var, sr9VarJ2, false, z3gVar2, qr1.b(jG, j4, 0L, 0L, uu5Var, 12), null, null, null, null, ul8.N(900921730, new nb(wl2Var4, str, (byte) 5), uu5Var), uu5Var, ((i4 >> 3) & 14) | 805306368, 484);
            wl2Var3 = wl2Var4;
            j3 = j4;
        } else {
            uu5Var.b0();
            wl2Var3 = wl2Var2;
            j3 = j2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: jz0
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    u6e.p(str, et5Var, sr9Var, wl2Var3, j3, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static String p0(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char cCharAt = str.charAt(i);
            if (cCharAt >= 'A' && cCharAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c2 = charArray[i];
                    if (c2 >= 'A' && c2 <= 'Z') {
                        charArray[i] = (char) (c2 ^ ' ');
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    public static final void q(wv0 wv0Var, String str, String str2, et5 et5Var, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(-613264626);
        int i2 = (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | i | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128);
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(et5Var) ? 2048 : 1024;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(1273851943, new vh((Object) cz2Var, (Object) wv0Var, (Object) str, (Object) str2, (byte) 5), uu5Var), uu5Var, ((i2 >> 9) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lz0(wv0Var, str, str2, et5Var, cz2Var, i);
        }
    }

    public static final b1d q0(b1d b1dVar, dh7 dh7Var, dh7 dh7Var2) {
        if (!dh7Var.w() || !dh7Var2.w()) {
            return b1d.e;
        }
        return qgl.g(dh7Var2.T(i53.t(dh7Var).F(b1dVar.g())), b1dVar.f());
    }

    public static final void r(wv0 wv0Var, b40 b40Var, ut5 ut5Var, uu5 uu5Var, int i, int i2) {
        ut5 ut5Var2;
        int i3;
        ut5 ut5Var3;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1069101189);
        int i4 = i | (uu5Var2.e(wv0Var.ordinal()) ? 4 : 2) | (uu5Var2.g(b40Var) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            ut5Var2 = ut5Var;
        } else {
            ut5Var2 = ut5Var;
            i3 = i4 | (uu5Var2.i(ut5Var2) ? 256 : 128);
        }
        if (uu5Var2.Y(i3 & 1, (i3 & 147) != 146)) {
            ut5 ut5Var4 = i5 != 0 ? ihk.e : ut5Var2;
            ykg ykgVar = new ykg(wv0Var);
            long jT = c6e.T(ykgVar);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF0 = v7h.f0(uu5Var2, pr9Var);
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
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            int i6 = i3;
            ut5 ut5Var5 = ut5Var4;
            sr9 sr9VarD = ual.d(v76.w(b3.h(14.0f, 14.0f, 14.0f, 14.0f, ttf.p(pr9Var, 50.0f)), wl2.c(0.12f, jT), qt.e), 1.0f, wl2.c(0.33f, jT), new z3g(14.0f, 14.0f, 14.0f, 14.0f));
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarD);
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
            a7e.n(ykgVar, 32.0f, uu5Var2, 48);
            uu5Var2.r(true);
            ayc.k(uu5Var2, ttf.t(pr9Var, 13.0f));
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, xj7Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            r4h.c(b40Var, null, ((pl8) uu5Var2.k(sl8.a)).a.q, qt.D(19), po5.A, 0L, null, qt.D(23), 0, false, 0, 0, null, null, null, uu5Var2, ((i6 >> 3) & 14) | 1597440, 48, 522154);
            uu5Var2 = uu5Var2;
            ut5Var5.p(uu5Var2, Integer.valueOf((i6 >> 6) & 14));
            uu5Var2.r(true);
            uu5Var2.r(true);
            ut5Var3 = ut5Var5;
        } else {
            uu5Var2.b0();
            ut5Var3 = ut5Var2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zs0((byte) 1, i, i2, wv0Var, b40Var, ut5Var3);
        }
    }

    public static final void r0(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbS = cg5.s(i3, i, "OffsetMapping.originalToTransformed returned invalid mapping: ", " -> ", " is not in range of transformed text [0, ");
        sbS.append(i2);
        sbS.append("]");
        m17.c(sbS.toString());
    }

    public static final void s(wv0 wv0Var, b40 b40Var, et5 et5Var, cz2 cz2Var, cz2 cz2Var2, uu5 uu5Var, int i) {
        int i2;
        wv0Var.getClass();
        et5Var.getClass();
        uu5Var.k0(-741426714);
        if ((i & 6) == 0) {
            i2 = (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(b40Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.i(cz2Var2) ? 16384 : 8192;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(542595821, new vh((Object) wv0Var, (Object) b40Var, (Object) cz2Var, (Object) cz2Var2, (byte) 4), uu5Var), uu5Var, ((i2 >> 6) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new mz0((Object) wv0Var, (Object) b40Var, (Object) et5Var, (qt5) cz2Var, (Object) cz2Var2, i, (byte) 0);
        }
    }

    public static final void s0(int i, int i2, int i3) {
        boolean z = false;
        if (i >= 0 && i <= i2) {
            z = true;
        }
        if (z) {
            return;
        }
        StringBuilder sbS = cg5.s(i3, i, "OffsetMapping.transformedToOriginal returned invalid mapping: ", " -> ", " is not in range of original text [0, ");
        sbS.append(i2);
        sbS.append("]");
        m17.c(sbS.toString());
    }

    public static final void t(wv0 wv0Var, boolean z, boolean z2, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        wv0Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-637193079);
        byte b2 = 2;
        int i2 = i | (uu5Var.e(wv0Var.ordinal()) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.h(z2) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(et5Var2) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            int i3 = i2 & 14;
            String strN = e77.n(wv0Var, uu5Var);
            uu5Var.i0(1837781512);
            StringBuilder sb = new StringBuilder();
            sb.append(ual.d0(R.string.backend_signout_body, uu5Var));
            if (z) {
                uu5Var.i0(1996384300);
                sb.append(" ");
                sb.append(ual.d0(R.string.backend_signout_active_note, uu5Var));
            } else {
                uu5Var.i0(1758428818);
            }
            uu5Var.r(false);
            if (z2) {
                uu5Var.i0(1996387790);
                sb.append(" ");
                sb.append(ual.d0(R.string.backend_signout_limit_warning, uu5Var));
            } else {
                uu5Var.i0(1758538930);
            }
            uu5Var.r(false);
            String string = sb.toString();
            uu5Var.r(false);
            q(wv0Var, ual.e0(R.string.backend_signout_title, new Object[]{strN}, uu5Var), string, et5Var2, ul8.N(-1805675096, new ra0(et5Var2, et5Var, b2), uu5Var), uu5Var, i3 | 24576 | ((i2 >> 3) & 7168));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zf(wv0Var, z, z2, et5Var, et5Var2, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:27:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    /* JADX WARN: Code duplicated, block: B:30:0x006e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:34:0x011d  */
    /* JADX WARN: Code duplicated, block: B:37:0x015e  */
    /* JADX WARN: Code duplicated, block: B:38:0x017d  */
    public static void t0(hod hodVar, float f2, float f3, float f4, int i, float f5, float f6, int i2) {
        int i3;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float fH = (i2 & 32) != 0 ? k2g.H(f5) : f6;
        hodVar.getClass();
        float f15 = 0.9f;
        float f16 = 1.0f;
        float fU = 1.0f - (k2g.u(f5) * 0.9f);
        float f17 = fH * f4 * 0.3f;
        int i4 = 1;
        int[] iArr = {-1, 1};
        int i5 = 0;
        while (i5 < 2) {
            int i6 = iArr[i5];
            float f18 = (i6 * f3) + 50.0f;
            byte b2 = 8;
            if (i == i4 || i == 9 || (i == 2 && i6 == i4)) {
                i3 = i5;
                f7 = f15;
                f8 = f16;
                f9 = fU;
                hod.x(hodVar, -15001824, f4 * 0.55f, 0.0f, null, new p30(f18, f4, f2, b2), 12);
            } else {
                if (i != 4) {
                    if (i == 5 || i == 8) {
                        f10 = 0.7f;
                    } else {
                        f11 = f16;
                    }
                    if (i != 3) {
                        if (i != 7) {
                            f13 = f16;
                        } else {
                            f12 = 0.85f;
                        }
                        hodVar.r();
                        float f19 = f4 * f13;
                        float f20 = f2 + f19;
                        hodVar.s(f16, fU * f11, f18, f20);
                        f14 = f18 + f17;
                        Float fValueOf = Float.valueOf(0.0f);
                        Float fValueOf2 = Float.valueOf(0.55f);
                        Float fValueOf3 = Float.valueOf(f16);
                        Integer numValueOf = Integer.valueOf(dbg.f0(0.55f, -15001824, -9811398));
                        Number[] numberArr = new Number[6];
                        numberArr[0] = fValueOf;
                        numberArr[i4] = -15001824;
                        numberArr[2] = fValueOf2;
                        numberArr[3] = -15001824;
                        numberArr[4] = fValueOf3;
                        numberArr[5] = numValueOf;
                        ht0 ht0VarJ = hodVar.j(f18, f2 - f19, f18, f20, numberArr);
                        f7 = f15;
                        f8 = f16;
                        i3 = i5;
                        hod.e(hodVar, f14, f2, 0.72f * f4 * f13, f19, -15001824, 0.0f, ht0VarJ, 32);
                        if (i == 6) {
                            hod.v(hodVar, f14, f2 - (0.05f * f4), ((k2g.V(f5, 3, 4) * 0.15f) + f7) * 0.62f * f4, -14020, 0.0f, null, 240);
                        } else {
                            hod.b(hodVar, f14 - (0.26f * f4), f2 - (0.38f * f4), f4 * 0.28f, -1, 0.0f, null, 48);
                            hod.b(hodVar, (0.24f * f4) + f14, (f4 * 0.4f) + f2, f4 * 0.12f, -1, 0.85f, null, 32);
                        }
                        hodVar.m();
                        if (f11 < f8) {
                            f9 = fU;
                            hod.x(hodVar, -15001824, f4 * 0.4f, 0.0f, null, new jt0(f2, f4, f13, f11, f9, f18, (byte) 0), 12);
                        } else {
                            f9 = fU;
                        }
                    } else {
                        f12 = 1.2f;
                    }
                    f13 = f12;
                    hodVar.r();
                    float f110 = f4 * f13;
                    float f21 = f2 + f110;
                    hodVar.s(f16, fU * f11, f18, f21);
                    f14 = f18 + f17;
                    Float fValueOf4 = Float.valueOf(0.0f);
                    Float fValueOf5 = Float.valueOf(0.55f);
                    Float fValueOf6 = Float.valueOf(f16);
                    Integer numValueOf2 = Integer.valueOf(dbg.f0(0.55f, -15001824, -9811398));
                    Number[] numberArr2 = new Number[6];
                    numberArr2[0] = fValueOf4;
                    numberArr2[i4] = -15001824;
                    numberArr2[2] = fValueOf5;
                    numberArr2[3] = -15001824;
                    numberArr2[4] = fValueOf6;
                    numberArr2[5] = numValueOf2;
                    ht0 ht0VarJ2 = hodVar.j(f18, f2 - f110, f18, f21, numberArr2);
                    f7 = f15;
                    f8 = f16;
                    i3 = i5;
                    hod.e(hodVar, f14, f2, 0.72f * f4 * f13, f110, -15001824, 0.0f, ht0VarJ2, 32);
                    if (i == 6) {
                        hod.v(hodVar, f14, f2 - (0.05f * f4), ((k2g.V(f5, 3, 4) * 0.15f) + f7) * 0.62f * f4, -14020, 0.0f, null, 240);
                    } else {
                        hod.b(hodVar, f14 - (0.26f * f4), f2 - (0.38f * f4), f4 * 0.28f, -1, 0.0f, null, 48);
                        hod.b(hodVar, (0.24f * f4) + f14, (f4 * 0.4f) + f2, f4 * 0.12f, -1, 0.85f, null, 32);
                    }
                    hodVar.m();
                    if (f11 < f8) {
                        f9 = fU;
                        hod.x(hodVar, -15001824, f4 * 0.4f, 0.0f, null, new jt0(f2, f4, f13, f11, f9, f18, (byte) 0), 12);
                    } else {
                        f9 = fU;
                    }
                } else {
                    f10 = 0.5f;
                }
                f11 = f10;
                if (i != 3) {
                    if (i != 7) {
                        f13 = f16;
                    } else {
                        f12 = 0.85f;
                    }
                    hodVar.r();
                    float f111 = f4 * f13;
                    float f22 = f2 + f111;
                    hodVar.s(f16, fU * f11, f18, f22);
                    f14 = f18 + f17;
                    Float fValueOf7 = Float.valueOf(0.0f);
                    Float fValueOf8 = Float.valueOf(0.55f);
                    Float fValueOf9 = Float.valueOf(f16);
                    Integer numValueOf3 = Integer.valueOf(dbg.f0(0.55f, -15001824, -9811398));
                    Number[] numberArr3 = new Number[6];
                    numberArr3[0] = fValueOf7;
                    numberArr3[i4] = -15001824;
                    numberArr3[2] = fValueOf8;
                    numberArr3[3] = -15001824;
                    numberArr3[4] = fValueOf9;
                    numberArr3[5] = numValueOf3;
                    ht0 ht0VarJ3 = hodVar.j(f18, f2 - f111, f18, f22, numberArr3);
                    f7 = f15;
                    f8 = f16;
                    i3 = i5;
                    hod.e(hodVar, f14, f2, 0.72f * f4 * f13, f111, -15001824, 0.0f, ht0VarJ3, 32);
                    if (i == 6) {
                        hod.v(hodVar, f14, f2 - (0.05f * f4), ((k2g.V(f5, 3, 4) * 0.15f) + f7) * 0.62f * f4, -14020, 0.0f, null, 240);
                    } else {
                        hod.b(hodVar, f14 - (0.26f * f4), f2 - (0.38f * f4), f4 * 0.28f, -1, 0.0f, null, 48);
                        hod.b(hodVar, (0.24f * f4) + f14, (f4 * 0.4f) + f2, f4 * 0.12f, -1, 0.85f, null, 32);
                    }
                    hodVar.m();
                    if (f11 < f8) {
                        f9 = fU;
                        hod.x(hodVar, -15001824, f4 * 0.4f, 0.0f, null, new jt0(f2, f4, f13, f11, f9, f18, (byte) 0), 12);
                    } else {
                        f9 = fU;
                    }
                } else {
                    f12 = 1.2f;
                }
                f13 = f12;
                hodVar.r();
                float f112 = f4 * f13;
                float f23 = f2 + f112;
                hodVar.s(f16, fU * f11, f18, f23);
                f14 = f18 + f17;
                Float fValueOf10 = Float.valueOf(0.0f);
                Float fValueOf11 = Float.valueOf(0.55f);
                Float fValueOf12 = Float.valueOf(f16);
                Integer numValueOf4 = Integer.valueOf(dbg.f0(0.55f, -15001824, -9811398));
                Number[] numberArr4 = new Number[6];
                numberArr4[0] = fValueOf10;
                numberArr4[i4] = -15001824;
                numberArr4[2] = fValueOf11;
                numberArr4[3] = -15001824;
                numberArr4[4] = fValueOf12;
                numberArr4[5] = numValueOf4;
                ht0 ht0VarJ4 = hodVar.j(f18, f2 - f112, f18, f23, numberArr4);
                f7 = f15;
                f8 = f16;
                i3 = i5;
                hod.e(hodVar, f14, f2, 0.72f * f4 * f13, f112, -15001824, 0.0f, ht0VarJ4, 32);
                if (i == 6) {
                    hod.v(hodVar, f14, f2 - (0.05f * f4), ((k2g.V(f5, 3, 4) * 0.15f) + f7) * 0.62f * f4, -14020, 0.0f, null, 240);
                } else {
                    hod.b(hodVar, f14 - (0.26f * f4), f2 - (0.38f * f4), f4 * 0.28f, -1, 0.0f, null, 48);
                    hod.b(hodVar, (0.24f * f4) + f14, (f4 * 0.4f) + f2, f4 * 0.12f, -1, 0.85f, null, 32);
                }
                hodVar.m();
                if (f11 < f8) {
                    f9 = fU;
                    hod.x(hodVar, -15001824, f4 * 0.4f, 0.0f, null, new jt0(f2, f4, f13, f11, f9, f18, (byte) 0), 12);
                } else {
                    f9 = fU;
                }
            }
            i5 = i3 + 1;
            f15 = f7;
            f16 = f8;
            fU = f9;
            i4 = 1;
        }
    }

    public static final void u(int i, int i2, cz2 cz2Var, uu5 uu5Var, boolean z) {
        uu5Var.k0(2125674688);
        byte b2 = 2;
        int i3 = (uu5Var.h(z) ? 4 : 2) | i2;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            zz zzVarB = b00.b(z ? 1.0f : 0.0f, new tji(420, i, ol4.a), "reveal", null, uu5Var, 3072, 20);
            boolean zG = uu5Var.g(zzVarB);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                objT = new cb(zzVarB, b2);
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
            fk2.t(6, cz2Var, uu5Var, true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new a50(i, i2, cz2Var, z);
        }
    }

    public static final void v(jqh jqhVar, lqh lqhVar, hc3 hc3Var, boolean z, e4a e4aVar, cz2 cz2Var, uu5 uu5Var, int i) {
        jqh jqhVar2;
        int i2;
        uu5Var.k0(-1413720282);
        if ((i & 6) == 0) {
            jqhVar2 = jqhVar;
            i2 = (uu5Var.g(jqhVar2) ? 4 : 2) | i;
        } else {
            jqhVar2 = jqhVar;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(lqhVar) : uu5Var.i(lqhVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.i(null) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? uu5Var.g(hc3Var) : uu5Var.i(hc3Var) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.h(z) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.g(e4aVar) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 1048576 : 524288;
        }
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            String strD0 = ual.d0(R.string.tooltip_description, uu5Var);
            boolean z2 = ((i2 & 896) == 256) | ((i2 & 112) == 32 || ((i2 & 64) != 0 && uu5Var.i(lqhVar))) | ((i2 & 7168) == 2048 || ((i2 & 4096) != 0 && uu5Var.i(hc3Var))) | ((458752 & i2) == 131072);
            Object objT = uu5Var.T();
            if (z2 || objT == a13.a) {
                objT = new u01(lqhVar, hc3Var, e4aVar, b2);
                uu5Var.t0(objT);
            }
            ww.a(jqhVar2, (et5) objT, new rnb(22, z), ul8.N(-1287705660, new c6((Object) strD0, (Object) cz2Var, (byte) 10), uu5Var), uu5Var, (i2 & 14) | 3072, 0);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qf1(jqhVar, lqhVar, hc3Var, z, e4aVar, cz2Var, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void w(boolean z, lqh lqhVar, e4a e4aVar, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        boolean z2;
        sr9 sr9VarK;
        uu5Var.k0(1873232064);
        if ((i & 6) == 0) {
            i2 = (uu5Var.h(z) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? uu5Var.g(lqhVar) : uu5Var.i(lqhVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(e4aVar) ? 256 : 128;
        }
        byte b2 = 0;
        if ((i & 3072) == 0) {
            i2 |= uu5Var.h(false) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 131072 : 65536;
        }
        byte b3 = 1;
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = jn4.B(uu5Var);
                uu5Var.t0(objT);
            }
            hc3 hc3Var = (hc3) objT;
            String strD0 = ual.d0(R.string.tooltip_label, uu5Var);
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = tl8.B(Boolean.FALSE);
                uu5Var.t0(objT2);
            }
            e4a e4aVar2 = (e4a) objT2;
            byte b4 = 14;
            byte b5 = 15;
            if (z) {
                sr9 sr9VarP = pyk.p(rjg.b(rjg.b(sr9Var, lqhVar, new xf1(lqhVar, b2)), lqhVar, new xf1(lqhVar, b3)).K(new j4b(new f5(strD0, hc3Var, lqhVar, b5))), new f5(hc3Var, e4aVar2, lqhVar, b4));
                z2 = false;
                sr9VarK = ihk.k(sr9VarP, new zf1(lqhVar, e4aVar, e4aVar2, 0 == true ? 1 : 0));
            } else {
                z2 = false;
                e4aVar.setValue(Boolean.FALSE);
                sr9VarK = sr9Var;
            }
            wa9 wa9VarC = tn1.c(xe8.u, z2);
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
            fk2.t((i2 >> 15) & 14, cz2Var, uu5Var, true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new rf1(z, (Object) lqhVar, (Object) e4aVar, (Object) sr9Var, cz2Var, i, (byte) 0);
        }
    }

    public static final fw x(float[] fArr) {
        return new fw(new DashPathEffect(fArr, 0.0f));
    }

    public static Intent y(Intent intent, xgi xgiVar, int i) {
        Intent intent2 = new Intent();
        intent2.setComponent((ComponentName) xgiVar.o.t);
        intent2.setData(I(xgiVar, i, ue.q, ""));
        intent2.putExtra("ACTION_TYPE", "BROADCAST");
        intent2.putExtra("ACTION_INTENT", intent);
        return intent2;
    }

    public static final void z(final float f2, float f3, float f4, float f5, int i, int i2, hod hodVar) {
        k3b k3bVar;
        k3b k3bVar2;
        final float f6 = f4;
        Float fValueOf = Float.valueOf(0.0f);
        hodVar.getClass();
        final float fV = i == 3 ? ((-f6) * 0.35f) + (k2g.V(f5, 2, 4) * f6 * 0.06f) : 0.0f;
        int[] iArr = {-1, 1};
        int i3 = 0;
        while (i3 < 2) {
            final int i4 = iArr[i3];
            final float f7 = 50.0f + (i4 * f3);
            if (i != 5) {
                if (i == 7) {
                    k3bVar2 = new k3b(Float.valueOf((-f6) * 0.3f), Float.valueOf(0.2f * f6));
                } else if (i != 8) {
                    k3bVar = new k3b(fValueOf, fValueOf);
                } else {
                    k3bVar2 = new k3b(Float.valueOf(f6 * 0.35f), Float.valueOf((-f6) * 0.25f));
                }
                k3bVar = k3bVar2;
            } else if (i4 == 1) {
                float f8 = -f6;
                k3bVar2 = new k3b(Float.valueOf(0.25f * f8), Float.valueOf(f8 * 0.1f));
                k3bVar = k3bVar2;
            } else {
                k3bVar = new k3b(fValueOf, fValueOf);
            }
            final float fFloatValue = ((Number) k3bVar.q).floatValue();
            final float fFloatValue2 = ((Number) k3bVar.t).floatValue();
            hod.x(hodVar, i2, f6 * 0.24f, 0.0f, null, new gt5() { // from class: lt0
                @Override // defpackage.gt5
                public final Object j(Object obj) {
                    god godVar = (god) obj;
                    godVar.getClass();
                    float f9 = i4;
                    float f10 = f6;
                    float f11 = f9 * f10;
                    float f12 = f7;
                    float f13 = f2;
                    float f14 = fFloatValue;
                    float f15 = fV;
                    godVar.e(f12 - (0.75f * f11), f13 + f14 + f15);
                    float f16 = fFloatValue2;
                    godVar.h(f12, ((f14 + f16) / 2.0f) + (f13 - (f10 * 0.25f)) + f15, (f11 * 0.8f) + f12, f13 + f16 + f15);
                    return woi.a;
                }
            }, 12);
            i3++;
            f6 = f4;
        }
    }

    public abstract void G();

    public abstract void J();

    public abstract void S();

    public abstract void U(da3 da3Var);

    public abstract boolean V();

    public abstract void k0(yh yhVar);

    public abstract void l0(njc njcVar);
}
