package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class l3j {
    public static final k3j Companion = new k3j();
    public final int a;
    public final int b;
    public final String c;

    public /* synthetic */ l3j(int i, int i2, int i3, String str) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, j3j.a.e());
            throw null;
        }
        this.a = i2;
        this.b = i3;
        if ((i & 4) == 0) {
            this.c = "1970-01-01T00:00:00.000Z";
        } else {
            this.c = str;
        }
    }

    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final int c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l3j)) {
            return false;
        }
        l3j l3jVar = (l3j) obj;
        return this.a == l3jVar.a && this.b == l3jVar.b && e77.i(this.c, l3jVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + bjb.b(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return tb2.q(cg5.s(this.a, this.b, "WatchedEpisodeData(number=", ", plays=", ", lastWatchedAt="), this.c, ")");
    }
}
