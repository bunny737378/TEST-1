package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class utb {
    public final String a;
    public final int b;

    public utb(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof utb)) {
            return false;
        }
        utb utbVar = (utb) obj;
        return this.a.equals(utbVar.a) && this.b == utbVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("ProfileActivityLevel(name=", this.a, ", percent=", this.b, ")");
    }
}
