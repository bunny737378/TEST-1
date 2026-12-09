package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q95 {
    public final boolean a;
    public final String b;
    public final ea8 c;

    public q95(boolean z, String str, ea8 ea8Var) {
        this.a = z;
        this.b = str;
        this.c = ea8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q95)) {
            return false;
        }
        q95 q95Var = (q95) obj;
        return this.a == q95Var.a && e77.i(this.b, q95Var.b) && e77.i(this.c, q95Var.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ea8 ea8Var = this.c;
        return iHashCode2 + (ea8Var != null ? ea8Var.q.hashCode() : 0);
    }

    public final String toString() {
        return "FestiveSettingsState(enabled=" + this.a + ", currentName=" + this.b + ", endsOn=" + this.c + ")";
    }

    public /* synthetic */ q95() {
        this(true, null, null);
    }
}
