package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class osb {
    public final int a;

    public osb(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof osb) {
            return this.a == ((osb) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }
}
