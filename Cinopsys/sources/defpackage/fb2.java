package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class fb2 implements sg5 {
    public static final fb2 q = new fb2();

    @Override // defpackage.sg5
    public final Object m(Object obj, ja3 ja3Var) {
        q6h q6hVar = (q6h) obj;
        q6hVar.getClass();
        int iOrdinal = q6hVar.ordinal();
        int i = 1;
        if (iOrdinal != 0) {
            if (iOrdinal == 1 || iOrdinal == 2) {
                i = 2;
            } else {
                if (iOrdinal != 3) {
                    qp3.c();
                    return null;
                }
                i = -1;
            }
        }
        k70.o(i);
        return woi.a;
    }
}
