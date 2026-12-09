package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a3i {
    public final z2i a;
    public final String b;

    public a3i(z2i z2iVar, String str) {
        str.getClass();
        this.a = z2iVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3i)) {
            return false;
        }
        a3i a3iVar = (a3i) obj;
        return this.a == a3iVar.a && e77.i(this.b, a3iVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TraktPageLink(page=" + this.a + ", id=" + this.b + ")";
    }
}
