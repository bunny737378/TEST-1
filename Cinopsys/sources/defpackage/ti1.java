package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class ti1 implements qt6 {
    public final Bitmap a;

    public ti1(Bitmap bitmap) {
        this.a = bitmap;
    }

    @Override // defpackage.qt6
    public final int a() {
        return this.a.getHeight();
    }

    @Override // defpackage.qt6
    public final int b() {
        return this.a.getWidth();
    }

    @Override // defpackage.qt6
    public final boolean c() {
        return true;
    }

    @Override // defpackage.qt6
    public final void d(Canvas canvas) {
        canvas.drawBitmap(this.a, 0.0f, 0.0f, (Paint) null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ti1) && e77.i(this.a, ((ti1) obj).a);
    }

    @Override // defpackage.qt6
    public final long getSize() {
        return p37.g(this.a);
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + 1231;
    }

    public final String toString() {
        return "BitmapImage(bitmap=" + this.a + ", shareable=true)";
    }
}
