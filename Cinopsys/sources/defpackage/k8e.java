package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class k8e {
    public final String a;
    public final ut5 b;
    public final boolean c;

    public /* synthetic */ k8e(String str) {
        this(str, new g8e((byte) 5));
    }

    public final String toString() {
        return bjb.p("AccessibilityKey: ", this.a);
    }

    public k8e(String str, ut5 ut5Var) {
        this.a = str;
        this.b = ut5Var;
    }

    public k8e(String str, int i) {
        this(str);
        this.c = true;
    }

    public k8e(String str, boolean z, ut5 ut5Var) {
        this(str, ut5Var);
        this.c = z;
    }
}
