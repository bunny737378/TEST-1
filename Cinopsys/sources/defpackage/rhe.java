package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rhe {
    public final boolean a;
    public final boolean b;

    public rhe(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rhe)) {
            return false;
        }
        rhe rheVar = (rhe) obj;
        return this.a == rheVar.a && this.b == rheVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "PrivacyPreferencesSnapshot(crashReporting=" + this.a + ", analytics=" + this.b + ")";
    }
}
