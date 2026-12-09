package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dz implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hzi t;
    public final /* synthetic */ ci7 u;

    public /* synthetic */ dz(hzi hziVar, ci7 ci7Var, byte b) {
        this.q = b;
        this.t = hziVar;
        this.u = ci7Var;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        WindowInsets windowInsetsB;
        byte b = this.q;
        woi woiVar = woi.a;
        ci7 ci7Var = this.u;
        hzi hziVar = this.t;
        switch (b) {
            case 0:
                d77.h(hziVar, ci7Var);
                ((gt) hziVar.u).a0 = true;
                int[] iArr = hziVar.F;
                int i = iArr[0];
                int i2 = iArr[1];
                View view = hziVar.t;
                view.getLocationOnScreen(iArr);
                long j = hziVar.G;
                long jA = ((dh7) obj).a();
                hziVar.G = jA;
                hak hakVar = hziVar.H;
                if (hakVar != null && ((i != iArr[0] || i2 != iArr[1] || !a57.b(j, jA)) && (windowInsetsB = hziVar.l(hakVar).b()) != null)) {
                    view.dispatchApplyWindowInsets(windowInsetsB);
                }
                break;
            case 1:
                View view2 = hziVar.t;
                t0b t0bVar = (t0b) obj;
                gt gtVar = t0bVar instanceof gt ? (gt) t0bVar : null;
                if (gtVar != null) {
                    pz androidViewsHandler$androidx_compose_ui_ui = gtVar.getAndroidViewsHandler$androidx_compose_ui_ui();
                    androidViewsHandler$androidx_compose_ui_ui.getClass();
                    androidViewsHandler$androidx_compose_ui_ui.getHolderToLayoutNode().put(hziVar, ci7Var);
                    androidViewsHandler$androidx_compose_ui_ui.addView(hziVar);
                    androidViewsHandler$androidx_compose_ui_ui.getLayoutNodeToHolder().put(ci7Var, hziVar);
                    hziVar.setImportantForAccessibility(1);
                    dzi.h(hziVar, new zs(gtVar, ci7Var, gtVar, androidViewsHandler$androidx_compose_ui_ui));
                }
                if (view2.getParent() != hziVar) {
                    hziVar.addView(view2);
                }
                break;
            default:
                d77.h(hziVar, ci7Var);
                break;
        }
        return woiVar;
    }
}
