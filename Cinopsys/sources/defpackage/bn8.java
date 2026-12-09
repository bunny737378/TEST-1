package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class bn8 {
    public static final an8 Companion = new an8();
    public final String a;
    public final String b;

    public /* synthetic */ bn8(int i, String str, String str2) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bn8)) {
            return false;
        }
        bn8 bn8Var = (bn8) obj;
        return e77.i(this.a, bn8Var.a) && e77.i(this.b, bn8Var.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return bjb.q("MdblistCheckInResponse(expiresAt=", this.a, ", startedAt=", this.b, ")");
    }
}
