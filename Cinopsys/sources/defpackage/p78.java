package defpackage;

import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityManager$AccessibilityServicesStateChangeListener;

/* JADX INFO: loaded from: classes2.dex */
public final class p78 implements AccessibilityManager$AccessibilityServicesStateChangeListener {
    public final f4b a;
    public final f4b b;

    public p78(r78 r78Var) {
        Boolean bool = Boolean.FALSE;
        this.a = tl8.B(bool);
        this.b = tl8.B(bool);
    }

    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        this.a.setValue(Boolean.valueOf(r78.b(accessibilityManager)));
        this.b.setValue(Boolean.valueOf(r78.d(accessibilityManager)));
    }
}
