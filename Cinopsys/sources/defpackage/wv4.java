package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wv4 {
    public final int a;
    public final int b;

    public wv4(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wv4)) {
            return false;
        }
        wv4 wv4Var = (wv4) obj;
        return this.a == wv4Var.a && this.b == wv4Var.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "EpisodePlaysCount(episodeNumber=", ", plays=", ")");
    }
}
