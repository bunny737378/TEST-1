package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class smd {
    public final String a;
    public final int b;

    public smd(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof smd)) {
            return false;
        }
        smd smdVar = (smd) obj;
        return e77.i(this.a, smdVar.a) && this.b == smdVar.b;
    }

    public final int hashCode() {
        String str = this.a;
        return Integer.hashCode(this.b) + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return tb2.n("SavedNotice(title=", this.a, ", count=", this.b, ")");
    }
}
