package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class fk implements qk {
    public final boolean a;

    public fk(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fk) && this.a == ((fk) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return bvc.j("SetCelebrateAchievements(enabled=", ")", this.a);
    }
}
