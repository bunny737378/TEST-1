package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;

/* JADX INFO: loaded from: classes.dex */
public final class ajb {
    public final Context a;
    public AutofillManager b;

    public ajb(Context context) {
        this.a = context;
    }

    public final void a() {
        b().commit();
    }

    public final AutofillManager b() {
        AutofillManager autofillManager = this.b;
        if (autofillManager != null) {
            return autofillManager;
        }
        AutofillManager autofillManagerG = vm4.g(this.a.getSystemService(vm4.j()));
        if (autofillManagerG != null) {
            this.b = autofillManagerG;
            return autofillManagerG;
        }
        ds.r("Could not locate AutofillManager from context");
        return null;
    }

    public final void c(gt gtVar, int i, AutofillValue autofillValue) {
        b().notifyValueChanged(gtVar, i, autofillValue);
    }

    public final void d(gt gtVar, int i, Rect rect) {
        b().notifyViewEntered(gtVar, i, rect);
    }

    public final void e(gt gtVar, int i) {
        b().notifyViewExited(gtVar, i);
    }

    public final void f(View view, int i, boolean z) {
        if (Build.VERSION.SDK_INT >= 27) {
            rr0.a(view, b(), i, z);
        }
    }

    public final void g(gt gtVar, int i, Rect rect) {
        b().requestAutofill(gtVar, i, rect);
    }
}
