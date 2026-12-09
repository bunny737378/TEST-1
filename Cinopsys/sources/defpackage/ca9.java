package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ca9 {
    public static final ba9 Companion = new ba9();
    public final Integer a;

    public /* synthetic */ ca9(int i, Integer num) {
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
        return (obj instanceof ca9) && e77.i(this.a, ((ca9) obj).a);
    }

    public final int hashCode() {
        Integer num = this.a;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        return "MdblistWriteIds(tmdb=" + this.a + ")";
    }

    public ca9(Integer num) {
        this.a = num;
    }
}
