package defpackage;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class u56 implements w56 {
    public final float a;

    public u56(float f) {
        this.a = f;
        if (cf4.b(f, 0.0f) > 0) {
            return;
        }
        m17.a("Provided min size should be larger than zero.");
    }

    @Override // defpackage.w56
    public final ArrayList a(w04 w04Var, int i, int i2) {
        return jn4.w(i, Math.max((i + i2) / (w04Var.N0(this.a) + i2), 1), i2);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof u56) {
            return cf4.c(this.a, ((u56) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }
}
