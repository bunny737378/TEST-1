package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qy4 extends cs4 {
    public final int D;

    public qy4(int i) {
        this.D = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qy4) && this.D == ((qy4) obj).D;
    }

    public final int hashCode() {
        return (Integer.hashCode(this.D) * 31) + 1231;
    }

    public final int o0() {
        return this.D;
    }

    public final String toString() {
        return tb2.k(this.D, "NotFound(notFoundCount=", ", isRemoveOperation=true)");
    }
}
