package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q79 {
    public static final p79 Companion = new p79();
    public final Integer a;

    public /* synthetic */ q79(int i, Integer num) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q79) && e77.i(this.a, ((q79) obj).a);
    }

    public final int hashCode() {
        Integer num = this.a;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        return "MdblistUserLimits(api=" + this.a + ")";
    }
}
