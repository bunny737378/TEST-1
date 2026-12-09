package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class y1j {
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public y1j(String str, int i, int i2, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y1j)) {
            return false;
        }
        y1j y1jVar = (y1j) obj;
        return e77.i(this.a, y1jVar.a) && this.b == y1jVar.b && this.c == y1jVar.c && e77.i(this.d, y1jVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return b3.k(this.c, ", stillUrl=", this.d, ")", b3.n("EpisodeStill(showId=", this.b, this.a, ", season=", ", episode="));
    }
}
