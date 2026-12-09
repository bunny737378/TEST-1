package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class vee implements pfe {
    public final boolean a;

    public vee(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vee) && this.a == ((vee) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetPlexButtonEnabled(enabled=", ")", this.a);
    }
}
