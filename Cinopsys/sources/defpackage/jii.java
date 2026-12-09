package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class jii extends hii {
    @Override // java.util.Iterator
    public final Object next() {
        int i = this.u;
        this.u = i + 2;
        Object[] objArr = this.q;
        return new cj8(objArr[i], objArr[i + 1], (byte) 0);
    }
}
