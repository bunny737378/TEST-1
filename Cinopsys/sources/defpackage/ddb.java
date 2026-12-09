package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class ddb extends ycb {
    public final bdb v;
    public Object w;
    public boolean x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ddb(bdb bdbVar, gii[] giiVarArr) {
        super(bdbVar.u, giiVarArr);
        bdbVar.getClass();
        this.v = bdbVar;
        this.y = bdbVar.w;
    }

    public final void c(int i, eii eiiVar, Object obj, int i2, int i3, boolean z) {
        int i4;
        int i5 = i2 * 5;
        gii[] giiVarArr = this.q;
        if (i5 <= 30) {
            int iT = 1 << dtk.t(i, i5);
            if (!eiiVar.i(iT)) {
                int iU = eiiVar.u(iT);
                eii eiiVarT = eiiVar.t(iU);
                gii giiVar = giiVarArr[i2];
                Object[] objArr = eiiVar.d;
                int iBitCount = Integer.bitCount(eiiVar.a) << 1;
                giiVar.getClass();
                objArr.getClass();
                giiVar.q = objArr;
                giiVar.t = iBitCount;
                giiVar.u = iU;
                c(i, eiiVarT, obj, i2 + 1, i3, z);
                return;
            }
            int iF = eiiVar.f(iT);
            if (iT == (z ? 1 << dtk.t(i3, i5) : 0) && i2 < (i4 = this.t)) {
                gii giiVar2 = giiVarArr[i4];
                Object[] objArr2 = eiiVar.d;
                Object[] objArr3 = {objArr2[iF], objArr2[iF + 1]};
                giiVar2.getClass();
                giiVar2.q = objArr3;
                giiVar2.t = 2;
                giiVar2.u = 0;
                return;
            }
            gii giiVar3 = giiVarArr[i2];
            Object[] objArr4 = eiiVar.d;
            int iBitCount2 = Integer.bitCount(eiiVar.a) << 1;
            giiVar3.getClass();
            objArr4.getClass();
            giiVar3.q = objArr4;
            giiVar3.t = iBitCount2;
            giiVar3.u = iF;
            this.t = i2;
            return;
        }
        gii giiVar4 = giiVarArr[i2];
        Object[] objArr5 = eiiVar.d;
        int length = objArr5.length;
        giiVar4.getClass();
        giiVar4.q = objArr5;
        giiVar4.t = length;
        giiVar4.u = 0;
        while (true) {
            gii giiVar5 = giiVarArr[i2];
            if (e77.i(giiVar5.q[giiVar5.u], obj)) {
                this.t = i2;
                return;
            } else {
                giiVarArr[i2].u += 2;
            }
        }
    }

    @Override // defpackage.ycb, java.util.Iterator
    public final Object next() {
        if (this.v.w != this.y) {
            ds.f();
            return null;
        }
        if (!this.u) {
            w46.b();
            return null;
        }
        gii giiVar = this.q[this.t];
        this.w = giiVar.q[giiVar.u];
        this.x = true;
        return super.next();
    }

    @Override // defpackage.ycb, java.util.Iterator
    public final void remove() {
        ddb ddbVar;
        if (!this.x) {
            w46.q();
            return;
        }
        boolean z = this.u;
        bdb bdbVar = this.v;
        if (!z) {
            ddbVar = this;
            bki.g(bdbVar).remove(ddbVar.w);
        } else {
            if (!z) {
                w46.b();
                return;
            }
            gii giiVar = this.q[this.t];
            Object obj = giiVar.q[giiVar.u];
            bki.g(bdbVar).remove(this.w);
            int iHashCode = obj != null ? obj.hashCode() : 0;
            eii eiiVar = bdbVar.u;
            Object obj2 = this.w;
            ddbVar = this;
            ddbVar.c(iHashCode, eiiVar, obj, 0, obj2 != null ? obj2.hashCode() : 0, true);
        }
        ddbVar.w = null;
        ddbVar.x = false;
        ddbVar.y = bdbVar.w;
    }
}
