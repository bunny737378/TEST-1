package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class afe implements pfe {
    public final boolean a;

    public afe(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof afe) && this.a == ((afe) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetShowCustomListBadge(show=", ")", this.a);
    }
}
