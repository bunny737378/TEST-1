package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class e1e {
    public final a6a a;
    public final l0f b;
    public final q6c c;
    public final zj d;
    public final jwb e;

    public e1e(a6a a6aVar, l0f l0fVar, q6c q6cVar, zj zjVar, jwb jwbVar) {
        this.a = a6aVar;
        this.b = l0fVar;
        this.c = q6cVar;
        this.d = zjVar;
        this.e = jwbVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e1e)) {
            return false;
        }
        e1e e1eVar = (e1e) obj;
        return this.a == e1eVar.a && this.b == e1eVar.b && this.c == e1eVar.c && this.d == e1eVar.d && this.e == e1eVar.e;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SeeAllPreferences(navigationDataStore=" + this.a + ", showPreferencesManager=" + this.b + ", progressPreferencesManager=" + this.c + ", advancedPreferencesManager=" + this.d + ", profilePreferencesManager=" + this.e + ")";
    }
}
