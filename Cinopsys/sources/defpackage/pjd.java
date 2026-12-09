package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class pjd extends sjd implements Iterator {
    public qjd q;
    public qjd t;

    public pjd(qjd qjdVar, qjd qjdVar2) {
        this.q = qjdVar2;
        this.t = qjdVar;
    }

    @Override // defpackage.sjd
    public final void a(qjd qjdVar) {
        qjd qjdVar2 = this.q;
        qjd qjdVar3 = null;
        if (qjdVar2 == qjdVar && qjdVar == this.t) {
            this.t = null;
            this.q = null;
            qjdVar2 = null;
        }
        qjd qjdVar4 = qjdVar2;
        if (qjdVar2 == qjdVar) {
            qjdVar4 = qjdVar2.v;
            this.q = qjdVar4;
        }
        qjd qjdVar5 = this.t;
        if (qjdVar5 == qjdVar) {
            if (qjdVar5 != qjdVar4 && qjdVar4 != null) {
                qjdVar3 = qjdVar5.u;
            }
            this.t = qjdVar3;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.t != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        qjd qjdVar = this.t;
        qjd qjdVar2 = this.q;
        this.t = (qjdVar == qjdVar2 || qjdVar2 == null) ? null : qjdVar.u;
        return qjdVar;
    }
}
