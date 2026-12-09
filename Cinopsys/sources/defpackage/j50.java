package defpackage;

import android.content.Context;
import android.view.PointerIcon;
import android.view.View;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j50 {
    public static final void a(View view, gmb gmbVar) {
        PointerIcon pointerIconC = c(view.getContext(), gmbVar);
        if (e77.i(view.getPointerIcon(), pointerIconC)) {
            return;
        }
        view.setPointerIcon(pointerIconC);
    }

    public static final boolean b(View view, pf4 pf4Var, c03 c03Var) {
        throw null;
    }

    public static final PointerIcon c(Context context, gmb gmbVar) {
        return gmbVar instanceof mw ? PointerIcon.getSystemIcon(context, ((mw) gmbVar).b) : PointerIcon.getSystemIcon(context, 1000);
    }
}
