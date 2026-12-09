package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class k80 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte q;
    public final /* synthetic */ Object t;

    public /* synthetic */ k80(Object obj, byte b) {
        this.q = b;
        this.t = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.q;
        Object obj = this.t;
        switch (b) {
            case 0:
                s80 s80Var = (s80) obj;
                if (!s80Var.getInternalPopup().b()) {
                    s80Var.x.o(s80Var.getTextDirection(), s80Var.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = s80Var.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case 1:
                p80 p80Var = (p80) obj;
                s80 s80Var2 = p80Var.X;
                if (s80Var2.isAttachedToWindow() && s80Var2.getGlobalVisibleRect(p80Var.V)) {
                    p80Var.s();
                    p80Var.g();
                } else {
                    p80Var.dismiss();
                }
                break;
            case 2:
                p02 p02Var = (p02) obj;
                ArrayList arrayList = p02Var.z;
                if (p02Var.b() && arrayList.size() > 0) {
                    int i = 0;
                    if (!((o02) arrayList.get(0)).a.P) {
                        View view = p02Var.G;
                        if (view != null && view.isShown()) {
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                ((o02) obj2).a.g();
                            }
                        } else {
                            p02Var.dismiss();
                        }
                    }
                    break;
                }
                break;
            default:
                r4g r4gVar = (r4g) obj;
                nk9 nk9Var = r4gVar.z;
                if (r4gVar.b() && !nk9Var.P) {
                    View view2 = r4gVar.E;
                    if (view2 != null && view2.isShown()) {
                        nk9Var.g();
                    } else {
                        r4gVar.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
