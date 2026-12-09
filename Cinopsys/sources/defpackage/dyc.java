package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dyc {
    public static final cyc Companion = new cyc();
    public final String a;
    public final m7i b;
    public final yth c;

    public /* synthetic */ dyc(int i, String str, m7i m7iVar, yth ythVar) {
        if (1 != (i & 1)) {
            n7b.c0(i, 1, byc.a.e());
            throw null;
        }
        this.a = str;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = m7iVar;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = ythVar;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dyc)) {
            return false;
        }
        dyc dycVar = (dyc) obj;
        return e77.i(this.a, dycVar.a) && e77.i(this.b, dycVar.b) && e77.i(this.c, dycVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        m7i m7iVar = this.b;
        int iHashCode2 = (iHashCode + (m7iVar == null ? 0 : m7iVar.hashCode())) * 31;
        yth ythVar = this.c;
        return iHashCode2 + (ythVar != null ? ythVar.hashCode() : 0);
    }

    public final String toString() {
        return "ReactedCommentItem(reactedAt=" + this.a + ", reaction=" + this.b + ", comment=" + this.c + ")";
    }
}
