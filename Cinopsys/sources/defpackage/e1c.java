package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e1c implements z2c {
    public final ev1 a;

    public e1c(ev1 ev1Var) {
        this.a = ev1Var;
    }

    public final ev1 a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof e1c) && this.a.equals(((e1c) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "OpenCalendarEpisodeSheet(item=" + this.a + ")";
    }
}
