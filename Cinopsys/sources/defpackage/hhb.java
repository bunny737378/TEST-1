package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class hhb {
    public final String a;
    public final boolean b;

    public hhb(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hhb)) {
            return false;
        }
        hhb hhbVar = (hhb) obj;
        return e77.i(this.a, hhbVar.a) && this.b == hhbVar.b;
    }

    public final int hashCode() {
        String str = this.a;
        return Boolean.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "CreditDate(date=" + this.a + ", fromOwnEpisode=" + this.b + ")";
    }
}
