package defpackage;

import android.graphics.drawable.Drawable;
import android.os.Handler;

/* JADX INFO: loaded from: classes2.dex */
public final class wh4 implements Drawable.Callback {
    public final /* synthetic */ xh4 q;

    public wh4(xh4 xh4Var) {
        this.q = xh4Var;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        drawable.getClass();
        xh4 xh4Var = this.q;
        f4b f4bVar = xh4Var.y;
        f4bVar.setValue(Integer.valueOf(((Number) f4bVar.getValue()).intValue() + 1));
        xh4Var.z.setValue(new ysf(yh4.a(xh4Var.x)));
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        drawable.getClass();
        runnable.getClass();
        ((Handler) yh4.a.getValue()).postAtTime(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        drawable.getClass();
        runnable.getClass();
        ((Handler) yh4.a.getValue()).removeCallbacks(runnable);
    }
}
