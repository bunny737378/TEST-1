package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class rra {
    public final Object a;

    public rra(Object obj) {
        if (obj != null) {
            this.a = obj;
        } else {
            vbd.s("value for optional is empty.");
            throw null;
        }
    }

    public final Object a() {
        Object obj = this.a;
        if (obj != null) {
            return obj;
        }
        vbd.m("No value present");
        return null;
    }

    public final boolean b() {
        return this.a != null;
    }

    public rra() {
        this.a = null;
    }
}
