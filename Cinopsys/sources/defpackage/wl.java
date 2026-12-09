package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class wl {
    public final String a;
    public final String b;

    public wl(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wl)) {
            return false;
        }
        wl wlVar = (wl) obj;
        return e77.i(this.a, wlVar.a) && e77.i(this.b, wlVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return bjb.q("AirsSlot(day=", this.a, ", time=", this.b, ")");
    }
}
