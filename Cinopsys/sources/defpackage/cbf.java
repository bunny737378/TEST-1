package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class cbf {
    public static final bbf Companion = new bbf();
    public final Integer a;

    public /* synthetic */ cbf(int i, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
    }

    public final Integer a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cbf) && e77.i(this.a, ((cbf) obj).a);
    }

    public final int hashCode() {
        Integer num = this.a;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        return "SimklListCounts(items=" + this.a + ")";
    }
}
