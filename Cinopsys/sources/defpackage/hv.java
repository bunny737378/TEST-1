package defpackage;

import android.graphics.Bitmap;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class hv implements rt6 {
    public final Bitmap a;

    public hv(Bitmap bitmap) {
        this.a = bitmap;
    }

    public final int b() {
        Bitmap.Config config = this.a.getConfig();
        config.getClass();
        return p37.v(config);
    }

    public final void c(int[] iArr, int i, int i2, int i3, int i4, int i5) {
        Bitmap bitmapB = p37.b(this);
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 26 && bitmapB.getConfig() == Bitmap.Config.HARDWARE) {
            bitmapB = bitmapB.copy(Bitmap.Config.ARGB_8888, false);
            z = true;
        }
        Bitmap bitmap = bitmapB;
        bitmap.getPixels(iArr, 0, i5, i, i2, i3, i4);
        if (z) {
            bitmap.recycle();
        }
    }
}
