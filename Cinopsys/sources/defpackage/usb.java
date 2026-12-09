package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class usb implements e4a, hc3 {
    public final /* synthetic */ e4a q;
    public final yb3 t;

    public usb(e4a e4aVar, yb3 yb3Var) {
        this.q = e4aVar;
        this.t = yb3Var;
    }

    @Override // defpackage.d5g
    public final Object getValue() {
        return this.q.getValue();
    }

    @Override // defpackage.hc3
    public final yb3 i() {
        return this.t;
    }

    @Override // defpackage.e4a
    public final void setValue(Object obj) {
        this.q.setValue(obj);
    }
}
