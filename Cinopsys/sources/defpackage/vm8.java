package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vm8 {
    public static final um8 Companion = new um8();
    public final ca9 a;
    public final Integer b;
    public final Integer c;

    public /* synthetic */ vm8(int i, ca9 ca9Var, Integer num, Integer num2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, tm8.a.e());
            throw null;
        }
        this.a = ca9Var;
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
        if (!(obj instanceof vm8)) {
            return false;
        }
        vm8 vm8Var = (vm8) obj;
        return e77.i(this.a, vm8Var.a) && e77.i(this.b, vm8Var.b) && e77.i(this.c, vm8Var.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MdblistCheckInMedia(ids=");
        sb.append(this.a);
        sb.append(", season=");
        sb.append(this.b);
        sb.append(", episode=");
        return fk2.n(sb, this.c, ")");
    }

    public vm8(ca9 ca9Var, Integer num, Integer num2) {
        this.a = ca9Var;
        this.b = num;
        this.c = num2;
    }
}
