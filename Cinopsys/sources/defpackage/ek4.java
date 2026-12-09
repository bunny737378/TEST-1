package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class ek4 implements Iterator, zc7 {
    public final /* synthetic */ byte q;
    public int t;
    public final Object u;

    public ek4(fk4 fk4Var) {
        this.q = (byte) 0;
        this.u = fk4Var.a.iterator();
        this.t = fk4Var.b;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        Object obj = this.u;
        switch (b) {
            case 0:
                Iterator it = (Iterator) obj;
                while (this.t > 0 && it.hasNext()) {
                    it.next();
                    this.t--;
                }
                return it.hasNext();
            case 1:
                return this.t > 0;
            case 2:
                return this.t < ((byte[]) obj).length;
            case 3:
                return this.t < ((int[]) obj).length;
            case 4:
                return this.t < ((long[]) obj).length;
            default:
                return this.t < ((short[]) obj).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.q;
        Object obj = this.u;
        switch (b) {
            case 0:
                Iterator it = (Iterator) obj;
                while (this.t > 0 && it.hasNext()) {
                    it.next();
                    this.t--;
                }
                return it.next();
            case 1:
                ts4 ts4Var = (ts4) obj;
                int i = ts4Var.c;
                int i2 = this.t;
                this.t = i2 - 1;
                return ts4Var.e[i - i2];
            case 2:
                int i3 = this.t;
                byte[] bArr = (byte[]) obj;
                if (i3 < bArr.length) {
                    this.t = i3 + 1;
                    return new yki(bArr[i3]);
                }
                vbd.m(String.valueOf(i3));
                return null;
            case 3:
                int i4 = this.t;
                int[] iArr = (int[]) obj;
                if (i4 < iArr.length) {
                    this.t = i4 + 1;
                    return new dli(iArr[i4]);
                }
                vbd.m(String.valueOf(i4));
                return null;
            case 4:
                int i5 = this.t;
                long[] jArr = (long[]) obj;
                if (i5 < jArr.length) {
                    this.t = i5 + 1;
                    return new ili(jArr[i5]);
                }
                vbd.m(String.valueOf(i5));
                return null;
            default:
                int i6 = this.t;
                short[] sArr = (short[]) obj;
                if (i6 < sArr.length) {
                    this.t = i6 + 1;
                    return new rli(sArr[i6]);
                }
                vbd.m(String.valueOf(i6));
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ek4(ts4 ts4Var) {
        this.q = (byte) 1;
        this.u = ts4Var;
        this.t = ts4Var.c;
    }

    public /* synthetic */ ek4(Object obj, byte b) {
        this.q = b;
        this.u = obj;
    }
}
