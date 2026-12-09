package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class t9d {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, cs7 cs7Var) {
        cs7Var.getClass();
        if (activity instanceof ns7) {
            ss7 ss7VarH = ((ns7) activity).h();
            if (ss7VarH instanceof ss7) {
                ss7VarH.d(cs7Var);
            }
        }
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            v9d.a.Companion.getClass();
            u9d.a(activity);
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new v9d(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
