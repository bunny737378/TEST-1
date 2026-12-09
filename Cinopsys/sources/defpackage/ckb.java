package defpackage;

import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes2.dex */
public abstract class ckb {
    public static final zk4 a = new zk4(new ngb((byte) 9), (byte) 1);
    public static final kz2 b = new kz2((byte) 14);

    public static final void a(nzg nzgVar, Context context, boolean z, CharSequence charSequence, h5h h5hVar, tjb tjbVar, gt5 gt5Var) {
        if (Build.VERSION.SDK_INT >= 28 && charSequence != null && h5hVar != null && tjbVar != null && (tjbVar instanceof bkb)) {
            ((bkb) tjbVar).a(nzgVar, charSequence, h5hVar.a, gt5Var);
            q7b.y(nzgVar, context, z, charSequence, h5hVar.a);
            return;
        }
        gt5Var.j(nzgVar);
        if (charSequence == null || h5hVar == null) {
            return;
        }
        q7b.y(nzgVar, context, z, charSequence, h5hVar.a);
    }

    public static final tjb b(pd8 pd8Var, uu5 uu5Var) {
        uu5Var.i0(430530635);
        if (Build.VERSION.SDK_INT < 28) {
            uu5Var.r(false);
            return null;
        }
        Context context = (Context) uu5Var.k(st.b);
        yb3 yb3Var = (yb3) uu5Var.k(a);
        boolean zG = uu5Var.g(yb3Var) | uu5Var.g(context) | uu5Var.g(pd8Var);
        Object objT = uu5Var.T();
        if (zG || objT == a13.a) {
            b.getClass();
            objT = new bkb(yb3Var, context, w6e.q, pd8Var);
            uu5Var.t0(objT);
        }
        tjb tjbVar = (tjb) objT;
        uu5Var.r(false);
        return tjbVar;
    }
}
