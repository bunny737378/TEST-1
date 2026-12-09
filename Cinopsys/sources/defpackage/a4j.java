package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class a4j {
    public static final z3j Companion = new z3j();
    public static final zj7[] c = {null, e77.H(ip7.t, new avi(8))};
    public final int a;
    public final List b;

    public /* synthetic */ a4j(int i, int i2, List list) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, y3j.a.e());
            throw null;
        }
        this.a = i2;
        if ((i & 2) == 0) {
            this.b = mp4.q;
        } else {
            this.b = list;
        }
    }

    public final List a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a4j)) {
            return false;
        }
        a4j a4jVar = (a4j) obj;
        return this.a == a4jVar.a && e77.i(this.b, a4jVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "WatchedSeasonData(number=" + this.a + ", episodes=" + this.b + ")";
    }
}
