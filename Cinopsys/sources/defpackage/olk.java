package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class olk implements Iterator {
    public final /* synthetic */ byte q;
    public int t = 0;
    public final /* synthetic */ AbstractSet u;

    public /* synthetic */ olk(AbstractSet abstractSet, byte b) {
        this.q = b;
        this.u = abstractSet;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        AbstractSet abstractSet = this.u;
        switch (b) {
            case 0:
                return this.t < ((qlk) ((oe0) abstractSet).t).e;
            default:
                omk omkVar = (omk) abstractSet;
                return this.t < omkVar.d() - omkVar.b();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.q;
        AbstractSet abstractSet = this.u;
        switch (b) {
            case 0:
                int i = this.t;
                this.t = i + 1;
                qlk qlkVar = (qlk) ((oe0) abstractSet).t;
                return qlkVar.d(qlkVar.d[i] & 31);
            default:
                int i2 = this.t;
                omk omkVar = (omk) abstractSet;
                if (i2 >= omkVar.d() - omkVar.b()) {
                    w46.b();
                    return null;
                }
                pmk pmkVar = omkVar.t;
                Object obj = pmkVar.q[omkVar.b() + i2];
                this.t = i2 + 1;
                return obj;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }
}
