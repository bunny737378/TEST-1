package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class jhb implements mhb {
    public final nhb a;

    public jhb(nhb nhbVar) {
        this.a = nhbVar;
    }

    public final nhb a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof jhb) && this.a.equals(((jhb) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Announce(release=" + this.a + ")";
    }
}
