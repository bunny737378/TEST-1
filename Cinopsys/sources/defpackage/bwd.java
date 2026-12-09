package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bwd implements ywd {
    public final int a;
    public final String b;

    public bwd(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bwd)) {
            return false;
        }
        bwd bwdVar = (bwd) obj;
        return this.a == bwdVar.a && this.b.equals(bwdVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return tb2.l("RewatchEpisode(episodeNumber=", this.a, ", watchedAt=", this.b, ")");
    }
}
