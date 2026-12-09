package defpackage;

import android.app.Activity;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class y17 implements at5 {
    public final /* synthetic */ Activity a;
    public final /* synthetic */ FrameLayout b;
    public final /* synthetic */ e4a c;
    public final /* synthetic */ e4a d;

    public y17(Activity activity, FrameLayout frameLayout, e4a e4aVar, e4a e4aVar2) {
        this.a = activity;
        this.b = frameLayout;
        this.c = e4aVar;
        this.d = e4aVar2;
    }

    @Override // defpackage.at5
    public final void a() {
        FrameLayout frameLayout;
        ick jakVar;
        Activity activity = this.a;
        if (activity == null || (frameLayout = this.b) == null) {
            return;
        }
        frameLayout.removeAllViews();
        frameLayout.setVisibility(8);
        this.c.setValue(null);
        this.d.setValue(Boolean.FALSE);
        activity.setRequestedOrientation(-1);
        Window window = activity.getWindow();
        vgl vglVar = new vgl(activity.getWindow().getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            jakVar = new lak(window, vglVar);
        } else if (i >= 30) {
            jakVar = new kak(window, vglVar);
        } else {
            jakVar = i >= 26 ? new jak(window, vglVar) : new iak(window, vglVar);
        }
        jakVar.y0();
    }

    @Override // defpackage.at5
    public final void b(View view, qie qieVar) {
        FrameLayout frameLayout;
        ick jakVar;
        Activity activity = this.a;
        if (activity == null || (frameLayout = this.b) == null) {
            return;
        }
        this.c.setValue(qieVar);
        this.d.setValue(Boolean.TRUE);
        frameLayout.removeAllViews();
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setVisibility(0);
        activity.setRequestedOrientation(11);
        v7h.p0(activity.getWindow(), false);
        Window window = activity.getWindow();
        vgl vglVar = new vgl(activity.getWindow().getDecorView());
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            jakVar = new lak(window, vglVar);
        } else if (i >= 30) {
            jakVar = new kak(window, vglVar);
        } else {
            jakVar = i >= 26 ? new jak(window, vglVar) : new iak(window, vglVar);
        }
        jakVar.x0();
        jakVar.c0();
    }
}
