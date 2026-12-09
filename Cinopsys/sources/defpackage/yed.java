package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class yed extends dfd {
    public static final a5h e = new a5h(new f2g(-72056498821267456L, 0, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0, (ge1) null, (f4h) null, (pd8) null, 0, (j0h) null, (wie) null, 65534), new f2g(-72056498821267456L, 0, (po5) null, (fo5) null, (io5) null, (gn5) null, (String) null, 0, (ge1) null, (f4h) null, (pd8) null, 0, j0h.c, (wie) null, 61438), 10);
    public final String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yed(String str) {
        super(null);
        str.getClass();
        this.d = str;
    }

    @Override // defpackage.dfd
    public final Object a(ffd ffdVar) {
        return new ov7(this.d, ffdVar.h, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof yed) {
            return e77.i(this.d, ((yed) obj).d);
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() * 31;
    }

    public final String toString() {
        return lra.p("Link(destination='", this.d, "', linkInteractionListener=null)");
    }
}
