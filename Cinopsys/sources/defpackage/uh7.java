package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.os.Trace;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import com.cinopsys.movieshows.R;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class uh7 {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;
    public static jw6 g;

    public static final void A(String str, et5 et5Var, uu5 uu5Var, int i) {
        uu5Var.k0(441405197);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            jhd jhdVar = khd.a;
            zk4 zk4Var = sl8.a;
            gjg.c(et5Var, null, false, jhdVar, wl2.c(0.6f, ((pl8) uu5Var.k(zk4Var)).a.r), ((pl8) uu5Var.k(zk4Var)).a.q, 0.0f, 0.0f, null, null, ul8.N(-833620264, new bda(str, (byte) 9), uu5Var), uu5Var, (i2 >> 3) & 14, 966);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new xz5(str, et5Var, i, (byte) 2);
        }
    }

    public static final void B(List list, uu5 uu5Var, int i) {
        List list2;
        uu5 uu5Var2;
        uu5 uu5Var3;
        uu5 uu5Var4 = uu5Var;
        uu5Var4.k0(-1221487660);
        int i2 = (uu5Var4.g(list) ? 4 : 2) | i;
        byte b2 = 3;
        if (uu5Var4.Y(i2 & 1, (i2 & 3) != 2)) {
            list.getClass();
            list2 = list;
            String strE0 = ual.e0(R.string.profile_streaming_services_desc, new Object[]{ql2.R0(list, ", ", null, null, new c7a((byte) 22), 30)}, uu5Var4);
            boolean zG = uu5Var4.g(strE0);
            Object objT = uu5Var4.T();
            if (zG || objT == a13.a) {
                objT = new bj9(strE0, b2);
                uu5Var4.t0(objT);
            }
            pr9 pr9Var = pr9.q;
            sr9 sr9VarA = a8e.a(pr9Var, (gt5) objT);
            wa9 wa9VarC = tn1.c(xe8.u, false);
            int iHashCode = Long.hashCode(uu5Var4.U);
            scb scbVarM = uu5Var4.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var4, sr9VarA);
            u03.d.getClass();
            uu5Var4.m0();
            boolean z = uu5Var4.T;
            za7 za7Var = ci7.l0;
            if (z) {
                uu5Var4.l(za7Var);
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
            sr9 sr9VarC0 = bf3.c0(pr9Var, bf3.a0(uu5Var4), false);
            xhd xhdVarA = uhd.a(new ee0(10.0f, true, new ds()), xe8.E, uu5Var4, 54);
            int iHashCode2 = Long.hashCode(uu5Var4.U);
            scb scbVarM2 = uu5Var4.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var4, sr9VarC0);
            uu5Var4.m0();
            if (uu5Var4.T) {
                uu5Var4.l(za7Var);
            } else {
                uu5Var4.w0();
            }
            tl8.P(e00Var, uu5Var4, xhdVarA);
            tl8.P(e00Var2, uu5Var4, scbVarM2);
            tb2.x(iHashCode2, uu5Var4, e00Var3, uu5Var4);
            Iterator itP = b3.p(uu5Var4, sr9VarF1, e00Var4, 750255305, list2);
            while (itP.hasNext()) {
                zyb zybVar = (zyb) itP.next();
                String str = zybVar.b;
                String str2 = zybVar.a;
                if (str != null) {
                    uu5Var4.i0(1313792361);
                    uu5Var3 = uu5Var;
                    qgl.a(zybVar.b, str2, dtk.g(ttf.p(pr9Var, 28.0f), khd.b(6.0f)), null, uu5Var3, 0, 2040);
                    uu5Var3.r(false);
                } else {
                    uu5Var3 = uu5Var4;
                    uu5Var3.i0(1314067424);
                    D(0, uu5Var3, str2);
                    uu5Var3.r(false);
                }
                uu5Var4 = uu5Var3;
            }
            uu5Var2 = uu5Var4;
            lra.x(uu5Var2, false, true, true);
        } else {
            list2 = list;
            uu5Var2 = uu5Var4;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new x77(list2, i, (byte) 3);
        }
    }

    public static final void C(et5 et5Var, sr9 sr9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        uu5Var.k0(-962821894);
        int i2 = (uu5Var.i(et5Var) ? 4 : 2) | i | (uu5Var.g(sr9Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean z = (i2 & 14) == 4;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (z || objT == obj) {
                objT = new qf(et5Var, (byte) 28);
                uu5Var.t0(objT);
            }
            gt5 gt5Var = (gt5) objT;
            uu5Var.i0(-485754360);
            egc egcVar = x13.e;
            Object obj2 = (w04) uu5Var.k(egcVar);
            boolean zG = uu5Var.g(obj2);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj) {
                objT2 = new tof(obj2, (byte) 10);
                uu5Var.t0(objT2);
            }
            gt5 gt5Var2 = (gt5) objT2;
            uu5Var.r(false);
            w04 w04Var = (w04) uu5Var.k(egcVar);
            Object[] objArr = new Object[0];
            pq6 pq6Var = new pq6(new r8g((byte) 6), new qxb(w04Var, gt5Var, gt5Var2), (byte) 29);
            boolean zE = uu5Var.e(2) | uu5Var.g(w04Var) | uu5Var.g(gt5Var) | uu5Var.g(gt5Var2);
            Object objT3 = uu5Var.T();
            if (zE || objT3 == obj) {
                objT3 = new etd(w04Var, gt5Var, gt5Var2);
                uu5Var.t0(objT3);
            }
            a7e.m0((xjg) bf3.Y(objArr, pq6Var, (et5) objT3, uu5Var, 0), sr9Var, false, false, false, null, ul8.N(1724997206, new i20(cz2Var, (byte) 6), uu5Var), uu5Var, 12586040 | ((i2 << 3) & 896));
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nd9(et5Var, sr9Var, cz2Var, i);
        }
    }

    public static final void D(int i, uu5 uu5Var, String str) {
        uu5Var.k0(1614513927);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            gjg.a(null, khd.a, ((pl8) uu5Var.k(sl8.a)).a.H, 0L, 0.0f, 0.0f, null, ul8.N(1362338380, new bda(str, (byte) 7), uu5Var), uu5Var, 12582912, 121);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new bda(str, i, (byte) 8);
        }
    }

    public static final int E(og8 og8Var, vm vmVar) {
        og8 og8VarG0 = og8Var.G0();
        if (og8VarG0 == null) {
            j17.c("Child of " + og8Var + " cannot be null when calculating alignment line");
        }
        if (og8Var.L0().c().containsKey(vmVar)) {
            Integer num = (Integer) og8Var.L0().c().get(vmVar);
            if (num != null) {
                return num.intValue();
            }
        } else {
            int iF0 = og8VarG0.f0(vmVar);
            if (iF0 != Integer.MIN_VALUE) {
                boolean z = og8Var.F;
                boolean z2 = og8Var.G;
                og8VarG0.F = true;
                og8Var.G = true;
                og8Var.Y0();
                og8VarG0.F = z;
                og8Var.G = z2;
                return iF0 + ((int) (vmVar instanceof yk6 ? og8VarG0.O0() & 4294967295L : og8VarG0.O0() >> 32));
            }
        }
        return Integer.MIN_VALUE;
    }

    public static final URL F(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("web_checkout_url");
        if (strOptString == null || strOptString.length() == 0) {
            strOptString = null;
        }
        if (strOptString != null) {
            try {
                return new URL(strOptString);
            } catch (MalformedURLException e2) {
                Log.e("[Purchases] - ERROR", "Error parsing web checkout URL: ".concat(strOptString), e2);
            }
        }
        return null;
    }

    public static final boolean G(JSONObject jSONObject) {
        return jSONObject.has("template_name") && jSONObject.has("asset_base_url") && jSONObject.has("components_config") && jSONObject.has("components_localizations") && jSONObject.has("default_locale");
    }

    public static final boolean H(Long l, long j) {
        return l != null && l.longValue() < j - 604800000;
    }

    public static final h1b I(String str) {
        h1b h1bVar;
        h1b[] h1bVarArrValues = h1b.values();
        int length = h1bVarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                h1bVar = null;
                break;
            }
            h1bVar = h1bVarArrValues[i];
            if (e77.i(h1bVar.a(), str)) {
                break;
            }
            i++;
        }
        if (h1bVar == null) {
            return edg.E0(str, "$rc_", false) ? h1b.UNKNOWN : h1b.CUSTOM;
        }
        return h1bVar;
    }

    public static final String J(String str) {
        Object acdVar;
        try {
            Locale localeBuild = new Locale.Builder().setRegion(str).build();
            hu huVar = hu.a;
            String displayCountry = localeBuild.getDisplayCountry(hu.b);
            boolean zX0 = xcg.X0(displayCountry);
            acdVar = displayCountry;
            if (zX0) {
                acdVar = str;
            }
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        Object obj = str;
        if (!(acdVar instanceof acd)) {
            obj = acdVar;
        }
        return (String) obj;
    }

    public static u78 K(Looper looper, String str, fjk fjkVar) {
        ual.q("Looper must not be null", looper);
        return new u78(looper, str, fjkVar);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0103  */
    public static final void L(ph4 ph4Var, List list, v2 v2Var, float f2) {
        float f3;
        Iterator it;
        char c2;
        long jFloatToRawIntBits;
        char c3 = ' ';
        float fIntBitsToFloat = Float.intBitsToFloat((int) (ph4Var.i() >> 32)) * f2;
        Iterator it2 = list.iterator();
        int i = 0;
        while (it2.hasNext()) {
            Object next = it2.next();
            int i2 = i + 1;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            wl9 wl9Var = (wl9) next;
            if (wl9Var.b < fIntBitsToFloat) {
                float fMin = Math.min(wl9Var.c, fIntBitsToFloat);
                long j = ((vl9) v2Var.get(wl9Var.a)).b;
                float f4 = wl9Var.b;
                boolean z = i == 0;
                boolean z2 = i == list.size() - 1;
                float f5 = fMin - f4;
                if (f5 > 0.0f) {
                    float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L));
                    if (z || z2) {
                        float f6 = fIntBitsToFloat2 / 2.0f;
                        c2 = c3;
                        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f6)) << c2) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
                    } else {
                        jFloatToRawIntBits = 0;
                        c2 = c3;
                    }
                    f3 = fIntBitsToFloat;
                    it = it2;
                    ph4.H(ph4Var, j, ((long) Float.floatToRawIntBits(f4)) << c2, (((long) Float.floatToRawIntBits(f5)) << c2) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), jFloatToRawIntBits, null, 0.0f, 240);
                    float fMin2 = Math.min(fIntBitsToFloat2 / 2.0f, f5);
                    if (z && !z2) {
                        ph4.H0(ph4Var, j, ((long) Float.floatToRawIntBits(fMin - fMin2)) << c2, (((long) Float.floatToRawIntBits(fMin2)) << c2) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), 0.0f, null, 0, 120);
                    }
                    if (z2 && !z) {
                        ph4.H0(ph4Var, j, ((long) Float.floatToRawIntBits(f4)) << c2, (((long) Float.floatToRawIntBits(fMin2)) << c2) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), 0.0f, null, 0, 120);
                    }
                } else {
                    f3 = fIntBitsToFloat;
                    it = it2;
                    c2 = c3;
                }
            } else {
                f3 = fIntBitsToFloat;
                it = it2;
                c2 = c3;
            }
            i = i2;
            c3 = c2;
            fIntBitsToFloat = f3;
            it2 = it;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:20:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:21:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:24:0x010e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:25:0x010f  */
    /* JADX WARN: Code duplicated, block: B:27:0x0115  */
    /* JADX WARN: Code duplicated, block: B:28:0x011c  */
    public static final void M(ph4 ph4Var, vl9 vl9Var, Float f2, List list, t8g t8gVar, float f3) {
        float f4;
        float fFloatValue;
        float f5;
        Iterator it;
        float f6;
        float fT;
        float fFloatValue2;
        float fT2;
        float fY0 = ph4Var.y0(2.0f);
        float fIntBitsToFloat = (Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) / 2.0f) - fY0;
        float f7 = fIntBitsToFloat + fY0;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (ph4Var.i() & 4294967295L)) / 2.0f;
        float fY1 = ph4Var.y0(2.0f);
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - (f7 * 2.0f);
        float f8 = fIntBitsToFloat3 < 0.0f ? 0.0f : fIntBitsToFloat3;
        if (f2 == null) {
            Float fValueOf = vl9Var != null ? Float.valueOf(vl9Var.a) : null;
            if (fValueOf != null) {
                fFloatValue = fValueOf.floatValue();
            } else {
                f4 = 0.0f;
            }
            f5 = fY1 / 2.0f;
            ph4.x(ph4Var, t8gVar.c, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - f5)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), fY1, 1, null, 0.0f, 480);
            it = list.iterator();
            while (it.hasNext()) {
                fFloatValue2 = ((Number) it.next()).floatValue();
                if (f4 > 0.0f) {
                    fT2 = zsk.t(fFloatValue2 / f4, 0.0f, 1.0f);
                } else {
                    fT2 = 0.0f;
                }
                float f9 = (fT2 * f8) + f7;
                ph4.x(ph4Var, t8gVar.c, (((long) Float.floatToRawIntBits(f9)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(f9)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 + fIntBitsToFloat)) & 4294967295L), ph4Var.y0(1.0f), 0, null, 0.0f, 496);
            }
            if (vl9Var == null) {
                return;
            }
            f6 = vl9Var.a;
            if (f4 > 0.0f) {
                fT = zsk.t(f6 / f4, 0.0f, 1.0f);
            } else {
                fT = 0.0f;
            }
            float fMax = Math.max(((f8 * fT) + f7) - (ph4Var.y0(8.0f) * (1.0f - f3)), f7);
            ph4.x(ph4Var, vl9Var.b, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), fY1, 1, null, f3, 416);
            ph4.X0(ph4Var, t8gVar.a, f7, (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), f3, null, 0, 112);
            ph4.X0(ph4Var, vl9Var.b, fIntBitsToFloat, (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), f3, null, 0, 112);
        }
        fFloatValue = f2.floatValue();
        f4 = fFloatValue;
        f5 = fY1 / 2.0f;
        ph4.x(ph4Var, t8gVar.c, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (ph4Var.i() >> 32)) - f5)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), fY1, 1, null, 0.0f, 480);
        it = list.iterator();
        while (it.hasNext()) {
            fFloatValue2 = ((Number) it.next()).floatValue();
            if (f4 > 0.0f) {
                fT2 = zsk.t(fFloatValue2 / f4, 0.0f, 1.0f);
            } else {
                fT2 = 0.0f;
            }
            float f10 = (fT2 * f8) + f7;
            ph4.x(ph4Var, t8gVar.c, (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 + fIntBitsToFloat)) & 4294967295L), ph4Var.y0(1.0f), 0, null, 0.0f, 496);
        }
        if (vl9Var == null) {
            return;
        }
        f6 = vl9Var.a;
        if (f4 > 0.0f) {
            fT = zsk.t(f6 / f4, 0.0f, 1.0f);
        } else {
            fT = 0.0f;
        }
        float fMax2 = Math.max(((f8 * fT) + f7) - (ph4Var.y0(8.0f) * (1.0f - f3)), f7);
        ph4.x(ph4Var, vl9Var.b, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), (((long) Float.floatToRawIntBits(fMax2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), fY1, 1, null, f3, 416);
        ph4.X0(ph4Var, t8gVar.a, f7, (((long) Float.floatToRawIntBits(fMax2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), f3, null, 0, 112);
        ph4.X0(ph4Var, vl9Var.b, fIntBitsToFloat, (((long) Float.floatToRawIntBits(fMax2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), f3, null, 0, 112);
    }

    public static final Rect N(TextPaint textPaint, CharSequence charSequence, int i, int i2) {
        int i3 = i;
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            if (spanned.nextSpanTransition(i3 - 1, i2, MetricAffectingSpan.class) != i2) {
                Rect rect = new Rect();
                Rect rect2 = new Rect();
                TextPaint textPaint2 = new TextPaint();
                while (i3 < i2) {
                    int iNextSpanTransition = spanned.nextSpanTransition(i3, i2, MetricAffectingSpan.class);
                    MetricAffectingSpan[] metricAffectingSpanArr = (MetricAffectingSpan[]) spanned.getSpans(i3, iNextSpanTransition, MetricAffectingSpan.class);
                    textPaint2.set(textPaint);
                    for (MetricAffectingSpan metricAffectingSpan : metricAffectingSpanArr) {
                        if (spanned.getSpanStart(metricAffectingSpan) != spanned.getSpanEnd(metricAffectingSpan)) {
                            metricAffectingSpan.updateMeasureState(textPaint2);
                        }
                    }
                    if (Build.VERSION.SDK_INT >= 29) {
                        ry.o(textPaint2, charSequence, i3, iNextSpanTransition, rect2);
                    } else {
                        textPaint2.getTextBounds(charSequence.toString(), i3, iNextSpanTransition, rect2);
                    }
                    rect.right = rect2.width() + rect.right;
                    rect.top = Math.min(rect.top, rect2.top);
                    rect.bottom = Math.max(rect.bottom, rect2.bottom);
                    i3 = iNextSpanTransition;
                }
                return rect;
            }
        }
        Rect rect3 = new Rect();
        if (Build.VERSION.SDK_INT >= 29) {
            ry.o(textPaint, charSequence, i3, i2, rect3);
            return rect3;
        }
        textPaint.getTextBounds(charSequence.toString(), i3, i2, rect3);
        return rect3;
    }

    public static final qa8 O() {
        return na8.a;
    }

    public static final jw6 P() {
        jw6 jw6Var = a;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.LibraryAddCheck", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(20.0f, 2.0f, 8.0f, 2.0f);
        q6bVarE.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVarE.o(12.0f);
        q6bVarE.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarE.g(12.0f);
        q6bVarE.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVarE.h(22.0f, 4.0f);
        q6bVarE.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        lra.y(q6bVarE, 12.47f, 14.0f, 9.0f, 10.5f);
        q6bVarE.i(1.4f, -1.41f);
        q6bVarE.i(2.07f, 2.08f);
        q6bVarE.h(17.6f, 6.0f);
        cg5.x(q6bVarE, 19.0f, 7.41f, 12.47f, 14.0f);
        q6bVarE.j(4.0f, 6.0f);
        q6bVarE.h(2.0f, 6.0f);
        q6bVarE.o(14.0f);
        q6bVarE.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVarE.g(14.0f);
        q6bVarE.o(-2.0f);
        q6bVarE.h(4.0f, 20.0f);
        q6bVarE.h(4.0f, 6.0f);
        q6bVarE.c();
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        a = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 Q() {
        jw6 jw6Var = b;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Lock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(18.0f, 8.0f);
        q6bVar.g(-1.0f);
        q6bVar.h(17.0f, 6.0f);
        q6bVar.e(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
        q6bVar.l(7.0f, 3.24f, 7.0f, 6.0f);
        q6bVar.o(2.0f);
        q6bVar.h(6.0f, 8.0f);
        q6bVar.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
        q6bVar.o(10.0f);
        q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(12.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.h(20.0f, 10.0f);
        q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
        q6bVar.c();
        q6bVar.j(12.0f, 17.0f);
        q6bVar.e(-1.1f, 0.0f, -2.0f, -0.9f, -2.0f, -2.0f);
        q6bVar.m(0.9f, -2.0f, 2.0f, -2.0f);
        q6bVar.m(2.0f, 0.9f, 2.0f, 2.0f);
        q6bVar.m(-0.9f, 2.0f, -2.0f, 2.0f);
        lra.y(q6bVar, 15.1f, 8.0f, 8.9f, 8.0f);
        q6bVar.h(8.9f, 6.0f);
        q6bVar.e(0.0f, -1.71f, 1.39f, -3.1f, 3.1f, -3.1f);
        q6bVar.e(1.71f, 0.0f, 3.1f, 1.39f, 3.1f, 3.1f);
        q6bVar.o(2.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        b = jw6VarB;
        return jw6VarB;
    }

    public static long R(PackageInfo packageInfo) {
        return Build.VERSION.SDK_INT >= 28 ? l50.k(packageInfo) : packageInfo.versionCode;
    }

    public static final jw6 S() {
        jw6 jw6Var = d;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Movie", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(4.0f, 6.47f);
        q6bVar.h(5.76f, 10.0f);
        q6bVar.f(20.0f);
        q6bVar.o(8.0f);
        q6bVar.f(4.0f);
        q6bVar.n(6.47f);
        q6bVar.j(22.0f, 4.0f);
        q6bVar.g(-4.0f);
        q6bVar.i(2.0f, 4.0f);
        q6bVar.g(-3.0f);
        q6bVar.i(-2.0f, -4.0f);
        q6bVar.g(-2.0f);
        q6bVar.i(2.0f, 4.0f);
        q6bVar.g(-3.0f);
        q6bVar.i(-2.0f, -4.0f);
        q6bVar.f(8.0f);
        q6bVar.i(2.0f, 4.0f);
        q6bVar.f(7.0f);
        q6bVar.h(5.0f, 4.0f);
        q6bVar.f(4.0f);
        q6bVar.e(-1.1f, 0.0f, -1.99f, 0.9f, -1.99f, 2.0f);
        q6bVar.h(2.0f, 18.0f);
        q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
        q6bVar.g(16.0f);
        q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
        q6bVar.n(4.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        d = jw6VarB;
        return jw6VarB;
    }

    public static final int T(xk7 xk7Var) {
        return (int) (xk7Var.t == dsa.q ? xk7Var.i() & 4294967295L : xk7Var.i() >> 32);
    }

    public static final boolean U(wu8 wu8Var) {
        String str;
        if (wu8Var != null) {
            return e77.i(wu8Var.b, "static_list_limit_reached") || ((str = wu8Var.a) != null && xcg.K0(str, "list limit", true));
        }
        return false;
    }

    public static final int V(yk7 yk7Var, dsa dsaVar) {
        return (int) (dsaVar == dsa.q ? yk7Var.w & 4294967295L : yk7Var.w >> 32);
    }

    public static final void W(k6e k6eVar, long j, c8 c8Var) {
        bpa bpaVar = new bpa(j);
        apa apaVar = apa.z;
        bki.h(3, apaVar);
        i6e i6eVar = new i6e(k6eVar, bpaVar, apaVar, l6e.q, m6e.e, c8Var, null);
        int i = k6e.y;
        k6eVar.g(i6eVar, false);
    }

    public static final wu8 X(String str, hb7 hb7Var) {
        Object acdVar;
        if (str == null) {
            return null;
        }
        if (xcg.X0(str)) {
            str = null;
        }
        if (str == null) {
            return null;
        }
        try {
            acdVar = (wu8) hb7Var.b(wu8.Companion.serializer(), str);
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        return (wu8) (acdVar instanceof acd ? null : acdVar);
    }

    public static final List Y(String str, List list) {
        if (str != null) {
            String lowerCase = xcg.t1(str, '-').toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            if (xcg.X0(lowerCase)) {
                lowerCase = null;
            }
            if (lowerCase != null) {
                return ql2.n1(list, new u45(new s7(new c49((byte) 5), (byte) 17), lowerCase, (byte) 1));
            }
        }
        return list;
    }

    public static o37 Z(String str) {
        gu3 gu3Var = gu3.a;
        o37 o37VarE = q37.a.e();
        o37VarE.getClass();
        if (str == null) {
            return null;
        }
        gu3 gu3Var2 = gu3.a;
        o37 o37VarE2 = gu3.E(str);
        if (o37VarE2 == null || uk4.i(o37VarE.c(o37VarE2), yk4.DAYS) > 365) {
            return null;
        }
        return o37VarE2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:49:0x012b  */
    /* JADX WARN: Code duplicated, block: B:70:0x01ca  */
    public static final void a(j38 j38Var, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        int i2;
        int i3;
        String strL;
        float f2;
        float f3;
        String strK;
        String strE0;
        String str = j38Var.g;
        String str2 = j38Var.a;
        uu5Var.k0(1435204965);
        int i4 = i | (uu5Var.i(j38Var) ? 4 : 2) | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i4 & 1, (i4 & 147) != 146)) {
            boolean zI = e77.i(str2, "external");
            sr9 sr9VarG0 = leg.G0(ttf.f(sr9Var, 1.0f), 4.0f, 4.0f);
            bo2 bo2VarA = zn2.a(new ee0(10.0f, true, new ds()), xe8.G, uu5Var, 6);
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
            tl8.P(akd.y, uu5Var, bo2VarA);
            tl8.P(akd.x, uu5Var, scbVarM);
            tl8.P(akd.z, uu5Var, Integer.valueOf(iHashCode));
            tl8.K(uu5Var);
            tl8.P(akd.w, uu5Var, sr9VarF0);
            jw6 jw6VarA = zI ? ck7.A() : ual.K();
            if (str2 != null) {
                switch (str2) {
                    case "external":
                        uu5Var.i0(-1497185261);
                        String str3 = j38Var.b;
                        if (str3 == null) {
                            uu5Var.i0(-1497170785);
                            uu5Var.r(false);
                            strL = null;
                        } else {
                            uu5Var.i0(-1497170784);
                            strL = ual.e0(R.string.dynamic_source_external_host, new Object[]{str3}, uu5Var);
                            uu5Var.r(false);
                        }
                        if (strL == null) {
                            strL = cg5.l(uu5Var, 1891369265, R.string.dynamic_source_external, uu5Var, false);
                        } else {
                            uu5Var.i0(1891366351);
                            uu5Var.r(false);
                        }
                        uu5Var.r(false);
                        break;
                    case "list":
                        i2 = 1891373741;
                        i3 = R.string.dynamic_source_list;
                    case "discover":
                    case "catalog":
                        i2 = 1891371760;
                        i3 = R.string.dynamic_source_filters;
                    default:
                        i2 = 1891377616;
                        i3 = R.string.dynamic_source_wetrakr;
                        strL = cg5.l(uu5Var, i2, i3, uu5Var, false);
                        break;
                }
            } else {
                i2 = 1891377616;
                i3 = R.string.dynamic_source_wetrakr;
                strL = cg5.l(uu5Var, i2, i3, uu5Var, false);
            }
            f(jw6VarA, strL, uu5Var, 0);
            if (j38Var.c.isEmpty()) {
                f2 = 1.0f;
                f3 = 4.0f;
                uu5Var.i0(446050483);
                uu5Var.r(false);
            } else {
                uu5Var.i0(445802545);
                f3 = 4.0f;
                f2 = 1.0f;
                dq4.a(null, new ee0(8.0f, true, new ds()), new ee0(8.0f, true, new ds()), null, 0, 0, ul8.N(1459434287, new t6((Object) j38Var, (byte) 20), uu5Var), uu5Var, 1573296, 57);
                uu5Var.r(false);
            }
            boolean zG = uu5Var.g(j38Var);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                String str4 = j38Var.e;
                String strV0 = str4 != null ? cz1.v0(str4) : null;
                String str5 = j38Var.f;
                if (str5 == null) {
                    strK = null;
                } else {
                    if (str != null) {
                        str5 = null;
                    }
                    if (str5 != null) {
                        gu3 gu3Var = gu3.a;
                        o37 o37VarE = gu3.E(str5);
                        if (o37VarE != null) {
                            strK = gu3.k(uk4.d(o37VarE.c(q37.a.e())));
                        } else {
                            strK = null;
                        }
                    } else {
                        strK = null;
                    }
                }
                objT = new k3b(strV0, strK);
                uu5Var.t0(objT);
            }
            k3b k3bVar = (k3b) objT;
            String str6 = (String) k3bVar.q;
            String str7 = (String) k3bVar.t;
            if (str6 != null) {
                if (str7 != null) {
                    uu5Var.i0(-30138362);
                    strE0 = ual.e0(R.string.dynamic_refresh_updated_next, new Object[]{str6, str7}, uu5Var);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-30135493);
                    strE0 = ual.e0(R.string.dynamic_refresh_updated, new Object[]{str6}, uu5Var);
                    uu5Var.r(false);
                }
            } else if (str7 != null) {
                uu5Var.i0(-30132968);
                strE0 = ual.e0(R.string.dynamic_refresh_next, new Object[]{str7}, uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-934056008);
                uu5Var.r(false);
                strE0 = null;
            }
            if (strE0 == null) {
                uu5Var.i0(446080025);
            } else {
                uu5Var.i0(446080026);
                jw6 jw6VarB = h6e.d;
                if (jw6VarB == null) {
                    iw6 iw6Var = new iw6("Outlined.Sync", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                    h1g h1gVar = new h1g(-72057594037927936L);
                    q6b q6bVarE = cg5.e(12.0f, f3, 12.0f, f2);
                    q6bVarE.h(8.0f, 5.0f);
                    q6bVarE.i(f3, f3);
                    q6bVarE.h(12.0f, 6.0f);
                    q6bVarE.e(3.31f, 0.0f, 6.0f, 2.69f, 6.0f, 6.0f);
                    q6bVarE.e(0.0f, 1.01f, -0.25f, 1.97f, -0.7f, 2.8f);
                    q6bVarE.i(1.46f, 1.46f);
                    q6bVarE.d(19.54f, 15.03f, 20.0f, 13.57f, 20.0f, 12.0f);
                    q6bVarE.e(0.0f, -4.42f, -3.58f, -8.0f, -8.0f, -8.0f);
                    q6bVarE.c();
                    q6bVarE.j(12.0f, 18.0f);
                    q6bVarE.e(-3.31f, 0.0f, -6.0f, -2.69f, -6.0f, -6.0f);
                    q6bVarE.e(0.0f, -1.01f, 0.25f, -1.97f, 0.7f, -2.8f);
                    q6bVarE.h(5.24f, 7.74f);
                    q6bVarE.d(4.46f, 8.97f, 4.0f, 10.43f, 4.0f, 12.0f);
                    q6bVarE.e(0.0f, 4.42f, 3.58f, 8.0f, 8.0f, 8.0f);
                    q6bVarE.o(3.0f);
                    q6bVarE.i(f3, -4.0f);
                    q6bVarE.i(-4.0f, -4.0f);
                    q6bVarE.o(3.0f);
                    q6bVarE.c();
                    iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
                    jw6VarB = iw6Var.b();
                    h6e.d = jw6VarB;
                }
                f(jw6VarB, strE0, uu5Var, 0);
            }
            uu5Var.r(false);
            if (j38Var.d) {
                uu5Var.i0(1954055117);
                f(cs4.J(), ual.d0(R.string.dynamic_collector_note, uu5Var), uu5Var, 0);
            } else {
                uu5Var.i0(446256819);
            }
            uu5Var.r(false);
            if (e77.i(str, "over_limit")) {
                uu5Var.i0(1954060571);
                y(ual.d0(zI ? R.string.dynamic_over_limit_external : R.string.dynamic_over_limit, uu5Var), et5Var, uu5Var, i4 & 112);
                uu5Var.r(false);
            } else if (e77.i(str, "error")) {
                uu5Var.i0(1954068937);
                y(ual.d0(R.string.dynamic_refresh_error, uu5Var), null, uu5Var, 48);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1954072403);
                uu5Var.r(false);
            }
            uu5Var.r(true);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(j38Var, et5Var, sr9Var, false, i, (byte) 23);
        }
    }

    public static final int a0(yk7 yk7Var, dsa dsaVar) {
        return (int) (dsaVar == dsa.q ? yk7Var.v & 4294967295L : yk7Var.v >> 32);
    }

    public static final void b(float f2, int i, uu5 uu5Var) {
        int i2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1414140826);
        if ((i & 6) == 0) {
            i2 = (uu5Var2.d(f2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        boolean z = false;
        if (uu5Var2.Y(i2 & 1, (i2 & 3) != 2)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarJ0 = leg.J0(ttf.d(pr9Var, 1.0f), 0.0f, f2, 0.0f, 0.0f, 13);
            bo2 bo2VarA = zn2.a(jn4.e, xe8.H, uu5Var2, 54);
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
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            rs6.a(yy1.d0(), null, ttf.p(pr9Var, 32.0f), ((hc2) uu5Var2.k(p6h.g)).i, uu5Var2, 48, 0);
            String strL = fk2.l(12.0f, R.string.needs_attention_empty_title, uu5Var2, uu5Var2, pr9Var);
            zk4 zk4Var = sl8.a;
            r4h.b(strL, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, 0, 0, 130042);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t7a(f2, i, z);
        }
    }

    public static final v4b b0(Integer num, Integer num2, Integer num3, lh0 lh0Var, String str, boolean z) {
        int iIntValue;
        mp4 mp4Var;
        int iIntValue2 = num.intValue() + (z ? 1 : 0);
        if (num2 != null) {
            iIntValue = num2.intValue();
            if (z) {
                iIntValue++;
            }
        } else {
            iIntValue = Integer.MAX_VALUE;
        }
        int iIntValue3 = num3 != null ? num3.intValue() : 0;
        int iMin = Math.min(iIntValue, iIntValue3);
        if (iIntValue2 >= iMin) {
            return c0(z, lh0Var, str, iIntValue2, iIntValue);
        }
        v4b v4bVarC0 = c0(z, lh0Var, str, iIntValue2, iIntValue2);
        while (true) {
            mp4Var = mp4.q;
            if (iIntValue2 >= iMin) {
                break;
            }
            iIntValue2++;
            v4bVarC0 = new v4b(mp4Var, bn1.O(c0(z, lh0Var, str, iIntValue2, iIntValue2), k2a.u(bn1.O(new v4b(bn1.N(new xib(" ")), mp4Var), v4bVarC0))));
        }
        if (iIntValue3 > iIntValue) {
            return k2a.u(bn1.O(new v4b(bn1.N(new xib(edg.A0(iIntValue3 - iIntValue, " "))), mp4Var), v4bVarC0));
        }
        return iIntValue3 == iIntValue ? v4bVarC0 : new v4b(mp4Var, bn1.O(c0(z, lh0Var, str, iIntValue3 + 1, iIntValue), v4bVarC0));
    }

    public static final void c(nx4 nx4Var, boolean z, et5 et5Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        uu5Var.k0(1314075558);
        int i2 = i | (uu5Var.i(nx4Var) ? 4 : 2) | (uu5Var.h(z) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            sr9 sr9VarG0 = leg.G0(u6e.i0(v76.w(ttf.f(pr9.q, 1.0f), z ? wl2.c(0.1f, ((hc2) uu5Var.k(p6h.g)).i) : 0L, qt.e), z, false, new hgd(0), et5Var, 10), 16.0f, 8.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var, 54);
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
            xg7.W(nx4Var.a, 0, uu5Var, nx4Var.d);
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(2.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            String str = nx4Var.b;
            if (str == null) {
                str = "";
            }
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, 0L, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 2, 0, null, ((pl8) uu5Var.k(zk4Var)).b.i, uu5Var, 1572864, 24960, 110526);
            uu5Var2 = uu5Var;
            ea8 ea8Var = nx4Var.c;
            if (ea8Var == null) {
                uu5Var2.i0(-1849446089);
            } else {
                uu5Var2.i0(-1849446088);
                gu3 gu3Var = gu3.a;
                r4h.b(gu3.h(ea8Var, gu3.v()), null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, 0, 0, 131066);
                uu5Var2 = uu5Var;
            }
            uu5Var2.r(false);
            uu5Var2.r(true);
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) nx4Var, z, (Object) et5Var, i, (byte) 8);
        }
    }

    public static final v4b c0(boolean z, lh0 lh0Var, String str, int i, int i2) {
        if (i2 < (z ? 1 : 0) + 1) {
            ds.r("Check failed.");
            return null;
        }
        pw7 pw7VarW = bn1.w();
        if (z) {
            pw7VarW.add(new xib("-"));
        }
        pw7VarW.add(new lka(bn1.N(new hqi(Integer.valueOf(i - (z ? 1 : 0)), Integer.valueOf(i2 - (z ? 1 : 0)), lh0Var, str, z))));
        return new v4b(bn1.n(pw7VarW), mp4.q);
    }

    public static final void d(gx4 gx4Var, String str, gt5 gt5Var, et5 et5Var, gt5 gt5Var2, et5 et5Var2, et5 et5Var3, uu5 uu5Var, int i) {
        uu5Var.k0(483840988);
        int i2 = i | (uu5Var.i(gx4Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024) | (uu5Var.i(gt5Var2) ? 16384 : 8192) | (uu5Var.i(et5Var2) ? 131072 : 65536) | (uu5Var.i(et5Var3) ? 1048576 : 524288);
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            yk0 yk0Var = gx4Var.a;
            Integer num = yk0Var.k;
            boolean z = num == null;
            if (!e77.i(gx4Var.c, yk0Var.j)) {
                num = null;
            }
            qf2.a(et5Var3, null, null, 0L, null, null, null, ul8.N(-1683010315, new a62(gx4Var, z, str, et5Var2, gx4Var.c, gt5Var2, et5Var, gt5Var, num), uu5Var), uu5Var, ((i2 >> 18) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t34(gx4Var, str, gt5Var, et5Var, gt5Var2, et5Var2, et5Var3, i);
        }
    }

    public static final bea d0(rfa rfaVar, boolean z) {
        String str;
        rfaVar.getClass();
        return new bea(rfaVar.a, rfaVar.b, rfaVar.c, rfaVar.d, rfaVar.e, (!z || (str = rfaVar.j) == null) ? rfaVar.i : str, rfaVar.l, rfaVar.k, rfaVar.f, rfaVar.h);
    }

    public static final void e(int i, uu5 uu5Var, String str) {
        uu5Var.k0(1355524862);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i;
        if (uu5Var.Y(i2 & 1, (i2 & 3) != 2)) {
            str.getClass();
            int iU0 = xcg.U0(str, ": ", 0, false, 6);
            String strSubstring = iU0 == -1 ? "" : str.substring(0, iU0);
            String strR1 = xcg.r1(str, ": ", str);
            zk4 zk4Var = sl8.a;
            gjg.a(null, new z3g(16.0f, 16.0f, 16.0f, 16.0f), wl2.c(0.7f, ((pl8) uu5Var.k(zk4Var)).a.r), 0L, 0.0f, 0.0f, null, ul8.N(1103349315, new iz7(strSubstring, ((pl8) uu5Var.k(zk4Var)).a.q, strR1, (byte) 0), uu5Var), uu5Var, 12582912, 121);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yk(str, i, (byte) 22);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4, types: [mp4] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    public static final qh9 e0(rb9 rb9Var, boolean z, boolean z2) {
        String str = rb9Var.k;
        String str2 = rb9Var.l;
        String str3 = rb9Var.g;
        ?? arrayList = 0;
        if (str3 == null) {
            return null;
        }
        zi8 zi8Var = new zi8();
        Integer num = rb9Var.c;
        if (num != null) {
        }
        String str4 = rb9Var.d;
        if (str4 != null) {
            if (xcg.X0(str4)) {
                str4 = null;
            }
            if (str4 != null) {
            }
        }
        Integer num2 = rb9Var.e;
        if (num2 != null) {
            zi8Var.put(zs6.w, String.valueOf(num2.intValue()));
        }
        zi8 zi8VarB = zi8Var.b();
        String str5 = rb9Var.b;
        wh9 wh9Var = rb9Var.f;
        Integer num3 = rb9Var.h;
        String str6 = rb9Var.i;
        String str7 = rb9Var.m;
        String str8 = rb9Var.n;
        Integer num4 = rb9Var.o;
        String str9 = rb9Var.q;
        String str10 = (!z2 ? str == null : str2 != null) ? str : str2;
        String str11 = rb9Var.p;
        if (str11 != null) {
            List listM1 = xcg.m1(str11, new String[]{","}, 6);
            arrayList = new ArrayList();
            for (Object obj : listM1) {
                if (!xcg.X0((String) obj)) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList == 0) {
            arrayList = mp4.q;
        }
        return new qh9(str5, wh9Var, str3, num3, str6, str7, str8, null, z, zi8VarB, num4, str9, str10, arrayList, rb9Var.j, null, null, 98304);
    }

    public static final void f(jw6 jw6Var, String str, uu5 uu5Var, int i) {
        String str2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(2072975657);
        int i2 = i | (uu5Var2.g(jw6Var) ? 4 : 2) | (uu5Var2.g(str) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            xhd xhdVarA = uhd.a(new ee0(8.0f, true, new ds()), xe8.E, uu5Var2, 54);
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
            sr9 sr9VarP = ttf.p(pr9Var, 18.0f);
            zk4 zk4Var = sl8.a;
            rs6.a(jw6Var, null, sr9VarP, ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var2, (i2 & 14) | 432, 0);
            str2 = str;
            r4h.b(str2, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, (i2 >> 3) & 14, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            str2 = str;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hk0(jw6Var, str2, i);
        }
    }

    public static final void g(n4g n4gVar, sr9 sr9Var, fp7 fp7Var, s1b s1bVar, float f2, ee0 ee0Var, vw3 vw3Var, boolean z, vu vuVar, gt5 gt5Var, uu5 uu5Var, int i) {
        s1b s1bVar2;
        vw3 vw3Var2;
        boolean z2;
        vu vuVar2;
        s1b s1bVar3;
        vw3 vw3Var3;
        int i2;
        vu vuVarB;
        uu5Var.k0(-578931208);
        int i3 = i | (uu5Var.g(n4gVar) ? 4 : 2) | (uu5Var.g(fp7Var) ? 256 : 128) | 373320704;
        boolean z3 = true;
        if (uu5Var.Y(i3 & 1, ((306783379 & i3) == 306783378 && ((uu5Var.i(gt5Var) ? (char) 4 : (char) 2) & 3) == 2) ? false : true)) {
            uu5Var.d0();
            int i4 = i & 1;
            Object obj = a13.a;
            if (i4 == 0 || uu5Var.D()) {
                s1bVar3 = new s1b(0.0f, 0.0f, 0.0f, 0.0f);
                ev3 ev3VarA = r2g.a(uu5Var);
                boolean zG = uu5Var.g(ev3VarA);
                Object objT = uu5Var.T();
                if (zG || objT == obj) {
                    objT = new vw3(ev3VarA);
                    uu5Var.t0(objT);
                }
                vw3Var3 = (vw3) objT;
                i2 = i3 & (-1908408321);
                vuVarB = dwa.b(uu5Var);
            } else {
                uu5Var.b0();
                i2 = i3 & (-1908408321);
                s1bVar3 = s1bVar;
                vw3Var3 = vw3Var;
                z3 = z;
                vuVarB = vuVar;
            }
            uu5Var.s();
            int i5 = ((i2 >> 6) & 14) | 48;
            if ((((i5 & 14) ^ 6) <= 4 || !uu5Var.g(fp7Var)) && (i5 & 6) != 4) {
                z3 = false;
            }
            Object objT2 = uu5Var.T();
            if (z3 || objT2 == obj) {
                objT2 = new ix3(new cc(fp7Var, (byte) 10));
                uu5Var.t0(objT2);
            }
            s1b s1bVar4 = s1bVar3;
            h(n4gVar, sr9Var, fp7Var, s1bVar4, f2, ee0Var, vw3Var3, z3, vuVarB, (ix3) objT2, gt5Var, uu5Var, i2 & 2147483646);
            s1bVar2 = s1bVar4;
            vuVar2 = vuVarB;
            z2 = z3;
            vw3Var2 = vw3Var3;
        } else {
            uu5Var.b0();
            s1bVar2 = s1bVar;
            vw3Var2 = vw3Var;
            z2 = z;
            vuVar2 = vuVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new sf0(n4gVar, sr9Var, fp7Var, s1bVar2, f2, ee0Var, vw3Var2, z2, vuVar2, gt5Var, i);
        }
    }

    public static final void h(final n4g n4gVar, final sr9 sr9Var, final fp7 fp7Var, final s1b s1bVar, final float f2, final de0 de0Var, final vw3 vw3Var, final boolean z, final vu vuVar, final ix3 ix3Var, final gt5 gt5Var, uu5 uu5Var, final int i) {
        int i2;
        sr9 sr9Var2;
        vw3 vw3Var2;
        uu5Var.k0(-1321381040);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(n4gVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            sr9Var2 = sr9Var;
            i2 |= uu5Var.g(sr9Var2) ? 32 : 16;
        } else {
            sr9Var2 = sr9Var;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(fp7Var) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.g(s1bVar) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= uu5Var.h(false) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= uu5Var.d(f2) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.g(de0Var) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            vw3Var2 = vw3Var;
            i2 |= uu5Var.g(vw3Var2) ? 8388608 : 4194304;
        } else {
            vw3Var2 = vw3Var;
        }
        if ((i & 100663296) == 0) {
            i2 |= uu5Var.h(z) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i2 |= uu5Var.g(vuVar) ? 536870912 : 268435456;
        }
        int i3 = (uu5Var.g(ix3Var) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16);
        boolean z2 = true;
        if (uu5Var.Y(i2 & 1, ((i2 & 306783379) == 306783378 && (i3 & 19) == 18) ? false : true)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            float fA = de0Var.a();
            int i4 = i2 >> 3;
            int i5 = (i2 & 14) | ((i2 >> 15) & 112) | (i4 & 896);
            boolean z3 = ((((i5 & 14) ^ 6) > 4 && uu5Var.g(n4gVar)) || (i5 & 6) == 4) | ((((i5 & 112) ^ 48) > 32 && uu5Var.g(de0Var)) || (i5 & 48) == 32);
            if ((((i5 & 896) ^ 384) <= 256 || !uu5Var.g(s1bVar)) && (i5 & 384) != 256) {
                z2 = false;
            }
            boolean z4 = z3 | z2;
            Object objT = uu5Var.T();
            if (z4 || objT == a13.a) {
                objT = new cp7(new kj4(s1bVar, n4gVar, de0Var));
                uu5Var.t0(objT);
            }
            int i6 = i2 << 3;
            sr9 sr9Var3 = sr9Var2;
            wj7.f(fp7Var, (cp7) objT, sr9Var3, s1bVar, vw3Var2, z, vuVar, f2, fA, ix3Var, gt5Var, uu5Var, ((i2 >> 6) & 14) | 48 | ((i2 << 6) & 7168) | (i6 & 57344) | (i6 & 458752) | (3670016 & i4) | (29360128 & i4) | (i4 & 234881024) | ((i2 << 12) & 1879048192), (i3 << 3) & 1008);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: mo7
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    uh7.h(n4gVar, sr9Var, fp7Var, s1bVar, f2, de0Var, vw3Var, z, vuVar, ix3Var, gt5Var, (uu5) obj, nal.K(i | 1));
                    return woi.a;
                }
            };
        }
    }

    public static final void i(String str, et5 et5Var, et5 et5Var2, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        str.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-1135691865);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.i(et5Var2) ? 256 : 128) | 3072;
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            cz2 cz2VarN = ul8.N(2111771502, new k26(str, et5Var2), uu5Var);
            pr9 pr9Var = pr9.q;
            qf2.a(et5Var, pr9Var, null, 0L, null, null, null, cz2VarN, uu5Var, 12582966, 124);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pm5(str, et5Var, et5Var2, sr9Var2, i);
        }
    }

    public static final void j(float f2, vx5 vx5Var, ym2 ym2Var, mf5 mf5Var, uu5 uu5Var, int i) {
        uu5Var.k0(-12096187);
        byte b2 = 2;
        byte b3 = 4;
        if ((((uu5Var.d(f2) ? 4 : 2) | i | (uu5Var.g(vx5Var) ? 32 : 16) | (uu5Var.i(ym2Var) ? 256 : 128) | (uu5Var.i(mf5Var) ? 2048 : 1024)) & 1171) == 1170 && uu5Var.G()) {
            uu5Var.b0();
        } else {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = iv7.z;
                uu5Var.t0(objT);
            }
            et5 et5Var = (et5) ((fu5) objT);
            uu5Var.j0(-1115894518);
            uu5Var.j0(1886828752);
            if (!(uu5Var.a instanceof cd0)) {
                ayc.K();
                throw null;
            }
            uu5Var.g0();
            byte b4 = 3;
            if (uu5Var.T) {
                uu5Var.l(new eg2(et5Var, (byte) 3));
            } else {
                uu5Var.w0();
            }
            tl8.P(new dp7((byte) 1), uu5Var, vx5Var);
            tl8.P(new dp7(b2), uu5Var, Float.valueOf(f2));
            tl8.P(new dp7(b4), uu5Var, ym2Var);
            tl8.P(new dp7(b3), uu5Var, mf5Var);
            uu5Var.r(true);
            uu5Var.r(false);
            uu5Var.r(false);
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new da(f2, vx5Var, ym2Var, mf5Var, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x029d  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0067  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x0071  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:44:0x007d  */
    /* JADX WARN: Code duplicated, block: B:47:0x0086  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:63:0x0100  */
    /* JADX WARN: Code duplicated, block: B:65:0x0115  */
    /* JADX WARN: Code duplicated, block: B:68:0x0152  */
    /* JADX WARN: Code duplicated, block: B:71:0x015a  */
    /* JADX WARN: Code duplicated, block: B:73:0x015f  */
    /* JADX WARN: Code duplicated, block: B:76:0x016f  */
    /* JADX WARN: Code duplicated, block: B:80:0x017f  */
    /* JADX WARN: Code duplicated, block: B:84:0x019c  */
    /* JADX WARN: Code duplicated, block: B:87:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:88:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:93:0x020d  */
    /* JADX WARN: Code duplicated, block: B:96:0x023f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0245  */
    /* JADX WARN: Code duplicated, block: B:99:0x028f  */
    public static final void k(final et5 et5Var, final boolean z, sr9 sr9Var, float f2, cz2 cz2Var, uu5 uu5Var, final int i, final int i2) {
        sr9 sr9Var2;
        int i3;
        float f3;
        boolean z2;
        cz2 cz2Var2;
        uu5 uu5Var2;
        final sr9 sr9Var3;
        final float f4;
        f0d f0dVarW;
        pr9 pr9Var;
        sr9 sr9Var4;
        float f5;
        boolean z3;
        fje z3gVar;
        zk4 zk4Var;
        long jC;
        long j;
        Object objT;
        jy1 jy1Var;
        float f6;
        c30 c30VarB0;
        boolean zG;
        Object objT2;
        int i4;
        tz6 tz6Var;
        sr9 sr9VarD;
        uu5Var.k0(-376031483);
        int i5 = (uu5Var.i(et5Var) ? 32 : 16) | i;
        if ((i & 384) == 0) {
            i5 |= uu5Var.h(z) ? 256 : 128;
        }
        int i6 = i2 & 4;
        if (i6 != 0) {
            i3 = i5 | 3072;
            sr9Var2 = sr9Var;
        } else {
            sr9Var2 = sr9Var;
            i3 = i5 | (uu5Var.g(sr9Var2) ? 2048 : 1024);
        }
        int i7 = i2 & 8;
        if (i7 == 0) {
            if ((i & 24576) == 0) {
                f3 = f2;
                i3 |= uu5Var.d(f3) ? 16384 : 8192;
            }
            if ((74899 & i3) != 74898) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (uu5Var.Y(i3 & 1, z2)) {
                pr9Var = pr9.q;
                if (i6 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i7 != 0) {
                    f5 = 1.0f;
                } else {
                    f5 = f3;
                }
                if (uu5Var.k(n86.d) != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    z3gVar = khd.a;
                } else {
                    z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
                }
                zk4Var = p6h.g;
                jC = ((hc2) uu5Var.k(zk4Var)).j;
                if (z) {
                    uu5Var.i0(-588988171);
                    uu5Var.r(false);
                    if (z3) {
                        jC = wl2.c(0.55f, jC);
                    }
                } else if (z3) {
                    uu5Var.i0(-588984784);
                    uu5Var.r(false);
                    jC = 0;
                } else {
                    uu5Var.i0(-588982441);
                    jC = wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r);
                    uu5Var.r(false);
                }
                fje fjeVar = z3gVar;
                zz zzVarA = lsf.a(jC, ayc.o0(200, 0, null, 6), "listActionContainer", uu5Var, 384, 8);
                if (z) {
                    uu5Var.i0(-588975595);
                    j = ((hc2) uu5Var.k(zk4Var)).k;
                } else {
                    uu5Var.i0(-588974066);
                    j = ((pl8) uu5Var.k(sl8.a)).a.q;
                }
                uu5Var.r(false);
                zz zzVarA2 = lsf.a(j, ayc.o0(200, 0, null, 6), "listActionContent", uu5Var, 384, 8);
                long jC2 = wl2.c(0.3f, ((pl8) uu5Var.k(sl8.a)).a.s);
                objT = uu5Var.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tb2.h(uu5Var);
                }
                c3a c3aVar = (c3a) objT;
                if (z3) {
                    f6 = 1.1f;
                } else {
                    f6 = 1.0f;
                }
                c30VarB0 = qgl.b0(c3aVar, f6, uu5Var, 6, 0);
                if (f5 <= 0.0d) {
                    h17.a("invalid weight; must be greater than zero");
                }
                sr9 sr9VarJ = ttf.j(sr9Var4.K(new xj7(f5 <= Float.MAX_VALUE ? f5 : Float.MAX_VALUE, true)), 48.0f, 0.0f, 2);
                zG = uu5Var.g(c30VarB0);
                objT2 = uu5Var.T();
                if (zG || objT2 == jy1Var) {
                    objT2 = new b24(c30VarB0, (byte) 3);
                    uu5Var.t0(objT2);
                }
                sr9 sr9VarG = dtk.g(ick.Z(sr9VarJ, (gt5) objT2), fjeVar);
                if (z3) {
                    uu5Var.i0(-1077623688);
                    i4 = 0;
                    uu5Var.r(false);
                    tz6Var = null;
                } else {
                    i4 = 0;
                    uu5Var.i0(-588950548);
                    tz6Var = (tz6) uu5Var.k(pz6.a);
                    uu5Var.r(false);
                }
                hgd hgdVar = new hgd(i4);
                float f7 = f5;
                sr9 sr9Var5 = sr9Var4;
                uu5Var2 = uu5Var;
                sr9 sr9VarW = v76.w(n86.h(uu5Var2, ayc.p(sr9VarG, c3aVar, tz6Var, false, null, hgdVar, et5Var, 12)), ((wl2) zzVarA.getValue()).a, qt.e);
                if (!z3 || z) {
                    sr9VarD = pr9Var;
                } else {
                    sr9VarD = ual.d(pr9Var, 1.0f, jC2, fjeVar);
                }
                sr9 sr9VarH0 = leg.H0(sr9VarW.K(sr9VarD), 12.0f, 0.0f, 2);
                xhd xhdVarA = uhd.a(jn4.e, xe8.E, uu5Var2, 54);
                int iHashCode = Long.hashCode(uu5Var2.U);
                scb scbVarM = uu5Var2.m();
                sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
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
                zk4 zk4Var2 = a73.a;
                wl2 wl2Var = (wl2) zzVarA2.getValue();
                long j2 = wl2Var.a;
                cz2Var2 = cz2Var;
                ick.c(zk4Var2.a(wl2Var), ul8.N(233776225, new gm(cz2Var2, (byte) 18), uu5Var2), uu5Var2, 56);
                uu5Var2.r(true);
                f4 = f7;
                sr9Var3 = sr9Var5;
            } else {
                cz2Var2 = cz2Var;
                uu5Var2 = uu5Var;
                uu5Var2.b0();
                sr9Var3 = sr9Var2;
                f4 = f3;
            }
            f0dVarW = uu5Var2.w();
            if (f0dVarW != null) {
                final cz2 cz2Var3 = cz2Var2;
                f0dVarW.d = new ut5() { // from class: lz7
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        uh7.k(et5Var, z, sr9Var3, f4, cz2Var3, (uu5) obj, nal.K(i | 1), i2);
                        return woi.a;
                    }
                };
            }
        }
        i3 |= 24576;
        f3 = f2;
        if ((74899 & i3) != 74898) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (uu5Var.Y(i3 & 1, z2)) {
            pr9Var = pr9.q;
            if (i6 != 0) {
                sr9Var4 = pr9Var;
            } else {
                sr9Var4 = sr9Var2;
            }
            if (i7 != 0) {
                f5 = 1.0f;
            } else {
                f5 = f3;
            }
            if (uu5Var.k(n86.d) != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                z3gVar = khd.a;
            } else {
                z3gVar = new z3g(12.0f, 12.0f, 12.0f, 12.0f);
            }
            zk4Var = p6h.g;
            jC = ((hc2) uu5Var.k(zk4Var)).j;
            if (z) {
                uu5Var.i0(-588988171);
                uu5Var.r(false);
                if (z3) {
                    jC = wl2.c(0.55f, jC);
                }
            } else if (z3) {
                uu5Var.i0(-588984784);
                uu5Var.r(false);
                jC = 0;
            } else {
                uu5Var.i0(-588982441);
                jC = wl2.c(0.5f, ((pl8) uu5Var.k(sl8.a)).a.r);
                uu5Var.r(false);
            }
            fje fjeVar2 = z3gVar;
            zz zzVarA3 = lsf.a(jC, ayc.o0(200, 0, null, 6), "listActionContainer", uu5Var, 384, 8);
            if (z) {
                uu5Var.i0(-588975595);
                j = ((hc2) uu5Var.k(zk4Var)).k;
            } else {
                uu5Var.i0(-588974066);
                j = ((pl8) uu5Var.k(sl8.a)).a.q;
            }
            uu5Var.r(false);
            zz zzVarA4 = lsf.a(j, ayc.o0(200, 0, null, 6), "listActionContent", uu5Var, 384, 8);
            long jC3 = wl2.c(0.3f, ((pl8) uu5Var.k(sl8.a)).a.s);
            objT = uu5Var.T();
            jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.h(uu5Var);
            }
            c3a c3aVar2 = (c3a) objT;
            if (z3) {
                f6 = 1.1f;
            } else {
                f6 = 1.0f;
            }
            c30VarB0 = qgl.b0(c3aVar2, f6, uu5Var, 6, 0);
            if (f5 <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            sr9 sr9VarJ2 = ttf.j(sr9Var4.K(new xj7(f5 <= Float.MAX_VALUE ? f5 : Float.MAX_VALUE, true)), 48.0f, 0.0f, 2);
            zG = uu5Var.g(c30VarB0);
            objT2 = uu5Var.T();
            if (zG) {
                objT2 = new b24(c30VarB0, (byte) 3);
                uu5Var.t0(objT2);
            } else {
                objT2 = new b24(c30VarB0, (byte) 3);
                uu5Var.t0(objT2);
            }
            sr9 sr9VarG2 = dtk.g(ick.Z(sr9VarJ2, (gt5) objT2), fjeVar2);
            if (z3) {
                uu5Var.i0(-1077623688);
                i4 = 0;
                uu5Var.r(false);
                tz6Var = null;
            } else {
                i4 = 0;
                uu5Var.i0(-588950548);
                tz6Var = (tz6) uu5Var.k(pz6.a);
                uu5Var.r(false);
            }
            hgd hgdVar2 = new hgd(i4);
            float f8 = f5;
            sr9 sr9Var6 = sr9Var4;
            uu5Var2 = uu5Var;
            sr9 sr9VarW2 = v76.w(n86.h(uu5Var2, ayc.p(sr9VarG2, c3aVar2, tz6Var, false, null, hgdVar2, et5Var, 12)), ((wl2) zzVarA3.getValue()).a, qt.e);
            if (z3) {
                sr9VarD = pr9Var;
            } else {
                sr9VarD = pr9Var;
            }
            sr9 sr9VarH1 = leg.H0(sr9VarW2.K(sr9VarD), 12.0f, 0.0f, 2);
            xhd xhdVarA2 = uhd.a(jn4.e, xe8.E, uu5Var2, 54);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarH1);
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
            zk4 zk4Var3 = a73.a;
            wl2 wl2Var2 = (wl2) zzVarA4.getValue();
            long j3 = wl2Var2.a;
            cz2Var2 = cz2Var;
            ick.c(zk4Var3.a(wl2Var2), ul8.N(233776225, new gm(cz2Var2, (byte) 18), uu5Var2), uu5Var2, 56);
            uu5Var2.r(true);
            f4 = f8;
            sr9Var3 = sr9Var6;
        } else {
            cz2Var2 = cz2Var;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
            sr9Var3 = sr9Var2;
            f4 = f3;
        }
        f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final cz2 cz2Var4 = cz2Var2;
            f0dVarW.d = new ut5() { // from class: lz7
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    uh7.k(et5Var, z, sr9Var3, f4, cz2Var4, (uu5) obj, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void l(final boolean z, final boolean z2, final int i, final int i2, final boolean z3, final boolean z4, final boolean z5, final boolean z6, final et5 et5Var, final et5 et5Var2, final et5 et5Var3, final sr9 sr9Var, uu5 uu5Var, final int i3) {
        uu5 uu5Var2;
        jy1 jy1Var;
        boolean z7;
        sr9 sr9Var2;
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        uu5Var.k0(-851907278);
        int i4 = i3 | (uu5Var.h(z) ? 4 : 2) | (uu5Var.h(z2) ? 32 : 16) | (uu5Var.e(i) ? 256 : 128) | (uu5Var.e(i2) ? 2048 : 1024) | (uu5Var.h(z3) ? 16384 : 8192) | (uu5Var.h(z4) ? 131072 : 65536) | (uu5Var.h(z5) ? 1048576 : 524288) | (uu5Var.h(z6) ? 8388608 : 4194304) | (uu5Var.i(et5Var) ? 67108864 : 33554432) | (uu5Var.i(et5Var2) ? 536870912 : 268435456);
        if (uu5Var.Y(i4 & 1, ((i4 & 306783379) == 306783378 && (('0' | (uu5Var.i(et5Var3) ? (char) 4 : (char) 2)) & 19) == 18) ? false : true)) {
            sr9 sr9VarG0 = leg.G0(ttf.f(sr9Var, 1.0f), 4.0f, 8.0f);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.D, uu5Var, 6);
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
            sr9 sr9VarB = pr9.q;
            jy1 jy1Var2 = a13.a;
            if (z4) {
                uu5Var.i0(1908722635);
                final zz zzVarY = qgl.Y(Boolean.valueOf(z), new tm1(14, 1.3f), uu5Var, i4 & 14);
                vm1 vm1VarE0 = qgl.e0(z, et5Var, uu5Var);
                final String strD0 = ual.d0(z ? R.string.liked : R.string.like, uu5Var);
                boolean zG = ((i4 & 112) == 32) | uu5Var.g(vm1VarE0);
                Object objT = uu5Var.T();
                if (zG || objT == jy1Var2) {
                    objT = new se1(z2, vm1VarE0, (byte) 4);
                    uu5Var.t0(objT);
                }
                et5 et5Var4 = (et5) objT;
                if (z5) {
                    uu5Var.i0(1308510846);
                    boolean zG2 = uu5Var.g(strD0);
                    Object objT2 = uu5Var.T();
                    if (zG2 || objT2 == jy1Var2) {
                        objT2 = new bf6(strD0, (byte) 8);
                        uu5Var.t0(objT2);
                    }
                    sr9 sr9VarB2 = a8e.b(sr9VarB, false, (gt5) objT2);
                    uu5Var.r(false);
                    sr9Var2 = sr9VarB2;
                } else {
                    uu5Var.i0(1308512286);
                    uu5Var.r(false);
                    sr9Var2 = sr9VarB;
                }
                jy1Var = jy1Var2;
                uu5Var2 = uu5Var;
                k(et5Var4, z, sr9Var2, 0.0f, ul8.N(98485111, new vt5() { // from class: mz7
                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        uu5 uu5Var3;
                        yhd yhdVar = (yhd) obj;
                        uu5 uu5Var4 = (uu5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        yhdVar.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= uu5Var4.g(yhdVar) ? 4 : 2;
                        }
                        byte b2 = 0;
                        if (uu5Var4.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                            if (z2) {
                                uu5Var4.i0(507343580);
                                uu5Var3 = uu5Var4;
                                r4c.a(ttf.p(pr9.q, 20.0f), ((wl2) uu5Var4.k(a73.a)).a, 2.0f, 0L, 0, 0.0f, uu5Var3, 390, 56);
                                uu5Var3.r(false);
                            } else {
                                uu5Var4.i0(507585008);
                                Boolean boolValueOf = Boolean.valueOf(z);
                                Object objT3 = uu5Var4.T();
                                if (objT3 == a13.a) {
                                    objT3 = new rw7((byte) 1);
                                    uu5Var4.t0(objT3);
                                }
                                rn3.b(boolValueOf, null, (gt5) objT3, null, "likeIcon", null, ul8.N(1398882352, new jz7(zzVarY, b2), uu5Var4), uu5Var4, 1597824, 42);
                                uu5Var3 = uu5Var4;
                                uu5Var3.r(false);
                            }
                            boolean z8 = z5;
                            if (z8) {
                                uu5Var3.i0(508211115);
                            } else {
                                uu5Var3.i0(154940743);
                                uh7.x(yhdVar, strD0, uu5Var3, iIntValue & 14);
                            }
                            uu5Var3.r(false);
                            uh7.w(i, 0, uu5Var3, z8);
                        } else {
                            uu5Var4.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var), uu5Var2, 196614 | ((i4 << 6) & 896), 8);
                uu5Var2.r(false);
            } else {
                jy1Var = jy1Var2;
                uu5Var2 = uu5Var;
                uu5Var2.i0(1910199692);
                uu5Var2.r(false);
            }
            if (z3) {
                uu5Var2.i0(1910244983);
                final String strD1 = ual.d0(R.string.comments, uu5Var2);
                if (z5 != 0) {
                    uu5Var2.i0(1308553150);
                    boolean zG3 = uu5Var2.g(strD1);
                    Object objT3 = uu5Var2.T();
                    if (zG3 || objT3 == jy1Var) {
                        objT3 = new bf6(strD1, (byte) 9);
                        uu5Var2.t0(objT3);
                    }
                    z7 = false;
                    sr9VarB = a8e.b(sr9VarB, false, (gt5) objT3);
                } else {
                    z7 = false;
                    uu5Var2.i0(1308554590);
                }
                uu5Var2.r(z7);
                k(et5Var2, false, sr9VarB, 0.0f, ul8.N(1984851182, new vt5() { // from class: nz7
                    @Override // defpackage.vt5
                    public final Object g(Object obj, Object obj2, Object obj3) {
                        yhd yhdVar = (yhd) obj;
                        uu5 uu5Var3 = (uu5) obj2;
                        int iIntValue = ((Integer) obj3).intValue();
                        yhdVar.getClass();
                        if ((iIntValue & 6) == 0) {
                            iIntValue |= uu5Var3.g(yhdVar) ? 4 : 2;
                        }
                        if (uu5Var3.Y(iIntValue & 1, (iIntValue & 19) != 18)) {
                            rs6.a(sy1.O(), null, ttf.p(pr9.q, 20.0f), 0L, uu5Var3, 432, 8);
                            boolean z8 = z5;
                            if (z8) {
                                uu5Var3.i0(1886974516);
                            } else {
                                uu5Var3.i0(476511646);
                                uh7.x(yhdVar, strD1, uu5Var3, iIntValue & 14);
                            }
                            uu5Var3.r(false);
                            uh7.w(i2, 0, uu5Var3, z8);
                        } else {
                            uu5Var3.b0();
                        }
                        return woi.a;
                    }
                }, uu5Var2), uu5Var2, 196998 | ((i4 >> 24) & 112), 8);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1910757196);
                uu5Var2.r(false);
            }
            if (z5 != 0) {
                uu5Var2.i0(1910799015);
                k(qgl.e0(z6, et5Var3, uu5Var2), z6, null, 1.6f, ul8.N(919883951, new u10((byte) 10, z6), uu5Var2), uu5Var2, 221190 | ((i4 >> 15) & 896), 4);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(1911326604);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
        } else {
            z5 = z5;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            final boolean z8 = z5;
            f0dVarW.d = new ut5(z, z2, i, i2, z3, z4, z8, z6, et5Var, et5Var2, et5Var3, sr9Var, i3) { // from class: oz7
                public final /* synthetic */ et5 A;
                public final /* synthetic */ et5 B;
                public final /* synthetic */ et5 C;
                public final /* synthetic */ sr9 D;
                public final /* synthetic */ boolean q;
                public final /* synthetic */ boolean t;
                public final /* synthetic */ int u;
                public final /* synthetic */ int v;
                public final /* synthetic */ boolean w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ boolean z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    uh7.l(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    public static final void m(String str, et5 et5Var, et5 et5Var2, et5 et5Var3, sr9 sr9Var, Boolean bool, et5 et5Var4, uu5 uu5Var, int i, int i2) {
        Boolean bool2;
        int i3;
        et5 et5Var5;
        int i4;
        sr9 sr9Var2;
        et5 et5Var6;
        Boolean bool3;
        et5 et5Var7;
        str.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        et5Var3.getClass();
        uu5Var.k0(1607231060);
        int i5 = i | (uu5Var.g(str) ? 4 : 2);
        if ((i & 48) == 0) {
            i5 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        int i6 = i5 | (uu5Var.i(et5Var2) ? 256 : 128) | (uu5Var.i(et5Var3) ? 2048 : 1024);
        int i7 = i6 | 24576;
        int i8 = i2 & 32;
        if (i8 != 0) {
            i3 = i6 | 221184;
            bool2 = bool;
        } else {
            bool2 = bool;
            i3 = i7 | (uu5Var.g(bool2) ? 131072 : 65536);
        }
        int i9 = i2 & 64;
        if (i9 != 0) {
            i4 = i3 | 1572864;
            et5Var5 = et5Var4;
        } else {
            et5Var5 = et5Var4;
            i4 = i3 | (uu5Var.i(et5Var5) ? 1048576 : 524288);
        }
        int i10 = i4;
        if (uu5Var.Y(i10 & 1, (599187 & i10) != 599186)) {
            if (i8 != 0) {
                bool2 = null;
            }
            Boolean bool4 = bool2;
            if (i9 != 0) {
                Object objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = new n08((byte) 11);
                    uu5Var.t0(objT);
                }
                et5Var7 = (et5) objT;
            } else {
                et5Var7 = et5Var5;
            }
            pr9 pr9Var = pr9.q;
            qf2.a(et5Var, pr9Var, null, 0L, null, null, null, ul8.N(1329314477, new tg0((Object) str, (Object) et5Var2, (Object) bool4, (Object) et5Var7, (Object) et5Var3, (byte) 6), uu5Var), uu5Var, ((i10 >> 3) & 14) | 12582960, 124);
            sr9Var2 = pr9Var;
            bool3 = bool4;
            et5Var6 = et5Var7;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
            et5Var6 = et5Var5;
            bool3 = bool2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t14(str, et5Var, et5Var2, et5Var3, sr9Var2, bool3, et5Var6, i, i2);
        }
    }

    public static final void n(int i, uu5 uu5Var, sr9 sr9Var, String str) {
        String str2;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        uu5Var2.k0(-166778679);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            sr9 sr9VarG0 = leg.G0(sr9Var, 32.0f, 48.0f);
            bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.H, uu5Var2, 54);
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
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            jw6 jw6VarB = yg7.c;
            if (jw6VarB == null) {
                iw6 iw6Var = new iw6("Outlined.Lock", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                h1g h1gVar = new h1g(-72057594037927936L);
                q6b q6bVar = new q6b();
                q6bVar.j(18.0f, 8.0f);
                q6bVar.g(-1.0f);
                q6bVar.h(17.0f, 6.0f);
                q6bVar.e(0.0f, -2.76f, -2.24f, -5.0f, -5.0f, -5.0f);
                q6bVar.l(7.0f, 3.24f, 7.0f, 6.0f);
                q6bVar.o(2.0f);
                q6bVar.h(6.0f, 8.0f);
                q6bVar.e(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                q6bVar.o(10.0f);
                q6bVar.e(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                q6bVar.g(12.0f);
                q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                q6bVar.h(20.0f, 10.0f);
                q6bVar.e(0.0f, -1.1f, -0.9f, -2.0f, -2.0f, -2.0f);
                q6bVar.c();
                q6bVar.j(9.0f, 6.0f);
                q6bVar.e(0.0f, -1.66f, 1.34f, -3.0f, 3.0f, -3.0f);
                q6bVar.m(3.0f, 1.34f, 3.0f, 3.0f);
                q6bVar.o(2.0f);
                cg5.x(q6bVar, 9.0f, 8.0f, 9.0f, 6.0f);
                q6bVar.j(18.0f, 20.0f);
                q6bVar.h(6.0f, 20.0f);
                tb2.C(q6bVar, 6.0f, 10.0f, 12.0f, 10.0f);
                q6bVar.j(12.0f, 17.0f);
                q6bVar.e(1.1f, 0.0f, 2.0f, -0.9f, 2.0f, -2.0f);
                q6bVar.m(-0.9f, -2.0f, -2.0f, -2.0f);
                q6bVar.m(-2.0f, 0.9f, -2.0f, 2.0f);
                q6bVar.m(0.9f, 2.0f, 2.0f, 2.0f);
                q6bVar.c();
                iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
                jw6VarB = iw6Var.b();
                yg7.c = jw6VarB;
            }
            sr9 sr9VarP = ttf.p(pr9.q, 40.0f);
            zk4 zk4Var = sl8.a;
            rs6.a(jw6VarB, null, sr9VarP, ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var2, 432, 0);
            str2 = str;
            r4h.b(str2, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.j, uu5Var, i2 & 14, 0, 130042);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            str2 = str;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new md(str2, sr9Var, i, (byte) 8);
        }
    }

    public static final void o(String str, String str2, sr9 sr9Var, uu5 uu5Var, int i) {
        str.getClass();
        uu5Var.k0(1913083167);
        int i2 = (uu5Var.g(str) ? 4 : 2) | i | (uu5Var.g(str2) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            Object objDecode = (edg.E0(str, "data:image", false) && xcg.K0(str, "base64", false)) ? Base64.decode(xcg.r1(str, "base64,", str), 0) : str;
            l6g l6gVar = st.b;
            hv6 hv6Var = new hv6((Context) uu5Var.k(l6gVar));
            hv6Var.c = objDecode;
            hv6Var.c(wsf.c);
            mv6.a(hv6Var, true);
            kv6 kv6VarA = hv6Var.a();
            n3 n3Var = jj0.M;
            jy1 jy1Var = s73.b;
            bzc bzcVarA = nsf.a((Context) uu5Var.k(l6gVar));
            bj0 bj0Var = (bj0) uu5Var.k(s88.a);
            uu5Var.i0(-1242991349);
            Trace.beginSection("rememberAsyncImagePainter");
            try {
                kv6 kv6VarC = awi.c(kv6VarA, uu5Var);
                awi.f(kv6VarC);
                cj0 cj0Var = new cj0(bzcVarA, kv6VarC, bj0Var);
                Object objT = uu5Var.T();
                jy1 jy1Var2 = a13.a;
                if (objT == jy1Var2) {
                    objT = new jj0(cj0Var);
                    uu5Var.t0(objT);
                }
                jj0 jj0Var = (jj0) objT;
                Object objT2 = uu5Var.T();
                if (objT2 == jy1Var2) {
                    objT2 = jn4.B(uu5Var);
                    uu5Var.t0(objT2);
                }
                jj0Var.D = (hc3) objT2;
                jj0Var.E = n3Var;
                jj0Var.F = null;
                jj0Var.G = jy1Var;
                jj0Var.H = awi.a(uu5Var);
                jj0Var.l(cj0Var);
                uu5Var.r(false);
                Trace.endSection();
                qt.a(sr9Var, xe8.y, ul8.N(-934771467, new k08((Object) jj0Var, (Object) str2, (byte) 3), uu5Var), uu5Var, 3126, 4);
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new yd3(str, str2, sr9Var, i, (byte) 29);
        }
    }

    public static final void p(qh9 qh9Var, boolean z, et5 et5Var, uu5 uu5Var, int i) {
        String strValueOf;
        long j;
        boolean z2;
        qh9 qh9Var2 = qh9Var;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1424611548);
        int i2 = i | (uu5Var2.i(qh9Var2) ? 4 : 2) | (uu5Var2.h(z) ? 32 : 16) | (uu5Var2.i(et5Var) ? 256 : 128);
        if (uu5Var2.Y(i2 & 1, (i2 & 147) != 146)) {
            sr9 sr9VarH0 = leg.H0(ayc.q(b3.h(8.0f, 8.0f, 8.0f, 8.0f, ttf.f(pr9.q, 1.0f)), false, null, new hgd(0), et5Var, 11), 0.0f, 8.0f, 1);
            xhd xhdVarA = uhd.a(new ee0(12.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarH0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z3 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z3) {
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
            fcb.i(qh9Var2.f, qh9Var2.c, null, 48.0f, 0.0f, 0L, 0L, null, null, null, null, uu5Var, 3072, 4052);
            xj7 xj7Var = new xj7(1.0f, true);
            bo2 bo2VarA = zn2.a(new ee0(2.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var, xj7Var);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF1);
            qh9Var2 = qh9Var;
            String str = qh9Var2.c;
            t5h t5hVar = akd.o(uu5Var).i;
            po5 po5Var = po5.z;
            r4h.b(str, null, 0L, null, 0L, null, po5Var, 0L, null, null, 0L, 2, false, 2, 0, null, t5hVar, uu5Var, 1572864, 24960, 110526);
            uu5Var2 = uu5Var;
            Integer num = qh9Var2.d;
            if (num == null) {
                uu5Var2.i0(-620726128);
                uu5Var2.r(false);
                z2 = false;
            } else {
                uu5Var2.i0(-620726127);
                int iIntValue = num.intValue();
                if (z) {
                    uu5Var2.i0(-1864968162);
                    strValueOf = ual.e0(R.string.needs_attention_year_same, new Object[]{Integer.valueOf(iIntValue)}, uu5Var2);
                    uu5Var2.r(false);
                } else {
                    uu5Var2.i0(-1864966190);
                    uu5Var2.r(false);
                    strValueOf = String.valueOf(iIntValue);
                }
                t5h t5hVar2 = akd.o(uu5Var2).n;
                if (z) {
                    uu5Var2.i0(-1864959437);
                    uu5Var2.r(false);
                    float f2 = r9g.a;
                    j = -56138606992949248L;
                } else {
                    po5Var = po5.x;
                    uu5Var2.i0(-1864958056);
                    j = akd.n(uu5Var2).s;
                    uu5Var2.r(false);
                }
                String str2 = strValueOf;
                z2 = false;
                r4h.b(str2, null, j, null, 0L, null, po5Var, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var, 0, 0, 131002);
                uu5Var2 = uu5Var;
                uu5Var2.r(false);
            }
            String str3 = qh9Var2.e;
            if (str3 == null || xcg.X0(str3)) {
                str3 = null;
            }
            if (str3 == null) {
                uu5Var2.i0(-620244512);
                uu5Var2.r(z2);
            } else {
                uu5Var2.i0(-620244511);
                r4h.b(str3, null, akd.n(uu5Var2).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, akd.o(uu5Var2).l, uu5Var, 0, 24960, 110586);
                uu5Var2 = uu5Var;
                uu5Var2.r(z2);
            }
            uu5Var2.r(true);
            rs6.a(cs4.K(), null, null, akd.n(uu5Var2).s, uu5Var2, 48, 4);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) qh9Var2, z, (Object) et5Var, i, (byte) 9);
        }
    }

    public static final void q(ll8 ll8Var, String str, gt5 gt5Var, gt5 gt5Var2, et5 et5Var, uu5 uu5Var, int i) {
        uu5Var.k0(1552239300);
        int i2 = i | (uu5Var.i(ll8Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.i(gt5Var2) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192);
        if (uu5Var.Y(i2 & 1, (i2 & 9363) != 9362)) {
            boolean zG = uu5Var.g(ll8Var.a.a);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (zG || objT == obj) {
                objT = tl8.B(ll8Var.b);
                uu5Var.t0(objT);
            }
            e4a e4aVar = (e4a) objT;
            String str2 = (String) e4aVar.getValue();
            boolean zG2 = uu5Var.g(e4aVar) | uu5Var.i(ll8Var) | ((i2 & 896) == 256);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == obj) {
                Object it7Var = new it7(ll8Var, gt5Var, e4aVar, null, (byte) 21);
                uu5Var.t0(it7Var);
                objT2 = it7Var;
            }
            jn4.h((ut5) objT2, uu5Var, str2);
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(1564622557, new tg0(ll8Var, str, e4aVar, gt5Var, gt5Var2), uu5Var), uu5Var, ((i2 >> 12) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kz0((byte) 22, i, et5Var, (Object) ll8Var, (Object) str, (Object) gt5Var, (Object) gt5Var2);
        }
    }

    public static final void r(jw6 jw6Var, String str, String str2, uu5 uu5Var, int i, int i2) {
        String str3;
        int i3;
        String str4;
        sr9 sr9VarB;
        uu5 uu5Var2 = uu5Var;
        str.getClass();
        uu5Var2.k0(208682994);
        byte b2 = 2;
        int i4 = i | (uu5Var2.g(jw6Var) ? 4 : 2) | (uu5Var2.g(str) ? 32 : 16);
        int i5 = i2 & 4;
        if (i5 != 0) {
            i3 = i4 | 384;
            str3 = str2;
        } else {
            str3 = str2;
            i3 = i4 | (uu5Var2.g(str3) ? 256 : 128);
        }
        int i6 = i3;
        if (uu5Var2.Y(i6 & 1, (i6 & 147) != 146)) {
            String str5 = i5 != 0 ? null : str3;
            pr9 pr9Var = pr9.q;
            jy1 jy1Var = a13.a;
            if (str5 != null) {
                uu5Var2.i0(2057628886);
                boolean z = (i6 & 896) == 256;
                Object objT = uu5Var2.T();
                if (z || objT == jy1Var) {
                    objT = new bj9(str5, b2);
                    uu5Var2.t0(objT);
                }
                sr9VarB = a8e.a(pr9Var, (gt5) objT);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(2057723498);
                Object objT2 = uu5Var2.T();
                if (objT2 == jy1Var) {
                    objT2 = new c7a((byte) 23);
                    uu5Var2.t0(objT2);
                }
                sr9VarB = a8e.b(pr9Var, true, (gt5) objT2);
                uu5Var2.r(false);
            }
            xhd xhdVarA = uhd.a(new ee0(4.0f, true, new ds()), xe8.E, uu5Var2, 54);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarB);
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
            sr9 sr9VarP = ttf.p(pr9Var, 14.0f);
            zk4 zk4Var = sl8.a;
            rs6.a(jw6Var, null, sr9VarP, ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var2, (i6 & 14) | 432, 0);
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.n, uu5Var, (i6 >> 3) & 14, 24960, 110586);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            str4 = str5;
        } else {
            uu5Var2.b0();
            str4 = str3;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new zs0((byte) 7, i, i2, jw6Var, str, str4);
        }
    }

    public static final void s(v2 v2Var, t8g t8gVar, et5 et5Var, sr9 sr9Var, Float f2, float f3, xl9 xl9Var, dvf dvfVar, uu5 uu5Var, int i) {
        et5 et5Var2;
        xl9 xl9Var2;
        dvf dvfVar2;
        dvf dvfVar3;
        v2Var.getClass();
        t8gVar.getClass();
        et5Var.getClass();
        uu5Var.k0(263734827);
        int i2 = (uu5Var.g(v2Var) ? 4 : 2) | i | (uu5Var.g(t8gVar) ? 32 : 16);
        if ((i & 384) == 0) {
            et5Var2 = et5Var;
            i2 |= uu5Var.i(et5Var2) ? 256 : 128;
        } else {
            et5Var2 = et5Var;
        }
        int i3 = i2 | (uu5Var.g(sr9Var) ? 2048 : 1024) | 14155776;
        boolean z = false;
        if (uu5Var.Y(i3 & 1, (4793491 & i3) != 4793490)) {
            sr9 sr9VarH = ttf.h(ttf.f(sr9Var, 1.0f), f3);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = new md9((byte) 10);
                uu5Var.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9VarH, (gt5) objT);
            boolean zH = ((i3 & 14) == 4) | uu5Var.h(false) | ((i3 & 112) == 32) | ((i3 & 896) == 256);
            Object objT2 = uu5Var.T();
            dvf dvfVar4 = dvf.t;
            if (zH || objT2 == jy1Var) {
                dvfVar3 = dvfVar4;
                cb3 cb3Var = new cb3(v2Var, f2, z, dvfVar3, t8gVar, et5Var2);
                uu5Var.t0(cb3Var);
                objT2 = cb3Var;
            } else {
                dvfVar3 = dvfVar4;
            }
            ayc.k(uu5Var, bv3.s(sr9VarA, (gt5) objT2));
            xl9Var2 = xl9.q;
            dvfVar2 = dvfVar3;
        } else {
            uu5Var.b0();
            xl9Var2 = xl9Var;
            dvfVar2 = dvfVar;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ul9(v2Var, t8gVar, et5Var, sr9Var, f2, f3, xl9Var2, dvfVar2, i);
        }
    }

    public static final void t(final et5 et5Var, long j, final fq9 fq9Var, cz2 cz2Var, uu5 uu5Var, int i) {
        int i2;
        fq9 fq9Var2;
        final eh7 eh7Var;
        Object obj;
        boolean z;
        boolean z2;
        byte b2;
        long j2 = j;
        uu5Var.k0(-85756322);
        if ((i & 6) == 0) {
            i2 = (uu5Var.i(et5Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.f(j2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            fq9Var2 = fq9Var;
            i2 |= uu5Var.g(fq9Var2) ? 256 : 128;
        } else {
            fq9Var2 = fq9Var;
        }
        if ((i & 3072) == 0) {
            i2 |= uu5Var.i(cz2Var) ? 2048 : 1024;
        }
        int i3 = i2;
        if (uu5Var.Y(i3 & 1, (i3 & 1171) != 1170)) {
            uu5Var.d0();
            if ((i & 1) != 0 && !uu5Var.D()) {
                uu5Var.b0();
            }
            uu5Var.s();
            View view = (View) uu5Var.k(st.f);
            w04 w04Var = (w04) uu5Var.k(x13.e);
            eh7 eh7Var2 = (eh7) uu5Var.k(x13.j);
            su5 su5VarB0 = ayc.b0(uu5Var);
            e4a e4aVarN = tl8.N(cz2Var, uu5Var);
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            Object obj2 = a13.a;
            if (objT == obj2) {
                objT = new gq9((byte) 0);
                uu5Var.t0(objT);
            }
            UUID uuid = (UUID) bf3.W(objArr, (et5) objT, uu5Var, 48);
            boolean zG = uu5Var.g(view) | uu5Var.g(w04Var);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == obj2) {
                eh7Var = eh7Var2;
                obj = obj2;
                z = true;
                z2 = false;
                cq9 cq9Var = new cq9(et5Var, fq9Var2, j2, view, eh7Var, w04Var, uuid);
                j2 = j2;
                cz2 cz2Var2 = new cz2(1379699857, true, new iu(e4aVarN, (byte) 3));
                bq9 bq9Var = cq9Var.A;
                bq9Var.setParentCompositionContext(su5VarB0);
                bq9Var.D.setValue(cz2Var2);
                bq9Var.E = true;
                bq9Var.d();
                uu5Var.t0(cq9Var);
                objT2 = cq9Var;
            } else {
                obj = obj2;
                eh7Var = eh7Var2;
                z = true;
                z2 = false;
            }
            final cq9 cq9Var2 = (cq9) objT2;
            boolean zI = uu5Var.i(cq9Var2);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == obj) {
                b2 = 4;
                objT3 = new o69(cq9Var2, b2);
                uu5Var.t0(objT3);
            } else {
                b2 = 4;
            }
            jn4.c(cq9Var2, (gt5) objT3, uu5Var);
            boolean zI2 = uu5Var.i(cq9Var2) | ((i3 & 14) == b2 ? z : z2) | ((i3 & 896) == 256 ? z : z2);
            if ((((i3 & 112) ^ 48) <= 32 || !uu5Var.f(j2)) && (i3 & 48) != 32) {
                z = z2;
            }
            boolean zE = zI2 | z | uu5Var.e(eh7Var.ordinal());
            Object objT4 = uu5Var.T();
            if (zE || objT4 == obj) {
                final long j3 = j2;
                objT4 = new et5() { // from class: hq9
                    @Override // defpackage.et5
                    public final Object b() {
                        cq9Var2.e(et5Var, fq9Var, j3, eh7Var);
                        return woi.a;
                    }
                };
                uu5Var.t0(objT4);
            }
            jn4.p((et5) objT4, uu5Var);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new p01(et5Var, j, fq9Var, cz2Var, i);
        }
    }

    public static final void u(l8a l8aVar, et5 et5Var, uu5 uu5Var, int i) {
        l8a l8aVar2;
        uu5 uu5Var2;
        Object y7aVar;
        String str;
        e4a e4aVar;
        Integer num;
        jy1 jy1Var;
        String strL;
        String strE0;
        int i2;
        l8a l8aVar3;
        final l8a l8aVar4;
        String str2;
        l8a l8aVar5 = l8aVar;
        l8aVar5.getClass();
        et5Var.getClass();
        uu5Var.k0(-1438764742);
        int i3 = (uu5Var.i(l8aVar5) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            e4a e4aVarB = zsk.B(l8aVar5.t, uu5Var);
            boolean zBooleanValue = ((Boolean) uu5Var.k(n86.a)).booleanValue();
            Object objT = uu5Var.T();
            jy1 jy1Var2 = a13.a;
            if (objT == jy1Var2) {
                objT = cg5.f(uu5Var);
            }
            cyf cyfVar = (cyf) objT;
            String strN = e77.n(((b8a) e4aVarB.getValue()).a, uu5Var);
            String strE1 = ual.e0(R.string.needs_attention_title, new Object[]{strN}, uu5Var);
            e4a e4aVarC0 = rpe.c0(uu5Var);
            mx6 mx6Var = ((b8a) e4aVarB.getValue()).c;
            byte b2 = 3;
            do7 do7VarA = fo7.a(0, 3, uu5Var);
            String strD0 = ual.d0(R.string.needs_attention_snack_removed, uu5Var);
            String strD1 = ual.d0(R.string.undo, uu5Var);
            Object[] objArr = new Object[0];
            boolean zG = uu5Var.g(e4aVarB);
            Object objT2 = uu5Var.T();
            if (zG || objT2 == jy1Var2) {
                objT2 = new my9(e4aVarB, b2);
                uu5Var.t0(objT2);
            }
            c4b c4bVar = (c4b) bf3.W(objArr, (et5) objT2, uu5Var, 0);
            Resources resources = ((Context) uu5Var.k(st.b)).getResources();
            boolean zI = uu5Var.i(l8aVar5) | uu5Var.i(resources) | uu5Var.g(strN);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == jy1Var2) {
                str = strD1;
                y7aVar = new y7a((Object) l8aVar5, (Object) resources, (Object) strN, (Object) cyfVar, (ja3) null, (byte) 0);
                l8aVar5 = l8aVar5;
                cyfVar = cyfVar;
                uu5Var.t0(y7aVar);
            } else {
                y7aVar = objT3;
                str = strD1;
            }
            jn4.h((ut5) y7aVar, uu5Var, l8aVar5);
            Integer numValueOf = Integer.valueOf(((b8a) e4aVarB.getValue()).i);
            boolean zG2 = uu5Var.g(e4aVarB) | uu5Var.g(c4bVar) | uu5Var.g(strD0) | uu5Var.g(str) | uu5Var.i(l8aVar5);
            Object objT4 = uu5Var.T();
            if (zG2 || objT4 == jy1Var2) {
                e4aVar = e4aVarB;
                String str3 = str;
                num = numValueOf;
                jy1Var = jy1Var2;
                y53 y53Var = new y53(cyfVar, strD0, str3, l8aVar5, e4aVar, c4bVar, null, (byte) 3);
                uu5Var.t0(y53Var);
                objT4 = y53Var;
            } else {
                num = numValueOf;
                e4aVar = e4aVarB;
                jy1Var = jy1Var2;
            }
            jn4.h((ut5) objT4, uu5Var, num);
            e4a e4aVar2 = e4aVar;
            final byte b3 = 0;
            ick.c(rb1.a.a(new sb1()), ul8.N(87667834, new oa2(do7VarA, cyfVar, zBooleanValue, strE1, et5Var, mx6Var, l8aVar, strN, e4aVar2, e4aVarC0), uu5Var), uu5Var, 48);
            fq1 fq1Var = ((b8a) e4aVar2.getValue()).e;
            if (fq1Var == null) {
                uu5Var.i0(1540946381);
                uu5Var.r(false);
                l8aVar3 = l8aVar;
                uu5Var2 = uu5Var;
            } else {
                uu5Var.i0(1540946382);
                cq1 cq1Var = fq1Var.a;
                boolean zI2 = uu5Var.i(l8aVar);
                Object objT5 = uu5Var.T();
                if (zI2 || objT5 == jy1Var) {
                    ut7 ut7Var = new ut7(0, l8aVar, l8a.class, "dismissBulk", "dismissBulk()V", 0, (byte) 11);
                    uu5Var.t0(ut7Var);
                    objT5 = ut7Var;
                }
                et5 et5Var2 = (et5) ((fu5) objT5);
                boolean zI3 = uu5Var.i(l8aVar);
                Object objT6 = uu5Var.T();
                if (zI3 || objT6 == jy1Var) {
                    ut7 ut7Var2 = new ut7(0, l8aVar, l8a.class, "confirmBulk", "confirmBulk()V", 0, (byte) 12);
                    uu5Var.t0(ut7Var2);
                    objT6 = ut7Var2;
                }
                et5 et5Var3 = (et5) ((fu5) objT6);
                wv0 wv0Var = ((b8a) e4aVar2.getValue()).a;
                int iOrdinal = cq1Var.ordinal();
                if (iOrdinal == 0) {
                    strL = cg5.l(uu5Var, -1446197862, R.string.needs_attention_match_all_title, uu5Var, false);
                } else if (iOrdinal == 1) {
                    uu5Var.i0(-1446193817);
                    strL = (String) xg7.s0(fq1Var.b, strN, uu5Var).q;
                    uu5Var.r(false);
                } else {
                    if (iOrdinal != 2) {
                        throw q8k.g(-1446199166, uu5Var, false);
                    }
                    strL = cg5.l(uu5Var, -1446192453, R.string.needs_attention_remove_all_title, uu5Var, false);
                }
                String str4 = strL;
                int iOrdinal2 = cq1Var.ordinal();
                if (iOrdinal2 == 0) {
                    uu5Var.i0(-1446187866);
                    strE0 = ual.e0(R.string.needs_attention_match_all_body, new Object[]{strN}, uu5Var);
                    uu5Var.r(false);
                } else if (iOrdinal2 == 1) {
                    strE0 = cg5.l(uu5Var, -1446184583, R.string.needs_attention_retry_all_body, uu5Var, false);
                } else {
                    if (iOrdinal2 != 2) {
                        throw q8k.g(-1446189158, uu5Var, false);
                    }
                    strE0 = cg5.l(uu5Var, -1446181670, R.string.needs_attention_remove_all_body, uu5Var, false);
                }
                String str5 = strE0;
                int iOrdinal3 = cq1Var.ordinal();
                if (iOrdinal3 == 0) {
                    i2 = R.string.needs_attention_match_all;
                } else if (iOrdinal3 == 1) {
                    i2 = R.string.needs_attention_retry_all;
                } else {
                    if (iOrdinal3 != 2) {
                        qp3.c();
                        return;
                    }
                    i2 = R.string.needs_attention_remove_all;
                }
                uu5Var2 = uu5Var;
                l8aVar3 = l8aVar;
                f5d.b(et5Var2, et5Var3, wv0Var, str4, str5, ual.d0(i2, uu5Var), false, null, null, uu5Var2, 0, 448);
                uu5Var2.r(false);
            }
            final gx4 gx4Var = ((b8a) e4aVar2.getValue()).g;
            if (gx4Var == null) {
                uu5Var2.i0(1542143570);
                uu5Var2.r(false);
                str2 = strN;
            } else {
                uu5Var2.i0(1542143571);
                boolean zI4 = uu5Var2.i(l8aVar3);
                Object objT7 = uu5Var2.T();
                if (zI4 || objT7 == jy1Var) {
                    l8aVar4 = l8aVar3;
                    wc9 wc9Var = new wc9(1, l8aVar4, l8a.class, "pickSeason", "pickSeason(I)V", 0, (byte) 10);
                    uu5Var2.t0(wc9Var);
                    objT7 = wc9Var;
                } else {
                    l8aVar4 = l8aVar3;
                }
                gt5 gt5Var = (gt5) ((fu5) objT7);
                boolean zI5 = uu5Var2.i(l8aVar4) | uu5Var2.i(gx4Var);
                Object objT8 = uu5Var2.T();
                if (zI5 || objT8 == jy1Var) {
                    objT8 = new et5() { // from class: u7a
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b4 = b3;
                            woi woiVar = woi.a;
                            gx4 gx4Var2 = gx4Var;
                            l8a l8aVar6 = l8aVar4;
                            switch (b4) {
                                case 0:
                                    l8aVar6.j(gx4Var2.a);
                                    break;
                                default:
                                    l8aVar6.g();
                                    l8aVar6.n(gx4Var2.a);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT8);
                }
                et5 et5Var4 = (et5) objT8;
                boolean zI6 = uu5Var2.i(l8aVar4);
                Object objT9 = uu5Var2.T();
                if (zI6 || objT9 == jy1Var) {
                    wc9 wc9Var2 = new wc9(1, l8aVar4, l8a.class, "placeEpisode", "placeEpisode(Ljava/lang/Integer;)V", 0, (byte) 11);
                    uu5Var2.t0(wc9Var2);
                    objT9 = wc9Var2;
                }
                gt5 gt5Var2 = (gt5) ((fu5) objT9);
                boolean zI7 = uu5Var2.i(l8aVar4) | uu5Var2.i(gx4Var);
                Object objT10 = uu5Var2.T();
                if (zI7 || objT10 == jy1Var) {
                    final byte b4 = 1;
                    objT10 = new et5() { // from class: u7a
                        @Override // defpackage.et5
                        public final Object b() {
                            byte b5 = b4;
                            woi woiVar = woi.a;
                            gx4 gx4Var2 = gx4Var;
                            l8a l8aVar6 = l8aVar4;
                            switch (b5) {
                                case 0:
                                    l8aVar6.j(gx4Var2.a);
                                    break;
                                default:
                                    l8aVar6.g();
                                    l8aVar6.n(gx4Var2.a);
                                    break;
                            }
                            return woiVar;
                        }
                    };
                    uu5Var2.t0(objT10);
                }
                et5 et5Var5 = (et5) objT10;
                boolean zI8 = uu5Var2.i(l8aVar4);
                Object objT11 = uu5Var2.T();
                if (zI8 || objT11 == jy1Var) {
                    ut7 ut7Var3 = new ut7(0, l8aVar4, l8a.class, "closeEpisodes", "closeEpisodes()V", 0, (byte) 13);
                    uu5Var2.t0(ut7Var3);
                    objT11 = ut7Var3;
                }
                l8aVar3 = l8aVar;
                d(gx4Var, r8, gt5Var, et5Var4, gt5Var2, et5Var5, (et5) ((fu5) objT11), uu5Var2, 0);
                str2 = r8;
                uu5Var2.r(false);
            }
            wib wibVar = ((b8a) e4aVar2.getValue()).h;
            if (wibVar == null) {
                uu5Var2.i0(1542557141);
            } else {
                uu5Var2.i0(1542557142);
                vbb.z(wibVar, str2, l8aVar3, uu5Var2, (i3 << 6) & 896);
            }
            uu5Var2.r(false);
            ll8 ll8Var = ((b8a) e4aVar2.getValue()).f;
            if (ll8Var == null) {
                uu5Var2.i0(1542631572);
                uu5Var2.r(false);
                l8aVar2 = l8aVar3;
            } else {
                uu5Var2.i0(1542631573);
                boolean zI9 = uu5Var2.i(l8aVar3);
                Object objT12 = uu5Var2.T();
                if (zI9 || objT12 == jy1Var) {
                    l8aVar2 = l8aVar3;
                    wc9 wc9Var3 = new wc9(1, l8aVar2, l8a.class, "search", "search(Ljava/lang/String;)V", 0, (byte) 12);
                    uu5Var2.t0(wc9Var3);
                    objT12 = wc9Var3;
                } else {
                    l8aVar2 = l8aVar3;
                }
                gt5 gt5Var3 = (gt5) ((fu5) objT12);
                boolean zI10 = uu5Var2.i(l8aVar2);
                Object objT13 = uu5Var2.T();
                if (zI10 || objT13 == jy1Var) {
                    wc9 wc9Var4 = new wc9(1, l8aVar2, l8a.class, "pick", "pick(Lcom/cinopsys/movieshows/data/content/model/MediaSummary;)V", 0, (byte) 13);
                    uu5Var2.t0(wc9Var4);
                    objT13 = wc9Var4;
                }
                gt5 gt5Var4 = (gt5) ((fu5) objT13);
                boolean zI11 = uu5Var2.i(l8aVar2);
                Object objT14 = uu5Var2.T();
                if (zI11 || objT14 == jy1Var) {
                    ut7 ut7Var4 = new ut7(0, l8aVar2, l8a.class, "closeMatch", "closeMatch()V", 0, (byte) 14);
                    uu5Var2.t0(ut7Var4);
                    objT14 = ut7Var4;
                }
                q(ll8Var, str2, gt5Var3, gt5Var4, (et5) ((fu5) objT14), uu5Var2, 0);
                uu5Var2.r(false);
            }
        } else {
            l8aVar2 = l8aVar5;
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kj4(l8aVar2, et5Var, i, (byte) 29);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v25 */
    public static final void v(sui suiVar, sr9 sr9Var, boolean z, uu5 uu5Var, int i) {
        sui suiVar2;
        sr9 sr9Var2;
        e00 e00Var;
        e00 e00Var2;
        float f2;
        ?? r0;
        boolean z2;
        List list = suiVar.o;
        List list2 = suiVar.n;
        String str = suiVar.h;
        String str2 = suiVar.k;
        String strJ = suiVar.j;
        String str3 = suiVar.g;
        uu5Var.k0(-798156654);
        int i2 = i | (uu5Var.i(suiVar) ? 4 : 2) | 48;
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            boolean zG = uu5Var.g(str3);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            String strL = null;
            if (zG || objT == jy1Var) {
                if (str3 == null) {
                    objT = null;
                } else {
                    if (!z) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        gu3 gu3Var = gu3.a;
                        ea8 ea8VarF = gu3.F(str3);
                        if (ea8VarF != null) {
                            objT = x7g.e(ea8VarF, "yMMM");
                        } else {
                            objT = null;
                        }
                    } else {
                        objT = null;
                    }
                }
                uu5Var.t0(objT);
            }
            String str4 = (String) objT;
            boolean zG2 = uu5Var.g(strJ) | uu5Var.g(str2);
            Object objT2 = uu5Var.T();
            if (zG2 || objT2 == jy1Var) {
                if (strJ == null) {
                    strJ = str2 != null ? J(str2) : null;
                }
                objT2 = (strJ == null || !z) ? null : strJ;
                uu5Var.t0(objT2);
            }
            String str5 = (String) objT2;
            boolean zG3 = uu5Var.g(str);
            Object objT3 = uu5Var.T();
            if (zG3 || objT3 == jy1Var) {
                o37 o37VarZ = Z(str);
                if (o37VarZ != null) {
                    gu3 gu3Var2 = gu3.a;
                    strL = gu3.l(uk4.d(q37.a.e().c(o37VarZ)));
                }
                uu5Var.t0(strL);
                objT3 = strL;
            }
            String str6 = (String) objT3;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarG0 = leg.G0(ttf.f(pr9Var, 1.0f), 16.0f, 4.0f);
            bo2 bo2VarA = zn2.a(new ee0(12.0f, true, new ds()), xe8.G, uu5Var, 6);
            int iHashCode = Long.hashCode(uu5Var.U);
            scb scbVarM = uu5Var.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var, sr9VarG0);
            u03.d.getClass();
            uu5Var.m0();
            boolean z3 = uu5Var.T;
            za7 za7Var = ci7.l0;
            if (z3) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var3 = akd.y;
            tl8.P(e00Var3, uu5Var, bo2VarA);
            e00 e00Var4 = akd.x;
            tl8.P(e00Var4, uu5Var, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var5 = akd.z;
            tl8.P(e00Var5, uu5Var, numValueOf);
            tl8.K(uu5Var);
            e00 e00Var6 = akd.w;
            tl8.P(e00Var6, uu5Var, sr9VarF0);
            if (!suiVar.l && str4 == null && str5 == null && str6 == null && suiVar.m == null) {
                uu5Var.i0(1551530586);
                uu5Var.r(false);
                e00Var2 = e00Var4;
                e00Var = e00Var5;
                r0 = 0;
                f2 = 8.0f;
            } else {
                uu5Var.i0(1549106944);
                e00Var = e00Var5;
                e00Var2 = e00Var4;
                f2 = 8.0f;
                dq4.a(null, new ee0(12.0f, true, new ds()), new ee0(8.0f, true, new ds()), xe8.E, 0, 0, ul8.N(-629882744, new vh((Object) suiVar, (Object) str4, (Object) str5, (Object) str6, (byte) 23), uu5Var), uu5Var, 1576368, 49);
                r0 = 0;
                uu5Var.r(false);
            }
            if (list2.isEmpty()) {
                uu5Var.i0(1551623834);
            } else {
                uu5Var.i0(-1751064300);
                B(list2, uu5Var, r0);
            }
            uu5Var.r(r0);
            if (list.isEmpty()) {
                boolean z4 = r0;
                uu5Var.i0(1552269626);
                uu5Var.r(z4);
                z2 = z4;
            } else {
                uu5Var.i0(1551686299);
                Context context = (Context) uu5Var.k(st.b);
                sr9 sr9VarC0 = bf3.c0(pr9Var, bf3.a0(uu5Var), r0);
                xhd xhdVarA = uhd.a(new ee0(f2, true, new ds()), xe8.D, uu5Var, 6);
                int iHashCode2 = Long.hashCode(uu5Var.U);
                scb scbVarM2 = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarC0);
                uu5Var.m0();
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var3, uu5Var, xhdVarA);
                tl8.P(e00Var2, uu5Var, scbVarM2);
                tb2.x(iHashCode2, uu5Var, e00Var, uu5Var);
                Iterator itP = b3.p(uu5Var, sr9VarF1, e00Var6, -1719147025, list);
                while (itP.hasNext()) {
                    vyb vybVar = (vyb) itP.next();
                    String str7 = vybVar.a.q;
                    boolean zI = uu5Var.i(context) | uu5Var.i(vybVar);
                    Object objT4 = uu5Var.T();
                    if (zI || objT4 == jy1Var) {
                        objT4 = new ly9((Object) context, (Object) vybVar, (byte) 9);
                        uu5Var.t0(objT4);
                    }
                    A(str7, (et5) objT4, uu5Var, 0);
                }
                z2 = false;
                lra.x(uu5Var, false, true, false);
            }
            suiVar2 = suiVar;
            String str8 = suiVar2.i;
            if (str8 == null) {
                uu5Var.i0(1552292472);
            } else {
                uu5Var.i0(1552292473);
                dr4.e(str8, null, 3, uu5Var, 384, 2);
            }
            uu5Var.r(z2);
            uu5Var.r(true);
            sr9Var2 = pr9Var;
        } else {
            suiVar2 = suiVar;
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new kd0((Object) suiVar2, (Object) sr9Var2, z, i, (byte) 10);
        }
    }

    public static final void w(int i, int i2, uu5 uu5Var, boolean z) {
        uu5Var.k0(178651036);
        int i3 = (uu5Var.e(i) ? 4 : 2) | i2 | (uu5Var.h(z) ? 32 : 16);
        byte b2 = 0;
        if (!uu5Var.Y(i3 & 1, (i3 & 19) != 18)) {
            uu5Var.b0();
        } else {
            if (i <= 0) {
                f0d f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new kz7(i, z, i2, b2);
                    return;
                }
                return;
            }
            ayc.k(uu5Var, ttf.t(pr9.q, z ? 6.0f : 4.0f));
            String strD = x7g.d(i);
            if (!z) {
                strD = lra.p("(", strD, ")");
            }
            r4h.b(strD, null, wl2.c(0.8f, ((wl2) uu5Var.k(a73.a)).a), null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(sl8.a)).b.n, uu5Var, 0, 0, 131066);
        }
        f0d f0dVarW2 = uu5Var.w();
        if (f0dVarW2 != null) {
            f0dVarW2.d = new kz7(i, z, i2, (byte) 1);
        }
    }

    public static final void x(yhd yhdVar, String str, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-906155723);
        if ((i & 6) == 0) {
            i2 = i | (uu5Var.g(yhdVar) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(str) ? 32 : 16;
        }
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            pr9 pr9Var = pr9.q;
            ayc.k(uu5Var, ttf.t(pr9Var, 8.0f));
            r4h.b(str, yhdVar.b(1.0f, pr9Var, false), 0L, null, 0L, null, po5.y, 0L, null, null, 0L, 2, false, 1, 0, null, ((pl8) uu5Var.k(sl8.a)).b.m, uu5Var, ((i2 >> 3) & 14) | 1572864, 24960, 110524);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new d40((Object) yhdVar, (Object) str, i, (byte) 14);
        }
    }

    public static final void y(String str, et5 et5Var, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-576093167);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.i(et5Var) ? 32 : 16;
        }
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            gjg.a(leg.J0(ttf.f(pr9.q, 1.0f), 0.0f, 4.0f, 0.0f, 0.0f, 13), new z3g(12.0f, 12.0f, 12.0f, 12.0f), ((pl8) uu5Var.k(sl8.a)).a.F, 0L, 0.0f, 0.0f, null, ul8.N(-1091610730, new xz5(b2, et5Var, str), uu5Var), uu5Var, 12582918, 120);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hz7(str, et5Var, i, (byte) 0);
        }
    }

    public static final void z(String str, et5 et5Var, uu5 uu5Var, int i, int i2) {
        et5 et5Var2;
        int i3;
        et5 et5Var3;
        et5 et5Var4;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1452281095);
        int i4 = i | (uu5Var2.g(str) ? 4 : 2);
        int i5 = i2 & 2;
        if (i5 != 0) {
            i3 = i4 | 48;
            et5Var2 = et5Var;
        } else {
            et5Var2 = et5Var;
            i3 = i4 | (uu5Var2.i(et5Var2) ? 32 : 16);
        }
        int i6 = i3;
        if (uu5Var2.Y(i6 & 1, (i6 & 19) != 18)) {
            et5 et5Var5 = i5 != 0 ? null : et5Var2;
            pg1 pg1Var = xe8.H;
            sr9 sr9VarJ0 = leg.J0(pr9.q, 0.0f, 24.0f, 0.0f, 0.0f, 13);
            bo2 bo2VarA = zn2.a(jn4.c, pg1Var, uu5Var2, 48);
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
            tl8.P(akd.y, uu5Var2, bo2VarA);
            tl8.P(akd.x, uu5Var2, scbVarM);
            tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
            tl8.K(uu5Var2);
            tl8.P(akd.w, uu5Var2, sr9VarF0);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, ((pl8) uu5Var2.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, new xyg(3), 0L, 0, false, 0, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.k, uu5Var, i6 & 14, 0, 130042);
            uu5Var2 = uu5Var;
            if (et5Var5 != null) {
                uu5Var2.i0(423527015);
                et5Var4 = et5Var5;
                rpe.y(et5Var4, null, false, null, null, null, dok.m0, uu5Var2, ((i6 >> 3) & 14) | 805306368, 510);
                uu5Var2.r(false);
            } else {
                et5Var4 = et5Var5;
                uu5Var2.i0(423617349);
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
            f0dVarW.d = new ww5(str, et5Var3, i, i2, (byte) 1);
        }
    }
}
