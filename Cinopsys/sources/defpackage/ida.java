package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ida {
    public static final hda Companion = new hda();
    public final String a;
    public final Long b;

    public /* synthetic */ ida(int i, Long l, String str) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, gda.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = l;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ida)) {
            return false;
        }
        ida idaVar = (ida) obj;
        return e77.i(this.a, idaVar.a) && e77.i(this.b, idaVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Long l = this.b;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return "NoteAttachedTo(type=" + this.a + ", id=" + this.b + ")";
    }
}
