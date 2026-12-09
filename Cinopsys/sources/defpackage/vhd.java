package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class vhd {
    public final int a;
    public final float[] b;

    public vhd(int i, float[] fArr) {
        this.a = i;
        this.b = fArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vhd)) {
            return false;
        }
        vhd vhdVar = (vhd) obj;
        return this.a == vhdVar.a && this.b.equals(vhdVar.b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return tb2.l("RowLuminance(width=", this.a, ", rows=", Arrays.toString(this.b), ")");
    }
}
