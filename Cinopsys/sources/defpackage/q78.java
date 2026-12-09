package defpackage;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes2.dex */
public final class q78 implements AccessibilityManager.TouchExplorationStateChangeListener {
    public final f4b q = tl8.B(Boolean.FALSE);

    @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
    public final void onTouchExplorationStateChanged(boolean z) {
        this.q.setValue(Boolean.valueOf(z));
    }
}
