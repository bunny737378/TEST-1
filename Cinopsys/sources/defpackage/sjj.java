package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sjj {
    public static final rjj Companion = new rjj();
    public final Boolean a;
    public final String b;

    public /* synthetic */ sjj(int i, Boolean bool, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = bool;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
    }

    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sjj)) {
            return false;
        }
        sjj sjjVar = (sjj) obj;
        return e77.i(this.a, sjjVar.a) && e77.i(this.b, sjjVar.b);
    }

    public final int hashCode() {
        Boolean bool = this.a;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.b;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrFlag(value=" + this.a + ", updatedAt=" + this.b + ")";
    }
}
