package defpackage;

import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes2.dex */
public final class y04 implements x04, xak {
    public static final y04 q = new y04();
    public static final y04 t = new y04();

    @Override // defpackage.xak
    public final tak b(Context context, x04 x04Var) {
        WindowManager windowManager = context.isUiContext() ? (WindowManager) context.getSystemService(WindowManager.class) : (WindowManager) context.getApplicationContext().getSystemService(WindowManager.class);
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return new tak(bounds, windowManager.getCurrentWindowMetrics().getDensity());
    }

    @Override // defpackage.x04
    public final float e(Context context) {
        return ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getDensity();
    }
}
