package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dte implements lwe {
    public final String a;
    public final boolean b;

    public dte(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dte)) {
            return false;
        }
        dte dteVar = (dte) obj;
        return this.a.equals(dteVar.a) && this.b == dteVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AddToHistory(watchedAt=" + this.a + ", useEpisodeAirDates=" + this.b + ")";
    }
}
