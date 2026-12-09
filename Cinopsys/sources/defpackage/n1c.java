package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class n1c implements z2c {
    public final int a;
    public final String b;

    public n1c(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final int a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1c)) {
            return false;
        }
        n1c n1cVar = (n1c) obj;
        return this.a == n1cVar.a && this.b.equals(n1cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return tb2.l("RewatchEpisode(episodeNumber=", this.a, ", watchedAt=", this.b, ")");
    }
}
