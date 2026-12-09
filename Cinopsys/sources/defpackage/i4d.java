package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class i4d {
    public final String a;
    public final int b;
    public final int c;

    public i4d(int i, int i2, String str) {
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i4d)) {
            return false;
        }
        i4d i4dVar = (i4d) obj;
        return this.a.equals(i4dVar.a) && this.b == i4dVar.b && this.c == i4dVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoteConfigSource(url=");
        sb.append(this.a);
        sb.append(", priority=");
        sb.append(this.b);
        sb.append(", weight=");
        return cg5.o(sb, this.c, ')');
    }
}
