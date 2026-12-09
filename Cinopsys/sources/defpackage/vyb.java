package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vyb {
    public final wyb a;
    public final String b;

    public vyb(wyb wybVar, String str) {
        this.a = wybVar;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vyb)) {
            return false;
        }
        vyb vybVar = (vyb) obj;
        return this.a == vybVar.a && this.b.equals(vybVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ProfileSocialLink(network=" + this.a + ", url=" + this.b + ")";
    }
}
