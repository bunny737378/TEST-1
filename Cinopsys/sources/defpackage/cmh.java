package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cmh implements fmh {
    public final String a;
    public final boolean b;

    public cmh(String str, boolean z) {
        str.getClass();
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cmh)) {
            return false;
        }
        cmh cmhVar = (cmh) obj;
        return e77.i(this.a, cmhVar.a) && this.b == cmhVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Found(backendId=" + this.a + ", isAnime=" + this.b + ")";
    }

    public /* synthetic */ cmh(String str) {
        this(str, false);
    }
}
