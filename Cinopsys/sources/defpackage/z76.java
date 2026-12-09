package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class z76 {
    public boolean a;
    public float b;
    public float c;
    public long d;
    public List e;
    public float f;
    public fv7 g;
    public s96 h;
    public dl6 i;

    public final void a(long j) {
        if (j != 16) {
            this.d = j;
        } else {
            ds.i("backgroundColor must be specified");
        }
    }

    public final void b(float f) {
        if (Float.isNaN(f)) {
            ds.i("blurRadius must be specified");
            return;
        }
        if (cf4.b(f, 0.0f) < 0) {
            f = 0.0f;
        }
        this.b = f;
    }

    public final void c(float f) {
        if (Float.isNaN(f)) {
            ds.i("noiseFactor must not be NaN");
        } else {
            this.c = zsk.t(f, 0.0f, 1.0f);
        }
    }
}
