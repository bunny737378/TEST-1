package defpackage;

import android.graphics.Bitmap;
import android.view.PixelCopy;

/* JADX INFO: loaded from: classes2.dex */
public final class vh8 implements PixelCopy.OnPixelCopyFinishedListener {
    public final /* synthetic */ fy1 a;
    public final /* synthetic */ Bitmap b;

    public vh8(fy1 fy1Var, Bitmap bitmap) {
        this.a = fy1Var;
        this.b = bitmap;
    }

    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
    public final void onPixelCopyFinished(int i) {
        this.a.f(i == 0 ? this.b : null);
    }
}
