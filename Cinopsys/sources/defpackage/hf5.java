package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: loaded from: classes2.dex */
public final class hf5 {
    public final int a;
    public final boolean b;
    public final boolean c;
    public final float d;

    public hf5(int i, boolean z, float f, int i2) {
        boolean z2 = (i2 & 2) != 0;
        z = (i2 & 4) != 0 ? false : z;
        f = (i2 & 8) != 0 ? 1.0f : f;
        this.a = i;
        this.b = z2;
        this.c = z;
        this.d = f;
    }

    public final int a(int i) {
        float f = this.d;
        return f > 1.0f ? ul8.R(i * f) : Math.min(i, Math.max(ModuleDescriptor.MODULE_VERSION, ul8.R(i * f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hf5)) {
            return false;
        }
        hf5 hf5Var = (hf5) obj;
        return this.a == hf5Var.a && this.b == hf5Var.b && this.c == hf5Var.c && Float.compare(this.d, hf5Var.d) == 0;
    }

    public final int hashCode() {
        return ((Float.hashCode(this.d) + tb2.d(tb2.d(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c)) * 31) + 72;
    }

    public final String toString() {
        return "Fit(lines=" + this.a + ", link=" + this.b + ", compact=" + this.c + ", poster=" + this.d + ", gap=72)";
    }
}
