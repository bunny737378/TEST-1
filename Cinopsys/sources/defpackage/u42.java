package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class u42 implements CharSequence {
    public final char[] q;
    public int t;

    public u42(char[] cArr) {
        this.q = cArr;
        this.t = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.q[i];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.t;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return edg.r0(this.q, i, Math.min(i2, this.t));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return edg.r0(this.q, 0, this.t);
    }
}
