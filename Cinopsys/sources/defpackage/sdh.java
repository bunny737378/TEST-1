package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class sdh implements zdh {
    public static final rdh Companion = new rdh();
    public final Integer a;

    public /* synthetic */ sdh(int i, Integer num) {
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
        return (obj instanceof sdh) && e77.i(this.a, ((sdh) obj).a);
    }

    public final int hashCode() {
        Integer num = this.a;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final String toString() {
        return "Movie(year=" + this.a + ")";
    }

    public sdh(Integer num) {
        this.a = num;
    }
}
