package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sab {
    public final rab a;
    public final int b;
    public final int c;
    public final int d;

    public sab(rab rabVar, int i, int i2, int i3) {
        rabVar.getClass();
        this.a = rabVar;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sab)) {
            return false;
        }
        sab sabVar = (sab) obj;
        return this.a == sabVar.a && this.b == sabVar.b && this.c == sabVar.c && this.d == sabVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PeakHourShare(bucket=");
        sb.append(this.a);
        sb.append(", plays=");
        sb.append(this.b);
        sb.append(", movies=");
        return cg5.p(sb, this.c, ", episodes=", this.d, ")");
    }
}
