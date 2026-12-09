package defpackage;

import android.graphics.PathMeasure;

/* JADX INFO: loaded from: classes2.dex */
public final class gw {
    public final PathMeasure a;

    public gw(PathMeasure pathMeasure) {
        this.a = pathMeasure;
    }

    public final float a() {
        return this.a.getLength();
    }

    public final void b(float f, float f2, ew ewVar) {
        if (ewVar == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        this.a.getSegment(f, f2, ewVar.a, true);
    }

    public final void c(ew ewVar) {
        this.a.setPath(ewVar.a, false);
    }
}
