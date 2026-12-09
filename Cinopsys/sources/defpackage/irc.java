package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class irc implements jrc {
    public final src a;
    public final double b;

    public irc(src srcVar, double d) {
        srcVar.getClass();
        this.a = srcVar;
        this.b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof irc)) {
            return false;
        }
        irc ircVar = (irc) obj;
        return e77.i(this.a, ircVar.a) && Double.compare(this.b, ircVar.b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SubmitRating(item=" + this.a + ", rating=" + this.b + ")";
    }
}
