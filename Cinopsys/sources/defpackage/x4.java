package defpackage;

import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import android.os.ext.SdkExtensions;
import android.provider.MediaStore;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.InputMethodManager;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.Toolbar;
import com.google.android.gms.auth.api.signin.SignInAccount;

/* JADX INFO: loaded from: classes2.dex */
public abstract class x4 {
    public static OnBackInvokedDispatcher a(Toolbar toolbar) {
        return toolbar.findOnBackInvokedDispatcher();
    }

    public static int b() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 33 || (i >= 30 && SdkExtensions.getExtensionVersion(30) >= 2)) {
            return MediaStore.getPickImagesMaxLimit();
        }
        return Integer.MAX_VALUE;
    }

    public static Object c(Intent intent) {
        return intent.getParcelableExtra("signInAccount", SignInAccount.class);
    }

    public static String d(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.getUniqueId();
    }

    public static boolean e(PowerManager powerManager) {
        return powerManager.isLowPowerStandbyEnabled() || powerManager.isDeviceLightIdleMode();
    }

    public static boolean f(dk4 dk4Var) {
        return dk4Var.isSelectedChildViewEnabled();
    }

    public static boolean g(AccessibilityNodeInfo accessibilityNodeInfo) {
        return accessibilityNodeInfo.isTextSelectable();
    }

    public static final void h(nnb nnbVar, c6a c6aVar, nw nwVar) {
        OnBackInvokedDispatcher onBackInvokedDispatcherFindOnBackInvokedDispatcher = nnbVar.findOnBackInvokedDispatcher();
        if (onBackInvokedDispatcherFindOnBackInvokedDispatcher == null) {
            return;
        }
        zna znaVar = new zna(onBackInvokedDispatcherFindOnBackInvokedDispatcher, 1000000);
        c6aVar.b(znaVar);
        nwVar.j(znaVar);
    }

    public static final void i(CursorAnchorInfo.Builder builder, b1d b1dVar) {
        builder.setEditorBoundsInfo(wh3.b().setEditorBounds(n7b.e0(b1dVar)).setHandwritingBounds(n7b.e0(b1dVar)).build());
    }

    public static final void j(CursorAnchorInfo.Builder builder, b1d b1dVar) {
        builder.setEditorBoundsInfo(wh3.b().setEditorBounds(n7b.e0(b1dVar)).setHandwritingBounds(n7b.e0(b1dVar)).build());
    }

    public static void k(dk4 dk4Var, boolean z) {
        dk4Var.setSelectedChildViewEnabled(z);
    }

    public static void l(InputMethodManager inputMethodManager, View view) {
        inputMethodManager.startStylusHandwriting(view);
    }

    public static void m(Object obj, n70 n70Var) {
        ((OnBackInvokedDispatcher) obj).registerOnBackInvokedCallback(1000000, n70Var);
    }

    public static void n(Object obj, n70 n70Var) {
        ((OnBackInvokedDispatcher) obj).unregisterOnBackInvokedCallback(n70Var);
    }
}
