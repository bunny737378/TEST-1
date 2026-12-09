package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tud implements ywd {
    public final String a;
    public final boolean b;

    public tud(String str, boolean z) {
        this.a = str;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tud)) {
            return false;
        }
        tud tudVar = (tud) obj;
        return this.a.equals(tudVar.a) && this.b == tudVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "AddToHistory(watchedAt=" + this.a + ", useEpisodeAirDates=" + this.b + ")";
    }
}
