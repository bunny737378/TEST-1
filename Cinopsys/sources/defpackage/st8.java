package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class st8 {
    public static final rt8 Companion = new rt8();
    public final Boolean a;
    public final String b;

    public /* synthetic */ st8(int i, Boolean bool, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final Boolean a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof st8)) {
            return false;
        }
        st8 st8Var = (st8) obj;
        return e77.i(this.a, st8Var.a) && e77.i(this.b, st8Var.b);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "MdblistJournalPagination(hasMore=" + this.a + ", nextCursor=" + this.b + ")";
    }
}
