package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class ueg extends roe implements l5g {
    @Override // defpackage.l5g
    public final Object getValue() {
        Integer numValueOf;
        synchronized (this) {
            Object[] objArr = this.z;
            objArr.getClass();
            numValueOf = Integer.valueOf(((Number) objArr[((int) ((this.A + ((long) ((int) ((r() + ((long) this.C)) - this.A)))) - 1)) & (objArr.length - 1)]).intValue());
        }
        return numValueOf;
    }

    public final void y(int i) {
        synchronized (this) {
            Object[] objArr = this.z;
            objArr.getClass();
            l(Integer.valueOf(((Number) objArr[((int) ((this.A + ((long) ((int) ((r() + ((long) this.C)) - this.A)))) - 1)) & (objArr.length - 1)]).intValue() + i));
        }
    }
}
