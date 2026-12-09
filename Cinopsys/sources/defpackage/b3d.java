package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class b3d {
    public final String a;
    public final int b;
    public final int c;
    public final String d;

    public b3d(String str, int i, int i2, String str2) {
        str.getClass();
        str2.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b3d)) {
            return false;
        }
        b3d b3dVar = (b3d) obj;
        return e77.i(this.a, b3dVar.a) && this.b == b3dVar.b && this.c == b3dVar.c && e77.i(this.d, b3dVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + bjb.b(this.c, bjb.b(this.b, this.a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return b3.k(this.c, ", firstAired=", this.d, ")", b3.n("RemoteAirTime(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber="));
    }
}
