package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class at2 implements it2 {
    public final yth a;

    public at2(yth ythVar) {
        this.a = ythVar;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof at2) && this.a.equals(((at2) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "StartEdit(comment=" + this.a + ")";
    }
}
