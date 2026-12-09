package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qpb {
    public final String a;

    public qpb(String str) {
        str.getClass();
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qpb)) {
            return false;
        }
        return e77.i(this.a, ((qpb) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }
}
