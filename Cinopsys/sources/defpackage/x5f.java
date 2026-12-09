package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class x5f {
    public static final w5f Companion = new w5f();
    public final int a;
    public final int b;

    public /* synthetic */ x5f(int i, int i2, int i3) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, v5f.a.e());
            throw null;
        }
        this.a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x5f)) {
            return false;
        }
        x5f x5fVar = (x5f) obj;
        return this.a == x5fVar.a && this.b == x5fVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "SimklCheckInEpisode(season=", ", number=", ")");
    }

    public x5f(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
