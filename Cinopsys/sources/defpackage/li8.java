package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class li8 {
    public final boolean a;

    public li8(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof li8) && this.a == ((li8) obj).a;
        }
        return true;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("LocalState(isCancellingCheckIn=", ")", this.a);
    }
}
