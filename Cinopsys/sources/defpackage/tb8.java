package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import com.cinopsys.movieshows.R;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tb8 {
    public static final zk4 a = new zk4(new n08((byte) 22), (byte) 0);

    public static ioa a(uu5 uu5Var) {
        ioa ioaVar = (ioa) uu5Var.k(a);
        Object obj = null;
        if (ioaVar == null) {
            uu5Var.i0(1208426157);
            View view = (View) uu5Var.k(st.f);
            view.getClass();
            while (true) {
                if (view == null) {
                    ioaVar = null;
                    break;
                }
                Object tag = view.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                ioa ioaVar2 = tag instanceof ioa ? (ioa) tag : null;
                if (ioaVar2 != null) {
                    ioaVar = ioaVar2;
                    break;
                }
                Object objC = e77.C(view);
                view = objC instanceof View ? (View) objC : null;
            }
        } else {
            uu5Var.i0(1208423708);
        }
        uu5Var.r(false);
        if (ioaVar != null) {
            uu5Var.i0(1208423789);
            uu5Var.r(false);
            return ioaVar;
        }
        uu5Var.i0(1208428160);
        for (Context baseContext = (Context) uu5Var.k(st.b); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof ioa) {
                obj = baseContext;
                break;
            }
        }
        ioa ioaVar3 = (ioa) obj;
        uu5Var.r(false);
        return ioaVar3;
    }
}
