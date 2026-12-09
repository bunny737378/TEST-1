package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ife implements pfe {
    public final boolean a;

    public ife(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ife) && this.a == ((ife) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetStremioButtonEnabled(enabled=", ")", this.a);
    }
}
