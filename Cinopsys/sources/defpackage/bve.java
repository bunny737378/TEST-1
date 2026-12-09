package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bve implements lwe {
    public final boolean a;
    public final boolean b;

    public bve(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bve)) {
            return false;
        }
        bve bveVar = (bve) obj;
        return this.a == bveVar.a && this.b == bveVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "PickWatchDate(fromWatchlist=" + this.a + ", forRemaining=" + this.b + ")";
    }
}
