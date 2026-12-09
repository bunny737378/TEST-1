package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class cii extends k2 {
    public int v;
    public Object[] w;
    public boolean x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public cii(Object[] objArr, int i, int i2, int i3) {
        super(i, i2, (byte) 0);
        objArr.getClass();
        this.v = i3;
        Object[] objArr2 = new Object[i3];
        this.w = objArr2;
        ?? r5 = i == i2 ? 1 : 0;
        this.x = r5;
        objArr2[0] = objArr;
        b(i - r5, 1);
    }

    public final Object a() {
        int i = this.t & 31;
        Object obj = this.w[this.v - 1];
        obj.getClass();
        return ((Object[]) obj)[i];
    }

    public final void b(int i, int i2) {
        int i3 = (this.v - i2) * 5;
        while (i2 < this.v) {
            Object[] objArr = this.w;
            Object obj = objArr[i2 - 1];
            obj.getClass();
            objArr[i2] = ((Object[]) obj)[zsk.K(i, i3)];
            i3 -= 5;
            i2++;
        }
    }

    public final void c(int i) {
        int i2 = 0;
        while (zsk.K(this.t, i2) == i) {
            i2 += 5;
        }
        if (i2 > 0) {
            b(this.t, ((this.v - 1) - (i2 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            w46.b();
            return null;
        }
        Object objA = a();
        int i = this.t + 1;
        this.t = i;
        if (i == this.u) {
            this.x = true;
            return objA;
        }
        c(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            w46.b();
            return null;
        }
        this.t--;
        if (this.x) {
            this.x = false;
            return a();
        }
        c(31);
        return a();
    }
}
