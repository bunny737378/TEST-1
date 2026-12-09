package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class d78 {
    public final int a;
    public final int b;
    public final Integer c;
    public final boolean d;

    public d78(int i, int i2, Integer num, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = num;
        this.d = z;
    }

    public final n58 a() {
        int i = this.b;
        if (i == 0) {
            return null;
        }
        return new n58(this.a, i, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d78)) {
            return false;
        }
        d78 d78Var = (d78) obj;
        return this.a == d78Var.a && this.b == d78Var.b && e77.i(this.c, d78Var.c) && this.d == d78Var.d;
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
        Integer num = this.c;
        return Boolean.hashCode(this.d) + ((iB + (num == null ? 0 : num.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "ListWatchShare(watched=", ", total=", ", minutesLeft=");
        sbS.append(this.c);
        sbS.append(", timeIsMoviesOnly=");
        sbS.append(this.d);
        sbS.append(")");
        return sbS.toString();
    }
}
