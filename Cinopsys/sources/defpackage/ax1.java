package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ax1 {
    public static final zw1 Companion = new zw1();
    public final String a;
    public final zwh b;
    public final hai c;

    public /* synthetic */ ax1(int i, String str, zwh zwhVar, hai haiVar) {
        if (7 != (i & 7)) {
            n7b.c0(i, 7, yw1.a.e());
            throw null;
        }
        this.a = str;
        this.b = zwhVar;
        this.c = haiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ax1)) {
            return false;
        }
        ax1 ax1Var = (ax1) obj;
        return e77.i(this.a, ax1Var.a) && e77.i(this.b, ax1Var.b) && e77.i(this.c, ax1Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "CalendarShowItem(firstAired=" + this.a + ", episode=" + this.b + ", show=" + this.c + ")";
    }

    public ax1(String str, zwh zwhVar, hai haiVar) {
        str.getClass();
        zwhVar.getClass();
        haiVar.getClass();
        this.a = str;
        this.b = zwhVar;
        this.c = haiVar;
    }
}
