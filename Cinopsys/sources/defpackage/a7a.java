package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class a7a {
    public final r6a a;
    public final boolean b;

    public a7a(r6a r6aVar, boolean z) {
        this.a = r6aVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a7a)) {
            return false;
        }
        a7a a7aVar = (a7a) obj;
        return this.a.equals(a7aVar.a) && this.b == a7aVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "NavigationPreferencesState(preferences=" + this.a + ", isLoaded=" + this.b + ")";
    }
}
