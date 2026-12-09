package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.renderscript.RenderScript;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.InputDevice;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityManager;
import com.cinopsys.movieshows.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public abstract class rpe {
    public static RenderScript b;
    public static int c;
    public static jw6 g;
    public static jw6 h;
    public static jw6 i;
    public static jw6 j;
    public static jw6 k;
    public static final Object a = new Object();
    public static final f9g d = new f9g(18);
    public static final w25 e = new w25(Boolean.FALSE);
    public static final vbd f = new vbd((byte) 21);

    public static int A(float f2, ArrayList arrayList, float f3) {
        int i2;
        if (arrayList.isEmpty()) {
            return 0;
        }
        int size = arrayList.size();
        if (1 <= size) {
            int i3 = 1;
            i2 = 1;
            while (true) {
                int i4 = i3 < size ? i3 + 1 : i3;
                cf4 cf4Var = (cf4) ql2.X0(ql2.q1(arrayList, i3));
                float f4 = cf4Var.q;
                if (i3 < size) {
                    f4 = ((cf4) pv2.m0(cf4Var, new cf4(f3))).q;
                }
                if (cf4.b((12.0f * (i4 - 1)) + 0.0f + (B(f4) * i4) + 0.0f + 0.0f, f2) <= 0) {
                    i2 = i3;
                }
                if (i3 == size) {
                    break;
                }
                i3++;
            }
        } else {
            i2 = 1;
        }
        return (size - i2 != 1 || i2 <= 1) ? i2 : i2 - 1;
    }

    public static final float B(float f2) {
        return ((cf4) pv2.n0(new cf4((4.0f * ((int) Math.ceil(((cf4) zsk.x(new cf4(f2), new cf4(56.0f), new cf4(64.0f))).q / 4.0f))) + 0.0f), new cf4(64.0f))).q;
    }

    public static final String C(long j2, uu5 uu5Var) {
        boolean zF = uu5Var.f(j2);
        Object objT = uu5Var.T();
        if (zF || objT == a13.a) {
            gu3 gu3Var = gu3.a;
            long jA = gu3.A() - j2;
            if (jA < 0) {
                jA = 0;
            }
            objT = gu3.l(jA);
            uu5Var.t0(objT);
        }
        return (String) objT;
    }

    public static final ll0 D(String str, String str2, tv3 tv3Var) {
        wv0 wv0Var;
        if (str.equals("cinopsysapp.com")) {
            String strA1 = str2 != null ? xcg.A1(str2, '/') : null;
            if (strA1 != null) {
                switch (strA1) {
                    case "/auth/simkl":
                        wv0Var = wv0.v;
                        break;
                    case "/auth/trakt":
                        wv0Var = wv0.u;
                        break;
                    case "/auth/mdblist":
                        wv0Var = wv0.w;
                        break;
                    case "/auth/wetrakr":
                        wv0Var = wv0.x;
                        break;
                    default:
                        wv0Var = null;
                        break;
                }
            } else {
                wv0Var = null;
            }
        } else if (!str.equals("auth")) {
            wv0Var = null;
        } else if (e77.i(str2, "/callback")) {
            wv0Var = wv0.u;
        } else if (e77.i(str2, "/simkl")) {
            wv0Var = wv0.v;
        } else if (e77.i(str2, "/mdblist")) {
            wv0Var = wv0.w;
        } else {
            wv0Var = e77.i(str2, "/wetrakr") ? wv0.x : null;
        }
        if (wv0Var != null) {
            if (wv0Var == wv0.v && !e77.i(tv3Var.j("iss"), "https://simkl.com")) {
                leg.X0("Deeplink", null, "Rejected Simkl auth callback: issuer mismatch", false);
                return null;
            }
            String str3 = (String) tv3Var.j("code");
            if (str3 != null) {
                return new ll0(wv0Var, str3, (String) tv3Var.j("state"));
            }
        }
        return null;
    }

    public static final String E(Map map) {
        map.getClass();
        return ql2.R0(ql2.n1(s6.P, new pk5((byte) 12)), "", null, null, new yj0(map, (byte) 3), 30);
    }

    public static final float F(xcd xcdVar, float f2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (xcdVar.I >> 32));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (tl8.w(0.0f, Math.min(xcdVar.K.b() * 48.0f, fIntBitsToFloat), f2) / fIntBitsToFloat);
    }

    public static final float G(xcd xcdVar, float f2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (xcdVar.I & 4294967295L));
        if (Float.isNaN(fIntBitsToFloat) || fIntBitsToFloat == 0.0f) {
            return 1.0f;
        }
        return 1.0f - (tl8.w(0.0f, Math.min(xcdVar.K.b() * 24.0f, fIntBitsToFloat), f2) / fIntBitsToFloat);
    }

    public static void H() {
        Exception exc = new Exception();
        String simpleName = ihk.class.getSimpleName();
        StackTraceElement stackTraceElement = exc.getStackTrace()[0];
        new StackTraceElement("_COROUTINE.".concat(simpleName), "_", stackTraceElement.getFileName(), stackTraceElement.getLineNumber());
    }

    public static final qq3 I(String str) {
        Pattern patternCompile = Pattern.compile("[^dMy/\\-.]");
        patternCompile.getClass();
        str.getClass();
        String strReplaceAll = patternCompile.matcher(str).replaceAll("");
        strReplaceAll.getClass();
        Pattern patternCompile2 = Pattern.compile("d{1,2}");
        patternCompile2.getClass();
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("dd");
        strReplaceAll2.getClass();
        Pattern patternCompile3 = Pattern.compile("M{1,2}");
        patternCompile3.getClass();
        String strReplaceAll3 = patternCompile3.matcher(strReplaceAll2).replaceAll("MM");
        strReplaceAll3.getClass();
        Pattern patternCompile4 = Pattern.compile("y{1,4}");
        patternCompile4.getClass();
        String strReplaceAll4 = patternCompile4.matcher(strReplaceAll3).replaceAll("yyyy");
        strReplaceAll4.getClass();
        String strH1 = xcg.h1(edg.B0(strReplaceAll4, "My", "M/y", false), ".");
        Pattern patternCompile5 = Pattern.compile("[/\\-.]");
        patternCompile5.getClass();
        Matcher matcher = patternCompile5.matcher(strH1);
        matcher.getClass();
        ol8 ol8VarO = s06.O(matcher, 0, strH1);
        ol8VarO.getClass();
        kl8 kl8VarD = ol8VarO.c.d(0);
        kl8VarD.getClass();
        return new qq3(strH1, kl8VarD.a.charAt(0));
    }

    public static rx1 J(int i2) {
        jr5 jr5Var = jr5.k;
        float fN = f81.n((i2 >> 16) & 255);
        float fN2 = f81.n((i2 >> 8) & 255);
        float fN3 = f81.n(i2 & 255);
        double[][] dArr = f81.i;
        double d2 = fN;
        double[] dArr2 = dArr[0];
        double d3 = fN2;
        double d4 = fN3;
        double d5 = (dArr2[2] * d4) + (dArr2[1] * d3) + (dArr2[0] * d2);
        double[] dArr3 = dArr[1];
        double d6 = (dArr3[2] * d4) + (dArr3[1] * d3) + (dArr3[0] * d2);
        double[] dArr4 = dArr[2];
        float[] fArr = {(float) d5, (float) d6, (float) ((d4 * dArr4[2]) + (d3 * dArr4[1]) + (d2 * dArr4[0]))};
        float[][] fArr2 = f81.f;
        float f2 = fArr[0];
        float[] fArr3 = fArr2[0];
        float f3 = fArr3[0] * f2;
        float f4 = fArr[1];
        float f5 = (fArr3[1] * f4) + f3;
        float f6 = fArr[2];
        float f7 = (fArr3[2] * f6) + f5;
        float[] fArr4 = fArr2[1];
        float f8 = (fArr4[2] * f6) + (fArr4[1] * f4) + (fArr4[0] * f2);
        float[] fArr5 = fArr2[2];
        float f9 = (f6 * fArr5[2]) + (f4 * fArr5[1]) + (f2 * fArr5[0]);
        float[] fArr6 = jr5Var.g;
        float f10 = jr5Var.e;
        float f11 = jr5Var.b;
        float f12 = fArr6[0] * f7;
        float f13 = fArr6[1] * f8;
        float f14 = fArr6[2] * f9;
        float f15 = jr5Var.h;
        float fPow = (float) Math.pow((Math.abs(f12) * f15) / 100.0f, 0.41999998688697815d);
        float fPow2 = (float) Math.pow((Math.abs(f13) * f15) / 100.0f, 0.41999998688697815d);
        float fPow3 = (float) Math.pow((Math.abs(f14) * f15) / 100.0f, 0.41999998688697815d);
        float fSignum = ((Math.signum(f12) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f13) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f14) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        float f16 = ((((-12.0f) * fSignum2) + (fSignum * 11.0f)) + fSignum3) / 11.0f;
        float f17 = ((fSignum + fSignum2) - (fSignum3 * 2.0f)) / 9.0f;
        float f18 = fSignum2 * 20.0f;
        float f19 = ((21.0f * fSignum3) + ((fSignum * 20.0f) + f18)) / 20.0f;
        float f20 = (((fSignum * 40.0f) + f18) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f17, f16)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f21 = fAtan2;
        float f22 = (f21 * 3.1415927f) / 180.0f;
        float fPow4 = ((float) Math.pow((f20 * jr5Var.c) / f11, f10 * jr5Var.j)) * 100.0f;
        float fPow5 = ((float) Math.pow(((((((((float) Math.cos((((((double) f21) < 20.14d ? 360.0f + f21 : f21) * 3.1415927f) / 180.0f) + 2.0f)) + 3.8f) * 0.25f) * 3846.1538f) * jr5Var.f) * jr5Var.d) * ((float) Math.sqrt((f17 * f17) + (f16 * f16)))) / (f19 + 0.305f), 0.8999999761581421d)) * ((float) Math.pow(1.64f - ((float) Math.pow(0.28999999165534973d, jr5Var.a)), 0.7300000190734863d)) * ((float) Math.sqrt(fPow4 / 100.0f));
        float f23 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((jr5Var.i * fPow5 * 0.0228f) + 1.0f)) * 43.85965f;
        double d7 = f22;
        return new rx1(f21, fPow5, fPow4, f23, fLog * ((float) Math.cos(d7)), fLog * ((float) Math.sin(d7)));
    }

    public static rx1 K(float f2, float f3, float f4) {
        float f5 = (1.7f * f2) / ((0.007f * f2) + 1.0f);
        float fLog = ((float) Math.log((((double) (jr5.k.i * f3)) * 0.0228d) + 1.0d)) * 43.85965f;
        double d2 = (3.1415927f * f4) / 180.0f;
        return new rx1(f4, f3, f2, f5, fLog * ((float) Math.cos(d2)), fLog * ((float) Math.sin(d2)));
    }

    public static final jw6 L() {
        jw6 jw6Var = j;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Autorenew", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(12.0f, 6.0f);
        q6bVar.o(3.0f);
        q6bVar.i(4.0f, -4.0f);
        q6bVar.i(-4.0f, -4.0f);
        q6bVar.o(3.0f);
        q6bVar.e(-4.42f, 0.0f, -8.0f, 3.58f, -8.0f, 8.0f);
        q6bVar.e(0.0f, 1.57f, 0.46f, 3.03f, 1.24f, 4.26f);
        q6bVar.h(6.7f, 14.8f);
        q6bVar.e(-0.45f, -0.83f, -0.7f, -1.79f, -0.7f, -2.8f);
        q6bVar.e(0.0f, -3.31f, 2.69f, -6.0f, 6.0f, -6.0f);
        lra.y(q6bVar, 18.76f, 7.74f, 17.3f, 9.2f);
        q6bVar.e(0.44f, 0.84f, 0.7f, 1.79f, 0.7f, 2.8f);
        q6bVar.e(0.0f, 3.31f, -2.69f, 6.0f, -6.0f, 6.0f);
        q6bVar.o(-3.0f);
        q6bVar.i(-4.0f, 4.0f);
        q6bVar.i(4.0f, 4.0f);
        q6bVar.o(-3.0f);
        q6bVar.e(4.42f, 0.0f, 8.0f, -3.58f, 8.0f, -8.0f);
        q6bVar.e(0.0f, -1.57f, -0.46f, -3.03f, -1.24f, -4.26f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        j = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 M() {
        jw6 jw6Var = k;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.BarChart", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        ArrayList arrayList = new ArrayList(32);
        arrayList.add(new x6b(4.0f, 9.0f));
        arrayList.add(new d7b(4.0f));
        arrayList.add(new j7b(11.0f));
        arrayList.add(new d7b(-4.0f));
        t6b t6bVar = t6b.c;
        arrayList.add(t6bVar);
        iw6.a(iw6Var, arrayList, 0, h1gVar);
        h1g h1gVar2 = new h1g(-72057594037927936L);
        ArrayList arrayList2 = new ArrayList(32);
        arrayList2.add(new x6b(16.0f, 13.0f));
        arrayList2.add(new d7b(4.0f));
        arrayList2.add(new j7b(7.0f));
        arrayList2.add(new d7b(-4.0f));
        arrayList2.add(t6bVar);
        iw6.a(iw6Var, arrayList2, 0, h1gVar2);
        h1g h1gVar3 = new h1g(-72057594037927936L);
        ArrayList arrayList3 = new ArrayList(32);
        arrayList3.add(new x6b(10.0f, 4.0f));
        arrayList3.add(new d7b(4.0f));
        arrayList3.add(new j7b(16.0f));
        arrayList3.add(new d7b(-4.0f));
        arrayList3.add(t6bVar);
        iw6.a(iw6Var, arrayList3, 0, h1gVar3);
        jw6 jw6VarB = iw6Var.b();
        k = jw6VarB;
        return jw6VarB;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0042 A[Catch: all -> 0x00b1, TryCatch #0 {, blocks: (B:4:0x0010, B:6:0x001b, B:8:0x0021, B:10:0x0029, B:12:0x0035, B:18:0x0042, B:19:0x0044, B:16:0x003c, B:21:0x0046, B:22:0x0049), top: B:57:0x0010 }] */
    public static ColorStateList N(Context context, int i2) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        jbd jbdVar;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        kbd kbdVar = new kbd(resources, theme);
        synchronized (mbd.c) {
            SparseArray sparseArray = (SparseArray) mbd.b.get(kbdVar);
            colorStateListA = null;
            if (sparseArray == null || sparseArray.size() <= 0 || (jbdVar = (jbd) sparseArray.get(i2)) == null) {
                colorStateList = null;
            } else {
                if (jbdVar.b.equals(resources.getConfiguration())) {
                    int i3 = jbdVar.c;
                    if (theme == null) {
                        if (i3 == 0) {
                            colorStateList = jbdVar.a;
                        }
                    } else if (i3 == theme.hashCode()) {
                        colorStateList = jbdVar.a;
                    }
                }
                sparseArray.remove(i2);
                colorStateList = null;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = mbd.a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i2, typedValue, true);
        int i4 = typedValue.type;
        if (i4 < 28 || i4 > 31) {
            try {
                colorStateListA = jn2.a(resources, resources.getXml(i2), theme);
            } catch (Exception e2) {
                Log.w("ResourcesCompat", "Failed to inflate ColorStateList, leaving it to the framework", e2);
            }
        }
        if (colorStateListA == null) {
            return resources.getColorStateList(i2, theme);
        }
        synchronized (mbd.c) {
            WeakHashMap weakHashMap = mbd.b;
            SparseArray sparseArray2 = (SparseArray) weakHashMap.get(kbdVar);
            if (sparseArray2 == null) {
                sparseArray2 = new SparseArray();
                weakHashMap.put(kbdVar, sparseArray2);
            }
            sparseArray2.append(i2, new jbd(colorStateListA, kbdVar.a.getConfiguration(), theme));
        }
        return colorStateListA;
    }

    public static Drawable O(Context context, int i2) {
        return hbd.c().d(context, i2);
    }

    public static final MotionEvent P(iv ivVar) {
        return (MotionEvent) ivVar.c;
    }

    public static final int Q(MotionEvent motionEvent) {
        if (!motionEvent.isFromSource(2097152)) {
            ds.i("MotionEvent must be a touch navigation source");
            return 0;
        }
        InputDevice device = motionEvent.getDevice();
        if (device != null) {
            InputDevice.MotionRange motionRange = device.getMotionRange(0);
            InputDevice.MotionRange motionRange2 = device.getMotionRange(1);
            if (motionRange == null || motionRange2 != null) {
                if (motionRange2 != null && motionRange == null) {
                    return 2;
                }
                if (motionRange != null && motionRange2 != null) {
                    float range = motionRange.getRange();
                    float range2 = motionRange2.getRange();
                    if (range <= range2 || (range2 != 0.0f && range / range2 < 5.0f)) {
                        if (range2 > range && (range == 0.0f || range2 / range >= 5.0f)) {
                            return 2;
                        }
                    }
                }
            }
            return 1;
        }
        return 0;
    }

    public static final String R(x5 x5Var, uu5 uu5Var) {
        int i2;
        x5Var.getClass();
        if (!(x5Var instanceof v5)) {
            if (!(x5Var instanceof w5)) {
                throw q8k.g(80033087, uu5Var, false);
            }
            uu5Var.i0(80042509);
            uu5Var.r(false);
            return ((w5) x5Var).q;
        }
        uu5Var.i0(80034353);
        int iOrdinal = ((v5) x5Var).ordinal();
        if (iOrdinal == 0) {
            i2 = R.string.watch_provider_free;
        } else if (iOrdinal == 1) {
            i2 = R.string.vip;
        } else {
            if (iOrdinal != 2) {
                qp3.c();
                return null;
            }
            i2 = R.string.backend_tier_pro;
        }
        String strD0 = ual.d0(i2, uu5Var);
        uu5Var.r(false);
        return strD0;
    }

    public static final Integer S(a9h a9hVar) {
        int iOrdinal = a9hVar.ordinal();
        if (iOrdinal == 0) {
            return Integer.valueOf(R.string.backend_tile_state_syncing);
        }
        if (iOrdinal == 1) {
            return Integer.valueOf(R.string.backend_tile_state_device_only);
        }
        if (iOrdinal == 2) {
            return null;
        }
        if (iOrdinal == 3) {
            return Integer.valueOf(R.string.backend_tile_state_not_connected);
        }
        if (iOrdinal == 4) {
            return Integer.valueOf(R.string.backend_tile_state_expired);
        }
        if (iOrdinal == 5) {
            return Integer.valueOf(R.string.backend_tile_state_review);
        }
        qp3.c();
        return null;
    }

    public static final b40 T(String str, x5 x5Var, uu5 uu5Var, int i2) {
        String str2;
        str.getClass();
        if (x5Var == null) {
            uu5Var.i0(1314024212);
            uu5Var.r(false);
            str2 = null;
        } else {
            uu5Var.i0(-788896115);
            String strR = R(x5Var, uu5Var);
            uu5Var.r(false);
            str2 = strR;
        }
        f2g f2gVar = new f2g(((pl8) uu5Var.k(sl8.a)).a.s, qt.C(12.5d), po5.x, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65528);
        z30 z30Var = new z30();
        z30Var.d(str);
        if (str2 != null) {
            int i3 = z30Var.i(f2gVar);
            try {
                z30Var.d(" · ".concat(str2));
            } finally {
                z30Var.g(i3);
            }
        }
        return z30Var.j();
    }

    public static final ztk U(xqd xqdVar) {
        return new ztk((Object) ViewConfiguration.get(yy1.y0(xqdVar).getContext()), (byte) 4);
    }

    public static final List V(w2 w2Var) {
        w2Var.getClass();
        return w2Var.b() > 1 ? ql2.H0(w2Var) : w2Var;
    }

    public static final boolean W(long j2) {
        return j2 != 16 && wl2.d(j2) > 0.0f && wl2.d(j2) < 0.9f;
    }

    public static final List X(w2 w2Var, uc2 uc2Var) {
        w2Var.getClass();
        uc2Var.getClass();
        return e77.i(ql2.T0(w2Var), uc2Var) ? w2Var : ql2.g1(w2Var, uc2Var);
    }

    public static final r78 Y(int i2, int i3, uu5 uu5Var) {
        byte b2 = 0;
        byte b3 = 1;
        boolean z = (i3 & 4) != 0;
        Object systemService = ((Context) uu5Var.k(st.b)).getSystemService("accessibility");
        systemService.getClass();
        Object obj = (AccessibilityManager) systemService;
        boolean z2 = ((((i2 & 14) ^ 6) > 4 && uu5Var.h(true)) || (i2 & 6) == 4) | ((((i2 & 112) ^ 48) > 32 && uu5Var.h(true)) || (i2 & 48) == 32) | ((((i2 & 896) ^ 384) > 256 && uu5Var.h(z)) || (i2 & 384) == 256);
        Object objT = uu5Var.T();
        Object obj2 = a13.a;
        if (z2 || objT == obj2) {
            objT = new r78(true, true, z);
            uu5Var.t0(objT);
        }
        r78 r78Var = (r78) objT;
        ns7 ns7Var = (ns7) uu5Var.k(ua8.a);
        boolean zG = uu5Var.g(r78Var) | uu5Var.i(obj);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == obj2) {
            objT2 = new z(r78Var, obj, b3);
            uu5Var.t0(objT2);
        }
        gt5 gt5Var = (gt5) objT2;
        boolean zG2 = uu5Var.g(r78Var) | uu5Var.i(obj);
        Object objT3 = uu5Var.T();
        if (zG2 || objT3 == obj2) {
            objT3 = new e5(r78Var, obj, b2);
            uu5Var.t0(objT3);
        }
        r(ns7Var, gt5Var, (et5) objT3, uu5Var, 0);
        return r78Var;
    }

    public static final int Z(float f2, ArrayList arrayList, float f3, uu5 uu5Var, int i2) {
        float fB = ff4.b(((lp7) ((c9k) uu5Var.k(x13.q))).a());
        List listA0 = a0(arrayList, uu5Var);
        zd zdVar = (zd) ql2.K0(a0(bn1.N(bn1.O(ual.d0(R.string.more, uu5Var), ual.d0(R.string.less, uu5Var))), uu5Var));
        boolean zD = uu5Var.d(fB) | uu5Var.d(f2) | uu5Var.g(listA0) | uu5Var.g(zdVar) | ((((i2 & 896) ^ 384) > 256 && uu5Var.d(f3)) || (i2 & 384) == 256);
        Object objT = uu5Var.T();
        if (zD || objT == a13.a) {
            float f4 = (((cf4) pv2.n0(new cf4(fB), new cf4(f3))).q - ((f2 * 2.0f) + 0.0f)) + 0.0f;
            ArrayList arrayList2 = new ArrayList(rl2.t0(listA0, 10));
            Iterator it = listA0.iterator();
            while (it.hasNext()) {
                arrayList2.add(new cf4(((zd) it.next()).a));
            }
            objT = Integer.valueOf(A(f4, arrayList2, zdVar.a));
            uu5Var.t0(objT);
        }
        return ((Number) objT).intValue();
    }

    public static final void a(List list, sr9 sr9Var, uu5 uu5Var, int i2) {
        int i3;
        uu5 uu5Var2;
        f0d f0dVarW;
        pd pdVar;
        list.getClass();
        uu5Var.k0(-2122870364);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? uu5Var.g(list) : uu5Var.i(list) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        byte b2 = 0;
        byte b3 = 1;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            if (list.isEmpty()) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                } else {
                    pdVar = new pd(list, sr9Var, i2, b2);
                }
            } else {
                Object[] objArr = new Object[0];
                Object objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = new y5((byte) 22);
                    uu5Var.t0(objT);
                }
                uu5Var2 = uu5Var;
                qt.a(ttf.f(sr9Var, 1.0f), null, ul8.N(1062595470, new qd(list, (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48), b2), uu5Var), uu5Var2, 3072, 6);
            }
            f0dVarW.d = pdVar;
        }
        uu5Var2 = uu5Var;
        uu5Var2.b0();
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            pdVar = new pd(list, sr9Var, i2, b3);
            f0dVarW.d = pdVar;
        }
    }

    public static final List a0(List list, uu5 uu5Var) {
        Float fValueOf;
        cf4 cf4Var;
        Integer numValueOf;
        boolean zG = uu5Var.g(list);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (zG || objT == obj) {
            objT = rl2.u0(list);
            uu5Var.t0(objT);
        }
        List list2 = (List) objT;
        list2.getClass();
        int size = 0;
        c5h c5hVarS = zsk.S(0, 1, uu5Var);
        w04 w04Var = (w04) uu5Var.k(x13.e);
        eh7 eh7Var = (eh7) uu5Var.k(x13.j);
        t5h t5hVarA = t5h.a(hoe.x(uu5Var), 0L, 0L, po5.y, null, 0L, null, 0L, null, null, 0, 16777211);
        boolean zG2 = uu5Var.g(list2) | uu5Var.g(t5hVarA) | uu5Var.g(w04Var) | uu5Var.e(eh7Var.ordinal());
        Object objT2 = uu5Var.T();
        Object obj2 = objT2;
        if (zG2 || objT2 == obj) {
            int iN0 = w04Var.N0(64.0f);
            ArrayList arrayList = new ArrayList(rl2.t0(list2, 10));
            Iterator it = list2.iterator();
            ArrayList arrayList2 = arrayList;
            while (it.hasNext()) {
                ArrayList arrayList3 = arrayList2;
                int i2 = iN0;
                u4h u4hVarA = c5h.a(c5hVarS, (String) it.next(), t5hVarA, true, 2, h63.b(0, iN0, 0, 0, 13), eh7Var, w04Var, 1792);
                int i3 = u4hVarA.b.f;
                t47 t47Var = (t47) zsk.b0(0, i3).iterator();
                if (t47Var.u) {
                    int iNextInt = t47Var.nextInt();
                    float fI = u4hVarA.i(iNextInt) - u4hVarA.h(iNextInt);
                    while (t47Var.u) {
                        int iNextInt2 = t47Var.nextInt();
                        fI = Math.max(fI, u4hVarA.i(iNextInt2) - u4hVarA.h(iNextInt2));
                    }
                    fValueOf = Float.valueOf(fI);
                } else {
                    fValueOf = null;
                }
                float fK0 = w04Var.k0((float) Math.ceil(fValueOf != null ? fValueOf.floatValue() : 0.0f));
                if (i3 < 1) {
                    i3 = 1;
                }
                arrayList3.add(new zd(i3, fK0));
                arrayList2 = arrayList3;
                iN0 = i2;
            }
            uu5Var.t0(arrayList2);
            obj2 = arrayList2;
        }
        List list3 = (List) obj2;
        boolean zG3 = uu5Var.g(list) | uu5Var.g(list3);
        Object objT3 = uu5Var.T();
        Object obj3 = objT3;
        if (zG3 || objT3 == obj) {
            ArrayList arrayList4 = new ArrayList(rl2.t0(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                List list4 = (List) it2.next();
                List listSubList = list3.subList(size, list4.size() + size);
                size += list4.size();
                Iterator it3 = listSubList.iterator();
                if (it3.hasNext()) {
                    cf4Var = new cf4(((zd) it3.next()).a);
                    while (it3.hasNext()) {
                        cf4 cf4Var2 = new cf4(((zd) it3.next()).a);
                        if (cf4Var.compareTo(cf4Var2) < 0) {
                            cf4Var = cf4Var2;
                        }
                    }
                } else {
                    cf4Var = null;
                }
                float f2 = cf4Var != null ? cf4Var.q : 0.0f;
                Iterator it4 = listSubList.iterator();
                if (it4.hasNext()) {
                    numValueOf = Integer.valueOf(((zd) it4.next()).b);
                    while (it4.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((zd) it4.next()).b);
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                } else {
                    numValueOf = null;
                }
                arrayList4.add(new zd(numValueOf != null ? numValueOf.intValue() : 1, f2));
            }
            uu5Var.t0(arrayList4);
            obj3 = arrayList4;
        }
        return (List) obj3;
    }

    public static final void b(jw6 jw6Var, String str, et5 et5Var, boolean z, boolean z2, Integer num, uu5 uu5Var, int i2) {
        long j2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-35741547);
        int i3 = i2 | (uu5Var2.g(jw6Var) ? 4 : 2) | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024) | (uu5Var2.h(z2) ? 16384 : 8192) | (uu5Var2.h(false) ? 131072 : 65536) | (uu5Var2.g(num) ? 1048576 : 524288);
        if (uu5Var2.Y(i3 & 1, (599187 & i3) != 599186)) {
            if (z) {
                uu5Var2.i0(375730356);
                j2 = akd.n(uu5Var2).a;
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(375792914);
                j2 = akd.n(uu5Var2).q;
                uu5Var2.r(false);
            }
            zz zzVarA = lsf.a(j2, ayc.o0(200, 0, null, 6), "actionListRowContentColor", uu5Var2, 384, 8);
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ = ttf.j(ttf.f(pr9Var, 1.0f), 48.0f, 0.0f, 2);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            sr9 sr9VarG0 = leg.G0(ayc.p(sr9VarJ, (c3a) objT, sfd.a(true, 0.0f, 0L, null, 254), z2, null, new hgd(0), et5Var, 8), 16.0f, 12.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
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
            rs6.a(jw6Var, null, ttf.p(pr9Var, 24.0f), ((wl2) zzVarA.getValue()).a, uu5Var, (i3 & 14) | 48, 0);
            ayc.k(uu5Var, ttf.t(pr9Var, 12.0f));
            t5h t5hVar = akd.o(uu5Var).k;
            r4h.b(str, new xj7(1.0f, true), ((wl2) zzVarA.getValue()).a, null, 0L, null, z ? po5.y : po5.x, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, (i3 >> 3) & 14, 24960, 110520);
            uu5Var2 = uu5Var;
            if (num == null || num.intValue() <= 0) {
                uu5Var2.i0(782964809);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(782730976);
                r4h.b(hoe.C(num.intValue()), null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, akd.o(uu5Var2).n, uu5Var, 0, 24576, 114682);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new vd(jw6Var, str, et5Var, z, z2, num, i2);
        }
    }

    public static final f10 b0(jhd jhdVar, id5 id5Var, uu5 uu5Var) {
        boolean zG = uu5Var.g(id5Var);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (zG || objT == obj) {
            objT = new h10(jhdVar, id5Var);
            uu5Var.t0(objT);
        }
        h10 h10Var = (h10) objT;
        boolean zG2 = uu5Var.g(h10Var) | uu5Var.g(jhdVar);
        Object objT2 = uu5Var.T();
        if (zG2 || objT2 == obj) {
            objT2 = new a0((byte) 5, (ja3) null, (Object) h10Var, (Object) jhdVar);
            uu5Var.t0(objT2);
        }
        jn4.i(jhdVar, h10Var, (ut5) objT2, uu5Var);
        boolean zG3 = uu5Var.g(h10Var);
        Object objT3 = uu5Var.T();
        if (zG3 || objT3 == obj) {
            objT3 = new f10(h10Var);
            uu5Var.t0(objT3);
        }
        return (f10) objT3;
    }

    public static final void c(et5 et5Var, cz2 cz2Var, sr9 sr9Var, cz2 cz2Var2, cz2 cz2Var3, cz2 cz2Var4, fje fjeVar, long j2, long j3, long j4, long j5, v64 v64Var, uu5 uu5Var, int i2, int i3) {
        et5 et5Var2;
        int i4;
        cz2 cz2Var5;
        sr9 sr9Var2;
        v64 v64Var2;
        fje fjeVar2;
        long j6;
        long j7;
        long j8;
        int i5;
        int i6;
        long jE;
        long j9;
        long jE2;
        uu5Var.k0(94478519);
        if ((i2 & 6) == 0) {
            et5Var2 = et5Var;
            i4 = (uu5Var.i(et5Var2) ? 4 : 2) | i2;
        } else {
            et5Var2 = et5Var;
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            cz2Var5 = cz2Var;
            i4 |= uu5Var.i(cz2Var5) ? 32 : 16;
        } else {
            cz2Var5 = cz2Var;
        }
        if ((i2 & 384) == 0) {
            sr9Var2 = sr9Var;
            i4 |= uu5Var.g(sr9Var2) ? 256 : 128;
        } else {
            sr9Var2 = sr9Var;
        }
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var.i(cz2Var2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= uu5Var.i(null) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= uu5Var.i(cz2Var3) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= uu5Var.i(cz2Var4) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= uu5Var.f(j2) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= 268435456;
        }
        int i7 = (i3 & 6) == 0 ? i3 | 2 : i3;
        if ((i3 & 48) == 0) {
            i7 |= 16;
        }
        if ((i3 & 384) == 0) {
            i7 |= uu5Var.d(0.0f) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            v64Var2 = v64Var;
            i7 |= uu5Var.g(v64Var2) ? 2048 : 1024;
        } else {
            v64Var2 = v64Var;
        }
        int i8 = i7;
        if (uu5Var.Y(i4 & 1, ((306783379 & i4) == 306783378 && (i8 & 1171) == 1170) ? false : true)) {
            uu5Var.d0();
            if ((i2 & 1) == 0 || uu5Var.D()) {
                fje fjeVarB = kje.b(1, uu5Var);
                long jE3 = dn2.e(30, uu5Var);
                i5 = i4 & (-1908408321);
                fjeVar = fjeVarB;
                i6 = i8 & (-127);
                jE = dn2.e(17, uu5Var);
                j9 = jE3;
                jE2 = dn2.e(18, uu5Var);
            } else {
                uu5Var.b0();
                i5 = i4 & (-1908408321);
                i6 = i8 & (-127);
                j9 = j3;
                jE = j4;
                jE2 = j5;
            }
            fje fjeVar3 = fjeVar;
            uu5Var.s();
            pm.c(et5Var2, cz2Var5, sr9Var2, cz2Var2, cz2Var3, cz2Var4, fjeVar3, j2, j9, jE, jE2, v64Var2, uu5Var, i5 & 2147483646, i6 & 8190);
            fjeVar2 = fjeVar3;
            j8 = jE2;
            j7 = jE;
            j6 = j9;
        } else {
            uu5Var.b0();
            fjeVar2 = fjeVar;
            j6 = j3;
            j7 = j4;
            j8 = j5;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new jm(et5Var, cz2Var, sr9Var, cz2Var2, cz2Var3, cz2Var4, fjeVar2, j2, j6, j7, j8, v64Var, i2, i3, (byte) 1);
        }
    }

    public static final e4a c0(uu5 uu5Var) {
        gu3 gu3Var = gu3.a;
        Long lValueOf = Long.valueOf(gu3.A());
        Object objT = uu5Var.T();
        if (objT == a13.a) {
            objT = new fj(2, null);
            uu5Var.t0(objT);
        }
        return v76.R(lValueOf, (ut5) objT, uu5Var, 0);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x023c  */
    /* JADX WARN: Code duplicated, block: B:103:0x026e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0275  */
    /* JADX WARN: Code duplicated, block: B:107:0x0286  */
    /* JADX WARN: Code duplicated, block: B:111:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:117:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:125:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:127:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:128:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:131:0x030c  */
    /* JADX WARN: Code duplicated, block: B:133:0x0311  */
    /* JADX WARN: Code duplicated, block: B:136:0x0318  */
    /* JADX WARN: Code duplicated, block: B:138:0x031c  */
    /* JADX WARN: Code duplicated, block: B:141:0x0325  */
    /* JADX WARN: Code duplicated, block: B:145:0x0335  */
    /* JADX WARN: Code duplicated, block: B:148:0x0393  */
    /* JADX WARN: Code duplicated, block: B:150:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:151:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:153:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:158:0x040c  */
    /* JADX WARN: Code duplicated, block: B:160:0x0414  */
    /* JADX WARN: Code duplicated, block: B:161:0x0416  */
    /* JADX WARN: Code duplicated, block: B:74:0x014a  */
    /* JADX WARN: Code duplicated, block: B:79:0x0154  */
    /* JADX WARN: Code duplicated, block: B:85:0x017e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0190  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:91:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:96:0x020a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0238  */
    public static final void d(final hw0 hw0Var, final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final long j2, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, sr9 sr9Var, uu5 uu5Var, final int i2) {
        sr9 sr9Var2;
        String strD0;
        String str;
        String str2;
        String str3;
        boolean z6;
        String strE0;
        boolean z7;
        String strL;
        String str4;
        boolean z8;
        float f2;
        boolean z9;
        za7 za7Var;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        e00 e00Var4;
        x5 x5VarV;
        gu3 gu3Var;
        Object objT;
        jy1 jy1Var;
        boolean zG;
        Object objT2;
        boolean z10;
        String str5;
        String str6;
        String str7;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        uu5 uu5Var2 = uu5Var;
        wv0 wv0Var = hw0Var.a;
        boolean z15 = hw0Var.d;
        boolean z16 = hw0Var.b;
        uu5Var2.k0(707294456);
        int i3 = i2 | (uu5Var2.i(hw0Var) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.h(z2) ? 256 : 128) | (uu5Var2.h(z3) ? 2048 : 1024) | (uu5Var2.h(z4) ? 16384 : 8192) | (uu5Var2.h(z5) ? 131072 : 65536) | (uu5Var2.f(j2) ? 1048576 : 524288) | (uu5Var2.i(et5Var) ? 8388608 : 4194304) | (uu5Var2.i(et5Var2) ? 67108864 : 33554432) | (uu5Var2.i(et5Var3) ? 536870912 : 268435456);
        if (uu5Var2.Y(i3 & 1, (i3 & 306783379) != 306783378)) {
            int i4 = hw0Var.i;
            int i5 = hw0Var.m;
            ykg ykgVar = new ykg(wv0Var);
            long jT = c6e.T(ykgVar);
            a9h a9hVarX0 = c6e.x0(hw0Var, z);
            z3g z3gVar = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
            y8h y8hVarF0 = f0(z, jT, uu5Var2);
            String strN = e77.n(wv0Var, uu5Var2);
            a9h a9hVar = a9h.q;
            boolean z17 = (a9hVarX0 == a9hVar && z2) || z4;
            if (z4) {
                strD0 = cg5.l(uu5Var2, 1105164587, R.string.backend_tile_state_syncing, uu5Var2, false);
            } else if (z3) {
                strD0 = cg5.l(uu5Var2, 1105166772, R.string.backend_set_as_active_disabled_hint, uu5Var2, false);
            } else {
                if (a9hVarX0 == a9hVar) {
                    uu5Var2.i0(-99469979);
                    uu5Var2.r(false);
                    str = null;
                } else {
                    uu5Var2.i0(-99429616);
                    Integer numS = S(a9hVarX0);
                    if (numS == null) {
                        uu5Var2.i0(-99429617);
                        uu5Var2.r(false);
                        strD0 = null;
                    } else {
                        uu5Var2.i0(-99429616);
                        strD0 = ual.d0(numS.intValue(), uu5Var2);
                        uu5Var2.r(false);
                    }
                    uu5Var2.r(false);
                }
                str2 = hw0Var.e;
                if (str2 == null && z16 && !xcg.X0(str2)) {
                    str3 = str2;
                } else {
                    str3 = null;
                }
                if (z || z16 || z15) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                strE0 = ual.e0(R.string.backend_tile_pending, new Object[]{Integer.valueOf(i4)}, uu5Var2);
                if (z5 || !hw0Var.b()) {
                    z7 = false;
                    uu5Var2.i0(-99079131);
                    uu5Var2.r(false);
                    strL = null;
                } else {
                    z7 = false;
                    strL = cg5.l(uu5Var2, 1105180965, R.string.backend_tile_copying, uu5Var2, false);
                }
                if (i5 > 0) {
                    uu5Var2.i0(1105184278);
                    String strE1 = ual.e0(R.string.backend_tile_not_saved, new Object[]{Integer.valueOf(i5)}, uu5Var2);
                    uu5Var2.r(z7);
                    str4 = strE1;
                } else {
                    uu5Var2.i0(-98960091);
                    uu5Var2.r(z7);
                    str4 = null;
                }
                pr9 pr9Var = pr9.q;
                z8 = z6;
                sr9Var2 = pr9Var;
                sr9 sr9VarI0 = u6e.i0(ual.d(v76.w(dtk.g(h8e.k(ttf.f(pr9Var, 1.0f), z3 ? 0.5f : 1.0f), z3gVar), y8hVarF0.a, qt.e), y8hVarF0.c, y8hVarF0.b, z3gVar), z, false, new hgd(0), et5Var, 10);
                if (!z16 || z15) {
                    f2 = 4.0f;
                } else {
                    f2 = 14.0f;
                }
                sr9 sr9VarI1 = leg.I0(14.0f, 8.0f, f2, 8.0f, sr9VarI0);
                xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarI1);
                u03.d.getClass();
                uu5Var2.m0();
                z9 = uu5Var2.T;
                za7Var = ci7.l0;
                if (z9) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                e00Var = akd.y;
                tl8.P(e00Var, uu5Var2, xhdVarA);
                e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var2, scbVarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var2, numValueOf);
                tl8.K(uu5Var2);
                e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var2, sr9VarF0);
                a7e.n(ykgVar, 32.0f, uu5Var2, 48);
                ayc.k(uu5Var2, ttf.t(sr9Var2, 12.0f));
                if (z16) {
                    x5VarV = c6e.V(hw0Var.h);
                } else {
                    x5VarV = null;
                }
                Long lW0 = c6e.w0(hw0Var, j2);
                gu3Var = gu3.a;
                objT = uu5Var2.T();
                x5 x5Var = x5VarV;
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = new un(1, gu3Var, gu3.class, "formatRelativePast", "formatRelativePast(J)Ljava/lang/String;", 0, (byte) 4);
                    uu5Var2.t0(objT);
                }
                gt5 gt5Var = (gt5) ((fu5) objT);
                zG = uu5Var2.g(strE0);
                objT2 = uu5Var2.T();
                if (zG || objT2 == jy1Var) {
                    objT2 = new u6(strE0, (byte) 12);
                    uu5Var2.t0(objT2);
                }
                gt5 gt5Var2 = (gt5) objT2;
                gt5Var.getClass();
                gt5Var2.getClass();
                if (a9hVarX0 != a9hVar || a9hVarX0 == a9h.u) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 || lW0 == null) {
                    str5 = null;
                } else {
                    str5 = (String) gt5Var.j(lW0);
                }
                if (z10 || i4 <= 0) {
                    str6 = null;
                } else {
                    str6 = (String) gt5Var2.j(Integer.valueOf(i4));
                }
                if (z10) {
                    str7 = str4;
                } else {
                    str7 = null;
                    strL = null;
                }
                String strR0 = ql2.R0(ze0.M0(new String[]{str3, str7, str, strL, str5, str6}), " · ", null, null, null, 62);
                if (a9hVarX0 == a9h.w) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (a9hVarX0 == a9h.x) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                z(strN, x5Var, strR0, z11, z12, new xj7(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), str4, uu5Var, 0, 0);
                ul8.e(z17, null, qr4.f(ayc.o0(220, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(220, 0, null, 6), 0.0f, 2), null, ul8.N(-1421328836, new zj0(jT, (byte) 1), uu5Var), uu5Var, 1600518, 18);
                uu5Var2 = uu5Var;
                if (z8) {
                    uu5Var2.i0(1089146809);
                    sr9 sr9VarF1 = leg.F0(ayc.q(dtk.g(sr9Var2, khd.a), false, null, new hgd(0), et5Var3, 11), 4.0f);
                    wa9 wa9VarC = tn1.c(xe8.u, false);
                    int iHashCode2 = Long.hashCode(uu5Var2.U);
                    scb scbVarM2 = uu5Var2.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var2, sr9VarF1);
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
                    z13 = false;
                    x(jT, uu5Var2, 0);
                    uu5Var2.r(true);
                    uu5Var2.r(false);
                } else {
                    z13 = false;
                    uu5Var2.i0(1089320750);
                    uu5Var2.r(false);
                }
                if (!z16 || z15) {
                    uu5Var2.i0(1143519138);
                    if (i5 > 0) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    t(strN, et5Var2, null, z14, uu5Var2, (i3 >> 21) & 112);
                    z13 = false;
                } else {
                    uu5Var2.i0(1089429870);
                }
                uu5Var2.r(z13);
                uu5Var2.r(true);
            }
            str = strD0;
            str2 = hw0Var.e;
            if (str2 == null) {
                str3 = null;
            } else {
                str3 = null;
            }
            if (z) {
                z6 = false;
            } else {
                z6 = false;
            }
            strE0 = ual.e0(R.string.backend_tile_pending, new Object[]{Integer.valueOf(i4)}, uu5Var2);
            if (z5) {
                z7 = false;
                uu5Var2.i0(-99079131);
                uu5Var2.r(false);
                strL = null;
            } else {
                z7 = false;
                uu5Var2.i0(-99079131);
                uu5Var2.r(false);
                strL = null;
            }
            if (i5 > 0) {
                uu5Var2.i0(1105184278);
                String strE2 = ual.e0(R.string.backend_tile_not_saved, new Object[]{Integer.valueOf(i5)}, uu5Var2);
                uu5Var2.r(z7);
                str4 = strE2;
            } else {
                uu5Var2.i0(-98960091);
                uu5Var2.r(z7);
                str4 = null;
            }
            pr9 pr9Var2 = pr9.q;
            z8 = z6;
            sr9Var2 = pr9Var2;
            sr9 sr9VarI2 = u6e.i0(ual.d(v76.w(dtk.g(h8e.k(ttf.f(pr9Var2, 1.0f), z3 ? 0.5f : 1.0f), z3gVar), y8hVarF0.a, qt.e), y8hVarF0.c, y8hVarF0.b, z3gVar), z, false, new hgd(0), et5Var, 10);
            if (z16) {
                f2 = 4.0f;
            } else {
                f2 = 4.0f;
            }
            sr9 sr9VarI3 = leg.I0(14.0f, 8.0f, f2, 8.0f, sr9VarI2);
            xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF3 = v7h.f0(uu5Var2, sr9VarI3);
            u03.d.getClass();
            uu5Var2.m0();
            z9 = uu5Var2.T;
            za7Var = ci7.l0;
            if (z9) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            e00Var = akd.y;
            tl8.P(e00Var, uu5Var2, xhdVarA2);
            e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf2);
            tl8.K(uu5Var2);
            e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF3);
            a7e.n(ykgVar, 32.0f, uu5Var2, 48);
            ayc.k(uu5Var2, ttf.t(sr9Var2, 12.0f));
            if (z16) {
                x5VarV = c6e.V(hw0Var.h);
            } else {
                x5VarV = null;
            }
            Long lW1 = c6e.w0(hw0Var, j2);
            gu3Var = gu3.a;
            objT = uu5Var2.T();
            x5 x5Var2 = x5VarV;
            jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new un(1, gu3Var, gu3.class, "formatRelativePast", "formatRelativePast(J)Ljava/lang/String;", 0, (byte) 4);
                uu5Var2.t0(objT);
            }
            gt5 gt5Var3 = (gt5) ((fu5) objT);
            zG = uu5Var2.g(strE0);
            objT2 = uu5Var2.T();
            if (zG) {
                objT2 = new u6(strE0, (byte) 12);
                uu5Var2.t0(objT2);
            } else {
                objT2 = new u6(strE0, (byte) 12);
                uu5Var2.t0(objT2);
            }
            gt5 gt5Var4 = (gt5) objT2;
            gt5Var3.getClass();
            gt5Var4.getClass();
            if (a9hVarX0 != a9hVar) {
                z10 = true;
            } else {
                z10 = true;
            }
            if (z10) {
                str5 = null;
            } else {
                str5 = null;
            }
            if (z10) {
                str6 = null;
            } else {
                str6 = null;
            }
            if (z10) {
                str7 = str4;
            } else {
                str7 = null;
                strL = null;
            }
            String strR1 = ql2.R0(ze0.M0(new String[]{str3, str7, str, strL, str5, str6}), " · ", null, null, null, 62);
            if (a9hVarX0 == a9h.w) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (a9hVarX0 == a9h.x) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            z(strN, x5Var2, strR1, z11, z12, new xj7(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), str4, uu5Var, 0, 0);
            ul8.e(z17, null, qr4.f(ayc.o0(220, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(220, 0, null, 6), 0.0f, 2), null, ul8.N(-1421328836, new zj0(jT, (byte) 1), uu5Var), uu5Var, 1600518, 18);
            uu5Var2 = uu5Var;
            if (z8) {
                uu5Var2.i0(1089146809);
                sr9 sr9VarF4 = leg.F0(ayc.q(dtk.g(sr9Var2, khd.a), false, null, new hgd(0), et5Var3, 11), 4.0f);
                wa9 wa9VarC2 = tn1.c(xe8.u, false);
                int iHashCode4 = Long.hashCode(uu5Var2.U);
                scb scbVarM4 = uu5Var2.m();
                sr9 sr9VarF5 = v7h.f0(uu5Var2, sr9VarF4);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var, uu5Var2, wa9VarC2);
                tl8.P(e00Var2, uu5Var2, scbVarM4);
                tb2.x(iHashCode4, uu5Var2, e00Var3, uu5Var2);
                tl8.P(e00Var4, uu5Var2, sr9VarF5);
                z13 = false;
                x(jT, uu5Var2, 0);
                uu5Var2.r(true);
                uu5Var2.r(false);
            } else {
                z13 = false;
                uu5Var2.i0(1089320750);
                uu5Var2.r(false);
            }
            if (z16) {
                uu5Var2.i0(1143519138);
                if (i5 > 0) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                t(strN, et5Var2, null, z14, uu5Var2, (i3 >> 21) & 112);
                z13 = false;
            } else {
                uu5Var2.i0(1143519138);
                if (i5 > 0) {
                    z14 = true;
                } else {
                    z14 = false;
                }
                t(strN, et5Var2, null, z14, uu5Var2, (i3 >> 21) & 112);
                z13 = false;
            }
            uu5Var2.r(z13);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final sr9 sr9Var3 = sr9Var2;
            f0dVarW.d = new ut5(z, z2, z3, z4, z5, j2, et5Var, et5Var2, et5Var3, sr9Var3, i2) { // from class: z01
                public final /* synthetic */ et5 A;
                public final /* synthetic */ et5 B;
                public final /* synthetic */ sr9 C;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ boolean u;
                public final /* synthetic */ boolean v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ long y;
                public final /* synthetic */ et5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    rpe.d(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final Object d0(lk5 lk5Var, int i2, gt5 gt5Var) {
        int i3;
        Object objJ;
        rr9 rr9VarK;
        yl7 yl7VarX1;
        aca acaVar;
        if (!lk5Var.q.F) {
            j17.c("visitAncestors called on an unattached node");
        }
        rr9 rr9Var = lk5Var.q.w;
        ci7 ci7VarS = rn3.S(lk5Var);
        loop0: while (true) {
            i3 = 0;
            objJ = null;
            if (ci7VarS == null) {
                rr9VarK = null;
                break;
            }
            if ((((rr9) ci7VarS.Y.g).v & 1024) != 0) {
                while (rr9Var != null) {
                    if ((rr9Var.u & 1024) != 0) {
                        rr9VarK = rr9Var;
                        h4a h4aVar = null;
                        while (rr9VarK != null) {
                            if (rr9VarK instanceof lk5) {
                                break loop0;
                            }
                            if ((rr9VarK.u & 1024) != 0 && (rr9VarK instanceof sz3)) {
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
        lk5 lk5Var2 = (lk5) rr9VarK;
        if ((lk5Var2 == null || !e77.i(lk5Var2.x1(), lk5Var.x1())) && (yl7VarX1 = lk5Var.x1()) != null) {
            int i5 = 5;
            if (i2 != 5) {
                i5 = 6;
                if (i2 != 6) {
                    i5 = 3;
                    if (i2 != 3) {
                        i5 = 4;
                        if (i2 != 4) {
                            i5 = 2;
                            if (i2 != 1) {
                                if (i2 == 2) {
                                    i5 = 1;
                                } else {
                                    ds.r("Unsupported direction for beyond bounds layout");
                                }
                            }
                        }
                    }
                }
            }
            if (yl7VarX1.G.b() <= 0 || !yl7VarX1.G.a() || !yl7VarX1.F) {
                return gt5Var.j(yl7.J);
            }
            boolean zU1 = yl7VarX1.u1(i5);
            zl7 zl7Var = yl7VarX1.G;
            int iC = zU1 ? zl7Var.c() : zl7Var.e();
            o1d o1dVar = new o1d();
            p26 p26Var = yl7VarX1.H;
            p26Var.getClass();
            ul7 ul7Var = new ul7(iC, iC);
            ((h4a) p26Var.t).b(ul7Var);
            o1dVar.q = ul7Var;
            int iD = yl7VarX1.G.d() << 1;
            int iB = yl7VarX1.G.b();
            if (iD > iB) {
                iD = iB;
            }
            while (objJ == null && yl7VarX1.t1((ul7) o1dVar.q, i5) && i3 < iD) {
                ul7 ul7Var2 = (ul7) o1dVar.q;
                int i6 = ul7Var2.a;
                int i7 = ul7Var2.b;
                if (yl7VarX1.u1(i5)) {
                    i7++;
                } else {
                    i6--;
                }
                p26 p26Var2 = yl7VarX1.H;
                p26Var2.getClass();
                ul7 ul7Var3 = new ul7(i6, i7);
                ((h4a) p26Var2.t).b(ul7Var3);
                ((h4a) yl7VarX1.H.t).l((ul7) o1dVar.q);
                o1dVar.q = ul7Var3;
                i3++;
                rn3.S(yl7VarX1).l();
                objJ = gt5Var.j(new xl7(yl7VarX1, o1dVar, i5));
            }
            ((h4a) yl7VarX1.H.t).l((ul7) o1dVar.q);
            rn3.S(yl7VarX1).l();
            return objJ;
        }
        return null;
    }

    public static final void e(rkg rkgVar, Set set, gt5 gt5Var, final gt5 gt5Var2, final gt5 gt5Var3, sr9 sr9Var, uu5 uu5Var, int i2) {
        uu5 uu5Var2;
        rkg rkgVar2 = rkgVar;
        Set set2 = set;
        final gt5 gt5Var4 = gt5Var;
        uu5 uu5Var3 = uu5Var;
        rkgVar2.getClass();
        wv0 wv0Var = rkgVar2.a;
        set2.getClass();
        gt5Var4.getClass();
        gt5Var2.getClass();
        gt5Var3.getClass();
        uu5Var3.k0(708027289);
        int i3 = 256;
        int i4 = i2 | (uu5Var3.i(rkgVar2) ? 4 : 2) | (uu5Var3.g(set2) ? 32 : 16) | (uu5Var3.i(gt5Var4) ? 256 : 128) | (uu5Var3.i(gt5Var2) ? 2048 : 1024) | (uu5Var3.i(gt5Var3) ? 16384 : 8192);
        if (uu5Var3.Y(i4 & 1, (74899 & i4) != 74898)) {
            e4a e4aVarC0 = c0(uu5Var3);
            sr9 sr9VarF = ttf.f(sr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(new ee0(10.0f, true, new ds()), xe8.G, uu5Var3, 6);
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
            uu5Var3.i0(-1540503798);
            for (final hw0 hw0Var : rkgVar2.b) {
                wv0 wv0Var2 = hw0Var.a;
                boolean z = wv0Var2 == wv0Var;
                boolean z2 = rkgVar2.c;
                boolean z3 = rkgVar2.b(wv0Var2) && wv0Var2 != wv0Var;
                boolean zContains = rkgVar2.d.contains(wv0Var2);
                boolean zContains2 = set2.contains(wv0Var2);
                long jLongValue = ((Number) e4aVarC0.getValue()).longValue();
                boolean zI = ((i4 & 896) == i3) | uu5Var3.i(hw0Var);
                Object objT = uu5Var3.T();
                jy1 jy1Var = a13.a;
                if (zI || objT == jy1Var) {
                    final byte b2 = 0;
                    objT = new et5() { // from class: f11
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b3 = b2;
                            woi woiVar = woi.a;
                            hw0 hw0Var2 = hw0Var;
                            gt5 gt5Var5 = gt5Var4;
                            switch (b3) {
                                case 0:
                                    gt5Var5.j(hw0Var2.a);
                                    break;
                                case 1:
                                    gt5Var5.j(hw0Var2.a);
                                    break;
                                default:
                                    gt5Var5.j(hw0Var2.a);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var3.t0(objT);
                }
                et5 et5Var = (et5) objT;
                boolean zI2 = ((i4 & 7168) == 2048) | uu5Var3.i(hw0Var);
                Object objT2 = uu5Var3.T();
                if (zI2 || objT2 == jy1Var) {
                    final byte b3 = 1;
                    objT2 = new et5() { // from class: f11
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b4 = b3;
                            woi woiVar = woi.a;
                            hw0 hw0Var2 = hw0Var;
                            gt5 gt5Var5 = gt5Var2;
                            switch (b4) {
                                case 0:
                                    gt5Var5.j(hw0Var2.a);
                                    break;
                                case 1:
                                    gt5Var5.j(hw0Var2.a);
                                    break;
                                default:
                                    gt5Var5.j(hw0Var2.a);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var3.t0(objT2);
                }
                et5 et5Var2 = (et5) objT2;
                boolean zI3 = ((i4 & 57344) == 16384) | uu5Var3.i(hw0Var);
                Object objT3 = uu5Var3.T();
                if (zI3 || objT3 == jy1Var) {
                    final byte b4 = 2;
                    objT3 = new et5() { // from class: f11
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b5 = b4;
                            woi woiVar = woi.a;
                            hw0 hw0Var2 = hw0Var;
                            gt5 gt5Var5 = gt5Var3;
                            switch (b5) {
                                case 0:
                                    gt5Var5.j(hw0Var2.a);
                                    break;
                                case 1:
                                    gt5Var5.j(hw0Var2.a);
                                    break;
                                default:
                                    gt5Var5.j(hw0Var2.a);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var3.t0(objT3);
                }
                uu5 uu5Var4 = uu5Var3;
                d(hw0Var, z, z2, z3, zContains, zContains2, jLongValue, et5Var, et5Var2, (et5) objT3, null, uu5Var4, 0);
                rkgVar2 = rkgVar;
                gt5Var4 = gt5Var;
                wv0Var = wv0Var;
                i4 = i4;
                uu5Var3 = uu5Var4;
                i3 = 256;
                set2 = set;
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
            f0dVarW.d = new pg0((Object) rkgVar, (Object) set, (Object) gt5Var, (Object) gt5Var2, (Object) gt5Var3, (Object) sr9Var, i2, (byte) 1);
        }
    }

    public static final void e0(kg2 kg2Var, String str) {
        String string;
        kg2Var.getClass();
        String str2 = "in the polymorphic scope of '" + kg2Var.d() + '\'';
        if (str == null) {
            string = bjb.h('.', "Class discriminator was missing and no default serializers were registered ", str2);
        } else {
            StringBuilder sbT = tb2.t("Serializer for subclass '", str, "' is not found ", str2, ".\nCheck if class with serial name '");
            tb2.A(sbT, str, "' exists and serializer is registered in a corresponding SerializersModule.\nTo be registered automatically, class '", str, "' has to be '@Serializable', and the base class '");
            sbT.append(kg2Var.d());
            sbT.append("' has to be sealed and '@Serializable'.");
            string = sbT.toString();
        }
        throw new o9e(string);
    }

    public static final void f(mj1 mj1Var, et5 et5Var, uu5 uu5Var, int i2) {
        uu5Var.k0(679205672);
        int i3 = (uu5Var.i(mj1Var) ? 4 : 2) | i2 | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            w(ul8.N(-1429688047, new nb(mj1Var, et5Var, (byte) 10), uu5Var), uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c6((Object) mj1Var, et5Var, i2, (byte) 11);
        }
    }

    public static final y8h f0(boolean z, long j2, uu5 uu5Var) {
        long jC;
        long jC2;
        float f2;
        if (a7e.W0(uu5Var)) {
            jC = wl2.c(0.1f, -4294967296L);
            jC2 = wl2.c(0.022f, -4294967296L);
            f2 = 0.12f;
        } else {
            jC = wl2.c(0.09f, -72057594037927936L);
            jC2 = wl2.c(0.012f, -72057594037927936L);
            f2 = 0.078f;
        }
        zz zzVarA = lsf.a(z ? wl2.c(f2, j2) : jC2, ayc.o0(220, 0, null, 6), "tile-bg", uu5Var, 432, 8);
        if (z) {
            jC = wl2.c(0.53f, j2);
        }
        return new y8h(((wl2) zzVarA.getValue()).a, ((wl2) lsf.a(jC, ayc.o0(220, 0, null, 6), "tile-border", uu5Var, 432, 8).getValue()).a, ((cf4) b00.a(z ? 1.5f : 1.0f, ayc.o0(220, 0, null, 6), "tile-border-width", uu5Var, 432, 8).getValue()).q);
    }

    public static final void g(et5 et5Var, yj1 yj1Var, uu5 uu5Var, int i2) {
        yj1 yj1Var2;
        uu5 uu5Var2;
        et5Var.getClass();
        uu5Var.k0(548922491);
        int i3 = (uu5Var.i(et5Var) ? 4 : 2) | i2 | 16;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            uu5Var.d0();
            if ((i2 & 1) == 0 || uu5Var.D()) {
                wzi wziVarA = zl9.a(uu5Var);
                uu5Var2 = uu5Var;
                yj1Var2 = (yj1) d26.R(r1d.a(yj1.class), wziVarA, null, (szi) uu5Var.k(zl9.a), v76.I(wziVarA), uu5Var2);
            } else {
                uu5Var.b0();
                yj1Var2 = yj1Var;
                uu5Var2 = uu5Var;
            }
            uu5Var2.s();
            e4a e4aVarB = zsk.B(yj1Var2.d, uu5Var2);
            do7 do7VarA = fo7.a(0, 3, uu5Var2);
            do7 do7VarA2 = fo7.a(0, 3, uu5Var2);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new q10((byte) 24);
                uu5Var2.t0(objT);
            }
            qx3 qx3VarB = w2b.b(0, (et5) objT, uu5Var2, 384, 3);
            Object objT2 = uu5Var2.T();
            if (objT2 == jy1Var) {
                objT2 = jn4.B(uu5Var2);
                uu5Var2.t0(objT2);
            }
            hc3 hc3Var = (hc3) objT2;
            boolean z = ((c4b) qx3VarB.e.u).h() == 1;
            m26.b(n86.q(uu5Var2), z ? do7VarA2 : do7VarA, ul8.N(1238073033, new s9((Object) et5Var, z, (Object) hc3Var, (Object) qx3VarB, (byte) 6), uu5Var2), v76.w(ttf.d(pr9.q, 1.0f), ((pl8) uu5Var2.k(sl8.a)).a.n, qt.e), ul8.N(2094863471, new rj1((Object) qx3VarB, (Object) do7VarA2, (Object) do7VarA, (Object) yj1Var2, (Object) e4aVarB, (byte) 0), uu5Var2), uu5Var2, 24960);
        } else {
            uu5Var.b0();
            yj1Var2 = yj1Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c6((Object) et5Var, (Object) yj1Var2, i2, (byte) 13);
        }
    }

    public static final snc g0(mui muiVar) {
        String strValueOf;
        yyh yyhVar;
        yyh yyhVar2;
        muiVar.getClass();
        hai haiVar = muiVar.g;
        ixh ixhVar = muiVar.f;
        if (ixhVar != null) {
            int i2 = ixhVar.b;
            fxh fxhVar = ixhVar.d;
            Integer num = fxhVar.a;
            if (num != null && (strValueOf = String.valueOf(num.intValue())) != null) {
                wh9 wh9Var = wh9.w;
                String strC = ixhVar.c;
                if (strC == null) {
                    strC = bjb.C(i2, "Episode ");
                }
                return new snc(strValueOf, wh9Var, strC, null, haiVar != null ? haiVar.b : null, ixhVar.g, ixhVar.f, null, mp4.q, null, muiVar.c(), muiVar.a(), null, null, null, false, fxhVar.d, null, null, null, Integer.valueOf(ixhVar.a), Integer.valueOf(i2), (haiVar == null || (yyhVar2 = haiVar.c) == null) ? null : String.valueOf(yyhVar2.a), (haiVar == null || (yyhVar = haiVar.c) == null) ? null : yyhVar.d, haiVar != null ? haiVar.a : null, jsh.q, null, d3j.q, null, false, null, false, null, false, false, null, false, false, false, -1643610104, -2, 63);
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void h(final sr9 sr9Var, final xqe xqeVar, final et5 et5Var, final float f2, final boolean z, final boolean z2, final cz2 cz2Var, final ut5 ut5Var, final fje fjeVar, final long j2, final long j3, final float f3, final cz2 cz2Var2, uu5 uu5Var, final int i2) {
        Object t01Var;
        int i3;
        int i4;
        uu5Var.k0(57000307);
        int i5 = i2 | (uu5Var.g(sr9Var) ? 4 : 2) | (uu5Var.g(xqeVar) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128) | (uu5Var.d(f2) ? 2048 : 1024) | (uu5Var.h(z) ? 16384 : 8192) | (uu5Var.h(z2) ? 131072 : 65536) | (uu5Var.i(cz2Var) ? 1048576 : 524288) | (uu5Var.i(ut5Var) ? 8388608 : 4194304) | (uu5Var.g(fjeVar) ? 67108864 : 33554432) | (uu5Var.f(j2) ? 536870912 : 268435456);
        int i6 = (uu5Var.f(j3) ? 4 : 2) | (uu5Var.d(f3) ? 32 : 16) | 384 | (uu5Var.i(cz2Var2) ? 2048 : 1024);
        if (uu5Var.Y(i5 & 1, ((i5 & 306783379) == 306783378 && (i6 & 1171) == 1170) ? false : true)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            egc egcVar = sl8.a;
            x3g x3gVarF = ((pl8) uu5Var.k(egcVar)).d.f();
            x3g x3gVarB = ((pl8) uu5Var.k(egcVar)).d.b();
            x3g x3gVarF2 = ((pl8) uu5Var.k(egcVar)).d.f();
            int i7 = (i5 & 112) ^ 48;
            boolean zI = ((i7 > 32 && uu5Var.g(xqeVar)) || (i5 & 48) == 32) | uu5Var.i(x3gVarF) | uu5Var.i(x3gVarB) | uu5Var.i(x3gVarF2);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zI || objT == obj) {
                objT = new u01(xqeVar, x3gVarF, x3gVarB, x3gVarF2);
                uu5Var.t0(objT);
            }
            jn4.p((et5) objT, uu5Var);
            Object objT2 = uu5Var.T();
            if (objT2 == obj) {
                objT2 = bf3.a(0.0f);
                uu5Var.t0(objT2);
            }
            yz yzVar = (yz) objT2;
            Object objT3 = uu5Var.T();
            if (objT3 == obj) {
                objT3 = jn4.B(uu5Var);
                uu5Var.t0(objT3);
            }
            Object obj2 = (hc3) objT3;
            boolean zI2 = ((i7 > 32 && uu5Var.g(xqeVar)) || (i5 & 48) == 32) | uu5Var.i(obj2) | uu5Var.i(yzVar) | ((i5 & 896) == 256);
            Object objT4 = uu5Var.T();
            if (zI2 || objT4 == obj) {
                i3 = i5;
                i4 = 0;
                t01Var = new t01((Object) xqeVar, obj2, (Object) yzVar, (Object) et5Var, (byte) 2);
                uu5Var.t0(t01Var);
            } else {
                i3 = i5;
                t01Var = objT4;
                i4 = 0;
            }
            Object obj3 = (et5) t01Var;
            boolean z3 = (z2 && xqeVar.g()) ? 1 : i4;
            boolean zI3 = uu5Var.i(yzVar) | uu5Var.g(obj3);
            Object objT5 = uu5Var.T();
            if (zI3 || objT5 == obj) {
                objT5 = new l6(obj3, (Object) yzVar, false, (ja3) null, (byte) 7);
                uu5Var.t0(objT5);
            }
            hoe.p(z3, (ut5) objT5, uu5Var, i4);
            int i8 = i3 >> 6;
            int i9 = ((i3 << 3) & 524272) | (3670016 & i8) | (i8 & 29360128);
            int i10 = r18 << 24;
            int i11 = i9 | (234881024 & i10) | (i10 & 1879048192);
            int i12 = i3 >> 15;
            i(((Number) yzVar.d()).floatValue(), sr9Var, xqeVar, et5Var, f2, z, fjeVar, j2, j3, f3, cz2Var, ut5Var, cz2Var2, uu5Var, i11, 6 | (i12 & 112) | (i12 & 896) | (i6 & 7168));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(xqeVar, et5Var, f2, z, z2, cz2Var, ut5Var, fjeVar, j2, j3, f3, cz2Var2, i2) { // from class: lm1
                public final /* synthetic */ fje A;
                public final /* synthetic */ long B;
                public final /* synthetic */ long C;
                public final /* synthetic */ float D;
                public final /* synthetic */ cz2 E;
                public final /* synthetic */ xqe t;
                public final /* synthetic */ et5 u;
                public final /* synthetic */ float v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ cz2 y;
                public final /* synthetic */ ut5 z;

                @Override // defpackage.ut5
                public final Object p(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iK = nal.K(1);
                    rpe.h(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, (uu5) obj4, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final sr9 h0(rz rzVar) {
        return new h14(rzVar);
    }

    public static final void i(final float f2, final sr9 sr9Var, final xqe xqeVar, et5 et5Var, final float f3, final boolean z, final fje fjeVar, final long j2, final long j3, final float f4, final cz2 cz2Var, final ut5 ut5Var, final cz2 cz2Var2, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        int i5;
        et5 et5Var2;
        byte b2;
        xqe xqeVar2 = xqeVar;
        uu5Var.k0(-780255289);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.d(f2) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= uu5Var.g(xqeVar2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= uu5Var.i(et5Var) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= uu5Var.d(f3) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= uu5Var.h(z) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= uu5Var.g(fjeVar) ? 1048576 : 524288;
        }
        if ((i2 & 12582912) == 0) {
            i4 |= uu5Var.f(j2) ? 8388608 : 4194304;
        }
        if ((i2 & 100663296) == 0) {
            i4 |= uu5Var.f(j3) ? 67108864 : 33554432;
        }
        if ((i2 & 805306368) == 0) {
            i4 |= uu5Var.d(f4) ? 536870912 : 268435456;
        }
        int i6 = i4;
        if ((i3 & 6) == 0) {
            i5 = i3 | (uu5Var.d(0.0f) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= uu5Var.i(cz2Var) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i5 |= uu5Var.i(ut5Var) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i5 |= uu5Var.i(cz2Var2) ? 2048 : 1024;
        }
        if (uu5Var.Y(i6 & 1, ((i6 & 306783379) == 306783378 && (i5 & 1171) == 1170) ? false : true)) {
            uu5Var.d0();
            if ((i2 & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            String strA = bv3.A(R.string.m3c_bottom_sheet_pane_title, uu5Var);
            fzi fziVar = (fzi) uu5Var.k(x13.p);
            x3g x3gVarF = ((pl8) uu5Var.k(sl8.a)).d.f();
            int i7 = i5;
            egc egcVar = x13.e;
            w04 w04Var = (w04) uu5Var.k(egcVar);
            tji tjiVar = nq.a;
            jr jrVar = xqeVar2.e;
            jr jrVar2 = xqeVar2.e;
            int i8 = (i6 & 896) ^ 384;
            boolean z2 = (i8 > 256 && uu5Var.g(xqeVar2)) || (i6 & 384) == 256;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (z2 || objT == obj) {
                objT = new mm1(xqeVar2, (byte) 0);
                uu5Var.t0(objT);
            }
            gt5 gt5Var = (gt5) objT;
            w04 w04Var2 = (w04) uu5Var.k(egcVar);
            boolean zG = uu5Var.g(w04Var2) | uu5Var.g(jrVar) | uu5Var.g(gt5Var) | uu5Var.g(x3gVarF);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                Object nyfVar = new nyf(new qq(jrVar, gt5Var, new pq(w04Var2, (byte) 0)), bn1.b, x3gVarF);
                uu5Var.t0(nyfVar);
                objT2 = nyfVar;
            }
            nyf nyfVar2 = (nyf) objT2;
            boolean zG2 = uu5Var.g(nyfVar2) | ((i8 > 256 && uu5Var.g(xqeVar2)) || (i6 & 384) == 256) | uu5Var.g(fziVar) | uu5Var.g(w04Var);
            Object objT3 = uu5Var.T();
            if (zG2 || objT3 == obj) {
                Object qm1Var = new qm1(fziVar, xqeVar2, w04Var, nyfVar2, et5Var);
                xqeVar2 = xqeVar2;
                et5Var2 = et5Var;
                uu5Var.t0(qm1Var);
                objT3 = qm1Var;
            } else {
                et5Var2 = et5Var;
            }
            qm1 qm1Var2 = (qm1) objT3;
            Object objT4 = uu5Var.T();
            if (objT4 == obj) {
                objT4 = jn4.B(uu5Var);
                uu5Var.t0(objT4);
            }
            hc3 hc3Var = (hc3) objT4;
            boolean zI = ((i8 > 256 && uu5Var.g(xqeVar2)) || (i6 & 384) == 256) | uu5Var.i(hc3Var) | ((i6 & 7168) == 2048);
            Object objT5 = uu5Var.T();
            if (zI || objT5 == obj) {
                b2 = 1;
                objT5 = new hm1(xqeVar2, hc3Var, et5Var2, b2);
                uu5Var.t0(objT5);
            } else {
                b2 = 1;
            }
            et5 et5Var3 = (et5) objT5;
            sr9 sr9VarF = ttf.f(ttf.v(sr9Var, 0.0f, f3, b2), 1.0f);
            sr9 sr9VarL = pr9.q;
            if (z) {
                uu5Var.i0(1794078282);
                boolean z3 = (i8 > 256 && uu5Var.g(xqeVar2)) || (i6 & 384) == 256;
                Object objT6 = uu5Var.T();
                if (z3 || objT6 == obj) {
                    int i9 = uqe.a;
                    objT6 = new tqe(xqeVar2, qm1Var2);
                    uu5Var.t0(objT6);
                }
                sr9VarL = e77.L(sr9VarL, (p8a) objT6, null);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1794093103);
                uu5Var.r(false);
            }
            sr9 sr9VarK = sr9VarF.K(sr9VarL);
            boolean z4 = (i8 > 256 && uu5Var.g(xqeVar2)) || (i6 & 384) == 256;
            Object objT7 = uu5Var.T();
            if (z4 || objT7 == obj) {
                objT7 = new f6(xqeVar2, (byte) 8);
                uu5Var.t0(objT7);
            }
            dsa dsaVar = dsa.q;
            sr9 sr9VarC = bn1.c(f81.e(sr9VarK, jrVar2, dsaVar, (ut5) objT7), jrVar2, dsaVar, z && xqeVar2.d() != yqe.q, qm1Var2);
            boolean zG3 = uu5Var.g(strA);
            Object objT8 = uu5Var.T();
            if (zG3 || objT8 == obj) {
                objT8 = new u6(strA, (byte) 16);
                uu5Var.t0(objT8);
            }
            sr9 sr9VarB = a8e.b(sr9VarC, false, (gt5) objT8);
            byte b3 = 1;
            sr9 sr9VarZ = ick.Z(sr9VarB, new ya(xqeVar2, f2, b3));
            int i10 = uqe.a;
            int i11 = i6 >> 15;
            gjg.a(ick.Z(sr9VarZ, new mm1(xqeVar2, b3)), fjeVar, j2, j3, f4, 0.0f, null, ul8.N(1483196812, new of0(ut5Var, f2, xqeVar2, cz2Var, et5Var3, hc3Var, z, cz2Var2), uu5Var), uu5Var, (i11 & 112) | 12582912 | (i11 & 896) | (i11 & 7168) | (i11 & 57344) | ((i7 << 15) & 458752), 64);
        } else {
            et5Var2 = et5Var;
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final et5 et5Var4 = et5Var2;
            f0dVarW.d = new ut5() { // from class: nm1
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iK = nal.K(i2 | 1);
                    int iK2 = nal.K(i3);
                    rpe.i(f2, sr9Var, xqeVar, et5Var4, f3, z, fjeVar, j2, j3, f4, cz2Var, ut5Var, cz2Var2, (uu5) obj2, iK, iK2);
                    return woi.a;
                }
            };
        }
    }

    public static final List i0(w2 w2Var, sm1 sm1Var) {
        w2Var.getClass();
        return bn1.N(new ond(sm1Var, (dwg) null));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x010e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0111  */
    /* JADX WARN: Code duplicated, block: B:106:0x0121  */
    /* JADX WARN: Code duplicated, block: B:107:0x0124  */
    /* JADX WARN: Code duplicated, block: B:110:0x012d  */
    /* JADX WARN: Code duplicated, block: B:112:0x013c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0157 A[PHI: r3 r4 r6 r9 r10 r11 r12 r15
      0x0157: PHI (r3v19 s1b) = (r3v4 s1b), (r3v1 s1b), (r3v1 s1b) binds: [B:142:0x0197, B:121:0x0153, B:122:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x0157: PHI (r4v36 int) = (r4v20 int), (r4v38 int), (r4v39 int) binds: [B:142:0x0197, B:121:0x0153, B:122:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x0157: PHI (r6v12 sr9) = (r6v5 sr9), (r6v2 sr9), (r6v2 sr9) binds: [B:142:0x0197, B:121:0x0153, B:122:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x0157: PHI (r9v12 boolean) = (r9v5 boolean), (r9v2 boolean), (r9v2 boolean) binds: [B:142:0x0197, B:121:0x0153, B:122:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x0157: PHI (r10v26 fje) = (r10v8 fje), (r10v6 fje), (r10v6 fje) binds: [B:142:0x0197, B:121:0x0153, B:122:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x0157: PHI (r11v16 jq1) = (r11v4 jq1), (r11v2 jq1), (r11v2 jq1) binds: [B:142:0x0197, B:121:0x0153, B:122:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x0157: PHI (r12v9 ur1) = (r12v5 ur1), (r12v3 ur1), (r12v3 ur1) binds: [B:142:0x0197, B:121:0x0153, B:122:0x0155] A[DONT_GENERATE, DONT_INLINE]
      0x0157: PHI (r15v7 ll1) = (r15v4 ll1), (r15v3 ll1), (r15v3 ll1) binds: [B:142:0x0197, B:121:0x0153, B:122:0x0155] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:125:0x0160 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:126:0x0162  */
    /* JADX WARN: Code duplicated, block: B:128:0x0167  */
    /* JADX WARN: Code duplicated, block: B:131:0x016d  */
    /* JADX WARN: Code duplicated, block: B:134:0x017a  */
    /* JADX WARN: Code duplicated, block: B:137:0x0185  */
    /* JADX WARN: Code duplicated, block: B:139:0x0191  */
    /* JADX WARN: Code duplicated, block: B:141:0x0194  */
    /* JADX WARN: Code duplicated, block: B:143:0x0199  */
    /* JADX WARN: Code duplicated, block: B:146:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:148:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:150:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:152:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:156:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:157:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:159:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:160:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:162:0x0210  */
    /* JADX WARN: Code duplicated, block: B:165:0x0226 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:167:0x022d  */
    /* JADX WARN: Code duplicated, block: B:170:0x0248  */
    /* JADX WARN: Code duplicated, block: B:177:0x0257  */
    /* JADX WARN: Code duplicated, block: B:181:0x0261  */
    /* JADX WARN: Code duplicated, block: B:182:0x027a  */
    /* JADX WARN: Code duplicated, block: B:185:0x0297  */
    /* JADX WARN: Code duplicated, block: B:187:0x029d  */
    /* JADX WARN: Code duplicated, block: B:193:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:195:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:200:0x02c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:205:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:206:0x0306  */
    /* JADX WARN: Code duplicated, block: B:209:0x030d  */
    /* JADX WARN: Code duplicated, block: B:211:0x035f  */
    /* JADX WARN: Code duplicated, block: B:214:0x0371  */
    /* JADX WARN: Code duplicated, block: B:216:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x005c  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x0077  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x0088  */
    /* JADX WARN: Code duplicated, block: B:56:0x008f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0093  */
    /* JADX WARN: Code duplicated, block: B:60:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x009e  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:74:0x00be  */
    /* JADX WARN: Code duplicated, block: B:78:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:90:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:92:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:94:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:99:0x0106  */
    public static final void j(final et5 et5Var, sr9 sr9Var, boolean z, fje fjeVar, jq1 jq1Var, ur1 ur1Var, ll1 ll1Var, s1b s1bVar, c3a c3aVar, final vt5 vt5Var, uu5 uu5Var, final int i2, final int i3) {
        int i4;
        sr9 sr9Var2;
        int i5;
        boolean z2;
        int i6;
        fje fjeVarB;
        jq1 jq1VarA;
        ur1 ur1Var2;
        int i7;
        ll1 ll1Var2;
        int i8;
        int i9;
        s1b s1bVar2;
        int i10;
        int i11;
        int i12;
        boolean z3;
        boolean z4;
        final s1b s1bVar3;
        final sr9 sr9Var3;
        final boolean z5;
        final fje fjeVar2;
        final jq1 jq1Var2;
        final ur1 ur1Var3;
        final ll1 ll1Var3;
        final c3a c3aVar2;
        f0d f0dVarW;
        s1b s1bVar4;
        sr9 sr9Var4;
        fje fjeVar3;
        ll1 ll1Var4;
        c3a c3aVar3;
        int i13;
        jq1 jq1Var3;
        Object obj;
        c3a c3aVar4;
        long j2;
        long j3;
        int i14;
        Object objT;
        kzf kzfVar;
        boolean zG;
        Object objT2;
        s57 s57Var;
        float f2;
        Object objT3;
        yz yzVar;
        boolean zI;
        Object objT4;
        boolean z6;
        ur1 ur1Var4;
        c30 c30Var;
        float f3;
        Object objT5;
        Object objT6;
        int i15;
        uu5Var.k0(-1310015664);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.i(et5Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i16 = i3 & 2;
        if (i16 == 0) {
            if ((i2 & 48) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var.g(sr9Var2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                if ((i2 & 3072) == 0) {
                    if ((i3 & 8) == 0) {
                        fjeVarB = fjeVar;
                        int i17 = uu5Var.g(fjeVarB) ? 2048 : 1024;
                        i4 |= i17;
                    } else {
                        fjeVarB = fjeVar;
                    }
                    i4 |= i17;
                } else {
                    fjeVarB = fjeVar;
                }
                if ((i2 & 24576) == 0) {
                    if ((i3 & 16) == 0) {
                        jq1VarA = jq1Var;
                        int i18 = uu5Var.g(jq1VarA) ? 16384 : 8192;
                        i4 |= i18;
                    } else {
                        jq1VarA = jq1Var;
                    }
                    i4 |= i18;
                } else {
                    jq1VarA = jq1Var;
                }
                if ((196608 & i2) == 0) {
                    if ((i3 & 32) == 0) {
                        ur1Var2 = ur1Var;
                        int i19 = uu5Var.g(ur1Var2) ? 131072 : 65536;
                        i4 |= i19;
                    } else {
                        ur1Var2 = ur1Var;
                    }
                    i4 |= i19;
                } else {
                    ur1Var2 = ur1Var;
                }
                i7 = i3 & 64;
                if (i7 != 0) {
                    if ((1572864 & i2) == 0) {
                        ll1Var2 = ll1Var;
                        if (uu5Var.g(ll1Var2)) {
                            i8 = 1048576;
                        } else {
                            i8 = 524288;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 128;
                    if (i9 != 0) {
                        i4 |= 12582912;
                        s1bVar2 = s1bVar;
                    } else {
                        s1bVar2 = s1bVar;
                        if ((i2 & 12582912) == 0) {
                            if (uu5Var.g(s1bVar2)) {
                                i10 = 8388608;
                            } else {
                                i10 = 4194304;
                            }
                            i4 |= i10;
                        }
                    }
                    i11 = i3 & 256;
                    if (i11 != 0) {
                        if ((i2 & 100663296) == 0) {
                            if (uu5Var.g(c3aVar)) {
                                i12 = 67108864;
                            } else {
                                i12 = 33554432;
                            }
                            i4 |= i12;
                        }
                        if ((i2 & 805306368) == 0) {
                            if (uu5Var.i(vt5Var)) {
                                i15 = 536870912;
                            } else {
                                i15 = 268435456;
                            }
                            i4 |= i15;
                        }
                        z3 = true;
                        if ((i4 & 306783379) != 306783378) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (uu5Var.Y(i4 & 1, z4)) {
                            uu5Var.d0();
                            if ((i2 & 1) != 0 || uu5Var.D()) {
                                if (i16 != 0) {
                                    sr9Var2 = pr9.q;
                                }
                                if (i5 != 0) {
                                    z2 = true;
                                }
                                if ((i3 & 8) != 0) {
                                    s1b s1bVar5 = qr1.a;
                                    i4 &= -7169;
                                    fjeVarB = kje.b(6, uu5Var);
                                }
                                if ((i3 & 16) != 0) {
                                    i4 &= -57345;
                                    jq1VarA = qr1.a(uu5Var);
                                }
                                if ((i3 & 32) != 0) {
                                    s1b s1bVar6 = qr1.a;
                                    i4 &= -458753;
                                    ur1Var2 = new ur1(0.0f);
                                }
                                if (i7 != 0) {
                                    ll1Var2 = null;
                                }
                                if (i9 != 0) {
                                    s1bVar2 = qr1.a;
                                }
                                if (i11 != 0) {
                                    s1bVar4 = s1bVar2;
                                    sr9Var4 = sr9Var2;
                                    fjeVar3 = fjeVarB;
                                    ll1Var4 = ll1Var2;
                                    c3aVar3 = null;
                                }
                                i13 = i4;
                                jq1Var3 = jq1VarA;
                                uu5Var.s();
                                obj = a13.a;
                                if (c3aVar3 == null) {
                                    uu5Var.i0(1691726283);
                                    objT6 = uu5Var.T();
                                    if (objT6 == obj) {
                                        objT6 = tb2.h(uu5Var);
                                    }
                                    uu5Var.r(false);
                                    c3aVar4 = (c3a) objT6;
                                } else {
                                    uu5Var.i0(-499618164);
                                    uu5Var.r(false);
                                    c3aVar4 = c3aVar3;
                                }
                                if (z2) {
                                    j2 = jq1Var3.a;
                                } else {
                                    j2 = jq1Var3.c;
                                }
                                if (z2) {
                                    j3 = jq1Var3.b;
                                } else {
                                    j3 = jq1Var3.d;
                                }
                                if (ur1Var2 == null) {
                                    uu5Var.i0(1691909926);
                                    uu5Var.r(false);
                                    fjeVar3 = fjeVar3;
                                    jq1Var3 = jq1Var3;
                                    s1bVar4 = s1bVar4;
                                    z6 = z2;
                                    ll1Var4 = ll1Var4;
                                    c3aVar4 = c3aVar4;
                                    ur1Var4 = ur1Var2;
                                    c30Var = null;
                                } else {
                                    uu5Var.i0(-499611589);
                                    i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                                    objT = uu5Var.T();
                                    if (objT == obj) {
                                        objT = new kzf();
                                        uu5Var.t0(objT);
                                    }
                                    kzfVar = (kzf) objT;
                                    zG = uu5Var.g(c3aVar4);
                                    objT2 = uu5Var.T();
                                    if (zG || objT2 == obj) {
                                        objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                                        uu5Var.t0(objT2);
                                    }
                                    jn4.h((ut5) objT2, uu5Var, c3aVar4);
                                    s57Var = (s57) ql2.T0(kzfVar);
                                    if (z2 || (s57Var instanceof oqb)) {
                                        f2 = 0.0f;
                                    } else if (s57Var instanceof jl6) {
                                        f2 = 1.0f;
                                    } else if (s57Var instanceof mj5) {
                                        f2 = 0.0f;
                                    } else {
                                        f2 = ur1Var2.a;
                                    }
                                    objT3 = uu5Var.T();
                                    if (objT3 == obj) {
                                        objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                                        uu5Var.t0(objT3);
                                    }
                                    yzVar = (yz) objT3;
                                    cf4 cf4Var = new cf4(f2);
                                    boolean zI2 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                                    if ((((i14 & 896) ^ 384) > 256 || !uu5Var.g(ur1Var2)) && (i14 & 384) != 256) {
                                    }
                                    zI = zI2 | z3 | uu5Var.i(s57Var);
                                    objT4 = uu5Var.T();
                                    if (!zI || objT4 == obj) {
                                        boolean z7 = z2;
                                        ur1 ur1Var5 = ur1Var2;
                                        objT4 = new tr1(yzVar, f2, z7, ur1Var5, s57Var, null, (byte) 0);
                                        z6 = z7;
                                        ur1Var4 = ur1Var5;
                                        uu5Var.t0(objT4);
                                    } else {
                                        z6 = z2;
                                        ur1Var4 = ur1Var2;
                                    }
                                    jn4.h((ut5) objT4, uu5Var, cf4Var);
                                    c30Var = yzVar.d;
                                    uu5Var.r(false);
                                }
                                if (c30Var != null) {
                                    f3 = ((cf4) c30Var.t.getValue()).q;
                                } else {
                                    f3 = 0.0f;
                                }
                                objT5 = uu5Var.T();
                                if (objT5 == obj) {
                                    objT5 = new ta1((byte) 13);
                                    uu5Var.t0(objT5);
                                }
                                fje fjeVar4 = fjeVar3;
                                ll1 ll1Var5 = ll1Var4;
                                gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar4, j2, j3, 0.0f, f3, ll1Var5, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                                fjeVar2 = fjeVar4;
                                ll1Var3 = ll1Var5;
                                ur1Var3 = ur1Var4;
                                c3aVar2 = c3aVar3;
                                jq1Var2 = jq1Var3;
                                s1bVar3 = s1bVar4;
                                z5 = z6;
                                sr9Var3 = sr9Var4;
                            } else {
                                uu5Var.b0();
                                if ((i3 & 8) != 0) {
                                    i4 &= -7169;
                                }
                                if ((i3 & 16) != 0) {
                                    i4 &= -57345;
                                }
                                if ((i3 & 32) != 0) {
                                    i4 &= -458753;
                                }
                            }
                            c3aVar3 = c3aVar;
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                            i13 = i4;
                            jq1Var3 = jq1VarA;
                            uu5Var.s();
                            obj = a13.a;
                            if (c3aVar3 == null) {
                                uu5Var.i0(1691726283);
                                objT6 = uu5Var.T();
                                if (objT6 == obj) {
                                    objT6 = tb2.h(uu5Var);
                                }
                                uu5Var.r(false);
                                c3aVar4 = (c3a) objT6;
                            } else {
                                uu5Var.i0(-499618164);
                                uu5Var.r(false);
                                c3aVar4 = c3aVar3;
                            }
                            if (z2) {
                                j2 = jq1Var3.a;
                            } else {
                                j2 = jq1Var3.c;
                            }
                            if (z2) {
                                j3 = jq1Var3.b;
                            } else {
                                j3 = jq1Var3.d;
                            }
                            if (ur1Var2 == null) {
                                uu5Var.i0(1691909926);
                                uu5Var.r(false);
                                fjeVar3 = fjeVar3;
                                jq1Var3 = jq1Var3;
                                s1bVar4 = s1bVar4;
                                z6 = z2;
                                ll1Var4 = ll1Var4;
                                c3aVar4 = c3aVar4;
                                ur1Var4 = ur1Var2;
                                c30Var = null;
                            } else {
                                uu5Var.i0(-499611589);
                                i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                                objT = uu5Var.T();
                                if (objT == obj) {
                                    objT = new kzf();
                                    uu5Var.t0(objT);
                                }
                                kzfVar = (kzf) objT;
                                zG = uu5Var.g(c3aVar4);
                                objT2 = uu5Var.T();
                                if (zG) {
                                    objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                                    uu5Var.t0(objT2);
                                } else {
                                    objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                                    uu5Var.t0(objT2);
                                }
                                jn4.h((ut5) objT2, uu5Var, c3aVar4);
                                s57Var = (s57) ql2.T0(kzfVar);
                                if (z2) {
                                    f2 = 0.0f;
                                } else {
                                    f2 = 0.0f;
                                }
                                objT3 = uu5Var.T();
                                if (objT3 == obj) {
                                    objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                                    uu5Var.t0(objT3);
                                }
                                yzVar = (yz) objT3;
                                cf4 cf4Var2 = new cf4(f2);
                                boolean zI3 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                                z3 = ((i14 & 896) ^ 384) > 256 ? false : false;
                                zI = zI3 | z3 | uu5Var.i(s57Var);
                                objT4 = uu5Var.T();
                                if (zI) {
                                    boolean z8 = z2;
                                    ur1 ur1Var6 = ur1Var2;
                                    objT4 = new tr1(yzVar, f2, z8, ur1Var6, s57Var, null, (byte) 0);
                                    z6 = z8;
                                    ur1Var4 = ur1Var6;
                                    uu5Var.t0(objT4);
                                } else {
                                    boolean z9 = z2;
                                    ur1 ur1Var7 = ur1Var2;
                                    objT4 = new tr1(yzVar, f2, z9, ur1Var7, s57Var, null, (byte) 0);
                                    z6 = z9;
                                    ur1Var4 = ur1Var7;
                                    uu5Var.t0(objT4);
                                }
                                jn4.h((ut5) objT4, uu5Var, cf4Var2);
                                c30Var = yzVar.d;
                                uu5Var.r(false);
                            }
                            if (c30Var != null) {
                                f3 = ((cf4) c30Var.t.getValue()).q;
                            } else {
                                f3 = 0.0f;
                            }
                            objT5 = uu5Var.T();
                            if (objT5 == obj) {
                                objT5 = new ta1((byte) 13);
                                uu5Var.t0(objT5);
                            }
                            fje fjeVar5 = fjeVar3;
                            ll1 ll1Var6 = ll1Var4;
                            gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar5, j2, j3, 0.0f, f3, ll1Var6, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                            fjeVar2 = fjeVar5;
                            ll1Var3 = ll1Var6;
                            ur1Var3 = ur1Var4;
                            c3aVar2 = c3aVar3;
                            jq1Var2 = jq1Var3;
                            s1bVar3 = s1bVar4;
                            z5 = z6;
                            sr9Var3 = sr9Var4;
                        } else {
                            uu5Var.b0();
                            s1bVar3 = s1bVar2;
                            sr9Var3 = sr9Var2;
                            z5 = z2;
                            fjeVar2 = fjeVarB;
                            jq1Var2 = jq1VarA;
                            ur1Var3 = ur1Var2;
                            ll1Var3 = ll1Var2;
                            c3aVar2 = c3aVar;
                        }
                        f0dVarW = uu5Var.w();
                        if (f0dVarW != null) {
                            f0dVarW.d = new ut5() { // from class: vr1
                                @Override // defpackage.ut5
                                public final Object p(Object obj2, Object obj3) {
                                    ((Integer) obj3).getClass();
                                    rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                                    return woi.a;
                                }
                            };
                        }
                    }
                    i4 |= 100663296;
                    if ((i2 & 805306368) == 0) {
                        if (uu5Var.i(vt5Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    z3 = true;
                    if ((i4 & 306783379) != 306783378) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (uu5Var.Y(i4 & 1, z4)) {
                        uu5Var.d0();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                sr9Var2 = pr9.q;
                            }
                            if (i5 != 0) {
                                z2 = true;
                            }
                            if ((i3 & 8) != 0) {
                                s1b s1bVar7 = qr1.a;
                                i4 &= -7169;
                                fjeVarB = kje.b(6, uu5Var);
                            }
                            if ((i3 & 16) != 0) {
                                i4 &= -57345;
                                jq1VarA = qr1.a(uu5Var);
                            }
                            if ((i3 & 32) != 0) {
                                s1b s1bVar8 = qr1.a;
                                i4 &= -458753;
                                ur1Var2 = new ur1(0.0f);
                            }
                            if (i7 != 0) {
                                ll1Var2 = null;
                            }
                            if (i9 != 0) {
                                s1bVar2 = qr1.a;
                            }
                            if (i11 != 0) {
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                                c3aVar3 = null;
                            } else {
                                c3aVar3 = c3aVar;
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                            }
                        } else {
                            if (i16 != 0) {
                                sr9Var2 = pr9.q;
                            }
                            if (i5 != 0) {
                                z2 = true;
                            }
                            if ((i3 & 8) != 0) {
                                s1b s1bVar9 = qr1.a;
                                i4 &= -7169;
                                fjeVarB = kje.b(6, uu5Var);
                            }
                            if ((i3 & 16) != 0) {
                                i4 &= -57345;
                                jq1VarA = qr1.a(uu5Var);
                            }
                            if ((i3 & 32) != 0) {
                                s1b s1bVar10 = qr1.a;
                                i4 &= -458753;
                                ur1Var2 = new ur1(0.0f);
                            }
                            if (i7 != 0) {
                                ll1Var2 = null;
                            }
                            if (i9 != 0) {
                                s1bVar2 = qr1.a;
                            }
                            if (i11 != 0) {
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                                c3aVar3 = null;
                            } else {
                                c3aVar3 = c3aVar;
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                            }
                        }
                        i13 = i4;
                        jq1Var3 = jq1VarA;
                        uu5Var.s();
                        obj = a13.a;
                        if (c3aVar3 == null) {
                            uu5Var.i0(1691726283);
                            objT6 = uu5Var.T();
                            if (objT6 == obj) {
                                objT6 = tb2.h(uu5Var);
                            }
                            uu5Var.r(false);
                            c3aVar4 = (c3a) objT6;
                        } else {
                            uu5Var.i0(-499618164);
                            uu5Var.r(false);
                            c3aVar4 = c3aVar3;
                        }
                        if (z2) {
                            j2 = jq1Var3.a;
                        } else {
                            j2 = jq1Var3.c;
                        }
                        if (z2) {
                            j3 = jq1Var3.b;
                        } else {
                            j3 = jq1Var3.d;
                        }
                        if (ur1Var2 == null) {
                            uu5Var.i0(1691909926);
                            uu5Var.r(false);
                            fjeVar3 = fjeVar3;
                            jq1Var3 = jq1Var3;
                            s1bVar4 = s1bVar4;
                            z6 = z2;
                            ll1Var4 = ll1Var4;
                            c3aVar4 = c3aVar4;
                            ur1Var4 = ur1Var2;
                            c30Var = null;
                        } else {
                            uu5Var.i0(-499611589);
                            i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                            objT = uu5Var.T();
                            if (objT == obj) {
                                objT = new kzf();
                                uu5Var.t0(objT);
                            }
                            kzfVar = (kzf) objT;
                            zG = uu5Var.g(c3aVar4);
                            objT2 = uu5Var.T();
                            if (zG) {
                                objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                                uu5Var.t0(objT2);
                            } else {
                                objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                                uu5Var.t0(objT2);
                            }
                            jn4.h((ut5) objT2, uu5Var, c3aVar4);
                            s57Var = (s57) ql2.T0(kzfVar);
                            if (z2) {
                                f2 = 0.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            objT3 = uu5Var.T();
                            if (objT3 == obj) {
                                objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                                uu5Var.t0(objT3);
                            }
                            yzVar = (yz) objT3;
                            cf4 cf4Var3 = new cf4(f2);
                            boolean zI4 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                            if (((i14 & 896) ^ 384) > 256) {
                            }
                            zI = zI4 | z3 | uu5Var.i(s57Var);
                            objT4 = uu5Var.T();
                            if (zI) {
                                boolean z10 = z2;
                                ur1 ur1Var8 = ur1Var2;
                                objT4 = new tr1(yzVar, f2, z10, ur1Var8, s57Var, null, (byte) 0);
                                z6 = z10;
                                ur1Var4 = ur1Var8;
                                uu5Var.t0(objT4);
                            } else {
                                boolean z11 = z2;
                                ur1 ur1Var9 = ur1Var2;
                                objT4 = new tr1(yzVar, f2, z11, ur1Var9, s57Var, null, (byte) 0);
                                z6 = z11;
                                ur1Var4 = ur1Var9;
                                uu5Var.t0(objT4);
                            }
                            jn4.h((ut5) objT4, uu5Var, cf4Var3);
                            c30Var = yzVar.d;
                            uu5Var.r(false);
                        }
                        if (c30Var != null) {
                            f3 = ((cf4) c30Var.t.getValue()).q;
                        } else {
                            f3 = 0.0f;
                        }
                        objT5 = uu5Var.T();
                        if (objT5 == obj) {
                            objT5 = new ta1((byte) 13);
                            uu5Var.t0(objT5);
                        }
                        fje fjeVar6 = fjeVar3;
                        ll1 ll1Var7 = ll1Var4;
                        gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar6, j2, j3, 0.0f, f3, ll1Var7, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                        fjeVar2 = fjeVar6;
                        ll1Var3 = ll1Var7;
                        ur1Var3 = ur1Var4;
                        c3aVar2 = c3aVar3;
                        jq1Var2 = jq1Var3;
                        s1bVar3 = s1bVar4;
                        z5 = z6;
                        sr9Var3 = sr9Var4;
                    } else {
                        uu5Var.b0();
                        s1bVar3 = s1bVar2;
                        sr9Var3 = sr9Var2;
                        z5 = z2;
                        fjeVar2 = fjeVarB;
                        jq1Var2 = jq1VarA;
                        ur1Var3 = ur1Var2;
                        ll1Var3 = ll1Var2;
                        c3aVar2 = c3aVar;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: vr1
                            @Override // defpackage.ut5
                            public final Object p(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i4 |= 1572864;
                ll1Var2 = ll1Var;
                i9 = i3 & 128;
                if (i9 != 0) {
                    i4 |= 12582912;
                    s1bVar2 = s1bVar;
                } else {
                    s1bVar2 = s1bVar;
                    if ((i2 & 12582912) == 0) {
                        if (uu5Var.g(s1bVar2)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 256;
                if (i11 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (uu5Var.g(c3aVar)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & 805306368) == 0) {
                        if (uu5Var.i(vt5Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    z3 = true;
                    if ((i4 & 306783379) != 306783378) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (uu5Var.Y(i4 & 1, z4)) {
                        uu5Var.d0();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                sr9Var2 = pr9.q;
                            }
                            if (i5 != 0) {
                                z2 = true;
                            }
                            if ((i3 & 8) != 0) {
                                s1b s1bVar11 = qr1.a;
                                i4 &= -7169;
                                fjeVarB = kje.b(6, uu5Var);
                            }
                            if ((i3 & 16) != 0) {
                                i4 &= -57345;
                                jq1VarA = qr1.a(uu5Var);
                            }
                            if ((i3 & 32) != 0) {
                                s1b s1bVar12 = qr1.a;
                                i4 &= -458753;
                                ur1Var2 = new ur1(0.0f);
                            }
                            if (i7 != 0) {
                                ll1Var2 = null;
                            }
                            if (i9 != 0) {
                                s1bVar2 = qr1.a;
                            }
                            if (i11 != 0) {
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                                c3aVar3 = null;
                            } else {
                                c3aVar3 = c3aVar;
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                            }
                        } else {
                            if (i16 != 0) {
                                sr9Var2 = pr9.q;
                            }
                            if (i5 != 0) {
                                z2 = true;
                            }
                            if ((i3 & 8) != 0) {
                                s1b s1bVar13 = qr1.a;
                                i4 &= -7169;
                                fjeVarB = kje.b(6, uu5Var);
                            }
                            if ((i3 & 16) != 0) {
                                i4 &= -57345;
                                jq1VarA = qr1.a(uu5Var);
                            }
                            if ((i3 & 32) != 0) {
                                s1b s1bVar14 = qr1.a;
                                i4 &= -458753;
                                ur1Var2 = new ur1(0.0f);
                            }
                            if (i7 != 0) {
                                ll1Var2 = null;
                            }
                            if (i9 != 0) {
                                s1bVar2 = qr1.a;
                            }
                            if (i11 != 0) {
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                                c3aVar3 = null;
                            } else {
                                c3aVar3 = c3aVar;
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                            }
                        }
                        i13 = i4;
                        jq1Var3 = jq1VarA;
                        uu5Var.s();
                        obj = a13.a;
                        if (c3aVar3 == null) {
                            uu5Var.i0(1691726283);
                            objT6 = uu5Var.T();
                            if (objT6 == obj) {
                                objT6 = tb2.h(uu5Var);
                            }
                            uu5Var.r(false);
                            c3aVar4 = (c3a) objT6;
                        } else {
                            uu5Var.i0(-499618164);
                            uu5Var.r(false);
                            c3aVar4 = c3aVar3;
                        }
                        if (z2) {
                            j2 = jq1Var3.a;
                        } else {
                            j2 = jq1Var3.c;
                        }
                        if (z2) {
                            j3 = jq1Var3.b;
                        } else {
                            j3 = jq1Var3.d;
                        }
                        if (ur1Var2 == null) {
                            uu5Var.i0(1691909926);
                            uu5Var.r(false);
                            fjeVar3 = fjeVar3;
                            jq1Var3 = jq1Var3;
                            s1bVar4 = s1bVar4;
                            z6 = z2;
                            ll1Var4 = ll1Var4;
                            c3aVar4 = c3aVar4;
                            ur1Var4 = ur1Var2;
                            c30Var = null;
                        } else {
                            uu5Var.i0(-499611589);
                            i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                            objT = uu5Var.T();
                            if (objT == obj) {
                                objT = new kzf();
                                uu5Var.t0(objT);
                            }
                            kzfVar = (kzf) objT;
                            zG = uu5Var.g(c3aVar4);
                            objT2 = uu5Var.T();
                            if (zG) {
                                objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                                uu5Var.t0(objT2);
                            } else {
                                objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                                uu5Var.t0(objT2);
                            }
                            jn4.h((ut5) objT2, uu5Var, c3aVar4);
                            s57Var = (s57) ql2.T0(kzfVar);
                            if (z2) {
                                f2 = 0.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            objT3 = uu5Var.T();
                            if (objT3 == obj) {
                                objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                                uu5Var.t0(objT3);
                            }
                            yzVar = (yz) objT3;
                            cf4 cf4Var4 = new cf4(f2);
                            boolean zI5 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                            if (((i14 & 896) ^ 384) > 256) {
                            }
                            zI = zI5 | z3 | uu5Var.i(s57Var);
                            objT4 = uu5Var.T();
                            if (zI) {
                                boolean z12 = z2;
                                ur1 ur1Var10 = ur1Var2;
                                objT4 = new tr1(yzVar, f2, z12, ur1Var10, s57Var, null, (byte) 0);
                                z6 = z12;
                                ur1Var4 = ur1Var10;
                                uu5Var.t0(objT4);
                            } else {
                                boolean z13 = z2;
                                ur1 ur1Var11 = ur1Var2;
                                objT4 = new tr1(yzVar, f2, z13, ur1Var11, s57Var, null, (byte) 0);
                                z6 = z13;
                                ur1Var4 = ur1Var11;
                                uu5Var.t0(objT4);
                            }
                            jn4.h((ut5) objT4, uu5Var, cf4Var4);
                            c30Var = yzVar.d;
                            uu5Var.r(false);
                        }
                        if (c30Var != null) {
                            f3 = ((cf4) c30Var.t.getValue()).q;
                        } else {
                            f3 = 0.0f;
                        }
                        objT5 = uu5Var.T();
                        if (objT5 == obj) {
                            objT5 = new ta1((byte) 13);
                            uu5Var.t0(objT5);
                        }
                        fje fjeVar7 = fjeVar3;
                        ll1 ll1Var8 = ll1Var4;
                        gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar7, j2, j3, 0.0f, f3, ll1Var8, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                        fjeVar2 = fjeVar7;
                        ll1Var3 = ll1Var8;
                        ur1Var3 = ur1Var4;
                        c3aVar2 = c3aVar3;
                        jq1Var2 = jq1Var3;
                        s1bVar3 = s1bVar4;
                        z5 = z6;
                        sr9Var3 = sr9Var4;
                    } else {
                        uu5Var.b0();
                        s1bVar3 = s1bVar2;
                        sr9Var3 = sr9Var2;
                        z5 = z2;
                        fjeVar2 = fjeVarB;
                        jq1Var2 = jq1VarA;
                        ur1Var3 = ur1Var2;
                        ll1Var3 = ll1Var2;
                        c3aVar2 = c3aVar;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: vr1
                            @Override // defpackage.ut5
                            public final Object p(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i4 |= 100663296;
                if ((i2 & 805306368) == 0) {
                    if (uu5Var.i(vt5Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                z3 = true;
                if ((i4 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i4 & 1, z4)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar15 = qr1.a;
                            i4 &= -7169;
                            fjeVarB = kje.b(6, uu5Var);
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            jq1VarA = qr1.a(uu5Var);
                        }
                        if ((i3 & 32) != 0) {
                            s1b s1bVar16 = qr1.a;
                            i4 &= -458753;
                            ur1Var2 = new ur1(0.0f);
                        }
                        if (i7 != 0) {
                            ll1Var2 = null;
                        }
                        if (i9 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i11 != 0) {
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                            c3aVar3 = null;
                        } else {
                            c3aVar3 = c3aVar;
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                        }
                    } else {
                        if (i16 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar17 = qr1.a;
                            i4 &= -7169;
                            fjeVarB = kje.b(6, uu5Var);
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            jq1VarA = qr1.a(uu5Var);
                        }
                        if ((i3 & 32) != 0) {
                            s1b s1bVar18 = qr1.a;
                            i4 &= -458753;
                            ur1Var2 = new ur1(0.0f);
                        }
                        if (i7 != 0) {
                            ll1Var2 = null;
                        }
                        if (i9 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i11 != 0) {
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                            c3aVar3 = null;
                        } else {
                            c3aVar3 = c3aVar;
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                        }
                    }
                    i13 = i4;
                    jq1Var3 = jq1VarA;
                    uu5Var.s();
                    obj = a13.a;
                    if (c3aVar3 == null) {
                        uu5Var.i0(1691726283);
                        objT6 = uu5Var.T();
                        if (objT6 == obj) {
                            objT6 = tb2.h(uu5Var);
                        }
                        uu5Var.r(false);
                        c3aVar4 = (c3a) objT6;
                    } else {
                        uu5Var.i0(-499618164);
                        uu5Var.r(false);
                        c3aVar4 = c3aVar3;
                    }
                    if (z2) {
                        j2 = jq1Var3.a;
                    } else {
                        j2 = jq1Var3.c;
                    }
                    if (z2) {
                        j3 = jq1Var3.b;
                    } else {
                        j3 = jq1Var3.d;
                    }
                    if (ur1Var2 == null) {
                        uu5Var.i0(1691909926);
                        uu5Var.r(false);
                        fjeVar3 = fjeVar3;
                        jq1Var3 = jq1Var3;
                        s1bVar4 = s1bVar4;
                        z6 = z2;
                        ll1Var4 = ll1Var4;
                        c3aVar4 = c3aVar4;
                        ur1Var4 = ur1Var2;
                        c30Var = null;
                    } else {
                        uu5Var.i0(-499611589);
                        i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                        objT = uu5Var.T();
                        if (objT == obj) {
                            objT = new kzf();
                            uu5Var.t0(objT);
                        }
                        kzfVar = (kzf) objT;
                        zG = uu5Var.g(c3aVar4);
                        objT2 = uu5Var.T();
                        if (zG) {
                            objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                            uu5Var.t0(objT2);
                        }
                        jn4.h((ut5) objT2, uu5Var, c3aVar4);
                        s57Var = (s57) ql2.T0(kzfVar);
                        if (z2) {
                            f2 = 0.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        objT3 = uu5Var.T();
                        if (objT3 == obj) {
                            objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                            uu5Var.t0(objT3);
                        }
                        yzVar = (yz) objT3;
                        cf4 cf4Var5 = new cf4(f2);
                        boolean zI6 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                        if (((i14 & 896) ^ 384) > 256) {
                        }
                        zI = zI6 | z3 | uu5Var.i(s57Var);
                        objT4 = uu5Var.T();
                        if (zI) {
                            boolean z14 = z2;
                            ur1 ur1Var12 = ur1Var2;
                            objT4 = new tr1(yzVar, f2, z14, ur1Var12, s57Var, null, (byte) 0);
                            z6 = z14;
                            ur1Var4 = ur1Var12;
                            uu5Var.t0(objT4);
                        } else {
                            boolean z15 = z2;
                            ur1 ur1Var13 = ur1Var2;
                            objT4 = new tr1(yzVar, f2, z15, ur1Var13, s57Var, null, (byte) 0);
                            z6 = z15;
                            ur1Var4 = ur1Var13;
                            uu5Var.t0(objT4);
                        }
                        jn4.h((ut5) objT4, uu5Var, cf4Var5);
                        c30Var = yzVar.d;
                        uu5Var.r(false);
                    }
                    if (c30Var != null) {
                        f3 = ((cf4) c30Var.t.getValue()).q;
                    } else {
                        f3 = 0.0f;
                    }
                    objT5 = uu5Var.T();
                    if (objT5 == obj) {
                        objT5 = new ta1((byte) 13);
                        uu5Var.t0(objT5);
                    }
                    fje fjeVar8 = fjeVar3;
                    ll1 ll1Var9 = ll1Var4;
                    gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar8, j2, j3, 0.0f, f3, ll1Var9, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                    fjeVar2 = fjeVar8;
                    ll1Var3 = ll1Var9;
                    ur1Var3 = ur1Var4;
                    c3aVar2 = c3aVar3;
                    jq1Var2 = jq1Var3;
                    s1bVar3 = s1bVar4;
                    z5 = z6;
                    sr9Var3 = sr9Var4;
                } else {
                    uu5Var.b0();
                    s1bVar3 = s1bVar2;
                    sr9Var3 = sr9Var2;
                    z5 = z2;
                    fjeVar2 = fjeVarB;
                    jq1Var2 = jq1VarA;
                    ur1Var3 = ur1Var2;
                    ll1Var3 = ll1Var2;
                    c3aVar2 = c3aVar;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: vr1
                        @Override // defpackage.ut5
                        public final Object p(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 384;
            z2 = z;
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    fjeVarB = fjeVar;
                    if (uu5Var.g(fjeVarB)) {
                    }
                    i4 |= i17;
                } else {
                    fjeVarB = fjeVar;
                }
                i4 |= i17;
            } else {
                fjeVarB = fjeVar;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    jq1VarA = jq1Var;
                    if (uu5Var.g(jq1VarA)) {
                    }
                    i4 |= i18;
                } else {
                    jq1VarA = jq1Var;
                }
                i4 |= i18;
            } else {
                jq1VarA = jq1Var;
            }
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    ur1Var2 = ur1Var;
                    if (uu5Var.g(ur1Var2)) {
                    }
                    i4 |= i19;
                } else {
                    ur1Var2 = ur1Var;
                }
                i4 |= i19;
            } else {
                ur1Var2 = ur1Var;
            }
            i7 = i3 & 64;
            if (i7 != 0) {
                if ((1572864 & i2) == 0) {
                    ll1Var2 = ll1Var;
                    if (uu5Var.g(ll1Var2)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    i4 |= 12582912;
                    s1bVar2 = s1bVar;
                } else {
                    s1bVar2 = s1bVar;
                    if ((i2 & 12582912) == 0) {
                        if (uu5Var.g(s1bVar2)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 256;
                if (i11 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (uu5Var.g(c3aVar)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & 805306368) == 0) {
                        if (uu5Var.i(vt5Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    z3 = true;
                    if ((i4 & 306783379) != 306783378) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (uu5Var.Y(i4 & 1, z4)) {
                        uu5Var.d0();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                sr9Var2 = pr9.q;
                            }
                            if (i5 != 0) {
                                z2 = true;
                            }
                            if ((i3 & 8) != 0) {
                                s1b s1bVar19 = qr1.a;
                                i4 &= -7169;
                                fjeVarB = kje.b(6, uu5Var);
                            }
                            if ((i3 & 16) != 0) {
                                i4 &= -57345;
                                jq1VarA = qr1.a(uu5Var);
                            }
                            if ((i3 & 32) != 0) {
                                s1b s1bVar110 = qr1.a;
                                i4 &= -458753;
                                ur1Var2 = new ur1(0.0f);
                            }
                            if (i7 != 0) {
                                ll1Var2 = null;
                            }
                            if (i9 != 0) {
                                s1bVar2 = qr1.a;
                            }
                            if (i11 != 0) {
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                                c3aVar3 = null;
                            } else {
                                c3aVar3 = c3aVar;
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                            }
                        } else {
                            if (i16 != 0) {
                                sr9Var2 = pr9.q;
                            }
                            if (i5 != 0) {
                                z2 = true;
                            }
                            if ((i3 & 8) != 0) {
                                s1b s1bVar111 = qr1.a;
                                i4 &= -7169;
                                fjeVarB = kje.b(6, uu5Var);
                            }
                            if ((i3 & 16) != 0) {
                                i4 &= -57345;
                                jq1VarA = qr1.a(uu5Var);
                            }
                            if ((i3 & 32) != 0) {
                                s1b s1bVar112 = qr1.a;
                                i4 &= -458753;
                                ur1Var2 = new ur1(0.0f);
                            }
                            if (i7 != 0) {
                                ll1Var2 = null;
                            }
                            if (i9 != 0) {
                                s1bVar2 = qr1.a;
                            }
                            if (i11 != 0) {
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                                c3aVar3 = null;
                            } else {
                                c3aVar3 = c3aVar;
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                            }
                        }
                        i13 = i4;
                        jq1Var3 = jq1VarA;
                        uu5Var.s();
                        obj = a13.a;
                        if (c3aVar3 == null) {
                            uu5Var.i0(1691726283);
                            objT6 = uu5Var.T();
                            if (objT6 == obj) {
                                objT6 = tb2.h(uu5Var);
                            }
                            uu5Var.r(false);
                            c3aVar4 = (c3a) objT6;
                        } else {
                            uu5Var.i0(-499618164);
                            uu5Var.r(false);
                            c3aVar4 = c3aVar3;
                        }
                        if (z2) {
                            j2 = jq1Var3.a;
                        } else {
                            j2 = jq1Var3.c;
                        }
                        if (z2) {
                            j3 = jq1Var3.b;
                        } else {
                            j3 = jq1Var3.d;
                        }
                        if (ur1Var2 == null) {
                            uu5Var.i0(1691909926);
                            uu5Var.r(false);
                            fjeVar3 = fjeVar3;
                            jq1Var3 = jq1Var3;
                            s1bVar4 = s1bVar4;
                            z6 = z2;
                            ll1Var4 = ll1Var4;
                            c3aVar4 = c3aVar4;
                            ur1Var4 = ur1Var2;
                            c30Var = null;
                        } else {
                            uu5Var.i0(-499611589);
                            i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                            objT = uu5Var.T();
                            if (objT == obj) {
                                objT = new kzf();
                                uu5Var.t0(objT);
                            }
                            kzfVar = (kzf) objT;
                            zG = uu5Var.g(c3aVar4);
                            objT2 = uu5Var.T();
                            if (zG) {
                                objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                                uu5Var.t0(objT2);
                            } else {
                                objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                                uu5Var.t0(objT2);
                            }
                            jn4.h((ut5) objT2, uu5Var, c3aVar4);
                            s57Var = (s57) ql2.T0(kzfVar);
                            if (z2) {
                                f2 = 0.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            objT3 = uu5Var.T();
                            if (objT3 == obj) {
                                objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                                uu5Var.t0(objT3);
                            }
                            yzVar = (yz) objT3;
                            cf4 cf4Var6 = new cf4(f2);
                            boolean zI7 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                            if (((i14 & 896) ^ 384) > 256) {
                            }
                            zI = zI7 | z3 | uu5Var.i(s57Var);
                            objT4 = uu5Var.T();
                            if (zI) {
                                boolean z16 = z2;
                                ur1 ur1Var14 = ur1Var2;
                                objT4 = new tr1(yzVar, f2, z16, ur1Var14, s57Var, null, (byte) 0);
                                z6 = z16;
                                ur1Var4 = ur1Var14;
                                uu5Var.t0(objT4);
                            } else {
                                boolean z17 = z2;
                                ur1 ur1Var15 = ur1Var2;
                                objT4 = new tr1(yzVar, f2, z17, ur1Var15, s57Var, null, (byte) 0);
                                z6 = z17;
                                ur1Var4 = ur1Var15;
                                uu5Var.t0(objT4);
                            }
                            jn4.h((ut5) objT4, uu5Var, cf4Var6);
                            c30Var = yzVar.d;
                            uu5Var.r(false);
                        }
                        if (c30Var != null) {
                            f3 = ((cf4) c30Var.t.getValue()).q;
                        } else {
                            f3 = 0.0f;
                        }
                        objT5 = uu5Var.T();
                        if (objT5 == obj) {
                            objT5 = new ta1((byte) 13);
                            uu5Var.t0(objT5);
                        }
                        fje fjeVar9 = fjeVar3;
                        ll1 ll1Var10 = ll1Var4;
                        gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar9, j2, j3, 0.0f, f3, ll1Var10, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                        fjeVar2 = fjeVar9;
                        ll1Var3 = ll1Var10;
                        ur1Var3 = ur1Var4;
                        c3aVar2 = c3aVar3;
                        jq1Var2 = jq1Var3;
                        s1bVar3 = s1bVar4;
                        z5 = z6;
                        sr9Var3 = sr9Var4;
                    } else {
                        uu5Var.b0();
                        s1bVar3 = s1bVar2;
                        sr9Var3 = sr9Var2;
                        z5 = z2;
                        fjeVar2 = fjeVarB;
                        jq1Var2 = jq1VarA;
                        ur1Var3 = ur1Var2;
                        ll1Var3 = ll1Var2;
                        c3aVar2 = c3aVar;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: vr1
                            @Override // defpackage.ut5
                            public final Object p(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i4 |= 100663296;
                if ((i2 & 805306368) == 0) {
                    if (uu5Var.i(vt5Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                z3 = true;
                if ((i4 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i4 & 1, z4)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar113 = qr1.a;
                            i4 &= -7169;
                            fjeVarB = kje.b(6, uu5Var);
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            jq1VarA = qr1.a(uu5Var);
                        }
                        if ((i3 & 32) != 0) {
                            s1b s1bVar114 = qr1.a;
                            i4 &= -458753;
                            ur1Var2 = new ur1(0.0f);
                        }
                        if (i7 != 0) {
                            ll1Var2 = null;
                        }
                        if (i9 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i11 != 0) {
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                            c3aVar3 = null;
                        } else {
                            c3aVar3 = c3aVar;
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                        }
                    } else {
                        if (i16 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar115 = qr1.a;
                            i4 &= -7169;
                            fjeVarB = kje.b(6, uu5Var);
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            jq1VarA = qr1.a(uu5Var);
                        }
                        if ((i3 & 32) != 0) {
                            s1b s1bVar116 = qr1.a;
                            i4 &= -458753;
                            ur1Var2 = new ur1(0.0f);
                        }
                        if (i7 != 0) {
                            ll1Var2 = null;
                        }
                        if (i9 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i11 != 0) {
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                            c3aVar3 = null;
                        } else {
                            c3aVar3 = c3aVar;
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                        }
                    }
                    i13 = i4;
                    jq1Var3 = jq1VarA;
                    uu5Var.s();
                    obj = a13.a;
                    if (c3aVar3 == null) {
                        uu5Var.i0(1691726283);
                        objT6 = uu5Var.T();
                        if (objT6 == obj) {
                            objT6 = tb2.h(uu5Var);
                        }
                        uu5Var.r(false);
                        c3aVar4 = (c3a) objT6;
                    } else {
                        uu5Var.i0(-499618164);
                        uu5Var.r(false);
                        c3aVar4 = c3aVar3;
                    }
                    if (z2) {
                        j2 = jq1Var3.a;
                    } else {
                        j2 = jq1Var3.c;
                    }
                    if (z2) {
                        j3 = jq1Var3.b;
                    } else {
                        j3 = jq1Var3.d;
                    }
                    if (ur1Var2 == null) {
                        uu5Var.i0(1691909926);
                        uu5Var.r(false);
                        fjeVar3 = fjeVar3;
                        jq1Var3 = jq1Var3;
                        s1bVar4 = s1bVar4;
                        z6 = z2;
                        ll1Var4 = ll1Var4;
                        c3aVar4 = c3aVar4;
                        ur1Var4 = ur1Var2;
                        c30Var = null;
                    } else {
                        uu5Var.i0(-499611589);
                        i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                        objT = uu5Var.T();
                        if (objT == obj) {
                            objT = new kzf();
                            uu5Var.t0(objT);
                        }
                        kzfVar = (kzf) objT;
                        zG = uu5Var.g(c3aVar4);
                        objT2 = uu5Var.T();
                        if (zG) {
                            objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                            uu5Var.t0(objT2);
                        }
                        jn4.h((ut5) objT2, uu5Var, c3aVar4);
                        s57Var = (s57) ql2.T0(kzfVar);
                        if (z2) {
                            f2 = 0.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        objT3 = uu5Var.T();
                        if (objT3 == obj) {
                            objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                            uu5Var.t0(objT3);
                        }
                        yzVar = (yz) objT3;
                        cf4 cf4Var7 = new cf4(f2);
                        boolean zI8 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                        if (((i14 & 896) ^ 384) > 256) {
                        }
                        zI = zI8 | z3 | uu5Var.i(s57Var);
                        objT4 = uu5Var.T();
                        if (zI) {
                            boolean z18 = z2;
                            ur1 ur1Var16 = ur1Var2;
                            objT4 = new tr1(yzVar, f2, z18, ur1Var16, s57Var, null, (byte) 0);
                            z6 = z18;
                            ur1Var4 = ur1Var16;
                            uu5Var.t0(objT4);
                        } else {
                            boolean z19 = z2;
                            ur1 ur1Var17 = ur1Var2;
                            objT4 = new tr1(yzVar, f2, z19, ur1Var17, s57Var, null, (byte) 0);
                            z6 = z19;
                            ur1Var4 = ur1Var17;
                            uu5Var.t0(objT4);
                        }
                        jn4.h((ut5) objT4, uu5Var, cf4Var7);
                        c30Var = yzVar.d;
                        uu5Var.r(false);
                    }
                    if (c30Var != null) {
                        f3 = ((cf4) c30Var.t.getValue()).q;
                    } else {
                        f3 = 0.0f;
                    }
                    objT5 = uu5Var.T();
                    if (objT5 == obj) {
                        objT5 = new ta1((byte) 13);
                        uu5Var.t0(objT5);
                    }
                    fje fjeVar10 = fjeVar3;
                    ll1 ll1Var11 = ll1Var4;
                    gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar10, j2, j3, 0.0f, f3, ll1Var11, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                    fjeVar2 = fjeVar10;
                    ll1Var3 = ll1Var11;
                    ur1Var3 = ur1Var4;
                    c3aVar2 = c3aVar3;
                    jq1Var2 = jq1Var3;
                    s1bVar3 = s1bVar4;
                    z5 = z6;
                    sr9Var3 = sr9Var4;
                } else {
                    uu5Var.b0();
                    s1bVar3 = s1bVar2;
                    sr9Var3 = sr9Var2;
                    z5 = z2;
                    fjeVar2 = fjeVarB;
                    jq1Var2 = jq1VarA;
                    ur1Var3 = ur1Var2;
                    ll1Var3 = ll1Var2;
                    c3aVar2 = c3aVar;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: vr1
                        @Override // defpackage.ut5
                        public final Object p(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            ll1Var2 = ll1Var;
            i9 = i3 & 128;
            if (i9 != 0) {
                i4 |= 12582912;
                s1bVar2 = s1bVar;
            } else {
                s1bVar2 = s1bVar;
                if ((i2 & 12582912) == 0) {
                    if (uu5Var.g(s1bVar2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (uu5Var.g(c3aVar)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i4 |= i12;
                }
                if ((i2 & 805306368) == 0) {
                    if (uu5Var.i(vt5Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                z3 = true;
                if ((i4 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i4 & 1, z4)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar117 = qr1.a;
                            i4 &= -7169;
                            fjeVarB = kje.b(6, uu5Var);
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            jq1VarA = qr1.a(uu5Var);
                        }
                        if ((i3 & 32) != 0) {
                            s1b s1bVar118 = qr1.a;
                            i4 &= -458753;
                            ur1Var2 = new ur1(0.0f);
                        }
                        if (i7 != 0) {
                            ll1Var2 = null;
                        }
                        if (i9 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i11 != 0) {
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                            c3aVar3 = null;
                        } else {
                            c3aVar3 = c3aVar;
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                        }
                    } else {
                        if (i16 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar119 = qr1.a;
                            i4 &= -7169;
                            fjeVarB = kje.b(6, uu5Var);
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            jq1VarA = qr1.a(uu5Var);
                        }
                        if ((i3 & 32) != 0) {
                            s1b s1bVar1110 = qr1.a;
                            i4 &= -458753;
                            ur1Var2 = new ur1(0.0f);
                        }
                        if (i7 != 0) {
                            ll1Var2 = null;
                        }
                        if (i9 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i11 != 0) {
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                            c3aVar3 = null;
                        } else {
                            c3aVar3 = c3aVar;
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                        }
                    }
                    i13 = i4;
                    jq1Var3 = jq1VarA;
                    uu5Var.s();
                    obj = a13.a;
                    if (c3aVar3 == null) {
                        uu5Var.i0(1691726283);
                        objT6 = uu5Var.T();
                        if (objT6 == obj) {
                            objT6 = tb2.h(uu5Var);
                        }
                        uu5Var.r(false);
                        c3aVar4 = (c3a) objT6;
                    } else {
                        uu5Var.i0(-499618164);
                        uu5Var.r(false);
                        c3aVar4 = c3aVar3;
                    }
                    if (z2) {
                        j2 = jq1Var3.a;
                    } else {
                        j2 = jq1Var3.c;
                    }
                    if (z2) {
                        j3 = jq1Var3.b;
                    } else {
                        j3 = jq1Var3.d;
                    }
                    if (ur1Var2 == null) {
                        uu5Var.i0(1691909926);
                        uu5Var.r(false);
                        fjeVar3 = fjeVar3;
                        jq1Var3 = jq1Var3;
                        s1bVar4 = s1bVar4;
                        z6 = z2;
                        ll1Var4 = ll1Var4;
                        c3aVar4 = c3aVar4;
                        ur1Var4 = ur1Var2;
                        c30Var = null;
                    } else {
                        uu5Var.i0(-499611589);
                        i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                        objT = uu5Var.T();
                        if (objT == obj) {
                            objT = new kzf();
                            uu5Var.t0(objT);
                        }
                        kzfVar = (kzf) objT;
                        zG = uu5Var.g(c3aVar4);
                        objT2 = uu5Var.T();
                        if (zG) {
                            objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                            uu5Var.t0(objT2);
                        }
                        jn4.h((ut5) objT2, uu5Var, c3aVar4);
                        s57Var = (s57) ql2.T0(kzfVar);
                        if (z2) {
                            f2 = 0.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        objT3 = uu5Var.T();
                        if (objT3 == obj) {
                            objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                            uu5Var.t0(objT3);
                        }
                        yzVar = (yz) objT3;
                        cf4 cf4Var8 = new cf4(f2);
                        boolean zI9 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                        if (((i14 & 896) ^ 384) > 256) {
                        }
                        zI = zI9 | z3 | uu5Var.i(s57Var);
                        objT4 = uu5Var.T();
                        if (zI) {
                            boolean z110 = z2;
                            ur1 ur1Var18 = ur1Var2;
                            objT4 = new tr1(yzVar, f2, z110, ur1Var18, s57Var, null, (byte) 0);
                            z6 = z110;
                            ur1Var4 = ur1Var18;
                            uu5Var.t0(objT4);
                        } else {
                            boolean z111 = z2;
                            ur1 ur1Var19 = ur1Var2;
                            objT4 = new tr1(yzVar, f2, z111, ur1Var19, s57Var, null, (byte) 0);
                            z6 = z111;
                            ur1Var4 = ur1Var19;
                            uu5Var.t0(objT4);
                        }
                        jn4.h((ut5) objT4, uu5Var, cf4Var8);
                        c30Var = yzVar.d;
                        uu5Var.r(false);
                    }
                    if (c30Var != null) {
                        f3 = ((cf4) c30Var.t.getValue()).q;
                    } else {
                        f3 = 0.0f;
                    }
                    objT5 = uu5Var.T();
                    if (objT5 == obj) {
                        objT5 = new ta1((byte) 13);
                        uu5Var.t0(objT5);
                    }
                    fje fjeVar11 = fjeVar3;
                    ll1 ll1Var12 = ll1Var4;
                    gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar11, j2, j3, 0.0f, f3, ll1Var12, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                    fjeVar2 = fjeVar11;
                    ll1Var3 = ll1Var12;
                    ur1Var3 = ur1Var4;
                    c3aVar2 = c3aVar3;
                    jq1Var2 = jq1Var3;
                    s1bVar3 = s1bVar4;
                    z5 = z6;
                    sr9Var3 = sr9Var4;
                } else {
                    uu5Var.b0();
                    s1bVar3 = s1bVar2;
                    sr9Var3 = sr9Var2;
                    z5 = z2;
                    fjeVar2 = fjeVarB;
                    jq1Var2 = jq1VarA;
                    ur1Var3 = ur1Var2;
                    ll1Var3 = ll1Var2;
                    c3aVar2 = c3aVar;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: vr1
                        @Override // defpackage.ut5
                        public final Object p(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 100663296;
            if ((i2 & 805306368) == 0) {
                if (uu5Var.i(vt5Var)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i4 |= i15;
            }
            z3 = true;
            if ((i4 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i4 & 1, z4)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        s1b s1bVar1111 = qr1.a;
                        i4 &= -7169;
                        fjeVarB = kje.b(6, uu5Var);
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        jq1VarA = qr1.a(uu5Var);
                    }
                    if ((i3 & 32) != 0) {
                        s1b s1bVar1112 = qr1.a;
                        i4 &= -458753;
                        ur1Var2 = new ur1(0.0f);
                    }
                    if (i7 != 0) {
                        ll1Var2 = null;
                    }
                    if (i9 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    if (i11 != 0) {
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                        c3aVar3 = null;
                    } else {
                        c3aVar3 = c3aVar;
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                    }
                } else {
                    if (i16 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        s1b s1bVar1113 = qr1.a;
                        i4 &= -7169;
                        fjeVarB = kje.b(6, uu5Var);
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        jq1VarA = qr1.a(uu5Var);
                    }
                    if ((i3 & 32) != 0) {
                        s1b s1bVar1114 = qr1.a;
                        i4 &= -458753;
                        ur1Var2 = new ur1(0.0f);
                    }
                    if (i7 != 0) {
                        ll1Var2 = null;
                    }
                    if (i9 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    if (i11 != 0) {
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                        c3aVar3 = null;
                    } else {
                        c3aVar3 = c3aVar;
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                    }
                }
                i13 = i4;
                jq1Var3 = jq1VarA;
                uu5Var.s();
                obj = a13.a;
                if (c3aVar3 == null) {
                    uu5Var.i0(1691726283);
                    objT6 = uu5Var.T();
                    if (objT6 == obj) {
                        objT6 = tb2.h(uu5Var);
                    }
                    uu5Var.r(false);
                    c3aVar4 = (c3a) objT6;
                } else {
                    uu5Var.i0(-499618164);
                    uu5Var.r(false);
                    c3aVar4 = c3aVar3;
                }
                if (z2) {
                    j2 = jq1Var3.a;
                } else {
                    j2 = jq1Var3.c;
                }
                if (z2) {
                    j3 = jq1Var3.b;
                } else {
                    j3 = jq1Var3.d;
                }
                if (ur1Var2 == null) {
                    uu5Var.i0(1691909926);
                    uu5Var.r(false);
                    fjeVar3 = fjeVar3;
                    jq1Var3 = jq1Var3;
                    s1bVar4 = s1bVar4;
                    z6 = z2;
                    ll1Var4 = ll1Var4;
                    c3aVar4 = c3aVar4;
                    ur1Var4 = ur1Var2;
                    c30Var = null;
                } else {
                    uu5Var.i0(-499611589);
                    i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                    objT = uu5Var.T();
                    if (objT == obj) {
                        objT = new kzf();
                        uu5Var.t0(objT);
                    }
                    kzfVar = (kzf) objT;
                    zG = uu5Var.g(c3aVar4);
                    objT2 = uu5Var.T();
                    if (zG) {
                        objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                        uu5Var.t0(objT2);
                    }
                    jn4.h((ut5) objT2, uu5Var, c3aVar4);
                    s57Var = (s57) ql2.T0(kzfVar);
                    if (z2) {
                        f2 = 0.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    objT3 = uu5Var.T();
                    if (objT3 == obj) {
                        objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                        uu5Var.t0(objT3);
                    }
                    yzVar = (yz) objT3;
                    cf4 cf4Var9 = new cf4(f2);
                    boolean zI10 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                    if (((i14 & 896) ^ 384) > 256) {
                    }
                    zI = zI10 | z3 | uu5Var.i(s57Var);
                    objT4 = uu5Var.T();
                    if (zI) {
                        boolean z112 = z2;
                        ur1 ur1Var110 = ur1Var2;
                        objT4 = new tr1(yzVar, f2, z112, ur1Var110, s57Var, null, (byte) 0);
                        z6 = z112;
                        ur1Var4 = ur1Var110;
                        uu5Var.t0(objT4);
                    } else {
                        boolean z113 = z2;
                        ur1 ur1Var111 = ur1Var2;
                        objT4 = new tr1(yzVar, f2, z113, ur1Var111, s57Var, null, (byte) 0);
                        z6 = z113;
                        ur1Var4 = ur1Var111;
                        uu5Var.t0(objT4);
                    }
                    jn4.h((ut5) objT4, uu5Var, cf4Var9);
                    c30Var = yzVar.d;
                    uu5Var.r(false);
                }
                if (c30Var != null) {
                    f3 = ((cf4) c30Var.t.getValue()).q;
                } else {
                    f3 = 0.0f;
                }
                objT5 = uu5Var.T();
                if (objT5 == obj) {
                    objT5 = new ta1((byte) 13);
                    uu5Var.t0(objT5);
                }
                fje fjeVar12 = fjeVar3;
                ll1 ll1Var13 = ll1Var4;
                gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar12, j2, j3, 0.0f, f3, ll1Var13, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                fjeVar2 = fjeVar12;
                ll1Var3 = ll1Var13;
                ur1Var3 = ur1Var4;
                c3aVar2 = c3aVar3;
                jq1Var2 = jq1Var3;
                s1bVar3 = s1bVar4;
                z5 = z6;
                sr9Var3 = sr9Var4;
            } else {
                uu5Var.b0();
                s1bVar3 = s1bVar2;
                sr9Var3 = sr9Var2;
                z5 = z2;
                fjeVar2 = fjeVarB;
                jq1Var2 = jq1VarA;
                ur1Var3 = ur1Var2;
                ll1Var3 = ll1Var2;
                c3aVar2 = c3aVar;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: vr1
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 48;
        sr9Var2 = sr9Var;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                z2 = z;
                if (uu5Var.h(z2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    fjeVarB = fjeVar;
                    if (uu5Var.g(fjeVarB)) {
                    }
                    i4 |= i17;
                } else {
                    fjeVarB = fjeVar;
                }
                i4 |= i17;
            } else {
                fjeVarB = fjeVar;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    jq1VarA = jq1Var;
                    if (uu5Var.g(jq1VarA)) {
                    }
                    i4 |= i18;
                } else {
                    jq1VarA = jq1Var;
                }
                i4 |= i18;
            } else {
                jq1VarA = jq1Var;
            }
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    ur1Var2 = ur1Var;
                    if (uu5Var.g(ur1Var2)) {
                    }
                    i4 |= i19;
                } else {
                    ur1Var2 = ur1Var;
                }
                i4 |= i19;
            } else {
                ur1Var2 = ur1Var;
            }
            i7 = i3 & 64;
            if (i7 != 0) {
                if ((1572864 & i2) == 0) {
                    ll1Var2 = ll1Var;
                    if (uu5Var.g(ll1Var2)) {
                        i8 = 1048576;
                    } else {
                        i8 = 524288;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 128;
                if (i9 != 0) {
                    i4 |= 12582912;
                    s1bVar2 = s1bVar;
                } else {
                    s1bVar2 = s1bVar;
                    if ((i2 & 12582912) == 0) {
                        if (uu5Var.g(s1bVar2)) {
                            i10 = 8388608;
                        } else {
                            i10 = 4194304;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 256;
                if (i11 != 0) {
                    if ((i2 & 100663296) == 0) {
                        if (uu5Var.g(c3aVar)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i4 |= i12;
                    }
                    if ((i2 & 805306368) == 0) {
                        if (uu5Var.i(vt5Var)) {
                            i15 = 536870912;
                        } else {
                            i15 = 268435456;
                        }
                        i4 |= i15;
                    }
                    z3 = true;
                    if ((i4 & 306783379) != 306783378) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (uu5Var.Y(i4 & 1, z4)) {
                        uu5Var.d0();
                        if ((i2 & 1) != 0) {
                            if (i16 != 0) {
                                sr9Var2 = pr9.q;
                            }
                            if (i5 != 0) {
                                z2 = true;
                            }
                            if ((i3 & 8) != 0) {
                                s1b s1bVar1115 = qr1.a;
                                i4 &= -7169;
                                fjeVarB = kje.b(6, uu5Var);
                            }
                            if ((i3 & 16) != 0) {
                                i4 &= -57345;
                                jq1VarA = qr1.a(uu5Var);
                            }
                            if ((i3 & 32) != 0) {
                                s1b s1bVar1116 = qr1.a;
                                i4 &= -458753;
                                ur1Var2 = new ur1(0.0f);
                            }
                            if (i7 != 0) {
                                ll1Var2 = null;
                            }
                            if (i9 != 0) {
                                s1bVar2 = qr1.a;
                            }
                            if (i11 != 0) {
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                                c3aVar3 = null;
                            } else {
                                c3aVar3 = c3aVar;
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                            }
                        } else {
                            if (i16 != 0) {
                                sr9Var2 = pr9.q;
                            }
                            if (i5 != 0) {
                                z2 = true;
                            }
                            if ((i3 & 8) != 0) {
                                s1b s1bVar1117 = qr1.a;
                                i4 &= -7169;
                                fjeVarB = kje.b(6, uu5Var);
                            }
                            if ((i3 & 16) != 0) {
                                i4 &= -57345;
                                jq1VarA = qr1.a(uu5Var);
                            }
                            if ((i3 & 32) != 0) {
                                s1b s1bVar1118 = qr1.a;
                                i4 &= -458753;
                                ur1Var2 = new ur1(0.0f);
                            }
                            if (i7 != 0) {
                                ll1Var2 = null;
                            }
                            if (i9 != 0) {
                                s1bVar2 = qr1.a;
                            }
                            if (i11 != 0) {
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                                c3aVar3 = null;
                            } else {
                                c3aVar3 = c3aVar;
                                s1bVar4 = s1bVar2;
                                sr9Var4 = sr9Var2;
                                fjeVar3 = fjeVarB;
                                ll1Var4 = ll1Var2;
                            }
                        }
                        i13 = i4;
                        jq1Var3 = jq1VarA;
                        uu5Var.s();
                        obj = a13.a;
                        if (c3aVar3 == null) {
                            uu5Var.i0(1691726283);
                            objT6 = uu5Var.T();
                            if (objT6 == obj) {
                                objT6 = tb2.h(uu5Var);
                            }
                            uu5Var.r(false);
                            c3aVar4 = (c3a) objT6;
                        } else {
                            uu5Var.i0(-499618164);
                            uu5Var.r(false);
                            c3aVar4 = c3aVar3;
                        }
                        if (z2) {
                            j2 = jq1Var3.a;
                        } else {
                            j2 = jq1Var3.c;
                        }
                        if (z2) {
                            j3 = jq1Var3.b;
                        } else {
                            j3 = jq1Var3.d;
                        }
                        if (ur1Var2 == null) {
                            uu5Var.i0(1691909926);
                            uu5Var.r(false);
                            fjeVar3 = fjeVar3;
                            jq1Var3 = jq1Var3;
                            s1bVar4 = s1bVar4;
                            z6 = z2;
                            ll1Var4 = ll1Var4;
                            c3aVar4 = c3aVar4;
                            ur1Var4 = ur1Var2;
                            c30Var = null;
                        } else {
                            uu5Var.i0(-499611589);
                            i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                            objT = uu5Var.T();
                            if (objT == obj) {
                                objT = new kzf();
                                uu5Var.t0(objT);
                            }
                            kzfVar = (kzf) objT;
                            zG = uu5Var.g(c3aVar4);
                            objT2 = uu5Var.T();
                            if (zG) {
                                objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                                uu5Var.t0(objT2);
                            } else {
                                objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                                uu5Var.t0(objT2);
                            }
                            jn4.h((ut5) objT2, uu5Var, c3aVar4);
                            s57Var = (s57) ql2.T0(kzfVar);
                            if (z2) {
                                f2 = 0.0f;
                            } else {
                                f2 = 0.0f;
                            }
                            objT3 = uu5Var.T();
                            if (objT3 == obj) {
                                objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                                uu5Var.t0(objT3);
                            }
                            yzVar = (yz) objT3;
                            cf4 cf4Var10 = new cf4(f2);
                            boolean zI11 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                            if (((i14 & 896) ^ 384) > 256) {
                            }
                            zI = zI11 | z3 | uu5Var.i(s57Var);
                            objT4 = uu5Var.T();
                            if (zI) {
                                boolean z114 = z2;
                                ur1 ur1Var112 = ur1Var2;
                                objT4 = new tr1(yzVar, f2, z114, ur1Var112, s57Var, null, (byte) 0);
                                z6 = z114;
                                ur1Var4 = ur1Var112;
                                uu5Var.t0(objT4);
                            } else {
                                boolean z115 = z2;
                                ur1 ur1Var113 = ur1Var2;
                                objT4 = new tr1(yzVar, f2, z115, ur1Var113, s57Var, null, (byte) 0);
                                z6 = z115;
                                ur1Var4 = ur1Var113;
                                uu5Var.t0(objT4);
                            }
                            jn4.h((ut5) objT4, uu5Var, cf4Var10);
                            c30Var = yzVar.d;
                            uu5Var.r(false);
                        }
                        if (c30Var != null) {
                            f3 = ((cf4) c30Var.t.getValue()).q;
                        } else {
                            f3 = 0.0f;
                        }
                        objT5 = uu5Var.T();
                        if (objT5 == obj) {
                            objT5 = new ta1((byte) 13);
                            uu5Var.t0(objT5);
                        }
                        fje fjeVar13 = fjeVar3;
                        ll1 ll1Var14 = ll1Var4;
                        gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar13, j2, j3, 0.0f, f3, ll1Var14, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                        fjeVar2 = fjeVar13;
                        ll1Var3 = ll1Var14;
                        ur1Var3 = ur1Var4;
                        c3aVar2 = c3aVar3;
                        jq1Var2 = jq1Var3;
                        s1bVar3 = s1bVar4;
                        z5 = z6;
                        sr9Var3 = sr9Var4;
                    } else {
                        uu5Var.b0();
                        s1bVar3 = s1bVar2;
                        sr9Var3 = sr9Var2;
                        z5 = z2;
                        fjeVar2 = fjeVarB;
                        jq1Var2 = jq1VarA;
                        ur1Var3 = ur1Var2;
                        ll1Var3 = ll1Var2;
                        c3aVar2 = c3aVar;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new ut5() { // from class: vr1
                            @Override // defpackage.ut5
                            public final Object p(Object obj2, Object obj3) {
                                ((Integer) obj3).getClass();
                                rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                                return woi.a;
                            }
                        };
                    }
                }
                i4 |= 100663296;
                if ((i2 & 805306368) == 0) {
                    if (uu5Var.i(vt5Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                z3 = true;
                if ((i4 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i4 & 1, z4)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar1119 = qr1.a;
                            i4 &= -7169;
                            fjeVarB = kje.b(6, uu5Var);
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            jq1VarA = qr1.a(uu5Var);
                        }
                        if ((i3 & 32) != 0) {
                            s1b s1bVar11110 = qr1.a;
                            i4 &= -458753;
                            ur1Var2 = new ur1(0.0f);
                        }
                        if (i7 != 0) {
                            ll1Var2 = null;
                        }
                        if (i9 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i11 != 0) {
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                            c3aVar3 = null;
                        } else {
                            c3aVar3 = c3aVar;
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                        }
                    } else {
                        if (i16 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar11111 = qr1.a;
                            i4 &= -7169;
                            fjeVarB = kje.b(6, uu5Var);
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            jq1VarA = qr1.a(uu5Var);
                        }
                        if ((i3 & 32) != 0) {
                            s1b s1bVar11112 = qr1.a;
                            i4 &= -458753;
                            ur1Var2 = new ur1(0.0f);
                        }
                        if (i7 != 0) {
                            ll1Var2 = null;
                        }
                        if (i9 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i11 != 0) {
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                            c3aVar3 = null;
                        } else {
                            c3aVar3 = c3aVar;
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                        }
                    }
                    i13 = i4;
                    jq1Var3 = jq1VarA;
                    uu5Var.s();
                    obj = a13.a;
                    if (c3aVar3 == null) {
                        uu5Var.i0(1691726283);
                        objT6 = uu5Var.T();
                        if (objT6 == obj) {
                            objT6 = tb2.h(uu5Var);
                        }
                        uu5Var.r(false);
                        c3aVar4 = (c3a) objT6;
                    } else {
                        uu5Var.i0(-499618164);
                        uu5Var.r(false);
                        c3aVar4 = c3aVar3;
                    }
                    if (z2) {
                        j2 = jq1Var3.a;
                    } else {
                        j2 = jq1Var3.c;
                    }
                    if (z2) {
                        j3 = jq1Var3.b;
                    } else {
                        j3 = jq1Var3.d;
                    }
                    if (ur1Var2 == null) {
                        uu5Var.i0(1691909926);
                        uu5Var.r(false);
                        fjeVar3 = fjeVar3;
                        jq1Var3 = jq1Var3;
                        s1bVar4 = s1bVar4;
                        z6 = z2;
                        ll1Var4 = ll1Var4;
                        c3aVar4 = c3aVar4;
                        ur1Var4 = ur1Var2;
                        c30Var = null;
                    } else {
                        uu5Var.i0(-499611589);
                        i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                        objT = uu5Var.T();
                        if (objT == obj) {
                            objT = new kzf();
                            uu5Var.t0(objT);
                        }
                        kzfVar = (kzf) objT;
                        zG = uu5Var.g(c3aVar4);
                        objT2 = uu5Var.T();
                        if (zG) {
                            objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                            uu5Var.t0(objT2);
                        }
                        jn4.h((ut5) objT2, uu5Var, c3aVar4);
                        s57Var = (s57) ql2.T0(kzfVar);
                        if (z2) {
                            f2 = 0.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        objT3 = uu5Var.T();
                        if (objT3 == obj) {
                            objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                            uu5Var.t0(objT3);
                        }
                        yzVar = (yz) objT3;
                        cf4 cf4Var11 = new cf4(f2);
                        boolean zI12 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                        if (((i14 & 896) ^ 384) > 256) {
                        }
                        zI = zI12 | z3 | uu5Var.i(s57Var);
                        objT4 = uu5Var.T();
                        if (zI) {
                            boolean z116 = z2;
                            ur1 ur1Var114 = ur1Var2;
                            objT4 = new tr1(yzVar, f2, z116, ur1Var114, s57Var, null, (byte) 0);
                            z6 = z116;
                            ur1Var4 = ur1Var114;
                            uu5Var.t0(objT4);
                        } else {
                            boolean z117 = z2;
                            ur1 ur1Var115 = ur1Var2;
                            objT4 = new tr1(yzVar, f2, z117, ur1Var115, s57Var, null, (byte) 0);
                            z6 = z117;
                            ur1Var4 = ur1Var115;
                            uu5Var.t0(objT4);
                        }
                        jn4.h((ut5) objT4, uu5Var, cf4Var11);
                        c30Var = yzVar.d;
                        uu5Var.r(false);
                    }
                    if (c30Var != null) {
                        f3 = ((cf4) c30Var.t.getValue()).q;
                    } else {
                        f3 = 0.0f;
                    }
                    objT5 = uu5Var.T();
                    if (objT5 == obj) {
                        objT5 = new ta1((byte) 13);
                        uu5Var.t0(objT5);
                    }
                    fje fjeVar14 = fjeVar3;
                    ll1 ll1Var15 = ll1Var4;
                    gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar14, j2, j3, 0.0f, f3, ll1Var15, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                    fjeVar2 = fjeVar14;
                    ll1Var3 = ll1Var15;
                    ur1Var3 = ur1Var4;
                    c3aVar2 = c3aVar3;
                    jq1Var2 = jq1Var3;
                    s1bVar3 = s1bVar4;
                    z5 = z6;
                    sr9Var3 = sr9Var4;
                } else {
                    uu5Var.b0();
                    s1bVar3 = s1bVar2;
                    sr9Var3 = sr9Var2;
                    z5 = z2;
                    fjeVar2 = fjeVarB;
                    jq1Var2 = jq1VarA;
                    ur1Var3 = ur1Var2;
                    ll1Var3 = ll1Var2;
                    c3aVar2 = c3aVar;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: vr1
                        @Override // defpackage.ut5
                        public final Object p(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 1572864;
            ll1Var2 = ll1Var;
            i9 = i3 & 128;
            if (i9 != 0) {
                i4 |= 12582912;
                s1bVar2 = s1bVar;
            } else {
                s1bVar2 = s1bVar;
                if ((i2 & 12582912) == 0) {
                    if (uu5Var.g(s1bVar2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (uu5Var.g(c3aVar)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i4 |= i12;
                }
                if ((i2 & 805306368) == 0) {
                    if (uu5Var.i(vt5Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                z3 = true;
                if ((i4 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i4 & 1, z4)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar11113 = qr1.a;
                            i4 &= -7169;
                            fjeVarB = kje.b(6, uu5Var);
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            jq1VarA = qr1.a(uu5Var);
                        }
                        if ((i3 & 32) != 0) {
                            s1b s1bVar11114 = qr1.a;
                            i4 &= -458753;
                            ur1Var2 = new ur1(0.0f);
                        }
                        if (i7 != 0) {
                            ll1Var2 = null;
                        }
                        if (i9 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i11 != 0) {
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                            c3aVar3 = null;
                        } else {
                            c3aVar3 = c3aVar;
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                        }
                    } else {
                        if (i16 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar11115 = qr1.a;
                            i4 &= -7169;
                            fjeVarB = kje.b(6, uu5Var);
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            jq1VarA = qr1.a(uu5Var);
                        }
                        if ((i3 & 32) != 0) {
                            s1b s1bVar11116 = qr1.a;
                            i4 &= -458753;
                            ur1Var2 = new ur1(0.0f);
                        }
                        if (i7 != 0) {
                            ll1Var2 = null;
                        }
                        if (i9 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i11 != 0) {
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                            c3aVar3 = null;
                        } else {
                            c3aVar3 = c3aVar;
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                        }
                    }
                    i13 = i4;
                    jq1Var3 = jq1VarA;
                    uu5Var.s();
                    obj = a13.a;
                    if (c3aVar3 == null) {
                        uu5Var.i0(1691726283);
                        objT6 = uu5Var.T();
                        if (objT6 == obj) {
                            objT6 = tb2.h(uu5Var);
                        }
                        uu5Var.r(false);
                        c3aVar4 = (c3a) objT6;
                    } else {
                        uu5Var.i0(-499618164);
                        uu5Var.r(false);
                        c3aVar4 = c3aVar3;
                    }
                    if (z2) {
                        j2 = jq1Var3.a;
                    } else {
                        j2 = jq1Var3.c;
                    }
                    if (z2) {
                        j3 = jq1Var3.b;
                    } else {
                        j3 = jq1Var3.d;
                    }
                    if (ur1Var2 == null) {
                        uu5Var.i0(1691909926);
                        uu5Var.r(false);
                        fjeVar3 = fjeVar3;
                        jq1Var3 = jq1Var3;
                        s1bVar4 = s1bVar4;
                        z6 = z2;
                        ll1Var4 = ll1Var4;
                        c3aVar4 = c3aVar4;
                        ur1Var4 = ur1Var2;
                        c30Var = null;
                    } else {
                        uu5Var.i0(-499611589);
                        i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                        objT = uu5Var.T();
                        if (objT == obj) {
                            objT = new kzf();
                            uu5Var.t0(objT);
                        }
                        kzfVar = (kzf) objT;
                        zG = uu5Var.g(c3aVar4);
                        objT2 = uu5Var.T();
                        if (zG) {
                            objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                            uu5Var.t0(objT2);
                        }
                        jn4.h((ut5) objT2, uu5Var, c3aVar4);
                        s57Var = (s57) ql2.T0(kzfVar);
                        if (z2) {
                            f2 = 0.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        objT3 = uu5Var.T();
                        if (objT3 == obj) {
                            objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                            uu5Var.t0(objT3);
                        }
                        yzVar = (yz) objT3;
                        cf4 cf4Var12 = new cf4(f2);
                        boolean zI13 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                        if (((i14 & 896) ^ 384) > 256) {
                        }
                        zI = zI13 | z3 | uu5Var.i(s57Var);
                        objT4 = uu5Var.T();
                        if (zI) {
                            boolean z118 = z2;
                            ur1 ur1Var116 = ur1Var2;
                            objT4 = new tr1(yzVar, f2, z118, ur1Var116, s57Var, null, (byte) 0);
                            z6 = z118;
                            ur1Var4 = ur1Var116;
                            uu5Var.t0(objT4);
                        } else {
                            boolean z119 = z2;
                            ur1 ur1Var117 = ur1Var2;
                            objT4 = new tr1(yzVar, f2, z119, ur1Var117, s57Var, null, (byte) 0);
                            z6 = z119;
                            ur1Var4 = ur1Var117;
                            uu5Var.t0(objT4);
                        }
                        jn4.h((ut5) objT4, uu5Var, cf4Var12);
                        c30Var = yzVar.d;
                        uu5Var.r(false);
                    }
                    if (c30Var != null) {
                        f3 = ((cf4) c30Var.t.getValue()).q;
                    } else {
                        f3 = 0.0f;
                    }
                    objT5 = uu5Var.T();
                    if (objT5 == obj) {
                        objT5 = new ta1((byte) 13);
                        uu5Var.t0(objT5);
                    }
                    fje fjeVar15 = fjeVar3;
                    ll1 ll1Var16 = ll1Var4;
                    gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar15, j2, j3, 0.0f, f3, ll1Var16, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                    fjeVar2 = fjeVar15;
                    ll1Var3 = ll1Var16;
                    ur1Var3 = ur1Var4;
                    c3aVar2 = c3aVar3;
                    jq1Var2 = jq1Var3;
                    s1bVar3 = s1bVar4;
                    z5 = z6;
                    sr9Var3 = sr9Var4;
                } else {
                    uu5Var.b0();
                    s1bVar3 = s1bVar2;
                    sr9Var3 = sr9Var2;
                    z5 = z2;
                    fjeVar2 = fjeVarB;
                    jq1Var2 = jq1VarA;
                    ur1Var3 = ur1Var2;
                    ll1Var3 = ll1Var2;
                    c3aVar2 = c3aVar;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: vr1
                        @Override // defpackage.ut5
                        public final Object p(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 100663296;
            if ((i2 & 805306368) == 0) {
                if (uu5Var.i(vt5Var)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i4 |= i15;
            }
            z3 = true;
            if ((i4 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i4 & 1, z4)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        s1b s1bVar11117 = qr1.a;
                        i4 &= -7169;
                        fjeVarB = kje.b(6, uu5Var);
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        jq1VarA = qr1.a(uu5Var);
                    }
                    if ((i3 & 32) != 0) {
                        s1b s1bVar11118 = qr1.a;
                        i4 &= -458753;
                        ur1Var2 = new ur1(0.0f);
                    }
                    if (i7 != 0) {
                        ll1Var2 = null;
                    }
                    if (i9 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    if (i11 != 0) {
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                        c3aVar3 = null;
                    } else {
                        c3aVar3 = c3aVar;
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                    }
                } else {
                    if (i16 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        s1b s1bVar11119 = qr1.a;
                        i4 &= -7169;
                        fjeVarB = kje.b(6, uu5Var);
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        jq1VarA = qr1.a(uu5Var);
                    }
                    if ((i3 & 32) != 0) {
                        s1b s1bVar111110 = qr1.a;
                        i4 &= -458753;
                        ur1Var2 = new ur1(0.0f);
                    }
                    if (i7 != 0) {
                        ll1Var2 = null;
                    }
                    if (i9 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    if (i11 != 0) {
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                        c3aVar3 = null;
                    } else {
                        c3aVar3 = c3aVar;
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                    }
                }
                i13 = i4;
                jq1Var3 = jq1VarA;
                uu5Var.s();
                obj = a13.a;
                if (c3aVar3 == null) {
                    uu5Var.i0(1691726283);
                    objT6 = uu5Var.T();
                    if (objT6 == obj) {
                        objT6 = tb2.h(uu5Var);
                    }
                    uu5Var.r(false);
                    c3aVar4 = (c3a) objT6;
                } else {
                    uu5Var.i0(-499618164);
                    uu5Var.r(false);
                    c3aVar4 = c3aVar3;
                }
                if (z2) {
                    j2 = jq1Var3.a;
                } else {
                    j2 = jq1Var3.c;
                }
                if (z2) {
                    j3 = jq1Var3.b;
                } else {
                    j3 = jq1Var3.d;
                }
                if (ur1Var2 == null) {
                    uu5Var.i0(1691909926);
                    uu5Var.r(false);
                    fjeVar3 = fjeVar3;
                    jq1Var3 = jq1Var3;
                    s1bVar4 = s1bVar4;
                    z6 = z2;
                    ll1Var4 = ll1Var4;
                    c3aVar4 = c3aVar4;
                    ur1Var4 = ur1Var2;
                    c30Var = null;
                } else {
                    uu5Var.i0(-499611589);
                    i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                    objT = uu5Var.T();
                    if (objT == obj) {
                        objT = new kzf();
                        uu5Var.t0(objT);
                    }
                    kzfVar = (kzf) objT;
                    zG = uu5Var.g(c3aVar4);
                    objT2 = uu5Var.T();
                    if (zG) {
                        objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                        uu5Var.t0(objT2);
                    }
                    jn4.h((ut5) objT2, uu5Var, c3aVar4);
                    s57Var = (s57) ql2.T0(kzfVar);
                    if (z2) {
                        f2 = 0.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    objT3 = uu5Var.T();
                    if (objT3 == obj) {
                        objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                        uu5Var.t0(objT3);
                    }
                    yzVar = (yz) objT3;
                    cf4 cf4Var13 = new cf4(f2);
                    boolean zI14 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                    if (((i14 & 896) ^ 384) > 256) {
                    }
                    zI = zI14 | z3 | uu5Var.i(s57Var);
                    objT4 = uu5Var.T();
                    if (zI) {
                        boolean z1110 = z2;
                        ur1 ur1Var118 = ur1Var2;
                        objT4 = new tr1(yzVar, f2, z1110, ur1Var118, s57Var, null, (byte) 0);
                        z6 = z1110;
                        ur1Var4 = ur1Var118;
                        uu5Var.t0(objT4);
                    } else {
                        boolean z1111 = z2;
                        ur1 ur1Var119 = ur1Var2;
                        objT4 = new tr1(yzVar, f2, z1111, ur1Var119, s57Var, null, (byte) 0);
                        z6 = z1111;
                        ur1Var4 = ur1Var119;
                        uu5Var.t0(objT4);
                    }
                    jn4.h((ut5) objT4, uu5Var, cf4Var13);
                    c30Var = yzVar.d;
                    uu5Var.r(false);
                }
                if (c30Var != null) {
                    f3 = ((cf4) c30Var.t.getValue()).q;
                } else {
                    f3 = 0.0f;
                }
                objT5 = uu5Var.T();
                if (objT5 == obj) {
                    objT5 = new ta1((byte) 13);
                    uu5Var.t0(objT5);
                }
                fje fjeVar16 = fjeVar3;
                ll1 ll1Var17 = ll1Var4;
                gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar16, j2, j3, 0.0f, f3, ll1Var17, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                fjeVar2 = fjeVar16;
                ll1Var3 = ll1Var17;
                ur1Var3 = ur1Var4;
                c3aVar2 = c3aVar3;
                jq1Var2 = jq1Var3;
                s1bVar3 = s1bVar4;
                z5 = z6;
                sr9Var3 = sr9Var4;
            } else {
                uu5Var.b0();
                s1bVar3 = s1bVar2;
                sr9Var3 = sr9Var2;
                z5 = z2;
                fjeVar2 = fjeVarB;
                jq1Var2 = jq1VarA;
                ur1Var3 = ur1Var2;
                ll1Var3 = ll1Var2;
                c3aVar2 = c3aVar;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: vr1
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 384;
        z2 = z;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                fjeVarB = fjeVar;
                if (uu5Var.g(fjeVarB)) {
                }
                i4 |= i17;
            } else {
                fjeVarB = fjeVar;
            }
            i4 |= i17;
        } else {
            fjeVarB = fjeVar;
        }
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                jq1VarA = jq1Var;
                if (uu5Var.g(jq1VarA)) {
                }
                i4 |= i18;
            } else {
                jq1VarA = jq1Var;
            }
            i4 |= i18;
        } else {
            jq1VarA = jq1Var;
        }
        if ((196608 & i2) == 0) {
            if ((i3 & 32) == 0) {
                ur1Var2 = ur1Var;
                if (uu5Var.g(ur1Var2)) {
                }
                i4 |= i19;
            } else {
                ur1Var2 = ur1Var;
            }
            i4 |= i19;
        } else {
            ur1Var2 = ur1Var;
        }
        i7 = i3 & 64;
        if (i7 != 0) {
            if ((1572864 & i2) == 0) {
                ll1Var2 = ll1Var;
                if (uu5Var.g(ll1Var2)) {
                    i8 = 1048576;
                } else {
                    i8 = 524288;
                }
                i4 |= i8;
            }
            i9 = i3 & 128;
            if (i9 != 0) {
                i4 |= 12582912;
                s1bVar2 = s1bVar;
            } else {
                s1bVar2 = s1bVar;
                if ((i2 & 12582912) == 0) {
                    if (uu5Var.g(s1bVar2)) {
                        i10 = 8388608;
                    } else {
                        i10 = 4194304;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 256;
            if (i11 != 0) {
                if ((i2 & 100663296) == 0) {
                    if (uu5Var.g(c3aVar)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i4 |= i12;
                }
                if ((i2 & 805306368) == 0) {
                    if (uu5Var.i(vt5Var)) {
                        i15 = 536870912;
                    } else {
                        i15 = 268435456;
                    }
                    i4 |= i15;
                }
                z3 = true;
                if ((i4 & 306783379) != 306783378) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i4 & 1, z4)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i16 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar111111 = qr1.a;
                            i4 &= -7169;
                            fjeVarB = kje.b(6, uu5Var);
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            jq1VarA = qr1.a(uu5Var);
                        }
                        if ((i3 & 32) != 0) {
                            s1b s1bVar111112 = qr1.a;
                            i4 &= -458753;
                            ur1Var2 = new ur1(0.0f);
                        }
                        if (i7 != 0) {
                            ll1Var2 = null;
                        }
                        if (i9 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i11 != 0) {
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                            c3aVar3 = null;
                        } else {
                            c3aVar3 = c3aVar;
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                        }
                    } else {
                        if (i16 != 0) {
                            sr9Var2 = pr9.q;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar111113 = qr1.a;
                            i4 &= -7169;
                            fjeVarB = kje.b(6, uu5Var);
                        }
                        if ((i3 & 16) != 0) {
                            i4 &= -57345;
                            jq1VarA = qr1.a(uu5Var);
                        }
                        if ((i3 & 32) != 0) {
                            s1b s1bVar111114 = qr1.a;
                            i4 &= -458753;
                            ur1Var2 = new ur1(0.0f);
                        }
                        if (i7 != 0) {
                            ll1Var2 = null;
                        }
                        if (i9 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i11 != 0) {
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                            c3aVar3 = null;
                        } else {
                            c3aVar3 = c3aVar;
                            s1bVar4 = s1bVar2;
                            sr9Var4 = sr9Var2;
                            fjeVar3 = fjeVarB;
                            ll1Var4 = ll1Var2;
                        }
                    }
                    i13 = i4;
                    jq1Var3 = jq1VarA;
                    uu5Var.s();
                    obj = a13.a;
                    if (c3aVar3 == null) {
                        uu5Var.i0(1691726283);
                        objT6 = uu5Var.T();
                        if (objT6 == obj) {
                            objT6 = tb2.h(uu5Var);
                        }
                        uu5Var.r(false);
                        c3aVar4 = (c3a) objT6;
                    } else {
                        uu5Var.i0(-499618164);
                        uu5Var.r(false);
                        c3aVar4 = c3aVar3;
                    }
                    if (z2) {
                        j2 = jq1Var3.a;
                    } else {
                        j2 = jq1Var3.c;
                    }
                    if (z2) {
                        j3 = jq1Var3.b;
                    } else {
                        j3 = jq1Var3.d;
                    }
                    if (ur1Var2 == null) {
                        uu5Var.i0(1691909926);
                        uu5Var.r(false);
                        fjeVar3 = fjeVar3;
                        jq1Var3 = jq1Var3;
                        s1bVar4 = s1bVar4;
                        z6 = z2;
                        ll1Var4 = ll1Var4;
                        c3aVar4 = c3aVar4;
                        ur1Var4 = ur1Var2;
                        c30Var = null;
                    } else {
                        uu5Var.i0(-499611589);
                        i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                        objT = uu5Var.T();
                        if (objT == obj) {
                            objT = new kzf();
                            uu5Var.t0(objT);
                        }
                        kzfVar = (kzf) objT;
                        zG = uu5Var.g(c3aVar4);
                        objT2 = uu5Var.T();
                        if (zG) {
                            objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                            uu5Var.t0(objT2);
                        } else {
                            objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                            uu5Var.t0(objT2);
                        }
                        jn4.h((ut5) objT2, uu5Var, c3aVar4);
                        s57Var = (s57) ql2.T0(kzfVar);
                        if (z2) {
                            f2 = 0.0f;
                        } else {
                            f2 = 0.0f;
                        }
                        objT3 = uu5Var.T();
                        if (objT3 == obj) {
                            objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                            uu5Var.t0(objT3);
                        }
                        yzVar = (yz) objT3;
                        cf4 cf4Var14 = new cf4(f2);
                        boolean zI15 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                        if (((i14 & 896) ^ 384) > 256) {
                        }
                        zI = zI15 | z3 | uu5Var.i(s57Var);
                        objT4 = uu5Var.T();
                        if (zI) {
                            boolean z1112 = z2;
                            ur1 ur1Var1110 = ur1Var2;
                            objT4 = new tr1(yzVar, f2, z1112, ur1Var1110, s57Var, null, (byte) 0);
                            z6 = z1112;
                            ur1Var4 = ur1Var1110;
                            uu5Var.t0(objT4);
                        } else {
                            boolean z1113 = z2;
                            ur1 ur1Var1111 = ur1Var2;
                            objT4 = new tr1(yzVar, f2, z1113, ur1Var1111, s57Var, null, (byte) 0);
                            z6 = z1113;
                            ur1Var4 = ur1Var1111;
                            uu5Var.t0(objT4);
                        }
                        jn4.h((ut5) objT4, uu5Var, cf4Var14);
                        c30Var = yzVar.d;
                        uu5Var.r(false);
                    }
                    if (c30Var != null) {
                        f3 = ((cf4) c30Var.t.getValue()).q;
                    } else {
                        f3 = 0.0f;
                    }
                    objT5 = uu5Var.T();
                    if (objT5 == obj) {
                        objT5 = new ta1((byte) 13);
                        uu5Var.t0(objT5);
                    }
                    fje fjeVar17 = fjeVar3;
                    ll1 ll1Var18 = ll1Var4;
                    gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar17, j2, j3, 0.0f, f3, ll1Var18, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                    fjeVar2 = fjeVar17;
                    ll1Var3 = ll1Var18;
                    ur1Var3 = ur1Var4;
                    c3aVar2 = c3aVar3;
                    jq1Var2 = jq1Var3;
                    s1bVar3 = s1bVar4;
                    z5 = z6;
                    sr9Var3 = sr9Var4;
                } else {
                    uu5Var.b0();
                    s1bVar3 = s1bVar2;
                    sr9Var3 = sr9Var2;
                    z5 = z2;
                    fjeVar2 = fjeVarB;
                    jq1Var2 = jq1VarA;
                    ur1Var3 = ur1Var2;
                    ll1Var3 = ll1Var2;
                    c3aVar2 = c3aVar;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new ut5() { // from class: vr1
                        @Override // defpackage.ut5
                        public final Object p(Object obj2, Object obj3) {
                            ((Integer) obj3).getClass();
                            rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                            return woi.a;
                        }
                    };
                }
            }
            i4 |= 100663296;
            if ((i2 & 805306368) == 0) {
                if (uu5Var.i(vt5Var)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i4 |= i15;
            }
            z3 = true;
            if ((i4 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i4 & 1, z4)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        s1b s1bVar111115 = qr1.a;
                        i4 &= -7169;
                        fjeVarB = kje.b(6, uu5Var);
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        jq1VarA = qr1.a(uu5Var);
                    }
                    if ((i3 & 32) != 0) {
                        s1b s1bVar111116 = qr1.a;
                        i4 &= -458753;
                        ur1Var2 = new ur1(0.0f);
                    }
                    if (i7 != 0) {
                        ll1Var2 = null;
                    }
                    if (i9 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    if (i11 != 0) {
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                        c3aVar3 = null;
                    } else {
                        c3aVar3 = c3aVar;
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                    }
                } else {
                    if (i16 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        s1b s1bVar111117 = qr1.a;
                        i4 &= -7169;
                        fjeVarB = kje.b(6, uu5Var);
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        jq1VarA = qr1.a(uu5Var);
                    }
                    if ((i3 & 32) != 0) {
                        s1b s1bVar111118 = qr1.a;
                        i4 &= -458753;
                        ur1Var2 = new ur1(0.0f);
                    }
                    if (i7 != 0) {
                        ll1Var2 = null;
                    }
                    if (i9 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    if (i11 != 0) {
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                        c3aVar3 = null;
                    } else {
                        c3aVar3 = c3aVar;
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                    }
                }
                i13 = i4;
                jq1Var3 = jq1VarA;
                uu5Var.s();
                obj = a13.a;
                if (c3aVar3 == null) {
                    uu5Var.i0(1691726283);
                    objT6 = uu5Var.T();
                    if (objT6 == obj) {
                        objT6 = tb2.h(uu5Var);
                    }
                    uu5Var.r(false);
                    c3aVar4 = (c3a) objT6;
                } else {
                    uu5Var.i0(-499618164);
                    uu5Var.r(false);
                    c3aVar4 = c3aVar3;
                }
                if (z2) {
                    j2 = jq1Var3.a;
                } else {
                    j2 = jq1Var3.c;
                }
                if (z2) {
                    j3 = jq1Var3.b;
                } else {
                    j3 = jq1Var3.d;
                }
                if (ur1Var2 == null) {
                    uu5Var.i0(1691909926);
                    uu5Var.r(false);
                    fjeVar3 = fjeVar3;
                    jq1Var3 = jq1Var3;
                    s1bVar4 = s1bVar4;
                    z6 = z2;
                    ll1Var4 = ll1Var4;
                    c3aVar4 = c3aVar4;
                    ur1Var4 = ur1Var2;
                    c30Var = null;
                } else {
                    uu5Var.i0(-499611589);
                    i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                    objT = uu5Var.T();
                    if (objT == obj) {
                        objT = new kzf();
                        uu5Var.t0(objT);
                    }
                    kzfVar = (kzf) objT;
                    zG = uu5Var.g(c3aVar4);
                    objT2 = uu5Var.T();
                    if (zG) {
                        objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                        uu5Var.t0(objT2);
                    }
                    jn4.h((ut5) objT2, uu5Var, c3aVar4);
                    s57Var = (s57) ql2.T0(kzfVar);
                    if (z2) {
                        f2 = 0.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    objT3 = uu5Var.T();
                    if (objT3 == obj) {
                        objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                        uu5Var.t0(objT3);
                    }
                    yzVar = (yz) objT3;
                    cf4 cf4Var15 = new cf4(f2);
                    boolean zI16 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                    if (((i14 & 896) ^ 384) > 256) {
                    }
                    zI = zI16 | z3 | uu5Var.i(s57Var);
                    objT4 = uu5Var.T();
                    if (zI) {
                        boolean z1114 = z2;
                        ur1 ur1Var1112 = ur1Var2;
                        objT4 = new tr1(yzVar, f2, z1114, ur1Var1112, s57Var, null, (byte) 0);
                        z6 = z1114;
                        ur1Var4 = ur1Var1112;
                        uu5Var.t0(objT4);
                    } else {
                        boolean z1115 = z2;
                        ur1 ur1Var1113 = ur1Var2;
                        objT4 = new tr1(yzVar, f2, z1115, ur1Var1113, s57Var, null, (byte) 0);
                        z6 = z1115;
                        ur1Var4 = ur1Var1113;
                        uu5Var.t0(objT4);
                    }
                    jn4.h((ut5) objT4, uu5Var, cf4Var15);
                    c30Var = yzVar.d;
                    uu5Var.r(false);
                }
                if (c30Var != null) {
                    f3 = ((cf4) c30Var.t.getValue()).q;
                } else {
                    f3 = 0.0f;
                }
                objT5 = uu5Var.T();
                if (objT5 == obj) {
                    objT5 = new ta1((byte) 13);
                    uu5Var.t0(objT5);
                }
                fje fjeVar18 = fjeVar3;
                ll1 ll1Var19 = ll1Var4;
                gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar18, j2, j3, 0.0f, f3, ll1Var19, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                fjeVar2 = fjeVar18;
                ll1Var3 = ll1Var19;
                ur1Var3 = ur1Var4;
                c3aVar2 = c3aVar3;
                jq1Var2 = jq1Var3;
                s1bVar3 = s1bVar4;
                z5 = z6;
                sr9Var3 = sr9Var4;
            } else {
                uu5Var.b0();
                s1bVar3 = s1bVar2;
                sr9Var3 = sr9Var2;
                z5 = z2;
                fjeVar2 = fjeVarB;
                jq1Var2 = jq1VarA;
                ur1Var3 = ur1Var2;
                ll1Var3 = ll1Var2;
                c3aVar2 = c3aVar;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: vr1
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 1572864;
        ll1Var2 = ll1Var;
        i9 = i3 & 128;
        if (i9 != 0) {
            i4 |= 12582912;
            s1bVar2 = s1bVar;
        } else {
            s1bVar2 = s1bVar;
            if ((i2 & 12582912) == 0) {
                if (uu5Var.g(s1bVar2)) {
                    i10 = 8388608;
                } else {
                    i10 = 4194304;
                }
                i4 |= i10;
            }
        }
        i11 = i3 & 256;
        if (i11 != 0) {
            if ((i2 & 100663296) == 0) {
                if (uu5Var.g(c3aVar)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i4 |= i12;
            }
            if ((i2 & 805306368) == 0) {
                if (uu5Var.i(vt5Var)) {
                    i15 = 536870912;
                } else {
                    i15 = 268435456;
                }
                i4 |= i15;
            }
            z3 = true;
            if ((i4 & 306783379) != 306783378) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i4 & 1, z4)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i16 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        s1b s1bVar111119 = qr1.a;
                        i4 &= -7169;
                        fjeVarB = kje.b(6, uu5Var);
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        jq1VarA = qr1.a(uu5Var);
                    }
                    if ((i3 & 32) != 0) {
                        s1b s1bVar1111110 = qr1.a;
                        i4 &= -458753;
                        ur1Var2 = new ur1(0.0f);
                    }
                    if (i7 != 0) {
                        ll1Var2 = null;
                    }
                    if (i9 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    if (i11 != 0) {
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                        c3aVar3 = null;
                    } else {
                        c3aVar3 = c3aVar;
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                    }
                } else {
                    if (i16 != 0) {
                        sr9Var2 = pr9.q;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        s1b s1bVar1111111 = qr1.a;
                        i4 &= -7169;
                        fjeVarB = kje.b(6, uu5Var);
                    }
                    if ((i3 & 16) != 0) {
                        i4 &= -57345;
                        jq1VarA = qr1.a(uu5Var);
                    }
                    if ((i3 & 32) != 0) {
                        s1b s1bVar1111112 = qr1.a;
                        i4 &= -458753;
                        ur1Var2 = new ur1(0.0f);
                    }
                    if (i7 != 0) {
                        ll1Var2 = null;
                    }
                    if (i9 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    if (i11 != 0) {
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                        c3aVar3 = null;
                    } else {
                        c3aVar3 = c3aVar;
                        s1bVar4 = s1bVar2;
                        sr9Var4 = sr9Var2;
                        fjeVar3 = fjeVarB;
                        ll1Var4 = ll1Var2;
                    }
                }
                i13 = i4;
                jq1Var3 = jq1VarA;
                uu5Var.s();
                obj = a13.a;
                if (c3aVar3 == null) {
                    uu5Var.i0(1691726283);
                    objT6 = uu5Var.T();
                    if (objT6 == obj) {
                        objT6 = tb2.h(uu5Var);
                    }
                    uu5Var.r(false);
                    c3aVar4 = (c3a) objT6;
                } else {
                    uu5Var.i0(-499618164);
                    uu5Var.r(false);
                    c3aVar4 = c3aVar3;
                }
                if (z2) {
                    j2 = jq1Var3.a;
                } else {
                    j2 = jq1Var3.c;
                }
                if (z2) {
                    j3 = jq1Var3.b;
                } else {
                    j3 = jq1Var3.d;
                }
                if (ur1Var2 == null) {
                    uu5Var.i0(1691909926);
                    uu5Var.r(false);
                    fjeVar3 = fjeVar3;
                    jq1Var3 = jq1Var3;
                    s1bVar4 = s1bVar4;
                    z6 = z2;
                    ll1Var4 = ll1Var4;
                    c3aVar4 = c3aVar4;
                    ur1Var4 = ur1Var2;
                    c30Var = null;
                } else {
                    uu5Var.i0(-499611589);
                    i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                    objT = uu5Var.T();
                    if (objT == obj) {
                        objT = new kzf();
                        uu5Var.t0(objT);
                    }
                    kzfVar = (kzf) objT;
                    zG = uu5Var.g(c3aVar4);
                    objT2 = uu5Var.T();
                    if (zG) {
                        objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                        uu5Var.t0(objT2);
                    } else {
                        objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                        uu5Var.t0(objT2);
                    }
                    jn4.h((ut5) objT2, uu5Var, c3aVar4);
                    s57Var = (s57) ql2.T0(kzfVar);
                    if (z2) {
                        f2 = 0.0f;
                    } else {
                        f2 = 0.0f;
                    }
                    objT3 = uu5Var.T();
                    if (objT3 == obj) {
                        objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                        uu5Var.t0(objT3);
                    }
                    yzVar = (yz) objT3;
                    cf4 cf4Var16 = new cf4(f2);
                    boolean zI17 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                    if (((i14 & 896) ^ 384) > 256) {
                    }
                    zI = zI17 | z3 | uu5Var.i(s57Var);
                    objT4 = uu5Var.T();
                    if (zI) {
                        boolean z1116 = z2;
                        ur1 ur1Var1114 = ur1Var2;
                        objT4 = new tr1(yzVar, f2, z1116, ur1Var1114, s57Var, null, (byte) 0);
                        z6 = z1116;
                        ur1Var4 = ur1Var1114;
                        uu5Var.t0(objT4);
                    } else {
                        boolean z1117 = z2;
                        ur1 ur1Var1115 = ur1Var2;
                        objT4 = new tr1(yzVar, f2, z1117, ur1Var1115, s57Var, null, (byte) 0);
                        z6 = z1117;
                        ur1Var4 = ur1Var1115;
                        uu5Var.t0(objT4);
                    }
                    jn4.h((ut5) objT4, uu5Var, cf4Var16);
                    c30Var = yzVar.d;
                    uu5Var.r(false);
                }
                if (c30Var != null) {
                    f3 = ((cf4) c30Var.t.getValue()).q;
                } else {
                    f3 = 0.0f;
                }
                objT5 = uu5Var.T();
                if (objT5 == obj) {
                    objT5 = new ta1((byte) 13);
                    uu5Var.t0(objT5);
                }
                fje fjeVar19 = fjeVar3;
                ll1 ll1Var110 = ll1Var4;
                gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar19, j2, j3, 0.0f, f3, ll1Var110, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
                fjeVar2 = fjeVar19;
                ll1Var3 = ll1Var110;
                ur1Var3 = ur1Var4;
                c3aVar2 = c3aVar3;
                jq1Var2 = jq1Var3;
                s1bVar3 = s1bVar4;
                z5 = z6;
                sr9Var3 = sr9Var4;
            } else {
                uu5Var.b0();
                s1bVar3 = s1bVar2;
                sr9Var3 = sr9Var2;
                z5 = z2;
                fjeVar2 = fjeVarB;
                jq1Var2 = jq1VarA;
                ur1Var3 = ur1Var2;
                ll1Var3 = ll1Var2;
                c3aVar2 = c3aVar;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new ut5() { // from class: vr1
                    @Override // defpackage.ut5
                    public final Object p(Object obj2, Object obj3) {
                        ((Integer) obj3).getClass();
                        rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                        return woi.a;
                    }
                };
            }
        }
        i4 |= 100663296;
        if ((i2 & 805306368) == 0) {
            if (uu5Var.i(vt5Var)) {
                i15 = 536870912;
            } else {
                i15 = 268435456;
            }
            i4 |= i15;
        }
        z3 = true;
        if ((i4 & 306783379) != 306783378) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (uu5Var.Y(i4 & 1, z4)) {
            uu5Var.d0();
            if ((i2 & 1) != 0) {
                if (i16 != 0) {
                    sr9Var2 = pr9.q;
                }
                if (i5 != 0) {
                    z2 = true;
                }
                if ((i3 & 8) != 0) {
                    s1b s1bVar1111113 = qr1.a;
                    i4 &= -7169;
                    fjeVarB = kje.b(6, uu5Var);
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    jq1VarA = qr1.a(uu5Var);
                }
                if ((i3 & 32) != 0) {
                    s1b s1bVar1111114 = qr1.a;
                    i4 &= -458753;
                    ur1Var2 = new ur1(0.0f);
                }
                if (i7 != 0) {
                    ll1Var2 = null;
                }
                if (i9 != 0) {
                    s1bVar2 = qr1.a;
                }
                if (i11 != 0) {
                    s1bVar4 = s1bVar2;
                    sr9Var4 = sr9Var2;
                    fjeVar3 = fjeVarB;
                    ll1Var4 = ll1Var2;
                    c3aVar3 = null;
                } else {
                    c3aVar3 = c3aVar;
                    s1bVar4 = s1bVar2;
                    sr9Var4 = sr9Var2;
                    fjeVar3 = fjeVarB;
                    ll1Var4 = ll1Var2;
                }
            } else {
                if (i16 != 0) {
                    sr9Var2 = pr9.q;
                }
                if (i5 != 0) {
                    z2 = true;
                }
                if ((i3 & 8) != 0) {
                    s1b s1bVar1111115 = qr1.a;
                    i4 &= -7169;
                    fjeVarB = kje.b(6, uu5Var);
                }
                if ((i3 & 16) != 0) {
                    i4 &= -57345;
                    jq1VarA = qr1.a(uu5Var);
                }
                if ((i3 & 32) != 0) {
                    s1b s1bVar1111116 = qr1.a;
                    i4 &= -458753;
                    ur1Var2 = new ur1(0.0f);
                }
                if (i7 != 0) {
                    ll1Var2 = null;
                }
                if (i9 != 0) {
                    s1bVar2 = qr1.a;
                }
                if (i11 != 0) {
                    s1bVar4 = s1bVar2;
                    sr9Var4 = sr9Var2;
                    fjeVar3 = fjeVarB;
                    ll1Var4 = ll1Var2;
                    c3aVar3 = null;
                } else {
                    c3aVar3 = c3aVar;
                    s1bVar4 = s1bVar2;
                    sr9Var4 = sr9Var2;
                    fjeVar3 = fjeVarB;
                    ll1Var4 = ll1Var2;
                }
            }
            i13 = i4;
            jq1Var3 = jq1VarA;
            uu5Var.s();
            obj = a13.a;
            if (c3aVar3 == null) {
                uu5Var.i0(1691726283);
                objT6 = uu5Var.T();
                if (objT6 == obj) {
                    objT6 = tb2.h(uu5Var);
                }
                uu5Var.r(false);
                c3aVar4 = (c3a) objT6;
            } else {
                uu5Var.i0(-499618164);
                uu5Var.r(false);
                c3aVar4 = c3aVar3;
            }
            if (z2) {
                j2 = jq1Var3.a;
            } else {
                j2 = jq1Var3.c;
            }
            if (z2) {
                j3 = jq1Var3.b;
            } else {
                j3 = jq1Var3.d;
            }
            if (ur1Var2 == null) {
                uu5Var.i0(1691909926);
                uu5Var.r(false);
                fjeVar3 = fjeVar3;
                jq1Var3 = jq1Var3;
                s1bVar4 = s1bVar4;
                z6 = z2;
                ll1Var4 = ll1Var4;
                c3aVar4 = c3aVar4;
                ur1Var4 = ur1Var2;
                c30Var = null;
            } else {
                uu5Var.i0(-499611589);
                i14 = ((i13 >> 6) & 14) | ((i13 >> 9) & 896);
                objT = uu5Var.T();
                if (objT == obj) {
                    objT = new kzf();
                    uu5Var.t0(objT);
                }
                kzfVar = (kzf) objT;
                zG = uu5Var.g(c3aVar4);
                objT2 = uu5Var.T();
                if (zG) {
                    objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                    uu5Var.t0(objT2);
                } else {
                    objT2 = new sr1(c3aVar4, kzfVar, null, (byte) 0);
                    uu5Var.t0(objT2);
                }
                jn4.h((ut5) objT2, uu5Var, c3aVar4);
                s57Var = (s57) ql2.T0(kzfVar);
                if (z2) {
                    f2 = 0.0f;
                } else {
                    f2 = 0.0f;
                }
                objT3 = uu5Var.T();
                if (objT3 == obj) {
                    objT3 = new yz(new cf4(f2), ick.k, (Object) null, 12);
                    uu5Var.t0(objT3);
                }
                yzVar = (yz) objT3;
                cf4 cf4Var17 = new cf4(f2);
                boolean zI18 = uu5Var.i(yzVar) | uu5Var.d(f2) | ((((i14 & 14) ^ 6) <= 4 && uu5Var.h(z2)) || (i14 & 6) == 4);
                if (((i14 & 896) ^ 384) > 256) {
                }
                zI = zI18 | z3 | uu5Var.i(s57Var);
                objT4 = uu5Var.T();
                if (zI) {
                    boolean z1118 = z2;
                    ur1 ur1Var1116 = ur1Var2;
                    objT4 = new tr1(yzVar, f2, z1118, ur1Var1116, s57Var, null, (byte) 0);
                    z6 = z1118;
                    ur1Var4 = ur1Var1116;
                    uu5Var.t0(objT4);
                } else {
                    boolean z1119 = z2;
                    ur1 ur1Var1117 = ur1Var2;
                    objT4 = new tr1(yzVar, f2, z1119, ur1Var1117, s57Var, null, (byte) 0);
                    z6 = z1119;
                    ur1Var4 = ur1Var1117;
                    uu5Var.t0(objT4);
                }
                jn4.h((ut5) objT4, uu5Var, cf4Var17);
                c30Var = yzVar.d;
                uu5Var.r(false);
            }
            if (c30Var != null) {
                f3 = ((cf4) c30Var.t.getValue()).q;
            } else {
                f3 = 0.0f;
            }
            objT5 = uu5Var.T();
            if (objT5 == obj) {
                objT5 = new ta1((byte) 13);
                uu5Var.t0(objT5);
            }
            fje fjeVar110 = fjeVar3;
            ll1 ll1Var111 = ll1Var4;
            gjg.c(et5Var, a8e.b(sr9Var4, false, (gt5) objT5), z6, fjeVar110, j2, j3, 0.0f, f3, ll1Var111, c3aVar4, ul8.N(-535639973, new d11(j3, (Object) s1bVar4, (Object) vt5Var, (byte) 1), uu5Var), uu5Var, (i13 & 8078) | ((i13 << 6) & 234881024), 64);
            fjeVar2 = fjeVar110;
            ll1Var3 = ll1Var111;
            ur1Var3 = ur1Var4;
            c3aVar2 = c3aVar3;
            jq1Var2 = jq1Var3;
            s1bVar3 = s1bVar4;
            z5 = z6;
            sr9Var3 = sr9Var4;
        } else {
            uu5Var.b0();
            s1bVar3 = s1bVar2;
            sr9Var3 = sr9Var2;
            z5 = z2;
            fjeVar2 = fjeVarB;
            jq1Var2 = jq1VarA;
            ur1Var3 = ur1Var2;
            ll1Var3 = ll1Var2;
            c3aVar2 = c3aVar;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: vr1
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    rpe.j(et5Var, sr9Var3, z5, fjeVar2, jq1Var2, ur1Var3, ll1Var3, s1bVar3, c3aVar2, vt5Var, (uu5) obj2, nal.K(i2 | 1), i3);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x004f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:47:0x00de  */
    /* JADX WARN: Code duplicated, block: B:50:0x0118  */
    /* JADX WARN: Code duplicated, block: B:52:0x0142  */
    /* JADX WARN: Code duplicated, block: B:55:0x014b  */
    /* JADX WARN: Code duplicated, block: B:57:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:62:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:65:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:68:0x0203  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void k(zkg zkgVar, et5 et5Var, String str, cz2 cz2Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        String str2;
        boolean z;
        String str3;
        f0d f0dVarW;
        String str4;
        pr9 pr9Var;
        String str5;
        pr9 pr9Var2;
        boolean z2;
        int i5;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(2085397707);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var2.g(zkgVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= uu5Var2.i(et5Var) ? 32 : 16;
        }
        int i6 = i3 & 4;
        if (i6 == 0) {
            if ((i2 & 384) == 0) {
                str2 = str;
                i4 |= uu5Var2.g(str2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if (uu5Var2.i(cz2Var)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i4 |= i5;
            }
            if ((i4 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (uu5Var2.Y(i4 & 1, z)) {
                if (i6 != 0) {
                    str4 = null;
                } else {
                    str4 = str2;
                }
                z3g z3gVar = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
                y8h y8hVarF0 = f0(false, c6e.T(zkgVar), uu5Var2);
                pr9Var = pr9.q;
                sr9 sr9VarG0 = leg.G0(ayc.q(ual.d(v76.w(dtk.g(ttf.f(pr9Var, 1.0f), z3gVar), y8hVarF0.a, qt.e), y8hVarF0.c, y8hVarF0.b, z3gVar), false, null, new hgd(0), et5Var, 11), 14.0f, 10.0f);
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
                a7e.n(zkgVar, 32.0f, uu5Var2, (i4 & 14) | 48);
                ayc.k(uu5Var2, ttf.t(pr9Var, 12.0f));
                if (str4 == null) {
                    uu5Var2.i0(959132955);
                    String strA0 = a7e.A0(zkgVar, uu5Var2);
                    long j2 = ((pl8) uu5Var2.k(sl8.a)).a.q;
                    long jC = qt.C(15.5d);
                    po5 po5Var = po5.A;
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    str5 = str4;
                    z2 = true;
                    pr9Var2 = pr9Var;
                    r4h.b(strA0, leg.H0(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 6.0f, 1), j2, null, jC, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 1597440, 0, 262056);
                    uu5Var2 = uu5Var;
                    uu5Var2.r(false);
                } else {
                    str5 = str4;
                    pr9Var2 = pr9Var;
                    z2 = true;
                    uu5Var2.i0(959434368);
                    String strA1 = a7e.A0(zkgVar, uu5Var2);
                    if (1.0f <= 0.0d) {
                        h17.a("invalid weight; must be greater than zero");
                    }
                    z(strA1, null, str5, false, false, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, uu5Var2, (i4 & 896) | 27696, 64);
                    uu5Var2.r(false);
                }
                ayc.k(uu5Var2, ttf.t(pr9Var2, 8.0f));
                fk2.t((i4 >> 9) & 14, cz2Var, uu5Var2, z2);
                str3 = str5;
            } else {
                uu5Var2.b0();
                str3 = str2;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new qw(zkgVar, et5Var, str3, cz2Var, i2, i3, (byte) 1);
            }
        }
        i4 |= 384;
        str2 = str;
        if ((i2 & 3072) == 0) {
            if (uu5Var2.i(cz2Var)) {
                i5 = 2048;
            } else {
                i5 = 1024;
            }
            i4 |= i5;
        }
        if ((i4 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (uu5Var2.Y(i4 & 1, z)) {
            if (i6 != 0) {
                str4 = null;
            } else {
                str4 = str2;
            }
            z3g z3gVar2 = new z3g(16.0f, 16.0f, 16.0f, 16.0f);
            y8h y8hVarF1 = f0(false, c6e.T(zkgVar), uu5Var2);
            pr9Var = pr9.q;
            sr9 sr9VarG1 = leg.G0(ayc.q(ual.d(v76.w(dtk.g(ttf.f(pr9Var, 1.0f), z3gVar2), y8hVarF1.a, qt.e), y8hVarF1.c, y8hVarF1.b, z3gVar2), false, null, new hgd(0), et5Var, 11), 14.0f, 10.0f);
            xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarG1);
            u03.d.getClass();
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(ci7.l0);
            } else {
                uu5Var2.w0();
            }
            tl8.P(akd.y, uu5Var2, xhdVarA2);
            tl8.P(akd.x, uu5Var2, scbVarM2);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF1);
            a7e.n(zkgVar, 32.0f, uu5Var2, (i4 & 14) | 48);
            ayc.k(uu5Var2, ttf.t(pr9Var, 12.0f));
            if (str4 == null) {
                uu5Var2.i0(959132955);
                String strA2 = a7e.A0(zkgVar, uu5Var2);
                long j3 = ((pl8) uu5Var2.k(sl8.a)).a.q;
                long jC2 = qt.C(15.5d);
                po5 po5Var2 = po5.A;
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                str5 = str4;
                z2 = true;
                pr9Var2 = pr9Var;
                r4h.b(strA2, leg.H0(new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 6.0f, 1), j3, null, jC2, null, po5Var2, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, 1597440, 0, 262056);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            } else {
                str5 = str4;
                pr9Var2 = pr9Var;
                z2 = true;
                uu5Var2.i0(959434368);
                String strA3 = a7e.A0(zkgVar, uu5Var2);
                if (1.0f <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                z(strA3, null, str5, false, false, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), null, uu5Var2, (i4 & 896) | 27696, 64);
                uu5Var2.r(false);
            }
            ayc.k(uu5Var2, ttf.t(pr9Var2, 8.0f));
            fk2.t((i4 >> 9) & 14, cz2Var, uu5Var2, z2);
            str3 = str5;
        } else {
            uu5Var2.b0();
            str3 = str2;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new qw(zkgVar, et5Var, str3, cz2Var, i2, i3, (byte) 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x013d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0147  */
    /* JADX WARN: Code duplicated, block: B:107:0x016b  */
    /* JADX WARN: Code duplicated, block: B:110:0x017b  */
    /* JADX WARN: Code duplicated, block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0044  */
    /* JADX WARN: Code duplicated, block: B:27:0x0048  */
    /* JADX WARN: Code duplicated, block: B:29:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0091  */
    /* JADX WARN: Code duplicated, block: B:59:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:92:0x010d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x010f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0112  */
    /* JADX WARN: Code duplicated, block: B:96:0x0115  */
    /* JADX WARN: Code duplicated, block: B:99:0x0124  */
    public static final void l(et5 et5Var, sr9 sr9Var, boolean z, fje fjeVar, jq1 jq1Var, ur1 ur1Var, s1b s1bVar, cz2 cz2Var, uu5 uu5Var, int i2, int i3) {
        et5 et5Var2;
        int i4;
        sr9 sr9Var2;
        int i5;
        boolean z2;
        int i6;
        jq1 jq1VarF;
        ur1 ur1VarC;
        int i7;
        int i8;
        s1b s1bVar2;
        int i9;
        int i10;
        boolean z3;
        fje fjeVar2;
        sr9 sr9Var3;
        boolean z4;
        jq1 jq1Var2;
        ur1 ur1Var2;
        s1b s1bVar3;
        f0d f0dVarW;
        sr9 sr9Var4;
        fje fjeVarB;
        int i11;
        sr9 sr9Var5;
        boolean z5;
        ur1 ur1Var3;
        int i12;
        jq1 jq1Var3;
        int i13;
        uu5Var.k0(-102343472);
        if ((i2 & 6) == 0) {
            et5Var2 = et5Var;
            i4 = (uu5Var.i(et5Var2) ? 4 : 2) | i2;
        } else {
            et5Var2 = et5Var;
            i4 = i2;
        }
        int i14 = i3 & 2;
        if (i14 == 0) {
            if ((i2 & 48) == 0) {
                sr9Var2 = sr9Var;
                i4 |= uu5Var.g(sr9Var2) ? 32 : 16;
            }
            i5 = i3 & 4;
            if (i5 != 0) {
                if ((i2 & 384) == 0) {
                    z2 = z;
                    if (uu5Var.h(z2)) {
                        i6 = 256;
                    } else {
                        i6 = 128;
                    }
                    i4 |= i6;
                }
                if ((i2 & 3072) == 0) {
                    i4 |= 1024;
                }
                if ((i2 & 24576) == 0) {
                    if ((i3 & 16) == 0) {
                        jq1VarF = jq1Var;
                        int i15 = uu5Var.g(jq1VarF) ? 16384 : 8192;
                        i4 |= i15;
                    } else {
                        jq1VarF = jq1Var;
                    }
                    i4 |= i15;
                } else {
                    jq1VarF = jq1Var;
                }
                if ((196608 & i2) == 0) {
                    if ((i3 & 32) == 0) {
                        ur1VarC = ur1Var;
                        int i16 = uu5Var.g(ur1VarC) ? 131072 : 65536;
                        i4 |= i16;
                    } else {
                        ur1VarC = ur1Var;
                    }
                    i4 |= i16;
                } else {
                    ur1VarC = ur1Var;
                }
                i7 = 1572864 | i4;
                i8 = i3 & 128;
                if (i8 != 0) {
                    if ((12582912 & i2) == 0) {
                        s1bVar2 = s1bVar;
                        if (uu5Var.g(s1bVar2)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i7 |= i9;
                    }
                    i10 = i7 | 100663296;
                    if ((805306368 & i2) == 0) {
                        if (uu5Var.i(cz2Var)) {
                            i13 = 536870912;
                        } else {
                            i13 = 268435456;
                        }
                        i10 |= i13;
                    }
                    if ((306783379 & i10) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i10 & 1, z3)) {
                        uu5Var.d0();
                        if ((i2 & 1) != 0 || uu5Var.D()) {
                            if (i14 != 0) {
                                sr9Var4 = pr9.q;
                            } else {
                                sr9Var4 = sr9Var2;
                            }
                            if (i5 != 0) {
                                z2 = true;
                            }
                            s1b s1bVar4 = qr1.a;
                            fjeVarB = kje.b(6, uu5Var);
                            i11 = i10 & (-7169);
                            if ((i3 & 16) != 0) {
                                jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                                i11 = i10 & (-64513);
                            }
                            if ((i3 & 32) != 0) {
                                ur1VarC = qr1.c(31);
                                i11 &= -458753;
                            }
                            if (i8 != 0) {
                                s1bVar2 = qr1.a;
                            }
                            ur1 ur1Var4 = ur1VarC;
                            s1bVar3 = s1bVar2;
                            sr9Var5 = sr9Var4;
                            z5 = z2;
                            ur1Var3 = ur1Var4;
                            jq1 jq1Var4 = jq1VarF;
                            i12 = i11;
                            jq1Var3 = jq1Var4;
                        } else {
                            uu5Var.b0();
                            int i17 = i10 & (-7169);
                            if ((i3 & 16) != 0) {
                                i17 = i10 & (-64513);
                            }
                            if ((i3 & 32) != 0) {
                                i17 &= -458753;
                            }
                            jq1Var3 = jq1VarF;
                            i12 = i17;
                            z5 = z2;
                            ur1Var3 = ur1VarC;
                            s1bVar3 = s1bVar2;
                            sr9Var5 = sr9Var2;
                            fjeVarB = fjeVar;
                        }
                        uu5Var.s();
                        j(et5Var2, sr9Var5, z5, fjeVarB, jq1Var3, ur1Var3, null, s1bVar3, null, cz2Var, uu5Var, i12 & 2147483646, 0);
                        ur1Var2 = ur1Var3;
                        jq1Var2 = jq1Var3;
                        fjeVar2 = fjeVarB;
                        z4 = z5;
                        sr9Var3 = sr9Var5;
                    } else {
                        uu5Var.b0();
                        fjeVar2 = fjeVar;
                        sr9Var3 = sr9Var2;
                        z4 = z2;
                        jq1Var2 = jq1VarF;
                        ur1Var2 = ur1VarC;
                        s1bVar3 = s1bVar2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new uv(et5Var, sr9Var3, z4, fjeVar2, jq1Var2, ur1Var2, s1bVar3, cz2Var, i2, i3);
                    }
                }
                i7 = 14155776 | i4;
                s1bVar2 = s1bVar;
                i10 = i7 | 100663296;
                if ((805306368 & i2) == 0) {
                    if (uu5Var.i(cz2Var)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i10 |= i13;
                }
                if ((306783379 & i10) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i10 & 1, z3)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        s1b s1bVar5 = qr1.a;
                        fjeVarB = kje.b(6, uu5Var);
                        i11 = i10 & (-7169);
                        if ((i3 & 16) != 0) {
                            jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                            i11 = i10 & (-64513);
                        }
                        if ((i3 & 32) != 0) {
                            ur1VarC = qr1.c(31);
                            i11 &= -458753;
                        }
                        if (i8 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        ur1 ur1Var5 = ur1VarC;
                        s1bVar3 = s1bVar2;
                        sr9Var5 = sr9Var4;
                        z5 = z2;
                        ur1Var3 = ur1Var5;
                        jq1 jq1Var5 = jq1VarF;
                        i12 = i11;
                        jq1Var3 = jq1Var5;
                    } else {
                        if (i14 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        s1b s1bVar6 = qr1.a;
                        fjeVarB = kje.b(6, uu5Var);
                        i11 = i10 & (-7169);
                        if ((i3 & 16) != 0) {
                            jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                            i11 = i10 & (-64513);
                        }
                        if ((i3 & 32) != 0) {
                            ur1VarC = qr1.c(31);
                            i11 &= -458753;
                        }
                        if (i8 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        ur1 ur1Var6 = ur1VarC;
                        s1bVar3 = s1bVar2;
                        sr9Var5 = sr9Var4;
                        z5 = z2;
                        ur1Var3 = ur1Var6;
                        jq1 jq1Var6 = jq1VarF;
                        i12 = i11;
                        jq1Var3 = jq1Var6;
                    }
                    uu5Var.s();
                    j(et5Var2, sr9Var5, z5, fjeVarB, jq1Var3, ur1Var3, null, s1bVar3, null, cz2Var, uu5Var, i12 & 2147483646, 0);
                    ur1Var2 = ur1Var3;
                    jq1Var2 = jq1Var3;
                    fjeVar2 = fjeVarB;
                    z4 = z5;
                    sr9Var3 = sr9Var5;
                } else {
                    uu5Var.b0();
                    fjeVar2 = fjeVar;
                    sr9Var3 = sr9Var2;
                    z4 = z2;
                    jq1Var2 = jq1VarF;
                    ur1Var2 = ur1VarC;
                    s1bVar3 = s1bVar2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new uv(et5Var, sr9Var3, z4, fjeVar2, jq1Var2, ur1Var2, s1bVar3, cz2Var, i2, i3);
                }
            }
            i4 |= 384;
            z2 = z;
            if ((i2 & 3072) == 0) {
                i4 |= 1024;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    jq1VarF = jq1Var;
                    if (uu5Var.g(jq1VarF)) {
                    }
                    i4 |= i15;
                } else {
                    jq1VarF = jq1Var;
                }
                i4 |= i15;
            } else {
                jq1VarF = jq1Var;
            }
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    ur1VarC = ur1Var;
                    if (uu5Var.g(ur1VarC)) {
                    }
                    i4 |= i16;
                } else {
                    ur1VarC = ur1Var;
                }
                i4 |= i16;
            } else {
                ur1VarC = ur1Var;
            }
            i7 = 1572864 | i4;
            i8 = i3 & 128;
            if (i8 != 0) {
                if ((12582912 & i2) == 0) {
                    s1bVar2 = s1bVar;
                    if (uu5Var.g(s1bVar2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i7 |= i9;
                }
                i10 = i7 | 100663296;
                if ((805306368 & i2) == 0) {
                    if (uu5Var.i(cz2Var)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i10 |= i13;
                }
                if ((306783379 & i10) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i10 & 1, z3)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        s1b s1bVar7 = qr1.a;
                        fjeVarB = kje.b(6, uu5Var);
                        i11 = i10 & (-7169);
                        if ((i3 & 16) != 0) {
                            jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                            i11 = i10 & (-64513);
                        }
                        if ((i3 & 32) != 0) {
                            ur1VarC = qr1.c(31);
                            i11 &= -458753;
                        }
                        if (i8 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        ur1 ur1Var7 = ur1VarC;
                        s1bVar3 = s1bVar2;
                        sr9Var5 = sr9Var4;
                        z5 = z2;
                        ur1Var3 = ur1Var7;
                        jq1 jq1Var7 = jq1VarF;
                        i12 = i11;
                        jq1Var3 = jq1Var7;
                    } else {
                        if (i14 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        s1b s1bVar8 = qr1.a;
                        fjeVarB = kje.b(6, uu5Var);
                        i11 = i10 & (-7169);
                        if ((i3 & 16) != 0) {
                            jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                            i11 = i10 & (-64513);
                        }
                        if ((i3 & 32) != 0) {
                            ur1VarC = qr1.c(31);
                            i11 &= -458753;
                        }
                        if (i8 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        ur1 ur1Var8 = ur1VarC;
                        s1bVar3 = s1bVar2;
                        sr9Var5 = sr9Var4;
                        z5 = z2;
                        ur1Var3 = ur1Var8;
                        jq1 jq1Var8 = jq1VarF;
                        i12 = i11;
                        jq1Var3 = jq1Var8;
                    }
                    uu5Var.s();
                    j(et5Var2, sr9Var5, z5, fjeVarB, jq1Var3, ur1Var3, null, s1bVar3, null, cz2Var, uu5Var, i12 & 2147483646, 0);
                    ur1Var2 = ur1Var3;
                    jq1Var2 = jq1Var3;
                    fjeVar2 = fjeVarB;
                    z4 = z5;
                    sr9Var3 = sr9Var5;
                } else {
                    uu5Var.b0();
                    fjeVar2 = fjeVar;
                    sr9Var3 = sr9Var2;
                    z4 = z2;
                    jq1Var2 = jq1VarF;
                    ur1Var2 = ur1VarC;
                    s1bVar3 = s1bVar2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new uv(et5Var, sr9Var3, z4, fjeVar2, jq1Var2, ur1Var2, s1bVar3, cz2Var, i2, i3);
                }
            }
            i7 = 14155776 | i4;
            s1bVar2 = s1bVar;
            i10 = i7 | 100663296;
            if ((805306368 & i2) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i10 |= i13;
            }
            if ((306783379 & i10) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i10 & 1, z3)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    s1b s1bVar9 = qr1.a;
                    fjeVarB = kje.b(6, uu5Var);
                    i11 = i10 & (-7169);
                    if ((i3 & 16) != 0) {
                        jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                        i11 = i10 & (-64513);
                    }
                    if ((i3 & 32) != 0) {
                        ur1VarC = qr1.c(31);
                        i11 &= -458753;
                    }
                    if (i8 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    ur1 ur1Var9 = ur1VarC;
                    s1bVar3 = s1bVar2;
                    sr9Var5 = sr9Var4;
                    z5 = z2;
                    ur1Var3 = ur1Var9;
                    jq1 jq1Var9 = jq1VarF;
                    i12 = i11;
                    jq1Var3 = jq1Var9;
                } else {
                    if (i14 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    s1b s1bVar10 = qr1.a;
                    fjeVarB = kje.b(6, uu5Var);
                    i11 = i10 & (-7169);
                    if ((i3 & 16) != 0) {
                        jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                        i11 = i10 & (-64513);
                    }
                    if ((i3 & 32) != 0) {
                        ur1VarC = qr1.c(31);
                        i11 &= -458753;
                    }
                    if (i8 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    ur1 ur1Var10 = ur1VarC;
                    s1bVar3 = s1bVar2;
                    sr9Var5 = sr9Var4;
                    z5 = z2;
                    ur1Var3 = ur1Var10;
                    jq1 jq1Var10 = jq1VarF;
                    i12 = i11;
                    jq1Var3 = jq1Var10;
                }
                uu5Var.s();
                j(et5Var2, sr9Var5, z5, fjeVarB, jq1Var3, ur1Var3, null, s1bVar3, null, cz2Var, uu5Var, i12 & 2147483646, 0);
                ur1Var2 = ur1Var3;
                jq1Var2 = jq1Var3;
                fjeVar2 = fjeVarB;
                z4 = z5;
                sr9Var3 = sr9Var5;
            } else {
                uu5Var.b0();
                fjeVar2 = fjeVar;
                sr9Var3 = sr9Var2;
                z4 = z2;
                jq1Var2 = jq1VarF;
                ur1Var2 = ur1VarC;
                s1bVar3 = s1bVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new uv(et5Var, sr9Var3, z4, fjeVar2, jq1Var2, ur1Var2, s1bVar3, cz2Var, i2, i3);
            }
        }
        i4 |= 48;
        sr9Var2 = sr9Var;
        i5 = i3 & 4;
        if (i5 != 0) {
            if ((i2 & 384) == 0) {
                z2 = z;
                if (uu5Var.h(z2)) {
                    i6 = 256;
                } else {
                    i6 = 128;
                }
                i4 |= i6;
            }
            if ((i2 & 3072) == 0) {
                i4 |= 1024;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    jq1VarF = jq1Var;
                    if (uu5Var.g(jq1VarF)) {
                    }
                    i4 |= i15;
                } else {
                    jq1VarF = jq1Var;
                }
                i4 |= i15;
            } else {
                jq1VarF = jq1Var;
            }
            if ((196608 & i2) == 0) {
                if ((i3 & 32) == 0) {
                    ur1VarC = ur1Var;
                    if (uu5Var.g(ur1VarC)) {
                    }
                    i4 |= i16;
                } else {
                    ur1VarC = ur1Var;
                }
                i4 |= i16;
            } else {
                ur1VarC = ur1Var;
            }
            i7 = 1572864 | i4;
            i8 = i3 & 128;
            if (i8 != 0) {
                if ((12582912 & i2) == 0) {
                    s1bVar2 = s1bVar;
                    if (uu5Var.g(s1bVar2)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i7 |= i9;
                }
                i10 = i7 | 100663296;
                if ((805306368 & i2) == 0) {
                    if (uu5Var.i(cz2Var)) {
                        i13 = 536870912;
                    } else {
                        i13 = 268435456;
                    }
                    i10 |= i13;
                }
                if ((306783379 & i10) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i10 & 1, z3)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i14 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        s1b s1bVar11 = qr1.a;
                        fjeVarB = kje.b(6, uu5Var);
                        i11 = i10 & (-7169);
                        if ((i3 & 16) != 0) {
                            jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                            i11 = i10 & (-64513);
                        }
                        if ((i3 & 32) != 0) {
                            ur1VarC = qr1.c(31);
                            i11 &= -458753;
                        }
                        if (i8 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        ur1 ur1Var11 = ur1VarC;
                        s1bVar3 = s1bVar2;
                        sr9Var5 = sr9Var4;
                        z5 = z2;
                        ur1Var3 = ur1Var11;
                        jq1 jq1Var11 = jq1VarF;
                        i12 = i11;
                        jq1Var3 = jq1Var11;
                    } else {
                        if (i14 != 0) {
                            sr9Var4 = pr9.q;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i5 != 0) {
                            z2 = true;
                        }
                        s1b s1bVar12 = qr1.a;
                        fjeVarB = kje.b(6, uu5Var);
                        i11 = i10 & (-7169);
                        if ((i3 & 16) != 0) {
                            jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                            i11 = i10 & (-64513);
                        }
                        if ((i3 & 32) != 0) {
                            ur1VarC = qr1.c(31);
                            i11 &= -458753;
                        }
                        if (i8 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        ur1 ur1Var12 = ur1VarC;
                        s1bVar3 = s1bVar2;
                        sr9Var5 = sr9Var4;
                        z5 = z2;
                        ur1Var3 = ur1Var12;
                        jq1 jq1Var12 = jq1VarF;
                        i12 = i11;
                        jq1Var3 = jq1Var12;
                    }
                    uu5Var.s();
                    j(et5Var2, sr9Var5, z5, fjeVarB, jq1Var3, ur1Var3, null, s1bVar3, null, cz2Var, uu5Var, i12 & 2147483646, 0);
                    ur1Var2 = ur1Var3;
                    jq1Var2 = jq1Var3;
                    fjeVar2 = fjeVarB;
                    z4 = z5;
                    sr9Var3 = sr9Var5;
                } else {
                    uu5Var.b0();
                    fjeVar2 = fjeVar;
                    sr9Var3 = sr9Var2;
                    z4 = z2;
                    jq1Var2 = jq1VarF;
                    ur1Var2 = ur1VarC;
                    s1bVar3 = s1bVar2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new uv(et5Var, sr9Var3, z4, fjeVar2, jq1Var2, ur1Var2, s1bVar3, cz2Var, i2, i3);
                }
            }
            i7 = 14155776 | i4;
            s1bVar2 = s1bVar;
            i10 = i7 | 100663296;
            if ((805306368 & i2) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i10 |= i13;
            }
            if ((306783379 & i10) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i10 & 1, z3)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    s1b s1bVar13 = qr1.a;
                    fjeVarB = kje.b(6, uu5Var);
                    i11 = i10 & (-7169);
                    if ((i3 & 16) != 0) {
                        jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                        i11 = i10 & (-64513);
                    }
                    if ((i3 & 32) != 0) {
                        ur1VarC = qr1.c(31);
                        i11 &= -458753;
                    }
                    if (i8 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    ur1 ur1Var13 = ur1VarC;
                    s1bVar3 = s1bVar2;
                    sr9Var5 = sr9Var4;
                    z5 = z2;
                    ur1Var3 = ur1Var13;
                    jq1 jq1Var13 = jq1VarF;
                    i12 = i11;
                    jq1Var3 = jq1Var13;
                } else {
                    if (i14 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    s1b s1bVar14 = qr1.a;
                    fjeVarB = kje.b(6, uu5Var);
                    i11 = i10 & (-7169);
                    if ((i3 & 16) != 0) {
                        jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                        i11 = i10 & (-64513);
                    }
                    if ((i3 & 32) != 0) {
                        ur1VarC = qr1.c(31);
                        i11 &= -458753;
                    }
                    if (i8 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    ur1 ur1Var14 = ur1VarC;
                    s1bVar3 = s1bVar2;
                    sr9Var5 = sr9Var4;
                    z5 = z2;
                    ur1Var3 = ur1Var14;
                    jq1 jq1Var14 = jq1VarF;
                    i12 = i11;
                    jq1Var3 = jq1Var14;
                }
                uu5Var.s();
                j(et5Var2, sr9Var5, z5, fjeVarB, jq1Var3, ur1Var3, null, s1bVar3, null, cz2Var, uu5Var, i12 & 2147483646, 0);
                ur1Var2 = ur1Var3;
                jq1Var2 = jq1Var3;
                fjeVar2 = fjeVarB;
                z4 = z5;
                sr9Var3 = sr9Var5;
            } else {
                uu5Var.b0();
                fjeVar2 = fjeVar;
                sr9Var3 = sr9Var2;
                z4 = z2;
                jq1Var2 = jq1VarF;
                ur1Var2 = ur1VarC;
                s1bVar3 = s1bVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new uv(et5Var, sr9Var3, z4, fjeVar2, jq1Var2, ur1Var2, s1bVar3, cz2Var, i2, i3);
            }
        }
        i4 |= 384;
        z2 = z;
        if ((i2 & 3072) == 0) {
            i4 |= 1024;
        }
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                jq1VarF = jq1Var;
                if (uu5Var.g(jq1VarF)) {
                }
                i4 |= i15;
            } else {
                jq1VarF = jq1Var;
            }
            i4 |= i15;
        } else {
            jq1VarF = jq1Var;
        }
        if ((196608 & i2) == 0) {
            if ((i3 & 32) == 0) {
                ur1VarC = ur1Var;
                if (uu5Var.g(ur1VarC)) {
                }
                i4 |= i16;
            } else {
                ur1VarC = ur1Var;
            }
            i4 |= i16;
        } else {
            ur1VarC = ur1Var;
        }
        i7 = 1572864 | i4;
        i8 = i3 & 128;
        if (i8 != 0) {
            if ((12582912 & i2) == 0) {
                s1bVar2 = s1bVar;
                if (uu5Var.g(s1bVar2)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i7 |= i9;
            }
            i10 = i7 | 100663296;
            if ((805306368 & i2) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i13 = 536870912;
                } else {
                    i13 = 268435456;
                }
                i10 |= i13;
            }
            if ((306783379 & i10) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i10 & 1, z3)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i14 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    s1b s1bVar15 = qr1.a;
                    fjeVarB = kje.b(6, uu5Var);
                    i11 = i10 & (-7169);
                    if ((i3 & 16) != 0) {
                        jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                        i11 = i10 & (-64513);
                    }
                    if ((i3 & 32) != 0) {
                        ur1VarC = qr1.c(31);
                        i11 &= -458753;
                    }
                    if (i8 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    ur1 ur1Var15 = ur1VarC;
                    s1bVar3 = s1bVar2;
                    sr9Var5 = sr9Var4;
                    z5 = z2;
                    ur1Var3 = ur1Var15;
                    jq1 jq1Var15 = jq1VarF;
                    i12 = i11;
                    jq1Var3 = jq1Var15;
                } else {
                    if (i14 != 0) {
                        sr9Var4 = pr9.q;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i5 != 0) {
                        z2 = true;
                    }
                    s1b s1bVar16 = qr1.a;
                    fjeVarB = kje.b(6, uu5Var);
                    i11 = i10 & (-7169);
                    if ((i3 & 16) != 0) {
                        jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                        i11 = i10 & (-64513);
                    }
                    if ((i3 & 32) != 0) {
                        ur1VarC = qr1.c(31);
                        i11 &= -458753;
                    }
                    if (i8 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    ur1 ur1Var16 = ur1VarC;
                    s1bVar3 = s1bVar2;
                    sr9Var5 = sr9Var4;
                    z5 = z2;
                    ur1Var3 = ur1Var16;
                    jq1 jq1Var16 = jq1VarF;
                    i12 = i11;
                    jq1Var3 = jq1Var16;
                }
                uu5Var.s();
                j(et5Var2, sr9Var5, z5, fjeVarB, jq1Var3, ur1Var3, null, s1bVar3, null, cz2Var, uu5Var, i12 & 2147483646, 0);
                ur1Var2 = ur1Var3;
                jq1Var2 = jq1Var3;
                fjeVar2 = fjeVarB;
                z4 = z5;
                sr9Var3 = sr9Var5;
            } else {
                uu5Var.b0();
                fjeVar2 = fjeVar;
                sr9Var3 = sr9Var2;
                z4 = z2;
                jq1Var2 = jq1VarF;
                ur1Var2 = ur1VarC;
                s1bVar3 = s1bVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new uv(et5Var, sr9Var3, z4, fjeVar2, jq1Var2, ur1Var2, s1bVar3, cz2Var, i2, i3);
            }
        }
        i7 = 14155776 | i4;
        s1bVar2 = s1bVar;
        i10 = i7 | 100663296;
        if ((805306368 & i2) == 0) {
            if (uu5Var.i(cz2Var)) {
                i13 = 536870912;
            } else {
                i13 = 268435456;
            }
            i10 |= i13;
        }
        if ((306783379 & i10) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i10 & 1, z3)) {
            uu5Var.d0();
            if ((i2 & 1) != 0) {
                if (i14 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i5 != 0) {
                    z2 = true;
                }
                s1b s1bVar17 = qr1.a;
                fjeVarB = kje.b(6, uu5Var);
                i11 = i10 & (-7169);
                if ((i3 & 16) != 0) {
                    jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                    i11 = i10 & (-64513);
                }
                if ((i3 & 32) != 0) {
                    ur1VarC = qr1.c(31);
                    i11 &= -458753;
                }
                if (i8 != 0) {
                    s1bVar2 = qr1.a;
                }
                ur1 ur1Var17 = ur1VarC;
                s1bVar3 = s1bVar2;
                sr9Var5 = sr9Var4;
                z5 = z2;
                ur1Var3 = ur1Var17;
                jq1 jq1Var17 = jq1VarF;
                i12 = i11;
                jq1Var3 = jq1Var17;
            } else {
                if (i14 != 0) {
                    sr9Var4 = pr9.q;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i5 != 0) {
                    z2 = true;
                }
                s1b s1bVar18 = qr1.a;
                fjeVarB = kje.b(6, uu5Var);
                i11 = i10 & (-7169);
                if ((i3 & 16) != 0) {
                    jq1VarF = qr1.f(((pl8) uu5Var.k(sl8.a)).a);
                    i11 = i10 & (-64513);
                }
                if ((i3 & 32) != 0) {
                    ur1VarC = qr1.c(31);
                    i11 &= -458753;
                }
                if (i8 != 0) {
                    s1bVar2 = qr1.a;
                }
                ur1 ur1Var18 = ur1VarC;
                s1bVar3 = s1bVar2;
                sr9Var5 = sr9Var4;
                z5 = z2;
                ur1Var3 = ur1Var18;
                jq1 jq1Var18 = jq1VarF;
                i12 = i11;
                jq1Var3 = jq1Var18;
            }
            uu5Var.s();
            j(et5Var2, sr9Var5, z5, fjeVarB, jq1Var3, ur1Var3, null, s1bVar3, null, cz2Var, uu5Var, i12 & 2147483646, 0);
            ur1Var2 = ur1Var3;
            jq1Var2 = jq1Var3;
            fjeVar2 = fjeVarB;
            z4 = z5;
            sr9Var3 = sr9Var5;
        } else {
            uu5Var.b0();
            fjeVar2 = fjeVar;
            sr9Var3 = sr9Var2;
            z4 = z2;
            jq1Var2 = jq1VarF;
            ur1Var2 = ur1VarC;
            s1bVar3 = s1bVar2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new uv(et5Var, sr9Var3, z4, fjeVar2, jq1Var2, ur1Var2, s1bVar3, cz2Var, i2, i3);
        }
    }

    public static final void m(zb6 zb6Var, et5 et5Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-2096906968);
        int i3 = (uu5Var.i(zb6Var) ? 4 : 2) | i2 | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            w(ul8.N(-978225519, new nb(zb6Var, et5Var, (byte) 11), uu5Var), uu5Var, 6);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new c6((Object) zb6Var, et5Var, i2, (byte) 12);
        }
    }

    public static final vz6 n(long j2, long j3, long j4, boolean z, float f2, long j5, long j6, boolean z2, MotionEvent motionEvent, int i2) {
        if (motionEvent.getHistorySize() <= 0) {
            return new vz6(j2, j3, j4, z, f2, j5, j6, z2);
        }
        ql7 ql7Var = new ql7(motionEvent, i2);
        vz6 vz6Var = new vz6(j2, j3, j4, z, f2, j5, j6, z2);
        vz6Var.i = ql7Var;
        return vz6Var;
    }

    public static final void o(int i2, uu5 uu5Var, String str) {
        String upperCase;
        String string;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-840170148);
        int i3 = i2 | (uu5Var.g(str) ? 4 : 2);
        if (uu5Var2.Y(i3 & 1, (i3 & 3) != 2)) {
            sr9 sr9VarP = ttf.p(pr9.q, 36.0f);
            zk4 zk4Var = sl8.a;
            sr9 sr9VarW = v76.w(sr9VarP, wl2.c(0.15f, ((pl8) uu5Var2.k(zk4Var)).a.a), khd.a);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarW);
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
            if (str == null || (string = xcg.y1(str).toString()) == null) {
                upperCase = "?";
            } else {
                String strX1 = xcg.x1(1, string);
                Locale locale = Locale.getDefault();
                locale.getClass();
                upperCase = strX1.toUpperCase(locale);
                upperCase.getClass();
            }
            r4h.b(upperCase, null, ((pl8) uu5Var2.k(zk4Var)).a.a, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.m, uu5Var, 0, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yk(str, i2, (byte) 2);
        }
    }

    public static final void p(String str, String str2, uu5 uu5Var, int i2) {
        String str3;
        byte b2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(2118632362);
        int i3 = i2 | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16);
        if (uu5Var2.Y(i3 & 1, (i3 & 19) != 18)) {
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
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
            zq2.a(16.0f, (i3 & 14) | 384, 2, uu5Var2, null, str);
            if (xcg.X0(str2)) {
                str3 = str2;
                uu5Var2.i0(1476671132);
                uu5Var2.r(false);
            } else {
                b3.r(6.0f, 1476360729, uu5Var2, uu5Var2, pr9Var);
                zk4 zk4Var = sl8.a;
                t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.n;
                str3 = str2;
                r4h.b(str3, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVar, uu5Var, (i3 >> 3) & 14, 24960, 110586);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            b2 = 1;
            uu5Var2.r(true);
        } else {
            str3 = str2;
            b2 = 1;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hz0(str, str3, i2, b2);
        }
    }

    public static final void q(int i2, int i3, et5 et5Var, uu5 uu5Var, sr9 sr9Var, boolean z) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(501786304);
        int i4 = i3 | (uu5Var2.h(z) ? 4 : 2) | (uu5Var2.i(et5Var) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128) | (uu5Var2.e(i2) ? 2048 : 1024);
        if (uu5Var2.Y(i4 & 1, (i4 & 1171) != 1170)) {
            String strD0 = ual.d0(R.string.more, uu5Var2);
            String strD1 = ual.d0(R.string.less, uu5Var2);
            zz zzVarB = b00.b(z ? 180.0f : 0.0f, ayc.o0(250, 0, null, 6), "moreCircleRotation", null, uu5Var, 3120, 20);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var, 48);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var);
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
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG = dtk.g(ttf.p(pr9Var, 56.0f), khd.a);
            zk4 zk4Var = sl8.a;
            sr9 sr9VarW = v76.w(sr9VarG, wl2.c(0.4f, ((pl8) uu5Var.k(zk4Var)).a.r), qt.e);
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = tb2.h(uu5Var);
            }
            sr9 sr9VarP = ayc.p(sr9VarW, (c3a) objT, sfd.a(true, 0.0f, 0L, null, 254), false, null, new hgd(0), et5Var, 12);
            wa9 wa9VarC = tn1.c(xe8.y, false);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarP);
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
            jw6 jw6VarB = lt4.b;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.ExpandMore", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                ArrayList arrayList = new ArrayList(32);
                arrayList.add(new x6b(16.59f, 8.59f));
                arrayList.add(new w6b(12.0f, 13.17f));
                arrayList.add(new w6b(7.41f, 8.59f));
                arrayList.add(new w6b(6.0f, 10.0f));
                arrayList.add(new e7b(6.0f, 6.0f));
                arrayList.add(new e7b(6.0f, -6.0f));
                arrayList.add(new e7b(-1.41f, -1.41f));
                arrayList.add(t6b.c);
                iw6.a(iw6Var, arrayList, 0, h1gVar);
                jw6VarB = iw6Var.b();
                lt4.b = jw6VarB;
            }
            rs6.a(jw6VarB, z ? strD1 : strD0, aab.n0(ttf.p(pr9Var, 24.0f), ((Number) zzVarB.getValue()).floatValue()), ((pl8) uu5Var.k(zk4Var)).a.q, uu5Var, 0, 0);
            b3.t(uu5Var, true, pr9Var, 4.0f, uu5Var);
            String str = z ? strD1 : strD0;
            r4h.b(str, ttf.f(pr9Var, 1.0f), ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, new xyg(3), 0L, 2, false, 2, zsk.u(i2, 1, 2), null, hoe.x(uu5Var), uu5Var, 48, 24960, 76792);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ud(z, et5Var, sr9Var, i2, i3);
        }
    }

    public static final void r(ns7 ns7Var, gt5 gt5Var, et5 et5Var, uu5 uu5Var, int i2) {
        uu5Var.k0(-1868327245);
        int i3 = (uu5Var.g(ns7Var) ? 4 : 2) | i2 | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            boolean z = ((i3 & 112) == 32) | ((i3 & 14) == 4) | ((i3 & 896) == 256);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new f5(ns7Var, gt5Var, et5Var, b2);
                uu5Var.t0(objT);
            }
            jn4.c(ns7Var, (gt5) objT, uu5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new g5(ns7Var, gt5Var, et5Var, i2, (byte) 0);
        }
    }

    public static final void s(Map map, gt5 gt5Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i2) {
        int i3;
        sr9 sr9Var2;
        map.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        uu5Var.k0(-11676697);
        if ((i2 & 6) == 0) {
            i3 = ((i2 & 8) == 0 ? uu5Var.g(map) : uu5Var.i(map) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= uu5Var.i(gt5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= uu5Var.i(et5Var) ? 256 : 128;
        }
        int i4 = i3 | 3072;
        if (uu5Var.Y(i4 & 1, (i4 & 1171) != 1170)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            bo2 bo2VarA = zn2.a(new ee0(10.0f, true, new ds()), xe8.G, uu5Var, 6);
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
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            uu5Var.i0(1401911890);
            ws4 ws4Var = wv0.z;
            g2 g2VarE = tb2.e(ws4Var, ws4Var);
            while (g2VarE.hasNext()) {
                wv0 wv0Var = (wv0) g2VarE.next();
                ykg ykgVar = new ykg(wv0Var);
                long jT = c6e.T(ykgVar);
                boolean zE = ((i4 & 112) == 32) | uu5Var.e(wv0Var.ordinal());
                Object objT = uu5Var.T();
                if (zE || objT == a13.a) {
                    objT = new e5(gt5Var, wv0Var, (byte) 18);
                    uu5Var.t0(objT);
                }
                k(ykgVar, (et5) objT, null, ul8.N(-521777914, new d11(map, wv0Var, jT), uu5Var), uu5Var, 3072, 4);
            }
            b3.t(uu5Var, false, pr9Var, 2.0f, uu5Var);
            k(xkg.a, et5Var, ual.d0(R.string.sync_picker_local_desc, uu5Var), pyk.k, uu5Var, ((i4 >> 3) & 112) | 3078, 0);
            uu5Var.r(true);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new lm((Object) map, (Object) gt5Var, et5Var, sr9Var2, i2, (byte) 1);
        }
    }

    public static final void t(String str, et5 et5Var, sr9 sr9Var, boolean z, uu5 uu5Var, int i2) {
        sr9 sr9Var2;
        uu5Var.k0(-2102222096);
        int i3 = i2 | (uu5Var.g(str) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16) | 384 | (uu5Var.h(z) ? 2048 : 1024);
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            pr9 pr9Var = pr9.q;
            ick.g(et5Var, pr9Var, false, null, null, null, ul8.N(252464270, new c11(b2, str, z), uu5Var), uu5Var, ((i3 >> 3) & 14) | 1572912, 60);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new s9((Object) str, (Object) et5Var, (Object) sr9Var2, z, i2, (byte) 3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x011b  */
    /* JADX WARN: Code duplicated, block: B:113:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x0142  */
    /* JADX WARN: Code duplicated, block: B:115:0x0145  */
    /* JADX WARN: Code duplicated, block: B:117:0x0149  */
    /* JADX WARN: Code duplicated, block: B:120:0x014f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0159  */
    /* JADX WARN: Code duplicated, block: B:124:0x015e  */
    /* JADX WARN: Code duplicated, block: B:125:0x0171  */
    /* JADX WARN: Code duplicated, block: B:128:0x0176  */
    /* JADX WARN: Code duplicated, block: B:130:0x017c  */
    /* JADX WARN: Code duplicated, block: B:131:0x018c  */
    /* JADX WARN: Code duplicated, block: B:134:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:136:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:137:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:139:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:142:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x0062  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x006b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0071  */
    /* JADX WARN: Code duplicated, block: B:46:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0086  */
    /* JADX WARN: Code duplicated, block: B:55:0x0090  */
    /* JADX WARN: Code duplicated, block: B:57:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:72:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:73:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:79:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:81:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:84:0x00da  */
    /* JADX WARN: Code duplicated, block: B:88:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:90:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:95:0x0102  */
    /* JADX WARN: Code duplicated, block: B:96:0x0105  */
    /* JADX WARN: Code duplicated, block: B:99:0x010e  */
    public static final void u(et5 et5Var, sr9 sr9Var, boolean z, fje fjeVar, jq1 jq1Var, ll1 ll1Var, s1b s1bVar, c3a c3aVar, cz2 cz2Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        boolean z2;
        fje fjeVar2;
        jq1 jq1Var2;
        int i5;
        ll1 ll1VarC;
        int i6;
        s1b s1bVar2;
        int i7;
        int i8;
        c3a c3aVar2;
        int i9;
        boolean z3;
        sr9 sr9Var2;
        boolean z4;
        fje fjeVar3;
        jq1 jq1Var3;
        ll1 ll1Var2;
        s1b s1bVar3;
        c3a c3aVar3;
        f0d f0dVarW;
        sr9 sr9Var3;
        fje fjeVarB;
        jq1 jq1VarG;
        sr9 sr9Var4;
        int i10;
        fje fjeVar4;
        boolean z5;
        jq1 jq1Var4;
        long jC;
        int i11;
        uu5Var.k0(399974542);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.i(et5Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i12 = i3 & 2;
        if (i12 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        int i13 = i3 & 4;
        if (i13 == 0) {
            if ((i2 & 384) == 0) {
                z2 = z;
                i4 |= uu5Var.h(z2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    fjeVar2 = fjeVar;
                    int i14 = uu5Var.g(fjeVar2) ? 2048 : 1024;
                    i4 |= i14;
                } else {
                    fjeVar2 = fjeVar;
                }
                i4 |= i14;
            } else {
                fjeVar2 = fjeVar;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    jq1Var2 = jq1Var;
                    int i15 = uu5Var.g(jq1Var2) ? 16384 : 8192;
                    i4 |= i15;
                } else {
                    jq1Var2 = jq1Var;
                }
                i4 |= i15;
            } else {
                jq1Var2 = jq1Var;
            }
            i5 = i4 | 196608;
            if ((1572864 & i2) == 0) {
                if ((i3 & 64) == 0) {
                    ll1VarC = ll1Var;
                    int i16 = uu5Var.g(ll1VarC) ? 1048576 : 524288;
                    i5 |= i16;
                } else {
                    ll1VarC = ll1Var;
                }
                i5 |= i16;
            } else {
                ll1VarC = ll1Var;
            }
            i6 = i3 & 128;
            if (i6 != 0) {
                if ((12582912 & i2) == 0) {
                    s1bVar2 = s1bVar;
                    if (uu5Var.g(s1bVar2)) {
                        i7 = 8388608;
                    } else {
                        i7 = 4194304;
                    }
                    i5 |= i7;
                }
                i8 = i3 & 256;
                if (i8 != 0) {
                    if ((100663296 & i2) == 0) {
                        c3aVar2 = c3aVar;
                        if (uu5Var.g(c3aVar2)) {
                            i9 = 67108864;
                        } else {
                            i9 = 33554432;
                        }
                        i5 |= i9;
                    }
                    if ((i2 & 805306368) == 0) {
                        if (uu5Var.i(cz2Var)) {
                            i11 = 536870912;
                        } else {
                            i11 = 268435456;
                        }
                        i5 |= i11;
                    }
                    if ((i5 & 306783379) != 306783378) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (uu5Var.Y(i5 & 1, z3)) {
                        uu5Var.d0();
                        if ((i2 & 1) != 0 || uu5Var.D()) {
                            if (i12 != 0) {
                                sr9Var3 = pr9.q;
                            } else {
                                sr9Var3 = sr9Var;
                            }
                            if (i13 != 0) {
                                z2 = true;
                            }
                            if ((i3 & 8) != 0) {
                                s1b s1bVar4 = qr1.a;
                                fjeVarB = kje.b(6, uu5Var);
                                i5 &= -7169;
                            } else {
                                fjeVarB = fjeVar2;
                            }
                            if ((i3 & 16) != 0) {
                                s1b s1bVar5 = qr1.a;
                                jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                                i5 &= -57345;
                            } else {
                                jq1VarG = jq1Var2;
                            }
                            if ((i3 & 64) != 0) {
                                s1b s1bVar6 = qr1.a;
                                if (z2) {
                                    uu5Var.i0(-112362814);
                                    jC = dn2.e(24, uu5Var);
                                    uu5Var.r(false);
                                } else {
                                    uu5Var.i0(-112275208);
                                    jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                                    uu5Var.r(false);
                                }
                                i5 &= -3670017;
                                ll1VarC = h8e.c(1.0f, jC);
                            }
                            if (i6 != 0) {
                                s1bVar2 = qr1.a;
                            }
                            if (i8 != 0) {
                                int i17 = i5;
                                sr9Var4 = sr9Var3;
                                i10 = i17;
                                fjeVar4 = fjeVarB;
                                jq1Var4 = jq1VarG;
                                ll1Var2 = ll1VarC;
                                s1bVar3 = s1bVar2;
                                c3aVar3 = null;
                                z5 = z2;
                            } else {
                                int i18 = i5;
                                sr9Var4 = sr9Var3;
                                i10 = i18;
                                fjeVar4 = fjeVarB;
                                z5 = z2;
                                jq1Var4 = jq1VarG;
                                ll1Var2 = ll1VarC;
                                s1bVar3 = s1bVar2;
                                c3aVar3 = c3aVar2;
                            }
                        } else {
                            uu5Var.b0();
                            if ((i3 & 8) != 0) {
                                i5 &= -7169;
                            }
                            if ((i3 & 16) != 0) {
                                i5 &= -57345;
                            }
                            if ((i3 & 64) != 0) {
                                i5 &= -3670017;
                            }
                            i10 = i5;
                            z5 = z2;
                            fjeVar4 = fjeVar2;
                            jq1Var4 = jq1Var2;
                            ll1Var2 = ll1VarC;
                            s1bVar3 = s1bVar2;
                            c3aVar3 = c3aVar2;
                            sr9Var4 = sr9Var;
                        }
                        uu5Var.s();
                        j(et5Var, sr9Var4, z5, fjeVar4, jq1Var4, null, ll1Var2, s1bVar3, c3aVar3, cz2Var, uu5Var, i10 & 2147483646, 0);
                        jq1Var3 = jq1Var4;
                        fjeVar3 = fjeVar4;
                        z4 = z5;
                        sr9Var2 = sr9Var4;
                    } else {
                        uu5Var.b0();
                        sr9Var2 = sr9Var;
                        z4 = z2;
                        fjeVar3 = fjeVar2;
                        jq1Var3 = jq1Var2;
                        ll1Var2 = ll1VarC;
                        s1bVar3 = s1bVar2;
                        c3aVar3 = c3aVar2;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new q20(et5Var, sr9Var2, z4, fjeVar3, jq1Var3, ll1Var2, s1bVar3, c3aVar3, cz2Var, i2, i3);
                    }
                }
                i5 |= 100663296;
                c3aVar2 = c3aVar;
                if ((i2 & 805306368) == 0) {
                    if (uu5Var.i(cz2Var)) {
                        i11 = 536870912;
                    } else {
                        i11 = 268435456;
                    }
                    i5 |= i11;
                }
                if ((i5 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i5 & 1, z3)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            sr9Var3 = pr9.q;
                        } else {
                            sr9Var3 = sr9Var;
                        }
                        if (i13 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar7 = qr1.a;
                            fjeVarB = kje.b(6, uu5Var);
                            i5 &= -7169;
                        } else {
                            fjeVarB = fjeVar2;
                        }
                        if ((i3 & 16) != 0) {
                            s1b s1bVar8 = qr1.a;
                            jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                            i5 &= -57345;
                        } else {
                            jq1VarG = jq1Var2;
                        }
                        if ((i3 & 64) != 0) {
                            s1b s1bVar9 = qr1.a;
                            if (z2) {
                                uu5Var.i0(-112362814);
                                jC = dn2.e(24, uu5Var);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-112275208);
                                jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                                uu5Var.r(false);
                            }
                            i5 &= -3670017;
                            ll1VarC = h8e.c(1.0f, jC);
                        }
                        if (i6 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i8 != 0) {
                            int i19 = i5;
                            sr9Var4 = sr9Var3;
                            i10 = i19;
                            fjeVar4 = fjeVarB;
                            jq1Var4 = jq1VarG;
                            ll1Var2 = ll1VarC;
                            s1bVar3 = s1bVar2;
                            c3aVar3 = null;
                            z5 = z2;
                        } else {
                            int i110 = i5;
                            sr9Var4 = sr9Var3;
                            i10 = i110;
                            fjeVar4 = fjeVarB;
                            z5 = z2;
                            jq1Var4 = jq1VarG;
                            ll1Var2 = ll1VarC;
                            s1bVar3 = s1bVar2;
                            c3aVar3 = c3aVar2;
                        }
                    } else {
                        if (i12 != 0) {
                            sr9Var3 = pr9.q;
                        } else {
                            sr9Var3 = sr9Var;
                        }
                        if (i13 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar10 = qr1.a;
                            fjeVarB = kje.b(6, uu5Var);
                            i5 &= -7169;
                        } else {
                            fjeVarB = fjeVar2;
                        }
                        if ((i3 & 16) != 0) {
                            s1b s1bVar11 = qr1.a;
                            jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                            i5 &= -57345;
                        } else {
                            jq1VarG = jq1Var2;
                        }
                        if ((i3 & 64) != 0) {
                            s1b s1bVar12 = qr1.a;
                            if (z2) {
                                uu5Var.i0(-112362814);
                                jC = dn2.e(24, uu5Var);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-112275208);
                                jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                                uu5Var.r(false);
                            }
                            i5 &= -3670017;
                            ll1VarC = h8e.c(1.0f, jC);
                        }
                        if (i6 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i8 != 0) {
                            int i111 = i5;
                            sr9Var4 = sr9Var3;
                            i10 = i111;
                            fjeVar4 = fjeVarB;
                            jq1Var4 = jq1VarG;
                            ll1Var2 = ll1VarC;
                            s1bVar3 = s1bVar2;
                            c3aVar3 = null;
                            z5 = z2;
                        } else {
                            int i112 = i5;
                            sr9Var4 = sr9Var3;
                            i10 = i112;
                            fjeVar4 = fjeVarB;
                            z5 = z2;
                            jq1Var4 = jq1VarG;
                            ll1Var2 = ll1VarC;
                            s1bVar3 = s1bVar2;
                            c3aVar3 = c3aVar2;
                        }
                    }
                    uu5Var.s();
                    j(et5Var, sr9Var4, z5, fjeVar4, jq1Var4, null, ll1Var2, s1bVar3, c3aVar3, cz2Var, uu5Var, i10 & 2147483646, 0);
                    jq1Var3 = jq1Var4;
                    fjeVar3 = fjeVar4;
                    z4 = z5;
                    sr9Var2 = sr9Var4;
                } else {
                    uu5Var.b0();
                    sr9Var2 = sr9Var;
                    z4 = z2;
                    fjeVar3 = fjeVar2;
                    jq1Var3 = jq1Var2;
                    ll1Var2 = ll1VarC;
                    s1bVar3 = s1bVar2;
                    c3aVar3 = c3aVar2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new q20(et5Var, sr9Var2, z4, fjeVar3, jq1Var3, ll1Var2, s1bVar3, c3aVar3, cz2Var, i2, i3);
                }
            }
            i5 |= 12582912;
            s1bVar2 = s1bVar;
            i8 = i3 & 256;
            if (i8 != 0) {
                if ((100663296 & i2) == 0) {
                    c3aVar2 = c3aVar;
                    if (uu5Var.g(c3aVar2)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i5 |= i9;
                }
                if ((i2 & 805306368) == 0) {
                    if (uu5Var.i(cz2Var)) {
                        i11 = 536870912;
                    } else {
                        i11 = 268435456;
                    }
                    i5 |= i11;
                }
                if ((i5 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i5 & 1, z3)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            sr9Var3 = pr9.q;
                        } else {
                            sr9Var3 = sr9Var;
                        }
                        if (i13 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar13 = qr1.a;
                            fjeVarB = kje.b(6, uu5Var);
                            i5 &= -7169;
                        } else {
                            fjeVarB = fjeVar2;
                        }
                        if ((i3 & 16) != 0) {
                            s1b s1bVar14 = qr1.a;
                            jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                            i5 &= -57345;
                        } else {
                            jq1VarG = jq1Var2;
                        }
                        if ((i3 & 64) != 0) {
                            s1b s1bVar15 = qr1.a;
                            if (z2) {
                                uu5Var.i0(-112362814);
                                jC = dn2.e(24, uu5Var);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-112275208);
                                jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                                uu5Var.r(false);
                            }
                            i5 &= -3670017;
                            ll1VarC = h8e.c(1.0f, jC);
                        }
                        if (i6 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i8 != 0) {
                            int i113 = i5;
                            sr9Var4 = sr9Var3;
                            i10 = i113;
                            fjeVar4 = fjeVarB;
                            jq1Var4 = jq1VarG;
                            ll1Var2 = ll1VarC;
                            s1bVar3 = s1bVar2;
                            c3aVar3 = null;
                            z5 = z2;
                        } else {
                            int i114 = i5;
                            sr9Var4 = sr9Var3;
                            i10 = i114;
                            fjeVar4 = fjeVarB;
                            z5 = z2;
                            jq1Var4 = jq1VarG;
                            ll1Var2 = ll1VarC;
                            s1bVar3 = s1bVar2;
                            c3aVar3 = c3aVar2;
                        }
                    } else {
                        if (i12 != 0) {
                            sr9Var3 = pr9.q;
                        } else {
                            sr9Var3 = sr9Var;
                        }
                        if (i13 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar16 = qr1.a;
                            fjeVarB = kje.b(6, uu5Var);
                            i5 &= -7169;
                        } else {
                            fjeVarB = fjeVar2;
                        }
                        if ((i3 & 16) != 0) {
                            s1b s1bVar17 = qr1.a;
                            jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                            i5 &= -57345;
                        } else {
                            jq1VarG = jq1Var2;
                        }
                        if ((i3 & 64) != 0) {
                            s1b s1bVar18 = qr1.a;
                            if (z2) {
                                uu5Var.i0(-112362814);
                                jC = dn2.e(24, uu5Var);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-112275208);
                                jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                                uu5Var.r(false);
                            }
                            i5 &= -3670017;
                            ll1VarC = h8e.c(1.0f, jC);
                        }
                        if (i6 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i8 != 0) {
                            int i115 = i5;
                            sr9Var4 = sr9Var3;
                            i10 = i115;
                            fjeVar4 = fjeVarB;
                            jq1Var4 = jq1VarG;
                            ll1Var2 = ll1VarC;
                            s1bVar3 = s1bVar2;
                            c3aVar3 = null;
                            z5 = z2;
                        } else {
                            int i116 = i5;
                            sr9Var4 = sr9Var3;
                            i10 = i116;
                            fjeVar4 = fjeVarB;
                            z5 = z2;
                            jq1Var4 = jq1VarG;
                            ll1Var2 = ll1VarC;
                            s1bVar3 = s1bVar2;
                            c3aVar3 = c3aVar2;
                        }
                    }
                    uu5Var.s();
                    j(et5Var, sr9Var4, z5, fjeVar4, jq1Var4, null, ll1Var2, s1bVar3, c3aVar3, cz2Var, uu5Var, i10 & 2147483646, 0);
                    jq1Var3 = jq1Var4;
                    fjeVar3 = fjeVar4;
                    z4 = z5;
                    sr9Var2 = sr9Var4;
                } else {
                    uu5Var.b0();
                    sr9Var2 = sr9Var;
                    z4 = z2;
                    fjeVar3 = fjeVar2;
                    jq1Var3 = jq1Var2;
                    ll1Var2 = ll1VarC;
                    s1bVar3 = s1bVar2;
                    c3aVar3 = c3aVar2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new q20(et5Var, sr9Var2, z4, fjeVar3, jq1Var3, ll1Var2, s1bVar3, c3aVar3, cz2Var, i2, i3);
                }
            }
            i5 |= 100663296;
            c3aVar2 = c3aVar;
            if ((i2 & 805306368) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i11 = 536870912;
                } else {
                    i11 = 268435456;
                }
                i5 |= i11;
            }
            if ((i5 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i5 & 1, z3)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        sr9Var3 = pr9.q;
                    } else {
                        sr9Var3 = sr9Var;
                    }
                    if (i13 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        s1b s1bVar19 = qr1.a;
                        fjeVarB = kje.b(6, uu5Var);
                        i5 &= -7169;
                    } else {
                        fjeVarB = fjeVar2;
                    }
                    if ((i3 & 16) != 0) {
                        s1b s1bVar110 = qr1.a;
                        jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                        i5 &= -57345;
                    } else {
                        jq1VarG = jq1Var2;
                    }
                    if ((i3 & 64) != 0) {
                        s1b s1bVar111 = qr1.a;
                        if (z2) {
                            uu5Var.i0(-112362814);
                            jC = dn2.e(24, uu5Var);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-112275208);
                            jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                            uu5Var.r(false);
                        }
                        i5 &= -3670017;
                        ll1VarC = h8e.c(1.0f, jC);
                    }
                    if (i6 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    if (i8 != 0) {
                        int i117 = i5;
                        sr9Var4 = sr9Var3;
                        i10 = i117;
                        fjeVar4 = fjeVarB;
                        jq1Var4 = jq1VarG;
                        ll1Var2 = ll1VarC;
                        s1bVar3 = s1bVar2;
                        c3aVar3 = null;
                        z5 = z2;
                    } else {
                        int i118 = i5;
                        sr9Var4 = sr9Var3;
                        i10 = i118;
                        fjeVar4 = fjeVarB;
                        z5 = z2;
                        jq1Var4 = jq1VarG;
                        ll1Var2 = ll1VarC;
                        s1bVar3 = s1bVar2;
                        c3aVar3 = c3aVar2;
                    }
                } else {
                    if (i12 != 0) {
                        sr9Var3 = pr9.q;
                    } else {
                        sr9Var3 = sr9Var;
                    }
                    if (i13 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        s1b s1bVar112 = qr1.a;
                        fjeVarB = kje.b(6, uu5Var);
                        i5 &= -7169;
                    } else {
                        fjeVarB = fjeVar2;
                    }
                    if ((i3 & 16) != 0) {
                        s1b s1bVar113 = qr1.a;
                        jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                        i5 &= -57345;
                    } else {
                        jq1VarG = jq1Var2;
                    }
                    if ((i3 & 64) != 0) {
                        s1b s1bVar114 = qr1.a;
                        if (z2) {
                            uu5Var.i0(-112362814);
                            jC = dn2.e(24, uu5Var);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-112275208);
                            jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                            uu5Var.r(false);
                        }
                        i5 &= -3670017;
                        ll1VarC = h8e.c(1.0f, jC);
                    }
                    if (i6 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    if (i8 != 0) {
                        int i119 = i5;
                        sr9Var4 = sr9Var3;
                        i10 = i119;
                        fjeVar4 = fjeVarB;
                        jq1Var4 = jq1VarG;
                        ll1Var2 = ll1VarC;
                        s1bVar3 = s1bVar2;
                        c3aVar3 = null;
                        z5 = z2;
                    } else {
                        int i1110 = i5;
                        sr9Var4 = sr9Var3;
                        i10 = i1110;
                        fjeVar4 = fjeVarB;
                        z5 = z2;
                        jq1Var4 = jq1VarG;
                        ll1Var2 = ll1VarC;
                        s1bVar3 = s1bVar2;
                        c3aVar3 = c3aVar2;
                    }
                }
                uu5Var.s();
                j(et5Var, sr9Var4, z5, fjeVar4, jq1Var4, null, ll1Var2, s1bVar3, c3aVar3, cz2Var, uu5Var, i10 & 2147483646, 0);
                jq1Var3 = jq1Var4;
                fjeVar3 = fjeVar4;
                z4 = z5;
                sr9Var2 = sr9Var4;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                z4 = z2;
                fjeVar3 = fjeVar2;
                jq1Var3 = jq1Var2;
                ll1Var2 = ll1VarC;
                s1bVar3 = s1bVar2;
                c3aVar3 = c3aVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new q20(et5Var, sr9Var2, z4, fjeVar3, jq1Var3, ll1Var2, s1bVar3, c3aVar3, cz2Var, i2, i3);
            }
        }
        i4 |= 384;
        z2 = z;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                fjeVar2 = fjeVar;
                if (uu5Var.g(fjeVar2)) {
                }
                i4 |= i14;
            } else {
                fjeVar2 = fjeVar;
            }
            i4 |= i14;
        } else {
            fjeVar2 = fjeVar;
        }
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                jq1Var2 = jq1Var;
                if (uu5Var.g(jq1Var2)) {
                }
                i4 |= i15;
            } else {
                jq1Var2 = jq1Var;
            }
            i4 |= i15;
        } else {
            jq1Var2 = jq1Var;
        }
        i5 = i4 | 196608;
        if ((1572864 & i2) == 0) {
            if ((i3 & 64) == 0) {
                ll1VarC = ll1Var;
                if (uu5Var.g(ll1VarC)) {
                }
                i5 |= i16;
            } else {
                ll1VarC = ll1Var;
            }
            i5 |= i16;
        } else {
            ll1VarC = ll1Var;
        }
        i6 = i3 & 128;
        if (i6 != 0) {
            if ((12582912 & i2) == 0) {
                s1bVar2 = s1bVar;
                if (uu5Var.g(s1bVar2)) {
                    i7 = 8388608;
                } else {
                    i7 = 4194304;
                }
                i5 |= i7;
            }
            i8 = i3 & 256;
            if (i8 != 0) {
                if ((100663296 & i2) == 0) {
                    c3aVar2 = c3aVar;
                    if (uu5Var.g(c3aVar2)) {
                        i9 = 67108864;
                    } else {
                        i9 = 33554432;
                    }
                    i5 |= i9;
                }
                if ((i2 & 805306368) == 0) {
                    if (uu5Var.i(cz2Var)) {
                        i11 = 536870912;
                    } else {
                        i11 = 268435456;
                    }
                    i5 |= i11;
                }
                if ((i5 & 306783379) != 306783378) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (uu5Var.Y(i5 & 1, z3)) {
                    uu5Var.d0();
                    if ((i2 & 1) != 0) {
                        if (i12 != 0) {
                            sr9Var3 = pr9.q;
                        } else {
                            sr9Var3 = sr9Var;
                        }
                        if (i13 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar115 = qr1.a;
                            fjeVarB = kje.b(6, uu5Var);
                            i5 &= -7169;
                        } else {
                            fjeVarB = fjeVar2;
                        }
                        if ((i3 & 16) != 0) {
                            s1b s1bVar116 = qr1.a;
                            jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                            i5 &= -57345;
                        } else {
                            jq1VarG = jq1Var2;
                        }
                        if ((i3 & 64) != 0) {
                            s1b s1bVar117 = qr1.a;
                            if (z2) {
                                uu5Var.i0(-112362814);
                                jC = dn2.e(24, uu5Var);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-112275208);
                                jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                                uu5Var.r(false);
                            }
                            i5 &= -3670017;
                            ll1VarC = h8e.c(1.0f, jC);
                        }
                        if (i6 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i8 != 0) {
                            int i1111 = i5;
                            sr9Var4 = sr9Var3;
                            i10 = i1111;
                            fjeVar4 = fjeVarB;
                            jq1Var4 = jq1VarG;
                            ll1Var2 = ll1VarC;
                            s1bVar3 = s1bVar2;
                            c3aVar3 = null;
                            z5 = z2;
                        } else {
                            int i1112 = i5;
                            sr9Var4 = sr9Var3;
                            i10 = i1112;
                            fjeVar4 = fjeVarB;
                            z5 = z2;
                            jq1Var4 = jq1VarG;
                            ll1Var2 = ll1VarC;
                            s1bVar3 = s1bVar2;
                            c3aVar3 = c3aVar2;
                        }
                    } else {
                        if (i12 != 0) {
                            sr9Var3 = pr9.q;
                        } else {
                            sr9Var3 = sr9Var;
                        }
                        if (i13 != 0) {
                            z2 = true;
                        }
                        if ((i3 & 8) != 0) {
                            s1b s1bVar118 = qr1.a;
                            fjeVarB = kje.b(6, uu5Var);
                            i5 &= -7169;
                        } else {
                            fjeVarB = fjeVar2;
                        }
                        if ((i3 & 16) != 0) {
                            s1b s1bVar119 = qr1.a;
                            jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                            i5 &= -57345;
                        } else {
                            jq1VarG = jq1Var2;
                        }
                        if ((i3 & 64) != 0) {
                            s1b s1bVar1110 = qr1.a;
                            if (z2) {
                                uu5Var.i0(-112362814);
                                jC = dn2.e(24, uu5Var);
                                uu5Var.r(false);
                            } else {
                                uu5Var.i0(-112275208);
                                jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                                uu5Var.r(false);
                            }
                            i5 &= -3670017;
                            ll1VarC = h8e.c(1.0f, jC);
                        }
                        if (i6 != 0) {
                            s1bVar2 = qr1.a;
                        }
                        if (i8 != 0) {
                            int i1113 = i5;
                            sr9Var4 = sr9Var3;
                            i10 = i1113;
                            fjeVar4 = fjeVarB;
                            jq1Var4 = jq1VarG;
                            ll1Var2 = ll1VarC;
                            s1bVar3 = s1bVar2;
                            c3aVar3 = null;
                            z5 = z2;
                        } else {
                            int i1114 = i5;
                            sr9Var4 = sr9Var3;
                            i10 = i1114;
                            fjeVar4 = fjeVarB;
                            z5 = z2;
                            jq1Var4 = jq1VarG;
                            ll1Var2 = ll1VarC;
                            s1bVar3 = s1bVar2;
                            c3aVar3 = c3aVar2;
                        }
                    }
                    uu5Var.s();
                    j(et5Var, sr9Var4, z5, fjeVar4, jq1Var4, null, ll1Var2, s1bVar3, c3aVar3, cz2Var, uu5Var, i10 & 2147483646, 0);
                    jq1Var3 = jq1Var4;
                    fjeVar3 = fjeVar4;
                    z4 = z5;
                    sr9Var2 = sr9Var4;
                } else {
                    uu5Var.b0();
                    sr9Var2 = sr9Var;
                    z4 = z2;
                    fjeVar3 = fjeVar2;
                    jq1Var3 = jq1Var2;
                    ll1Var2 = ll1VarC;
                    s1bVar3 = s1bVar2;
                    c3aVar3 = c3aVar2;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new q20(et5Var, sr9Var2, z4, fjeVar3, jq1Var3, ll1Var2, s1bVar3, c3aVar3, cz2Var, i2, i3);
                }
            }
            i5 |= 100663296;
            c3aVar2 = c3aVar;
            if ((i2 & 805306368) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i11 = 536870912;
                } else {
                    i11 = 268435456;
                }
                i5 |= i11;
            }
            if ((i5 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i5 & 1, z3)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        sr9Var3 = pr9.q;
                    } else {
                        sr9Var3 = sr9Var;
                    }
                    if (i13 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        s1b s1bVar1111 = qr1.a;
                        fjeVarB = kje.b(6, uu5Var);
                        i5 &= -7169;
                    } else {
                        fjeVarB = fjeVar2;
                    }
                    if ((i3 & 16) != 0) {
                        s1b s1bVar1112 = qr1.a;
                        jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                        i5 &= -57345;
                    } else {
                        jq1VarG = jq1Var2;
                    }
                    if ((i3 & 64) != 0) {
                        s1b s1bVar1113 = qr1.a;
                        if (z2) {
                            uu5Var.i0(-112362814);
                            jC = dn2.e(24, uu5Var);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-112275208);
                            jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                            uu5Var.r(false);
                        }
                        i5 &= -3670017;
                        ll1VarC = h8e.c(1.0f, jC);
                    }
                    if (i6 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    if (i8 != 0) {
                        int i1115 = i5;
                        sr9Var4 = sr9Var3;
                        i10 = i1115;
                        fjeVar4 = fjeVarB;
                        jq1Var4 = jq1VarG;
                        ll1Var2 = ll1VarC;
                        s1bVar3 = s1bVar2;
                        c3aVar3 = null;
                        z5 = z2;
                    } else {
                        int i1116 = i5;
                        sr9Var4 = sr9Var3;
                        i10 = i1116;
                        fjeVar4 = fjeVarB;
                        z5 = z2;
                        jq1Var4 = jq1VarG;
                        ll1Var2 = ll1VarC;
                        s1bVar3 = s1bVar2;
                        c3aVar3 = c3aVar2;
                    }
                } else {
                    if (i12 != 0) {
                        sr9Var3 = pr9.q;
                    } else {
                        sr9Var3 = sr9Var;
                    }
                    if (i13 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        s1b s1bVar1114 = qr1.a;
                        fjeVarB = kje.b(6, uu5Var);
                        i5 &= -7169;
                    } else {
                        fjeVarB = fjeVar2;
                    }
                    if ((i3 & 16) != 0) {
                        s1b s1bVar1115 = qr1.a;
                        jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                        i5 &= -57345;
                    } else {
                        jq1VarG = jq1Var2;
                    }
                    if ((i3 & 64) != 0) {
                        s1b s1bVar1116 = qr1.a;
                        if (z2) {
                            uu5Var.i0(-112362814);
                            jC = dn2.e(24, uu5Var);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-112275208);
                            jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                            uu5Var.r(false);
                        }
                        i5 &= -3670017;
                        ll1VarC = h8e.c(1.0f, jC);
                    }
                    if (i6 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    if (i8 != 0) {
                        int i1117 = i5;
                        sr9Var4 = sr9Var3;
                        i10 = i1117;
                        fjeVar4 = fjeVarB;
                        jq1Var4 = jq1VarG;
                        ll1Var2 = ll1VarC;
                        s1bVar3 = s1bVar2;
                        c3aVar3 = null;
                        z5 = z2;
                    } else {
                        int i1118 = i5;
                        sr9Var4 = sr9Var3;
                        i10 = i1118;
                        fjeVar4 = fjeVarB;
                        z5 = z2;
                        jq1Var4 = jq1VarG;
                        ll1Var2 = ll1VarC;
                        s1bVar3 = s1bVar2;
                        c3aVar3 = c3aVar2;
                    }
                }
                uu5Var.s();
                j(et5Var, sr9Var4, z5, fjeVar4, jq1Var4, null, ll1Var2, s1bVar3, c3aVar3, cz2Var, uu5Var, i10 & 2147483646, 0);
                jq1Var3 = jq1Var4;
                fjeVar3 = fjeVar4;
                z4 = z5;
                sr9Var2 = sr9Var4;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                z4 = z2;
                fjeVar3 = fjeVar2;
                jq1Var3 = jq1Var2;
                ll1Var2 = ll1VarC;
                s1bVar3 = s1bVar2;
                c3aVar3 = c3aVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new q20(et5Var, sr9Var2, z4, fjeVar3, jq1Var3, ll1Var2, s1bVar3, c3aVar3, cz2Var, i2, i3);
            }
        }
        i5 |= 12582912;
        s1bVar2 = s1bVar;
        i8 = i3 & 256;
        if (i8 != 0) {
            if ((100663296 & i2) == 0) {
                c3aVar2 = c3aVar;
                if (uu5Var.g(c3aVar2)) {
                    i9 = 67108864;
                } else {
                    i9 = 33554432;
                }
                i5 |= i9;
            }
            if ((i2 & 805306368) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i11 = 536870912;
                } else {
                    i11 = 268435456;
                }
                i5 |= i11;
            }
            if ((i5 & 306783379) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i5 & 1, z3)) {
                uu5Var.d0();
                if ((i2 & 1) != 0) {
                    if (i12 != 0) {
                        sr9Var3 = pr9.q;
                    } else {
                        sr9Var3 = sr9Var;
                    }
                    if (i13 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        s1b s1bVar1117 = qr1.a;
                        fjeVarB = kje.b(6, uu5Var);
                        i5 &= -7169;
                    } else {
                        fjeVarB = fjeVar2;
                    }
                    if ((i3 & 16) != 0) {
                        s1b s1bVar1118 = qr1.a;
                        jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                        i5 &= -57345;
                    } else {
                        jq1VarG = jq1Var2;
                    }
                    if ((i3 & 64) != 0) {
                        s1b s1bVar1119 = qr1.a;
                        if (z2) {
                            uu5Var.i0(-112362814);
                            jC = dn2.e(24, uu5Var);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-112275208);
                            jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                            uu5Var.r(false);
                        }
                        i5 &= -3670017;
                        ll1VarC = h8e.c(1.0f, jC);
                    }
                    if (i6 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    if (i8 != 0) {
                        int i1119 = i5;
                        sr9Var4 = sr9Var3;
                        i10 = i1119;
                        fjeVar4 = fjeVarB;
                        jq1Var4 = jq1VarG;
                        ll1Var2 = ll1VarC;
                        s1bVar3 = s1bVar2;
                        c3aVar3 = null;
                        z5 = z2;
                    } else {
                        int i11110 = i5;
                        sr9Var4 = sr9Var3;
                        i10 = i11110;
                        fjeVar4 = fjeVarB;
                        z5 = z2;
                        jq1Var4 = jq1VarG;
                        ll1Var2 = ll1VarC;
                        s1bVar3 = s1bVar2;
                        c3aVar3 = c3aVar2;
                    }
                } else {
                    if (i12 != 0) {
                        sr9Var3 = pr9.q;
                    } else {
                        sr9Var3 = sr9Var;
                    }
                    if (i13 != 0) {
                        z2 = true;
                    }
                    if ((i3 & 8) != 0) {
                        s1b s1bVar11110 = qr1.a;
                        fjeVarB = kje.b(6, uu5Var);
                        i5 &= -7169;
                    } else {
                        fjeVarB = fjeVar2;
                    }
                    if ((i3 & 16) != 0) {
                        s1b s1bVar11111 = qr1.a;
                        jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                        i5 &= -57345;
                    } else {
                        jq1VarG = jq1Var2;
                    }
                    if ((i3 & 64) != 0) {
                        s1b s1bVar11112 = qr1.a;
                        if (z2) {
                            uu5Var.i0(-112362814);
                            jC = dn2.e(24, uu5Var);
                            uu5Var.r(false);
                        } else {
                            uu5Var.i0(-112275208);
                            jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                            uu5Var.r(false);
                        }
                        i5 &= -3670017;
                        ll1VarC = h8e.c(1.0f, jC);
                    }
                    if (i6 != 0) {
                        s1bVar2 = qr1.a;
                    }
                    if (i8 != 0) {
                        int i11111 = i5;
                        sr9Var4 = sr9Var3;
                        i10 = i11111;
                        fjeVar4 = fjeVarB;
                        jq1Var4 = jq1VarG;
                        ll1Var2 = ll1VarC;
                        s1bVar3 = s1bVar2;
                        c3aVar3 = null;
                        z5 = z2;
                    } else {
                        int i11112 = i5;
                        sr9Var4 = sr9Var3;
                        i10 = i11112;
                        fjeVar4 = fjeVarB;
                        z5 = z2;
                        jq1Var4 = jq1VarG;
                        ll1Var2 = ll1VarC;
                        s1bVar3 = s1bVar2;
                        c3aVar3 = c3aVar2;
                    }
                }
                uu5Var.s();
                j(et5Var, sr9Var4, z5, fjeVar4, jq1Var4, null, ll1Var2, s1bVar3, c3aVar3, cz2Var, uu5Var, i10 & 2147483646, 0);
                jq1Var3 = jq1Var4;
                fjeVar3 = fjeVar4;
                z4 = z5;
                sr9Var2 = sr9Var4;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                z4 = z2;
                fjeVar3 = fjeVar2;
                jq1Var3 = jq1Var2;
                ll1Var2 = ll1VarC;
                s1bVar3 = s1bVar2;
                c3aVar3 = c3aVar2;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new q20(et5Var, sr9Var2, z4, fjeVar3, jq1Var3, ll1Var2, s1bVar3, c3aVar3, cz2Var, i2, i3);
            }
        }
        i5 |= 100663296;
        c3aVar2 = c3aVar;
        if ((i2 & 805306368) == 0) {
            if (uu5Var.i(cz2Var)) {
                i11 = 536870912;
            } else {
                i11 = 268435456;
            }
            i5 |= i11;
        }
        if ((i5 & 306783379) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i5 & 1, z3)) {
            uu5Var.d0();
            if ((i2 & 1) != 0) {
                if (i12 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var;
                }
                if (i13 != 0) {
                    z2 = true;
                }
                if ((i3 & 8) != 0) {
                    s1b s1bVar11113 = qr1.a;
                    fjeVarB = kje.b(6, uu5Var);
                    i5 &= -7169;
                } else {
                    fjeVarB = fjeVar2;
                }
                if ((i3 & 16) != 0) {
                    s1b s1bVar11114 = qr1.a;
                    jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                    i5 &= -57345;
                } else {
                    jq1VarG = jq1Var2;
                }
                if ((i3 & 64) != 0) {
                    s1b s1bVar11115 = qr1.a;
                    if (z2) {
                        uu5Var.i0(-112362814);
                        jC = dn2.e(24, uu5Var);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-112275208);
                        jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                        uu5Var.r(false);
                    }
                    i5 &= -3670017;
                    ll1VarC = h8e.c(1.0f, jC);
                }
                if (i6 != 0) {
                    s1bVar2 = qr1.a;
                }
                if (i8 != 0) {
                    int i11113 = i5;
                    sr9Var4 = sr9Var3;
                    i10 = i11113;
                    fjeVar4 = fjeVarB;
                    jq1Var4 = jq1VarG;
                    ll1Var2 = ll1VarC;
                    s1bVar3 = s1bVar2;
                    c3aVar3 = null;
                    z5 = z2;
                } else {
                    int i11114 = i5;
                    sr9Var4 = sr9Var3;
                    i10 = i11114;
                    fjeVar4 = fjeVarB;
                    z5 = z2;
                    jq1Var4 = jq1VarG;
                    ll1Var2 = ll1VarC;
                    s1bVar3 = s1bVar2;
                    c3aVar3 = c3aVar2;
                }
            } else {
                if (i12 != 0) {
                    sr9Var3 = pr9.q;
                } else {
                    sr9Var3 = sr9Var;
                }
                if (i13 != 0) {
                    z2 = true;
                }
                if ((i3 & 8) != 0) {
                    s1b s1bVar11116 = qr1.a;
                    fjeVarB = kje.b(6, uu5Var);
                    i5 &= -7169;
                } else {
                    fjeVarB = fjeVar2;
                }
                if ((i3 & 16) != 0) {
                    s1b s1bVar11117 = qr1.a;
                    jq1VarG = qr1.g(((pl8) uu5Var.k(sl8.a)).a);
                    i5 &= -57345;
                } else {
                    jq1VarG = jq1Var2;
                }
                if ((i3 & 64) != 0) {
                    s1b s1bVar11118 = qr1.a;
                    if (z2) {
                        uu5Var.i0(-112362814);
                        jC = dn2.e(24, uu5Var);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-112275208);
                        jC = wl2.c(0.1f, dn2.e(24, uu5Var));
                        uu5Var.r(false);
                    }
                    i5 &= -3670017;
                    ll1VarC = h8e.c(1.0f, jC);
                }
                if (i6 != 0) {
                    s1bVar2 = qr1.a;
                }
                if (i8 != 0) {
                    int i11115 = i5;
                    sr9Var4 = sr9Var3;
                    i10 = i11115;
                    fjeVar4 = fjeVarB;
                    jq1Var4 = jq1VarG;
                    ll1Var2 = ll1VarC;
                    s1bVar3 = s1bVar2;
                    c3aVar3 = null;
                    z5 = z2;
                } else {
                    int i11116 = i5;
                    sr9Var4 = sr9Var3;
                    i10 = i11116;
                    fjeVar4 = fjeVarB;
                    z5 = z2;
                    jq1Var4 = jq1VarG;
                    ll1Var2 = ll1VarC;
                    s1bVar3 = s1bVar2;
                    c3aVar3 = c3aVar2;
                }
            }
            uu5Var.s();
            j(et5Var, sr9Var4, z5, fjeVar4, jq1Var4, null, ll1Var2, s1bVar3, c3aVar3, cz2Var, uu5Var, i10 & 2147483646, 0);
            jq1Var3 = jq1Var4;
            fjeVar3 = fjeVar4;
            z4 = z5;
            sr9Var2 = sr9Var4;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            z4 = z2;
            fjeVar3 = fjeVar2;
            jq1Var3 = jq1Var2;
            ll1Var2 = ll1VarC;
            s1bVar3 = s1bVar2;
            c3aVar3 = c3aVar2;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new q20(et5Var, sr9Var2, z4, fjeVar3, jq1Var3, ll1Var2, s1bVar3, c3aVar3, cz2Var, i2, i3);
        }
    }

    public static final void v(List list, sr9 sr9Var, uu5 uu5Var, int i2) {
        dl6 dl6Var = qt.e;
        uu5Var.k0(-2016668132);
        int i3 = (uu5Var.g(list) ? 4 : 2) | i2 | (uu5Var.g(sr9Var) ? 32 : 16);
        boolean z = true;
        byte b2 = 0;
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            sr9 sr9VarW = v76.w(b3.h(12.0f, 12.0f, 12.0f, 12.0f, ttf.f(sr9Var, 1.0f)), wl2.c(0.3f, ((pl8) uu5Var.k(sl8.a)).a.r), dl6Var);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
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
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            Iterator itP = b3.p(uu5Var, sr9VarF0, akd.w, -1068775608, list);
            int i4 = 0;
            while (itP.hasNext()) {
                Object next = itP.next();
                int i5 = i4 + 1;
                if (i4 < 0) {
                    bn1.b0();
                    throw null;
                }
                yd ydVar = (yd) next;
                int i6 = i4;
                boolean z2 = z;
                b(ydVar.b, ydVar.c, ydVar.d, ydVar.g, ydVar.i, ydVar.j, uu5Var, 0);
                if (i6 < list.size() - 1) {
                    uu5Var.i0(1561388595);
                    tn1.a(0, uu5Var, v76.w(ttf.h(leg.H0(ttf.f(pr9.q, 1.0f), 16.0f, 0.0f, 2), 0.5f), wl2.c(0.08f, ((pl8) uu5Var.k(sl8.a)).a.q), dl6Var));
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(1561710530);
                    uu5Var.r(false);
                }
                i4 = i5;
                z = z2;
            }
            uu5Var.r(false);
            uu5Var.r(z);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new td(list, sr9Var, i2, b2);
        }
    }

    public static final void w(cz2 cz2Var, uu5 uu5Var, int i2) {
        uu5Var.k0(1063889081);
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            sr9 sr9VarI0 = leg.I0(12.0f, 8.0f, 4.0f, 8.0f, v76.w(ttf.f(pr9.q, 1.0f), ((pl8) uu5Var.k(sl8.a)).a.F, new z3g(12.0f, 12.0f, 12.0f, 12.0f)));
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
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
            cz2Var.g(aid.a, uu5Var, 54);
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new gm(cz2Var, i2, (byte) 6);
        }
    }

    public static final void x(long j2, uu5 uu5Var, int i2) {
        long j3 = j2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(2026679705);
        int i3 = i2 | (uu5Var2.f(j3) ? 4 : 2);
        if (uu5Var2.Y(i3 & 1, (i3 & 3) != 2)) {
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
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
            r4h.b(ual.d0(R.string.backend_sign_in, uu5Var2), null, j3, null, qt.D(13), null, po5.z, 0L, null, null, 0L, 0, false, 0, 0, null, null, uu5Var, ((i3 << 6) & 896) | 1597440, 0, 262058);
            uu5Var2 = uu5Var;
            rs6.a(cs4.K(), null, ttf.p(pr9Var, 18.0f), j2, uu5Var2, ((i3 << 9) & 7168) | 432, 0);
            j3 = j2;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new e11(j3, i2, (byte) 0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0109  */
    /* JADX WARN: Code duplicated, block: B:103:0x010e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0118  */
    /* JADX WARN: Code duplicated, block: B:107:0x011d  */
    /* JADX WARN: Code duplicated, block: B:108:0x012f  */
    /* JADX WARN: Code duplicated, block: B:111:0x014f  */
    /* JADX WARN: Code duplicated, block: B:114:0x015b  */
    /* JADX WARN: Code duplicated, block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0050  */
    /* JADX WARN: Code duplicated, block: B:35:0x0054  */
    /* JADX WARN: Code duplicated, block: B:37:0x005c  */
    /* JADX WARN: Code duplicated, block: B:38:0x005f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0065  */
    /* JADX WARN: Code duplicated, block: B:44:0x006b  */
    /* JADX WARN: Code duplicated, block: B:46:0x006f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0077  */
    /* JADX WARN: Code duplicated, block: B:49:0x007a  */
    /* JADX WARN: Code duplicated, block: B:52:0x0080  */
    /* JADX WARN: Code duplicated, block: B:55:0x0089  */
    /* JADX WARN: Code duplicated, block: B:56:0x008b  */
    /* JADX WARN: Code duplicated, block: B:58:0x008f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0095  */
    /* JADX WARN: Code duplicated, block: B:61:0x0098  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:66:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:68:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:71:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:78:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:82:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:83:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:86:0x00de  */
    /* JADX WARN: Code duplicated, block: B:97:0x0103 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0105  */
    public static final void y(et5 et5Var, sr9 sr9Var, boolean z, fje fjeVar, jq1 jq1Var, s1b s1bVar, vt5 vt5Var, uu5 uu5Var, int i2, int i3) {
        int i4;
        boolean z2;
        fje fjeVar2;
        jq1 jq1Var2;
        int i5;
        int i6;
        int i7;
        boolean z3;
        sr9 sr9Var2;
        s1b s1bVar2;
        f0d f0dVarW;
        fje fjeVarB;
        jq1 jq1VarH;
        jq1 jq1Var3;
        s1b s1bVar3;
        boolean z4;
        fje fjeVar3;
        sr9 sr9Var3;
        int i8;
        uu5Var.k0(-1061374109);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var.i(et5Var) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i9 = i3 & 2;
        if (i9 != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= uu5Var.g(sr9Var) ? 32 : 16;
        }
        int i10 = i3 & 4;
        if (i10 == 0) {
            if ((i2 & 384) == 0) {
                z2 = z;
                i4 |= uu5Var.h(z2) ? 256 : 128;
            }
            if ((i2 & 3072) == 0) {
                if ((i3 & 8) == 0) {
                    fjeVar2 = fjeVar;
                    int i11 = uu5Var.g(fjeVar2) ? 2048 : 1024;
                    i4 |= i11;
                } else {
                    fjeVar2 = fjeVar;
                }
                i4 |= i11;
            } else {
                fjeVar2 = fjeVar;
            }
            if ((i2 & 24576) == 0) {
                if ((i3 & 16) == 0) {
                    jq1Var2 = jq1Var;
                    int i12 = uu5Var.g(jq1Var2) ? 16384 : 8192;
                    i4 |= i12;
                } else {
                    jq1Var2 = jq1Var;
                }
                i4 |= i12;
            } else {
                jq1Var2 = jq1Var;
            }
            if ((i3 & 32) != 0) {
                i4 |= 196608;
            } else if ((i2 & 196608) == 0) {
                if (uu5Var.g(null)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i4 |= i5;
            }
            if ((i3 & 64) != 0) {
                i4 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (uu5Var.g(null)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i4 |= i6;
            }
            i7 = i4 | 113246208;
            if ((805306368 & i2) == 0) {
                if (uu5Var.i(vt5Var)) {
                    i8 = 536870912;
                } else {
                    i8 = 268435456;
                }
                i7 |= i8;
            }
            if ((306783379 & i7) != 306783378) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (uu5Var.Y(i7 & 1, z3)) {
                uu5Var.d0();
                if ((i2 & 1) != 0 || uu5Var.D()) {
                    if (i9 != 0) {
                        sr9Var = pr9.q;
                    }
                    boolean z5 = i10 == 0 ? z2 : true;
                    if ((i3 & 8) != 0) {
                        s1b s1bVar4 = qr1.a;
                        fjeVarB = kje.b(6, uu5Var);
                        i7 &= -7169;
                    } else {
                        fjeVarB = fjeVar2;
                    }
                    if ((i3 & 16) != 0) {
                        s1b s1bVar5 = qr1.a;
                        jq1VarH = qr1.h(((pl8) uu5Var.k(sl8.a)).a);
                        i7 &= -57345;
                    } else {
                        jq1VarH = jq1Var2;
                    }
                    jq1Var3 = jq1VarH;
                    s1bVar3 = qr1.c;
                    z4 = z5;
                    fjeVar3 = fjeVarB;
                    sr9Var3 = sr9Var;
                } else {
                    uu5Var.b0();
                    if ((i3 & 8) != 0) {
                        i7 &= -7169;
                    }
                    if ((i3 & 16) != 0) {
                        i7 &= -57345;
                    }
                    sr9Var3 = sr9Var;
                    s1bVar3 = s1bVar;
                    z4 = z2;
                    fjeVar3 = fjeVar2;
                    jq1Var3 = jq1Var2;
                }
                uu5Var.s();
                j(et5Var, sr9Var3, z4, fjeVar3, jq1Var3, null, null, s1bVar3, null, vt5Var, uu5Var, i7 & 2147483646, 0);
                jq1Var2 = jq1Var3;
                s1bVar2 = s1bVar3;
                fjeVar2 = fjeVar3;
                z2 = z4;
                sr9Var2 = sr9Var3;
            } else {
                uu5Var.b0();
                sr9Var2 = sr9Var;
                s1bVar2 = s1bVar;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new wr1(et5Var, sr9Var2, z2, fjeVar2, jq1Var2, s1bVar2, vt5Var, i2, i3);
            }
        }
        i4 |= 384;
        z2 = z;
        if ((i2 & 3072) == 0) {
            if ((i3 & 8) == 0) {
                fjeVar2 = fjeVar;
                if (uu5Var.g(fjeVar2)) {
                }
                i4 |= i11;
            } else {
                fjeVar2 = fjeVar;
            }
            i4 |= i11;
        } else {
            fjeVar2 = fjeVar;
        }
        if ((i2 & 24576) == 0) {
            if ((i3 & 16) == 0) {
                jq1Var2 = jq1Var;
                if (uu5Var.g(jq1Var2)) {
                }
                i4 |= i12;
            } else {
                jq1Var2 = jq1Var;
            }
            i4 |= i12;
        } else {
            jq1Var2 = jq1Var;
        }
        if ((i3 & 32) != 0) {
            i4 |= 196608;
        } else if ((i2 & 196608) == 0) {
            if (uu5Var.g(null)) {
                i5 = 131072;
            } else {
                i5 = 65536;
            }
            i4 |= i5;
        }
        if ((i3 & 64) != 0) {
            i4 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (uu5Var.g(null)) {
                i6 = 1048576;
            } else {
                i6 = 524288;
            }
            i4 |= i6;
        }
        i7 = i4 | 113246208;
        if ((805306368 & i2) == 0) {
            if (uu5Var.i(vt5Var)) {
                i8 = 536870912;
            } else {
                i8 = 268435456;
            }
            i7 |= i8;
        }
        if ((306783379 & i7) != 306783378) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (uu5Var.Y(i7 & 1, z3)) {
            uu5Var.d0();
            if ((i2 & 1) != 0) {
                if (i9 != 0) {
                    sr9Var = pr9.q;
                }
                if (i10 == 0) {
                }
                if ((i3 & 8) != 0) {
                    s1b s1bVar6 = qr1.a;
                    fjeVarB = kje.b(6, uu5Var);
                    i7 &= -7169;
                } else {
                    fjeVarB = fjeVar2;
                }
                if ((i3 & 16) != 0) {
                    s1b s1bVar7 = qr1.a;
                    jq1VarH = qr1.h(((pl8) uu5Var.k(sl8.a)).a);
                    i7 &= -57345;
                } else {
                    jq1VarH = jq1Var2;
                }
                jq1Var3 = jq1VarH;
                s1bVar3 = qr1.c;
                z4 = z5;
                fjeVar3 = fjeVarB;
                sr9Var3 = sr9Var;
            } else {
                if (i9 != 0) {
                    sr9Var = pr9.q;
                }
                if (i10 == 0) {
                }
                if ((i3 & 8) != 0) {
                    s1b s1bVar8 = qr1.a;
                    fjeVarB = kje.b(6, uu5Var);
                    i7 &= -7169;
                } else {
                    fjeVarB = fjeVar2;
                }
                if ((i3 & 16) != 0) {
                    s1b s1bVar9 = qr1.a;
                    jq1VarH = qr1.h(((pl8) uu5Var.k(sl8.a)).a);
                    i7 &= -57345;
                } else {
                    jq1VarH = jq1Var2;
                }
                jq1Var3 = jq1VarH;
                s1bVar3 = qr1.c;
                z4 = z5;
                fjeVar3 = fjeVarB;
                sr9Var3 = sr9Var;
            }
            uu5Var.s();
            j(et5Var, sr9Var3, z4, fjeVar3, jq1Var3, null, null, s1bVar3, null, vt5Var, uu5Var, i7 & 2147483646, 0);
            jq1Var2 = jq1Var3;
            s1bVar2 = s1bVar3;
            fjeVar2 = fjeVar3;
            z2 = z4;
            sr9Var2 = sr9Var3;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            s1bVar2 = s1bVar;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new wr1(et5Var, sr9Var2, z2, fjeVar2, jq1Var2, s1bVar2, vt5Var, i2, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:69:0x00be  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:75:0x0194  */
    /* JADX WARN: Code duplicated, block: B:78:0x019e  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public static final void z(String str, x5 x5Var, String str2, boolean z, final boolean z2, sr9 sr9Var, String str3, uu5 uu5Var, int i2, int i3) {
        int i4;
        Object obj;
        boolean z3;
        String str4;
        boolean z4;
        String str5;
        f0d f0dVarW;
        String str6;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        uu5Var2.k0(413780127);
        if ((i2 & 6) == 0) {
            i4 = (uu5Var2.g(str) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= (i2 & 64) == 0 ? uu5Var2.g(x5Var) : uu5Var2.i(x5Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            obj = str2;
            i4 |= uu5Var2.g(obj) ? 256 : 128;
        } else {
            obj = str2;
        }
        if ((i2 & 3072) == 0) {
            z3 = z;
            i4 |= uu5Var2.h(z3) ? 2048 : 1024;
        } else {
            z3 = z;
        }
        if ((i2 & 24576) == 0) {
            i4 |= uu5Var2.h(z2) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= uu5Var2.g(sr9Var) ? 131072 : 65536;
        }
        int i5 = i3 & 64;
        if (i5 == 0) {
            if ((1572864 & i2) == 0) {
                str4 = str3;
                i4 |= uu5Var2.g(str4) ? 1048576 : 524288;
            }
            if ((599187 & i4) != 599186) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var2.Y(i4 & 1, z4)) {
                if (i5 != 0) {
                    str6 = null;
                } else {
                    str6 = str4;
                }
                zk4 zk4Var = sl8.a;
                final long j2 = ((pl8) uu5Var2.k(zk4Var)).a.w;
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
                tl8.P(akd.y, uu5Var2, bo2VarA);
                tl8.P(akd.x, uu5Var2, scbVarM);
                tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                tl8.K(uu5Var2);
                tl8.P(akd.w, uu5Var2, sr9VarF0);
                r4h.c(T(str, x5Var, uu5Var2, i4 & 126), null, ((pl8) uu5Var2.k(zk4Var)).a.q, qt.C(15.5d), po5.A, 0L, null, 0L, 0, false, 2, 0, null, null, null, uu5Var, 1597440, 24576, 507818);
                final boolean z5 = z3;
                final String str7 = str6;
                uu5Var2 = uu5Var;
                v76.d(obj, null, ayc.o0(220, 0, null, 6), "tile-subline", ul8.N(1361850195, new vt5() { // from class: a11
                    @Override // defpackage.vt5
                    public final Object g(Object obj2, Object obj3, Object obj4) {
                        long j3;
                        String str8 = (String) obj2;
                        uu5 uu5Var3 = (uu5) obj3;
                        int iIntValue = ((Integer) obj4).intValue();
                        str8.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= uu5Var3.g(str8) ? 4 : 2;
                        }
                        if (uu5Var3.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                            z30 z30Var = new z30();
                            String str9 = str7;
                            int iU0 = str9 != null ? xcg.U0(str8, str9, 0, false, 6) : -1;
                            if (str9 == null || iU0 < 0) {
                                z30Var.d(str8);
                            } else {
                                z30Var.d(str8.substring(0, iU0));
                                int i6 = z30Var.i(new f2g(j2, 0L, po5.z, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65530));
                                try {
                                    z30Var.d(str9);
                                    z30Var.g(i6);
                                    z30Var.d(str8.substring(str9.length() + iU0));
                                } catch (Throwable th) {
                                    z30Var.g(i6);
                                    throw th;
                                }
                            }
                            b40 b40VarJ = z30Var.j();
                            boolean z6 = z5;
                            boolean z7 = z2;
                            if (z6) {
                                uu5Var3.i0(-1226963304);
                                j3 = ((pl8) uu5Var3.k(sl8.a)).a.w;
                                uu5Var3.r(false);
                            } else if (z7) {
                                uu5Var3.i0(-1226961158);
                                j3 = ((pl8) uu5Var3.k(sl8.a)).a.a;
                                uu5Var3.r(false);
                            } else {
                                uu5Var3.i0(-1226959165);
                                j3 = ((pl8) uu5Var3.k(sl8.a)).a.s;
                                uu5Var3.r(false);
                            }
                            r4h.c(b40VarJ, null, j3, qt.C(12.5d), (z6 || z7) ? po5.z : po5.x, 0L, null, qt.D(17), 2, false, 2, 0, null, null, null, uu5Var3, 24576, 25008, 501674);
                        } else {
                            uu5Var3.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var2, ((i4 >> 6) & 14) | 28032, 2);
                uu5Var2.r(true);
                str5 = str7;
            } else {
                uu5Var2.b0();
                str5 = str4;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                f0dVarW.d = new b11(str, x5Var, str2, z, z2, sr9Var, str5, i2, i3);
            }
        }
        i4 |= 1572864;
        str4 = str3;
        if ((599187 & i4) != 599186) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (uu5Var2.Y(i4 & 1, z4)) {
            if (i5 != 0) {
                str6 = null;
            } else {
                str6 = str4;
            }
            zk4 zk4Var2 = sl8.a;
            final long j3 = ((pl8) uu5Var2.k(zk4Var2)).a.w;
            bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
            tl8.P(akd.y, uu5Var2, bo2VarA2);
            tl8.P(akd.x, uu5Var2, scbVarM2);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode2));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF1);
            r4h.c(T(str, x5Var, uu5Var2, i4 & 126), null, ((pl8) uu5Var2.k(zk4Var2)).a.q, qt.C(15.5d), po5.A, 0L, null, 0L, 0, false, 2, 0, null, null, null, uu5Var, 1597440, 24576, 507818);
            final boolean z6 = z3;
            final String str8 = str6;
            uu5Var2 = uu5Var;
            v76.d(obj, null, ayc.o0(220, 0, null, 6), "tile-subline", ul8.N(1361850195, new vt5() { // from class: a11
                @Override // defpackage.vt5
                public final Object g(Object obj2, Object obj3, Object obj4) {
                    long j4;
                    String str9 = (String) obj2;
                    uu5 uu5Var3 = (uu5) obj3;
                    int iIntValue = ((Integer) obj4).intValue();
                    str9.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= uu5Var3.g(str9) ? 4 : 2;
                    }
                    if (uu5Var3.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                        z30 z30Var = new z30();
                        String str10 = str8;
                        int iU0 = str10 != null ? xcg.U0(str9, str10, 0, false, 6) : -1;
                        if (str10 == null || iU0 < 0) {
                            z30Var.d(str9);
                        } else {
                            z30Var.d(str9.substring(0, iU0));
                            int i6 = z30Var.i(new f2g(j3, 0L, po5.z, (fo5) null, (io5) null, (gn5) null, (String) null, 0L, (ge1) null, (f4h) null, (pd8) null, 0L, (j0h) null, (wie) null, 65530));
                            try {
                                z30Var.d(str10);
                                z30Var.g(i6);
                                z30Var.d(str9.substring(str10.length() + iU0));
                            } catch (Throwable th) {
                                z30Var.g(i6);
                                throw th;
                            }
                        }
                        b40 b40VarJ = z30Var.j();
                        boolean z7 = z6;
                        boolean z8 = z2;
                        if (z7) {
                            uu5Var3.i0(-1226963304);
                            j4 = ((pl8) uu5Var3.k(sl8.a)).a.w;
                            uu5Var3.r(false);
                        } else if (z8) {
                            uu5Var3.i0(-1226961158);
                            j4 = ((pl8) uu5Var3.k(sl8.a)).a.a;
                            uu5Var3.r(false);
                        } else {
                            uu5Var3.i0(-1226959165);
                            j4 = ((pl8) uu5Var3.k(sl8.a)).a.s;
                            uu5Var3.r(false);
                        }
                        r4h.c(b40VarJ, null, j4, qt.C(12.5d), (z7 || z8) ? po5.z : po5.x, 0L, null, qt.D(17), 2, false, 2, 0, null, null, null, uu5Var3, 24576, 25008, 501674);
                    } else {
                        uu5Var3.b0();
                    }
                    return woi.a;
                }
            }, uu5Var), uu5Var2, ((i4 >> 6) & 14) | 28032, 2);
            uu5Var2.r(true);
            str5 = str8;
        } else {
            uu5Var2.b0();
            str5 = str4;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new b11(str, x5Var, str2, z, z2, sr9Var, str5, i2, i3);
        }
    }
}
