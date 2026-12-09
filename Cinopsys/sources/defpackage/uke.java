package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class uke {
    public final String a;
    public final int b;
    public final int c;

    public uke(int i, int i2, String str) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uke)) {
            return false;
        }
        uke ukeVar = (uke) obj;
        return this.a.equals(ukeVar.a) && this.b == ukeVar.b && this.c == ukeVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return bjb.r(b3.n("WeekDay(label=", this.b, this.a, ", movieMinutes=", ", episodeMinutes="), this.c, ")");
    }
}
