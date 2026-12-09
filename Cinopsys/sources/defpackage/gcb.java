package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class gcb {
    public final int a;
    public final Integer b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;

    public gcb(int i, Integer num, int i2, int i3, int i4, int i5) {
        this.a = i;
        this.b = num;
        this.c = i2;
        this.d = i3;
        this.e = i4;
        this.f = i5;
    }

    public final int a() {
        return this.c + this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gcb)) {
            return false;
        }
        gcb gcbVar = (gcb) obj;
        return this.a == gcbVar.a && e77.i(this.b, gcbVar.b) && this.c == gcbVar.c && this.d == gcbVar.d && this.e == gcbVar.e && this.f == gcbVar.f;
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.b;
        return Integer.hashCode(this.f) + bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, (iHashCode + (num == null ? 0 : num.hashCode())) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PeriodTotal(year=");
        sb.append(this.a);
        sb.append(", month=");
        sb.append(this.b);
        sb.append(", movieMinutes=");
        lra.B(sb, this.c, ", episodeMinutes=", this.d, ", movieCount=");
        return cg5.p(sb, this.e, ", episodeCount=", this.f, ")");
    }
}
