package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qde implements pfe {
    public final boolean a;

    public qde(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qde) && this.a == ((qde) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetAnalyticsEnabled(enabled=", ")", this.a);
    }
}
