package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class qm7 implements d5g {
    public final byte q;
    public final short t;
    public final f4b u;
    public int v;

    /* JADX WARN: Multi-variable type inference failed */
    public qm7(int i, int i2, int i3) {
        this.q = i2;
        this.t = i3;
        int i4 = (i / i2) * i2;
        this.u = new f4b(zsk.b0(Math.max(i4 - i3, 0), i4 + i2 + i3), ya6.L);
        this.v = i;
    }

    public final void b(int i) {
        if (i != this.v) {
            this.v = i;
            byte b = this.q;
            int i2 = (i / b) * b;
            short s = this.t;
            this.u.setValue(zsk.b0(Math.max(i2 - s, 0), i2 + b + s));
        }
    }

    @Override // defpackage.d5g
    public final Object getValue() {
        return (u47) this.u.getValue();
    }
}
