package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class xsf {
    public static final vsf Companion = new vsf();
    public final qtf a;
    public final qtf b;

    public /* synthetic */ xsf(int i, qtf qtfVar, qtf qtfVar2) {
        if (3 != (i & 3)) {
            n7b.c0(i, 3, usf.a.e());
            throw null;
        }
        this.a = qtfVar;
        this.b = qtfVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xsf)) {
            return false;
        }
        xsf xsfVar = (xsf) obj;
        return e77.i(this.a, xsfVar.a) && e77.i(this.b, xsfVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.a + ", height=" + this.b + ')';
    }

    public xsf(qtf qtfVar, mtf mtfVar) {
        this.a = qtfVar;
        this.b = mtfVar;
    }
}
