package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* JADX INFO: loaded from: classes.dex */
public class am4 extends fm4 {
    @Override // defpackage.fm4
    public void b(jvg jvgVar, jvg jvgVar2, Window window, View view, boolean z, boolean z2) {
        ick jakVar;
        jvgVar.getClass();
        jvgVar2.getClass();
        window.getClass();
        view.getClass();
        v7h.p0(window, false);
        window.setStatusBarColor(z ? jvgVar.b : jvgVar.a);
        window.setNavigationBarColor(z2 ? jvgVar2.b : jvgVar2.a);
        vgl vglVar = new vgl(view);
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            jakVar = new lak(window, vglVar);
        } else if (i >= 30) {
            jakVar = new kak(window, vglVar);
        } else {
            jakVar = i >= 26 ? new jak(window, vglVar) : new iak(window, vglVar);
        }
        jakVar.w0(!z);
        jakVar.v0(!z2);
    }
}
