package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hr2 implements mr2 {
    public final String a;
    public final int b;
    public final int c;

    public hr2(int i, int i2, String str) {
        str.getClass();
        this.a = str;
        this.b = i;
        this.c = i2;
    }

    public static hr2 a(hr2 hr2Var, String str) {
        int i = hr2Var.b;
        int i2 = hr2Var.c;
        hr2Var.getClass();
        str.getClass();
        return new hr2(i, i2, str);
    }

    public final int b() {
        return this.c;
    }

    public final int c() {
        return this.b;
    }

    public final String d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hr2)) {
            return false;
        }
        hr2 hr2Var = (hr2) obj;
        return e77.i(this.a, hr2Var.a) && this.b == hr2Var.b && this.c == hr2Var.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + bjb.b(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        return bjb.r(b3.n("Episode(showBackendId=", this.b, this.a, ", seasonNumber=", ", episodeNumber="), this.c, ")");
    }
}
