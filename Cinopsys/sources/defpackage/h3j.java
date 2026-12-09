package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class h3j {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    public /* synthetic */ h3j(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this((i7 & 1) != 0 ? 0 : i, (i7 & 2) != 0 ? 0 : i2, (i7 & 4) != 0 ? 0 : i3, (i7 & 8) != 0 ? 0 : i4, 0, (i7 & 32) != 0 ? 0 : i5, (i7 & 64) != 0 ? 0 : i6);
    }

    public static h3j a(h3j h3jVar, int i, int i2) {
        int i3 = (i2 & 2) != 0 ? h3jVar.b : 0;
        int i4 = (i2 & 4) != 0 ? h3jVar.c : 0;
        int i5 = (i2 & 8) != 0 ? h3jVar.d : 0;
        int i6 = (i2 & 16) != 0 ? h3jVar.e : 0;
        int i7 = (i2 & 32) != 0 ? h3jVar.f : 0;
        int i8 = (i2 & 64) != 0 ? h3jVar.g : 0;
        h3jVar.getClass();
        return new h3j(i, i3, i4, i5, i6, i7, i8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h3j)) {
            return false;
        }
        h3j h3jVar = (h3j) obj;
        return this.a == h3jVar.a && this.b == h3jVar.b && this.c == h3jVar.c && this.d == h3jVar.d && this.e == h3jVar.e && this.f == h3jVar.f && this.g == h3jVar.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + bjb.b(this.f, bjb.b(this.e, bjb.b(this.d, bjb.b(this.c, bjb.b(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = cg5.s(this.a, this.b, "WatchStats(totalMinutes=", ", movieMinutes=", ", tvMinutes=");
        lra.B(sbS, this.c, ", moviesWatched=", this.d, ", showsWatching=");
        lra.B(sbS, this.e, ", showsWatched=", this.f, ", episodesWatched=");
        return bjb.r(sbS, this.g, ")");
    }

    public h3j(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
    }
}
