package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class k4d {
    public final j4d a;
    public final i4d b;
    public final int c;

    public k4d(j4d j4dVar, i4d i4dVar, int i) {
        j4dVar.getClass();
        i4dVar.getClass();
        this.a = j4dVar;
        this.b = i4dVar;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k4d)) {
            return false;
        }
        k4d k4dVar = (k4d) obj;
        return this.a == k4dVar.a && e77.i(this.b, k4dVar.b) && this.c == k4dVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RemoteConfigSourceHandle(purpose=");
        sb.append(this.a);
        sb.append(", source=");
        sb.append(this.b);
        sb.append(", token=");
        return cg5.o(sb, this.c, ')');
    }
}
