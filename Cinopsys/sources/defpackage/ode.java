package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ode implements pfe {
    public final boolean a;

    public ode(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ode) && this.a == ((ode) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetAccentPerService(enabled=", ")", this.a);
    }
}
