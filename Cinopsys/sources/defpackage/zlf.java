package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class zlf {
    public final String a;
    public final boolean b;
    public final boolean c;

    public zlf(String str, boolean z, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zlf)) {
            return false;
        }
        zlf zlfVar = (zlf) obj;
        return e77.i(this.a, zlfVar.a) && this.b == zlfVar.b && this.c == zlfVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + tb2.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SimklResolvedId(simklId=");
        sb.append(this.a);
        sb.append(", isAnime=");
        sb.append(this.b);
        sb.append(", isMovie=");
        return lra.r(sb, this.c, ")");
    }
}
