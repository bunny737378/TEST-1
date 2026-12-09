package defpackage;

import java.text.CharacterIterator;

/* JADX INFO: loaded from: classes2.dex */
public final class d52 implements CharacterIterator {
    public final CharSequence q;
    public final int t;
    public int u = 0;

    public d52(CharSequence charSequence, int i) {
        this.q = charSequence;
        this.t = i;
    }

    @Override // java.text.CharacterIterator
    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    @Override // java.text.CharacterIterator
    public final char current() {
        int i = this.u;
        if (i == this.t) {
            return (char) 65535;
        }
        return this.q.charAt(i);
    }

    @Override // java.text.CharacterIterator
    public final char first() {
        this.u = 0;
        return current();
    }

    @Override // java.text.CharacterIterator
    public final int getBeginIndex() {
        return 0;
    }

    @Override // java.text.CharacterIterator
    public final int getEndIndex() {
        return this.t;
    }

    @Override // java.text.CharacterIterator
    public final int getIndex() {
        return this.u;
    }

    @Override // java.text.CharacterIterator
    public final char last() {
        int i = this.t;
        if (i == 0) {
            this.u = i;
            return (char) 65535;
        }
        int i2 = i - 1;
        this.u = i2;
        return this.q.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char next() {
        int i = this.u + 1;
        this.u = i;
        int i2 = this.t;
        if (i < i2) {
            return this.q.charAt(i);
        }
        this.u = i2;
        return (char) 65535;
    }

    @Override // java.text.CharacterIterator
    public final char previous() {
        int i = this.u;
        if (i <= 0) {
            return (char) 65535;
        }
        int i2 = i - 1;
        this.u = i2;
        return this.q.charAt(i2);
    }

    @Override // java.text.CharacterIterator
    public final char setIndex(int i) {
        if (i > this.t || i < 0) {
            ds.i("invalid position");
            return (char) 0;
        }
        this.u = i;
        return current();
    }
}
