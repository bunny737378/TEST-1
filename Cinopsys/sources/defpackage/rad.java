package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rad {
    public final String a;
    public final boolean b;

    public rad(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rad)) {
            return false;
        }
        rad radVar = (rad) obj;
        return e77.i(this.a, radVar.a) && this.b == radVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ResolvedFilmographyItem(backendId=" + this.a + ", isAnime=" + this.b + ")";
    }
}
