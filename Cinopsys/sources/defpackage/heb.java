package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class heb extends ceb {
    public final feb w;
    public Object x;
    public boolean y;
    public int z;

    /* JADX WARN: Illegal instructions before constructor call */
    public heb(feb febVar) {
        Object obj = febVar.t;
        bdb bdbVar = febVar.v;
        super(obj, bdbVar);
        this.w = febVar;
        this.z = bdbVar.w;
    }

    @Override // defpackage.ceb, java.util.Iterator
    public final Object next() {
        if (this.w.v.w != this.z) {
            ds.f();
            return null;
        }
        Object next = super.next();
        this.x = next;
        this.y = true;
        return next;
    }

    @Override // defpackage.ceb, java.util.Iterator
    public final void remove() {
        if (!this.y) {
            w46.q();
            return;
        }
        Object obj = this.x;
        feb febVar = this.w;
        bki.f(febVar).remove(obj);
        this.x = null;
        this.y = false;
        this.z = febVar.v.w;
        this.v--;
    }
}
