package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class pne {
    public final String a;
    public final boolean b;
    public final boolean c;

    public pne(String str, boolean z, boolean z2) {
        str.getClass();
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pne)) {
            return false;
        }
        pne pneVar = (pne) obj;
        return e77.i(this.a, pneVar.a) && this.b == pneVar.b && this.c == pneVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + tb2.d(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShareReview(text=");
        sb.append(this.a);
        sb.append(", spoiler=");
        sb.append(this.b);
        sb.append(", note=");
        return lra.r(sb, this.c, ")");
    }
}
