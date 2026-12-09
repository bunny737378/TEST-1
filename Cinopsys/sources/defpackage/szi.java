package defpackage;

/* JADX INFO: loaded from: classes.dex */
public interface szi {
    default pzi a(Class cls) {
        throw new UnsupportedOperationException("`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error.");
    }

    default pzi b(Class cls, x2a x2aVar) {
        return a(cls);
    }

    default pzi c(kg2 kg2Var, x2a x2aVar) {
        Class clsB = kg2Var.b();
        clsB.getClass();
        return b(clsB, x2aVar);
    }
}
