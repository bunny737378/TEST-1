package defpackage;

import android.accessibilityservice.AccessibilityServiceInfo;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class r78 implements AccessibilityManager.AccessibilityStateChangeListener, d5g {
    public final boolean q;
    public final boolean t;
    public final f4b u = tl8.B(Boolean.FALSE);
    public final q78 v;
    public final p78 w;

    public r78(boolean z, boolean z2, boolean z3) {
        this.q = z2;
        this.t = z3;
        p78 p78Var = null;
        this.v = z ? new q78() : null;
        if ((z2 || z3) && Build.VERSION.SDK_INT >= 33) {
            p78Var = new p78(this);
        }
        this.w = p78Var;
    }

    public static boolean b(AccessibilityManager accessibilityManager) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16);
        int size = enabledAccessibilityServiceList.size();
        for (int i = 0; i < size; i++) {
            String settingsActivityName = enabledAccessibilityServiceList.get(i).getSettingsActivityName();
            if (settingsActivityName != null && xcg.K0(settingsActivityName, "SwitchAccess", true)) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(AccessibilityManager accessibilityManager) {
        List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(16);
        int size = enabledAccessibilityServiceList.size();
        for (int i = 0; i < size; i++) {
            String settingsActivityName = enabledAccessibilityServiceList.get(i).getSettingsActivityName();
            if (settingsActivityName != null && xcg.K0(settingsActivityName, "VoiceAccess", true)) {
                return true;
            }
        }
        return false;
    }

    public final void e(AccessibilityManager accessibilityManager) {
        p78 p78Var;
        this.u.setValue(Boolean.valueOf(accessibilityManager.isEnabled()));
        accessibilityManager.addAccessibilityStateChangeListener(this);
        q78 q78Var = this.v;
        if (q78Var != null) {
            q78Var.q.setValue(Boolean.valueOf(accessibilityManager.isTouchExplorationEnabled()));
            accessibilityManager.addTouchExplorationStateChangeListener(q78Var);
        }
        if (Build.VERSION.SDK_INT < 33 || (p78Var = this.w) == null) {
            return;
        }
        p78Var.a.setValue(Boolean.valueOf(b(accessibilityManager)));
        p78Var.b.setValue(Boolean.valueOf(d(accessibilityManager)));
        accessibilityManager.addAccessibilityServicesStateChangeListener(p78Var);
    }

    public final void f(AccessibilityManager accessibilityManager) {
        p78 p78Var;
        accessibilityManager.removeAccessibilityStateChangeListener(this);
        q78 q78Var = this.v;
        if (q78Var != null) {
            accessibilityManager.removeTouchExplorationStateChangeListener(q78Var);
        }
        if (Build.VERSION.SDK_INT < 33 || (p78Var = this.w) == null) {
            return;
        }
        accessibilityManager.removeAccessibilityServicesStateChangeListener(p78Var);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004b  */
    @Override // defpackage.d5g
    public final Object getValue() {
        boolean z;
        if (((Boolean) this.u.getValue()).booleanValue()) {
            z = true;
            q78 q78Var = this.v;
            if (q78Var == null || !((Boolean) q78Var.q.getValue()).booleanValue()) {
                boolean z2 = this.q;
                p78 p78Var = this.w;
                if ((!z2 || p78Var == null || !((Boolean) p78Var.a.getValue()).booleanValue()) && (!this.t || p78Var == null || !((Boolean) p78Var.b.getValue()).booleanValue())) {
                    z = false;
                }
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
    public final void onAccessibilityStateChanged(boolean z) {
        this.u.setValue(Boolean.valueOf(z));
    }
}
