package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class oy6 {
    public final String a;
    public final Integer b;

    public oy6(Integer num, String str) {
        str.getClass();
        this.a = str;
        this.b = num;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oy6)) {
            return false;
        }
        oy6 oy6Var = (oy6) obj;
        return e77.i(this.a, oy6Var.a) && e77.i(this.b, oy6Var.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "InMemoryIdMapping(backendId=" + this.a + ", tmdbId=" + this.b + ")";
    }
}
