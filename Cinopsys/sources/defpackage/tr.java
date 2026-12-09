package defpackage;

import android.view.accessibility.AccessibilityManager;

/* JADX INFO: loaded from: classes2.dex */
public abstract class tr {
    public static final int a(AccessibilityManager accessibilityManager, int i, int i2) {
        return accessibilityManager.getRecommendedTimeoutMillis(i, i2);
    }
}
