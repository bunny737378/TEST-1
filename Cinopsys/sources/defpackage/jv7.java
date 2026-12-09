package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class jv7 implements Iterator, zc7 {
    public final CharSequence q;
    public byte t;
    public int u;
    public int v;
    public int w;

    public jv7(CharSequence charSequence) {
        charSequence.getClass();
        this.q = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i;
        int i2;
        byte b = this.t;
        if (b != 0) {
            return b == 1;
        }
        if (this.w < 0) {
            this.t = (byte) 2;
            return false;
        }
        CharSequence charSequence = this.q;
        int length = charSequence.length();
        int length2 = charSequence.length();
        for (int i3 = this.u; i3 < length2; i3++) {
            char cCharAt = charSequence.charAt(i3);
            if (cCharAt == '\n' || cCharAt == '\r') {
                i = (cCharAt == '\r' && (i2 = i3 + 1) < charSequence.length() && charSequence.charAt(i2) == '\n') ? 2 : 1;
                length = i3;
                this.t = (byte) 1;
                this.w = i;
                this.v = length;
                return true;
            }
        }
        i = -1;
        this.t = (byte) 1;
        this.w = i;
        this.v = length;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            w46.b();
            return null;
        }
        this.t = (byte) 0;
        int i = this.v;
        int i2 = this.u;
        this.u = this.w + i;
        return this.q.subSequence(i2, i).toString();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
