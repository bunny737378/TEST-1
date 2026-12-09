package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class fa1 {
    public final byte a;
    public final float[] b;
    public final float c;

    /* JADX WARN: Multi-variable type inference failed */
    public fa1(int i, float[] fArr, float f) {
        this.a = i;
        this.b = fArr;
        this.c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fa1)) {
            return false;
        }
        fa1 fa1Var = (fa1) obj;
        return this.a == fa1Var.a && this.b.equals(fa1Var.b) && Float.compare(this.c, fa1Var.c) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.c) + ((Arrays.hashCode(this.b) + (Integer.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return bvc.k(tb2.s("Material(kind=", this.a, ", rgb=", Arrays.toString(this.b), ", gloss="), this.c, ")");
    }
}
