package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.animation.Interpolator;
import com.cinopsys.movieshows.R;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class h9k implements View.OnApplyWindowInsetsListener {
    public final p42 a;
    public hak b;

    public h9k(View view, p42 p42Var) {
        hak hakVarB;
        this.a = p42Var;
        WeakHashMap weakHashMap = dzi.a;
        hak hakVarA = xyi.a(view);
        if (hakVarA != null) {
            int i = Build.VERSION.SDK_INT;
            hakVarB = (i >= 36 ? new u9k(hakVarA) : i >= 35 ? new t9k(hakVarA) : i >= 34 ? new s9k(hakVarA) : i >= 31 ? new r9k(hakVarA) : i >= 30 ? new q9k(hakVarA) : i >= 29 ? new p9k(hakVarA) : new o9k(hakVarA)).b();
        } else {
            hakVarB = null;
        }
        this.b = hakVarB;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        Interpolator interpolator;
        if (!view.isLaidOut()) {
            this.b = hak.c(windowInsets, view);
            return view.getTag(R.id.tag_on_apply_window_listener) != null ? windowInsets : view.onApplyWindowInsets(windowInsets);
        }
        hak hakVarC = hak.c(windowInsets, view);
        eak eakVar = hakVarC.a;
        hak hakVarA = this.b;
        if (hakVarA == null) {
            WeakHashMap weakHashMap = dzi.a;
            hakVarA = xyi.a(view);
            this.b = hakVarA;
        }
        if (hakVarA == null) {
            this.b = hakVarC;
            if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        } else {
            p42 p42VarI = i9k.i(view);
            if (p42VarI == null || !Objects.equals((hak) p42VarI.t, hakVarC)) {
                int[] iArr = new int[1];
                int[] iArr2 = new int[1];
                hak hakVar = this.b;
                int i = 1;
                while (i <= 512) {
                    u27 u27VarI = eakVar.i(i);
                    u27 u27VarI2 = hakVar.a.i(i);
                    int i2 = u27VarI.a;
                    int i3 = u27VarI.d;
                    int i4 = u27VarI.c;
                    int i5 = u27VarI.b;
                    int i6 = u27VarI2.a;
                    int i7 = u27VarI2.d;
                    int[] iArr3 = iArr;
                    int i8 = u27VarI2.c;
                    int i9 = u27VarI2.b;
                    boolean z = i2 > i6 || i5 > i9 || i4 > i8 || i3 > i7;
                    if (z != (i2 < i6 || i5 < i9 || i4 < i8 || i3 < i7)) {
                        if (z) {
                            iArr3[0] = iArr3[0] | i;
                        } else {
                            iArr2[0] = iArr2[0] | i;
                        }
                    }
                    i <<= 1;
                    iArr = iArr3;
                    iArr2 = iArr2;
                }
                int i10 = iArr[0];
                int i11 = iArr2[0];
                int i12 = i10 | i11;
                if (i12 == 0) {
                    this.b = hakVarC;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                } else {
                    hak hakVar2 = this.b;
                    if ((i10 & 8) != 0) {
                        interpolator = i9k.e;
                    } else if ((i11 & 8) != 0) {
                        interpolator = i9k.f;
                    } else if ((i10 & 519) != 0) {
                        interpolator = i9k.g;
                    } else {
                        interpolator = (i11 & 519) != 0 ? i9k.h : null;
                    }
                    n9k n9kVar = new n9k(i12, interpolator, (i12 & 8) != 0 ? 160L : 250L);
                    n9kVar.a.d(0.0f);
                    ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(n9kVar.a.a());
                    u27 u27VarI3 = eakVar.i(i12);
                    u27 u27VarI4 = hakVar2.a.i(i12);
                    int iMin = Math.min(u27VarI3.a, u27VarI4.a);
                    int i13 = u27VarI3.b;
                    int i14 = u27VarI4.b;
                    int iMin2 = Math.min(i13, i14);
                    int i15 = u27VarI3.c;
                    int i16 = u27VarI4.c;
                    int iMin3 = Math.min(i15, i16);
                    int i17 = u27VarI3.d;
                    int i18 = u27VarI4.d;
                    j27 j27Var = new j27((Object) u27.b(iMin, iMin2, iMin3, Math.min(i17, i18)), (Object) u27.b(Math.max(u27VarI3.a, u27VarI4.a), Math.max(i13, i14), Math.max(i15, i16), Math.max(i17, i18)), (byte) 29);
                    i9k.f(view, n9kVar, hakVarC, false);
                    duration.addUpdateListener(new f9k(n9kVar, hakVarC, hakVar2, i12, view));
                    duration.addListener(new g9k(n9kVar, view));
                    n02 n02Var = new n02(view, n9kVar, j27Var, duration, false, (byte) 1);
                    if (view != null) {
                        kpa kpaVar = new kpa(view, n02Var);
                        view.getViewTreeObserver().addOnPreDrawListener(kpaVar);
                        view.addOnAttachStateChangeListener(kpaVar);
                    } else {
                        vbd.s("view == null");
                    }
                    this.b = hakVarC;
                    if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                        return view.onApplyWindowInsets(windowInsets);
                    }
                }
            } else if (view.getTag(R.id.tag_on_apply_window_listener) == null) {
                return view.onApplyWindowInsets(windowInsets);
            }
        }
        return windowInsets;
    }
}
