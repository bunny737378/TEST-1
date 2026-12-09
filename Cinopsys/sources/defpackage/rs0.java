package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rs0 {
    public final int a;
    public final String b;

    public rs0(int i, String str) {
        str.getClass();
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rs0)) {
            return false;
        }
        rs0 rs0Var = (rs0) obj;
        return this.a == rs0Var.a && e77.i(this.b, rs0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return tb2.l("AvailabilityItemKey(tmdbId=", this.a, ", mediaType=", this.b, ")");
    }
}
