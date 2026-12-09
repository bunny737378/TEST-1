package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yoj {
    public static final xoj Companion = new xoj();
    public final String a;
    public final String b;

    public /* synthetic */ yoj(int i, String str, String str2) {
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yoj)) {
            return false;
        }
        yoj yojVar = (yoj) obj;
        return e77.i(this.a, yojVar.a) && e77.i(this.b, yojVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return bjb.q("WetrakrListOwnerInfo(username=", this.a, ", displayName=", this.b, ")");
    }
}
