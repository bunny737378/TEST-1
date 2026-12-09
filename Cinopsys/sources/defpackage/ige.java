package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ige implements uc2 {
    public static final hge Companion = new hge();
    public final String a;
    public final String b;

    public /* synthetic */ ige(int i, String str, String str2) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, gge.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ige)) {
            return false;
        }
        ige igeVar = (ige) obj;
        return e77.i(this.a, igeVar.a) && e77.i(this.b, igeVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return bjb.q("SettingsCategoryKey(category=", this.a, ", highlightId=", this.b, ")");
    }

    public ige(String str, String str2) {
        str.getClass();
        this.a = str;
        this.b = str2;
    }
}
