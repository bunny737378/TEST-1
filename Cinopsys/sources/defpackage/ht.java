package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ht implements gt5 {
    public final /* synthetic */ byte q;
    public final /* synthetic */ pt t;

    public /* synthetic */ ht(pt ptVar, byte b) {
        this.q = b;
        this.t = ptVar;
    }

    @Override // defpackage.gt5
    public final Object j(Object obj) {
        byte b = this.q;
        pt ptVar = this.t;
        switch (b) {
            case 0:
                View view = ptVar.v;
                return Boolean.valueOf(view.getParent().requestSendAccessibilityEvent(view, (AccessibilityEvent) obj));
            default:
                gqd gqdVar = (gqd) obj;
                if (gqdVar.E()) {
                    v0b snapshotObserver = ptVar.v.getSnapshotObserver();
                    snapshotObserver.a.d(gqdVar, ptVar.d0, new e5(gqdVar, ptVar, (byte) 5));
                }
                return woi.a;
        }
    }
}
