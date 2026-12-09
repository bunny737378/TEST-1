package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class m2i {
    public static final l2i Companion = new l2i();
    public final int a;
    public final Integer b;

    public /* synthetic */ m2i(int i, int i2, Integer num) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, k2i.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m2i)) {
            return false;
        }
        m2i m2iVar = (m2i) obj;
        return this.a == m2iVar.a && e77.i(this.b, m2iVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        return iHashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "TraktNetworkIds(trakt=" + this.a + ", tmdb=" + this.b + ")";
    }
}
