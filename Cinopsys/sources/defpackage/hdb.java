package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class hdb implements Iterator, zc7 {
    public final /* synthetic */ byte q = 0;
    public final Object t;

    public hdb(bdb bdbVar) {
        bdbVar.getClass();
        gii[] giiVarArr = new gii[8];
        for (int i = 0; i < 8; i++) {
            giiVarArr[i] = new lii(this);
        }
        this.t = new ddb(bdbVar, giiVarArr);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.q) {
            case 0:
                return ((ddb) this.t).u;
            default:
                return ((edb) this.t).u;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.q) {
            case 0:
                return (Map.Entry) ((ddb) this.t).next();
            default:
                return (Map.Entry) ((edb) this.t).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.q) {
            case 0:
                ((ddb) this.t).remove();
                break;
            default:
                ((edb) this.t).remove();
                break;
        }
    }

    public hdb(cdb cdbVar) {
        hii[] hiiVarArr = new hii[8];
        for (int i = 0; i < 8; i++) {
            hiiVarArr[i] = new mii(this);
        }
        this.t = new edb(cdbVar, hiiVarArr);
    }
}
