package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class tzi implements szi {
    public static tzi a;

    @Override // defpackage.szi
    public pzi a(Class cls) {
        return qgl.H(cls);
    }

    @Override // defpackage.szi
    public pzi b(Class cls, x2a x2aVar) {
        return a(cls);
    }

    @Override // defpackage.szi
    public final pzi c(kg2 kg2Var, x2a x2aVar) {
        Class clsB = kg2Var.b();
        clsB.getClass();
        return b(clsB, x2aVar);
    }
}
