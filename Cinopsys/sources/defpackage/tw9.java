package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class tw9 implements qx9 {
    public final boolean a;

    public tw9(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof tw9) && this.a == ((tw9) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("PickWatchDate(fromWatchlist=", ")", this.a);
    }
}
