package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bs2 implements it2 {
    public final yth a;

    public bs2(yth ythVar) {
        this.a = ythVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof bs2) && this.a.equals(((bs2) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "BlockUser(comment=" + this.a + ")";
    }
}
