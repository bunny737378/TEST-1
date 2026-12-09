package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class zlk {
    public final String a;

    public zlk(String str) {
        wmk wmkVar = wmk.b;
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zlk)) {
            return false;
        }
        wmk wmkVar = wmk.b;
        return this.a.equals(((zlk) obj).a);
    }

    public final int hashCode() {
        return wmk.b.hashCode() ^ this.a.hashCode();
    }
}
