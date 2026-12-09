package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class rjd extends sjd implements Iterator {
    public qjd q;
    public boolean t = true;
    public final /* synthetic */ tjd u;

    public rjd(tjd tjdVar) {
        this.u = tjdVar;
    }

    @Override // defpackage.sjd
    public final void a(qjd qjdVar) {
        qjd qjdVar2 = this.q;
        if (qjdVar == qjdVar2) {
            qjd qjdVar3 = qjdVar2.v;
            this.q = qjdVar3;
            this.t = qjdVar3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.t) {
            return this.u.q != null;
        }
        qjd qjdVar = this.q;
        return (qjdVar == null || qjdVar.u == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.t) {
            this.t = false;
            qjd qjdVar = this.u.q;
            this.q = qjdVar;
            return qjdVar;
        }
        qjd qjdVar2 = this.q;
        qjd qjdVar3 = qjdVar2 != null ? qjdVar2.u : null;
        this.q = qjdVar3;
        return qjdVar3;
    }
}
