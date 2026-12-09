package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class rzb implements z2c {
    public final kv1 a;

    public rzb(kv1 kv1Var) {
        this.a = kv1Var;
    }

    public final kv1 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof rzb) && this.a == ((rzb) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "ChangeShowCalendarEpisodeType(episodeType=" + this.a + ")";
    }
}
