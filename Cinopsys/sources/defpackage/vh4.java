package defpackage;

import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
public final class vh4 implements qt6 {
    public final Drawable a;

    public vh4(Drawable drawable) {
        this.a = drawable;
    }

    @Override // defpackage.qt6
    public final int a() {
        return ewi.a(this.a);
    }

    @Override // defpackage.qt6
    public final int b() {
        return ewi.b(this.a);
    }

    @Override // defpackage.qt6
    public final boolean c() {
        return false;
    }

    @Override // defpackage.qt6
    public final void d(Canvas canvas) {
        this.a.draw(canvas);
    }

    public final Drawable e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vh4) && e77.i(this.a, ((vh4) obj).a);
    }

    @Override // defpackage.qt6
    public final long getSize() {
        Drawable drawable = this.a;
        long jB = (((long) ewi.b(drawable)) << 2) * ((long) ewi.a(drawable));
        if (jB < 0) {
            return 0L;
        }
        return jB;
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + 1237;
    }

    public final String toString() {
        return "DrawableImage(drawable=" + this.a + ", shareable=false)";
    }
}
