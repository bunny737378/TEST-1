package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class nk9 extends k58 implements yj9 {
    public static final Method U;
    public vjk T;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                U = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // defpackage.k58
    public final dk4 a(Context context, boolean z) {
        mk9 mk9Var = new mk9(context, z);
        mk9Var.setHoverListener(this);
        return mk9Var;
    }

    @Override // defpackage.yj9
    public final void d(uj9 uj9Var, zj9 zj9Var) {
        vjk vjkVar = this.T;
        if (vjkVar != null) {
            vjkVar.d(uj9Var, zj9Var);
        }
    }

    @Override // defpackage.yj9
    public final void l(uj9 uj9Var, zj9 zj9Var) {
        vjk vjkVar = this.T;
        if (vjkVar != null) {
            vjkVar.l(uj9Var, zj9Var);
        }
    }
}
