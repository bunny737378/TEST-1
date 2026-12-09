package defpackage;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class em4 extends dm4 {
    @Override // defpackage.cm4, defpackage.am4, defpackage.fm4
    public void b(jvg jvgVar, jvg jvgVar2, Window window, View view, boolean z, boolean z2) {
        ick jakVar;
        jvgVar.getClass();
        jvgVar2.getClass();
        window.getClass();
        view.getClass();
        v7h.p0(window, false);
        window.setStatusBarColor(0);
        window.setNavigationBarColor(0);
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            int i = 0;
            while (true) {
                if (!(i < viewGroup.getChildCount())) {
                    break;
                }
                int i2 = i + 1;
                View childAt = viewGroup.getChildAt(i);
                if (childAt == null) {
                    throw new IndexOutOfBoundsException();
                }
                Object tag = childAt.getTag();
                if (tag instanceof List) {
                    List list = (List) tag;
                    if (list.size() == 4 && (list.get(0) instanceof xm2)) {
                        Iterator it = ((Iterable) tag).iterator();
                        while (it.hasNext()) {
                            it.next();
                        }
                        break;
                    }
                }
                i = i2;
            }
        }
        window.setNavigationBarContrastEnforced(true);
        vgl vglVar = new vgl(view);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 35) {
            jakVar = new lak(window, vglVar);
        } else if (i3 >= 30) {
            jakVar = new kak(window, vglVar);
        } else {
            jakVar = i3 >= 26 ? new jak(window, vglVar) : new iak(window, vglVar);
        }
        jakVar.w0(!z);
        jakVar.v0(!z2);
    }
}
