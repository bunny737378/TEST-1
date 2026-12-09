package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class owe implements uc2 {
    public static final nwe Companion = new nwe();
    public final String a;
    public final Boolean b;
    public final boolean c;

    public /* synthetic */ owe(int i, String str, Boolean bool, boolean z) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, mwe.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = bool;
        }
        if ((i & 4) == 0) {
            this.c = false;
        } else {
            this.c = z;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof owe)) {
            return false;
        }
        owe oweVar = (owe) obj;
        return e77.i(this.a, oweVar.a) && e77.i(this.b, oweVar.b) && this.c == oweVar.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Boolean bool = this.b;
        return Boolean.hashCode(this.c) + ((iHashCode + (bool == null ? 0 : bool.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShowDetailKey(backendId=");
        sb.append(this.a);
        sb.append(", isAnime=");
        sb.append(this.b);
        sb.append(", progressSheetOnly=");
        return lra.r(sb, this.c, ")");
    }

    public /* synthetic */ owe(int i, Boolean bool, String str) {
        this(str, (i & 2) != 0 ? null : bool, false);
    }

    public owe(String str, Boolean bool, boolean z) {
        str.getClass();
        this.a = str;
        this.b = bool;
        this.c = z;
    }
}
