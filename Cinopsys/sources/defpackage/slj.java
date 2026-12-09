package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class slj {
    public static final rlj Companion = new rlj();
    public final String a;
    public final Boolean b;

    public /* synthetic */ slj(int i, Boolean bool, String str) {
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

    public final Boolean a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof slj)) {
            return false;
        }
        slj sljVar = (slj) obj;
        return e77.i(this.a, sljVar.a) && e77.i(this.b, sljVar.b);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.b;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "WetrakrJournalNote(text=" + this.a + ", spoiler=" + this.b + ")";
    }
}
