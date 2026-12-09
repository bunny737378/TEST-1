package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iy7 implements gz7 {
    public final int a;
    public final String b;

    public iy7(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iy7)) {
            return false;
        }
        iy7 iy7Var = (iy7) obj;
        return this.a == iy7Var.a && this.b.equals(iy7Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return tb2.l("RewatchEpisode(episodeNumber=", this.a, ", watchedAt=", this.b, ")");
    }
}
