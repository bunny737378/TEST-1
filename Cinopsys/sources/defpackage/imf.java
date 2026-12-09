package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class imf {
    public static final hmf Companion = new hmf();
    public final d6f a;
    public final d6f b;
    public final x5f c;
    public final double d;

    public /* synthetic */ imf(int i, d6f d6fVar, d6f d6fVar2, x5f x5fVar, double d) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = d6fVar;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = d6fVar2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = x5fVar;
        }
        if ((i & 8) == 0) {
            this.d = 0.0d;
        } else {
            this.d = d;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof imf)) {
            return false;
        }
        imf imfVar = (imf) obj;
        return e77.i(this.a, imfVar.a) && e77.i(this.b, imfVar.b) && e77.i(this.c, imfVar.c) && Double.compare(this.d, imfVar.d) == 0;
    }

    public final int hashCode() {
        d6f d6fVar = this.a;
        int iHashCode = (d6fVar == null ? 0 : d6fVar.a.hashCode()) * 31;
        d6f d6fVar2 = this.b;
        int iHashCode2 = (iHashCode + (d6fVar2 == null ? 0 : d6fVar2.a.hashCode())) * 31;
        x5f x5fVar = this.c;
        return Double.hashCode(this.d) + ((iHashCode2 + (x5fVar != null ? x5fVar.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "SimklScrobbleStopRequest(movie=" + this.a + ", show=" + this.b + ", episode=" + this.c + ", progress=" + this.d + ")";
    }

    public imf(d6f d6fVar, d6f d6fVar2, x5f x5fVar, double d, int i) {
        d6fVar = (i & 1) != 0 ? null : d6fVar;
        d6fVar2 = (i & 2) != 0 ? null : d6fVar2;
        x5fVar = (i & 4) != 0 ? null : x5fVar;
        this.a = d6fVar;
        this.b = d6fVar2;
        this.c = x5fVar;
        this.d = d;
    }
}
