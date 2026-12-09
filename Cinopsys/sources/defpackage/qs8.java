package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qs8 {
    public static final ps8 Companion = new ps8();
    public final Integer a;
    public final boolean b;
    public final String c;

    public /* synthetic */ qs8(int i, Integer num, boolean z, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = false;
        } else {
            this.b = z;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qs8)) {
            return false;
        }
        qs8 qs8Var = (qs8) obj;
        return e77.i(this.a, qs8Var.a) && this.b == qs8Var.b && e77.i(this.c, qs8Var.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iD = tb2.d((num == null ? 0 : num.hashCode()) * 31, 31, this.b);
        String str = this.c;
        return iD + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MdblistFollowingActivityPagination(limit=");
        sb.append(this.a);
        sb.append(", hasMore=");
        sb.append(this.b);
        sb.append(", nextCursor=");
        return tb2.q(sb, this.c, ")");
    }
}
