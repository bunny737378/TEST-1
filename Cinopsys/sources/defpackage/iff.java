package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class iff {
    public static final hff Companion = new hff();
    public final String a;
    public final Boolean b;

    public /* synthetic */ iff(int i, Boolean bool, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
    }

    public final boolean a() {
        String str = this.a;
        return !(str == null || xcg.X0(str));
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iff)) {
            return false;
        }
        iff iffVar = (iff) obj;
        return e77.i(this.a, iffVar.a) && e77.i(this.b, iffVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "SimklMemo(text=" + this.a + ", isPrivate=" + this.b + ")";
    }

    public iff(String str) {
        Boolean bool = Boolean.TRUE;
        this.a = str;
        this.b = bool;
    }
}
