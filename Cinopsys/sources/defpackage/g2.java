package defpackage;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class g2 implements Iterator, zc7 {
    public final /* synthetic */ byte q = 2;
    public int t;
    public final Object u;

    public g2(i9e i9eVar) {
        this.u = i9eVar;
        this.t = i9eVar.f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.q;
        Object obj = this.u;
        switch (b) {
            case 0:
                return this.t < ((j2) obj).b();
            case 1:
                return this.t < ((Object[]) obj).length;
            default:
                return this.t > 0;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.q;
        Object obj = this.u;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    w46.b();
                    return null;
                }
                int i = this.t;
                this.t = i + 1;
                return ((j2) obj).get(i);
            case 1:
                try {
                    int i2 = this.t;
                    this.t = i2 + 1;
                    return ((Object[]) obj)[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.t--;
                    vbd.m(e.getMessage());
                    return null;
                }
            default:
                i9e i9eVar = (i9e) obj;
                int iF = i9eVar.f();
                int i3 = this.t;
                this.t = i3 - 1;
                return i9eVar.j(iF - i3);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.q) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public g2(j2 j2Var) {
        this.u = j2Var;
    }

    public g2(Object[] objArr) {
        objArr.getClass();
        this.u = objArr;
    }
}
