package defpackage;

import android.app.ActivityOptions;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.Log;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class oj8 implements udg, yu1, kra, kfg, xq2, s5e {
    public static final oj8 v = new oj8(new md9(8), new md9(9), 1);
    public final /* synthetic */ byte q;
    public Object t;
    public Object u;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public oj8(byte b) {
        this(new w1((byte) 4), new long[10], (byte) 10);
        this.q = b;
        switch (b) {
            case 9:
                this.t = new sxi(0);
                this.u = new sxi(0);
                break;
            case 10:
                break;
            case 25:
                this.t = new LinkedHashMap();
                this.u = new LinkedHashMap();
                break;
            default:
                this.t = new Intent("android.intent.action.VIEW");
                break;
        }
    }

    public static void l0(oj8 oj8Var, j27 j27Var) {
        w1 w1Var = (w1) oj8Var.t;
        long[] jArr = (long[]) w1Var.t;
        w1 w1Var2 = (w1) j27Var.t;
        long[] jArr2 = (long[]) w1Var2.t;
        long[] jArr3 = (long[]) j27Var.u;
        dok.e(jArr, jArr2, jArr3);
        long[] jArr4 = (long[]) w1Var.u;
        long[] jArr5 = (long[]) w1Var2.u;
        long[] jArr6 = (long[]) w1Var2.v;
        dok.e(jArr4, jArr5, jArr6);
        dok.e((long[]) w1Var.v, jArr6, jArr3);
        dok.e((long[]) oj8Var.u, (long[]) w1Var2.t, jArr5);
    }

    public static oj8 m0(ns7 ns7Var) {
        return new oj8(ns7Var, ((wzi) ns7Var).e());
    }

    @Override // defpackage.xq2
    public final Object A(mr2 mr2Var, ja3 ja3Var) {
        return ((xq2) this.t).A(mr2Var, ja3Var);
    }

    public final int A0(int i) {
        wa9 wa9VarP0 = p0();
        ci7 ci7Var = (ci7) this.t;
        return wa9VarP0.e((gca) ci7Var.Y.e, ci7Var.m(), i);
    }

    @Override // defpackage.xq2
    public final Set B() {
        return ((xq2) this.t).B();
    }

    public final int B0(int i) {
        wa9 wa9VarP0 = p0();
        ci7 ci7Var = (ci7) this.t;
        return wa9VarP0.c((gca) ci7Var.Y.e, ci7Var.m(), i);
    }

    public final po4 C0(InputConnection inputConnection, EditorInfo editorInfo) {
        j27 j27Var = (j27) this.u;
        if (inputConnection == null) {
            return null;
        }
        return inputConnection instanceof po4 ? (po4) inputConnection : new po4(editorInfo, inputConnection, (EditText) j27Var.t);
    }

    @Override // defpackage.kra
    public final List D(Integer num) {
        List listD = ((kra) this.t).D(null);
        cvf cvfVar = (cvf) this.u;
        int i = cvfVar.v;
        return i < 0 ? listD : ql2.f1(sy1.y(cvfVar, num, i, Integer.valueOf(cvfVar.G(cvfVar.b, i))), listD);
    }

    public final void D0(int i) {
        Object acdVar;
        i37 i37Var = (i37) this.u;
        j37 j37Var = (j37) this.t;
        n5g n5gVar = j37Var.d;
        cvg cvgVar = j37Var.c;
        if (i == 0) {
            try {
                Bundle bundle = (Bundle) i37Var.a().t;
                long jCurrentTimeMillis = (System.currentTimeMillis() / 1000) - bundle.getLong("install_begin_timestamp_seconds");
                acdVar = (0 > jCurrentTimeMillis || jCurrentTimeMillis >= 604801) ? null : zpa.b(bundle.getString("install_referrer"));
            } catch (Throwable th) {
                acdVar = new acd(th);
            }
            Throwable thA = dcd.a(acdVar);
            if (thA != null) {
                ef8 ef8Var = j37Var.b;
                ef8Var.getClass();
                leg.X0(ef8Var.a, thA, "Install referrer could not be read", true);
                acdVar = null;
            }
            String str = (String) acdVar;
            SharedPreferences.Editor editorPutBoolean = ((SharedPreferences) cvgVar.getValue()).edit().putBoolean("checked", true);
            if (str != null) {
                editorPutBoolean.putString("link", str);
            }
            editorPutBoolean.apply();
            n5gVar.j(str);
        } else if (i == 2 || i == 3) {
            ((SharedPreferences) cvgVar.getValue()).edit().putBoolean("checked", true).apply();
            n5gVar.j(null);
        }
        try {
            i37Var.a = (byte) 3;
            if (i37Var.d != null) {
                as4.S("Unbinding from service.");
                i37Var.b.unbindService(i37Var.d);
                i37Var.d = null;
            }
            i37Var.c = null;
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.xq2
    public final boolean E() {
        return ((xq2) this.t).E();
    }

    public final void E0(tn5 tn5Var) {
        g76 g76Var = (g76) this.u;
        z8a z8aVar = (z8a) this.t;
        int i = tn5Var.b;
        if (i == 0) {
            g76Var.execute(new zwk((Object) z8aVar, (Object) tn5Var.a, (byte) 5));
        } else {
            g76Var.execute(new px1(z8aVar, i, (byte) 0));
        }
    }

    @Override // defpackage.s5e
    public final int F(int i) {
        do {
            i = ((u80) this.u).n(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.t).charAt(i)));
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0100  */
    public final void F0(d6h d6hVar) {
        d6h d6hVar2;
        d6h d6hVar3;
        f4b f4bVar = (f4b) this.u;
        String str = d6hVar.c;
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            d6h d6hVar4 = (d6h) f4bVar.getValue();
            xw2.x(syfVarR, syfVarU, gt5VarE);
            if (d6hVar4 == null) {
                f4bVar.setValue(d6hVar);
                return;
            }
            boolean z = d6hVar4.g;
            String str2 = d6hVar4.b;
            String str3 = d6hVar4.c;
            int i = d6hVar4.a;
            p0h p0hVar = d6hVar4.h;
            if (z) {
                boolean z2 = d6hVar.g;
                String str4 = d6hVar.b;
                int i2 = d6hVar.a;
                if (z2) {
                    long j = d6hVar.f;
                    long j2 = d6hVar4.f;
                    if (j < j2 || j - j2 >= 5000 || e77.i(str3, "\n") || e77.i(str3, "\r\n") || e77.i(str, "\n") || e77.i(str, "\r\n") || p0hVar != d6hVar.h) {
                        d6hVar2 = null;
                    } else {
                        if (p0hVar == p0h.q && str3.length() + i == i2) {
                            d6hVar3 = new d6h(d6hVar4.a, "", bjb.p(str3, str), d6hVar4.d, d6hVar.e, d6hVar4.f, false, 64);
                        } else if (p0hVar != p0h.t || d6hVar4.a() != d6hVar.a() || (d6hVar4.a() != m0h.q && d6hVar4.a() != m0h.t)) {
                            d6hVar2 = null;
                        } else if (i == str4.length() + i2) {
                            d6hVar3 = new d6h(d6hVar.a, bjb.p(str4, str2), "", d6hVar4.d, d6hVar.e, d6hVar4.f, false, 64);
                        } else {
                            int i3 = d6hVar4.a;
                            if (i3 == i2) {
                                d6hVar2 = new d6h(i3, bjb.D(str2, str4), "", d6hVar4.d, d6hVar.e, d6hVar4.f, false, 64);
                            } else {
                                d6hVar2 = null;
                            }
                        }
                        d6hVar2 = d6hVar3;
                    }
                } else {
                    d6hVar2 = null;
                }
            } else {
                d6hVar2 = null;
            }
            if (d6hVar2 != null) {
                f4bVar.setValue(d6hVar2);
            } else {
                k0();
                f4bVar.setValue(d6hVar);
            }
        } catch (Throwable th) {
            xw2.x(syfVarR, syfVarU, gt5VarE);
            throw th;
        }
    }

    @Override // defpackage.s5e
    public final int G(int i) {
        do {
            i = ((u80) this.u).k(i);
            if (i == -1) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.t).charAt(i - 1)));
        return i;
    }

    public final void G0(boolean z) {
        zo4 zo4Var = (zo4) ((j27) this.u).u;
        if (zo4Var.u != z) {
            if (zo4Var.t != null) {
                io4 io4VarA = io4.a();
                yo4 yo4Var = zo4Var.t;
                xe0 xe0Var = io4VarA.b;
                bn1.p("initCallback cannot be null", yo4Var);
                ReentrantReadWriteLock reentrantReadWriteLock = io4VarA.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    ArrayList arrayList = new ArrayList();
                    xe0Var.getClass();
                    pe0 pe0Var = new pe0(xe0Var);
                    while (pe0Var.hasNext()) {
                        go4 go4Var = (go4) pe0Var.next();
                        if (go4Var.a == yo4Var) {
                            arrayList.add(go4Var);
                        }
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        xe0Var.remove((go4) obj);
                    }
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            zo4Var.u = z;
            if (z) {
                zo4.a(zo4Var.q, io4.a().c());
            }
        }
    }

    @Override // defpackage.xq2
    public final boolean H() {
        return ((xq2) this.t).H();
    }

    public final void H0(List list) {
        if (list != null) {
            this.t = list;
        } else {
            vbd.s("Null files");
        }
    }

    @Override // defpackage.xq2
    public final rg5 I() {
        return ((xq2) this.t).I();
    }

    public final void I0(String str) {
        if (TextUtils.isEmpty(str)) {
            ds.i("offerToken can not be empty");
        } else {
            this.u = str;
        }
    }

    @Override // defpackage.xq2
    public final Object J(yth ythVar, String str, boolean z, ii iiVar) {
        return ((xq2) this.t).J(ythVar, str, z, iiVar);
    }

    public final void J0(String str) {
        this.u = str;
    }

    @Override // defpackage.yu1
    public final void K(int[] iArr) {
        iArr[0] = l();
    }

    public final void K0(jtb jtbVar) {
        this.t = jtbVar;
        if (jtbVar.a() != null) {
            jtbVar.a().getClass();
            String str = jtbVar.a().d;
            if (str != null) {
                this.u = str;
            }
        }
    }

    @Override // defpackage.yu1
    public final List L(int i, int i2, gt5 gt5Var) {
        vjk vjkVar = (vjk) this.u;
        if (vjkVar == null) {
            e77.X("prefetchScope");
            throw null;
        }
        u65 u65Var = new u65(gt5Var, (byte) 5);
        do7 do7Var = (do7) vjkVar.q;
        f4b f4bVar = do7Var.e;
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            wn7 wn7Var = (wn7) f4bVar.getValue();
            xw2.x(syfVarR, syfVarU, gt5VarE);
            syf syfVarR2 = xw2.r();
            gt5 gt5VarE2 = syfVarR2 != null ? syfVarR2.e() : null;
            syf syfVarU2 = xw2.u(syfVarR2);
            try {
                ym7 ym7Var = ((wn7) f4bVar.getValue()).l;
                xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                ym7 ym7Var2 = ym7Var == null ? null : ym7Var;
                xm7 xm7VarA = ym7Var2 != null ? ym7Var2.a(i2, wn7Var.j, do7Var.c, new fu6(u65Var, i2, wn7Var)) : null;
                if (xm7VarA == null) {
                    xm7VarA = tk4.a;
                }
                return bn1.N(xm7VarA);
            } catch (Throwable th) {
                xw2.x(syfVarR2, syfVarU2, gt5VarE2);
                throw th;
            }
        } catch (Throwable th2) {
            xw2.x(syfVarR, syfVarU, gt5VarE);
            throw th2;
        }
    }

    public final void L0(wa9 wa9Var) {
        ((f4b) this.u).setValue(wa9Var);
    }

    @Override // defpackage.udg
    public final boolean M(x23 x23Var) {
        ii7 ii7VarQ0 = q0();
        r7b r7bVar = ii7VarQ0 != null ? ii7VarQ0.f : null;
        if (r7bVar == null || r7bVar.f()) {
            return true;
        }
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            boolean zJ = r7bVar.j(x23Var);
            xw2.x(syfVarR, syfVarU, gt5VarE);
            return zJ;
        } catch (Throwable th) {
            try {
                ii7VarQ0.getClass();
                throw th;
            } catch (Throwable th2) {
                xw2.x(syfVarR, syfVarU, gt5VarE);
                throw th2;
            }
        }
    }

    @Override // defpackage.yu1
    public final int N() {
        return o0().n.size();
    }

    @Override // defpackage.xq2
    public final Object O(yth ythVar, String str, boolean z, ojg ojgVar) {
        return ((xq2) this.t).O(ythVar, str, z, ojgVar);
    }

    @Override // defpackage.xq2
    public final Object P(mr2 mr2Var, long j, iyc iycVar, ja3 ja3Var) {
        return ((xq2) this.t).P(mr2Var, j, iycVar, ja3Var);
    }

    @Override // defpackage.xq2
    public final rg5 Q() {
        return ((xq2) this.t).Q();
    }

    @Override // defpackage.yu1
    public final void R(int[] iArr) {
        int i = ((xn7) ql2.K0(o0().n)).o + (-o0().o);
        if (i > 0) {
            i = 0;
        }
        iArr[0] = Math.abs(i);
    }

    @Override // defpackage.kra
    public final boolean S() {
        return ((kra) this.t).S();
    }

    @Override // defpackage.xq2
    public final Object T(yth ythVar, String str, boolean z, euh euhVar, ja3 ja3Var) {
        return ((xq2) this.t).T(ythVar, str, z, euhVar, ja3Var);
    }

    @Override // defpackage.yu1
    public final Object U(int i) {
        return ((xn7) o0().n.get(i)).k;
    }

    @Override // defpackage.yu1
    public final int W() {
        return ((xn7) ql2.K0(o0().n)).a;
    }

    @Override // defpackage.xq2
    public final boolean X() {
        return ((xq2) this.t).X();
    }

    @Override // defpackage.xq2
    public final boolean Y() {
        return ((xq2) this.t).Y();
    }

    @Override // defpackage.xq2
    public final Object Z(mr2 mr2Var, long j, ja3 ja3Var) {
        return ((xq2) this.t).Z(mr2Var, j, ja3Var);
    }

    @Override // defpackage.yu1
    public final boolean a() {
        return !o0().n.isEmpty();
    }

    @Override // defpackage.udg
    public final boolean a0() {
        r7b r7bVar;
        ii7 ii7VarQ0 = q0();
        if (ii7VarQ0 == null || (r7bVar = ii7VarQ0.f) == null) {
            return true;
        }
        return r7bVar.f();
    }

    @Override // defpackage.udg
    public final vdg apply() {
        pi7 pi7Var = (pi7) this.t;
        ii7 ii7VarQ0 = q0();
        if (ii7VarQ0 != null) {
            pi7Var.a(ii7VarQ0, false);
        }
        return pi7Var.e(this.u);
    }

    @Override // defpackage.yu1
    public final w04 b() {
        return o0().i;
    }

    @Override // defpackage.xq2
    public final Object b0(yth ythVar, ja3 ja3Var) {
        return ((xq2) this.t).b0(ythVar, ja3Var);
    }

    @Override // defpackage.s5e
    public final int c(int i) {
        CharSequence charSequence = (CharSequence) this.t;
        do {
            i = ((u80) this.u).k(i);
            if (i == -1 || i == charSequence.length()) {
                return -1;
            }
        } while (Character.isWhitespace(charSequence.charAt(i)));
        return i;
    }

    @Override // defpackage.xq2
    public final int c0() {
        return ((xq2) this.t).c0();
    }

    @Override // defpackage.udg
    public final void cancel() {
        ii7 ii7VarQ0 = q0();
        if ((ii7VarQ0 != null ? ii7VarQ0.f : null) != null) {
            ((pi7) this.t).g(this.u);
        }
    }

    @Override // defpackage.xq2
    public final Object d(mr2 mr2Var, String str, boolean z, euh euhVar, ja3 ja3Var) {
        return ((xq2) this.t).d(mr2Var, str, z, euhVar, ja3Var);
    }

    @Override // defpackage.xq2
    public final boolean d0() {
        return ((xq2) this.t).d0();
    }

    @Override // defpackage.yu1
    public final int e() {
        if (o0().q == 0) {
            return -1;
        }
        return o0().q - 1;
    }

    public final c4h e0(List list) {
        gm4 gm4Var;
        Exception e;
        try {
            int size = list.size();
            int i = 0;
            gm4Var = null;
            while (i < size) {
                try {
                    gm4 gm4Var2 = (gm4) list.get(i);
                    try {
                        gm4Var2.a((um4) this.u);
                        i++;
                        gm4Var = gm4Var2;
                    } catch (Exception e2) {
                        e = e2;
                        gm4Var = gm4Var2;
                        StringBuilder sb = new StringBuilder();
                        int iE = ((u80) ((um4) this.u).f).e();
                        h5h h5hVarD = ((um4) this.u).d();
                        um4 um4Var = (um4) this.u;
                        sb.append("Error while applying EditCommand batch to buffer (length=" + iE + ", composition=" + h5hVarD + ", selection=" + h5h.i(ual.c(um4Var.b, um4Var.c)) + "):");
                        sb.append('\n');
                        ql2.Q0(list, sb, "\n", new j0(gm4Var, this), 60);
                        throw new RuntimeException(sb.toString(), e);
                    }
                } catch (Exception e3) {
                    e = e3;
                }
            }
            um4 um4Var2 = (um4) this.u;
            um4Var2.getClass();
            b40 b40Var = new b40(((u80) um4Var2.f).toString());
            um4 um4Var3 = (um4) this.u;
            long jC = ual.c(um4Var3.b, um4Var3.c);
            h5h h5hVar = h5h.h(((c4h) this.t).b) ? null : new h5h(jC);
            c4h c4hVar = new c4h(b40Var, h5hVar != null ? h5hVar.a : ual.c(h5h.f(jC), h5h.g(jC)), ((um4) this.u).d());
            this.t = c4hVar;
            return c4hVar;
        } catch (Exception e4) {
            gm4Var = null;
            e = e4;
        }
    }

    @Override // defpackage.xq2
    public final Object f(yth ythVar, String str, boolean z, euh euhVar, ii iiVar) {
        return ((xq2) this.t).f(ythVar, str, z, euhVar, iiVar);
    }

    public final wo0 f0() {
        List list = (List) this.t;
        if (list != null) {
            return new wo0(list, (String) this.u);
        }
        ds.r("Missing required properties: files");
        return null;
    }

    @Override // defpackage.yu1
    public final int g(int i) {
        return ((xn7) o0().n.get(i)).p;
    }

    public final eh1 g0() {
        if (((jtb) this.t) != null) {
            return new eh1(this);
        }
        vbd.s("ProductDetails is required for constructing ProductDetailsParams.");
        return null;
    }

    @Override // defpackage.yu1
    public final int h() {
        return yg7.H(o0());
    }

    public final j27 h0() {
        Intent intent = (Intent) this.t;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
        intent.putExtras(new Bundle());
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        String languageTag = adjustedDefault.size() > 0 ? adjustedDefault.get(0).toLanguageTag() : null;
        if (!TextUtils.isEmpty(languageTag)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", languageTag);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            ActivityOptions activityOptionsMakeBasic = (ActivityOptions) this.u;
            if (activityOptionsMakeBasic == null) {
                activityOptionsMakeBasic = ActivityOptions.makeBasic();
                this.u = activityOptionsMakeBasic;
            }
            o4.v(activityOptionsMakeBasic);
        }
        if (i >= 36) {
            if (((ActivityOptions) this.u) == null) {
                this.u = ActivityOptions.makeBasic();
            }
            y4.g((ActivityOptions) this.u, !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false));
        }
        ActivityOptions activityOptions = (ActivityOptions) this.u;
        return new j27((Object) intent, (Object) (activityOptions != null ? activityOptions.toBundle() : null), (byte) 9);
    }

    @Override // defpackage.xq2
    public final Object i(mr2 mr2Var, String str, boolean z, ii iiVar) {
        return ((xq2) this.t).i(mr2Var, str, z, iiVar);
    }

    public final hp6 i0(String str, cw5 cw5Var, yn6 yn6Var) {
        hp6 hp6Var = new hp6((yq6) this.t);
        if (cw5Var != null) {
            hp6Var.k = cw5Var;
        }
        jp6 jp6Var = (jp6) this.u;
        if (jp6Var != null) {
            jp6Var.c(hp6Var);
        }
        hp6Var.e(str);
        if (yn6Var != null) {
            hp6Var.h = yn6Var;
        }
        return hp6Var;
    }

    @Override // defpackage.yu1
    public final void j(int[] iArr) {
        iArr[0] = W();
    }

    public final void j0(String str, PrintWriter printWriter) {
        m88 m88Var = (m88) this.u;
        if (m88Var.b.u <= 0) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Loaders:");
        String strConcat = str.concat("    ");
        int i = 0;
        while (true) {
            j2g j2gVar = m88Var.b;
            if (i >= j2gVar.u) {
                return;
            }
            k88 k88Var = (k88) j2gVar.d(i);
            printWriter.print(str);
            printWriter.print("  #");
            printWriter.print(m88Var.b.b(i));
            printWriter.print(": ");
            printWriter.println(k88Var.toString());
            printWriter.print(strConcat);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mArgs=");
            printWriter.println((Object) null);
            printWriter.print(strConcat);
            printWriter.print("mLoader=");
            printWriter.println(k88Var.l);
            kjk kjkVar = k88Var.l;
            String strConcat2 = strConcat.concat("  ");
            kjkVar.getClass();
            printWriter.print(strConcat2);
            printWriter.print("mId=");
            printWriter.print(0);
            printWriter.print(" mListener=");
            printWriter.println(kjkVar.a);
            if (kjkVar.b || kjkVar.e) {
                printWriter.print(strConcat2);
                printWriter.print("mStarted=");
                printWriter.print(kjkVar.b);
                printWriter.print(" mContentChanged=");
                printWriter.print(kjkVar.e);
                printWriter.print(" mProcessingChange=");
                printWriter.println(false);
            }
            if (kjkVar.c || kjkVar.d) {
                printWriter.print(strConcat2);
                printWriter.print("mAbandoned=");
                printWriter.print(kjkVar.c);
                printWriter.print(" mReset=");
                printWriter.println(kjkVar.d);
            }
            if (kjkVar.g != null) {
                printWriter.print(strConcat2);
                printWriter.print("mTask=");
                printWriter.print(kjkVar.g);
                printWriter.print(" waiting=");
                kjkVar.g.getClass();
                printWriter.println(false);
            }
            if (kjkVar.h != null) {
                printWriter.print(strConcat2);
                printWriter.print("mCancellingTask=");
                printWriter.print(kjkVar.h);
                printWriter.print(" waiting=");
                kjkVar.h.getClass();
                printWriter.println(false);
            }
            if (k88Var.n != null) {
                printWriter.print(strConcat);
                printWriter.print("mCallbacks=");
                printWriter.println(k88Var.n);
                lbb lbbVar = k88Var.n;
                String strConcat3 = strConcat.concat("  ");
                lbbVar.getClass();
                printWriter.print(strConcat3);
                printWriter.print("mDeliveredData=");
                printWriter.println(lbbVar.t);
            }
            printWriter.print(strConcat);
            printWriter.print("mData=");
            kjk kjkVar2 = k88Var.l;
            Object obj = k88Var.e;
            Object obj2 = obj != d3a.k ? obj : null;
            kjkVar2.getClass();
            StringBuilder sb = new StringBuilder(64);
            if (obj2 == null) {
                sb.append("null");
            } else {
                Class<?> cls = obj2.getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}");
            }
            printWriter.println(sb.toString());
            printWriter.print(strConcat);
            printWriter.print("mStarted=");
            printWriter.println(k88Var.c > 0);
            i++;
        }
    }

    @Override // defpackage.xq2
    public final boolean k() {
        return ((xq2) this.t).k();
    }

    public final void k0() {
        f4b f4bVar = (f4b) this.u;
        syf syfVarR = xw2.r();
        gt5 gt5VarE = syfVarR != null ? syfVarR.e() : null;
        syf syfVarU = xw2.u(syfVarR);
        try {
            d6h d6hVar = (d6h) f4bVar.getValue();
            xw2.x(syfVarR, syfVarU, gt5VarE);
            if (d6hVar != null) {
                joi joiVar = (joi) this.t;
                kzf kzfVar = joiVar.b;
                kzf kzfVar2 = joiVar.c;
                kzfVar2.clear();
                while (kzfVar2.size() + kzfVar.size() > joiVar.a - 1) {
                    if (kzfVar.isEmpty()) {
                        vbd.m("List is empty.");
                        return;
                    }
                    kzfVar.remove(0);
                }
                kzfVar.add(d6hVar);
            }
            f4bVar.setValue(null);
        } catch (Throwable th) {
            xw2.x(syfVarR, syfVarU, gt5VarE);
            throw th;
        }
    }

    @Override // defpackage.yu1
    public final int l() {
        return ((xn7) ql2.S0(o0().n)).a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.FileWriter, java.io.Writer] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // defpackage.kfg
    public final nfl m(Object obj) throws Throwable {
        ?? fileWriter;
        ?? r3;
        z23 z23Var = (z23) this.u;
        JSONObject jSONObject = (JSONObject) ((eg3) ((ai2) this.t).v).q.submit(new zw3(this, (byte) 4)).get();
        ?? r0 = 0;
        if (jSONObject != null) {
            mce mceVarV = ((p26) z23Var.c).v(jSONObject);
            ehd ehdVar = (ehd) z23Var.d;
            long j = mceVarV.c;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Writing settings to cache file...", null);
            }
            try {
                jSONObject.put("expires_at", j);
                fileWriter = new FileWriter((File) ehdVar.q);
                try {
                    try {
                        fileWriter.write(jSONObject.toString());
                        fileWriter.flush();
                        r3 = fileWriter;
                    } catch (Throwable th) {
                        th = th;
                        r0 = fileWriter;
                        iv2.b(r0, "Failed to close settings writer.");
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    Log.e("FirebaseCrashlytics", "Failed to cache settings", e);
                    r3 = fileWriter;
                }
            } catch (Exception e2) {
                e = e2;
                fileWriter = 0;
            } catch (Throwable th2) {
                th = th2;
                iv2.b(r0, "Failed to close settings writer.");
                throw th;
            }
            iv2.b(r3, "Failed to close settings writer.");
            z23.k("Loaded settings: ", jSONObject);
            String str = ((sge) z23Var.b).f;
            SharedPreferences.Editor editorEdit = ((Context) z23Var.a).getSharedPreferences("com.google.firebase.crashlytics", 0).edit();
            fileWriter = "existing_instance_identifier";
            editorEdit.putString("existing_instance_identifier", str);
            editorEdit.apply();
            ((AtomicReference) z23Var.g).set(mceVarV);
            ((jyg) ((AtomicReference) z23Var.h).get()).b(mceVarV);
        }
        return leg.l0(null);
    }

    @Override // defpackage.yu1
    public final int n() {
        return o0().q;
    }

    public final KeyListener n0(KeyListener keyListener) {
        if ((keyListener instanceof NumberKeyListener) || (keyListener instanceof so4)) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new so4(keyListener);
    }

    @Override // defpackage.xq2
    public final Object o(long j, vu2 vu2Var) {
        return ((xq2) this.t).o(j, vu2Var);
    }

    public final wn7 o0() {
        wn7 wn7Var = (wn7) this.t;
        if (wn7Var != null) {
            return wn7Var;
        }
        e77.X("layoutInfo");
        throw null;
    }

    @Override // defpackage.s5e
    public final int p(int i) {
        do {
            i = ((u80) this.u).n(i);
            if (i == -1 || i == 0) {
                return -1;
            }
        } while (Character.isWhitespace(((CharSequence) this.t).charAt(i - 1)));
        return i;
    }

    public final wa9 p0() {
        return (wa9) ((f4b) this.u).getValue();
    }

    @Override // defpackage.xq2
    public final Set q(mr2 mr2Var) {
        mr2Var.getClass();
        return ((xq2) this.t).q(mr2Var);
    }

    public final ii7 q0() {
        pi7 pi7Var = (pi7) this.t;
        ci7 ci7Var = (ci7) pi7Var.B.g(this.u);
        if (ci7Var != null) {
            return (ii7) pi7Var.x.g(ci7Var);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // defpackage.xq2
    public final Object r(mr2 mr2Var, String str, int i, String str2, la3 la3Var) {
        akj akjVar;
        xq2 xq2Var;
        if (la3Var instanceof akj) {
            akjVar = (akj) la3Var;
            int i2 = akjVar.B;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                akjVar.B = i2 - Integer.MIN_VALUE;
            } else {
                akjVar = new akj(this, la3Var);
            }
        } else {
            akjVar = new akj(this, la3Var);
        }
        akj akjVar2 = akjVar;
        Object obj = akjVar2.z;
        int i3 = akjVar2.B;
        jc3 jc3Var = jc3.q;
        if (i3 == 0) {
            d26.N(obj);
            xq2 xq2Var2 = (xq2) this.t;
            z2k z2kVar = (z2k) this.u;
            akjVar2.v = str;
            akjVar2.w = str2;
            akjVar2.x = xq2Var2;
            akjVar2.y = i;
            akjVar2.B = 1;
            Object objC = z2kVar.c(mr2Var, akjVar2);
            if (objC != jc3Var) {
                obj = objC;
                xq2Var = xq2Var2;
            }
        }
        if (i3 != 1) {
            if (i3 == 2) {
                d26.N(obj);
                return obj;
            }
            ds.r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = akjVar2.y;
        xq2Var = akjVar2.x;
        str2 = akjVar2.w;
        str = akjVar2.v;
        d26.N(obj);
        akjVar2.v = null;
        akjVar2.w = null;
        akjVar2.x = null;
        akjVar2.y = i;
        akjVar2.B = 2;
        Object objR = xq2Var.r((mr2) obj, str, i, str2, akjVar2);
        return objR == jc3Var ? jc3Var : objR;
    }

    public final synchronized Map r0() {
        JSONObject jSONObject;
        JSONObject jSONObjectM = ((u54) this.t).m((String) ((cvg) this.u).getValue());
        jSONObject = jSONObjectM != null ? jSONObjectM.getJSONObject("receiptsToSkus") : null;
        return jSONObject != null ? v7h.q0(jSONObject, false) : np4.q;
    }

    @Override // defpackage.xq2
    public final Object s(long j, la3 la3Var) {
        return ((xq2) this.t).s(j, la3Var);
    }

    public final void s0(AttributeSet attributeSet, int i) {
        TypedArray typedArrayObtainStyledAttributes = ((EditText) this.t).getContext().obtainStyledAttributes(attributeSet, ppc.i, i, 0);
        try {
            boolean z = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            G0(z);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final int t0(int i) {
        wa9 wa9VarP0 = p0();
        ci7 ci7Var = (ci7) this.t;
        return wa9VarP0.d((gca) ci7Var.Y.e, ci7Var.n(), i);
    }

    public final String toString() {
        switch (this.q) {
            case 0:
                w1 w1Var = new w1(oj8.class.getSimpleName(), (byte) 17);
                uj8 uj8Var = (uj8) this.t;
                boolean z = false;
                byte b = 16;
                if (uj8Var != null) {
                    String strP0 = u6e.p0(uj8Var.toString());
                    w1 w1Var2 = new w1(b, z);
                    ((w1) w1Var.v).v = w1Var2;
                    w1Var.v = w1Var2;
                    w1Var2.u = strP0;
                    w1Var2.t = "keyStrength";
                }
                if (((cs4) this.u) != null) {
                    w1 w1Var3 = new w1(b, z);
                    ((w1) w1Var.v).v = w1Var3;
                    w1Var.v = w1Var3;
                    w1Var3.u = "keyEquivalence";
                }
                return w1Var.toString();
            case 19:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                Class<?> cls = ((ns7) this.t).getClass();
                sb.append(cls.getSimpleName());
                sb.append("{");
                sb.append(Integer.toHexString(System.identityHashCode(cls)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.xq2
    public final Object u(long j, ja3 ja3Var, String str) {
        return ((xq2) this.t).u(j, ja3Var, str);
    }

    public final int u0(int i) {
        wa9 wa9VarP0 = p0();
        ci7 ci7Var = (ci7) this.t;
        return wa9VarP0.a((gca) ci7Var.Y.e, ci7Var.n(), i);
    }

    @Override // defpackage.yu1
    public final int v(int i) {
        return ((xn7) o0().n.get(i)).a;
    }

    public final int v0(int i) {
        wa9 wa9VarP0 = p0();
        ci7 ci7Var = (ci7) this.t;
        return wa9VarP0.d((gca) ci7Var.Y.e, ci7Var.m(), i);
    }

    @Override // defpackage.yu1
    public final int w(int i) {
        return 0;
    }

    public final int w0(int i) {
        wa9 wa9VarP0 = p0();
        ci7 ci7Var = (ci7) this.t;
        return wa9VarP0.a((gca) ci7Var.Y.e, ci7Var.m(), i);
    }

    @Override // defpackage.xq2
    public final rg5 x() {
        return ((xq2) this.t).x();
    }

    public final LinkedHashMap x0(Map map) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.t;
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap);
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            beg begVar = (beg) entry.getValue();
            beg begVar2 = (beg) linkedHashMap.get(str);
            if (begVar2 != null) {
                if (begVar.d.compareTo(begVar2.d) > 0) {
                    linkedHashMap2.put(str, begVar);
                }
            } else if (((LinkedHashSet) this.u).contains(str) || !begVar.e) {
                linkedHashMap2.put(str, begVar);
            }
        }
        return linkedHashMap2;
    }

    public final int y0(int i) {
        wa9 wa9VarP0 = p0();
        ci7 ci7Var = (ci7) this.t;
        return wa9VarP0.e((gca) ci7Var.Y.e, ci7Var.n(), i);
    }

    @Override // defpackage.yu1
    public final void z(int[] iArr) {
        xn7 xn7Var = (xn7) ql2.S0(o0().n);
        iArr[0] = Math.abs(((xn7Var.o + xn7Var.p) + o0().t) - o0().p);
    }

    public final int z0(int i) {
        wa9 wa9VarP0 = p0();
        ci7 ci7Var = (ci7) this.t;
        return wa9VarP0.c((gca) ci7Var.Y.e, ci7Var.n(), i);
    }

    @Override // defpackage.yu1
    public final int y(int i) {
        return i;
    }

    public /* synthetic */ oj8(Object obj, Object obj2, byte b) {
        this.q = b;
        this.t = obj;
        this.u = obj2;
    }

    public oj8(u54 u54Var) {
        this.q = (byte) 2;
        this.t = u54Var;
        this.u = new cvg(new qi((Object) this, (byte) 1));
    }

    public oj8(xq2 xq2Var, z2k z2kVar) {
        this.q = (byte) 28;
        xq2Var.getClass();
        z2kVar.getClass();
        this.t = xq2Var;
        this.u = z2kVar;
    }

    public oj8(ci7 ci7Var, wa9 wa9Var) {
        this.q = (byte) 15;
        this.t = ci7Var;
        this.u = tl8.B(wa9Var);
    }

    public oj8(ns7 ns7Var, uzi uziVar) {
        this.q = (byte) 19;
        this.t = ns7Var;
        uziVar.getClass();
        ug3 ug3Var = ug3.b;
        ug3Var.getClass();
        gy0 gy0Var = new gy0(uziVar, m88.d, ug3Var);
        kg2 kg2VarA = r1d.a(m88.class);
        String strC = kg2VarA.c();
        if (strC != null) {
            this.u = (m88) gy0Var.x(kg2VarA, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strC));
        } else {
            ds.i("Local and anonymous classes can not be ViewModels");
            throw null;
        }
    }

    public oj8(d6h d6hVar, joi joiVar) {
        this.q = (byte) 27;
        this.t = joiVar;
        this.u = tl8.B(d6hVar);
    }

    public oj8(EditText editText) {
        this.q = (byte) 3;
        this.t = editText;
        this.u = new j27(editText);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public oj8(j27 j27Var) {
        this((byte) 10);
        this.q = (byte) 10;
        l0(this, j27Var);
    }

    public oj8(z23 z23Var, ai2 ai2Var) {
        this.q = (byte) 26;
        this.u = z23Var;
        this.t = ai2Var;
    }

    public oj8(bjd bjdVar) {
        this.q = (byte) 22;
        this.t = bjdVar;
        this.u = new rd1(25);
    }

    public /* synthetic */ oj8(byte b, boolean z) {
        this.q = b;
    }

    public oj8(gt5 gt5Var, Map map) {
        this.q = (byte) 7;
        gt5Var.getClass();
        this.t = gt5Var;
        this.u = map;
    }
}
