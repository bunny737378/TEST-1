package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class j9h {
    public static final i9h Companion = new i9h();
    public final long a;
    public final long b;
    public final long c;

    public /* synthetic */ j9h(int i, long j, long j2, long j3) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, h9h.a.e());
            throw null;
        }
        this.a = j;
        this.b = (i & 2) == 0 ? j * 1000 : j2;
        if ((i & 4) == 0) {
            this.c = j / 1000;
        } else {
            this.c = j3;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j9h) && this.a == ((j9h) obj).a;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "Time(ms=" + this.a + ')';
    }

    public j9h(long j) {
        this.a = j;
        this.b = j * 1000;
        this.c = j / 1000;
    }
}
