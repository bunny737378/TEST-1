package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class o1c implements z2c {
    public final int a;
    public final String b;

    public o1c(int i, String str) {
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
        if (!(obj instanceof o1c)) {
            return false;
        }
        o1c o1cVar = (o1c) obj;
        return this.a == o1cVar.a && this.b.equals(o1cVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return tb2.l("SaveEpisodeNote(episodeNumber=", this.a, ", noteText=", this.b, ")");
    }
}
