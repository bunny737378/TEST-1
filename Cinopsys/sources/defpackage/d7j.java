package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class d7j implements g7j {
    public final ze a;

    public d7j(ze zeVar) {
        this.a = zeVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof d7j) && this.a.equals(((d7j) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Session(checkIn=" + this.a + ")";
    }
}
