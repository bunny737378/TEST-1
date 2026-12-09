package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class zek extends bfk {
    public static final yek Companion = new yek();
    public final String a;

    public zek(int i, String str) {
        if (1 == (i & 1)) {
            this.a = str;
        } else {
            n7b.c0(i, 1, xek.a.e());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zek) && e77.i(this.a, ((zek) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return tb2.p(new StringBuilder("Step(stepId="), this.a, ')');
    }
}
