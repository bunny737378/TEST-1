package defpackage;

import android.app.RemoteAction;
import android.view.WindowInsetsAnimation;
import android.view.autofill.AutofillManager;
import android.view.textclassifier.TextClassifier;
import android.window.SplashScreenView;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vm4 implements nre, ml4, a1j {
    public final /* synthetic */ byte q;

    public /* synthetic */ vm4(byte b) {
        this.q = b;
    }

    public static /* bridge */ /* synthetic */ RemoteAction e(Object obj) {
        return (RemoteAction) obj;
    }

    public static /* bridge */ /* synthetic */ WindowInsetsAnimation f(Object obj) {
        return (WindowInsetsAnimation) obj;
    }

    public static /* bridge */ /* synthetic */ AutofillManager g(Object obj) {
        return (AutofillManager) obj;
    }

    public static /* bridge */ /* synthetic */ TextClassifier h(Object obj) {
        return (TextClassifier) obj;
    }

    public static /* bridge */ /* synthetic */ SplashScreenView i(Object obj) {
        return (SplashScreenView) obj;
    }

    public static /* bridge */ /* synthetic */ Class j() {
        return AutofillManager.class;
    }

    public static /* synthetic */ void k(Object obj, Object obj2) {
        throw new sfg("Fragment " + obj + obj2);
    }

    public static /* synthetic */ void l(String str) throws c2l {
        throw new c2l(str);
    }

    public static /* synthetic */ void m(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3).toString());
    }

    public static /* synthetic */ void n(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static /* bridge */ /* synthetic */ boolean o(Object obj) {
        return obj instanceof SplashScreenView;
    }

    public static /* synthetic */ void p(Object obj, Object obj2) {
        throw new NullPointerException("Response from " + obj + ((Object) " ") + obj2 + ((Object) " was null but response body type was declared as non-null"));
    }

    @Override // defpackage.nre
    public final boolean a() {
        return false;
    }

    @Override // defpackage.ml4
    public final float b(float f) {
        float f2 = 1.0f - f;
        return 1.0f - ((f2 * f2) * f2);
    }

    public final y6e c(xfl xflVar) {
        x6e x6eVarL0;
        x6e x6eVar;
        x6e x6eVar2;
        byte b = this.q;
        boolean z = true;
        hh3 hh3Var = hh3.q;
        switch (b) {
            case 12:
                lj1 lj1Var = (lj1) xflVar.d;
                return new y6e(lj1Var.a(lj1Var.b), lj1Var.a(lj1Var.c), xflVar.g() == hh3Var);
            case jaa.PERF_SESSIONS_FIELD_NUMBER /* 13 */:
                lj1 lj1Var2 = (lj1) xflVar.d;
                return z6e.P(new y6e(lj1Var2.a(lj1Var2.b), lj1Var2.a(lj1Var2.c), xflVar.g() == hh3Var), xflVar);
            case 14:
                return z6e.K(xflVar, bgd.v);
            case 15:
                return z6e.K(xflVar, bgd.u);
            default:
                y6e y6eVar = (y6e) xflVar.c;
                lj1 lj1Var3 = (lj1) xflVar.d;
                if (y6eVar == null) {
                    return z6e.K(xflVar, bgd.v);
                }
                x6e x6eVar3 = y6eVar.b;
                x6e x6eVar4 = y6eVar.a;
                if (xflVar.b) {
                    x6eVarL0 = z6e.l0(xflVar, lj1Var3, x6eVar4);
                    x6eVar2 = x6eVar3;
                    x6eVar3 = x6eVar4;
                    x6eVar = x6eVarL0;
                } else {
                    x6eVarL0 = z6e.l0(xflVar, lj1Var3, x6eVar3);
                    x6eVar = x6eVar4;
                    x6eVar2 = x6eVarL0;
                }
                if (e77.i(x6eVarL0, x6eVar3)) {
                    return y6eVar;
                }
                if (xflVar.g() != hh3Var && (xflVar.g() != hh3.u || x6eVar.b <= x6eVar2.b)) {
                    z = false;
                }
                return z6e.P(new y6e(x6eVar, x6eVar2, z), xflVar);
        }
    }

    @Override // defpackage.a1j
    public final int d(float f, float f2, float f3) {
        switch (this.q) {
            case 20:
                return shg.a(f, f2, f3, true, false);
            default:
                return shg.a(f, f2, f3, true, true);
        }
    }
}
