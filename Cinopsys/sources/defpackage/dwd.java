package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dwd implements ywd {
    public final int a;
    public final String b;

    public dwd(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dwd)) {
            return false;
        }
        dwd dwdVar = (dwd) obj;
        return this.a == dwdVar.a && this.b.equals(dwdVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return tb2.l("SaveEpisodeNote(episodeNumber=", this.a, ", noteText=", this.b, ")");
    }
}
