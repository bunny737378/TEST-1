package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nlb {
    public static final mlb Companion = new mlb();
    public final dlb a;

    public /* synthetic */ nlb(int i, dlb dlbVar) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = dlbVar;
        }
    }

    public final dlb a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof nlb) && e77.i(this.a, ((nlb) obj).a);
    }

    public final int hashCode() {
        dlb dlbVar = this.a;
        if (dlbVar == null) {
            return 0;
        }
        return dlbVar.a.hashCode();
    }

    public final String toString() {
        return "PlexSearchResponse(mediaContainer=" + this.a + ")";
    }
}
