package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ped implements sed {
    public final uu3 a;

    public ped(uu3 uu3Var) {
        this.a = uu3Var;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof ped) && this.a.equals(((ped) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "BestStreak(run=" + this.a + ")";
    }
}
