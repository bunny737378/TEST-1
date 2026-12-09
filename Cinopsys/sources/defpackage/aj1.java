package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public abstract class aj1 extends xba {
    @Override // defpackage.xba
    public final void f(xba xbaVar) {
        if (xbaVar instanceof aj1) {
            this.a = xbaVar;
        } else {
            ds.i("Parent of block must also be block (can not be inline)");
        }
    }
}
