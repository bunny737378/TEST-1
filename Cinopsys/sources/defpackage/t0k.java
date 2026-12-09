package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class t0k {
    public static final s0k Companion = new s0k();
    public final k3k a;
    public final Integer b;
    public final Integer c;

    public /* synthetic */ t0k(int i, k3k k3kVar, Integer num, Integer num2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = k3kVar;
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
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t0k)) {
            return false;
        }
        t0k t0kVar = (t0k) obj;
        return e77.i(this.a, t0kVar.a) && e77.i(this.b, t0kVar.b) && e77.i(this.c, t0kVar.c);
    }

    public final int hashCode() {
        k3k k3kVar = this.a;
        int iHashCode = (k3kVar == null ? 0 : k3kVar.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WetrakrStats(trackingList=");
        sb.append(this.a);
        sb.append(", comments=");
        sb.append(this.b);
        sb.append(", lists=");
        return fk2.n(sb, this.c, ")");
    }
}
