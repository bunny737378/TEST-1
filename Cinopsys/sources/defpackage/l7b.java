package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class l7b {
    public final boolean a;
    public final boolean b;

    public l7b(int i) {
        boolean z = (i & 1) == 0;
        boolean z2 = (i & 2) == 0;
        this.a = z;
        this.b = z2;
    }
}
