package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class lmi {
    public static final cmi Companion = new cmi();
    public static final zj7[] b = {e77.H(ip7.t, new u3i(25))};
    public final kmi a;

    public /* synthetic */ lmi(int i, kmi kmiVar) {
        if (1 == (i & 1)) {
            this.a = kmiVar;
        } else {
            n7b.c0(i, 1, bmi.a.e());
            throw null;
        }
    }

    public final /* synthetic */ kmi b() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lmi) && e77.i(this.a, ((lmi) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "FontsConfig(android=" + this.a + ')';
    }
}
