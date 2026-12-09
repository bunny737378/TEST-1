package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ncj implements pcj {
    public final pbd a;

    public ncj(pbd pbdVar) {
        pbdVar.getClass();
        this.a = pbdVar;
    }

    public final pbd a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ncj) && e77.i(this.a, ((ncj) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Answered(response=" + this.a + ")";
    }
}
