package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class y0k {
    public final lzj a;
    public final List b;

    public y0k(lzj lzjVar, List list) {
        lzjVar.getClass();
        list.getClass();
        this.a = lzjVar;
        this.b = list;
    }

    public final List a() {
        return this.b;
    }

    public final lzj b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0k)) {
            return false;
        }
        y0k y0kVar = (y0k) obj;
        return e77.i(this.a, y0kVar.a) && e77.i(this.b, y0kVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Season(row=" + this.a + ", episodes=" + this.b + ")";
    }
}
