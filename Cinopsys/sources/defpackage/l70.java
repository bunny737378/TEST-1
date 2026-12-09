package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class l70 extends xuh {
    public final /* synthetic */ byte i;
    public final /* synthetic */ Object j;

    public /* synthetic */ l70(Object obj, byte b) {
        this.i = b;
        this.j = obj;
    }

    @Override // defpackage.xuh, defpackage.h0j
    public final void b() {
        byte b = this.i;
        Object obj = this.j;
        switch (b) {
            case 0:
                ((t70) ((m70) obj).t).M.setVisibility(0);
                break;
            case 1:
                t70 t70Var = (t70) obj;
                t70Var.M.setVisibility(0);
                if (t70Var.M.getParent() instanceof View) {
                    View view = (View) t70Var.M.getParent();
                    WeakHashMap weakHashMap = dzi.a;
                    view.requestApplyInsets();
                }
                break;
        }
    }

    @Override // defpackage.h0j
    public final void c() {
        byte b = this.i;
        Object obj = this.j;
        switch (b) {
            case 0:
                t70 t70Var = (t70) ((m70) obj).t;
                t70Var.M.setAlpha(1.0f);
                t70Var.P.d(null);
                t70Var.P = null;
                break;
            case 1:
                t70 t70Var2 = (t70) obj;
                t70Var2.M.setAlpha(1.0f);
                t70Var2.P.d(null);
                t70Var2.P = null;
                break;
            default:
                t70 t70Var3 = (t70) ((j27) obj).u;
                t70Var3.M.setVisibility(8);
                PopupWindow popupWindow = t70Var3.N;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (t70Var3.M.getParent() instanceof View) {
                    View view = (View) t70Var3.M.getParent();
                    WeakHashMap weakHashMap = dzi.a;
                    view.requestApplyInsets();
                }
                t70Var3.M.e();
                t70Var3.P.d(null);
                t70Var3.P = null;
                ViewGroup viewGroup = t70Var3.R;
                WeakHashMap weakHashMap2 = dzi.a;
                viewGroup.requestApplyInsets();
                break;
        }
    }
}
