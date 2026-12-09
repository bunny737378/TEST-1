package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oib {
    public final long a;
    public final long b;

    public oib(long j, long j2) {
        this.a = j;
        this.b = j2;
        if ((j & 1095216660480L) == 0) {
            k17.a("width cannot be TextUnit.Unspecified");
        }
        if ((j2 & 1095216660480L) == 0) {
            k17.a("height cannot be TextUnit.Unspecified");
        }
    }

    public final long a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oib)) {
            return false;
        }
        oib oibVar = (oib) obj;
        return e6h.a(this.a, oibVar.a) && e6h.a(this.b, oibVar.b);
    }

    public final int hashCode() {
        return ((Long.hashCode(this.b) + (Long.hashCode(this.a) * 31)) * 31) + 1;
    }

    public final String toString() {
        return bjb.q("Placeholder(width=", e6h.e(this.a), ", height=", e6h.e(this.b), ", placeholderVerticalAlign=AboveBaseline)");
    }
}
