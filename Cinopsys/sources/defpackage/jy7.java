package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jy7 implements gz7 {
    public final int a;
    public final String b;

    public jy7(int i, String str) {
        this.a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jy7)) {
            return false;
        }
        jy7 jy7Var = (jy7) obj;
        return this.a == jy7Var.a && this.b.equals(jy7Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return tb2.l("SaveEpisodeNote(episodeNumber=", this.a, ", noteText=", this.b, ")");
    }
}
