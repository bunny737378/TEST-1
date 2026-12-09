package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class dw1 {
    public static final bw1 Companion = new bw1();
    public final String a;
    public final l1i b;

    public /* synthetic */ dw1(int i, String str, l1i l1iVar) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, aw1.a.e());
            throw null;
        }
        this.a = str;
        this.b = l1iVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dw1)) {
            return false;
        }
        dw1 dw1Var = (dw1) obj;
        return e77.i(this.a, dw1Var.a) && e77.i(this.b, dw1Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CalendarMovieItem(released=" + this.a + ", movie=" + this.b + ")";
    }

    public dw1(String str, l1i l1iVar) {
        str.getClass();
        l1iVar.getClass();
        this.a = str;
        this.b = l1iVar;
    }
}
