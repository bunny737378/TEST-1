package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vy4 extends cs4 {
    public final fug D;

    public vy4(fug fugVar) {
        this.D = fugVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vy4) && e77.i(this.D, ((vy4) obj).D);
    }

    public final int hashCode() {
        fug fugVar = this.D;
        if (fugVar == null) {
            return 0;
        }
        return fugVar.hashCode();
    }

    public final fug o0() {
        return this.D;
    }

    public final String toString() {
        return "ZeroProcessed(responseBody=" + this.D + ")";
    }
}
