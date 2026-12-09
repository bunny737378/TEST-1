package defpackage;

import androidx.appcompat.widget.ActionBarOverlayLayout;

/* JADX INFO: loaded from: classes2.dex */
public final class qc implements Runnable {
    public final /* synthetic */ byte q;
    public final /* synthetic */ ActionBarOverlayLayout t;

    public /* synthetic */ qc(ActionBarOverlayLayout actionBarOverlayLayout, byte b) {
        this.q = b;
        this.t = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.q;
        ActionBarOverlayLayout actionBarOverlayLayout = this.t;
        switch (b) {
            case 0:
                actionBarOverlayLayout.i();
                actionBarOverlayLayout.R = actionBarOverlayLayout.v.animate().translationY(0.0f).setListener(actionBarOverlayLayout.S);
                break;
            default:
                actionBarOverlayLayout.i();
                actionBarOverlayLayout.R = actionBarOverlayLayout.v.animate().translationY(-actionBarOverlayLayout.v.getHeight()).setListener(actionBarOverlayLayout.S);
                break;
        }
    }
}
