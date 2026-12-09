package defpackage;

import android.app.Activity;
import android.os.Build;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class ch4 implements jd4 {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ e4a b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public ch4(et5 et5Var, e4a e4aVar, e4a e4aVar2, hc3 hc3Var) {
        this.c = et5Var;
        this.b = e4aVar;
        this.d = e4aVar2;
        this.e = hc3Var;
    }

    @Override // defpackage.jd4
    public final void a() {
        ick jakVar;
        byte b = this.a;
        e4a e4aVar = this.b;
        Object obj = this.c;
        Object obj2 = this.d;
        Object obj3 = this.e;
        switch (b) {
            case 0:
                if (((Boolean) e4aVar.getValue()).booleanValue()) {
                    sg4 sg4Var = (sg4) ((e4a) obj2).getValue();
                    if (sg4Var != null) {
                        i53.A((hc3) obj3, null, null, new bh4(sg4Var, null, (byte) 0), 3);
                    }
                    if (((Boolean) e4aVar.getValue()).booleanValue()) {
                        ((et5) obj).b();
                    }
                    e4aVar.setValue(Boolean.FALSE);
                }
                break;
            default:
                FrameLayout frameLayout = (FrameLayout) obj3;
                ViewGroup viewGroup = (ViewGroup) obj2;
                Activity activity = (Activity) obj;
                if (((Boolean) e4aVar.getValue()).booleanValue() && activity != null) {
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
                if (viewGroup != null && frameLayout != null && frameLayout.getParent() == viewGroup) {
                    viewGroup.removeView(frameLayout);
                    break;
                }
                break;
        }
    }

    public ch4(Activity activity, ViewGroup viewGroup, FrameLayout frameLayout, e4a e4aVar) {
        this.c = activity;
        this.d = viewGroup;
        this.e = frameLayout;
        this.b = e4aVar;
    }
}
