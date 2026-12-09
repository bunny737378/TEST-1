package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class nt1 extends tt1 {
    public final int w;
    public final int x;

    public nt1(byte[] bArr, int i, int i2) {
        super(bArr);
        yt1.d(i, i + i2, bArr.length);
        this.w = i;
        this.x = i2;
    }

    @Override // defpackage.tt1, defpackage.yt1
    public final byte b(int i) {
        int i2 = this.x;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.v[this.w + i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(bjb.C(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(bjb.i(i, i2, "Index > length: ", ", "));
    }

    @Override // defpackage.tt1, defpackage.yt1
    public final void f(int i, byte[] bArr) {
        System.arraycopy(this.v, this.w, bArr, 0, i);
    }

    @Override // defpackage.tt1
    public final int i() {
        return this.w;
    }

    @Override // defpackage.tt1
    public final byte k(int i) {
        return this.v[this.w + i];
    }

    @Override // defpackage.tt1, defpackage.yt1
    public final int size() {
        return this.x;
    }
}
