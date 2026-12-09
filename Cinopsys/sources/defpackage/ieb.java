package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ieb extends ceb {
    public final geb w;
    public Object x;
    public boolean y;
    public int z;

    /* JADX WARN: Illegal instructions before constructor call */
    public ieb(geb gebVar) {
        Object obj = gebVar.t;
        cdb cdbVar = gebVar.v;
        super(obj, cdbVar, (byte) 2);
        this.w = gebVar;
        this.z = cdbVar.w;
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
        geb gebVar = this.w;
        bki.f(gebVar).remove(obj);
        this.x = null;
        this.y = false;
        this.z = gebVar.v.w;
        this.v--;
    }
}
