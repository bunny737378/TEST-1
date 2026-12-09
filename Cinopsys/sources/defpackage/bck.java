package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class bck {
    public final String a;
    public final int b;

    public bck(String str, int i) {
        str.getClass();
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bck)) {
            return false;
        }
        bck bckVar = (bck) obj;
        return e77.i(this.a, bckVar.a) && this.b == bckVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return tb2.n("WorkGenerationalId(workSpecId=", this.a, ", generation=", this.b, ")");
    }
}
