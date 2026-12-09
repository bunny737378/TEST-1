package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class f39 {
    public static final e39 Companion = new e39();
    public final String a;
    public final Double b;
    public final Integer c;

    public /* synthetic */ f39(int i, Double d, Integer num, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = d;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = num;
        }
    }

    public final Integer a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f39)) {
            return false;
        }
        f39 f39Var = (f39) obj;
        return e77.i(this.a, f39Var.a) && e77.i(this.b, f39Var.b) && e77.i(this.c, f39Var.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Double d = this.b;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Integer num = this.c;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MdblistRatingEntry(source=");
        sb.append(this.a);
        sb.append(", value=");
        sb.append(this.b);
        sb.append(", votes=");
        return fk2.n(sb, this.c, ")");
    }
}
