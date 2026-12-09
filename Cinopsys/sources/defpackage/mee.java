package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class mee implements pfe {
    public final boolean a;

    public mee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof mee) && this.a == ((mee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetIncludeSpecials(include=", ")", this.a);
    }
}
