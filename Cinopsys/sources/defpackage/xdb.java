package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class xdb implements Iterator, zc7 {
    public final /* synthetic */ byte q;
    public final ydb t;

    public xdb(wdb wdbVar, byte b) {
        this.q = b;
        wdbVar.getClass();
        switch (b) {
            case 1:
                this.t = new ydb(wdbVar.t, wdbVar);
                break;
            case 2:
                this.t = new ydb(wdbVar.t, wdbVar);
                break;
            default:
                this.t = new ydb(wdbVar.t, wdbVar);
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        ydb ydbVar = this.t;
        switch (b) {
            case 0:
                break;
            case 1:
                break;
        }
        return ydbVar.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.q;
        ydb ydbVar = this.t;
        switch (b) {
            case 0:
                return new i3a(ydbVar.t, ydbVar.u, ydbVar.next());
            case 1:
                ydbVar.next();
                return ydbVar.u;
            default:
                return ydbVar.next().a;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.q;
        ydb ydbVar = this.t;
        switch (b) {
            case 0:
                ydbVar.remove();
                break;
            case 1:
                ydbVar.remove();
                break;
            default:
                ydbVar.remove();
                break;
        }
    }
}
