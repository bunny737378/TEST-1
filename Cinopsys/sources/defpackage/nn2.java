package defpackage;

import android.content.Context;
import android.graphics.Color;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class nn2 {
    public static final ef8 a = new ef8("ColorUtils");
    public static final List b = bn1.O(new c56(0.0f, 0.5f), new c56(28.0f, 0.46f), new c56(-22.0f, 0.54f), new c56(14.0f, 0.44f), new c56(-34.0f, 0.52f), new c56(34.0f, 0.48f), new c56(-12.0f, 0.56f), new c56(20.0f, 0.42f));

    public static final k3b a(int i, long j) {
        float[] fArr = new float[3];
        int iY = rn3.Y(j);
        ln2.a(Color.red(iY), Color.green(iY), Color.blue(iY), fArr);
        float fT = fArr[1];
        if (fT >= 0.08f) {
            fT = zsk.t(fT, 0.4f, 0.62f);
        }
        List list = b;
        int size = list.size();
        int i2 = i % size;
        c56 c56Var = (c56) list.get(i2 + (size & (((i2 ^ size) & ((-i2) | i2)) >> 31)));
        float f = fArr[0];
        float f2 = c56Var.a;
        float f3 = c56Var.b;
        long jB = b(f + f2, fT, f3);
        float f4 = f3 + 0.12f;
        return new k3b(new wl2(jB), new wl2(b(fArr[0] + c56Var.a, fT * 0.85f, f4 <= 0.85f ? f4 : 0.85f)));
    }

    public static final long b(float f, float f2, float f3) {
        int iD;
        int iRound;
        int iD2 = 0;
        float[] fArr = {((f % 360.0f) + 360.0f) % 360.0f, zsk.t(f2, 0.0f, 1.0f), zsk.t(f3, 0.0f, 1.0f)};
        ThreadLocal threadLocal = ln2.a;
        float f4 = fArr[0];
        float f5 = fArr[1];
        float f6 = fArr[2];
        float fAbs = (1.0f - Math.abs((f6 * 2.0f) - 1.0f)) * f5;
        float f7 = f6 - (0.5f * fAbs);
        float fAbs2 = (1.0f - Math.abs(((f4 / 60.0f) % 2.0f) - 1.0f)) * fAbs;
        switch (((int) f4) / 60) {
            case 0:
                iD2 = lra.d(fAbs, f7, 255.0f);
                iD = lra.d(fAbs2, f7, 255.0f);
                iRound = Math.round(f7 * 255.0f);
                break;
            case 1:
                iD2 = lra.d(fAbs2, f7, 255.0f);
                iD = lra.d(fAbs, f7, 255.0f);
                iRound = Math.round(f7 * 255.0f);
                break;
            case 2:
                iD2 = Math.round(f7 * 255.0f);
                iD = lra.d(fAbs, f7, 255.0f);
                iRound = lra.d(fAbs2, f7, 255.0f);
                break;
            case 3:
                iD2 = Math.round(f7 * 255.0f);
                iD = lra.d(fAbs2, f7, 255.0f);
                iRound = lra.d(fAbs, f7, 255.0f);
                break;
            case 4:
                iD2 = lra.d(fAbs2, f7, 255.0f);
                iD = Math.round(f7 * 255.0f);
                iRound = lra.d(fAbs, f7, 255.0f);
                break;
            case 5:
            case 6:
                iD2 = lra.d(fAbs, f7, 255.0f);
                iD = Math.round(f7 * 255.0f);
                iRound = lra.d(fAbs2, f7, 255.0f);
                break;
            default:
                iD = 0;
                iRound = 0;
                break;
        }
        return ((long) Color.rgb(ln2.h(iD2), ln2.h(iD), ln2.h(iRound))) << 32;
    }

    public static final e4a c(String str, uu5 uu5Var) {
        Object haVar;
        String str2;
        Context context = (Context) uu5Var.k(st.b);
        Object objT = uu5Var.T();
        ja3 ja3Var = null;
        jy1 jy1Var = a13.a;
        if (objT == jy1Var) {
            objT = tl8.B(null);
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) objT;
        boolean zG = uu5Var.g(str) | uu5Var.i(context);
        Object objT2 = uu5Var.T();
        if (zG || objT2 == jy1Var) {
            str2 = str;
            haVar = new ha(str2, e4aVar, context, ja3Var, (byte) 5);
            uu5Var.t0(haVar);
        } else {
            haVar = objT2;
            str2 = str;
        }
        jn4.h((ut5) haVar, uu5Var, str2);
        return e4aVar;
    }

    public static final e4a d(int i, uu5 uu5Var, String str) {
        long j = ((pl8) uu5Var.k(sl8.a)).a.a;
        Context context = (Context) uu5Var.k(st.b);
        boolean zG = uu5Var.g(str) | uu5Var.e(i) | uu5Var.f(j);
        Object objT = uu5Var.T();
        Object obj = a13.a;
        if (zG || objT == obj) {
            objT = tl8.B(a(i, j));
            uu5Var.t0(objT);
        }
        e4a e4aVar = (e4a) objT;
        Integer numValueOf = Integer.valueOf(i);
        wl2 wl2Var = new wl2(j);
        boolean zG2 = uu5Var.g(str) | uu5Var.i(context) | uu5Var.g(e4aVar);
        Object objT2 = uu5Var.T();
        if (zG2 || objT2 == obj) {
            objT2 = new ka0(str, context, e4aVar, null);
            uu5Var.t0(objT2);
        }
        jn4.j(str, numValueOf, wl2Var, (ut5) objT2, uu5Var);
        return e4aVar;
    }

    public static final wl2 e(String str) {
        long j;
        ef8 ef8Var = a;
        str.getClass();
        try {
            String strF1 = xcg.f1(str, "#");
            int length = strF1.length();
            if (length == 6) {
                String strConcat = "FF".concat(strF1);
                jn4.y(16);
                j = Long.parseLong(strConcat, 16);
            } else {
                if (length != 8) {
                    return null;
                }
                jn4.y(16);
                j = Long.parseLong(strF1, 16);
            }
            return new wl2(j << 32);
        } catch (NumberFormatException e) {
            leg.X0(ef8Var.a, e, "Failed to parse color: ".concat(str), true);
            return null;
        } catch (IllegalArgumentException e2) {
            leg.X0(ef8Var.a, e2, "Invalid color value: ".concat(str), true);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [mp4] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    public static final k3b f(vth vthVar, long j) {
        ?? arrayList;
        List list;
        if (vthVar == null || (list = vthVar.a) == null) {
            arrayList = mp4.q;
        } else {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                wl2 wl2VarE = e((String) it.next());
                if (wl2VarE != null) {
                    arrayList.add(wl2VarE);
                }
            }
        }
        if (arrayList.size() >= 2) {
            return new k3b(arrayList.get(0), arrayList.get(1));
        }
        return arrayList.size() == 1 ? new k3b(arrayList.get(0), new wl2(wl2.c(0.6f, ((wl2) arrayList.get(0)).a))) : new k3b(new wl2(j), new wl2(wl2.c(0.8f, j)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [mp4] */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.ArrayList] */
    public static final k3b g(List list, long j, int i) {
        ?? arrayList;
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                wl2 wl2VarE = e((String) it.next());
                if (wl2VarE != null) {
                    arrayList.add(wl2VarE);
                }
            }
        } else {
            arrayList = mp4.q;
        }
        if (arrayList.size() >= 2) {
            return new k3b(arrayList.get(0), arrayList.get(1));
        }
        return arrayList.size() == 1 ? new k3b(arrayList.get(0), new wl2(wl2.c(0.6f, ((wl2) arrayList.get(0)).a))) : a(i, j);
    }
}
