package defpackage;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ez implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ hzi t;

    public /* synthetic */ ez(hzi hziVar, byte b) {
        this.q = b;
        this.t = hziVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        gt gtVar;
        pz pzVar;
        byte b = this.q;
        woi woiVar = woi.a;
        boolean zDispatchTouchEvent = false;
        hzi hziVar = this.t;
        switch (b) {
            case 0:
                hziVar.I = (gt5) obj;
                return woiVar;
            case 1:
                t0b t0bVar = (t0b) obj;
                gtVar = t0bVar instanceof gt ? (gt) t0bVar : null;
                if (gtVar != null && (pzVar = gtVar.k0) != null) {
                    pzVar.removeViewInLayout(hziVar);
                    bki.g(pzVar.getLayoutNodeToHolder()).remove(pzVar.getHolderToLayoutNode().remove(hziVar));
                    hziVar.setImportantForAccessibility(0);
                }
                hziVar.removeAllViewsInLayout();
                return woiVar;
            default:
                MotionEvent motionEvent = (MotionEvent) obj;
                switch (motionEvent.getActionMasked()) {
                    case 0:
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 6:
                        zDispatchTouchEvent = hziVar.dispatchTouchEvent(motionEvent);
                        break;
                    case 7:
                    case 9:
                    case 10:
                        gt gtVar2 = hziVar.getLayoutNode().G;
                        gtVar = gtVar2 != null ? gtVar2 : null;
                        if (gtVar == null || !gtVar.Q.t()) {
                            zDispatchTouchEvent = hziVar.dispatchGenericMotionEvent(motionEvent);
                        }
                        break;
                    case 8:
                    default:
                        zDispatchTouchEvent = hziVar.dispatchGenericMotionEvent(motionEvent);
                        break;
                }
                return Boolean.valueOf(zDispatchTouchEvent);
        }
    }
}
