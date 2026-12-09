package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dzj {
    public static final czj Companion = new czj();
    public final int a;
    public final int b;

    public /* synthetic */ dzj(int i, int i2, int i3) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, bzj.a.e());
            throw null;
        }
        this.a = i2;
        this.b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dzj)) {
            return false;
        }
        dzj dzjVar = (dzj) obj;
        return this.a == dzjVar.a && this.b == dzjVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return cg5.j(this.a, this.b, "WetrakrScrobbleEpisode(season=", ", number=", ")");
    }

    public dzj(int i, int i2) {
        this.a = i;
        this.b = i2;
    }
}
