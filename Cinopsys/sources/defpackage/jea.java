package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jea {
    public final long a;
    public final int b;
    public final int c;

    public jea(int i, int i2, long j) {
        this.a = j;
        this.b = i;
        this.c = i2;
    }

    public final int a() {
        return this.c;
    }

    public final long b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jea)) {
            return false;
        }
        jea jeaVar = (jea) obj;
        return this.a == jeaVar.a && this.b == jeaVar.b && this.c == jeaVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, Long.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbP = fk2.p(this.b, this.a, "NoteMetadataUpdate(id=", ", seasonNumber=");
        sbP.append(", episodeNumber=");
        sbP.append(this.c);
        sbP.append(")");
        return sbP.toString();
    }
}
