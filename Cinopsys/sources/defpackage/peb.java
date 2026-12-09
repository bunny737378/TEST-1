package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class peb extends k2 {
    public final leb v;
    public int w;
    public cii x;
    public int y;

    public peb(leb lebVar, int i) {
        super(i, lebVar.x, (byte) 0);
        this.v = lebVar;
        this.w = lebVar.m();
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
        leb lebVar = this.v;
        lebVar.add(i, obj);
        this.t++;
        this.u = lebVar.b();
        this.w = lebVar.m();
        this.y = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        leb lebVar = this.v;
        Object[] objArr = lebVar.v;
        if (objArr == null) {
            this.x = null;
            return;
        }
        int i = (lebVar.x - 1) & (-32);
        int i2 = this.t;
        if (i2 > i) {
            i2 = i;
        }
        int i3 = (lebVar.q / 5) + 1;
        cii ciiVar = this.x;
        if (ciiVar == null) {
            this.x = new cii(objArr, i2, i, i3);
            return;
        }
        ciiVar.t = i2;
        ciiVar.u = i;
        ciiVar.v = i3;
        Object[] objArr2 = ciiVar.w;
        if (objArr2.length < i3) {
            objArr2 = new Object[i3];
            ciiVar.w = objArr2;
        }
        objArr2[0] = objArr;
        ?? r0 = i2 == i ? 1 : 0;
        ciiVar.x = r0;
        ciiVar.b(i2 - r0, 1);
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
        cii ciiVar = this.x;
        leb lebVar = this.v;
        if (ciiVar == null) {
            Object[] objArr = lebVar.w;
            this.t = i + 1;
            return objArr[i];
        }
        if (ciiVar.hasNext()) {
            this.t++;
            return ciiVar.next();
        }
        Object[] objArr2 = lebVar.w;
        int i2 = this.t;
        this.t = i2 + 1;
        return objArr2[i2 - ciiVar.u];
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
        cii ciiVar = this.x;
        leb lebVar = this.v;
        if (ciiVar == null) {
            Object[] objArr = lebVar.w;
            int i2 = i - 1;
            this.t = i2;
            return objArr[i2];
        }
        int i3 = ciiVar.u;
        if (i <= i3) {
            this.t = i - 1;
            return ciiVar.previous();
        }
        Object[] objArr2 = lebVar.w;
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
        leb lebVar = this.v;
        lebVar.d(i);
        int i2 = this.y;
        if (i2 < this.t) {
            this.t = i2;
        }
        this.u = lebVar.b();
        this.w = lebVar.m();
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
        leb lebVar = this.v;
        lebVar.set(i, obj);
        this.w = lebVar.m();
        b();
    }
}
