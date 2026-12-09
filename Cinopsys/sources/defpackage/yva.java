package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yva {
    public final boolean a;
    public final String b;
    public final int c;
    public final int d;

    public yva(int i, int i2, String str, boolean z) {
        str.getClass();
        this.a = z;
        this.b = str;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yva)) {
            return false;
        }
        yva yvaVar = (yva) obj;
        return this.a == yvaVar.a && e77.i(this.b, yvaVar.b) && this.c == yvaVar.c && this.d == yvaVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + bjb.b(this.c, bjb.e(Boolean.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NoteKey(isMovie=");
        sb.append(this.a);
        sb.append(", id=");
        sb.append(this.b);
        sb.append(", season=");
        return cg5.p(sb, this.c, ", episode=", this.d, ")");
    }
}
