package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class qeb extends k2 {
    public final meb v;
    public int w;
    public dii x;
    public int y;

    public qeb(meb mebVar, int i) {
        super(i, mebVar.z, (byte) 1);
        this.v = mebVar;
        this.w = mebVar.m();
        this.y = -1;
        b();
    }

    public final void a() {
        if (this.w == this.v.m()) {
            return;
        }
        ds.f();
    }

    @Override // defpackage.k2, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i = this.t;
        meb mebVar = this.v;
        mebVar.add(i, obj);
        this.t++;
        this.u = mebVar.b();
        this.w = mebVar.m();
        this.y = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        meb mebVar = this.v;
        Object[] objArr = mebVar.x;
        if (objArr == null) {
            this.x = null;
            return;
        }
        int i = (mebVar.z - 1) & (-32);
        int i2 = this.t;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (mebVar.v / 5) + 1;
        dii diiVar = this.x;
        if (diiVar == null) {
            this.x = new dii(objArr, i2, i, i3);
            return;
        }
        diiVar.t = i2;
        diiVar.u = i;
        diiVar.v = i3;
        Object[] objArr2 = diiVar.w;
        if (objArr2.length < i3) {
            objArr2 = new Object[i3];
            diiVar.w = objArr2;
        }
        objArr2[0] = objArr;
        ?? r0 = i2 == i ? 1 : 0;
        diiVar.x = r0;
        diiVar.b(i2 - r0, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            w46.b();
            return null;
        }
        int i = this.t;
        this.y = i;
        dii diiVar = this.x;
        meb mebVar = this.v;
        if (diiVar == null) {
            Object[] objArr = mebVar.y;
            this.t = i + 1;
            return objArr[i];
        }
        if (diiVar.hasNext()) {
            this.t++;
            return diiVar.next();
        }
        Object[] objArr2 = mebVar.y;
        int i2 = this.t;
        this.t = i2 + 1;
        return objArr2[i2 - diiVar.u];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            w46.b();
            return null;
        }
        int i = this.t;
        this.y = i - 1;
        dii diiVar = this.x;
        meb mebVar = this.v;
        if (diiVar == null) {
            Object[] objArr = mebVar.y;
            int i2 = i - 1;
            this.t = i2;
            return objArr[i2];
        }
        int i3 = diiVar.u;
        if (i <= i3) {
            this.t = i - 1;
            return diiVar.previous();
        }
        Object[] objArr2 = mebVar.y;
        int i4 = i - 1;
        this.t = i4;
        return objArr2[i4 - i3];
    }

    @Override // defpackage.k2, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i = this.y;
        if (i == -1) {
            w46.q();
            return;
        }
        meb mebVar = this.v;
        mebVar.d(i);
        int i2 = this.y;
        if (i2 < this.t) {
            this.t = i2;
        }
        this.u = mebVar.b();
        this.w = mebVar.m();
        this.y = -1;
        b();
    }

    @Override // defpackage.k2, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i = this.y;
        if (i == -1) {
            w46.q();
            return;
        }
        meb mebVar = this.v;
        mebVar.set(i, obj);
        this.w = mebVar.m();
        b();
    }
}
