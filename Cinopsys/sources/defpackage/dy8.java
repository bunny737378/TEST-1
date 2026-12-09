package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dy8 {
    public static final cy8 Companion = new cy8();
    public final String a;
    public final Integer b;
    public final Integer c;
    public final boolean d;

    public /* synthetic */ dy8(int i, String str, Integer num, Integer num2, boolean z) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = num;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num2;
        }
        if ((i & 8) == 0) {
            this.d = false;
        } else {
            this.d = z;
        }
    }

    public final boolean a() {
        return this.d;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dy8)) {
            return false;
        }
        dy8 dy8Var = (dy8) obj;
        return e77.i(this.a, dy8Var.a) && e77.i(this.b, dy8Var.b) && e77.i(this.c, dy8Var.c) && this.d == dy8Var.d;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        return Boolean.hashCode(this.d) + ((iHashCode2 + (num2 != null ? num2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = b3.o("MdblistPagination(nextCursor=", this.a, ", total=", this.b, ", limit=");
        sbO.append(this.c);
        sbO.append(", hasMore=");
        sbO.append(this.d);
        sbO.append(")");
        return sbO.toString();
    }
}
