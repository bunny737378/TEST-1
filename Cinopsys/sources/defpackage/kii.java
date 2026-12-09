package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class kii extends hii {
    public final /* synthetic */ byte v;

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.v) {
            case 0:
                int i = this.u;
                this.u = i + 2;
                return this.q[i];
            default:
                int i2 = this.u;
                this.u = i2 + 2;
                return this.q[i2 + 1];
        }
    }
}
