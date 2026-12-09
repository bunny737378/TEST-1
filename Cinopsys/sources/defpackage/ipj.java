package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class ipj implements jpj {
    public final List a;
    public final int b;
    public final Integer c;

    public ipj(int i, Integer num, List list) {
        this.a = list;
        this.b = i;
        this.c = num;
    }

    public final Integer a() {
        return this.c;
    }

    public final int b() {
        return this.b;
    }

    public final List c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ipj)) {
            return false;
        }
        ipj ipjVar = (ipj) obj;
        return this.a.equals(ipjVar.a) && this.b == ipjVar.b && e77.i(this.c, ipjVar.c);
    }

    public final int hashCode() {
        int iB = bjb.b(this.b, this.a.hashCode() * 31, 31);
        Integer num = this.c;
        return iB + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Ok(rows=");
        sb.append(this.a);
        sb.append(", pages=");
        sb.append(this.b);
        sb.append(", announced=");
        return fk2.n(sb, this.c, ")");
    }
}
