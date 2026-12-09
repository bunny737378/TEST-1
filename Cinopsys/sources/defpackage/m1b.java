package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class m1b {
    public final float a;
    public final List b;

    public m1b(int i, float f) {
        this((i & 1) != 0 ? 0.0f : f, mp4.q);
    }

    public final m1b a(m1b m1bVar) {
        return new m1b(this.a + m1bVar.a, ql2.f1(this.b, m1bVar.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1b)) {
            return false;
        }
        m1b m1bVar = (m1b) obj;
        return cf4.c(this.a, m1bVar.a) && e77.i(this.b, m1bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "PaddingDimension(dp=" + ((Object) cf4.d(this.a)) + ", resourceIds=" + this.b + ')';
    }

    public m1b(float f, List list) {
        this.a = f;
        this.b = list;
    }
}
