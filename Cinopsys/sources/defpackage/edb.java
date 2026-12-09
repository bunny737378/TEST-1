package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public class edb extends zcb {
    public final cdb v;
    public Object w;
    public boolean x;
    public int y;

    public edb(cdb cdbVar, hii[] hiiVarArr) {
        super(cdbVar.u, hiiVarArr);
        this.v = cdbVar;
        this.y = cdbVar.w;
    }

    public final void c(int i, fii fiiVar, Object obj, int i2) {
        int i3 = i2 * 5;
        hii[] hiiVarArr = this.q;
        if (i3 <= 30) {
            int iV = 1 << nal.v(i, i3);
            if (fiiVar.h(iV)) {
                hiiVarArr[i2].a(fiiVar.d, Integer.bitCount(fiiVar.a) << 1, fiiVar.f(iV));
                this.t = i2;
                return;
            } else {
                int iT = fiiVar.t(iV);
                fii fiiVarS = fiiVar.s(iT);
                hiiVarArr[i2].a(fiiVar.d, Integer.bitCount(fiiVar.a) << 1, iT);
                c(i, fiiVarS, obj, i2 + 1);
                return;
            }
        }
        hii hiiVar = hiiVarArr[i2];
        Object[] objArr = fiiVar.d;
        hiiVar.a(objArr, objArr.length, 0);
        while (true) {
            hii hiiVar2 = hiiVarArr[i2];
            if (e77.i(hiiVar2.q[hiiVar2.u], obj)) {
                this.t = i2;
                return;
            } else {
                hiiVarArr[i2].u += 2;
            }
        }
    }

    @Override // defpackage.zcb, java.util.Iterator
    public final Object next() {
        if (this.v.w != this.y) {
            ds.f();
            return null;
        }
        if (!this.u) {
            w46.b();
            return null;
        }
        hii hiiVar = this.q[this.t];
        this.w = hiiVar.q[hiiVar.u];
        this.x = true;
        return super.next();
    }

    @Override // defpackage.zcb, java.util.Iterator
    public final void remove() {
        if (!this.x) {
            w46.q();
            return;
        }
        boolean z = this.u;
        cdb cdbVar = this.v;
        if (!z) {
            bki.g(cdbVar).remove(this.w);
        } else {
            if (!z) {
                w46.b();
                return;
            }
            hii hiiVar = this.q[this.t];
            Object obj = hiiVar.q[hiiVar.u];
            bki.g(cdbVar).remove(this.w);
            c(obj != null ? obj.hashCode() : 0, cdbVar.u, obj, 0);
        }
        this.w = null;
        this.x = false;
        this.y = cdbVar.w;
    }
}
