package defpackage;

import android.content.Context;
import android.content.Intent;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.PasswordTransformationMethod;
import android.util.Log;
import android.view.ActionMode;
import android.widget.TextView;
import com.cinopsys.movieshows.R;
import com.revenuecat.purchases.SimulatedStoreErrorDialogActivity;
import j$.util.Collection;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public abstract class s6e {
    public static jw6 a;
    public static jw6 b;
    public static jw6 c;
    public static jw6 d;
    public static jw6 e;
    public static jw6 f;
    public static jw6 g;
    public static jw6 h;

    public static final int A(float f2, float f3, float f4, int i) {
        if (i == 1) {
            return ick.A((f2 + f4) - f3);
        }
        if (i == Integer.MAX_VALUE) {
            return Integer.MAX_VALUE;
        }
        int i2 = i - 2;
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = i - 1;
        return ick.A((f4 * (i3 <= 1 ? i3 : 1)) + (f3 * i2) + f2);
    }

    public static final boolean B(int i, int i2) {
        return i == i2;
    }

    public static pw7 C(String str, String str2, String str3, String str4, Integer num, boolean z, boolean z2, wv0 wv0Var) {
        String str5;
        str.getClass();
        str3.getClass();
        pw7 pw7VarW = bn1.w();
        v(pw7VarW, null, str.concat(z ? " movie" : " tv show"));
        kdh kdhVarZ = Z(wv0Var);
        if (kdhVarZ != null) {
            pw7VarW.add(new jdh(kdhVarZ, z ? bne.f(wv0Var, str2, str3, z2) : bne.i(wv0Var, str2, str3, z2)));
        }
        u(pw7VarW, str4, num, z ? "movie" : "tv", z2, np4.q);
        if (z) {
            pw7VarW.add(new jdh(kdh.C, "https://letterboxd.com/search/".concat(as4.K(str))));
            str5 = "film";
        } else {
            str5 = "TV_series";
        }
        w(pw7VarW, str, str5);
        return bn1.n(pw7VarW);
    }

    public static axf D(rwf rwfVar) {
        ArrayList arrayListR = bn1.R(new ixf(sxf.c(rwfVar.a.q)), new exf(rwfVar.b));
        List list = rwfVar.d;
        sxf sxfVar = sxf.a;
        Class<sxf> cls = sxf.class;
        E(arrayListR, bxf.q, list, new kne(1, sxfVar, cls, "humanize", "humanize$Cinopsys_shared(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 10));
        String strY = y(rwfVar.e, rwfVar.f, null, null);
        if (strY != null) {
            arrayListR.add(new gxf(bxf.t, strY));
        }
        String strY2 = y(rwfVar.g, rwfVar.h, 0, 360);
        if (strY2 != null) {
            arrayListR.add(new hxf(strY2));
        }
        String strY3 = y(rwfVar.i, rwfVar.j, 0, 100);
        if (strY3 != null) {
            arrayListR.add(new gxf(bxf.u, strY3));
        }
        String strY4 = y(rwfVar.k, rwfVar.l, Double.valueOf(0.0d), Double.valueOf(10.0d));
        if (strY4 != null) {
            arrayListR.add(new gxf(bxf.v, strY4));
        }
        E(arrayListR, bxf.w, rwfVar.m, new n6f((byte) 18));
        E(arrayListR, bxf.x, rwfVar.n, new kne(1, sxfVar, cls, "humanize", "humanize$Cinopsys_shared(Ljava/lang/String;)Ljava/lang/String;", 0, (byte) 11));
        E(arrayListR, bxf.y, rwfVar.o, new n6f((byte) 19));
        E(arrayListR, bxf.z, rwfVar.p, new n6f((byte) 20));
        if (rwfVar.q) {
            arrayListR.add(cxf.a);
        }
        if (rwfVar.r) {
            arrayListR.add(dxf.a);
        }
        if (!rwfVar.s.q.isEmpty()) {
            arrayListR.add(fxf.a);
        }
        return new axf(arrayListR);
    }

    public static final void E(ArrayList arrayList, bxf bxfVar, List list, gt5 gt5Var) {
        List<String> listY1 = ql2.y1(ql2.C1(list));
        ArrayList arrayList2 = new ArrayList(rl2.t0(listY1, 10));
        for (String str : listY1) {
            arrayList2.add(new lxf((String) gt5Var.j(xcg.f1(str, "-")), edg.E0(str, "-", false)));
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        arrayList.add(new jxf(bxfVar, arrayList2));
    }

    public static final b1d F(kib kibVar, int i, agi agiVar, u4h u4hVar, boolean z, int i2) {
        float f2;
        b1d b1dVarC = u4hVar != null ? u4hVar.c(agiVar.b.g(i)) : b1d.e;
        int iN0 = kibVar.N0(2.0f);
        float f3 = b1dVarC.a;
        if (z) {
            f2 = i2 - f3;
            f3 = f2 - iN0;
        } else {
            f2 = f3 + iN0;
        }
        return b1d.b(b1dVarC, f3, f2, 10);
    }

    public static final jw6 G() {
        jw6 jw6Var = f;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.Star", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarE = cg5.e(12.0f, 17.27f, 18.18f, 21.0f);
        q6bVarE.i(-1.64f, -7.03f);
        q6bVarE.h(22.0f, 9.24f);
        q6bVarE.i(-7.19f, -0.61f);
        q6bVarE.h(12.0f, 2.0f);
        q6bVarE.h(9.19f, 8.63f);
        q6bVarE.h(2.0f, 9.24f);
        q6bVarE.i(5.46f, 4.73f);
        cg5.x(q6bVarE, 5.82f, 21.0f, 12.0f, 17.27f);
        iw6.a(iw6Var, q6bVarE.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        f = jw6VarB;
        return jw6VarB;
    }

    public static final jw6 H() {
        jw6 jw6Var = g;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Outlined.SwapVert", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVar = new q6b();
        q6bVar.j(16.0f, 17.01f);
        q6bVar.h(16.0f, 10.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(7.01f);
        q6bVar.g(-3.0f);
        q6bVar.h(15.0f, 21.0f);
        q6bVar.i(4.0f, -3.99f);
        q6bVar.g(-3.0f);
        q6bVar.c();
        q6bVar.j(9.0f, 3.0f);
        q6bVar.h(5.0f, 6.99f);
        q6bVar.g(3.0f);
        q6bVar.h(8.0f, 14.0f);
        q6bVar.g(2.0f);
        q6bVar.h(10.0f, 6.99f);
        q6bVar.g(3.0f);
        q6bVar.h(9.0f, 3.0f);
        q6bVar.c();
        q6bVar.j(16.0f, 17.01f);
        q6bVar.h(16.0f, 10.0f);
        q6bVar.g(-2.0f);
        q6bVar.o(7.01f);
        q6bVar.g(-3.0f);
        q6bVar.h(15.0f, 21.0f);
        q6bVar.i(4.0f, -3.99f);
        q6bVar.g(-3.0f);
        q6bVar.c();
        q6bVar.j(9.0f, 3.0f);
        q6bVar.h(5.0f, 6.99f);
        q6bVar.g(3.0f);
        q6bVar.h(8.0f, 14.0f);
        q6bVar.g(2.0f);
        q6bVar.h(10.0f, 6.99f);
        q6bVar.g(3.0f);
        q6bVar.h(9.0f, 3.0f);
        q6bVar.c();
        iw6.a(iw6Var, q6bVar.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        g = jw6VarB;
        return jw6VarB;
    }

    public static epb I(d90 d90Var) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            return new epb(l50.o(d90Var));
        }
        TextPaint textPaint = new TextPaint(d90Var.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = d90Var.getBreakStrategy();
        int hyphenationFrequency = d90Var.getHyphenationFrequency();
        if (d90Var.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i < 28 || (d90Var.getInputType() & 15) != 3) {
            boolean z = d90Var.getLayoutDirection() == 1;
            switch (d90Var.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(l50.j(DecimalFormatSymbols.getInstance(d90Var.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new epb(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    public static final jw6 J() {
        jw6 jw6Var = h;
        if (jw6Var != null) {
            return jw6Var;
        }
        iw6 iw6Var = new iw6("Filled.Timeline", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        h1g h1gVar = new h1g(-72057594037927936L);
        q6b q6bVarI = tb2.i(23.0f, 8.0f);
        q6bVarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        q6bVarI.e(-0.18f, 0.0f, -0.35f, -0.02f, -0.51f, -0.07f);
        q6bVarI.i(-3.56f, 3.55f);
        q6bVarI.d(16.98f, 13.64f, 17.0f, 13.82f, 17.0f, 14.0f);
        q6bVarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        q6bVarI.m(-2.0f, -0.9f, -2.0f, -2.0f);
        q6bVarI.e(0.0f, -0.18f, 0.02f, -0.36f, 0.07f, -0.52f);
        q6bVarI.i(-2.55f, -2.55f);
        q6bVarI.d(10.36f, 10.98f, 10.18f, 11.0f, 10.0f, 11.0f);
        q6bVarI.m(-0.36f, -0.02f, -0.52f, -0.07f);
        q6bVarI.i(-4.55f, 4.56f);
        q6bVarI.d(4.98f, 15.65f, 5.0f, 15.82f, 5.0f, 16.0f);
        q6bVarI.e(0.0f, 1.1f, -0.9f, 2.0f, -2.0f, 2.0f);
        q6bVarI.m(-2.0f, -0.9f, -2.0f, -2.0f);
        q6bVarI.m(0.9f, -2.0f, 2.0f, -2.0f);
        q6bVarI.e(0.18f, 0.0f, 0.35f, 0.02f, 0.51f, 0.07f);
        q6bVarI.i(4.56f, -4.55f);
        q6bVarI.d(8.02f, 9.36f, 8.0f, 9.18f, 8.0f, 9.0f);
        q6bVarI.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        q6bVarI.m(2.0f, 0.9f, 2.0f, 2.0f);
        q6bVarI.e(0.0f, 0.18f, -0.02f, 0.36f, -0.07f, 0.52f);
        q6bVarI.i(2.55f, 2.55f);
        q6bVarI.d(14.64f, 12.02f, 14.82f, 12.0f, 15.0f, 12.0f);
        q6bVarI.m(0.36f, 0.02f, 0.52f, 0.07f);
        q6bVarI.i(3.55f, -3.56f);
        q6bVarI.d(19.02f, 8.35f, 19.0f, 8.18f, 19.0f, 8.0f);
        q6bVarI.e(0.0f, -1.1f, 0.9f, -2.0f, 2.0f, -2.0f);
        q6bVarI.l(23.0f, 6.9f, 23.0f, 8.0f);
        q6bVarI.c();
        iw6.a(iw6Var, q6bVarI.a, 0, h1gVar);
        jw6 jw6VarB = iw6Var.b();
        h = jw6VarB;
        return jw6VarB;
    }

    public static woh K(v66 v66Var) {
        v66Var.getClass();
        if (!ul8.I(v66Var)) {
            return null;
        }
        JSONObject jSONObjectA = v66Var.a();
        jSONObjectA.getClass();
        String strJ0 = v7h.j0("access_token", jSONObjectA);
        if (strJ0 == null) {
            return null;
        }
        if (strJ0.length() <= 0) {
            strJ0 = null;
        }
        if (strJ0 != null) {
            return new woh(strJ0, v7h.j0("refresh_token", jSONObjectA), v7h.j0("id_token", jSONObjectA));
        }
        return null;
    }

    public static final boolean L(of9 of9Var, String str, boolean z, deb debVar) {
        jsh jshVar;
        boolean zContainsKey;
        mzf mzfVar;
        of9Var.getClass();
        str.getClass();
        debVar.getClass();
        if (debVar.isEmpty()) {
            return false;
        }
        if (z) {
            jshVar = (jsh) of9Var.a.get(str);
            zContainsKey = of9Var.c.containsKey(str);
            mzfVar = of9Var.f;
        } else {
            jshVar = (jsh) of9Var.b.get(str);
            zContainsKey = of9Var.d.containsKey(str);
            mzfVar = of9Var.g;
        }
        return q6e.I(debVar, jshVar, zContainsKey, mzfVar.containsKey(str));
    }

    public static boolean M(uua uuaVar, float f2, float f3) {
        if (uuaVar instanceof sua) {
            b1d b1dVar = ((sua) uuaVar).a;
            if (b1dVar.a <= f2 && f2 < b1dVar.c && b1dVar.b <= f3 && f3 < b1dVar.d) {
                return true;
            }
        } else {
            if (!(uuaVar instanceof tua)) {
                if (uuaVar instanceof rua) {
                    return N(f2, f3, ((rua) uuaVar).a);
                }
                qp3.c();
                return false;
            }
            ghd ghdVar = ((tua) uuaVar).a;
            float f4 = ghdVar.a;
            long j = ghdVar.f;
            long j2 = ghdVar.h;
            long j3 = ghdVar.g;
            float f5 = ghdVar.d;
            float f6 = ghdVar.b;
            float f7 = ghdVar.c;
            long j4 = ghdVar.e;
            if (f2 >= f4 && f2 < f7 && f3 >= f6 && f3 < f5) {
                int i = (int) (j4 >> 32);
                int i2 = (int) (j >> 32);
                if (Float.intBitsToFloat(i2) + Float.intBitsToFloat(i) <= ghdVar.b()) {
                    int i3 = (int) (j2 >> 32);
                    int i4 = (int) (j3 >> 32);
                    if (Float.intBitsToFloat(i4) + Float.intBitsToFloat(i3) <= ghdVar.b()) {
                        int i5 = (int) (j4 & 4294967295L);
                        int i6 = (int) (j2 & 4294967295L);
                        if (Float.intBitsToFloat(i6) + Float.intBitsToFloat(i5) <= ghdVar.a()) {
                            int i7 = (int) (j & 4294967295L);
                            int i8 = (int) (j3 & 4294967295L);
                            if (Float.intBitsToFloat(i8) + Float.intBitsToFloat(i7) <= ghdVar.a()) {
                                float fIntBitsToFloat = Float.intBitsToFloat(i) + f4;
                                float fIntBitsToFloat2 = Float.intBitsToFloat(i5) + f6;
                                float fIntBitsToFloat3 = f7 - Float.intBitsToFloat(i2);
                                float fIntBitsToFloat4 = Float.intBitsToFloat(i7) + f6;
                                float fIntBitsToFloat5 = f7 - Float.intBitsToFloat(i4);
                                float fIntBitsToFloat6 = f5 - Float.intBitsToFloat(i8);
                                float fIntBitsToFloat7 = f5 - Float.intBitsToFloat(i6);
                                float fIntBitsToFloat8 = Float.intBitsToFloat(i3) + f4;
                                if (f2 < fIntBitsToFloat && f3 < fIntBitsToFloat2) {
                                    return O(f2, f3, fIntBitsToFloat, fIntBitsToFloat2, ghdVar.e);
                                }
                                if (f2 < fIntBitsToFloat8 && f3 > fIntBitsToFloat7) {
                                    return O(f2, f3, fIntBitsToFloat8, fIntBitsToFloat7, ghdVar.h);
                                }
                                if (f2 > fIntBitsToFloat3 && f3 < fIntBitsToFloat4) {
                                    return O(f2, f3, fIntBitsToFloat3, fIntBitsToFloat4, ghdVar.f);
                                }
                                if (f2 <= fIntBitsToFloat5 || f3 <= fIntBitsToFloat6) {
                                    return true;
                                }
                                return O(f2, f3, fIntBitsToFloat5, fIntBitsToFloat6, ghdVar.g);
                            }
                        }
                    }
                }
                ew ewVarA = hw.a();
                ew.d(ewVarA, ghdVar);
                return N(f2, f3, ewVarA);
            }
        }
        return false;
    }

    public static final boolean N(float f2, float f3, ew ewVar) {
        float f4 = f2 - 0.005f;
        float f5 = f3 - 0.005f;
        float f6 = f2 + 0.005f;
        float f7 = f3 + 0.005f;
        ew ewVarA = hw.a();
        if (Float.isNaN(f4) || Float.isNaN(f5) || Float.isNaN(f6) || Float.isNaN(f7)) {
            hw.b("Invalid rectangle, make sure no value is NaN");
        }
        RectF rectF = ewVarA.b;
        if (rectF == null) {
            rectF = new RectF();
            ewVarA.b = rectF;
        }
        rectF.set(f4, f5, f6, f7);
        Path path = ewVarA.a;
        RectF rectF2 = ewVarA.b;
        rectF2.getClass();
        path.addRect(rectF2, Path.Direction.CCW);
        ew ewVarA2 = hw.a();
        ewVarA2.k(ewVar, ewVarA, 1);
        boolean zIsEmpty = ewVarA2.a.isEmpty();
        ewVarA2.l();
        ewVarA.l();
        return !zIsEmpty;
    }

    public static final boolean O(float f2, float f3, float f4, float f5, long j) {
        float f6 = f2 - f4;
        float f7 = f3 - f5;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        return ((f7 * f7) / (fIntBitsToFloat2 * fIntBitsToFloat2)) + ((f6 * f6) / (fIntBitsToFloat * fIntBitsToFloat)) <= 1.0f;
    }

    public static String P(String str) {
        Object acdVar;
        if (str == null) {
            return null;
        }
        try {
            o37 o37Var = o37.u;
            o37 o37VarJ = rn3.J(str);
            xw2 xw2Var = uk4.t;
            acdVar = o37VarJ.b(bki.d0(1, yk4.SECONDS)).toString();
        } catch (Throwable th) {
            acdVar = new acd(th);
        }
        Object obj = str;
        if (!(acdVar instanceof acd)) {
            obj = acdVar;
        }
        return (String) obj;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0096  */
    /* JADX WARN: Code duplicated, block: B:51:? A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [d4h] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v17, types: [my1] */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [my1] */
    /* JADX WARN: Type inference failed for: r1v9 */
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
    public static void Q(my1 my1Var, u4h u4hVar) throws Throwable {
        ?? r1;
        Throwable th;
        ?? r2;
        q1a q1aVar = u4hVar.b;
        boolean zF = u4hVar.f();
        t4h t4hVar = u4hVar.a;
        boolean z = zF && t4hVar.f != 3;
        if (z) {
            long j = u4hVar.c;
            b1d b1dVarG = qgl.g(0L, (((long) Float.floatToRawIntBits((int) (j >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j & 4294967295L))) & 4294967295L));
            my1Var.j();
            my1.r(my1Var, b1dVarG);
        }
        f2g f2gVar = t4hVar.b.a;
        j0h j0hVar = f2gVar.n;
        e4h e4hVar = f2gVar.b;
        if (j0hVar == null) {
            j0hVar = j0h.b;
        }
        j0h j0hVar2 = j0hVar;
        wie wieVar = f2gVar.o;
        if (wieVar == null) {
            wieVar = wie.d;
        }
        wie wieVar2 = wieVar;
        qh4 qh4Var = f2gVar.q;
        if (qh4Var == null) {
            qh4Var = zb5.a;
        }
        qh4 qh4Var2 = qh4Var;
        try {
            xo1 xo1VarC = e4hVar.c();
            r1 = d4h.a;
            try {
                try {
                    if (xo1VarC != null) {
                        dbg.M(q1aVar, my1Var, xo1VarC, e4hVar != r1 ? e4hVar.a() : 1.0f, wieVar2, j0hVar2, qh4Var2);
                        r1 = my1Var;
                    } else {
                        long jB = e4hVar != r1 ? e4hVar.b() : -72057594037927936L;
                        my1 my1Var2 = my1Var;
                        q1aVar.i(my1Var2, jB, wieVar2, j0hVar2, qh4Var2);
                        r1 = my1Var2;
                    }
                    if (z) {
                        r1.q();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    th = th;
                    r2 = r1;
                    if (z) {
                        throw th;
                    }
                    r2.q();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                r2 = my1Var;
                if (z) {
                    throw th;
                }
                r2.q();
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            r1 = my1Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0035  */
    public static meg R(pb7 pb7Var) {
        Long lValueOf;
        k3b k3bVar;
        Object obj = pb7Var.get("dimensions");
        pb7 pb7Var2 = obj instanceof pb7 ? (pb7) obj : null;
        Object obj2 = pb7Var.get("as_of");
        zb7 zb7Var = obj2 instanceof zb7 ? (zb7) obj2 : null;
        if (zb7Var != null) {
            try {
                lValueOf = Long.valueOf(xa7.i(zb7Var));
            } catch (ua7 unused) {
                lValueOf = null;
            }
            if (lValueOf == null || lValueOf.longValue() < 0) {
                lValueOf = null;
            }
        } else {
            lValueOf = null;
        }
        if (pb7Var2 == null || lValueOf == null) {
            se8 se8Var = se8.WARN;
            if (m23.a.compareTo(se8Var) <= 0) {
                Log.w("[Purchases] - " + se8Var.name(), "Ignoring the subscriber dimensions: it needs a 'dimensions' object and an 'as_of' timestamp.");
            }
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : pb7Var2.q.entrySet()) {
            String str = (String) entry.getKey();
            lid lidVarP = n7b.P((wa7) entry.getValue());
            if (lidVarP == null) {
                se8 se8Var2 = se8.WARN;
                if (m23.a.compareTo(se8Var2) <= 0) {
                    Log.w(bjb.l(se8Var2, new StringBuilder("[Purchases] - ")), "Ignoring subscriber dimension '" + str + "': its value can't be read by a rule.");
                }
                k3bVar = null;
            } else {
                k3bVar = new k3b(str, lidVarP);
            }
            if (k3bVar != null) {
                arrayList.add(k3bVar);
            }
        }
        return new meg(jk8.b0(arrayList), new Date(lValueOf.longValue()));
    }

    public static rhf S(List list, boolean z, boolean z2) {
        String str;
        if (!z && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((shf) it.next()).c != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        shf shfVar = (shf) obj;
                        String str2 = shfVar.b;
                        if (str2 != null && ((str = shfVar.c) == null || str.compareTo(str2) < 0)) {
                            arrayList.add(obj);
                        }
                    }
                    int size = list.size() - arrayList.size();
                    if (arrayList.isEmpty()) {
                        return new nhf(size);
                    }
                    if (!arrayList.isEmpty()) {
                        int size2 = arrayList.size();
                        int i = 0;
                        while (i < size2) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            if (((shf) obj2).c == null) {
                                return new phf(size, arrayList);
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int size3 = arrayList.size();
                    int i2 = 0;
                    while (i2 < size3) {
                        Object obj3 = arrayList.get(i2);
                        i2++;
                        String str3 = ((shf) obj3).c;
                        if (str3 != null) {
                            arrayList2.add(str3);
                        }
                    }
                    return new qhf(arrayList, (String) ql2.b1(arrayList2), X(z2, false), size);
                }
            }
        }
        return new ohf(list, X(z2, true));
    }

    public static final void T(ef8 ef8Var, String str, Exception exc) {
        ef8Var.getClass();
        boolean z = exc instanceof IOException;
        String str2 = ef8Var.a;
        if (z) {
            leg.X0(str2, exc, str, true);
        } else {
            leg.g0(str2, str, exc);
        }
    }

    public static final mx6 U(mx6 mx6Var, boolean z) {
        List<rrc> listQ1 = ql2.q1(mx6Var, 10);
        ArrayList arrayList = new ArrayList(rl2.t0(listQ1, 10));
        for (rrc rrcVar : listQ1) {
            boolean z2 = z;
            arrayList.add(new sa2(new e9g(rrcVar.a, rrcVar.b, z2, rrcVar.h, rrcVar.g, rrcVar.c, rrcVar.d, Integer.valueOf(rrcVar.e), rrcVar.b, 384), null, null));
            z = z2;
        }
        return ayc.h0(arrayList);
    }

    public static swg V(bjd bjdVar, String str) {
        long j;
        Map mapB;
        ybe ybeVar;
        bjdVar.getClass();
        jjd jjdVarF0 = bjdVar.f0("PRAGMA table_info(`" + str + "`)");
        try {
            long j2 = 0;
            if (jjdVarF0.Z()) {
                int iD = qgl.D(jjdVarF0, "name");
                int iD2 = qgl.D(jjdVarF0, "type");
                int iD3 = qgl.D(jjdVarF0, "notnull");
                int iD4 = qgl.D(jjdVarF0, "pk");
                int iD5 = qgl.D(jjdVarF0, "dflt_value");
                zi8 zi8Var = new zi8();
                while (true) {
                    String strL = jjdVarF0.L(iD);
                    j = j2;
                    zi8Var.put(strL, new mwg(strL, jjdVarF0.L(iD2), jjdVarF0.getLong(iD3) != j2, (int) jjdVarF0.getLong(iD4), jjdVarF0.isNull(iD5) ? null : jjdVarF0.L(iD5), 2));
                    if (!jjdVarF0.Z()) {
                        break;
                    }
                    j2 = j;
                }
                mapB = zi8Var.b();
                bv3.l(jjdVarF0, null);
            } else {
                mapB = np4.q;
                bv3.l(jjdVarF0, null);
                j = 0;
            }
            jjd jjdVarF1 = bjdVar.f0("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int iD6 = qgl.D(jjdVarF1, "id");
                int iD7 = qgl.D(jjdVarF1, "seq");
                int iD8 = qgl.D(jjdVarF1, "table");
                int iD9 = qgl.D(jjdVarF1, "on_delete");
                int iD10 = qgl.D(jjdVarF1, "on_update");
                List listO = fcb.O(jjdVarF1);
                jjdVarF1.reset();
                ybe ybeVar2 = new ybe();
                while (jjdVarF1.Z()) {
                    if (jjdVarF1.getLong(iD7) == j) {
                        int i = (int) jjdVarF1.getLong(iD6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        int i2 = iD6;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listO) {
                            int i3 = iD7;
                            List list = listO;
                            if (((mp5) obj).q == i) {
                                arrayList3.add(obj);
                            }
                            iD7 = i3;
                            listO = list;
                        }
                        int i4 = iD7;
                        List list2 = listO;
                        int size = arrayList3.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = arrayList3.get(i5);
                            i5++;
                            mp5 mp5Var = (mp5) obj2;
                            arrayList.add(mp5Var.u);
                            arrayList2.add(mp5Var.v);
                            arrayList3 = arrayList3;
                        }
                        ybeVar2.add(new owg(jjdVarF1.L(iD8), jjdVarF1.L(iD9), jjdVarF1.L(iD10), arrayList, arrayList2));
                        iD6 = i2;
                        iD7 = i4;
                        listO = list2;
                    }
                }
                ybe ybeVarF = ual.f(ybeVar2);
                bv3.l(jjdVarF1, null);
                jjd jjdVarF2 = bjdVar.f0("PRAGMA index_list(`" + str + "`)");
                try {
                    int iD11 = qgl.D(jjdVarF2, "name");
                    int iD12 = qgl.D(jjdVarF2, "origin");
                    int iD13 = qgl.D(jjdVarF2, "unique");
                    if (iD11 == -1 || iD12 == -1 || iD13 == -1) {
                        bv3.l(jjdVarF2, null);
                        ybeVar = null;
                    } else {
                        ybe ybeVar3 = new ybe();
                        while (jjdVarF2.Z()) {
                            if ("c".equals(jjdVarF2.L(iD12))) {
                                qwg qwgVarP = fcb.P(bjdVar, jjdVarF2.L(iD11), jjdVarF2.getLong(iD13) == 1);
                                if (qwgVarP == null) {
                                    bv3.l(jjdVarF2, null);
                                    ybeVar = null;
                                } else {
                                    ybeVar3.add(qwgVarP);
                                }
                            }
                        }
                        ybe ybeVarF2 = ual.f(ybeVar3);
                        bv3.l(jjdVarF2, null);
                        ybeVar = ybeVarF2;
                    }
                    return new swg(str, mapB, ybeVarF, ybeVar);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        bv3.l(jjdVarF2, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    bv3.l(jjdVarF1, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                bv3.l(jjdVarF0, th5);
                throw th6;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v4 */
    public static final mx6 W(mx6 mx6Var, boolean z, uu5 uu5Var) {
        String strT;
        boolean z2;
        String strT2;
        String strD0 = ual.d0(R.string.stats_list_separator, uu5Var);
        uu5Var.i0(992047493);
        List listQ1 = ql2.q1(mx6Var, 10);
        ArrayList arrayList = new ArrayList(rl2.t0(listQ1, 10));
        Iterator it = listQ1.iterator();
        boolean z3 = 0;
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                bn1.b0();
                throw null;
            }
            n9d n9dVar = (n9d) next;
            Integer num = n9dVar.j;
            int i3 = n9dVar.e;
            if (num == null) {
                uu5Var.i0(899645336);
                uu5Var.r(z3);
                strT = null;
            } else {
                uu5Var.i0(899645337);
                strT = lyb.t(num.intValue(), 3, z3, uu5Var, z3);
                uu5Var.r(z3);
            }
            Iterator it2 = it;
            strD0 = strD0;
            e9g e9gVar = new e9g(n9dVar.a, n9dVar.b, z, n9dVar.h, n9dVar.g, n9dVar.c, n9dVar.d, null, ql2.R0(ze0.M0(new String[]{bjb.C(i2, "#"), n9dVar.b, h9g.r(i3, uu5Var), strT}), strD0, null, null, null, 62), 896);
            String strConcat = "×".concat(x7g.d(i3));
            Integer num2 = n9dVar.j;
            if (num2 == null) {
                uu5Var.i0(900298537);
                z2 = false;
                uu5Var.r(false);
                strT2 = null;
            } else {
                z2 = false;
                uu5Var.i0(900298538);
                strT2 = lyb.t(num2.intValue(), 2, 0, uu5Var, true);
                uu5Var.r(false);
            }
            arrayList.add(new sa2(e9gVar, strConcat, strT2));
            z3 = z2;
            i = i2;
            it = it2;
        }
        uu5Var.r(z3);
        return ayc.h0(arrayList);
    }

    public static emf X(boolean z, boolean z2) {
        if (z) {
            return z2 ? emf.u : emf.t;
        }
        return emf.q;
    }

    public static final sr9 Y(sr9 sr9Var) {
        return a8e.b(sr9Var, false, new h1e((byte) 12));
    }

    public static kdh Z(wv0 wv0Var) {
        int iOrdinal = wv0Var.ordinal();
        if (iOrdinal == 0) {
            return kdh.v;
        }
        if (iOrdinal == 1) {
            return kdh.w;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return kdh.x;
            }
            qp3.c();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02a7  */
    /* JADX WARN: Code duplicated, block: B:101:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:104:0x0306  */
    /* JADX WARN: Code duplicated, block: B:105:0x0322  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:67:0x0106  */
    /* JADX WARN: Code duplicated, block: B:70:0x010e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0122  */
    /* JADX WARN: Code duplicated, block: B:76:0x0136  */
    /* JADX WARN: Code duplicated, block: B:79:0x0170  */
    /* JADX WARN: Code duplicated, block: B:80:0x0174  */
    /* JADX WARN: Code duplicated, block: B:83:0x0196  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:88:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:92:0x022a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0230  */
    /* JADX WARN: Code duplicated, block: B:96:0x0251  */
    /* JADX WARN: Code duplicated, block: B:97:0x0253  */
    public static final void a(final jw6 jw6Var, String str, final String str2, final et5 et5Var, long j, boolean z, boolean z2, boolean z3, uu5 uu5Var, final int i, final int i2) {
        boolean z4;
        int i3;
        boolean z5;
        int i4;
        boolean z6;
        int i5;
        final String str3;
        final boolean z7;
        final boolean z8;
        final boolean z9;
        final long j2;
        long j3;
        int i6;
        boolean z10;
        boolean z11;
        boolean z12;
        String strD0;
        pr9 pr9Var;
        sr9 sr9VarQ;
        sr9 sr9VarB;
        boolean z13;
        za7 za7Var;
        e00 e00Var;
        e00 e00Var2;
        e00 e00Var3;
        e00 e00Var4;
        pr9 pr9Var2;
        e00 e00Var5;
        e00 e00Var6;
        za7 za7Var2;
        float f2;
        e00 e00Var7;
        e00 e00Var8;
        long j4;
        long jC;
        uu5 uu5Var2;
        zk4 zk4Var;
        long jC2;
        pr9 pr9Var3;
        long jC3;
        boolean zG;
        Object objT;
        jw6Var.getClass();
        str.getClass();
        str2.getClass();
        uu5Var.k0(-885506069);
        int i7 = i | (uu5Var.g(jw6Var) ? 4 : 2) | (uu5Var.g(str) ? 32 : 16) | (uu5Var.g(str2) ? 256 : 128) | (uu5Var.i(et5Var) ? 2048 : 1024);
        int i8 = i7 | 8192;
        int i9 = i2 & 32;
        if (i9 != 0) {
            i3 = i7 | 204800;
            z4 = z;
        } else {
            z4 = z;
            i3 = i8 | (uu5Var.h(z4) ? 131072 : 65536);
        }
        int i10 = i2 & 64;
        if (i10 != 0) {
            i4 = i3 | 1572864;
            z5 = z2;
        } else {
            z5 = z2;
            i4 = i3 | (uu5Var.h(z5) ? 1048576 : 524288);
        }
        int i11 = i2 & 128;
        if (i11 != 0) {
            i5 = i4 | 12582912;
            z6 = z3;
        } else {
            z6 = z3;
            i5 = i4 | (uu5Var.h(z6) ? 8388608 : 4194304);
        }
        if (uu5Var.Y(i5 & 1, (4793491 & i5) != 4793490)) {
            uu5Var.d0();
            if ((i & 1) == 0 || uu5Var.D()) {
                j3 = ((pl8) uu5Var.k(sl8.a)).a.q;
                int i12 = i5 & (-57345);
                if (i9 != 0) {
                    z4 = true;
                }
                if (i10 != 0) {
                    z5 = false;
                }
                i6 = i12;
                z10 = z5;
                if (i11 != 0) {
                    z11 = false;
                }
                z12 = z4;
                uu5Var.s();
                strD0 = ual.d0(R.string.new_feature_badge, uu5Var);
                pr9Var = pr9.q;
                sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
                if (et5Var != null) {
                    sr9VarQ = ayc.q(pr9Var, z12, null, null, et5Var, 14);
                } else {
                    sr9VarQ = pr9Var;
                }
                sr9 sr9VarK = sr9VarF.K(sr9VarQ);
                if (z11) {
                    uu5Var.i0(-567789900);
                    zG = uu5Var.g(strD0);
                    objT = uu5Var.T();
                    if (zG || objT == a13.a) {
                        objT = new bj9(strD0, (byte) 20);
                        uu5Var.t0(objT);
                    }
                    sr9VarB = a8e.b(pr9Var, false, (gt5) objT);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-567788429);
                    uu5Var.r(false);
                    sr9VarB = pr9Var;
                }
                sr9 sr9VarF0 = leg.F0(sr9VarK.K(sr9VarB), 16.0f);
                xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var, 48);
                int iHashCode = Long.hashCode(uu5Var.U);
                scb scbVarM = uu5Var.m();
                sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarF0);
                u03.d.getClass();
                uu5Var.m0();
                z13 = uu5Var.T;
                za7Var = ci7.l0;
                if (z13) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00Var = akd.y;
                tl8.P(e00Var, uu5Var, xhdVarA);
                e00Var2 = akd.x;
                tl8.P(e00Var2, uu5Var, scbVarM);
                Integer numValueOf = Integer.valueOf(iHashCode);
                e00Var3 = akd.z;
                tl8.P(e00Var3, uu5Var, numValueOf);
                tl8.K(uu5Var);
                e00Var4 = akd.w;
                tl8.P(e00Var4, uu5Var, sr9VarF1);
                if (z10) {
                    uu5Var.i0(-1677873004);
                    long j5 = j3;
                    e00Var8 = e00Var;
                    za7Var2 = za7Var;
                    e00Var7 = e00Var2;
                    e00Var5 = e00Var4;
                    pr9Var2 = pr9Var;
                    e00Var6 = e00Var3;
                    f2 = 0.5f;
                    r4c.a(ttf.p(pr9Var, 24.0f), j5, 2.0f, 0L, 0, 0.0f, uu5Var, 384, 56);
                    j4 = j5;
                    uu5Var.r(false);
                    uu5Var2 = uu5Var;
                } else {
                    pr9Var2 = pr9Var;
                    e00Var5 = e00Var4;
                    e00Var6 = e00Var3;
                    za7Var2 = za7Var;
                    f2 = 0.5f;
                    long j6 = j3;
                    e00Var7 = e00Var2;
                    e00Var8 = e00Var;
                    j4 = j6;
                    uu5Var.i0(-1677675627);
                    if (z12) {
                        jC = j4;
                    } else {
                        jC = wl2.c(0.5f, j4);
                    }
                    uu5Var2 = uu5Var;
                    rs6.a(jw6Var, null, ttf.p(pr9Var2, 24.0f), jC, uu5Var2, (i6 & 14) | 48, 0);
                    uu5Var2.r(false);
                }
                xj7 xj7VarH = fk2.h(pr9Var2, 16.0f, uu5Var2, 1.0f, true);
                bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
                int iHashCode2 = Long.hashCode(uu5Var2.U);
                scb scbVarM2 = uu5Var2.m();
                sr9 sr9VarF2 = v7h.f0(uu5Var2, xj7VarH);
                uu5Var2.m0();
                if (uu5Var2.T) {
                    uu5Var2.l(za7Var2);
                } else {
                    uu5Var2.w0();
                }
                tl8.P(e00Var8, uu5Var2, bo2VarA);
                tl8.P(e00Var7, uu5Var2, scbVarM2);
                tb2.x(iHashCode2, uu5Var2, e00Var6, uu5Var2);
                tl8.P(e00Var5, uu5Var2, sr9VarF2);
                zk4Var = sl8.a;
                t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.j;
                if (z12) {
                    jC2 = j4;
                } else {
                    jC2 = wl2.c(f2, j4);
                }
                long j7 = j4;
                pr9Var3 = pr9Var2;
                r4h.b(str, null, jC2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar, uu5Var, (i6 >> 3) & 14, 0, 131066);
                t5h t5hVar2 = ((pl8) uu5Var.k(zk4Var)).b.l;
                if (z12) {
                    uu5Var.i0(-744176993);
                    jC3 = ((pl8) uu5Var.k(zk4Var)).a.s;
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-744089108);
                    jC3 = wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var)).a.s);
                    uu5Var.r(false);
                }
                r4h.b(str2, null, jC3, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar2, uu5Var, (i6 >> 6) & 14, 0, 131066);
                uu5Var.r(true);
                if (z11) {
                    b3.r(12.0f, -1676748355, uu5Var, uu5Var, pr9Var3);
                    str3 = str;
                    waa.b("row:".concat(str3), null, uu5Var, 0, 2);
                    uu5Var.r(false);
                } else {
                    str3 = str;
                    uu5Var.i0(-1676627269);
                    uu5Var.r(false);
                }
                uu5Var.r(true);
                z9 = z10;
                z8 = z11;
                z7 = z12;
                j2 = j7;
            } else {
                uu5Var.b0();
                j3 = j;
                i6 = i5 & (-57345);
                z10 = z5;
            }
            z11 = z6;
            z12 = z4;
            uu5Var.s();
            strD0 = ual.d0(R.string.new_feature_badge, uu5Var);
            pr9Var = pr9.q;
            sr9 sr9VarF3 = ttf.f(pr9Var, 1.0f);
            if (et5Var != null) {
                sr9VarQ = ayc.q(pr9Var, z12, null, null, et5Var, 14);
            } else {
                sr9VarQ = pr9Var;
            }
            sr9 sr9VarK2 = sr9VarF3.K(sr9VarQ);
            if (z11) {
                uu5Var.i0(-567789900);
                zG = uu5Var.g(strD0);
                objT = uu5Var.T();
                if (zG) {
                    objT = new bj9(strD0, (byte) 20);
                    uu5Var.t0(objT);
                } else {
                    objT = new bj9(strD0, (byte) 20);
                    uu5Var.t0(objT);
                }
                sr9VarB = a8e.b(pr9Var, false, (gt5) objT);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-567788429);
                uu5Var.r(false);
                sr9VarB = pr9Var;
            }
            sr9 sr9VarF4 = leg.F0(sr9VarK2.K(sr9VarB), 16.0f);
            xhd xhdVarA2 = uhd.a(jn4.a, xe8.E, uu5Var, 48);
            int iHashCode3 = Long.hashCode(uu5Var.U);
            scb scbVarM3 = uu5Var.m();
            sr9 sr9VarF5 = v7h.f0(uu5Var, sr9VarF4);
            u03.d.getClass();
            uu5Var.m0();
            z13 = uu5Var.T;
            za7Var = ci7.l0;
            if (z13) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00Var = akd.y;
            tl8.P(e00Var, uu5Var, xhdVarA2);
            e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var, scbVarM3);
            Integer numValueOf2 = Integer.valueOf(iHashCode3);
            e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var, numValueOf2);
            tl8.K(uu5Var);
            e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var, sr9VarF5);
            if (z10) {
                uu5Var.i0(-1677873004);
                long j8 = j3;
                e00Var8 = e00Var;
                za7Var2 = za7Var;
                e00Var7 = e00Var2;
                e00Var5 = e00Var4;
                pr9Var2 = pr9Var;
                e00Var6 = e00Var3;
                f2 = 0.5f;
                r4c.a(ttf.p(pr9Var, 24.0f), j8, 2.0f, 0L, 0, 0.0f, uu5Var, 384, 56);
                j4 = j8;
                uu5Var.r(false);
                uu5Var2 = uu5Var;
            } else {
                pr9Var2 = pr9Var;
                e00Var5 = e00Var4;
                e00Var6 = e00Var3;
                za7Var2 = za7Var;
                f2 = 0.5f;
                long j9 = j3;
                e00Var7 = e00Var2;
                e00Var8 = e00Var;
                j4 = j9;
                uu5Var.i0(-1677675627);
                if (z12) {
                    jC = j4;
                } else {
                    jC = wl2.c(0.5f, j4);
                }
                uu5Var2 = uu5Var;
                rs6.a(jw6Var, null, ttf.p(pr9Var2, 24.0f), jC, uu5Var2, (i6 & 14) | 48, 0);
                uu5Var2.r(false);
            }
            xj7 xj7VarH2 = fk2.h(pr9Var2, 16.0f, uu5Var2, 1.0f, true);
            bo2 bo2VarA2 = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
            int iHashCode4 = Long.hashCode(uu5Var2.U);
            scb scbVarM4 = uu5Var2.m();
            sr9 sr9VarF6 = v7h.f0(uu5Var2, xj7VarH2);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var2);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var8, uu5Var2, bo2VarA2);
            tl8.P(e00Var7, uu5Var2, scbVarM4);
            tb2.x(iHashCode4, uu5Var2, e00Var6, uu5Var2);
            tl8.P(e00Var5, uu5Var2, sr9VarF6);
            zk4Var = sl8.a;
            t5h t5hVar3 = ((pl8) uu5Var2.k(zk4Var)).b.j;
            if (z12) {
                jC2 = j4;
            } else {
                jC2 = wl2.c(f2, j4);
            }
            long j10 = j4;
            pr9Var3 = pr9Var2;
            r4h.b(str, null, jC2, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar3, uu5Var, (i6 >> 3) & 14, 0, 131066);
            t5h t5hVar4 = ((pl8) uu5Var.k(zk4Var)).b.l;
            if (z12) {
                uu5Var.i0(-744176993);
                jC3 = ((pl8) uu5Var.k(zk4Var)).a.s;
                uu5Var.r(false);
            } else {
                uu5Var.i0(-744089108);
                jC3 = wl2.c(0.5f, ((pl8) uu5Var.k(zk4Var)).a.s);
                uu5Var.r(false);
            }
            r4h.b(str2, null, jC3, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5hVar4, uu5Var, (i6 >> 6) & 14, 0, 131066);
            uu5Var.r(true);
            if (z11) {
                b3.r(12.0f, -1676748355, uu5Var, uu5Var, pr9Var3);
                str3 = str;
                waa.b("row:".concat(str3), null, uu5Var, 0, 2);
                uu5Var.r(false);
            } else {
                str3 = str;
                uu5Var.i0(-1676627269);
                uu5Var.r(false);
            }
            uu5Var.r(true);
            z9 = z10;
            z8 = z11;
            z7 = z12;
            j2 = j10;
        } else {
            str3 = str;
            uu5Var.b0();
            z7 = z4;
            z8 = z6;
            z9 = z5;
            j2 = j;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(str3, str2, et5Var, j2, z7, z9, z8, i, i2) { // from class: hce
                public final /* synthetic */ short A;
                public final /* synthetic */ String t;
                public final /* synthetic */ String u;
                public final /* synthetic */ et5 v;
                public final /* synthetic */ long w;
                public final /* synthetic */ boolean x;
                public final /* synthetic */ boolean y;
                public final /* synthetic */ boolean z;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.A = i2;
                }

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    s6e.a(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, (uu5) obj, iK, this.A);
                    return woi.a;
                }
            };
        }
    }

    public static void a0(TextView textView, int i) {
        if (i < 0) {
            vbd.q();
            return;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            l50.y(textView, i);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), i + i2, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static final void b(dt5 dt5Var, h3j h3jVar, y9h y9hVar, t8g t8gVar, k9g k9gVar, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        String str;
        dt5Var.getClass();
        h3jVar.getClass();
        y9hVar.getClass();
        t8gVar.getClass();
        k9gVar.getClass();
        et5Var.getClass();
        uu5Var.k0(-948366604);
        int i2 = i | (uu5Var.g(dt5Var) ? 4 : 2) | (uu5Var.g(h3jVar) ? 32 : 16) | (uu5Var.g(y9hVar) ? 256 : 128) | (uu5Var.g(t8gVar) ? 2048 : 1024) | (uu5Var.g(k9gVar) ? 16384 : 8192) | (uu5Var.i(et5Var) ? 131072 : 65536) | 1572864;
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            boolean z = y9hVar instanceof v9h;
            uu5Var.i0(1533646946);
            pw7 pw7VarW = bn1.w();
            Integer num = dt5Var.a;
            int i3 = 12;
            String str2 = null;
            if (num == null) {
                uu5Var.i0(-1337586312);
            } else {
                uu5Var.i0(-1337586311);
                pw7VarW.add(new c35(ual.d0(R.string.stats_avg_runtime, uu5Var), ual.e0(R.string.stats_min_format, new Object[]{Integer.valueOf(num.intValue())}, uu5Var), str2, i3));
            }
            uu5Var.r(false);
            Integer num2 = dt5Var.c;
            if (num2 == null) {
                uu5Var.i0(-1337479734);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1337479733);
                pw7VarW.add(new c35(ual.d0(R.string.stats_longest_movie, uu5Var), ual.e0(R.string.stats_min_format, new Object[]{Integer.valueOf(num2.intValue())}, uu5Var), dt5Var.b, 8));
                uu5Var.r(false);
            }
            Double d2 = dt5Var.e;
            Double d3 = dt5Var.f;
            if (d2 == null || d3 == null) {
                uu5Var.i0(-1336929421);
                Double d4 = dt5Var.d;
                if (d4 == null) {
                    uu5Var.i0(-1336929422);
                } else {
                    uu5Var.i0(-1336929421);
                    pw7VarW.add(new c35(ual.d0(R.string.stats_avg_rating, uu5Var), x7g.f(d4.doubleValue()), str2, 12));
                }
                uu5Var.r(false);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1337142701);
                int i4 = 12;
                pw7VarW.add(new c35(ual.d0(R.string.stats_movies_avg, uu5Var), x7g.f(d2.doubleValue()), str2, i4));
                pw7VarW.add(new c35(ual.d0(R.string.stats_tv_avg, uu5Var), x7g.f(d3.doubleValue()), str2, i4));
                uu5Var.r(false);
            }
            int i5 = dt5Var.g;
            Integer num3 = dt5Var.j;
            int iIntValue = num3 != null ? num3.intValue() : h3jVar.d + h3jVar.g + i5;
            if (i5 > 0) {
                uu5Var.i0(-1336567248);
                str = ual.V(R.plurals.stats_rewatch_share, iIntValue, new Object[]{x7g.d(i5), x7g.d(iIntValue)}, uu5Var) + " · " + x7g.g(i5 / iIntValue);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1336296401);
                uu5Var.r(false);
                str = null;
            }
            pw7VarW.add(new c35(ual.d0(R.string.stats_rewatches, uu5Var), x7g.d(i5), str, i5 > 0 ? et5Var : null));
            if (z) {
                uu5Var.i0(-1336027135);
                String str3 = dt5Var.k;
                if (str3 == null) {
                    uu5Var.i0(-1335997066);
                } else {
                    uu5Var.i0(-1335997065);
                    String strD0 = ual.d0(R.string.stats_first_watch, uu5Var);
                    o37 o37VarE = gu3.E(str3);
                    pw7VarW.add(new c35(strD0, o37VarE != null ? x7g.e(rn3.b0(o37VarE, gu3.J()).a(), "yMMM") : xcg.x1(7, str3), (String) null, 12));
                }
                uu5Var.r(false);
                String str4 = dt5Var.l;
                if (str4 == null) {
                    uu5Var.i0(-1335889899);
                } else {
                    uu5Var.i0(-1567113876);
                    String strD1 = ual.d0(R.string.stats_latest_watch, uu5Var);
                    o37 o37VarE2 = gu3.E(str4);
                    pw7VarW.add(new c35(strD1, o37VarE2 != null ? x7g.e(rn3.b0(o37VarE2, gu3.J()).a(), "yMMM") : xcg.x1(7, str4), (String) null, 12));
                }
                uu5Var.r(false);
                uu5Var.r(false);
            } else {
                uu5Var.i0(-1335809949);
                uu5Var.r(false);
            }
            pw7 pw7VarN = bn1.n(pw7VarW);
            uu5Var.r(false);
            String strD2 = ual.d0(R.string.stats_list_separator, uu5Var);
            String strD3 = ual.d0(R.string.stats_at_a_glance, uu5Var);
            cz2 cz2VarN = ul8.N(-503345885, new vsd((Object) pw7VarN, (Object) t8gVar, (Object) strD2, (Object) k9gVar, (byte) 8), uu5Var);
            pr9 pr9Var = pr9.q;
            h9g.f(196656, 28, null, cz2VarN, uu5Var, pr9Var, strD3);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new t34(dt5Var, h3jVar, y9hVar, t8gVar, k9gVar, et5Var, sr9Var2, i);
        }
    }

    public static void b0(TextView textView, int i) {
        if (i < 0) {
            vbd.q();
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i2 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i > Math.abs(i2)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i - i2);
        }
    }

    public static final void c(String str, String str2, t8g t8gVar, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-2104370247);
        int i2 = i | (uu5Var2.g(str) ? 4 : 2) | (uu5Var2.g(str2) ? 32 : 16) | (uu5Var2.g(t8gVar) ? 256 : 128) | (uu5Var2.g(sr9Var) ? 2048 : 1024);
        if (uu5Var2.Y(i2 & 1, (i2 & 1171) != 1170)) {
            float f2 = h9g.a;
            sr9 sr9VarV = v76.v(dtk.g(sr9Var, new z3g(f2, f2, f2, f2)), pp6.B(new k3b[]{new k3b(Float.valueOf(0.55f), new wl2(0L)), new k3b(Float.valueOf(1.0f), new wl2(t8gVar.t))}), null, 6);
            Object objT = uu5Var2.T();
            if (objT == a13.a) {
                objT = new k0g((byte) 21);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarA = a8e.a(sr9VarV, (gt5) objT);
            wa9 wa9VarC = tn1.c(xe8.B, false);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarA);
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
            sr9 sr9VarJ0 = leg.J0(pr9.q, 0.0f, 0.0f, 0.0f, 12.0f, 7);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.H, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarJ0);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            zk4 zk4Var = sl8.a;
            r4h.b(str, null, -4294967296L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, t5h.a(((pl8) uu5Var2.k(zk4Var)).b.i, 0L, 0L, po5.z, null, 0L, null, 0L, null, null, 0, 16777147), uu5Var2, i2 & 14, 24576, 114682);
            uu5Var2 = uu5Var2;
            if (str2 == null) {
                uu5Var2.i0(-2106564911);
                uu5Var2.r(false);
            } else {
                uu5Var2.i0(-2106564910);
                r4h.b(str2, null, -4294967296L, null, 0L, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, t5h.a(((pl8) uu5Var2.k(zk4Var)).b.n, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151), uu5Var, 0, 24576, 114682);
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
            f0dVarW.d = new ied((Object) str, (Object) str2, t8gVar, sr9Var, i, (byte) 14);
        }
    }

    public static void c0(TextView textView, int i) {
        if (i < 0) {
            vbd.q();
            return;
        }
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i != fontMetricsInt) {
            textView.setLineSpacing(i - fontMetricsInt, 1.0f);
        }
    }

    public static final void d(mx6 mx6Var, mx6 mx6Var2, t8g t8gVar, l8g l8gVar, et5 et5Var, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        mx6Var.getClass();
        mx6Var2.getClass();
        t8gVar.getClass();
        l8gVar.getClass();
        et5Var.getClass();
        uu5Var.k0(-1387905735);
        int i2 = i | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(mx6Var2) ? 32 : 16) | (uu5Var.g(t8gVar) ? 256 : 128) | (uu5Var.g(l8gVar) ? 2048 : 1024) | (uu5Var.i(et5Var) ? 16384 : 8192) | 196608;
        byte b2 = 0;
        byte b3 = 1;
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32);
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (z || objT == obj) {
                mx6 mx6VarU = yy1.U(mx6Var, mx6Var2);
                ArrayList arrayList = new ArrayList(rl2.t0(mx6VarU, 10));
                Iterator<E> it = mx6VarU.iterator();
                while (it.hasNext()) {
                    arrayList.add(yy1.u0((z64) it.next()));
                }
                objT = ayc.h0(arrayList);
                uu5Var.t0(objT);
            }
            mx6 mx6Var3 = (mx6) objT;
            boolean zI = ((i2 & 7168) == 2048) | uu5Var.i(a6aVar);
            Object objT2 = uu5Var.T();
            if (zI || objT2 == obj) {
                objT2 = new f8g(l8gVar, a6aVar, b2);
                uu5Var.t0(objT2);
            }
            String strD0 = ual.d0(R.string.stats_recently_watched, uu5Var);
            cz2 cz2VarN = ul8.N(90896793, new f7g(t8gVar, et5Var, b3), uu5Var);
            cz2 cz2VarN2 = ul8.N(704659754, new vsd(mx6Var3, t8gVar, (gt5) objT2, et5Var), uu5Var);
            pr9 pr9Var = pr9.q;
            h9g.f(221232, 12, cz2VarN, cz2VarN2, uu5Var, pr9Var, strD0);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0(mx6Var, (Object) mx6Var2, (Object) t8gVar, (Object) l8gVar, (Object) et5Var, (Object) sr9Var2, i, (byte) 25);
        }
    }

    public static final boolean d0(int i, boolean z, boolean z2) {
        if (z) {
            return i > 0 || z2;
        }
        return false;
    }

    public static final void e(c35 c35Var, k9g k9gVar, uu5 uu5Var, int i) {
        cn2 cn2Var;
        boolean z;
        boolean z2;
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(-1691615050);
        int i2 = i | (uu5Var2.g(c35Var) ? 4 : 2) | (uu5Var2.g(k9gVar) ? 32 : 16);
        if (uu5Var2.Y(i2 & 1, (i2 & 19) != 18)) {
            zk4 zk4Var = sl8.a;
            cn2 cn2Var2 = ((pl8) uu5Var2.k(zk4Var)).a;
            pr9 pr9Var = pr9.q;
            sr9 sr9VarH0 = leg.H0(ttf.j(ttf.f(pr9Var, 1.0f), 48.0f, 0.0f, 2), 0.0f, 8.0f, 1);
            ee0 ee0Var = new ee0(12.0f, true, new ds());
            qg1 qg1Var = xe8.E;
            xhd xhdVarA = uhd.a(ee0Var, qg1Var, uu5Var2, 48);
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
            String str = c35Var.a;
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            h9g.e(str, k9gVar, new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), uu5Var2, i2 & 112, 0);
            if (1.0f <= 0.0d) {
                h17.a("invalid weight; must be greater than zero");
            }
            xj7 xj7Var = new xj7(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.I, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, xj7Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, bo2VarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            xhd xhdVarA2 = uhd.a(jn4.a, qg1Var, uu5Var2, 48);
            int iHashCode3 = Long.hashCode(uu5Var2.U);
            scb scbVarM3 = uu5Var2.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA2);
            tl8.P(e00Var2, uu5Var2, scbVarM3);
            tb2.x(iHashCode3, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF2);
            r4h.b(c35Var.b, null, cn2Var2.q, null, 0L, null, null, 0L, null, new xyg(6), 0L, 0, false, 0, 0, null, k9gVar.l, uu5Var, 0, 0, 130042);
            uu5Var2 = uu5Var;
            if (c35Var.d != null) {
                uu5Var2.i0(2080348232);
                cn2Var = cn2Var2;
                rs6.a(cs4.K(), null, null, cn2Var.s, uu5Var, 48, 4);
                uu5Var2 = uu5Var;
                z = false;
                uu5Var2.r(false);
            } else {
                cn2Var = cn2Var2;
                z = false;
                uu5Var2.i0(2080596170);
                uu5Var2.r(false);
            }
            uu5Var2.r(true);
            String str2 = c35Var.c;
            if (str2 == null) {
                uu5Var2.i0(244201904);
                uu5Var2.r(z);
                z2 = true;
            } else {
                uu5Var2.i0(244201905);
                r4h.b(str2, null, cn2Var.s, null, 0L, null, null, 0L, null, new xyg(6), 0L, 2, false, 2, 0, null, ((pl8) uu5Var2.k(zk4Var)).b.l, uu5Var, 0, 24960, 109562);
                uu5Var2 = uu5Var;
                uu5Var2.r(z);
                z2 = true;
            }
            uu5Var2.r(z2);
            uu5Var2.r(z2);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(c35Var, k9gVar, i, (byte) 16);
        }
    }

    public static void e0(Context context, String str) {
        str.getClass();
        Intent intent = new Intent(context, (Class<?>) SimulatedStoreErrorDialogActivity.class);
        intent.addFlags(268435456);
        intent.putExtra("redactedApiKey", str);
        context.startActivity(intent);
    }

    public static final void f(mx6 mx6Var, mx6 mx6Var2, boolean z, t8g t8gVar, l8g l8gVar, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        mx6Var.getClass();
        mx6Var2.getClass();
        t8gVar.getClass();
        l8gVar.getClass();
        uu5Var.k0(1703034221);
        int i2 = i | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(mx6Var2) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.g(t8gVar) ? 2048 : 1024) | (uu5Var.g(l8gVar) ? 16384 : 8192) | 196608;
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            boolean z2 = (i2 & 14) == 4;
            Object objT = uu5Var.T();
            Object obj = a13.a;
            if (z2 || objT == obj) {
                objT = U(mx6Var, true);
                uu5Var.t0(objT);
            }
            mx6 mx6Var3 = (mx6) objT;
            boolean z3 = (i2 & 112) == 32;
            Object objT2 = uu5Var.T();
            if (z3 || objT2 == obj) {
                objT2 = U(mx6Var2, false);
                uu5Var.t0(objT2);
            }
            mx6 mx6Var4 = (mx6) objT2;
            String strD0 = ual.d0(R.string.stats_highest_rated, uu5Var);
            boolean zI = ((57344 & i2) == 16384) | uu5Var.i(a6aVar);
            Object objT3 = uu5Var.T();
            if (zI || objT3 == obj) {
                objT3 = new f8g(l8gVar, a6aVar, b2);
                uu5Var.t0(objT3);
            }
            pr9 pr9Var = pr9.q;
            i(strD0, mx6Var3, mx6Var4, z, t8gVar, (gt5) objT3, pr9Var, uu5Var, (i2 << 3) & 3734528);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ag((Object) mx6Var, (Object) mx6Var2, z, (Object) t8gVar, (Object) l8gVar, (Object) sr9Var2, i, (byte) 13);
        }
    }

    public static final Long f0(String str) {
        gu3 gu3Var = gu3.a;
        Long lK = gu3.K(str);
        if (lK != null) {
            return Long.valueOf(lK.longValue() / 60000);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void g(final mx6 mx6Var, final mx6 mx6Var2, final mx6 mx6Var3, final n15 n15Var, final n15 n15Var2, final n15 n15Var3, final xs9 xs9Var, final boolean z, final gt5 gt5Var, final t8g t8gVar, final l8g l8gVar, sr9 sr9Var, final y9h y9hVar, uu5 uu5Var, final int i) {
        final sr9 sr9Var2;
        cz2 cz2VarN;
        mx6Var.getClass();
        mx6Var2.getClass();
        mx6Var3.getClass();
        gt5Var.getClass();
        t8gVar.getClass();
        l8gVar.getClass();
        uu5Var.k0(600964912);
        int i2 = i | (uu5Var.i(mx6Var) ? 4 : 2) | (uu5Var.i(mx6Var2) ? 32 : 16) | (uu5Var.i(mx6Var3) ? 256 : 128) | (uu5Var.g(n15Var) ? 2048 : 1024) | (uu5Var.g(n15Var2) ? 16384 : 8192) | (uu5Var.g(n15Var3) ? 131072 : 65536) | (uu5Var.e(xs9Var.ordinal()) ? 1048576 : 524288) | (uu5Var.h(z) ? 8388608 : 4194304) | (uu5Var.i(gt5Var) ? 67108864 : 33554432) | (uu5Var.g(t8gVar) ? 536870912 : 268435456);
        if (uu5Var.Y(i2 & 1, ((306783379 & i2) == 306783378 && ((((uu5Var.g(l8gVar) ? (char) 4 : (char) 2) | '0') | (uu5Var.g(y9hVar) ? (char) 256 : (char) 128)) & 147) == 146) ? false : true)) {
            boolean zG = uu5Var.g(mx6Var) | uu5Var.g(mx6Var2);
            Object objT = uu5Var.T();
            jy1 jy1Var = a13.a;
            if (zG || objT == jy1Var) {
                objT = ayc.h0(ql2.n1(ql2.f1(mx6Var, mx6Var2), new y8f((byte) 9)));
                uu5Var.t0(objT);
            }
            mx6 mx6Var4 = (mx6) objT;
            boolean z2 = (mx6Var4.isEmpty() || mx6Var3.isEmpty()) ? false : true;
            Object[] objArr = new Object[0];
            Object objT2 = uu5Var.T();
            if (objT2 == jy1Var) {
                objT2 = new anf((byte) 25);
                uu5Var.t0(objT2);
            }
            e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT2, uu5Var, 48);
            boolean zBooleanValue = z2 ? ((Boolean) e4aVar.getValue()).booleanValue() : ((k0) mx6Var4).isEmpty();
            boolean zG2 = uu5Var.g(mx6Var2);
            Object objT3 = uu5Var.T();
            if (zG2 || objT3 == jy1Var) {
                ArrayList arrayList = new ArrayList(rl2.t0(mx6Var2, 10));
                Iterator<E> it = mx6Var2.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((lgb) it.next()).a));
                }
                objT3 = ql2.D1(arrayList);
                uu5Var.t0(objT3);
            }
            Set set = (Set) objT3;
            v2 v2VarW = ayc.W(ual.d0(R.string.cast, uu5Var), ual.d0(R.string.stats_directors, uu5Var));
            String strD0 = ual.d0(c44.l(y9hVar), uu5Var);
            if (z) {
                uu5Var.i0(1923138421);
                cz2VarN = ul8.N(-1349703765, new e8g(xs9Var, gt5Var, t8gVar), uu5Var);
                uu5Var.r(false);
            } else {
                uu5Var.i0(1923203862);
                uu5Var.r(false);
                cz2VarN = null;
            }
            cz2 cz2VarN2 = ul8.N(234067873, new cz9(z2, zBooleanValue, mx6Var3, n15Var3, xs9Var, gt5Var, t8gVar, l8gVar, set, n15Var2, n15Var, mx6Var4, v2VarW, e4aVar), uu5Var);
            pr9 pr9Var = pr9.q;
            h9g.f(196656, 12, cz2VarN, cz2VarN2, uu5Var, pr9Var, strD0);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5(mx6Var2, mx6Var3, n15Var, n15Var2, n15Var3, xs9Var, z, gt5Var, t8gVar, l8gVar, sr9Var2, y9hVar, i) { // from class: i8g
                public final /* synthetic */ gt5 A;
                public final /* synthetic */ t8g B;
                public final /* synthetic */ l8g C;
                public final /* synthetic */ sr9 D;
                public final /* synthetic */ y9h E;
                public final /* synthetic */ mx6 t;
                public final /* synthetic */ mx6 u;
                public final /* synthetic */ n15 v;
                public final /* synthetic */ n15 w;
                public final /* synthetic */ n15 x;
                public final /* synthetic */ xs9 y;
                public final /* synthetic */ boolean z;

                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iK = nal.K(1);
                    s6e.g(this.q, this.t, this.u, this.v, this.w, this.x, this.y, this.z, this.A, this.B, this.C, this.D, this.E, (uu5) obj, iK);
                    return woi.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x008c  */
    public static final Long g0(vtg vtgVar, List list) {
        Object next;
        boolean zI;
        yyh yyhVar;
        yyh yyhVar2;
        vtgVar.getClass();
        String str = vtgVar.d;
        Long lF0 = f0(vtgVar.j);
        if (lF0 != null) {
            long jLongValue = lF0.longValue();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                mui muiVar = (mui) next;
                String str2 = muiVar.b;
                ixh ixhVar = muiVar.f;
                Long lF1 = f0(str2);
                if (lF1 != null && lF1.longValue() == jLongValue) {
                    if (vtgVar.c == wh9.t) {
                        l1i l1iVar = muiVar.e;
                        zI = e77.i((l1iVar == null || (yyhVar2 = l1iVar.c) == null) ? null : String.valueOf(yyhVar2.a), str);
                    } else {
                        hai haiVar = muiVar.g;
                        if (e77.i((haiVar == null || (yyhVar = haiVar.c) == null) ? null : String.valueOf(yyhVar.a), str)) {
                            if (e77.i(ixhVar != null ? Integer.valueOf(ixhVar.a) : null, vtgVar.e)) {
                                if (e77.i(ixhVar != null ? Integer.valueOf(ixhVar.b) : null, vtgVar.f)) {
                                    zI = true;
                                } else {
                                    zI = false;
                                }
                            } else {
                                zI = false;
                            }
                        } else {
                            zI = false;
                        }
                    }
                    if (zI) {
                        break;
                    }
                }
            }
            mui muiVar2 = (mui) next;
            if (muiVar2 != null) {
                return Long.valueOf(muiVar2.a);
            }
        }
        return null;
    }

    public static final void h(mx6 mx6Var, t8g t8gVar, gt5 gt5Var, uu5 uu5Var, int i) {
        uu5Var.k0(1566309989);
        int i2 = i | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(t8gVar) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 147) != 146)) {
            s1b s1bVarL = leg.L(2, 16.0f);
            ee0 ee0Var = new ee0(h9g.h, true, new ds());
            boolean z = ((i2 & 14) == 4) | ((i2 & 112) == 32) | ((i2 & 896) == 256);
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new qxb((byte) 22, gt5Var, (Object) mx6Var, (Object) t8gVar);
                uu5Var.t0(objT);
            }
            gk7.d(null, null, s1bVarL, ee0Var, null, null, false, null, null, (gt5) objT, uu5Var, 0, 0, 1003);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new hed((Object) mx6Var, (Object) t8gVar, (Object) gt5Var, i, (byte) 26);
        }
    }

    public static ActionMode.Callback h0(ActionMode.Callback callback) {
        return (!(callback instanceof g6h) || Build.VERSION.SDK_INT < 26) ? callback : ((g6h) callback).a;
    }

    /* JADX WARN: Code duplicated, block: B:88:0x012d  */
    /* JADX WARN: Code duplicated, block: B:90:0x014a  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void i(final String str, final mx6 mx6Var, final mx6 mx6Var2, final boolean z, final t8g t8gVar, final gt5 gt5Var, final sr9 sr9Var, uu5 uu5Var, final int i) {
        int i2;
        final boolean z2;
        final t8g t8gVar2;
        final gt5 gt5Var2;
        f0d f0dVarW;
        ut5 ut5Var;
        boolean zIsEmpty;
        boolean z3;
        v2 v2VarW;
        cz2 cz2VarN;
        uu5Var.k0(1141494135);
        if ((i & 6) == 0) {
            i2 = (uu5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= uu5Var.g(mx6Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= uu5Var.g(mx6Var2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            z2 = z;
            i2 |= uu5Var.h(z2) ? 2048 : 1024;
        } else {
            z2 = z;
        }
        if ((i & 24576) == 0) {
            t8gVar2 = t8gVar;
            i2 |= uu5Var.g(t8gVar2) ? 16384 : 8192;
        } else {
            t8gVar2 = t8gVar;
        }
        if ((i & 196608) == 0) {
            gt5Var2 = gt5Var;
            i2 |= uu5Var.i(gt5Var2) ? 131072 : 65536;
        } else {
            gt5Var2 = gt5Var;
        }
        if ((1572864 & i) == 0) {
            i2 |= uu5Var.g(sr9Var) ? 1048576 : 524288;
        }
        int i3 = i2;
        if (uu5Var.Y(i3 & 1, (599187 & i3) != 599186)) {
            if (((k0) mx6Var).isEmpty() && ((k0) mx6Var2).isEmpty()) {
                f0dVarW = uu5Var.w();
                if (f0dVarW == null) {
                    return;
                }
                final byte b2 = 0;
                ut5Var = new ut5() { // from class: g8g
                    @Override // defpackage.ut5
                    public final Object p(Object obj, Object obj2) {
                        byte b3 = b2;
                        woi woiVar = woi.a;
                        int i4 = i;
                        switch (b3) {
                            case 0:
                                ((Integer) obj2).intValue();
                                int iK = nal.K(i4 | 1);
                                s6e.i(str, mx6Var, mx6Var2, z2, t8gVar2, gt5Var2, sr9Var, (uu5) obj, iK);
                                break;
                            default:
                                ((Integer) obj2).intValue();
                                int iK2 = nal.K(i4 | 1);
                                s6e.i(str, mx6Var, mx6Var2, z2, t8gVar2, gt5Var2, sr9Var, (uu5) obj, iK2);
                                break;
                        }
                        return woiVar;
                    }
                };
            } else {
                boolean z4 = (mx6Var.isEmpty() || mx6Var2.isEmpty()) ? false : true;
                Object[] objArr = new Object[0];
                Object objT = uu5Var.T();
                if (objT == a13.a) {
                    objT = new anf((byte) 22);
                    uu5Var.t0(objT);
                }
                e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48);
                if (z4) {
                    Boolean bool = (Boolean) e4aVar.getValue();
                    if (bool != null) {
                        zIsEmpty = bool.booleanValue();
                    } else {
                        z3 = z;
                    }
                    v2VarW = ayc.W(ual.d0(R.string.movies, uu5Var), ual.d0(R.string.shows, uu5Var));
                    if (z4) {
                        uu5Var.i0(-1298585865);
                        cz2VarN = ul8.N(-528205348, new s9((Object) v2VarW, z3, (Object) e4aVar, (Object) t8gVar, (byte) 26), uu5Var);
                        uu5Var.r(false);
                    } else {
                        uu5Var.i0(-1298190801);
                        uu5Var.r(false);
                        cz2VarN = null;
                    }
                    h9g.f((i3 & 14) | 196608 | ((i3 >> 15) & 112), 12, cz2VarN, ul8.N(1586514854, new wg2(z3, mx6Var2, (Object) mx6Var, (Object) t8gVar, (Object) gt5Var, (byte) 7), uu5Var), uu5Var, sr9Var, str);
                } else {
                    zIsEmpty = ((k0) mx6Var).isEmpty();
                }
                z3 = zIsEmpty;
                v2VarW = ayc.W(ual.d0(R.string.movies, uu5Var), ual.d0(R.string.shows, uu5Var));
                if (z4) {
                    uu5Var.i0(-1298585865);
                    cz2VarN = ul8.N(-528205348, new s9((Object) v2VarW, z3, (Object) e4aVar, (Object) t8gVar, (byte) 26), uu5Var);
                    uu5Var.r(false);
                } else {
                    uu5Var.i0(-1298190801);
                    uu5Var.r(false);
                    cz2VarN = null;
                }
                h9g.f((i3 & 14) | 196608 | ((i3 >> 15) & 112), 12, cz2VarN, ul8.N(1586514854, new wg2(z3, mx6Var2, (Object) mx6Var, (Object) t8gVar, (Object) gt5Var, (byte) 7), uu5Var), uu5Var, sr9Var, str);
            }
            f0dVarW.d = ut5Var;
        }
        uu5Var.b0();
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            final byte b3 = 1;
            ut5Var = new ut5() { // from class: g8g
                @Override // defpackage.ut5
                public final Object p(Object obj, Object obj2) {
                    byte b4 = b3;
                    woi woiVar = woi.a;
                    int i4 = i;
                    switch (b4) {
                        case 0:
                            ((Integer) obj2).intValue();
                            int iK = nal.K(i4 | 1);
                            s6e.i(str, mx6Var, mx6Var2, z, t8gVar, gt5Var, sr9Var, (uu5) obj, iK);
                            break;
                        default:
                            ((Integer) obj2).intValue();
                            int iK2 = nal.K(i4 | 1);
                            s6e.i(str, mx6Var, mx6Var2, z, t8gVar, gt5Var, sr9Var, (uu5) obj, iK2);
                            break;
                    }
                    return woiVar;
                }
            };
            f0dVarW.d = ut5Var;
        }
    }

    public static ActionMode.Callback i0(ActionMode.Callback callback, TextView textView) {
        int i = Build.VERSION.SDK_INT;
        return (i < 26 || i > 27 || (callback instanceof g6h) || callback == null) ? callback : new g6h(callback, textView);
    }

    public static final void j(final m0f m0fVar, final et5 et5Var, final sr9 sr9Var, final et5 et5Var2, final boolean z, String str, final wv0 wv0Var, boolean z2, List list, uu5 uu5Var, final int i, final int i2) {
        String str2;
        int i3;
        boolean z3;
        int i4;
        List list2;
        int i5;
        final String str3;
        final boolean z4;
        final List list3;
        et5Var.getClass();
        uu5Var.k0(-1267689804);
        int i6 = (uu5Var.g(m0fVar) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16) | (uu5Var.g(sr9Var) ? 256 : 128) | (uu5Var.i(et5Var2) ? 2048 : 1024);
        if ((i & 24576) == 0) {
            i6 |= uu5Var.h(z) ? 16384 : 8192;
        }
        int i7 = i2 & 32;
        if (i7 != 0) {
            i3 = i6 | 196608;
            str2 = str;
        } else {
            str2 = str;
            i3 = i6 | (uu5Var.g(str2) ? 131072 : 65536);
        }
        int i8 = i3 | (uu5Var.e(wv0Var == null ? -1 : wv0Var.ordinal()) ? 1048576 : 524288);
        int i9 = i2 & 128;
        if (i9 != 0) {
            i4 = i8 | 12582912;
            z3 = z2;
        } else {
            z3 = z2;
            i4 = i8 | (uu5Var.h(z3) ? 8388608 : 4194304);
        }
        int i10 = i2 & 256;
        if (i10 != 0) {
            i5 = i4 | 100663296;
            list2 = list;
        } else {
            list2 = list;
            i5 = i4 | (uu5Var.g(list2) ? 67108864 : 33554432);
        }
        if (uu5Var.Y(i5 & 1, (i5 & 38347923) != 38347922)) {
            String str4 = i7 != 0 ? null : str2;
            boolean z5 = i9 != 0 ? false : z3;
            List list4 = i10 != 0 ? mp4.q : list2;
            String str5 = m0fVar.i;
            Integer num = m0fVar.d;
            boolean zG = uu5Var.g(str5) | uu5Var.g(num);
            Object objT = uu5Var.T();
            if (zG || objT == a13.a) {
                StringBuilder sb = new StringBuilder();
                if (str5 != null) {
                    sb.append(str5);
                    if (num != null) {
                        sb.append(" • ");
                    }
                }
                if (num != null) {
                    sb.append(num.intValue());
                }
                String string = sb.toString();
                Object obj = string.length() != 0 ? string : null;
                uu5Var.t0(obj);
                objT = obj;
            }
            int i11 = i5 << 3;
            String str6 = str4;
            yg7.j(m0fVar, (String) objT, et5Var, sr9Var, et5Var2, z, yg7.Q((i5 >> 15) & 14, uu5Var, str4), false, wv0Var, false, null, z5, list4, uu5Var, (i5 & 14) | 12582912 | (i11 & 896) | (i11 & 7168) | (57344 & i11) | (i11 & 458752) | ((i5 << 6) & 234881024), (i5 >> 18) & 1008, 1536);
            z4 = z5;
            list3 = list4;
            str3 = str6;
        } else {
            uu5Var.b0();
            str3 = str2;
            z4 = z3;
            list3 = list2;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ut5() { // from class: n0f
                @Override // defpackage.ut5
                public final Object p(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    s6e.j(m0fVar, et5Var, sr9Var, et5Var2, z, str3, wv0Var, z4, list3, (uu5) obj2, nal.K(i | 1), i2);
                    return woi.a;
                }
            };
        }
    }

    public static final void k(xs9 xs9Var, gt5 gt5Var, t8g t8gVar, uu5 uu5Var, int i) {
        int i2;
        uu5Var.k0(-69053947);
        int i3 = (uu5Var.e(xs9Var.ordinal()) ? 4 : 2) | i | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.g(t8gVar) ? 256 : 128);
        if (uu5Var.Y(i3 & 1, (i3 & 147) != 146)) {
            uu5Var.i0(-1936329019);
            ws4 ws4Var = xs9.v;
            ArrayList arrayList = new ArrayList(rl2.t0(ws4Var, 10));
            g2 g2Var = new g2(ws4Var);
            while (g2Var.hasNext()) {
                int iOrdinal = ((xs9) g2Var.next()).ordinal();
                if (iOrdinal == 0) {
                    i2 = R.string.stats_most_watched_sort_plays;
                } else {
                    if (iOrdinal != 1) {
                        qp3.c();
                        return;
                    }
                    i2 = R.string.stats_most_watched_sort_watch_time;
                }
                arrayList.add(ual.d0(i2, uu5Var));
            }
            uu5Var.r(false);
            mx6 mx6VarH0 = ayc.h0(arrayList);
            int iOrdinal2 = xs9Var.ordinal();
            boolean z = (i3 & 112) == 32;
            Object objT = uu5Var.T();
            if (z || objT == a13.a) {
                objT = new n9c(gt5Var, (byte) 21);
                uu5Var.t0(objT);
            }
            c6e.Q(mx6VarH0, iOrdinal2, (gt5) objT, t8gVar.l, ((pl8) uu5Var.k(sl8.a)).a.s, null, false, uu5Var, 0, 96);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new e8g(xs9Var, gt5Var, t8gVar, i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:103:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:106:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:109:0x01f4  */
    /* JADX WARN: Code duplicated, block: B:110:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:112:0x0252  */
    /* JADX WARN: Code duplicated, block: B:115:0x025e  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003d  */
    /* JADX WARN: Code duplicated, block: B:25:0x0042  */
    /* JADX WARN: Code duplicated, block: B:27:0x0046  */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:34:0x0058  */
    /* JADX WARN: Code duplicated, block: B:36:0x005d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    /* JADX WARN: Code duplicated, block: B:40:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006c  */
    /* JADX WARN: Code duplicated, block: B:45:0x0073  */
    /* JADX WARN: Code duplicated, block: B:47:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x007c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x0089  */
    /* JADX WARN: Code duplicated, block: B:56:0x0092  */
    /* JADX WARN: Code duplicated, block: B:58:0x0096  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009b  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:82:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:85:0x0124 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x0126  */
    /* JADX WARN: Code duplicated, block: B:89:0x013a  */
    /* JADX WARN: Code duplicated, block: B:91:0x0147  */
    /* JADX WARN: Code duplicated, block: B:94:0x0177  */
    /* JADX WARN: Code duplicated, block: B:95:0x017b  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:99:0x01aa  */
    public static final void l(boolean z, sr9 sr9Var, Object obj, boolean z2, cz2 cz2Var, uu5 uu5Var, int i, int i2) {
        int i3;
        sr9 sr9Var2;
        int i4;
        Object obj2;
        int i5;
        int i6;
        boolean z3;
        int i7;
        byte b2;
        boolean z4;
        sr9 sr9Var3;
        Object obj3;
        boolean z5;
        f0d f0dVarW;
        pr9 pr9Var;
        sr9 sr9Var4;
        Object obj4;
        boolean z6;
        Object objT;
        jy1 jy1Var;
        ea6 ea6Var;
        Object objT2;
        byte b3;
        boolean z7;
        boolean z8;
        long j;
        boolean z9;
        boolean zF;
        Object objT3;
        int i8;
        int i9;
        boolean z10;
        za7 za7Var;
        sr9 sr9VarA;
        boolean z11;
        Object objT4;
        int i10;
        uu5Var.k0(1141050199);
        if ((i & 6) == 0) {
            i3 = (uu5Var.h(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i11 = i2 & 2;
        if (i11 == 0) {
            if ((i & 48) == 0) {
                sr9Var2 = sr9Var;
                i3 |= uu5Var.g(sr9Var2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    obj2 = obj;
                    if (uu5Var.i(obj2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                i6 = i2 & 8;
                if (i6 != 0) {
                    if ((i & 3072) == 0) {
                        z3 = z2;
                        if (uu5Var.h(z3)) {
                            i7 = 2048;
                        } else {
                            i7 = 1024;
                        }
                        i3 |= i7;
                    }
                    if ((i & 24576) == 0) {
                        if (uu5Var.i(cz2Var)) {
                            i10 = 16384;
                        } else {
                            i10 = 8192;
                        }
                        i3 |= i10;
                    }
                    b2 = 1;
                    if ((i3 & 9363) != 9362) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (uu5Var.Y(i3 & 1, z4)) {
                        pr9Var = pr9.q;
                        if (i11 != 0) {
                            sr9Var4 = pr9Var;
                        } else {
                            sr9Var4 = sr9Var2;
                        }
                        if (i4 != 0) {
                            obj4 = woi.a;
                        } else {
                            obj4 = obj2;
                        }
                        if (i6 != 0) {
                            z6 = false;
                        } else {
                            z6 = z3;
                        }
                        objT = uu5Var.T();
                        jy1Var = a13.a;
                        if (objT == jy1Var) {
                            objT = tb2.g(uu5Var);
                        }
                        ea6Var = (ea6) objT;
                        Object[] objArr = {obj4};
                        objT2 = uu5Var.T();
                        b3 = 12;
                        if (objT2 == jy1Var) {
                            objT2 = new anf(b3);
                            uu5Var.t0(objT2);
                        }
                        e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT2, uu5Var, 48);
                        if (z || ((Boolean) e4aVar.getValue()).booleanValue()) {
                            z7 = false;
                        } else {
                            z7 = true;
                        }
                        if (!((a3g) uu5Var.k(zc8.a)).e || z6) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        j = ((pl8) uu5Var.k(sl8.a)).a.r;
                        z9 = ((hc2) uu5Var.k(p6h.g)).m;
                        zF = uu5Var.f(j) | uu5Var.h(z9);
                        objT3 = uu5Var.T();
                        if (zF || objT3 == jy1Var) {
                            boolean z12 = g86.a;
                            objT3 = a86.a(new c86(b2, j, z9));
                            uu5Var.t0(objT3);
                        }
                        y76 y76Var = (y76) objT3;
                        if (z8) {
                            i8 = -1638850688;
                            i9 = R.string.spoiler_hidden_content_description;
                        } else {
                            i8 = -1638770367;
                            i9 = R.string.spoiler_hidden_simple_description;
                        }
                        String strL = cg5.l(uu5Var, i8, i9, uu5Var, false);
                        String strD0 = ual.d0(R.string.spoiler_tap_to_reveal_hint, uu5Var);
                        rg1 rg1Var = xe8.u;
                        wa9 wa9VarC = tn1.c(rg1Var, false);
                        int iHashCode = Long.hashCode(uu5Var.U);
                        scb scbVarM = uu5Var.m();
                        sr9 sr9VarF0 = v7h.f0(uu5Var, sr9Var4);
                        u03.d.getClass();
                        uu5Var.m0();
                        z10 = uu5Var.T;
                        za7Var = ci7.l0;
                        if (z10) {
                            uu5Var.l(za7Var);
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
                        uu5Var.i0(483959258);
                        if (z) {
                            sr9VarA = d26.B(pr9Var, ea6Var, 0.0f, 6);
                        } else {
                            sr9VarA = pr9Var;
                        }
                        if (z7) {
                            uu5Var.i0(464349603);
                            objT4 = uu5Var.T();
                            if (objT4 == jy1Var) {
                                objT4 = new k0g((byte) 3);
                                uu5Var.t0(objT4);
                            }
                            sr9VarA = a8e.a(sr9VarA, (gt5) objT4);
                            z11 = false;
                        } else {
                            z11 = false;
                            uu5Var.i0(464350510);
                        }
                        uu5Var.r(z11);
                        uu5Var.r(z11);
                        wa9 wa9VarC2 = tn1.c(rg1Var, z11);
                        int i12 = i3;
                        int iHashCode2 = Long.hashCode(uu5Var.U);
                        scb scbVarM2 = uu5Var.m();
                        sr9 sr9VarF1 = v7h.f0(uu5Var, sr9VarA);
                        uu5Var.m0();
                        sr9 sr9Var5 = sr9Var4;
                        if (uu5Var.T) {
                            uu5Var.l(za7Var);
                        } else {
                            uu5Var.w0();
                        }
                        tl8.P(e00Var, uu5Var, wa9VarC2);
                        tl8.P(e00Var2, uu5Var, scbVarM2);
                        tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
                        tl8.P(e00Var4, uu5Var, sr9VarF1);
                        fk2.t((i12 >> 12) & 14, cz2Var, uu5Var, true);
                        ul8.d(z7, yn1.a.b(pr9Var), qr4.f(ayc.o0(0, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(300, 0, null, 6), 0.0f, 2), null, ul8.N(126917685, new ld0(ea6Var, y76Var, z8, strL, strD0, e4aVar), uu5Var), uu5Var, 196992, 16);
                        uu5Var.r(true);
                        obj3 = obj4;
                        z5 = z6;
                        sr9Var3 = sr9Var5;
                    } else {
                        uu5Var.b0();
                        sr9Var3 = sr9Var2;
                        obj3 = obj2;
                        z5 = z3;
                    }
                    f0dVarW = uu5Var.w();
                    if (f0dVarW != null) {
                        f0dVarW.d = new f24(z, sr9Var3, obj3, z5, cz2Var, i, i2);
                    }
                }
                i3 |= 3072;
                z3 = z2;
                if ((i & 24576) == 0) {
                    if (uu5Var.i(cz2Var)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i3 |= i10;
                }
                b2 = 1;
                if ((i3 & 9363) != 9362) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i3 & 1, z4)) {
                    pr9Var = pr9.q;
                    if (i11 != 0) {
                        sr9Var4 = pr9Var;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i4 != 0) {
                        obj4 = woi.a;
                    } else {
                        obj4 = obj2;
                    }
                    if (i6 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    objT = uu5Var.T();
                    jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = tb2.g(uu5Var);
                    }
                    ea6Var = (ea6) objT;
                    Object[] objArr2 = {obj4};
                    objT2 = uu5Var.T();
                    b3 = 12;
                    if (objT2 == jy1Var) {
                        objT2 = new anf(b3);
                        uu5Var.t0(objT2);
                    }
                    e4a e4aVar2 = (e4a) bf3.W(objArr2, (et5) objT2, uu5Var, 48);
                    if (z) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    if (((a3g) uu5Var.k(zc8.a)).e) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    j = ((pl8) uu5Var.k(sl8.a)).a.r;
                    z9 = ((hc2) uu5Var.k(p6h.g)).m;
                    zF = uu5Var.f(j) | uu5Var.h(z9);
                    objT3 = uu5Var.T();
                    if (zF) {
                        boolean z13 = g86.a;
                        objT3 = a86.a(new c86(b2, j, z9));
                        uu5Var.t0(objT3);
                    } else {
                        boolean z14 = g86.a;
                        objT3 = a86.a(new c86(b2, j, z9));
                        uu5Var.t0(objT3);
                    }
                    y76 y76Var2 = (y76) objT3;
                    if (z8) {
                        i8 = -1638850688;
                        i9 = R.string.spoiler_hidden_content_description;
                    } else {
                        i8 = -1638770367;
                        i9 = R.string.spoiler_hidden_simple_description;
                    }
                    String strL2 = cg5.l(uu5Var, i8, i9, uu5Var, false);
                    String strD1 = ual.d0(R.string.spoiler_tap_to_reveal_hint, uu5Var);
                    rg1 rg1Var2 = xe8.u;
                    wa9 wa9VarC3 = tn1.c(rg1Var2, false);
                    int iHashCode3 = Long.hashCode(uu5Var.U);
                    scb scbVarM3 = uu5Var.m();
                    sr9 sr9VarF2 = v7h.f0(uu5Var, sr9Var4);
                    u03.d.getClass();
                    uu5Var.m0();
                    z10 = uu5Var.T;
                    za7Var = ci7.l0;
                    if (z10) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    e00 e00Var5 = akd.y;
                    tl8.P(e00Var5, uu5Var, wa9VarC3);
                    e00 e00Var6 = akd.x;
                    tl8.P(e00Var6, uu5Var, scbVarM3);
                    Integer numValueOf2 = Integer.valueOf(iHashCode3);
                    e00 e00Var7 = akd.z;
                    tl8.P(e00Var7, uu5Var, numValueOf2);
                    tl8.K(uu5Var);
                    e00 e00Var8 = akd.w;
                    tl8.P(e00Var8, uu5Var, sr9VarF2);
                    uu5Var.i0(483959258);
                    if (z) {
                        sr9VarA = d26.B(pr9Var, ea6Var, 0.0f, 6);
                    } else {
                        sr9VarA = pr9Var;
                    }
                    if (z7) {
                        uu5Var.i0(464349603);
                        objT4 = uu5Var.T();
                        if (objT4 == jy1Var) {
                            objT4 = new k0g((byte) 3);
                            uu5Var.t0(objT4);
                        }
                        sr9VarA = a8e.a(sr9VarA, (gt5) objT4);
                        z11 = false;
                    } else {
                        z11 = false;
                        uu5Var.i0(464350510);
                    }
                    uu5Var.r(z11);
                    uu5Var.r(z11);
                    wa9 wa9VarC4 = tn1.c(rg1Var2, z11);
                    int i13 = i3;
                    int iHashCode4 = Long.hashCode(uu5Var.U);
                    scb scbVarM4 = uu5Var.m();
                    sr9 sr9VarF3 = v7h.f0(uu5Var, sr9VarA);
                    uu5Var.m0();
                    sr9 sr9Var6 = sr9Var4;
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var5, uu5Var, wa9VarC4);
                    tl8.P(e00Var6, uu5Var, scbVarM4);
                    tb2.x(iHashCode4, uu5Var, e00Var7, uu5Var);
                    tl8.P(e00Var8, uu5Var, sr9VarF3);
                    fk2.t((i13 >> 12) & 14, cz2Var, uu5Var, true);
                    ul8.d(z7, yn1.a.b(pr9Var), qr4.f(ayc.o0(0, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(300, 0, null, 6), 0.0f, 2), null, ul8.N(126917685, new ld0(ea6Var, y76Var2, z8, strL2, strD1, e4aVar2), uu5Var), uu5Var, 196992, 16);
                    uu5Var.r(true);
                    obj3 = obj4;
                    z5 = z6;
                    sr9Var3 = sr9Var6;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    obj3 = obj2;
                    z5 = z3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new f24(z, sr9Var3, obj3, z5, cz2Var, i, i2);
                }
            }
            i3 |= 384;
            obj2 = obj;
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z3 = z2;
                    if (uu5Var.h(z3)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if (uu5Var.i(cz2Var)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i3 |= i10;
                }
                b2 = 1;
                if ((i3 & 9363) != 9362) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i3 & 1, z4)) {
                    pr9Var = pr9.q;
                    if (i11 != 0) {
                        sr9Var4 = pr9Var;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i4 != 0) {
                        obj4 = woi.a;
                    } else {
                        obj4 = obj2;
                    }
                    if (i6 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    objT = uu5Var.T();
                    jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = tb2.g(uu5Var);
                    }
                    ea6Var = (ea6) objT;
                    Object[] objArr3 = {obj4};
                    objT2 = uu5Var.T();
                    b3 = 12;
                    if (objT2 == jy1Var) {
                        objT2 = new anf(b3);
                        uu5Var.t0(objT2);
                    }
                    e4a e4aVar3 = (e4a) bf3.W(objArr3, (et5) objT2, uu5Var, 48);
                    if (z) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    if (((a3g) uu5Var.k(zc8.a)).e) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    j = ((pl8) uu5Var.k(sl8.a)).a.r;
                    z9 = ((hc2) uu5Var.k(p6h.g)).m;
                    zF = uu5Var.f(j) | uu5Var.h(z9);
                    objT3 = uu5Var.T();
                    if (zF) {
                        boolean z15 = g86.a;
                        objT3 = a86.a(new c86(b2, j, z9));
                        uu5Var.t0(objT3);
                    } else {
                        boolean z16 = g86.a;
                        objT3 = a86.a(new c86(b2, j, z9));
                        uu5Var.t0(objT3);
                    }
                    y76 y76Var3 = (y76) objT3;
                    if (z8) {
                        i8 = -1638850688;
                        i9 = R.string.spoiler_hidden_content_description;
                    } else {
                        i8 = -1638770367;
                        i9 = R.string.spoiler_hidden_simple_description;
                    }
                    String strL3 = cg5.l(uu5Var, i8, i9, uu5Var, false);
                    String strD2 = ual.d0(R.string.spoiler_tap_to_reveal_hint, uu5Var);
                    rg1 rg1Var3 = xe8.u;
                    wa9 wa9VarC5 = tn1.c(rg1Var3, false);
                    int iHashCode5 = Long.hashCode(uu5Var.U);
                    scb scbVarM5 = uu5Var.m();
                    sr9 sr9VarF4 = v7h.f0(uu5Var, sr9Var4);
                    u03.d.getClass();
                    uu5Var.m0();
                    z10 = uu5Var.T;
                    za7Var = ci7.l0;
                    if (z10) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    e00 e00Var9 = akd.y;
                    tl8.P(e00Var9, uu5Var, wa9VarC5);
                    e00 e00Var10 = akd.x;
                    tl8.P(e00Var10, uu5Var, scbVarM5);
                    Integer numValueOf3 = Integer.valueOf(iHashCode5);
                    e00 e00Var11 = akd.z;
                    tl8.P(e00Var11, uu5Var, numValueOf3);
                    tl8.K(uu5Var);
                    e00 e00Var12 = akd.w;
                    tl8.P(e00Var12, uu5Var, sr9VarF4);
                    uu5Var.i0(483959258);
                    if (z) {
                        sr9VarA = d26.B(pr9Var, ea6Var, 0.0f, 6);
                    } else {
                        sr9VarA = pr9Var;
                    }
                    if (z7) {
                        uu5Var.i0(464349603);
                        objT4 = uu5Var.T();
                        if (objT4 == jy1Var) {
                            objT4 = new k0g((byte) 3);
                            uu5Var.t0(objT4);
                        }
                        sr9VarA = a8e.a(sr9VarA, (gt5) objT4);
                        z11 = false;
                    } else {
                        z11 = false;
                        uu5Var.i0(464350510);
                    }
                    uu5Var.r(z11);
                    uu5Var.r(z11);
                    wa9 wa9VarC6 = tn1.c(rg1Var3, z11);
                    int i14 = i3;
                    int iHashCode6 = Long.hashCode(uu5Var.U);
                    scb scbVarM6 = uu5Var.m();
                    sr9 sr9VarF5 = v7h.f0(uu5Var, sr9VarA);
                    uu5Var.m0();
                    sr9 sr9Var7 = sr9Var4;
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var9, uu5Var, wa9VarC6);
                    tl8.P(e00Var10, uu5Var, scbVarM6);
                    tb2.x(iHashCode6, uu5Var, e00Var11, uu5Var);
                    tl8.P(e00Var12, uu5Var, sr9VarF5);
                    fk2.t((i14 >> 12) & 14, cz2Var, uu5Var, true);
                    ul8.d(z7, yn1.a.b(pr9Var), qr4.f(ayc.o0(0, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(300, 0, null, 6), 0.0f, 2), null, ul8.N(126917685, new ld0(ea6Var, y76Var3, z8, strL3, strD2, e4aVar3), uu5Var), uu5Var, 196992, 16);
                    uu5Var.r(true);
                    obj3 = obj4;
                    z5 = z6;
                    sr9Var3 = sr9Var7;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    obj3 = obj2;
                    z5 = z3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new f24(z, sr9Var3, obj3, z5, cz2Var, i, i2);
                }
            }
            i3 |= 3072;
            z3 = z2;
            if ((i & 24576) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i3 |= i10;
            }
            b2 = 1;
            if ((i3 & 9363) != 9362) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i3 & 1, z4)) {
                pr9Var = pr9.q;
                if (i11 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i4 != 0) {
                    obj4 = woi.a;
                } else {
                    obj4 = obj2;
                }
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                objT = uu5Var.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tb2.g(uu5Var);
                }
                ea6Var = (ea6) objT;
                Object[] objArr4 = {obj4};
                objT2 = uu5Var.T();
                b3 = 12;
                if (objT2 == jy1Var) {
                    objT2 = new anf(b3);
                    uu5Var.t0(objT2);
                }
                e4a e4aVar4 = (e4a) bf3.W(objArr4, (et5) objT2, uu5Var, 48);
                if (z) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (((a3g) uu5Var.k(zc8.a)).e) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                j = ((pl8) uu5Var.k(sl8.a)).a.r;
                z9 = ((hc2) uu5Var.k(p6h.g)).m;
                zF = uu5Var.f(j) | uu5Var.h(z9);
                objT3 = uu5Var.T();
                if (zF) {
                    boolean z17 = g86.a;
                    objT3 = a86.a(new c86(b2, j, z9));
                    uu5Var.t0(objT3);
                } else {
                    boolean z18 = g86.a;
                    objT3 = a86.a(new c86(b2, j, z9));
                    uu5Var.t0(objT3);
                }
                y76 y76Var4 = (y76) objT3;
                if (z8) {
                    i8 = -1638850688;
                    i9 = R.string.spoiler_hidden_content_description;
                } else {
                    i8 = -1638770367;
                    i9 = R.string.spoiler_hidden_simple_description;
                }
                String strL4 = cg5.l(uu5Var, i8, i9, uu5Var, false);
                String strD3 = ual.d0(R.string.spoiler_tap_to_reveal_hint, uu5Var);
                rg1 rg1Var4 = xe8.u;
                wa9 wa9VarC7 = tn1.c(rg1Var4, false);
                int iHashCode7 = Long.hashCode(uu5Var.U);
                scb scbVarM7 = uu5Var.m();
                sr9 sr9VarF6 = v7h.f0(uu5Var, sr9Var4);
                u03.d.getClass();
                uu5Var.m0();
                z10 = uu5Var.T;
                za7Var = ci7.l0;
                if (z10) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00 e00Var13 = akd.y;
                tl8.P(e00Var13, uu5Var, wa9VarC7);
                e00 e00Var14 = akd.x;
                tl8.P(e00Var14, uu5Var, scbVarM7);
                Integer numValueOf4 = Integer.valueOf(iHashCode7);
                e00 e00Var15 = akd.z;
                tl8.P(e00Var15, uu5Var, numValueOf4);
                tl8.K(uu5Var);
                e00 e00Var16 = akd.w;
                tl8.P(e00Var16, uu5Var, sr9VarF6);
                uu5Var.i0(483959258);
                if (z) {
                    sr9VarA = d26.B(pr9Var, ea6Var, 0.0f, 6);
                } else {
                    sr9VarA = pr9Var;
                }
                if (z7) {
                    uu5Var.i0(464349603);
                    objT4 = uu5Var.T();
                    if (objT4 == jy1Var) {
                        objT4 = new k0g((byte) 3);
                        uu5Var.t0(objT4);
                    }
                    sr9VarA = a8e.a(sr9VarA, (gt5) objT4);
                    z11 = false;
                } else {
                    z11 = false;
                    uu5Var.i0(464350510);
                }
                uu5Var.r(z11);
                uu5Var.r(z11);
                wa9 wa9VarC8 = tn1.c(rg1Var4, z11);
                int i15 = i3;
                int iHashCode8 = Long.hashCode(uu5Var.U);
                scb scbVarM8 = uu5Var.m();
                sr9 sr9VarF7 = v7h.f0(uu5Var, sr9VarA);
                uu5Var.m0();
                sr9 sr9Var8 = sr9Var4;
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var13, uu5Var, wa9VarC8);
                tl8.P(e00Var14, uu5Var, scbVarM8);
                tb2.x(iHashCode8, uu5Var, e00Var15, uu5Var);
                tl8.P(e00Var16, uu5Var, sr9VarF7);
                fk2.t((i15 >> 12) & 14, cz2Var, uu5Var, true);
                ul8.d(z7, yn1.a.b(pr9Var), qr4.f(ayc.o0(0, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(300, 0, null, 6), 0.0f, 2), null, ul8.N(126917685, new ld0(ea6Var, y76Var4, z8, strL4, strD3, e4aVar4), uu5Var), uu5Var, 196992, 16);
                uu5Var.r(true);
                obj3 = obj4;
                z5 = z6;
                sr9Var3 = sr9Var8;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                obj3 = obj2;
                z5 = z3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new f24(z, sr9Var3, obj3, z5, cz2Var, i, i2);
            }
        }
        i3 |= 48;
        sr9Var2 = sr9Var;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                obj2 = obj;
                if (uu5Var.i(obj2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            i6 = i2 & 8;
            if (i6 != 0) {
                if ((i & 3072) == 0) {
                    z3 = z2;
                    if (uu5Var.h(z3)) {
                        i7 = 2048;
                    } else {
                        i7 = 1024;
                    }
                    i3 |= i7;
                }
                if ((i & 24576) == 0) {
                    if (uu5Var.i(cz2Var)) {
                        i10 = 16384;
                    } else {
                        i10 = 8192;
                    }
                    i3 |= i10;
                }
                b2 = 1;
                if ((i3 & 9363) != 9362) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (uu5Var.Y(i3 & 1, z4)) {
                    pr9Var = pr9.q;
                    if (i11 != 0) {
                        sr9Var4 = pr9Var;
                    } else {
                        sr9Var4 = sr9Var2;
                    }
                    if (i4 != 0) {
                        obj4 = woi.a;
                    } else {
                        obj4 = obj2;
                    }
                    if (i6 != 0) {
                        z6 = false;
                    } else {
                        z6 = z3;
                    }
                    objT = uu5Var.T();
                    jy1Var = a13.a;
                    if (objT == jy1Var) {
                        objT = tb2.g(uu5Var);
                    }
                    ea6Var = (ea6) objT;
                    Object[] objArr5 = {obj4};
                    objT2 = uu5Var.T();
                    b3 = 12;
                    if (objT2 == jy1Var) {
                        objT2 = new anf(b3);
                        uu5Var.t0(objT2);
                    }
                    e4a e4aVar5 = (e4a) bf3.W(objArr5, (et5) objT2, uu5Var, 48);
                    if (z) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    if (((a3g) uu5Var.k(zc8.a)).e) {
                        z8 = true;
                    } else {
                        z8 = true;
                    }
                    j = ((pl8) uu5Var.k(sl8.a)).a.r;
                    z9 = ((hc2) uu5Var.k(p6h.g)).m;
                    zF = uu5Var.f(j) | uu5Var.h(z9);
                    objT3 = uu5Var.T();
                    if (zF) {
                        boolean z19 = g86.a;
                        objT3 = a86.a(new c86(b2, j, z9));
                        uu5Var.t0(objT3);
                    } else {
                        boolean z110 = g86.a;
                        objT3 = a86.a(new c86(b2, j, z9));
                        uu5Var.t0(objT3);
                    }
                    y76 y76Var5 = (y76) objT3;
                    if (z8) {
                        i8 = -1638850688;
                        i9 = R.string.spoiler_hidden_content_description;
                    } else {
                        i8 = -1638770367;
                        i9 = R.string.spoiler_hidden_simple_description;
                    }
                    String strL5 = cg5.l(uu5Var, i8, i9, uu5Var, false);
                    String strD4 = ual.d0(R.string.spoiler_tap_to_reveal_hint, uu5Var);
                    rg1 rg1Var5 = xe8.u;
                    wa9 wa9VarC9 = tn1.c(rg1Var5, false);
                    int iHashCode9 = Long.hashCode(uu5Var.U);
                    scb scbVarM9 = uu5Var.m();
                    sr9 sr9VarF8 = v7h.f0(uu5Var, sr9Var4);
                    u03.d.getClass();
                    uu5Var.m0();
                    z10 = uu5Var.T;
                    za7Var = ci7.l0;
                    if (z10) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    e00 e00Var17 = akd.y;
                    tl8.P(e00Var17, uu5Var, wa9VarC9);
                    e00 e00Var18 = akd.x;
                    tl8.P(e00Var18, uu5Var, scbVarM9);
                    Integer numValueOf5 = Integer.valueOf(iHashCode9);
                    e00 e00Var19 = akd.z;
                    tl8.P(e00Var19, uu5Var, numValueOf5);
                    tl8.K(uu5Var);
                    e00 e00Var110 = akd.w;
                    tl8.P(e00Var110, uu5Var, sr9VarF8);
                    uu5Var.i0(483959258);
                    if (z) {
                        sr9VarA = d26.B(pr9Var, ea6Var, 0.0f, 6);
                    } else {
                        sr9VarA = pr9Var;
                    }
                    if (z7) {
                        uu5Var.i0(464349603);
                        objT4 = uu5Var.T();
                        if (objT4 == jy1Var) {
                            objT4 = new k0g((byte) 3);
                            uu5Var.t0(objT4);
                        }
                        sr9VarA = a8e.a(sr9VarA, (gt5) objT4);
                        z11 = false;
                    } else {
                        z11 = false;
                        uu5Var.i0(464350510);
                    }
                    uu5Var.r(z11);
                    uu5Var.r(z11);
                    wa9 wa9VarC10 = tn1.c(rg1Var5, z11);
                    int i16 = i3;
                    int iHashCode10 = Long.hashCode(uu5Var.U);
                    scb scbVarM10 = uu5Var.m();
                    sr9 sr9VarF9 = v7h.f0(uu5Var, sr9VarA);
                    uu5Var.m0();
                    sr9 sr9Var9 = sr9Var4;
                    if (uu5Var.T) {
                        uu5Var.l(za7Var);
                    } else {
                        uu5Var.w0();
                    }
                    tl8.P(e00Var17, uu5Var, wa9VarC10);
                    tl8.P(e00Var18, uu5Var, scbVarM10);
                    tb2.x(iHashCode10, uu5Var, e00Var19, uu5Var);
                    tl8.P(e00Var110, uu5Var, sr9VarF9);
                    fk2.t((i16 >> 12) & 14, cz2Var, uu5Var, true);
                    ul8.d(z7, yn1.a.b(pr9Var), qr4.f(ayc.o0(0, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(300, 0, null, 6), 0.0f, 2), null, ul8.N(126917685, new ld0(ea6Var, y76Var5, z8, strL5, strD4, e4aVar5), uu5Var), uu5Var, 196992, 16);
                    uu5Var.r(true);
                    obj3 = obj4;
                    z5 = z6;
                    sr9Var3 = sr9Var9;
                } else {
                    uu5Var.b0();
                    sr9Var3 = sr9Var2;
                    obj3 = obj2;
                    z5 = z3;
                }
                f0dVarW = uu5Var.w();
                if (f0dVarW != null) {
                    f0dVarW.d = new f24(z, sr9Var3, obj3, z5, cz2Var, i, i2);
                }
            }
            i3 |= 3072;
            z3 = z2;
            if ((i & 24576) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i3 |= i10;
            }
            b2 = 1;
            if ((i3 & 9363) != 9362) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i3 & 1, z4)) {
                pr9Var = pr9.q;
                if (i11 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i4 != 0) {
                    obj4 = woi.a;
                } else {
                    obj4 = obj2;
                }
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                objT = uu5Var.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tb2.g(uu5Var);
                }
                ea6Var = (ea6) objT;
                Object[] objArr6 = {obj4};
                objT2 = uu5Var.T();
                b3 = 12;
                if (objT2 == jy1Var) {
                    objT2 = new anf(b3);
                    uu5Var.t0(objT2);
                }
                e4a e4aVar6 = (e4a) bf3.W(objArr6, (et5) objT2, uu5Var, 48);
                if (z) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (((a3g) uu5Var.k(zc8.a)).e) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                j = ((pl8) uu5Var.k(sl8.a)).a.r;
                z9 = ((hc2) uu5Var.k(p6h.g)).m;
                zF = uu5Var.f(j) | uu5Var.h(z9);
                objT3 = uu5Var.T();
                if (zF) {
                    boolean z111 = g86.a;
                    objT3 = a86.a(new c86(b2, j, z9));
                    uu5Var.t0(objT3);
                } else {
                    boolean z112 = g86.a;
                    objT3 = a86.a(new c86(b2, j, z9));
                    uu5Var.t0(objT3);
                }
                y76 y76Var6 = (y76) objT3;
                if (z8) {
                    i8 = -1638850688;
                    i9 = R.string.spoiler_hidden_content_description;
                } else {
                    i8 = -1638770367;
                    i9 = R.string.spoiler_hidden_simple_description;
                }
                String strL6 = cg5.l(uu5Var, i8, i9, uu5Var, false);
                String strD5 = ual.d0(R.string.spoiler_tap_to_reveal_hint, uu5Var);
                rg1 rg1Var6 = xe8.u;
                wa9 wa9VarC11 = tn1.c(rg1Var6, false);
                int iHashCode11 = Long.hashCode(uu5Var.U);
                scb scbVarM11 = uu5Var.m();
                sr9 sr9VarF10 = v7h.f0(uu5Var, sr9Var4);
                u03.d.getClass();
                uu5Var.m0();
                z10 = uu5Var.T;
                za7Var = ci7.l0;
                if (z10) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00 e00Var111 = akd.y;
                tl8.P(e00Var111, uu5Var, wa9VarC11);
                e00 e00Var112 = akd.x;
                tl8.P(e00Var112, uu5Var, scbVarM11);
                Integer numValueOf6 = Integer.valueOf(iHashCode11);
                e00 e00Var113 = akd.z;
                tl8.P(e00Var113, uu5Var, numValueOf6);
                tl8.K(uu5Var);
                e00 e00Var114 = akd.w;
                tl8.P(e00Var114, uu5Var, sr9VarF10);
                uu5Var.i0(483959258);
                if (z) {
                    sr9VarA = d26.B(pr9Var, ea6Var, 0.0f, 6);
                } else {
                    sr9VarA = pr9Var;
                }
                if (z7) {
                    uu5Var.i0(464349603);
                    objT4 = uu5Var.T();
                    if (objT4 == jy1Var) {
                        objT4 = new k0g((byte) 3);
                        uu5Var.t0(objT4);
                    }
                    sr9VarA = a8e.a(sr9VarA, (gt5) objT4);
                    z11 = false;
                } else {
                    z11 = false;
                    uu5Var.i0(464350510);
                }
                uu5Var.r(z11);
                uu5Var.r(z11);
                wa9 wa9VarC12 = tn1.c(rg1Var6, z11);
                int i17 = i3;
                int iHashCode12 = Long.hashCode(uu5Var.U);
                scb scbVarM12 = uu5Var.m();
                sr9 sr9VarF11 = v7h.f0(uu5Var, sr9VarA);
                uu5Var.m0();
                sr9 sr9Var10 = sr9Var4;
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var111, uu5Var, wa9VarC12);
                tl8.P(e00Var112, uu5Var, scbVarM12);
                tb2.x(iHashCode12, uu5Var, e00Var113, uu5Var);
                tl8.P(e00Var114, uu5Var, sr9VarF11);
                fk2.t((i17 >> 12) & 14, cz2Var, uu5Var, true);
                ul8.d(z7, yn1.a.b(pr9Var), qr4.f(ayc.o0(0, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(300, 0, null, 6), 0.0f, 2), null, ul8.N(126917685, new ld0(ea6Var, y76Var6, z8, strL6, strD5, e4aVar6), uu5Var), uu5Var, 196992, 16);
                uu5Var.r(true);
                obj3 = obj4;
                z5 = z6;
                sr9Var3 = sr9Var10;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                obj3 = obj2;
                z5 = z3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new f24(z, sr9Var3, obj3, z5, cz2Var, i, i2);
            }
        }
        i3 |= 384;
        obj2 = obj;
        i6 = i2 & 8;
        if (i6 != 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                if (uu5Var.h(z3)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i & 24576) == 0) {
                if (uu5Var.i(cz2Var)) {
                    i10 = 16384;
                } else {
                    i10 = 8192;
                }
                i3 |= i10;
            }
            b2 = 1;
            if ((i3 & 9363) != 9362) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (uu5Var.Y(i3 & 1, z4)) {
                pr9Var = pr9.q;
                if (i11 != 0) {
                    sr9Var4 = pr9Var;
                } else {
                    sr9Var4 = sr9Var2;
                }
                if (i4 != 0) {
                    obj4 = woi.a;
                } else {
                    obj4 = obj2;
                }
                if (i6 != 0) {
                    z6 = false;
                } else {
                    z6 = z3;
                }
                objT = uu5Var.T();
                jy1Var = a13.a;
                if (objT == jy1Var) {
                    objT = tb2.g(uu5Var);
                }
                ea6Var = (ea6) objT;
                Object[] objArr7 = {obj4};
                objT2 = uu5Var.T();
                b3 = 12;
                if (objT2 == jy1Var) {
                    objT2 = new anf(b3);
                    uu5Var.t0(objT2);
                }
                e4a e4aVar7 = (e4a) bf3.W(objArr7, (et5) objT2, uu5Var, 48);
                if (z) {
                    z7 = false;
                } else {
                    z7 = false;
                }
                if (((a3g) uu5Var.k(zc8.a)).e) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                j = ((pl8) uu5Var.k(sl8.a)).a.r;
                z9 = ((hc2) uu5Var.k(p6h.g)).m;
                zF = uu5Var.f(j) | uu5Var.h(z9);
                objT3 = uu5Var.T();
                if (zF) {
                    boolean z113 = g86.a;
                    objT3 = a86.a(new c86(b2, j, z9));
                    uu5Var.t0(objT3);
                } else {
                    boolean z114 = g86.a;
                    objT3 = a86.a(new c86(b2, j, z9));
                    uu5Var.t0(objT3);
                }
                y76 y76Var7 = (y76) objT3;
                if (z8) {
                    i8 = -1638850688;
                    i9 = R.string.spoiler_hidden_content_description;
                } else {
                    i8 = -1638770367;
                    i9 = R.string.spoiler_hidden_simple_description;
                }
                String strL7 = cg5.l(uu5Var, i8, i9, uu5Var, false);
                String strD6 = ual.d0(R.string.spoiler_tap_to_reveal_hint, uu5Var);
                rg1 rg1Var7 = xe8.u;
                wa9 wa9VarC13 = tn1.c(rg1Var7, false);
                int iHashCode13 = Long.hashCode(uu5Var.U);
                scb scbVarM13 = uu5Var.m();
                sr9 sr9VarF12 = v7h.f0(uu5Var, sr9Var4);
                u03.d.getClass();
                uu5Var.m0();
                z10 = uu5Var.T;
                za7Var = ci7.l0;
                if (z10) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                e00 e00Var115 = akd.y;
                tl8.P(e00Var115, uu5Var, wa9VarC13);
                e00 e00Var116 = akd.x;
                tl8.P(e00Var116, uu5Var, scbVarM13);
                Integer numValueOf7 = Integer.valueOf(iHashCode13);
                e00 e00Var117 = akd.z;
                tl8.P(e00Var117, uu5Var, numValueOf7);
                tl8.K(uu5Var);
                e00 e00Var118 = akd.w;
                tl8.P(e00Var118, uu5Var, sr9VarF12);
                uu5Var.i0(483959258);
                if (z) {
                    sr9VarA = d26.B(pr9Var, ea6Var, 0.0f, 6);
                } else {
                    sr9VarA = pr9Var;
                }
                if (z7) {
                    uu5Var.i0(464349603);
                    objT4 = uu5Var.T();
                    if (objT4 == jy1Var) {
                        objT4 = new k0g((byte) 3);
                        uu5Var.t0(objT4);
                    }
                    sr9VarA = a8e.a(sr9VarA, (gt5) objT4);
                    z11 = false;
                } else {
                    z11 = false;
                    uu5Var.i0(464350510);
                }
                uu5Var.r(z11);
                uu5Var.r(z11);
                wa9 wa9VarC14 = tn1.c(rg1Var7, z11);
                int i18 = i3;
                int iHashCode14 = Long.hashCode(uu5Var.U);
                scb scbVarM14 = uu5Var.m();
                sr9 sr9VarF13 = v7h.f0(uu5Var, sr9VarA);
                uu5Var.m0();
                sr9 sr9Var11 = sr9Var4;
                if (uu5Var.T) {
                    uu5Var.l(za7Var);
                } else {
                    uu5Var.w0();
                }
                tl8.P(e00Var115, uu5Var, wa9VarC14);
                tl8.P(e00Var116, uu5Var, scbVarM14);
                tb2.x(iHashCode14, uu5Var, e00Var117, uu5Var);
                tl8.P(e00Var118, uu5Var, sr9VarF13);
                fk2.t((i18 >> 12) & 14, cz2Var, uu5Var, true);
                ul8.d(z7, yn1.a.b(pr9Var), qr4.f(ayc.o0(0, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(300, 0, null, 6), 0.0f, 2), null, ul8.N(126917685, new ld0(ea6Var, y76Var7, z8, strL7, strD6, e4aVar7), uu5Var), uu5Var, 196992, 16);
                uu5Var.r(true);
                obj3 = obj4;
                z5 = z6;
                sr9Var3 = sr9Var11;
            } else {
                uu5Var.b0();
                sr9Var3 = sr9Var2;
                obj3 = obj2;
                z5 = z3;
            }
            f0dVarW = uu5Var.w();
            if (f0dVarW != null) {
                f0dVarW.d = new f24(z, sr9Var3, obj3, z5, cz2Var, i, i2);
            }
        }
        i3 |= 3072;
        z3 = z2;
        if ((i & 24576) == 0) {
            if (uu5Var.i(cz2Var)) {
                i10 = 16384;
            } else {
                i10 = 8192;
            }
            i3 |= i10;
        }
        b2 = 1;
        if ((i3 & 9363) != 9362) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (uu5Var.Y(i3 & 1, z4)) {
            pr9Var = pr9.q;
            if (i11 != 0) {
                sr9Var4 = pr9Var;
            } else {
                sr9Var4 = sr9Var2;
            }
            if (i4 != 0) {
                obj4 = woi.a;
            } else {
                obj4 = obj2;
            }
            if (i6 != 0) {
                z6 = false;
            } else {
                z6 = z3;
            }
            objT = uu5Var.T();
            jy1Var = a13.a;
            if (objT == jy1Var) {
                objT = tb2.g(uu5Var);
            }
            ea6Var = (ea6) objT;
            Object[] objArr8 = {obj4};
            objT2 = uu5Var.T();
            b3 = 12;
            if (objT2 == jy1Var) {
                objT2 = new anf(b3);
                uu5Var.t0(objT2);
            }
            e4a e4aVar8 = (e4a) bf3.W(objArr8, (et5) objT2, uu5Var, 48);
            if (z) {
                z7 = false;
            } else {
                z7 = false;
            }
            if (((a3g) uu5Var.k(zc8.a)).e) {
                z8 = true;
            } else {
                z8 = true;
            }
            j = ((pl8) uu5Var.k(sl8.a)).a.r;
            z9 = ((hc2) uu5Var.k(p6h.g)).m;
            zF = uu5Var.f(j) | uu5Var.h(z9);
            objT3 = uu5Var.T();
            if (zF) {
                boolean z115 = g86.a;
                objT3 = a86.a(new c86(b2, j, z9));
                uu5Var.t0(objT3);
            } else {
                boolean z116 = g86.a;
                objT3 = a86.a(new c86(b2, j, z9));
                uu5Var.t0(objT3);
            }
            y76 y76Var8 = (y76) objT3;
            if (z8) {
                i8 = -1638850688;
                i9 = R.string.spoiler_hidden_content_description;
            } else {
                i8 = -1638770367;
                i9 = R.string.spoiler_hidden_simple_description;
            }
            String strL8 = cg5.l(uu5Var, i8, i9, uu5Var, false);
            String strD7 = ual.d0(R.string.spoiler_tap_to_reveal_hint, uu5Var);
            rg1 rg1Var8 = xe8.u;
            wa9 wa9VarC15 = tn1.c(rg1Var8, false);
            int iHashCode15 = Long.hashCode(uu5Var.U);
            scb scbVarM15 = uu5Var.m();
            sr9 sr9VarF14 = v7h.f0(uu5Var, sr9Var4);
            u03.d.getClass();
            uu5Var.m0();
            z10 = uu5Var.T;
            za7Var = ci7.l0;
            if (z10) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            e00 e00Var119 = akd.y;
            tl8.P(e00Var119, uu5Var, wa9VarC15);
            e00 e00Var1110 = akd.x;
            tl8.P(e00Var1110, uu5Var, scbVarM15);
            Integer numValueOf8 = Integer.valueOf(iHashCode15);
            e00 e00Var1111 = akd.z;
            tl8.P(e00Var1111, uu5Var, numValueOf8);
            tl8.K(uu5Var);
            e00 e00Var1112 = akd.w;
            tl8.P(e00Var1112, uu5Var, sr9VarF14);
            uu5Var.i0(483959258);
            if (z) {
                sr9VarA = d26.B(pr9Var, ea6Var, 0.0f, 6);
            } else {
                sr9VarA = pr9Var;
            }
            if (z7) {
                uu5Var.i0(464349603);
                objT4 = uu5Var.T();
                if (objT4 == jy1Var) {
                    objT4 = new k0g((byte) 3);
                    uu5Var.t0(objT4);
                }
                sr9VarA = a8e.a(sr9VarA, (gt5) objT4);
                z11 = false;
            } else {
                z11 = false;
                uu5Var.i0(464350510);
            }
            uu5Var.r(z11);
            uu5Var.r(z11);
            wa9 wa9VarC16 = tn1.c(rg1Var8, z11);
            int i19 = i3;
            int iHashCode16 = Long.hashCode(uu5Var.U);
            scb scbVarM16 = uu5Var.m();
            sr9 sr9VarF15 = v7h.f0(uu5Var, sr9VarA);
            uu5Var.m0();
            sr9 sr9Var12 = sr9Var4;
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var119, uu5Var, wa9VarC16);
            tl8.P(e00Var1110, uu5Var, scbVarM16);
            tb2.x(iHashCode16, uu5Var, e00Var1111, uu5Var);
            tl8.P(e00Var1112, uu5Var, sr9VarF15);
            fk2.t((i19 >> 12) & 14, cz2Var, uu5Var, true);
            ul8.d(z7, yn1.a.b(pr9Var), qr4.f(ayc.o0(0, 0, null, 6), 0.0f, 2), qr4.g(ayc.o0(300, 0, null, 6), 0.0f, 2), null, ul8.N(126917685, new ld0(ea6Var, y76Var8, z8, strL8, strD7, e4aVar8), uu5Var), uu5Var, 196992, 16);
            uu5Var.r(true);
            obj3 = obj4;
            z5 = z6;
            sr9Var3 = sr9Var12;
        } else {
            uu5Var.b0();
            sr9Var3 = sr9Var2;
            obj3 = obj2;
            z5 = z3;
        }
        f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f24(z, sr9Var3, obj3, z5, cz2Var, i, i2);
        }
    }

    public static final void m(deb debVar, gt5 gt5Var, et5 et5Var, et5 et5Var2, uu5 uu5Var, int i) {
        debVar.getClass();
        gt5Var.getClass();
        et5Var.getClass();
        et5Var2.getClass();
        uu5Var.k0(-446302399);
        int i2 = i | (uu5Var.g(debVar) ? 4 : 2) | (uu5Var.i(gt5Var) ? 32 : 16) | (uu5Var.i(et5Var) ? 256 : 128);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            qf2.a(et5Var2, null, i53.J(6, 2, null, uu5Var), 0L, null, null, null, ul8.N(1440814170, new dne(debVar, et5Var, gt5Var, (byte) 10), uu5Var), uu5Var, 12582918, 122);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied(debVar, gt5Var, et5Var, et5Var2, i);
        }
    }

    public static final void n(ls9 ls9Var, et5 et5Var, uu5 uu5Var, int i) {
        et5Var.getClass();
        uu5Var.k0(-504425374);
        int i2 = (uu5Var.g(ls9Var) ? 4 : 2) | i | (uu5Var.i(et5Var) ? 32 : 16);
        if (uu5Var.Y(i2 & 1, (i2 & 19) != 18)) {
            qf2.a(et5Var, null, null, 0L, null, null, null, ul8.N(-1138239063, new old(ls9Var, (byte) 8), uu5Var), uu5Var, ((i2 >> 3) & 14) | 12582912, 126);
        } else {
            uu5Var.b0();
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new nge(ls9Var, et5Var, i, (byte) 20);
        }
    }

    public static final void o(String str, String str2, String str3, sr9 sr9Var, uu5 uu5Var, int i) {
        uu5 uu5Var2;
        uu5Var.k0(-787373100);
        int i2 = i | (uu5Var.g(str) ? 4 : 2) | (uu5Var.g(str2) ? 32 : 16) | (uu5Var.g(str3) ? 256 : 128) | (uu5Var.g(sr9Var) ? 2048 : 1024);
        if (uu5Var.Y(i2 & 1, (i2 & 1171) != 1170)) {
            ee0 ee0Var = new ee0(2.0f, true, new ds());
            sr9 sr9VarG0 = leg.G0(v76.w(sr9Var, qf2.g(akd.n(uu5Var).G, uu5Var), new z3g(16.0f, 16.0f, 16.0f, 16.0f)), 14.0f, 12.0f);
            bo2 bo2VarA = zn2.a(ee0Var, xe8.G, uu5Var, 6);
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
            t5h t5hVarA = t5h.a(akd.o(uu5Var).f, 0L, qt.D(22), null, null, 0L, null, 0L, null, null, 0, 16777213);
            r4h.b(str, leg.J0(pr9.q, 0.0f, 0.0f, 0.0f, 2.0f, 7), ((hc2) uu5Var.k(p6h.g)).i, null, 0L, null, po5.A, 0L, null, null, 0L, 2, false, 1, 0, null, t5hVarA, uu5Var, (i2 & 14) | 1572912, 24960, 110520);
            r4h.b(str2, null, akd.n(uu5Var).q, null, 0L, null, po5.z, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).k, uu5Var, ((i2 >> 3) & 14) | 1572864, 24960, 110522);
            r4h.b(str3, null, akd.n(uu5Var).s, null, 0L, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, akd.o(uu5Var).l, uu5Var, (i2 >> 6) & 14, 24960, 110586);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
        } else {
            uu5Var2 = uu5Var;
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ied((byte) 24, i, (Object) str, (Object) str2, (Object) str3, (Object) sr9Var);
        }
    }

    public static final void p(kv2 kv2Var, float f2, boolean z, et5 et5Var, t8g t8gVar, uu5 uu5Var, int i) {
        uu5 uu5Var2 = uu5Var;
        uu5Var2.k0(1958107092);
        int i2 = i | (uu5Var2.i(kv2Var) ? 4 : 2) | (uu5Var2.d(f2) ? 32 : 16) | (uu5Var2.h(z) ? 256 : 128) | (uu5Var2.i(et5Var) ? 2048 : 1024) | (uu5Var2.g(t8gVar) ? 16384 : 8192);
        if (uu5Var2.Y(i2 & 1, (i2 & 9363) != 9362)) {
            zk4 zk4Var = sl8.a;
            cn2 cn2Var = ((pl8) uu5Var2.k(zk4Var)).a;
            t5h t5hVar = ((pl8) uu5Var2.k(zk4Var)).b.l;
            float f3 = h9g.a;
            z3g z3gVar = new z3g(f3, f3, f3, f3);
            boolean z2 = ((i2 & 112) == 32) | ((57344 & i2) == 16384);
            Object objT = uu5Var2.T();
            jy1 jy1Var = a13.a;
            if (z2 || objT == jy1Var) {
                objT = ayc.W(new vl9(f2, t8gVar.e));
                uu5Var2.t0(objT);
            }
            v2 v2Var = (v2) objT;
            String str = kv2Var.b;
            int i3 = kv2Var.d;
            String strM = cg5.m(str, ual.d0(R.string.stats_list_separator, uu5Var2), h9g.t(i3, uu5Var2));
            pr9 pr9Var = pr9.q;
            sr9 sr9VarI0 = u6e.i0(dtk.g(ttf.j(ttf.f(pr9Var, 1.0f), 48.0f, 0.0f, 2), z3gVar).K(z ? v76.w(pr9Var, t8gVar.q, z3gVar) : pr9Var), z, false, new hgd(0), et5Var, 10);
            boolean zG = uu5Var2.g(strM);
            Object objT2 = uu5Var2.T();
            if (zG || objT2 == jy1Var) {
                objT2 = new b5f(strM, (byte) 11);
                uu5Var2.t0(objT2);
            }
            sr9 sr9VarG0 = leg.G0(a8e.a(sr9VarI0, (gt5) objT2), 4.0f, 8.0f);
            bo2 bo2VarA = zn2.a(jn4.e, xe8.G, uu5Var2, 6);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF0 = v7h.f0(uu5Var2, sr9VarG0);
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
            tl8.P(e00Var, uu5Var2, bo2VarA);
            e00 e00Var2 = akd.x;
            tl8.P(e00Var2, uu5Var2, scbVarM);
            Integer numValueOf = Integer.valueOf(iHashCode);
            e00 e00Var3 = akd.z;
            tl8.P(e00Var3, uu5Var2, numValueOf);
            tl8.K(uu5Var2);
            e00 e00Var4 = akd.w;
            tl8.P(e00Var4, uu5Var2, sr9VarF0);
            xhd xhdVarA = uhd.a(jn4.a, xe8.F, uu5Var2, 48);
            int iHashCode2 = Long.hashCode(uu5Var2.U);
            scb scbVarM2 = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, pr9Var);
            uu5Var2.m0();
            if (uu5Var2.T) {
                uu5Var2.l(za7Var);
            } else {
                uu5Var2.w0();
            }
            tl8.P(e00Var, uu5Var2, xhdVarA);
            tl8.P(e00Var2, uu5Var2, scbVarM2);
            tb2.x(iHashCode2, uu5Var2, e00Var3, uu5Var2);
            tl8.P(e00Var4, uu5Var2, sr9VarF1);
            r4h.b(kv2Var.b, new xj7(1.0f, true), cn2Var.q, null, 0L, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, t5hVar, uu5Var, 0, 24960, 110584);
            r4h.b(x7g.d(i3), leg.J0(pr9Var, 8.0f, 0.0f, 0.0f, 0.0f, 14), cn2Var.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, t5h.a(t5hVar, 0L, 0L, null, null, 0L, null, 0L, null, null, 0, 16777151), uu5Var, 0, 0, 131064);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            Object objT3 = uu5Var2.T();
            if (objT3 == jy1Var) {
                objT3 = new anf((byte) 24);
                uu5Var2.t0(objT3);
            }
            uh7.s(v2Var, t8gVar, (et5) objT3, leg.J0(pr9Var, 0.0f, 4.0f, 0.0f, 0.0f, 13), Float.valueOf(1.0f), 4.0f, null, null, uu5Var2, ((i2 >> 9) & 112) | 221568);
            uu5Var2.r(true);
        } else {
            uu5Var2.b0();
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new f0g(kv2Var, f2, z, et5Var, t8gVar, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void q(final mx6 mx6Var, final n15 n15Var, final gt5 gt5Var, final t8g t8gVar, final l8g l8gVar, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        Integer numValueOf;
        Object next;
        mx6Var.getClass();
        gt5Var.getClass();
        t8gVar.getClass();
        l8gVar.getClass();
        uu5Var.k0(321596803);
        int i2 = i | (uu5Var.i(mx6Var) ? 4 : 2) | (uu5Var.g(n15Var) ? 32 : 16) | (uu5Var.i(gt5Var) ? 256 : 128) | (uu5Var.g(t8gVar) ? 2048 : 1024) | (uu5Var.g(l8gVar) ? 16384 : 8192) | 196608;
        if (uu5Var.Y(i2 & 1, (74899 & i2) != 74898)) {
            Iterator it = mx6Var.iterator();
            while (true) {
                numValueOf = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                int i3 = ((kv2) next).a;
                Integer num = n15Var.a;
                if (num != null && i3 == num.intValue()) {
                    break;
                }
            }
            final kv2 kv2Var = (kv2) next;
            Object[] objArr = new Object[0];
            Object objT = uu5Var.T();
            if (objT == a13.a) {
                objT = new anf((byte) 23);
                uu5Var.t0(objT);
            }
            final e4a e4aVar = (e4a) bf3.W(objArr, (et5) objT, uu5Var, 48);
            Iterator it2 = mx6Var.iterator();
            if (it2.hasNext()) {
                numValueOf = Integer.valueOf(((kv2) it2.next()).d);
                while (it2.hasNext()) {
                    Integer numValueOf2 = Integer.valueOf(((kv2) it2.next()).d);
                    if (numValueOf.compareTo(numValueOf2) < 0) {
                        numValueOf = numValueOf2;
                    }
                }
            }
            final int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
            if (iIntValue < 1) {
                iIntValue = 1;
            }
            int iB = ((k0) mx6Var).b() - 5;
            int i4 = iB >= 0 ? iB : 0;
            String strD0 = ual.d0(R.string.stats_studios, uu5Var);
            final int i5 = i4;
            cz2 cz2VarN = ul8.N(1232337204, new vt5() { // from class: h8g
                @Override // defpackage.vt5
                public final Object g(Object obj, Object obj2, Object obj3) {
                    n15 n15Var2;
                    jy1 jy1Var;
                    uu5 uu5Var2 = (uu5) obj2;
                    int iIntValue2 = ((Integer) obj3).intValue();
                    ((do2) obj).getClass();
                    byte b2 = 16;
                    if (uu5Var2.Y(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                        sr9 sr9VarH0 = leg.H0(bv3.e(pr9.q, ayc.e0(1.0f, 400.0f, null, 4), 2), 16.0f, 0.0f, 2);
                        bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var2, 0);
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
                        tl8.P(akd.y, uu5Var2, bo2VarA);
                        tl8.P(akd.x, uu5Var2, scbVarM);
                        tl8.P(akd.z, uu5Var2, Integer.valueOf(iHashCode));
                        tl8.K(uu5Var2);
                        tl8.P(akd.w, uu5Var2, sr9VarF0);
                        uu5Var2.i0(1508605660);
                        e4a e4aVar2 = e4aVar;
                        boolean zBooleanValue = ((Boolean) e4aVar2.getValue()).booleanValue();
                        Collection collection = mx6Var;
                        Iterator it3 = ql2.q1(collection, zBooleanValue ? ((k0) collection).b() : 5).iterator();
                        while (true) {
                            boolean zHasNext = it3.hasNext();
                            n15Var2 = n15Var;
                            jy1Var = a13.a;
                            if (!zHasNext) {
                                break;
                            }
                            kv2 kv2Var2 = (kv2) it3.next();
                            uu5Var2.f0(1128489768, Integer.valueOf(kv2Var2.a));
                            float f2 = kv2Var2.d / iIntValue;
                            int i6 = kv2Var2.a;
                            Integer num2 = n15Var2.a;
                            boolean z = num2 != null && i6 == num2.intValue();
                            gt5 gt5Var2 = gt5Var;
                            boolean zG = uu5Var2.g(gt5Var2) | uu5Var2.i(kv2Var2);
                            Object objT2 = uu5Var2.T();
                            if (zG || objT2 == jy1Var) {
                                objT2 = new ghe(gt5Var2, kv2Var2, b2);
                                uu5Var2.t0(objT2);
                            }
                            boolean z2 = z;
                            uu5 uu5Var3 = uu5Var2;
                            s6e.p(kv2Var2, f2, z2, (et5) objT2, t8gVar, uu5Var3, 0);
                            uu5Var3.r(false);
                            uu5Var2 = uu5Var3;
                            b2 = 16;
                        }
                        uu5 uu5Var4 = uu5Var2;
                        byte b3 = 5;
                        uu5Var4.r(false);
                        int i7 = i5;
                        if (i7 > 0) {
                            uu5Var4.i0(1508621101);
                            boolean zBooleanValue2 = ((Boolean) e4aVar2.getValue()).booleanValue();
                            boolean zG2 = uu5Var4.g(e4aVar2);
                            Object objT3 = uu5Var4.T();
                            if (zG2 || objT3 == jy1Var) {
                                objT3 = new t7g(e4aVar2, (byte) 1);
                                uu5Var4.t0(objT3);
                            }
                            h9g.i(i7, 0, (et5) objT3, uu5Var4, null, zBooleanValue2);
                            uu5Var4 = uu5Var4;
                        } else {
                            uu5Var4.i0(-477321736);
                        }
                        uu5Var4.r(false);
                        kv2 kv2Var3 = kv2Var;
                        boolean z3 = kv2Var3 != null;
                        wr4 wr4VarD = qr4.d(ayc.e0(1.0f, 400.0f, null, 4), 14);
                        h15 h15VarM = qr4.m(ayc.e0(1.0f, 400.0f, null, 4), 14);
                        cz2 cz2VarN2 = ul8.N(-1135548542, new dne(kv2Var3, n15Var2, l8gVar, b3), uu5Var4);
                        uu5 uu5Var5 = uu5Var4;
                        ul8.f(z3, null, wr4VarD, h15VarM, null, cz2VarN2, uu5Var5, 1572870, 18);
                        uu5Var5.r(true);
                    } else {
                        uu5Var2.b0();
                    }
                    return woi.a;
                }
            }, uu5Var);
            pr9 pr9Var = pr9.q;
            h9g.f(196656, 28, null, cz2VarN, uu5Var, pr9Var, strD0);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new pg0(mx6Var, (Object) n15Var, (Object) gt5Var, (Object) t8gVar, (Object) l8gVar, (Object) sr9Var2, i, (byte) 26);
        }
    }

    public static final void r(jw6 jw6Var, String str, String str2, boolean z, gt5 gt5Var, boolean z2, uu5 uu5Var, int i) {
        boolean z3;
        uu5 uu5Var2 = uu5Var;
        jw6Var.getClass();
        str.getClass();
        str2.getClass();
        gt5Var.getClass();
        uu5Var2.k0(1178091771);
        int i2 = i | (uu5Var2.g(jw6Var) ? 4 : 2) | (uu5Var2.g(str) ? 32 : 16) | (uu5Var2.g(str2) ? 256 : 128) | (uu5Var2.h(z) ? 2048 : 1024) | (uu5Var2.i(gt5Var) ? 16384 : 8192) | 196608;
        if (uu5Var2.Y(i2 & 1, (74899 & i2) != 74898)) {
            pr9 pr9Var = pr9.q;
            sr9 sr9VarF = ttf.f(pr9Var, 1.0f);
            uu5Var2.i0(-1725163550);
            boolean z4 = ((57344 & i2) == 16384) | ((i2 & 7168) == 2048);
            Object objT = uu5Var2.T();
            if (z4 || objT == a13.a) {
                objT = new sk((byte) 8, gt5Var, z);
                uu5Var2.t0(objT);
            }
            sr9 sr9VarQ = ayc.q(pr9Var, false, null, null, (et5) objT, 15);
            uu5Var2.r(false);
            sr9 sr9VarF0 = leg.F0(h8e.k(sr9VarF.K(sr9VarQ), 1.0f), 16.0f);
            xhd xhdVarA = uhd.a(jn4.a, xe8.E, uu5Var2, 48);
            int iHashCode = Long.hashCode(uu5Var2.U);
            scb scbVarM = uu5Var2.m();
            sr9 sr9VarF1 = v7h.f0(uu5Var2, sr9VarF0);
            u03.d.getClass();
            uu5Var2.m0();
            boolean z5 = uu5Var2.T;
            za7 za7Var = ci7.l0;
            if (z5) {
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
            zk4 zk4Var = sl8.a;
            rs6.a(jw6Var, null, ttf.p(pr9Var, 24.0f), ((pl8) uu5Var2.k(zk4Var)).a.s, uu5Var, (i2 & 14) | 48, 0);
            xj7 xj7VarH = fk2.h(pr9Var, 16.0f, uu5Var, 1.0f, true);
            bo2 bo2VarA = zn2.a(jn4.c, xe8.G, uu5Var, 0);
            int iHashCode2 = Long.hashCode(uu5Var.U);
            scb scbVarM2 = uu5Var.m();
            sr9 sr9VarF2 = v7h.f0(uu5Var, xj7VarH);
            uu5Var.m0();
            if (uu5Var.T) {
                uu5Var.l(za7Var);
            } else {
                uu5Var.w0();
            }
            tl8.P(e00Var, uu5Var, bo2VarA);
            tl8.P(e00Var2, uu5Var, scbVarM2);
            tb2.x(iHashCode2, uu5Var, e00Var3, uu5Var);
            tl8.P(e00Var4, uu5Var, sr9VarF2);
            r4h.b(str, null, ((pl8) uu5Var.k(zk4Var)).a.q, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.j, uu5Var, (i2 >> 3) & 14, 0, 131066);
            r4h.b(str2, null, ((pl8) uu5Var.k(zk4Var)).a.s, null, 0L, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((pl8) uu5Var.k(zk4Var)).b.l, uu5Var, (i2 >> 6) & 14, 0, 131066);
            uu5Var2 = uu5Var;
            uu5Var2.r(true);
            ayc.k(uu5Var2, ttf.t(pr9Var, 12.0f));
            lt4.g(z, gt5Var, null, true, uu5Var2, ((i2 >> 9) & 14) | 3072, 4);
            uu5Var2.r(true);
            z3 = true;
        } else {
            uu5Var2.b0();
            z3 = z2;
        }
        f0d f0dVarW = uu5Var2.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ice(jw6Var, str, str2, z, gt5Var, z3, i, (byte) 0);
        }
    }

    public static final void s(mx6 mx6Var, mx6 mx6Var2, boolean z, boolean z2, t8g t8gVar, l8g l8gVar, sr9 sr9Var, uu5 uu5Var, int i) {
        sr9 sr9Var2;
        mx6Var.getClass();
        mx6Var2.getClass();
        t8gVar.getClass();
        l8gVar.getClass();
        uu5Var.k0(-1637413480);
        int i2 = i | (uu5Var.g(mx6Var) ? 4 : 2) | (uu5Var.g(mx6Var2) ? 32 : 16) | (uu5Var.h(z) ? 256 : 128) | (uu5Var.h(z2) ? 2048 : 1024) | (uu5Var.g(t8gVar) ? 16384 : 8192) | (uu5Var.g(l8gVar) ? 131072 : 65536) | 1572864;
        byte b2 = 1;
        if (uu5Var.Y(i2 & 1, (599187 & i2) != 599186)) {
            a6a a6aVar = (a6a) uu5Var.k(rh9.a);
            String strD0 = ual.d0(R.string.stats_card_most_played, uu5Var);
            mx6 mx6VarW = W(mx6Var, true, uu5Var);
            mx6 mx6VarW2 = W(mx6Var2, false, uu5Var);
            boolean zI = ((i2 & 458752) == 131072) | uu5Var.i(a6aVar) | ((i2 & 896) == 256);
            Object objT = uu5Var.T();
            if (zI || objT == a13.a) {
                objT = new u6g(l8gVar, a6aVar, z, b2);
                uu5Var.t0(objT);
            }
            pr9 pr9Var = pr9.q;
            i(strD0, mx6VarW, mx6VarW2, z2, t8gVar, (gt5) objT, pr9Var, uu5Var, i2 & 3734528);
            sr9Var2 = pr9Var;
        } else {
            uu5Var.b0();
            sr9Var2 = sr9Var;
        }
        f0d f0dVarW = uu5Var.w();
        if (f0dVarW != null) {
            f0dVarW.d = new ms3(mx6Var, mx6Var2, z, z2, t8gVar, l8gVar, sr9Var2, i);
        }
    }

    public static void u(pw7 pw7Var, String str, Integer num, String str2, boolean z, Map map) {
        if (str != null) {
            pw7Var.add(new jdh(kdh.y, "https://www.imdb.com/title/".concat(str)));
        }
        if (num != null) {
            pw7Var.add(new jdh(kdh.z, "https://www.themoviedb.org/" + str2 + "/" + num.intValue()));
        }
        if (z) {
            String str3 = (String) map.get(zs6.x);
            if (str3 != null) {
                String str4 = bne.a;
                pw7Var.add(new jdh(kdh.A, "https://myanimelist.net/anime/".concat(str3)));
            }
            String str5 = (String) map.get(zs6.y);
            if (str5 != null) {
                String str6 = bne.a;
                pw7Var.add(new jdh(kdh.B, "https://anidb.net/anime/".concat(str5)));
            }
        }
    }

    public static void v(pw7 pw7Var, String str, String str2) {
        if (str != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                pw7Var.add(new jdh(kdh.t, str));
            }
        }
        pw7Var.add(new jdh(kdh.u, "https://www.google.com/search?q=".concat(as4.K(str2))));
    }

    public static void w(pw7 pw7Var, String str, String str2) {
        pw7Var.add(new jdh(kdh.D, bjb.q("https://en.wikipedia.org/wiki/", as4.K(edg.B0(str, " ", "_", false)), "_(", str2, ")")));
    }

    public static Map x(String str) {
        return jk8.S(new k3b("grant_type", "refresh_token"), new k3b("refresh_token", str));
    }

    public static String y(Comparable comparable, Comparable comparable2, Comparable comparable3, Comparable comparable4) {
        if (comparable == null || (comparable3 != null && comparable.compareTo(comparable3) <= 0)) {
            comparable = null;
        }
        if (comparable2 == null || (comparable4 != null && comparable2.compareTo(comparable4) >= 0)) {
            comparable2 = null;
        }
        if (comparable == null) {
            if (comparable2 == null) {
                return null;
            }
            return "≤" + comparable2;
        }
        if (comparable2 == null) {
            return comparable + "+";
        }
        return comparable + "–" + comparable2;
    }
}
