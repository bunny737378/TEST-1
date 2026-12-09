package defpackage;

import android.util.Log;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public abstract class fr5 {
    public static final er5 a = er5.a;

    public static er5 a(iq5 iq5Var) {
        while (iq5Var != null) {
            if (iq5Var.y()) {
                iq5Var.r();
            }
            iq5Var = iq5Var.M;
        }
        return a;
    }

    public static void b(ar5 ar5Var) {
        if (wq5.F(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(ar5Var.q.getClass().getName()), ar5Var);
        }
    }

    public static final void c(iq5 iq5Var, String str) {
        str.getClass();
        b(new ar5(iq5Var, "Attempting to reuse fragment " + iq5Var + " with previous ID " + str));
        a(iq5Var).getClass();
    }

    public static final void d(iq5 iq5Var, ViewGroup viewGroup) {
        b(new ar5(iq5Var, "Attempting to use <fragment> tag to add fragment " + iq5Var + " to container " + viewGroup));
        a(iq5Var).getClass();
    }
}
