package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class iii extends gii {
    public final /* synthetic */ byte v;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.v) {
            case 0:
                int i = this.u;
                this.u = i + 2;
                Object[] objArr = this.q;
                return new cj8(objArr[i], objArr[i + 1], (byte) 1);
            case 1:
                int i2 = this.u;
                this.u = i2 + 2;
                return this.q[i2];
            default:
                int i3 = this.u;
                this.u = i3 + 2;
                return this.q[i3 + 1];
        }
    }
}
