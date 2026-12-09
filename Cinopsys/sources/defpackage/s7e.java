package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class s7e {
    public final float a;
    public final List b;

    public s7e(float f, List list) {
        this.a = f;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s7e)) {
            return false;
        }
        s7e s7eVar = (s7e) obj;
        return Float.compare(this.a, s7eVar.a) == 0 && this.b.equals(s7eVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "SemanticBlurKernel(centerWeight=" + this.a + ", taps=" + this.b + ")";
    }
}
